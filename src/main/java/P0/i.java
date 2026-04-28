package P0;

import android.view.Surface;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {
    public static void a(Surface surface, float f5) {
        try {
            surface.setFrameRate(f5, f5 == 0.0f ? 0 : 1);
        } catch (IllegalStateException e2) {
            A0.b.j("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e2);
        }
    }
}
