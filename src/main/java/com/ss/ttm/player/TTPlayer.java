package com.ss.ttm.player;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.ImageReader;
import android.os.Handler;
import android.os.RemoteException;
import android.view.Surface;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttm.utils.AVLogger;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class TTPlayer {
    private static final String TAG = "TTPlayerJava";
    private static String mAppPath = null;
    private static String mCachePath = null;
    private static String mCrashPath = null;
    private static ILibraryLoader mDebugLibLoader = new DefaultLibraryLoader(true);
    private static boolean mIsIPCPlayer = false;
    private static boolean mSetLibraryLoader = false;
    private static int mSupportSampleRateNB;
    private static int[] mSupportSampleRates;
    private static String playerLibName;
    private Context mContext;
    private FrameMetadataListener mFrameMetadataListener;
    private long mHandle;
    private long mId;

    @Keep
    private long mMediaDataSource;
    private IPlayerNotifyer mNotifyer;
    private MediaPlayer.OnScreenshotListener mScreenshotListener;
    private StrategyParamsTransport mStrategyParamsTransport;
    private int mTracker = 0;

    public static class DefaultLibraryLoader implements ILibraryLoader {
        boolean mLoadLibraryPath;

        public DefaultLibraryLoader(boolean z3) {
            this.mLoadLibraryPath = z3;
        }

        @Override // com.ss.ttm.player.ILibraryLoader
        @SuppressLint({"UnsafeDynamicallyLoadedCode"})
        public boolean onLoadNativeLibs(List<String> list) {
            for (String str : list) {
                try {
                    if (this.mLoadLibraryPath) {
                        System.load(str);
                    } else {
                        System.loadLibrary(str);
                    }
                } catch (Throwable th) {
                    AVLogger.Error(TTPlayer.TAG, this, "load lib failed = " + th.getMessage());
                    return false;
                }
            }
            return true;
        }
    }

    static {
        playerLibName = "";
        synchronized (TTPlayer.class) {
            try {
                TTPlayerLibLoader.loadLibrary();
                playerLibName = TTPlayerLibLoader.getPlayerLibName();
                try {
                    detectAudioFormat();
                } catch (UnsatisfiedLinkError e2) {
                    String errorInfo = TTPlayerLibLoader.getErrorInfo();
                    if (errorInfo == null) {
                        throw e2;
                    }
                    throw new UnsatisfiedLinkError(errorInfo);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public TTPlayer(Context context, long j, int i7, int i9) throws Exception {
        this.mContext = context;
        create(j, i7, i9);
    }

    private static final native void _close(long j);

    private final native long _create(Context context, int i7, int i9, int i10, String str);

    private static final native String _getAppPath();

    private static final native int _getCurrentPosition(long j);

    private static final native long _getDemuxerFactory(int i7);

    private static final native double _getDoubleValue(long j, int i7, double d9);

    private static final native int _getDuration(long j);

    private static final native float _getFloatValue(long j, int i7, float f5);

    private static final native int _getIntValue(long j, int i7, int i9);

    private static final native Object _getJObjectValue(long j, int i7);

    private static final native long _getLongValue(long j, int i7, long j9);

    private static final native Object[] _getStreamInfo(long j);

    private static final native String _getStringValue(long j, int i7);

    private static final native String _getSubtitleContent(long j, int i7);

    private static final native int _getVideoHeight(long j);

    private static final native int _getVideoWidth(long j);

    private static final native int _isLooping(long j);

    private static final native int _isPlaying(long j);

    private static final native void _mouseEvent(long j, int i7, int i9, int i10);

    private static final native int _pause(long j);

    private static final native int _prepare(long j);

    private static final native void _prevClose(long j);

    private static final native int _registerNativeMdl(long j);

    private static final native void _registerPlayerInfo();

    private static final native void _release(long j);

    private static final native int _reset(long j);

    private static final native void _rotateCamera(long j, float f5, float f10);

    private static final native int _seek(long j, int i7);

    private static final native int _seek2(long j, int i7, int i9);

    private static final native void _setABRStrategy(long j, ABRStrategy aBRStrategy);

    private static final native void _setAIBarrageInfo(long j, MaskInfo maskInfo);

    private static final native void _setAudioProcessor(long j, AudioProcessor audioProcessor);

    private static final native void _setDataSource(long j, IMediaDataSource iMediaDataSource);

    private static final native void _setDataSource(long j, String str);

    private static final native void _setDataSourceFd(long j, int i7);

    private static final native int _setDoubleValue(long j, int i7, double d9);

    private static final native int _setFloatValue(long j, int i7, float f5);

    private static final native int _setFloatValueArray(long j, int[] iArr, float[] fArr);

    private static final native void _setGlobalIntForKey(int i7, int i9);

    private static final native int _setIntValue(long j, int i7, int i9);

    private static final native int _setIntValueArray(long j, int[] iArr, int[] iArr2);

    private static final native void _setLoadControl(long j, LoadControl loadControl);

    private static final native int _setLongValue(long j, int i7, long j9);

    private static final native int _setLongValueArray(long j, int[] iArr, long[] jArr);

    private static final native void _setLooping(long j, int i7);

    private static final native void _setMaskInfo(long j, MaskInfo maskInfo);

    private static final native void _setMediaTransport(long j, MediaTransport mediaTransport);

    private static final native int _setStringValue(long j, int i7, String str);

    private static final native int _setStringValueArray(long j, int[] iArr, String[] strArr);

    private static final native void _setSubInfo(long j, SubInfo subInfo);

    private static final native void _setSupportFormatNB(int i7);

    private static final native void _setSupprotSampleRates(int[] iArr, int i7);

    private static final native int _setSurfaceValue(long j, long j9);

    private static final native void _setTraitObject(long j, int i7, int i9, TraitObject traitObject);

    private static final native int _setVideoSurface(long j, Surface surface);

    private static final native int _setVideoSurfaceTimeout(long j, Surface surface, int i7);

    private static final native void _setVolume(long j, float f5, float f10);

    private static final native int _setupMediaCodec(long j);

    private static final native int _start(long j);

    private static final native void _stop(long j);

    private static final native void _switchStream(long j, int i7, int i9);

    private static final native void _takeScreenshot(long j);

    private static final void checkPlayerModel() {
    }

    private void create(long j, int i7, int i9) throws Exception {
        this.mNotifyer = null;
        long j_create = _create(this.mContext, 0, i7, i9, mAppPath);
        this.mHandle = j_create;
        AVLogger.InfoTrackLife(TAG, this, String.format(Locale.US, "create TTPlayer:%x", Long.valueOf(j_create)));
        this.mId = j;
        if (this.mHandle == 0) {
            throw new Exception("create native player is fail.");
        }
    }

    private static void detectAudioFormat() {
        if (mSupportSampleRateNB == 0) {
            int[] iArr = new int[AudioFormats.getDefaultSampleRatesNB()];
            mSupportSampleRates = iArr;
            int maxSupportedSampleRates = AudioFormats.getMaxSupportedSampleRates(iArr);
            mSupportSampleRateNB = maxSupportedSampleRates;
            _setSupprotSampleRates(mSupportSampleRates, maxSupportedSampleRates);
        }
    }

    public static final String getAppPath() {
        return mAppPath;
    }

    public static final String getCachePath() {
        return mCachePath;
    }

    @CalledByNative
    public static final String getCrashPath() {
        return mCrashPath;
    }

    public static long getDemuxerFactory(int i7) {
        return _getDemuxerFactory(i7);
    }

    @CalledByNative
    public static int getThreadPoolStackSize() {
        return TTPlayerConfiger.getValue(25, 32);
    }

    @CalledByNative
    public static int getVC2DecPoolSize() {
        return TTPlayerConfiger.getValue(42, 0);
    }

    @CalledByNative
    public static int getVC2StackSizeValue() {
        return TTPlayerConfiger.getValue(40, 0);
    }

    @CalledByNative
    public static int getVC2ThreadPriorityValue() {
        return TTPlayerConfiger.getValue(35, 0);
    }

    @CalledByNative
    public static int isEnableVC2DecPool() {
        return TTPlayerConfiger.getValue(41, false) ? 1 : 0;
    }

    @CalledByNative
    public static int isEnableVC2ThreadPriority() {
        return TTPlayerConfiger.getValue(34, false) ? 1 : 0;
    }

    @CalledByNative
    public static int isEnableVC2ThreadPriorityLite() {
        return TTPlayerConfiger.getValue(36, false) ? 1 : 0;
    }

    @CalledByNative
    public static boolean isIPPlayer() {
        AVLogger.d(TAG, "mIsIPCPlayer:" + mIsIPCPlayer);
        return mIsIPCPlayer;
    }

    @CalledByNative
    public static int isUseThreadV2() {
        return TTPlayerConfiger.getValue(38, 0);
    }

    @CalledByNative
    public static int isUsedThreadPool() {
        return TTPlayerConfiger.getValue(24, false) ? 1 : 0;
    }

    @CalledByNative
    public static int isVC2StackSizeOpt() {
        return TTPlayerConfiger.getValue(39, false) ? 1 : 0;
    }

    @Keep
    public static int registerNativeMdl(long j) {
        return _registerNativeMdl(j);
    }

    public static void registerPlayerInfo() {
        _registerPlayerInfo();
    }

    public static final void setCachePath(String str) {
        mCachePath = str;
    }

    public static final void setCrashPath(String str) {
        mCrashPath = str;
    }

    public static final void setGlobalIntOptionForKey(int i7, int i9) {
        _setGlobalIntForKey(i7, i9);
    }

    public static void setIsIPPlayer(boolean z3) {
        mIsIPCPlayer = z3;
    }

    public static final void setTempFileDir(String str) {
        mAppPath = str;
    }

    public int close() {
        long j = this.mHandle;
        if (j == 0) {
            return -1;
        }
        _close(j);
        return 0;
    }

    @CalledByNative
    public void didReceivePacket(int i7, long j, long j9, Map<Integer, String> map) {
        try {
            FrameMetadataListener frameMetadataListener = this.mFrameMetadataListener;
            if (frameMetadataListener != null) {
                frameMetadataListener.didReceivePacket(i7, j, j9, map);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @CalledByNative
    public void frameDTSNotify(int i7, long j, long j9) {
        try {
            FrameMetadataListener frameMetadataListener = this.mFrameMetadataListener;
            if (frameMetadataListener != null) {
                frameMetadataListener.frameDTSNotify(i7, j9, j);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public Context getContext() {
        return this.mContext;
    }

    public double getDoubleOption(int i7, double d9) {
        return _getDoubleValue(this.mHandle, i7, d9);
    }

    public float getFloatOption(int i7, float f5) {
        return _getFloatValue(this.mHandle, i7, f5);
    }

    public final long getHandle() {
        return this.mHandle;
    }

    public int getIntOption(int i7, int i9) {
        if (i7 == 11) {
            return _getIntValue(this.mHandle, i7, i9);
        }
        if (i7 == 51) {
            return this.mTracker;
        }
        switch (i7) {
            case 1:
                return _getDuration(this.mHandle);
            case 2:
                return _getCurrentPosition(this.mHandle);
            case 3:
                return _getVideoWidth(this.mHandle);
            case 4:
                return _getVideoHeight(this.mHandle);
            case 5:
                return _isLooping(this.mHandle);
            case 6:
                return _isPlaying(this.mHandle);
            default:
                return _getIntValue(this.mHandle, i7, i9);
        }
    }

    public long getLongOption(int i7, long j) {
        return i7 == 50 ? this.mHandle : _getLongValue(this.mHandle, i7, j);
    }

    public long getNativePlayer() {
        return this.mHandle;
    }

    public Object getObjectValue(int i7) {
        return _getJObjectValue(this.mHandle, i7);
    }

    @CalledByNative
    public String getStrategyParams(String str) {
        try {
            StrategyParamsTransport strategyParamsTransport = this.mStrategyParamsTransport;
            return strategyParamsTransport != null ? strategyParamsTransport.getStrategyParams(str) : DevicePublicKeyStringDef.NONE;
        } catch (Throwable th) {
            th.printStackTrace();
            return DevicePublicKeyStringDef.NONE;
        }
    }

    public StreamInfo[] getStreamInfo() {
        return (StreamInfo[]) _getStreamInfo(this.mHandle);
    }

    public String getStringOption(int i7) {
        return i7 == 1095 ? playerLibName : _getStringValue(this.mHandle, i7);
    }

    public String getSubtitleContent(int i7) {
        return _getSubtitleContent(this.mHandle, i7);
    }

    public MediaPlayer.TrackInfo[] getTrackInfo() {
        StreamInfo[] streamInfoArr = (StreamInfo[]) _getStreamInfo(this.mHandle);
        if (streamInfoArr == null || streamInfoArr.length == 0) {
            return null;
        }
        int length = streamInfoArr.length;
        MediaPlayer.TrackInfo[] trackInfoArr = new MediaPlayer.TrackInfo[length];
        for (int i7 = 0; i7 < length; i7++) {
            trackInfoArr[i7] = streamInfoArr[i7].convertToTrackInfo();
        }
        return trackInfoArr;
    }

    public void mouseEvent(int i7, int i9, int i10) {
        _mouseEvent(this.mHandle, i7, i9, i10);
    }

    @CalledByNative
    public void onAbrDecisionInfo(long j, String str) {
        try {
            FrameMetadataListener frameMetadataListener = this.mFrameMetadataListener;
            if (frameMetadataListener != null) {
                frameMetadataListener.onAbrDecisionInfo(j, str);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @CalledByNative
    public void onFrameAboutToBeRendered(int i7, long j, long j9, Map<Integer, String> map) {
        try {
            FrameMetadataListener frameMetadataListener = this.mFrameMetadataListener;
            if (frameMetadataListener != null) {
                frameMetadataListener.onFrameAboutToBeRendered(i7, j, j9, map);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @CalledByNative
    public final void onLogInfo(int i7, int i9, String str) {
        AVLogger.d(TAG, AbstractC4549a.f("type:", i7, " code:", i9, str));
        IPlayerNotifyer iPlayerNotifyer = this.mNotifyer;
        if (iPlayerNotifyer != null) {
            try {
                iPlayerNotifyer.handleErrorNotify(this.mId, i7, i9, str);
            } catch (Throwable unused) {
            }
        }
    }

    @CalledByNative
    public void onNotify(int i7, int i9, int i10, String str) {
        try {
            IPlayerNotifyer iPlayerNotifyer = this.mNotifyer;
            if (iPlayerNotifyer != null) {
                iPlayerNotifyer.handlePlayerNotify(this.mId, i7, i9, i10, str);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public int pause() {
        long j = this.mHandle;
        if (j == 0) {
            return -1;
        }
        return _pause(j);
    }

    public int prepare() {
        long j = this.mHandle;
        if (j == 0) {
            return -1;
        }
        return _prepare(j);
    }

    public int prevClose() {
        long j = this.mHandle;
        if (j == 0) {
            return -1;
        }
        _setVideoSurface(j, null);
        return 0;
    }

    @CalledByNative
    public void receiveBinarySei(ByteBuffer byteBuffer) {
        try {
            FrameMetadataListener frameMetadataListener = this.mFrameMetadataListener;
            if (frameMetadataListener != null) {
                frameMetadataListener.receiveBinarySei(byteBuffer);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void release() {
        AVLogger.InfoTrackLife(TAG, this, String.format(Locale.US, "release TTPlayer:%x", Long.valueOf(this.mHandle)));
        long j = this.mHandle;
        if (j != 0) {
            _release(j);
            this.mHandle = 0L;
        }
        this.mNotifyer = null;
        this.mScreenshotListener = null;
    }

    public int reset() {
        long j = this.mHandle;
        if (j == 0) {
            return -1;
        }
        return _reset(j);
    }

    public void rotateCamera(float f5, float f10) {
        _rotateCamera(this.mHandle, f5, f10);
    }

    public void seekTo(int i7) {
        _seek(this.mHandle, i7);
    }

    public void setABRStrategy(ABRStrategy aBRStrategy) {
        long j = this.mHandle;
        if (j != 0) {
            _setABRStrategy(j, aBRStrategy);
        }
    }

    public void setAIBarrageInfo(MaskInfo maskInfo) {
        long j = this.mHandle;
        if (j != 0) {
            _setAIBarrageInfo(j, maskInfo);
        }
    }

    public void setAudioProcessor(AudioProcessor audioProcessor) {
        long j = this.mHandle;
        if (j != 0) {
            _setAudioProcessor(j, audioProcessor);
        }
    }

    public void setDataSource(String str) {
        AVLogger.d(TAG, str);
        long j = this.mHandle;
        if (j != 0) {
            _setDataSource(j, str);
        }
    }

    public void setDataSourceFd(int i7) {
        long j = this.mHandle;
        if (j != 0) {
            _setDataSourceFd(j, i7);
        }
    }

    public int setDoubleOption(int i7, double d9) {
        return _setDoubleValue(this.mHandle, i7, d9);
    }

    public int setFloatOption(int i7, float f5) {
        return _setFloatValue(this.mHandle, i7, f5);
    }

    public int setFloatOptionArray(int[] iArr, float[] fArr) {
        return _setFloatValueArray(this.mHandle, iArr, fArr);
    }

    public void setFrameMetadataListener(FrameMetadataListener frameMetadataListener) {
        this.mFrameMetadataListener = frameMetadataListener;
    }

    public int setIntOption(int i7, int i9) throws RemoteException {
        if (i7 != 111) {
            return _setIntValue(this.mHandle, i7, i9);
        }
        int[] iArr = TTPlayerKeys.SupportSampleRates;
        int length = iArr.length;
        int[] iArr2 = new int[iArr.length];
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            if (((1 << i11) & i9) == 0) {
                iArr2[i10] = TTPlayerKeys.SupportSampleRates[i11];
                i10++;
            }
        }
        _setSupprotSampleRates(iArr2, i10);
        return 0;
    }

    public int setIntOptionArray(int[] iArr, int[] iArr2) {
        return _setIntValueArray(this.mHandle, iArr, iArr2);
    }

    public void setLoadControl(LoadControl loadControl) {
        long j = this.mHandle;
        if (j != 0) {
            _setLoadControl(j, loadControl);
        }
    }

    public int setLongOption(int i7, long j) {
        return _setLongValue(this.mHandle, i7, j);
    }

    public int setLongOptionArray(int[] iArr, long[] jArr) {
        return _setLongValueArray(this.mHandle, iArr, jArr);
    }

    public void setLooping(int i7) {
        _setLooping(this.mHandle, i7);
    }

    public void setMaskInfo(MaskInfo maskInfo) {
        long j = this.mHandle;
        if (j != 0) {
            _setMaskInfo(j, maskInfo);
        }
    }

    public void setMediaTransport(MediaTransport mediaTransport) {
        long j = this.mHandle;
        if (j != 0) {
            _setMediaTransport(j, mediaTransport);
        }
    }

    public void setNotifyer(IPlayerNotifyer iPlayerNotifyer) {
        this.mNotifyer = iPlayerNotifyer;
    }

    public void setNotifyerState(long j) {
        _setIntValue(this.mHandle, 16, (int) j);
    }

    public void setOnImageAvailableListener(ImageReader.OnImageAvailableListener onImageAvailableListener, Handler handler) {
        AJProducerManager.setOnImageAvailableListener(this.mHandle, onImageAvailableListener, handler);
    }

    public void setOnScreenshotListener(MediaPlayer.OnScreenshotListener onScreenshotListener) {
        this.mScreenshotListener = onScreenshotListener;
    }

    public void setStrategyParamsTransport(StrategyParamsTransport strategyParamsTransport) {
        this.mStrategyParamsTransport = strategyParamsTransport;
    }

    public int setStringOption(int i7, String str) {
        return _setStringValue(this.mHandle, i7, str);
    }

    public int setStringOptionArray(int[] iArr, String[] strArr) {
        return _setStringValueArray(this.mHandle, iArr, strArr);
    }

    public void setSubInfo(SubInfo subInfo) {
        long j = this.mHandle;
        if (j != 0) {
            _setSubInfo(j, subInfo);
        }
    }

    public int setSurfaceValue(long j) {
        return _setSurfaceValue(this.mHandle, j);
    }

    public void setTraitObject(int i7, TraitObject traitObject) {
        if (this.mHandle != 0) {
            _setTraitObject(this.mHandle, i7, traitObject != null ? traitObject.version() : -1, traitObject);
        }
    }

    public int setVideoSurface(Surface surface) {
        long j = this.mHandle;
        if (j != 0) {
            return _setVideoSurface(j, surface);
        }
        return -1;
    }

    public int setVideoSurfaceTimeOut(Surface surface, int i7) {
        long j = this.mHandle;
        if (j != 0) {
            return _setVideoSurfaceTimeout(j, surface, i7);
        }
        return -1;
    }

    public void setVolume(float f5, float f10) {
        _setVolume(this.mHandle, f5, f10);
    }

    public int setupMediaCodec() {
        return _setupMediaCodec(this.mHandle);
    }

    public int start() {
        long j = this.mHandle;
        if (j == 0) {
            return -1;
        }
        return _start(j);
    }

    public int stop() {
        long j = this.mHandle;
        if (j == 0) {
            return -1;
        }
        _stop(j);
        return 0;
    }

    public void switchStream(int i7, int i9) {
        _switchStream(this.mHandle, i7, i9);
    }

    public void takeScreenshot() {
        _takeScreenshot(this.mHandle);
    }

    @CalledByNative
    public final void takeScreenshotComplete(Bitmap bitmap) {
        MediaPlayer.OnScreenshotListener onScreenshotListener = this.mScreenshotListener;
        if (onScreenshotListener != null) {
            onScreenshotListener.onTakeScreenShotCompletion(bitmap);
        }
    }

    @CalledByNative
    public void updateFrameTerminatedDTS(int i7, long j, long j9) {
        try {
            FrameMetadataListener frameMetadataListener = this.mFrameMetadataListener;
            if (frameMetadataListener != null) {
                frameMetadataListener.updateFrameTerminatedDTS(i7, j, j9);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void seekTo(int i7, int i9) {
        _seek2(this.mHandle, i7, i9);
    }

    public void setDataSource(IMediaDataSource iMediaDataSource) throws IllegalStateException, SecurityException, IllegalArgumentException {
        long j = this.mHandle;
        if (j != 0) {
            _setDataSource(j, iMediaDataSource);
        }
    }
}
