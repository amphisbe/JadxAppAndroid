package com.cicada.player.utils.media;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.text.TextUtils;
import android.view.Surface;
import com.applovin.impl.N;
import com.cicada.player.utils.Logger;
import com.cicada.player.utils.NativeUsed;
import com.mbridge.msdk.video.bt.component.e;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
@NativeUsed
public class MediaCodecDecoder {
    private static int CODEC_CATEGORY_AUDIO = 1;
    private static int CODEC_CATEGORY_VIDEO = 0;
    private static final int ERROR = -1;
    private static final String TAG = "MediaCodecDecoder";
    private static final int TRY_AGAIN = -11;
    private String mDecoderName;
    private String mMime;
    private static final Object queLock = new Object();
    static List<String> blackCodecPrefix = new ArrayList();
    static List<String> blackCodecSuffix = new ArrayList();
    private Map<String, byte[]> mCodecSpecificDataMap = new LinkedHashMap();
    private int mCodecCateGory = CODEC_CATEGORY_VIDEO;
    private MediaCodec mMediaCodec = null;
    private MediaCrypto mediaCrypto = null;
    private boolean forceInsecureDecoder = false;
    private ByteBuffer[] mInputBuffers = null;
    private ByteBuffer[] mOutputBuffers = null;
    private MediaCodec.BufferInfo mBufferInfo = null;
    private boolean started = false;

    /* JADX WARN: Removed duplicated region for block: B:24:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.media.MediaCodec.CryptoInfo createCryptoInfo(com.cicada.player.utils.media.EncryptionInfo r6) {
        /*
            r5 = this;
            android.media.MediaCodec$CryptoInfo r0 = new android.media.MediaCodec$CryptoInfo
            r0.<init>()
            byte[] r1 = r6.key_id
            r0.key = r1
            byte[] r1 = r6.iv
            r0.iv = r1
            java.util.List<com.cicada.player.utils.media.SubsampleEncryptionInfo> r1 = r6.subsamples
            if (r1 == 0) goto L3f
            int r1 = r1.size()
            r0.numSubSamples = r1
            int[] r2 = new int[r1]
            r0.numBytesOfClearData = r2
            int[] r1 = new int[r1]
            r0.numBytesOfEncryptedData = r1
            r1 = 0
        L20:
            java.util.List<com.cicada.player.utils.media.SubsampleEncryptionInfo> r2 = r6.subsamples
            int r2 = r2.size()
            if (r1 >= r2) goto L3f
            java.util.List<com.cicada.player.utils.media.SubsampleEncryptionInfo> r2 = r6.subsamples
            java.lang.Object r2 = r2.get(r1)
            com.cicada.player.utils.media.SubsampleEncryptionInfo r2 = (com.cicada.player.utils.media.SubsampleEncryptionInfo) r2
            int[] r3 = r0.numBytesOfClearData
            int r4 = r2.bytes_of_clear_data
            r3[r1] = r4
            int[] r3 = r0.numBytesOfEncryptedData
            int r2 = r2.bytes_of_protected_data
            r3[r1] = r2
            int r1 = r1 + 1
            goto L20
        L3f:
            java.lang.String r1 = r6.scheme
            java.lang.String r2 = "cenc"
            boolean r1 = r2.equals(r1)
            java.lang.String r2 = "cbcs"
            java.lang.String r3 = "cens"
            if (r1 != 0) goto L6c
            java.lang.String r1 = r6.scheme
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L56
            goto L6c
        L56:
            java.lang.String r1 = r6.scheme
            java.lang.String r4 = "cbc1"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L68
            java.lang.String r1 = r6.scheme
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L6e
        L68:
            r1 = 2
        L69:
            r0.mode = r1
            goto L6e
        L6c:
            r1 = 1
            goto L69
        L6e:
            java.lang.String r1 = r6.scheme
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L7e
            java.lang.String r1 = r6.scheme
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L8a
        L7e:
            int r1 = r6.crypt_byte_block
            int r6 = r6.skip_byte_block
            android.media.MediaCodec$CryptoInfo$Pattern r2 = new android.media.MediaCodec$CryptoInfo$Pattern
            r2.<init>(r1, r6)
            r0.setPattern(r2)
        L8a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cicada.player.utils.media.MediaCodecDecoder.createCryptoInfo(com.cicada.player.utils.media.EncryptionInfo):android.media.MediaCodec$CryptoInfo");
    }

    private OutputBufferInfo fillDecodeBufferInfo(int i7) {
        OutputBufferInfo outputBufferInfo = new OutputBufferInfo();
        outputBufferInfo.type = 0;
        outputBufferInfo.index = i7;
        MediaCodec.BufferInfo bufferInfo = this.mBufferInfo;
        outputBufferInfo.pts = bufferInfo.presentationTimeUs;
        outputBufferInfo.eos = (bufferInfo.flags & 4) != 0;
        outputBufferInfo.bufferSize = bufferInfo.size;
        outputBufferInfo.bufferOffset = bufferInfo.offset;
        return outputBufferInfo;
    }

    private OutputBufferInfo fillFormatOutputBufferInfo() {
        try {
            MediaFormat outputFormat = this.mMediaCodec.getOutputFormat();
            OutputBufferInfo outputBufferInfo = new OutputBufferInfo();
            outputBufferInfo.type = 1;
            outputBufferInfo.eos = false;
            if (this.mCodecCateGory == CODEC_CATEGORY_VIDEO) {
                outputBufferInfo.videoCropBottom = getFormatInteger(outputFormat, "crop-bottom");
                outputBufferInfo.videoCropLeft = getFormatInteger(outputFormat, "crop-left");
                outputBufferInfo.videoCropRight = getFormatInteger(outputFormat, "crop-right");
                outputBufferInfo.videoCropTop = getFormatInteger(outputFormat, "crop-top");
                outputBufferInfo.videoHeight = getFormatInteger(outputFormat, "width");
                outputBufferInfo.videoWidth = getFormatInteger(outputFormat, "height");
                outputBufferInfo.videoPixelFormat = getFormatInteger(outputFormat, "color-format");
                outputBufferInfo.videoSliceHeight = getFormatInteger(outputFormat, "slice-height");
                outputBufferInfo.videoStride = getFormatInteger(outputFormat, "stride");
            } else {
                outputBufferInfo.audioChannelCount = getFormatInteger(outputFormat, com.ss.ttm.player.MediaFormat.KEY_CHANNEL_COUNT);
                outputBufferInfo.audioChannelMask = getFormatInteger(outputFormat, "channel-mask");
                outputBufferInfo.audioSampleRate = getFormatInteger(outputFormat, com.ss.ttm.player.MediaFormat.KEY_SAMPLE_RATE);
                outputBufferInfo.audioFormat = getFormatInteger(outputFormat, "pcm-encoding");
            }
            return outputBufferInfo;
        } catch (Exception unused) {
            return null;
        }
    }

    private String findDecoderName(MediaFormat mediaFormat) {
        MediaCrypto mediaCrypto = this.mediaCrypto;
        boolean z3 = false;
        if (mediaCrypto != null && !this.forceInsecureDecoder && mediaCrypto.requiresSecureDecoderComponent(this.mMime)) {
            z3 = true;
        }
        String decoderName = getDecoderName(mediaFormat, z3);
        Logger.i(TAG, "findDecoderName : " + decoderName + " , secure = " + z3);
        return decoderName;
    }

    private static int getFormatInteger(MediaFormat mediaFormat, String str) {
        if (mediaFormat.containsKey(str)) {
            return mediaFormat.getInteger(str);
        }
        return -1;
    }

    private ByteBuffer getInputBuffer(int i7) {
        try {
            return this.mMediaCodec.getInputBuffer(i7);
        } catch (Exception e2) {
            Logger.e(TAG, "getInputBuffer fail " + e2.getMessage());
            return null;
        }
    }

    private String getNotBlackCodecName(List<MediaCodecInfo> list) {
        if (!list.isEmpty()) {
            for (MediaCodecInfo mediaCodecInfo : list) {
                if (!isBlackCodec(mediaCodecInfo)) {
                    return mediaCodecInfo.getName();
                }
            }
        }
        return null;
    }

    private static boolean isBlackCodec(MediaCodecInfo mediaCodecInfo) {
        if (blackCodecPrefix.isEmpty()) {
            blackCodecPrefix.add("OMX.PV.");
            blackCodecPrefix.add("OMX.google.");
            blackCodecPrefix.add("OMX.ARICENT.");
            blackCodecPrefix.add("OMX.SEC.WMV.Decoder");
            blackCodecPrefix.add("OMX.SEC.MP3.Decoder");
            blackCodecPrefix.add("OMX.MTK.VIDEO.DECODER.VC1");
            blackCodecPrefix.add("OMX.SEC.vp8.dec");
        }
        if (blackCodecSuffix.isEmpty()) {
            blackCodecSuffix.add(".sw.dec");
            blackCodecSuffix.add(".hevcswvdec");
        }
        String name = mediaCodecInfo.getName();
        Iterator<String> it = blackCodecPrefix.iterator();
        while (it.hasNext()) {
            if (name.startsWith(it.next())) {
                return true;
            }
        }
        Iterator<String> it2 = blackCodecSuffix.iterator();
        while (it2.hasNext()) {
            if (name.endsWith(it2.next())) {
                return true;
            }
        }
        return false;
    }

    private int queueInputBufferInner(int i7, byte[] bArr, long j, boolean z3, boolean z7, Object obj) {
        ByteBuffer inputBuffer;
        if (this.mMediaCodec == null || (inputBuffer = getInputBuffer(i7)) == null) {
            return -1;
        }
        inputBuffer.clear();
        if (bArr != null) {
            inputBuffer.put(bArr, 0, bArr.length);
            inputBuffer.flip();
        }
        int i9 = z3 ? 2 : 0;
        if (bArr == null) {
            i9 |= 4;
        }
        int i10 = i9;
        try {
            if (z7 && bArr != null) {
                MediaCodec.CryptoInfo cryptoInfoCreateCryptoInfo = createCryptoInfo((EncryptionInfo) obj);
                synchronized (queLock) {
                    this.mMediaCodec.queueSecureInputBuffer(i7, 0, cryptoInfoCreateCryptoInfo, j, i10);
                }
            } else if ((i10 & 4) == 4) {
                this.mMediaCodec.queueInputBuffer(i7, 0, 0, 0L, i10);
            } else {
                this.mMediaCodec.queueInputBuffer(i7, 0, inputBuffer.limit(), j, i10);
            }
            return 0;
        } catch (Exception e2) {
            Logger.e(TAG, "queueInputBufferInner  fail " + e2.getLocalizedMessage());
            return -1;
        }
    }

    @NativeUsed
    public int configureAudio(String str, int i7, int i9, int i10) {
        String str2 = TAG;
        Logger.i(str2, "--> configureAudio start " + str + i7 + " , " + i9);
        this.mCodecCateGory = CODEC_CATEGORY_AUDIO;
        this.mMime = str;
        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(str, i7, i9);
        mediaFormatCreateAudioFormat.setInteger("is-adts", i10);
        String strFindDecoderName = findDecoderName(mediaFormatCreateAudioFormat);
        if (TextUtils.isEmpty(strFindDecoderName)) {
            Logger.e(str2, "not found codec : " + str);
            return -12;
        }
        try {
            this.mMediaCodec = MediaCodec.createByCodecName(strFindDecoderName);
        } catch (IOException unused) {
        }
        MediaCodec mediaCodec = this.mMediaCodec;
        if (mediaCodec == null) {
            Logger.e(TAG, "createByCodecName fail : " + strFindDecoderName);
            return -13;
        }
        try {
            mediaCodec.configure(mediaFormatCreateAudioFormat, (Surface) null, this.mediaCrypto, 0);
            return 0;
        } catch (Exception e2) {
            Logger.e(TAG, "configure fail : " + e2.getMessage());
            return -14;
        }
    }

    @NativeUsed
    public int configureVideo(String str, int i7, int i9, int i10, boolean z3, Object obj) {
        MediaCrypto mediaCrypto;
        Surface surface;
        String str2 = TAG;
        StringBuilder sbO = N.o(i7, "--> configureVideo start ", str, ", ", ", ");
        e.v(sbO, i9, ", ", i10, ", ");
        sbO.append(z3);
        sbO.append(", ");
        sbO.append(obj);
        Logger.i(str2, sbO.toString());
        this.mCodecCateGory = CODEC_CATEGORY_VIDEO;
        this.mMime = str;
        int i11 = z3 ? 2 : 1;
        while (true) {
            int i12 = i11 - 1;
            if (i11 <= 0) {
                return 0;
            }
            MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(str, i7, i9);
            if (i10 != 0) {
                mediaFormatCreateVideoFormat.setInteger("rotation-degrees", i10);
            }
            String strFindDecoderName = findDecoderName(mediaFormatCreateVideoFormat);
            this.mDecoderName = strFindDecoderName;
            if (TextUtils.isEmpty(strFindDecoderName)) {
                Logger.e(TAG, "not found video codec : " + str);
                return -12;
            }
            if (z3) {
                if (strFindDecoderName.toLowerCase().startsWith("omx.hisi")) {
                    if (Build.VERSION.SDK_INT >= 29) {
                        mediaFormatCreateVideoFormat.setInteger("vendor.hisi-ext-low-latency-video-dec.video-scene-for-low-latency-req", 1);
                        mediaFormatCreateVideoFormat.setInteger("vendor.hisi-ext-low-latency-video-dec.video-scene-for-low-latency-rdy", -1);
                    }
                } else if (Build.VERSION.SDK_INT >= 30) {
                    mediaFormatCreateVideoFormat.setInteger("low-latency", 1);
                }
            }
            try {
                this.mMediaCodec = MediaCodec.createByCodecName(strFindDecoderName);
            } catch (IOException e2) {
                Logger.e(TAG, "MediaCodec.createByCodecName fail:" + e2.getMessage());
            }
            MediaCodec mediaCodec = this.mMediaCodec;
            if (mediaCodec == null) {
                Logger.e(TAG, "createByCodecName fail : " + strFindDecoderName);
                return -13;
            }
            try {
                if (obj instanceof Surface) {
                    surface = (Surface) obj;
                    mediaCrypto = this.mediaCrypto;
                } else {
                    mediaCrypto = this.mediaCrypto;
                    surface = null;
                }
                mediaCodec.configure(mediaFormatCreateVideoFormat, surface, mediaCrypto, 0);
                return 0;
            } catch (Exception e10) {
                String str3 = TAG;
                Logger.e(str3, "configure fail : " + e10.getMessage());
                if (!z3) {
                    return -14;
                }
                Logger.e(str3, "try configure again with lowLatency=false");
                i11 = i12;
                z3 = false;
            }
        }
    }

    @NativeUsed
    public int dequeueInputBufferIndex(long j) {
        ByteBuffer inputBuffer;
        if (this.mMediaCodec == null) {
            return -1;
        }
        try {
            if (!this.mCodecSpecificDataMap.isEmpty()) {
                for (String str : this.mCodecSpecificDataMap.keySet()) {
                    int iDequeueInputBuffer = this.mMediaCodec.dequeueInputBuffer(j);
                    if (iDequeueInputBuffer < 0 || (inputBuffer = getInputBuffer(iDequeueInputBuffer)) == null) {
                        return TRY_AGAIN;
                    }
                    byte[] bArr = this.mCodecSpecificDataMap.get(str);
                    if (bArr != null) {
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length);
                        byteBufferAllocate.put(bArr);
                        byteBufferAllocate.flip();
                        inputBuffer.put(byteBufferAllocate);
                        this.mMediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, byteBufferAllocate.limit(), 0L, 2);
                    }
                }
                this.mCodecSpecificDataMap.clear();
            }
            int iDequeueInputBuffer2 = this.mMediaCodec.dequeueInputBuffer(j);
            return iDequeueInputBuffer2 >= 0 ? iDequeueInputBuffer2 : TRY_AGAIN;
        } catch (Exception e2) {
            Logger.e(TAG, "dequeueInputBufferIndex fail " + e2.getMessage());
            return -1;
        }
    }

    @NativeUsed
    public int dequeueOutputBufferIndex(long j) {
        MediaCodec mediaCodec = this.mMediaCodec;
        if (mediaCodec == null) {
            return -1;
        }
        try {
            int iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(this.mBufferInfo, j);
            if (iDequeueOutputBuffer >= 0) {
                return iDequeueOutputBuffer;
            }
            if (iDequeueOutputBuffer == -1) {
                return TRY_AGAIN;
            }
            if (iDequeueOutputBuffer == -2 || iDequeueOutputBuffer == -3) {
                return iDequeueOutputBuffer;
            }
            return -1;
        } catch (Exception e2) {
            Logger.e(TAG, "dequeueOutputBufferIndex fail " + e2.getMessage());
            return -1;
        }
    }

    @NativeUsed
    public int flush() {
        String str = TAG;
        Logger.i(str, "--> flush start");
        MediaCodec mediaCodec = this.mMediaCodec;
        if (mediaCodec == null) {
            Logger.e(str, "mMediaCodec  null ");
            return -1;
        }
        try {
            mediaCodec.flush();
            return 0;
        } catch (Exception e2) {
            Logger.e(TAG, "flush  fail " + e2.getMessage());
            return 0;
        }
    }

    @NativeUsed
    public Object getDecoderName() {
        return this.mDecoderName;
    }

    @NativeUsed
    public Object getOutBuffer(int i7) {
        if (i7 < 0) {
            return null;
        }
        try {
            return this.mMediaCodec.getOutputBuffer(i7);
        } catch (Exception e2) {
            Logger.e(TAG, "getOutBuffer fail " + e2.getMessage());
            return null;
        }
    }

    @NativeUsed
    public Object getOutputBufferInfo(int i7) {
        if (i7 == -2) {
            return fillFormatOutputBufferInfo();
        }
        if (i7 >= 0) {
            return fillDecodeBufferInfo(i7);
        }
        return null;
    }

    @NativeUsed
    public int queueInputBuffer(int i7, byte[] bArr, long j, boolean z3) {
        return queueInputBufferInner(i7, bArr, j, z3, false, null);
    }

    @NativeUsed
    public int queueSecureInputBuffer(int i7, byte[] bArr, Object obj, long j, boolean z3) {
        return queueInputBufferInner(i7, bArr, j, z3, true, obj);
    }

    @NativeUsed
    public int release() {
        Logger.i(TAG, "--> release ");
        MediaCodec mediaCodec = this.mMediaCodec;
        if (mediaCodec == null) {
            return -1;
        }
        mediaCodec.release();
        this.mMediaCodec = null;
        MediaCrypto mediaCrypto = this.mediaCrypto;
        if (mediaCrypto == null) {
            return 0;
        }
        mediaCrypto.release();
        return 0;
    }

    @NativeUsed
    public int releaseOutputBuffer(int i7, boolean z3) {
        MediaCodec mediaCodec = this.mMediaCodec;
        if (mediaCodec == null) {
            return -1;
        }
        try {
            mediaCodec.releaseOutputBuffer(i7, z3);
            return 0;
        } catch (Exception e2) {
            Logger.e(TAG, "releaseOutputBuffer fail index=" + i7 + " render=" + z3 + " " + e2.getMessage());
            return -1;
        }
    }

    @NativeUsed
    public void setCodecSpecificData(Object obj) {
        Logger.d(TAG, "--> setCodecSpecificData datas " + obj);
        this.mCodecSpecificDataMap.clear();
        if (obj == null) {
            return;
        }
        this.mCodecSpecificDataMap.putAll((LinkedHashMap) obj);
    }

    @NativeUsed
    public boolean setDrmInfo(String str, byte[] bArr) {
        Logger.d(TAG, "--> setDrmInfo uuid " + str);
        try {
            this.mediaCrypto = new MediaCrypto(UUID.fromString(str), bArr);
            return true;
        } catch (Exception e2) {
            Logger.e(TAG, "createMediaCrypto failed: " + e2.getMessage());
            return false;
        }
    }

    @NativeUsed
    public void setForceInsecureDecoder(boolean z3) {
        Logger.d(TAG, "--> setForceInsecureDecoder  " + z3);
        this.forceInsecureDecoder = z3;
    }

    @NativeUsed
    public int start() {
        String str = TAG;
        Logger.i(str, "--> start ");
        MediaCodec mediaCodec = this.mMediaCodec;
        if (mediaCodec == null) {
            Logger.e(str, "mMediaCodec  null ");
            return -1;
        }
        try {
            mediaCodec.start();
            this.started = true;
            this.mBufferInfo = new MediaCodec.BufferInfo();
            return 0;
        } catch (Exception e2) {
            Logger.e(TAG, this.mMediaCodec.getName() + " start fail : " + e2.getMessage());
            return -1;
        }
    }

    public int stop() {
        Logger.i(TAG, "--> stop start");
        MediaCodec mediaCodec = this.mMediaCodec;
        if (mediaCodec == null) {
            return -1;
        }
        if (!this.started) {
            return 0;
        }
        try {
            mediaCodec.stop();
            return 0;
        } catch (Exception e2) {
            Logger.e(TAG, "stop fail " + e2.getMessage());
            return -1;
        }
    }

    private String getDecoderName(MediaFormat mediaFormat, boolean z3) {
        List<MediaCodecInfo> codecInfos = MediaCodecUtils.getCodecInfos(this.mMime, z3, mediaFormat);
        String notBlackCodecName = getNotBlackCodecName(codecInfos);
        return (this.mediaCrypto == null || !TextUtils.isEmpty(notBlackCodecName) || codecInfos.isEmpty()) ? notBlackCodecName : codecInfos.get(0).getName();
    }
}
