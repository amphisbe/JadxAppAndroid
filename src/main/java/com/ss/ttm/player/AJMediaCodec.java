package com.ss.ttm.player;

import Z1.a;
import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import androidx.annotation.NonNull;
import com.google.android.gms.common.Scopes;
import com.kuaishou.security.kste.logic.util.RomUtils;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.ss.ttm.utils.AVLogger;
import com.ss.ttm.utils.Util;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes3.dex */
@TargetApi(16)
@Keep
class AJMediaCodec {
    private static final int AV_TRC_ARIB_STD_B67 = 18;
    private static final int AV_TRC_SMPTE2084 = 16;
    private static final int CODEC_ERROR = -10000;
    private static final int CODEC_EXCEPTION_ERROR = -10001;
    private static final int CODEC_ILLEGAL_ARGUMENT = -10003;
    private static final int CODEC_ILLEGAL_STATE = -10002;
    private static final int CODEC_TIME_OUT = 3000;
    private static final double FIX_VERSION = 0.18041d;
    private static final long INPUT_TIMEOUT_US = 30000;
    private static final String KEY_CROP_BOTTOM = "crop-bottom";
    private static final String KEY_CROP_LEFT = "crop-left";
    private static final String KEY_CROP_RIGHT = "crop-right";
    private static final String KEY_CROP_TOP = "crop-top";
    private static final int NO_VALUE = -1;
    private static final int PIXEL_FORMAT_NV12 = 3;
    private static final int PIXEL_FORMAT_YUV420P = 0;
    private static final String TAG = "JAJMediaCodec";
    private static final String VENDOR_OPPO_PROPERTY = "persist.sys.aweme.hdsupport";
    private static final String VERSION_PROPERTY = "ro.config.hw_codec_support";
    private static final Condition mSingleCodecCond;
    private static final ReentrantLock mSingleCodecLock;
    private Handler mAsyncHandler;
    private HandlerThread mAsyncThread;
    private MediaCodec.BufferInfo mBufferInfo;
    private DummySurface mDummySurface;
    private String mExceptionInfo;
    private ByteBuffer[] mInputBuffers;
    private MediaCodec mMediaCodec;
    private ByteBuffer[] mOutputBuffers;
    private static final ArrayList<MediaCodecInfo> mVideoHWDecoderCodecs = new ArrayList<>();
    private static final ArrayList<MediaCodecInfo> mAudioHWDecoderCodecs = new ArrayList<>();
    private static final Object mCodecListLock = new Object();
    private static boolean mEvaluatedDeviceNeedsSetOutputSurfaceWorkaround = false;
    private static boolean mDeviceNeedsSetOutputSurfaceWorkaround = false;
    private static boolean mIsInitDetected = false;
    private static boolean mIsByteVC1Blocklist = false;
    private static boolean mNeedByteVC1WorkAround = false;
    private static int mIsByteVC1BlocklistEnable = 1;
    private static int mEnableMediaCodecSyncClose = 0;
    private static final Object mAsyncLock = new Object();
    private static int mCodecInstanceNums = 0;
    private boolean mInputBuffersValid = false;
    private android.media.MediaFormat mOutputMediaFormat = null;
    private final AJMediaFormat mAJMediaFormat = new AJMediaFormat();
    private int mMcMode = 0;
    private long mHandler = 0;
    private int mPendingFlushCount = 0;
    private boolean mCodecIsClosed = false;
    private MediaCodecInfo mCodecInfo = null;
    private String mCodecType = null;
    private int mSupportAdaptivePlayBack = -1;
    private int mFixedMemcpyCrash = 0;
    private int mEnableSingleCodec = 0;

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        mSingleCodecLock = reentrantLock;
        mSingleCodecCond = reentrantLock.newCondition();
    }

    @CalledByNative
    public AJMediaCodec() {
        boolean z3 = false;
        if (!mIsInitDetected) {
            if (Util.HARDWARE.toLowerCase(Locale.US).startsWith("mt") && Util.SDK_INT < 26) {
                z3 = true;
            }
            mNeedByteVC1WorkAround = z3;
            if (isHisiByteVC1BlockList() || isMtkByteVC1BlockList()) {
                mIsByteVC1Blocklist = true;
            }
        }
        codecNeedsSetOutputSurfaceWorkaround();
        mIsInitDetected = true;
        AVLogger.InfoTrackLife(TAG, this, "JAJMediaCodec#^workaround:" + mDeviceNeedsSetOutputSurfaceWorkaround);
    }

    private static final native void _clearBufferIndex(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void _onEmptyBuffer(long j, int i7);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void _onError(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void _onFilledBuffer(long j, int i7, int i9, int i10, long j9, int i11);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void _onFormatChanged(long j, int i7, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16);

    private static final native void _setSurfaceCompleted(long j);

    public static int ceilDivide(int i7, int i9) {
        return ((i7 + i9) - 1) / i9;
    }

    private static boolean codecNeedsFlushWorkaround(String str) {
        int i7 = Util.SDK_INT;
        return i7 < 18 || (i7 == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) || (i7 == 19 && Util.MODEL.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str)));
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062 A[Catch: all -> 0x001c, TryCatch #0 {all -> 0x001c, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000e, B:10:0x0018, B:53:0x0090, B:15:0x0023, B:37:0x0064, B:52:0x008e, B:42:0x0075, B:45:0x007f, B:36:0x0062, B:22:0x003c, B:25:0x0046, B:28:0x0050, B:54:0x0092), top: B:59:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007f A[Catch: all -> 0x001c, TryCatch #0 {all -> 0x001c, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000e, B:10:0x0018, B:53:0x0090, B:15:0x0023, B:37:0x0064, B:52:0x008e, B:42:0x0075, B:45:0x007f, B:36:0x0062, B:22:0x003c, B:25:0x0046, B:28:0x0050, B:54:0x0092), top: B:59:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008e A[Catch: all -> 0x001c, TryCatch #0 {all -> 0x001c, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000e, B:10:0x0018, B:53:0x0090, B:15:0x0023, B:37:0x0064, B:52:0x008e, B:42:0x0075, B:45:0x007f, B:36:0x0062, B:22:0x003c, B:25:0x0046, B:28:0x0050, B:54:0x0092), top: B:59:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean codecNeedsSetOutputSurfaceWorkaround() {
        /*
            java.lang.Class<com.ss.ttm.player.AJMediaCodec> r0 = com.ss.ttm.player.AJMediaCodec.class
            monitor-enter(r0)
            boolean r1 = com.ss.ttm.player.AJMediaCodec.mEvaluatedDeviceNeedsSetOutputSurfaceWorkaround     // Catch: java.lang.Throwable -> L1c
            if (r1 != 0) goto L92
            int r1 = com.ss.ttm.utils.Util.SDK_INT     // Catch: java.lang.Throwable -> L1c
            r2 = 27
            r3 = 1
            if (r1 > r2) goto L1f
            java.lang.String r4 = "dangal"
            java.lang.String r5 = com.ss.ttm.utils.Util.DEVICE     // Catch: java.lang.Throwable -> L1c
            boolean r4 = r4.equals(r5)     // Catch: java.lang.Throwable -> L1c
            if (r4 == 0) goto L1f
            com.ss.ttm.player.AJMediaCodec.mDeviceNeedsSetOutputSurfaceWorkaround = r3     // Catch: java.lang.Throwable -> L1c
            goto L90
        L1c:
            r1 = move-exception
            goto L96
        L1f:
            if (r1 < r2) goto L23
            goto L90
        L23:
            java.lang.String r1 = com.ss.ttm.utils.Util.DEVICE     // Catch: java.lang.Throwable -> L1c
            int r2 = r1.hashCode()     // Catch: java.lang.Throwable -> L1c
            r4 = 99329(0x18401, float:1.3919E-40)
            r5 = 0
            r6 = 2
            r7 = -1
            if (r2 == r4) goto L50
            r4 = 3351335(0x332327, float:4.69622E-39)
            if (r2 == r4) goto L46
            r4 = 1865889110(0x6f373556, float:5.6700236E28)
            if (r2 == r4) goto L3c
            goto L5a
        L3c:
            java.lang.String r2 = "santoni"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Throwable -> L1c
            if (r1 == 0) goto L5a
            r1 = r6
            goto L5b
        L46:
            java.lang.String r2 = "mido"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Throwable -> L1c
            if (r1 == 0) goto L5a
            r1 = r3
            goto L5b
        L50:
            java.lang.String r2 = "deb"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Throwable -> L1c
            if (r1 == 0) goto L5a
            r1 = r5
            goto L5b
        L5a:
            r1 = r7
        L5b:
            if (r1 == 0) goto L62
            if (r1 == r3) goto L62
            if (r1 == r6) goto L62
            goto L64
        L62:
            com.ss.ttm.player.AJMediaCodec.mDeviceNeedsSetOutputSurfaceWorkaround = r3     // Catch: java.lang.Throwable -> L1c
        L64:
            java.lang.String r1 = com.ss.ttm.utils.Util.MODEL     // Catch: java.lang.Throwable -> L1c
            int r2 = r1.hashCode()     // Catch: java.lang.Throwable -> L1c
            r4 = 2006354(0x1e9d52, float:2.811501E-39)
            if (r2 == r4) goto L7f
            r4 = 2006367(0x1e9d5f, float:2.811519E-39)
            if (r2 == r4) goto L75
            goto L88
        L75:
            java.lang.String r2 = "AFTN"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Throwable -> L1c
            if (r1 == 0) goto L88
            r5 = r3
            goto L89
        L7f:
            java.lang.String r2 = "AFTA"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Throwable -> L1c
            if (r1 == 0) goto L88
            goto L89
        L88:
            r5 = r7
        L89:
            if (r5 == 0) goto L8e
            if (r5 == r3) goto L8e
            goto L90
        L8e:
            com.ss.ttm.player.AJMediaCodec.mDeviceNeedsSetOutputSurfaceWorkaround = r3     // Catch: java.lang.Throwable -> L1c
        L90:
            com.ss.ttm.player.AJMediaCodec.mEvaluatedDeviceNeedsSetOutputSurfaceWorkaround = r3     // Catch: java.lang.Throwable -> L1c
        L92:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1c
            boolean r0 = com.ss.ttm.player.AJMediaCodec.mDeviceNeedsSetOutputSurfaceWorkaround
            return r0
        L96:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1c
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttm.player.AJMediaCodec.codecNeedsSetOutputSurfaceWorkaround():boolean");
    }

    private void createDummySurface() {
        AVLogger.Debug(TAG, this, "create dummy surface");
        this.mDummySurface = DummySurface.newInstanceV17(false);
    }

    private static int getMaxInputSize(String str, int i7, int i9) {
        int iCeilDivide;
        int i10;
        if (i7 == -1 || i9 == -1) {
            return -1;
        }
        if (str.equals(MimeTypes.VIDEO_H263) || str.equals(MimeTypes.VIDEO_MP4V)) {
            iCeilDivide = i7 * i9;
            i10 = 2;
        } else if (!str.equals("video/avc")) {
            if (!str.equals(MimeTypes.VIDEO_VP8)) {
                if (!str.equals("video/hevc") && !str.equals(MimeTypes.VIDEO_VP9)) {
                    return -1;
                }
                iCeilDivide = i7 * i9;
                i10 = 4;
            }
            iCeilDivide = i7 * i9;
            i10 = 2;
        } else {
            if ("BRAVIA 4K 2015".equals(Util.MODEL)) {
                return -1;
            }
            iCeilDivide = ceilDivide(i7, 16) * ceilDivide(i9, 16) * 256;
            i10 = 2;
        }
        return (iCeilDivide * 3) / (i10 * 2);
    }

    public static String getProperty(String str, String str2) {
        try {
            try {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
            } catch (Exception e2) {
                e2.printStackTrace();
                return str2;
            }
        } catch (Throwable unused) {
            return str2;
        }
    }

    @TargetApi(19)
    private boolean isAdaptivePlaybackV19() {
        String str;
        MediaCodecInfo mediaCodecInfo = this.mCodecInfo;
        if (mediaCodecInfo != null && (str = this.mCodecType) != null) {
            try {
                return mediaCodecInfo.getCapabilitiesForType(str).isFeatureSupported("adaptive-playback");
            } catch (Exception unused) {
            }
        }
        return true;
    }

    private boolean isHisiByteVC1BlockList() {
        double d9;
        String property = getProperty("ro.board.platform", null);
        if (Util.SDK_INT != 26 || property == null) {
            return false;
        }
        if (!property.startsWith("kirin960") && !property.startsWith("hi3660")) {
            return false;
        }
        try {
            d9 = Double.parseDouble(getProperty(VERSION_PROPERTY, "0.0"));
        } catch (NumberFormatException unused) {
            AVLogger.Warn(TAG, this, "vendor property abnormal");
            d9 = 0.0d;
        }
        return d9 < FIX_VERSION;
    }

    @TargetApi(30)
    private int isLowLatencyDecode() {
        MediaCodecInfo mediaCodecInfo;
        String str;
        if (Build.VERSION.SDK_INT >= 30 && (mediaCodecInfo = this.mCodecInfo) != null && (str = this.mCodecType) != null) {
            try {
                return mediaCodecInfo.getCapabilitiesForType(str).isFeatureSupported("low-latency") ? 1 : 0;
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    private boolean isMtkByteVC1BlockList() {
        String lowerCase = Util.HARDWARE.toLowerCase(Locale.US);
        return lowerCase.startsWith("mt6763") || lowerCase.startsWith("mt6757") || lowerCase.startsWith("mt6739") || lowerCase.startsWith("mt6750");
    }

    private static void maybeSetCsdBuffers(android.media.MediaFormat mediaFormat, ByteBuffer byteBuffer, int i7) {
        if (byteBuffer == null) {
            return;
        }
        mediaFormat.setByteBuffer("csd-" + i7, byteBuffer);
    }

    private static void maybeSetInteger(android.media.MediaFormat mediaFormat, String str, int i7) {
        if (i7 != -1) {
            mediaFormat.setInteger(str, i7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onFlushCompleted(Runnable runnable) {
        synchronized (mAsyncLock) {
            try {
                if (this.mCodecIsClosed) {
                    return;
                }
                int i7 = this.mPendingFlushCount - 1;
                this.mPendingFlushCount = i7;
                if (i7 > 0) {
                    return;
                }
                if (i7 < 0) {
                    return;
                }
                _clearBufferIndex(this.mHandler);
                try {
                    runnable.run();
                } catch (Exception e2) {
                    if (e2 instanceof IllegalStateException) {
                        _onError(this.mHandler);
                    } else {
                        AVLogger.Warn(TAG, this, e2.toString());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSetSurfaceCompleted() {
        synchronized (mAsyncLock) {
            try {
                if (this.mCodecIsClosed) {
                    return;
                }
                AVLogger.Debug(TAG, this, "ttmn setSurfaceCompleted");
                _setSurfaceCompleted(this.mHandler);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void releaseCodec(MediaCodec mediaCodec) {
        ReentrantLock reentrantLock;
        ReentrantLock reentrantLock2;
        if (mediaCodec == null) {
            return;
        }
        try {
            mediaCodec.release();
            DummySurface dummySurface = this.mDummySurface;
            if (dummySurface != null) {
                dummySurface.release();
                this.mDummySurface = null;
            }
        } catch (Exception unused) {
            if (this.mDummySurface != null) {
                this.mDummySurface.release();
                this.mDummySurface = null;
            }
            if (this.mEnableSingleCodec == 1) {
                try {
                    reentrantLock2 = mSingleCodecLock;
                    reentrantLock2.lock();
                    mCodecInstanceNums--;
                    mSingleCodecCond.signal();
                } catch (Exception unused2) {
                    reentrantLock2 = mSingleCodecLock;
                } catch (Throwable th) {
                    mSingleCodecLock.unlock();
                    throw th;
                }
                reentrantLock2.unlock();
            }
        } catch (Throwable th2) {
            if (this.mDummySurface != null) {
                this.mDummySurface.release();
                this.mDummySurface = null;
            }
            if (this.mEnableSingleCodec == 1) {
                try {
                    reentrantLock = mSingleCodecLock;
                    reentrantLock.lock();
                    mCodecInstanceNums--;
                    mSingleCodecCond.signal();
                } catch (Exception unused3) {
                    reentrantLock = mSingleCodecLock;
                } catch (Throwable th3) {
                    mSingleCodecLock.unlock();
                    throw th3;
                }
                reentrantLock.unlock();
            }
            AVLogger.Debug(TAG, this, "codec release end");
            throw th2;
        }
        if (this.mEnableSingleCodec == 1) {
            try {
                reentrantLock2 = mSingleCodecLock;
                reentrantLock2.lock();
                mCodecInstanceNums--;
                mSingleCodecCond.signal();
            } catch (Exception unused4) {
                reentrantLock2 = mSingleCodecLock;
            } catch (Throwable th4) {
                mSingleCodecLock.unlock();
                throw th4;
            }
            reentrantLock2.unlock();
        }
        AVLogger.Debug(TAG, this, "codec release end");
    }

    @TargetApi(21)
    private int renderOutputBufferV21(int i7, long j) {
        try {
            this.mMediaCodec.releaseOutputBuffer(i7, j);
            return 0;
        } catch (Exception unused) {
            return -10000;
        }
    }

    @TargetApi(23)
    private int setOutputSurfaceV23(MediaCodec mediaCodec, Surface surface) {
        try {
            mediaCodec.setOutputSurface(surface);
            if (this.mMcMode != 1 || this.mFixedMemcpyCrash != 1) {
                return 0;
            }
            synchronized (mAsyncLock) {
                this.mAsyncHandler.post(new Runnable() { // from class: com.ss.ttm.player.AJMediaCodec.4
                    @Override // java.lang.Runnable
                    public void run() {
                        AJMediaCodec.this.onSetSurfaceCompleted();
                    }
                });
            }
            return 0;
        } catch (Exception e2) {
            handleCodecException(e2);
            AVLogger.Warn(TAG, this, "setoutputsurface failed = " + e2);
            DummySurface dummySurface = this.mDummySurface;
            if (dummySurface != null) {
                dummySurface.addEvent(surface != dummySurface ? 2 : 1);
            }
            return e2 instanceof IllegalArgumentException ? -10003 : -1;
        }
    }

    @CalledByNative
    private boolean supportSetSurface() {
        return !mDeviceNeedsSetOutputSurfaceWorkaround;
    }

    public boolean MTKByteVC1NeedWorkAround() {
        return mNeedByteVC1WorkAround;
    }

    @CalledByNative
    public void close() {
        AVLogger.Debug(TAG, this, "~JAJMediaCodec#{");
        if (this.mMediaCodec != null) {
            stop();
            final MediaCodec mediaCodec = this.mMediaCodec;
            this.mInputBuffers = null;
            this.mOutputBuffers = null;
            if (this.mMcMode != 1 || Util.SDK_INT < 23) {
                this.mMediaCodec = null;
            } else {
                synchronized (mAsyncLock) {
                    try {
                        HandlerThread handlerThread = this.mAsyncThread;
                        if (handlerThread != null) {
                            handlerThread.quit();
                        }
                        _clearBufferIndex(this.mHandler);
                        this.mCodecIsClosed = true;
                        this.mMediaCodec = null;
                    } finally {
                    }
                }
            }
            if (mEnableMediaCodecSyncClose > 0) {
                AVLogger.Debug(TAG, this, "sync releaseCodec");
                releaseCodec(mediaCodec);
            } else {
                try {
                    AVThreadPool.addTask(new Runnable() { // from class: com.ss.ttm.player.AJMediaCodec.2
                        @Override // java.lang.Runnable
                        public void run() {
                            AVLogger.Debug(AJMediaCodec.TAG, this, "start releaseCodec task");
                            AJMediaCodec.this.releaseCodec(mediaCodec);
                        }
                    });
                } catch (Throwable unused) {
                    AVLogger.Warn(TAG, this, "new thread failed");
                    releaseCodec(mediaCodec);
                }
            }
        }
        AVLogger.InfoTrackLife(TAG, this, "~JAJMediaCodec#}");
    }

    @CalledByNative
    public int configure(int i7, int i9, int i10, int i11, int i12, String str, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, Surface surface, boolean z3, boolean z7, int i13, int i14, boolean z10, int i15, boolean z11, boolean z12, int i16, int i17, int i18) {
        Surface surface2 = surface;
        int i19 = i13;
        int i20 = i14;
        AVLogger.Debug(TAG, this, "ttmn: configure =" + surface2 + ", surfaceConfigure =" + z3);
        int i21 = Util.SDK_INT;
        if (i21 >= 21 && setCallback(this.mMcMode) == -1) {
            return -1;
        }
        android.media.MediaFormat mediaFormat = new android.media.MediaFormat();
        mediaFormat.setString("mime", str);
        maybeSetInteger(mediaFormat, "width", i7);
        maybeSetInteger(mediaFormat, "height", i9);
        if (i19 != -1 && i20 != -1) {
            if (i19 <= i7) {
                i19 = i7;
            }
            maybeSetInteger(mediaFormat, "max-width", i19);
            if (i20 <= i9) {
                i20 = i9;
            }
            maybeSetInteger(mediaFormat, "max-height", i20);
        }
        maybeSetInteger(mediaFormat, MediaFormat.KEY_SAMPLE_RATE, i11);
        maybeSetInteger(mediaFormat, MediaFormat.KEY_CHANNEL_COUNT, i12);
        AVLogger.Debug(TAG, this, "format  = " + mediaFormat);
        int maxInputSize = getMaxInputSize(str, i7, i9);
        AVLogger.Debug(TAG, this, "max input = " + maxInputSize);
        maybeSetInteger(mediaFormat, "max-input-size", maxInputSize);
        maybeSetCsdBuffers(mediaFormat, byteBuffer, 0);
        maybeSetCsdBuffers(mediaFormat, byteBuffer2, 1);
        maybeSetCsdBuffers(mediaFormat, byteBuffer3, 2);
        if (z3) {
            if (i21 >= 21) {
                maybeSetInteger(mediaFormat, "rotation-degrees", i10);
            }
            if ((surface2 == null || !surface.isValid()) && this.mDummySurface == null && i21 >= 23 && !mDeviceNeedsSetOutputSurfaceWorkaround) {
                AVLogger.Debug(TAG, this, "create dummy surface");
                createDummySurface();
                surface2 = this.mDummySurface;
            }
            if (surface2 == null) {
                this.mExceptionInfo = "Error: configure with null surface";
                return -10003;
            }
        }
        if (i21 >= 23 && z7) {
            mediaFormat.setInteger(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, 0);
        }
        if (z10) {
            VendorQTI.setupVpp(mediaFormat, i15);
        }
        if (z11) {
            VendorQTI.debugEffect(mediaFormat);
        }
        if (z12) {
            VendorQTI.enableLowLatency(mediaFormat);
        }
        if (i18 > 0 && isLowLatencyDecode() > 0) {
            AVLogger.Debug(TAG, this, "low latency works.");
            maybeSetInteger(mediaFormat, "low-latency", 1);
        }
        if (i17 > 0 && i16 >= 0) {
            String dolbyCodecs = MediaCodecUtil.getDolbyCodecs(i16, i17);
            AVLogger.Debug(TAG, this, "dv codecs = " + dolbyCodecs);
            Pair<Integer, Integer> dolbyVisionProfileAndLevel = MediaCodecUtil.getDolbyVisionProfileAndLevel(dolbyCodecs, dolbyCodecs != null ? dolbyCodecs.split("\\.") : null);
            if (dolbyVisionProfileAndLevel != null) {
                AVLogger.Debug(TAG, this, "dv profile & level  = " + dolbyVisionProfileAndLevel.toString());
                maybeSetInteger(mediaFormat, Scopes.PROFILE, ((Integer) dolbyVisionProfileAndLevel.first).intValue());
            }
        }
        try {
            this.mMediaCodec.configure(mediaFormat, surface2, (MediaCrypto) null, 0);
            return 0;
        } catch (Exception e2) {
            handleCodecException(e2);
            AVLogger.Debug(TAG, this, "configure failed = " + this.mMediaCodec + ", ex=" + e2.toString());
            return e2 instanceof IllegalArgumentException ? -10003 : -1;
        }
    }

    @CalledByNative
    public int createByCodecName(String str) {
        AVLogger.Debug(TAG, this, "createByCodecName = " + str);
        try {
            if (this.mEnableSingleCodec != 1) {
                this.mMediaCodec = MediaCodec.createByCodecName(str);
                return 0;
            }
            try {
                ReentrantLock reentrantLock = mSingleCodecLock;
                reentrantLock.lock();
                if (mCodecInstanceNums > 0) {
                    mSingleCodecCond.await(3000L, TimeUnit.MILLISECONDS);
                }
                if (mCodecInstanceNums > 0) {
                    AVLogger.Warn(TAG, this, "already create a media codec");
                    reentrantLock.unlock();
                    return -1;
                }
                this.mMediaCodec = MediaCodec.createByCodecName(str);
                mCodecInstanceNums++;
                reentrantLock.unlock();
                return 0;
            } catch (Throwable th) {
                mSingleCodecLock.unlock();
                throw th;
            }
        } catch (Exception e2) {
            handleCodecException(e2);
            AVLogger.Debug(TAG, this, "createByCodecName fail = " + e2.toString());
            return -1;
        }
    }

    @CalledByNative
    @TargetApi(23)
    public void decodeFRC(int i7) {
        if (this.mMediaCodec == null || !this.mInputBuffersValid || Util.SDK_INT < 23) {
            return;
        }
        AVLogger.Debug(TAG, this, "frc level = " + i7);
        Bundle bundle = new Bundle();
        bundle.putInt("vivo.video-dec.dynamic-frc", i7);
        try {
            this.mMediaCodec.setParameters(bundle);
        } catch (Exception e2) {
            AVLogger.Warn(TAG, this, "setParameters failed ret = " + e2);
        }
    }

    @CalledByNative
    public int dequeueInputBuffer(long j) {
        try {
            return this.mMediaCodec.dequeueInputBuffer(j);
        } catch (Exception e2) {
            AVLogger.Debug(TAG, this, "dequeueInputBuffer failed, exception: " + e2);
            return handleCodecException(e2);
        }
    }

    @CalledByNative
    public int flush() {
        AVLogger.Debug(TAG, this, "flush");
        try {
            this.mMediaCodec.flush();
            if (this.mMcMode == 1) {
                synchronized (mAsyncLock) {
                    this.mPendingFlushCount++;
                    this.mAsyncHandler.post(new Runnable() { // from class: com.ss.ttm.player.AJMediaCodec.3
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                if (AJMediaCodec.this.mMediaCodec != null) {
                                    AJMediaCodec.this.onFlushCompleted(new Runnable() { // from class: com.ss.ttm.player.AJMediaCodec.3.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            if (AJMediaCodec.this.mMediaCodec != null) {
                                                AJMediaCodec.this.mMediaCodec.start();
                                            }
                                        }
                                    });
                                }
                            } catch (Exception unused) {
                            }
                        }
                    });
                }
            }
            AVLogger.Debug(TAG, this, "flush done");
            return 0;
        } catch (Exception unused) {
            return -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00e8 A[Catch: all -> 0x006a, TryCatch #0 {all -> 0x006a, blocks: (B:19:0x0058, B:21:0x0060, B:26:0x006d, B:28:0x0075, B:31:0x007e, B:33:0x0084, B:37:0x0090, B:39:0x0096, B:41:0x00a1, B:116:0x01f6, B:44:0x00c3, B:46:0x00cb, B:49:0x00d4, B:55:0x00e8, B:58:0x00f0, B:60:0x00f4, B:115:0x01f1, B:63:0x00fe, B:65:0x0104, B:67:0x010c, B:69:0x0114, B:70:0x0119, B:72:0x011f, B:74:0x0127, B:76:0x012f, B:77:0x0134, B:80:0x013c, B:82:0x015a, B:84:0x0162, B:86:0x016a, B:88:0x0172, B:90:0x017a, B:92:0x0182, B:95:0x018b, B:97:0x0193, B:100:0x019a, B:103:0x01a1, B:106:0x01a8, B:108:0x01d4, B:110:0x01da, B:113:0x01e6, B:114:0x01ee, B:52:0x00de, B:40:0x009d, B:117:0x01fb, B:119:0x0201, B:122:0x0204, B:123:0x020f, B:125:0x0215, B:128:0x0223, B:129:0x022f, B:34:0x0089, B:131:0x0231, B:132:0x0238), top: B:137:0x0058, inners: #1 }] */
    @com.ss.ttm.player.CalledByNative
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String getBestCodecName(java.lang.String r17) {
        /*
            Method dump skipped, instruction units count: 573
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttm.player.AJMediaCodec.getBestCodecName(java.lang.String):java.lang.String");
    }

    @CalledByNative
    public int getChannelCount() {
        android.media.MediaFormat mediaFormat = this.mOutputMediaFormat;
        if (mediaFormat != null) {
            try {
                return mediaFormat.getInteger(MediaFormat.KEY_CHANNEL_COUNT);
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    @CalledByNative
    public int getColorFormat() {
        android.media.MediaFormat mediaFormat = this.mOutputMediaFormat;
        if (mediaFormat != null) {
            try {
                int integer = mediaFormat.getInteger("color-format");
                return (integer == 21 || integer == 2130706688 || integer == 2141391872) ? 3 : 0;
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    @CalledByNative
    public int getColorTransfer() {
        android.media.MediaFormat mediaFormat = this.mOutputMediaFormat;
        if (mediaFormat != null) {
            try {
                int integer = mediaFormat.getInteger("color-transfer");
                if (integer != 6) {
                    return integer != 7 ? 0 : 18;
                }
                return 16;
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    @CalledByNative
    public String getErrorInfo() {
        return this.mExceptionInfo;
    }

    @CalledByNative
    public int getFormatHeight() {
        android.media.MediaFormat mediaFormat = this.mOutputMediaFormat;
        if (mediaFormat != null) {
            try {
                return (mediaFormat.containsKey(KEY_CROP_RIGHT) && this.mOutputMediaFormat.containsKey(KEY_CROP_LEFT) && this.mOutputMediaFormat.containsKey(KEY_CROP_BOTTOM) && this.mOutputMediaFormat.containsKey(KEY_CROP_TOP)) ? (this.mOutputMediaFormat.getInteger(KEY_CROP_BOTTOM) - this.mOutputMediaFormat.getInteger(KEY_CROP_TOP)) + 1 : this.mOutputMediaFormat.getInteger("height");
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    @CalledByNative
    public int getFormatWidth() {
        android.media.MediaFormat mediaFormat = this.mOutputMediaFormat;
        if (mediaFormat != null) {
            try {
                return (mediaFormat.containsKey(KEY_CROP_RIGHT) && this.mOutputMediaFormat.containsKey(KEY_CROP_LEFT) && this.mOutputMediaFormat.containsKey(KEY_CROP_BOTTOM) && this.mOutputMediaFormat.containsKey(KEY_CROP_TOP)) ? (this.mOutputMediaFormat.getInteger(KEY_CROP_RIGHT) - this.mOutputMediaFormat.getInteger(KEY_CROP_LEFT)) + 1 : this.mOutputMediaFormat.getInteger("width");
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    @CalledByNative
    @TargetApi(21)
    public ByteBuffer getInputBuffer(int i7) {
        if (this.mInputBuffersValid) {
            try {
                return this.mMediaCodec.getInputBuffer(i7);
            } catch (Exception e2) {
                AVLogger.Error(TAG, this, "getInputBuffer failed, exception: " + e2);
            }
        }
        return null;
    }

    @CalledByNative
    public ByteBuffer[] getInputBuffers() {
        if (this.mInputBuffersValid) {
            return this.mInputBuffers;
        }
        return null;
    }

    @CalledByNative
    public int getOSVerion() {
        return Util.SDK_INT;
    }

    @CalledByNative
    public int getSampleRate() {
        android.media.MediaFormat mediaFormat = this.mOutputMediaFormat;
        if (mediaFormat != null) {
            try {
                return mediaFormat.getInteger(MediaFormat.KEY_SAMPLE_RATE);
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    @CalledByNative
    public int getSliceHeight() {
        android.media.MediaFormat mediaFormat = this.mOutputMediaFormat;
        if (mediaFormat != null) {
            try {
                return mediaFormat.getInteger("slice-height");
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    @CalledByNative
    public int getStride() {
        android.media.MediaFormat mediaFormat = this.mOutputMediaFormat;
        if (mediaFormat != null) {
            try {
                return mediaFormat.getInteger("stride");
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    public int handleCodecException(Exception exc) {
        this.mExceptionInfo = exc.toString();
        return Util.SDK_INT >= 21 ? handleCodecExceptionV21(exc) : exc instanceof IllegalStateException ? -10002 : -10000;
    }

    @TargetApi(21)
    public int handleCodecExceptionV21(Exception exc) {
        if (exc instanceof MediaCodec.CodecException) {
            MediaCodec.CodecException codecException = (MediaCodec.CodecException) exc;
            if (Util.SDK_INT >= 23) {
                AVLogger.Debug(TAG, this, "exception codecExc isRecoverable: " + codecException.isRecoverable() + ", errorcode: " + codecException.getErrorCode());
                if (!codecException.isRecoverable() && codecException.getErrorCode() != 1100 && codecException.getErrorCode() != 1101) {
                    return -10001;
                }
            } else {
                AVLogger.Debug(TAG, this, "exception codecExc isRecoverable: " + codecException.isRecoverable());
                if (!codecException.isRecoverable()) {
                    return -10001;
                }
            }
        }
        return exc instanceof IllegalStateException ? -10002 : -10000;
    }

    @CalledByNative
    public int isAdaptivePlayback() {
        int i7 = this.mSupportAdaptivePlayBack;
        if (i7 != -1) {
            return i7;
        }
        this.mSupportAdaptivePlayBack = isAdaptivePlaybackV19() ? 1 : 0;
        if ("Q7-G1".equals(Build.MODEL) && "kunlun".equals(Build.HARDWARE)) {
            "GK6323V100C".equals(Build.BOARD);
        }
        return this.mSupportAdaptivePlayBack;
    }

    public int open(int i7, int i9, int i10, String str, String str2, ByteBuffer byteBuffer, Surface surface) {
        StringBuilder sbP = a.p(i10, "open, rotation = ", "; codecName = ", str, "; codecType =");
        sbP.append(str2);
        AVLogger.Debug(TAG, this, sbP.toString());
        try {
            this.mMediaCodec = MediaCodec.createByCodecName(str);
            AVLogger.Debug(TAG, this, "configure mediacodec");
            android.media.MediaFormat mediaFormat = new android.media.MediaFormat();
            mediaFormat.setString("mime", str2);
            maybeSetInteger(mediaFormat, "width", i7);
            maybeSetInteger(mediaFormat, "height", i9);
            if (byteBuffer != null) {
                mediaFormat.setByteBuffer("csd-0", byteBuffer);
            }
            if (surface != null && Util.SDK_INT >= 21) {
                maybeSetInteger(mediaFormat, "rotation-degrees", i10);
            }
            try {
                this.mMediaCodec.configure(mediaFormat, surface, (MediaCrypto) null, 0);
                AVLogger.Debug(TAG, this, "mediacodec start");
                try {
                    this.mMediaCodec.start();
                    this.mInputBuffers = this.mMediaCodec.getInputBuffers();
                    this.mInputBuffersValid = true;
                    Locale locale = Locale.US;
                    AVLogger.Debug(TAG, this, a.e(i7, i9, "open() input params. width:", ",height:"));
                    return 0;
                } catch (Exception e2) {
                    AVLogger.Debug(TAG, this, e2.toString());
                    return -1;
                }
            } catch (Exception e10) {
                AVLogger.Debug(TAG, this, e10.toString());
                return -1;
            }
        } catch (Exception e11) {
            AVLogger.Debug(TAG, this, e11.toString());
            return -1;
        }
    }

    @CalledByNative
    public int queueInputBuffer(int i7, int i9, int i10, long j, int i11) {
        try {
            this.mMediaCodec.queueInputBuffer(i7, i9, i10, j, i11);
            return 0;
        } catch (Exception e2) {
            AVLogger.Debug(TAG, this, "queueInputBuffer failed, exception: " + e2);
            return handleCodecException(e2);
        }
    }

    @CalledByNative
    public int read(AJMediaCodecFrame aJMediaCodecFrame, long j) {
        while (true) {
            try {
                int iDequeueOutputBuffer = this.mMediaCodec.dequeueOutputBuffer(this.mBufferInfo, j);
                if (iDequeueOutputBuffer >= 0) {
                    aJMediaCodecFrame.data = this.mOutputBuffers[iDequeueOutputBuffer];
                    MediaCodec.BufferInfo bufferInfo = this.mBufferInfo;
                    aJMediaCodecFrame.pts = bufferInfo.presentationTimeUs;
                    aJMediaCodecFrame.index = iDequeueOutputBuffer;
                    aJMediaCodecFrame.size = bufferInfo.size;
                    aJMediaCodecFrame.flags = bufferInfo.flags;
                    return 0;
                }
                if (iDequeueOutputBuffer != -3) {
                    if (iDequeueOutputBuffer != -2) {
                        if (iDequeueOutputBuffer != -1) {
                            AVLogger.Error(TAG, this, "error, idx = " + iDequeueOutputBuffer);
                        }
                        return -1;
                    }
                    AVLogger.Debug(TAG, this, "INFO_OUTPUT_FORMAT_CHANGED");
                    try {
                        this.mOutputMediaFormat = this.mMediaCodec.getOutputFormat();
                        if (this.mOutputBuffers == null) {
                            try {
                                this.mOutputBuffers = this.mMediaCodec.getOutputBuffers();
                            } catch (Exception e2) {
                                AVLogger.Debug(TAG, this, "getOutputBuffers e = " + e2);
                                return handleCodecException(e2);
                            }
                        }
                        return iDequeueOutputBuffer;
                    } catch (Exception e10) {
                        AVLogger.Debug(TAG, this, "getOutputFormat e =" + e10);
                        return handleCodecException(e10);
                    }
                }
                AVLogger.Debug(TAG, this, "INFO_OUTPUT_BUFFERS_CHANGED");
                try {
                    this.mOutputBuffers = this.mMediaCodec.getOutputBuffers();
                } catch (Exception e11) {
                    AVLogger.Debug(TAG, this, "getOutputBuffers e = " + e11);
                    return handleCodecException(e11);
                }
            } catch (Exception e12) {
                AVLogger.Debug(TAG, this, "dequeueOutputBuffer e :" + e12);
                return handleCodecException(e12);
            }
        }
    }

    @CalledByNative
    public int releaseBuffer(int i7, boolean z3, long j) {
        if (Util.SDK_INT >= 21 && z3) {
            return renderOutputBufferV21(i7, j);
        }
        try {
            this.mMediaCodec.releaseOutputBuffer(i7, z3);
            return 0;
        } catch (Exception e2) {
            return handleCodecException(e2);
        }
    }

    @TargetApi(21)
    public int setCallback(int i7) {
        AVLogger.Debug(TAG, this, "ttmn: set callback func.");
        if (i7 == 0) {
            return 0;
        }
        try {
            MediaCodec.Callback callback = new MediaCodec.Callback() { // from class: com.ss.ttm.player.AJMediaCodec.1
                @Override // android.media.MediaCodec.Callback
                public void onError(@NonNull MediaCodec mediaCodec, @NonNull MediaCodec.CodecException codecException) {
                    AVLogger.Error(AJMediaCodec.TAG, this, "ttmn: " + codecException);
                    synchronized (AJMediaCodec.mAsyncLock) {
                        try {
                            if (AJMediaCodec.this.mCodecIsClosed) {
                                return;
                            }
                            AJMediaCodec._onError(AJMediaCodec.this.mHandler);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }

                @Override // android.media.MediaCodec.Callback
                public void onInputBufferAvailable(@NonNull MediaCodec mediaCodec, int i9) {
                    if (mediaCodec == AJMediaCodec.this.mMediaCodec) {
                        synchronized (AJMediaCodec.mAsyncLock) {
                            try {
                                if (AJMediaCodec.this.mCodecIsClosed) {
                                    return;
                                }
                                AJMediaCodec._onEmptyBuffer(AJMediaCodec.this.mHandler, i9);
                            } finally {
                            }
                        }
                    }
                }

                @Override // android.media.MediaCodec.Callback
                public void onOutputBufferAvailable(@NonNull MediaCodec mediaCodec, int i9, @NonNull MediaCodec.BufferInfo bufferInfo) {
                    if (mediaCodec == AJMediaCodec.this.mMediaCodec) {
                        synchronized (AJMediaCodec.mAsyncLock) {
                            try {
                                if (AJMediaCodec.this.mCodecIsClosed) {
                                    return;
                                }
                                AJMediaCodec._onFilledBuffer(AJMediaCodec.this.mHandler, i9, bufferInfo.offset, bufferInfo.size, bufferInfo.presentationTimeUs, bufferInfo.flags);
                            } finally {
                            }
                        }
                    }
                }

                @Override // android.media.MediaCodec.Callback
                public void onOutputFormatChanged(@NonNull MediaCodec mediaCodec, @NonNull android.media.MediaFormat mediaFormat) {
                    int i9;
                    int i10;
                    AJMediaCodec.this.mOutputMediaFormat = mediaFormat;
                    if (mediaFormat != null) {
                        try {
                            String string = mediaFormat.getString("mime");
                            if (string.startsWith("video")) {
                                boolean z3 = mediaFormat.containsKey(AJMediaCodec.KEY_CROP_RIGHT) && mediaFormat.containsKey(AJMediaCodec.KEY_CROP_LEFT) && mediaFormat.containsKey(AJMediaCodec.KEY_CROP_BOTTOM) && mediaFormat.containsKey(AJMediaCodec.KEY_CROP_TOP);
                                AJMediaCodec.this.mAJMediaFormat.width = z3 ? (mediaFormat.getInteger(AJMediaCodec.KEY_CROP_RIGHT) - mediaFormat.getInteger(AJMediaCodec.KEY_CROP_LEFT)) + 1 : mediaFormat.getInteger("width");
                                AJMediaCodec.this.mAJMediaFormat.height = z3 ? (mediaFormat.getInteger(AJMediaCodec.KEY_CROP_BOTTOM) - mediaFormat.getInteger(AJMediaCodec.KEY_CROP_TOP)) + 1 : mediaFormat.getInteger("height");
                                int integer = mediaFormat.containsKey("color-format") ? mediaFormat.getInteger("color-format") : 0;
                                if (integer == 21 || integer == 2130706688 || integer == 2141391872) {
                                    AJMediaCodec.this.mAJMediaFormat.colorFormat = 3;
                                } else {
                                    AJMediaCodec.this.mAJMediaFormat.colorFormat = 0;
                                }
                                int integer2 = mediaFormat.containsKey("color-transfer") ? mediaFormat.getInteger("color-transfer") : 0;
                                if (integer2 == 6) {
                                    i10 = 0;
                                    AJMediaCodec.this.mAJMediaFormat.colorTrans = 16;
                                } else if (integer2 != 7) {
                                    i10 = 0;
                                    AJMediaCodec.this.mAJMediaFormat.colorTrans = 0;
                                } else {
                                    i10 = 0;
                                    AJMediaCodec.this.mAJMediaFormat.colorTrans = 18;
                                }
                                AJMediaCodec.this.mAJMediaFormat.sliceHeight = mediaFormat.containsKey("slice-height") ? mediaFormat.getInteger("slice-height") : i10;
                                AJMediaCodec.this.mAJMediaFormat.stride = mediaFormat.containsKey("stride") ? mediaFormat.getInteger("stride") : i10;
                            } else {
                                i10 = 0;
                            }
                            if (string.startsWith("audio")) {
                                AJMediaCodec.this.mAJMediaFormat.sampleRate = mediaFormat.containsKey(MediaFormat.KEY_SAMPLE_RATE) ? mediaFormat.getInteger(MediaFormat.KEY_SAMPLE_RATE) : i10;
                                AJMediaCodec.this.mAJMediaFormat.channelCount = mediaFormat.containsKey(MediaFormat.KEY_CHANNEL_COUNT) ? mediaFormat.getInteger(MediaFormat.KEY_CHANNEL_COUNT) : i10;
                            }
                        } catch (Exception unused) {
                            AJMediaCodec.this.mAJMediaFormat.reset();
                            AJMediaCodec._onFormatChanged(AJMediaCodec.this.mHandler, -1, 0, 0, 0, 0, 0, 0, 0, 0);
                            i9 = -1;
                        }
                    } else {
                        i10 = 0;
                    }
                    i9 = i10;
                    AJMediaCodec._onFormatChanged(AJMediaCodec.this.mHandler, i9, AJMediaCodec.this.mAJMediaFormat.width, AJMediaCodec.this.mAJMediaFormat.height, AJMediaCodec.this.mAJMediaFormat.sampleRate, AJMediaCodec.this.mAJMediaFormat.channelCount, AJMediaCodec.this.mAJMediaFormat.colorFormat, AJMediaCodec.this.mAJMediaFormat.colorTrans, AJMediaCodec.this.mAJMediaFormat.sliceHeight, AJMediaCodec.this.mAJMediaFormat.stride);
                }
            };
            if (Util.SDK_INT < 23) {
                this.mMediaCodec.setCallback(callback);
                this.mAsyncHandler = new Handler(Looper.getMainLooper());
            } else {
                AVLogger.d("ttmn", "create async thread");
                HandlerThread handlerThread = new HandlerThread("mc_async");
                this.mAsyncThread = handlerThread;
                handlerThread.start();
                Handler handler = new Handler(this.mAsyncThread.getLooper());
                this.mAsyncHandler = handler;
                this.mMediaCodec.setCallback(callback, handler);
            }
            AVLogger.Debug(TAG, this, "ttmn: success to set callback func.");
            return 0;
        } catch (Exception unused) {
            AVLogger.Error(TAG, this, "ttmn: failed to set callback");
            return -1;
        }
    }

    @CalledByNative
    public void setEnableMediaCodecSyncClose(int i7) {
        mEnableMediaCodecSyncClose = i7;
    }

    @CalledByNative
    public void setEnableVC1BlockList(int i7) {
        mIsByteVC1BlocklistEnable = i7;
    }

    @CalledByNative
    public void setHandler(long j) {
        AVLogger.Debug(TAG, this, "ttmn: setHandler " + j);
        this.mHandler = j;
    }

    @CalledByNative
    public void setMode(int i7, int i9) {
        AVLogger.Debug(TAG, this, a.e(i7, i9, "ttmn: mode ", ", memcpyCrash "));
        this.mMcMode = i7;
        this.mFixedMemcpyCrash = i9;
    }

    @CalledByNative
    public int setOutputSurface(Surface surface) {
        AVLogger.Debug(TAG, this, "setoutput surface = " + surface);
        if (mDeviceNeedsSetOutputSurfaceWorkaround || !this.mInputBuffersValid) {
            return -1;
        }
        if (surface == null) {
            if (this.mDummySurface == null) {
                createDummySurface();
            }
            surface = this.mDummySurface;
            AVLogger.Debug(TAG, this, "use dummy surface");
        }
        AVLogger.Debug(TAG, this, "setoutputSurface = " + surface);
        return setOutputSurfaceV23(this.mMediaCodec, surface);
    }

    @CalledByNative
    public void setSingleCodec(int i7) {
        AVLogger.Debug(TAG, this, "ttmn: EnableSingleCodec " + i7);
        this.mEnableSingleCodec = i7;
    }

    @CalledByNative
    @TargetApi(23)
    public void speedEnhance(float f5) {
        if (this.mMediaCodec == null || !this.mInputBuffersValid || Util.SDK_INT < 23 || f5 <= 30.0f) {
            return;
        }
        AVLogger.Debug(TAG, this, "rate " + f5);
        Bundle bundle = new Bundle();
        bundle.putFloat("operating-rate", f5);
        try {
            this.mMediaCodec.setParameters(bundle);
        } catch (Exception e2) {
            AVLogger.Warn(TAG, this, "setParameters failed ret = " + e2);
        }
    }

    @CalledByNative
    public int start() {
        AVLogger.Debug(TAG, this, "start");
        try {
            this.mMediaCodec.start();
            if (this.mMcMode == 0) {
                this.mInputBuffers = this.mMediaCodec.getInputBuffers();
                if (Util.SDK_INT >= 21) {
                    this.mOutputBuffers = this.mMediaCodec.getOutputBuffers();
                }
            } else {
                this.mInputBuffers = null;
                this.mOutputBuffers = null;
            }
            this.mInputBuffersValid = true;
            this.mBufferInfo = new MediaCodec.BufferInfo();
            AVLogger.Debug(TAG, this, "start end");
            return 0;
        } catch (Exception e2) {
            handleCodecException(e2);
            return -1;
        }
    }

    @CalledByNative
    public int stop() {
        if (this.mInputBuffersValid) {
            AVLogger.Debug(TAG, this, "stop");
            try {
                this.mInputBuffersValid = false;
                this.mMediaCodec.stop();
            } catch (Exception unused) {
                AVLogger.Debug(TAG, this, "mediacodec stop exception");
                return -1;
            }
        }
        return 0;
    }

    @CalledByNative
    public int vendorOppoHWEnable() {
        if (Util.BARND.equals(RomUtils.ROM_OPPO)) {
            String property = getProperty(VENDOR_OPPO_PROPERTY, "1");
            AVLogger.Debug(TAG, this, "oppo property = " + property);
            try {
                return Integer.parseInt(property);
            } catch (NumberFormatException unused) {
                AVLogger.Warn(TAG, this, "vendor oppo property abnormal");
            }
        }
        return 1;
    }

    @CalledByNative
    public int write(AJMediaCodecFrame aJMediaCodecFrame) {
        if (aJMediaCodecFrame == null || aJMediaCodecFrame.data == null) {
            AVLogger.Debug(TAG, this, "buffer is nullpoint");
            return -1;
        }
        try {
            int iDequeueInputBuffer = this.mMediaCodec.dequeueInputBuffer(INPUT_TIMEOUT_US);
            if (iDequeueInputBuffer < 0) {
                return iDequeueInputBuffer == -1 ? 4 : -1;
            }
            this.mInputBuffers[iDequeueInputBuffer].put(aJMediaCodecFrame.data);
            this.mMediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, aJMediaCodecFrame.size, aJMediaCodecFrame.pts, 0);
            return 0;
        } catch (Exception e2) {
            AVLogger.Error(TAG, this, "write meet exception =" + e2);
            return -1;
        }
    }
}
