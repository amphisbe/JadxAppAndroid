package M;

import android.view.VelocityTracker;

/* JADX INFO: loaded from: classes.dex */
public abstract class J {
    public static float a(VelocityTracker velocityTracker, int i7) {
        return velocityTracker.getAxisVelocity(i7);
    }

    public static float b(VelocityTracker velocityTracker, int i7, int i9) {
        return velocityTracker.getAxisVelocity(i7, i9);
    }

    public static boolean c(VelocityTracker velocityTracker, int i7) {
        return velocityTracker.isAxisSupported(i7);
    }
}
