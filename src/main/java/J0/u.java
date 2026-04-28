package J0;

import android.media.MediaCodecInfo;

/* JADX INFO: loaded from: classes.dex */
public interface u {
    boolean d(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

    int getCodecCount();

    MediaCodecInfo getCodecInfoAt(int i7);

    boolean h(String str, MediaCodecInfo.CodecCapabilities codecCapabilities);

    boolean secureDecodersExplicit();
}
