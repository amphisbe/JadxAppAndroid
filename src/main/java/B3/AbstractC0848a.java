package b3;

import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.media.MediaCodecInfo;
import com.ss.ttvideoengine.TTVideoEngineInterface;

/* JADX INFO: renamed from: b3.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0848a {
    public static /* synthetic */ BlendModeColorFilter e(int i7, BlendMode blendMode) {
        return new BlendModeColorFilter(i7, blendMode);
    }

    public static /* synthetic */ MediaCodecInfo.VideoCapabilities.PerformancePoint h() {
        return new MediaCodecInfo.VideoCapabilities.PerformancePoint(TTVideoEngineInterface.PLAYER_OPTION_ENABLE_BOX_DEMUXER, 720, 60);
    }

    public static /* synthetic */ MediaCodecInfo.VideoCapabilities.PerformancePoint i(int i7, int i9, int i10) {
        return new MediaCodecInfo.VideoCapabilities.PerformancePoint(i7, i9, i10);
    }

    public static /* bridge */ /* synthetic */ MediaCodecInfo.VideoCapabilities.PerformancePoint j(Object obj) {
        return (MediaCodecInfo.VideoCapabilities.PerformancePoint) obj;
    }

    public static /* synthetic */ void m() {
    }
}
