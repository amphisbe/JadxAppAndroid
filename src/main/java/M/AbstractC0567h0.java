package M;

import android.view.ViewConfiguration;

/* JADX INFO: renamed from: M.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0567h0 {
    public static int a(ViewConfiguration viewConfiguration, int i7, int i9, int i10) {
        return viewConfiguration.getScaledMaximumFlingVelocity(i7, i9, i10);
    }

    public static int b(ViewConfiguration viewConfiguration, int i7, int i9, int i10) {
        return viewConfiguration.getScaledMinimumFlingVelocity(i7, i9, i10);
    }
}
