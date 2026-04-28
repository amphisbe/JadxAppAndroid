package M;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* JADX INFO: loaded from: classes.dex */
public final class P0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U8.b f5497a;

    public P0(WindowInsetsController windowInsetsController) {
        this.f5497a = new O0(windowInsetsController, new A4.i(windowInsetsController));
    }

    public P0(Window window, View view) {
        A4.i iVar = new A4.i(view);
        if (Build.VERSION.SDK_INT >= 30) {
            O0 o02 = new O0(window.getInsetsController(), iVar);
            o02.f5496e = window;
            this.f5497a = o02;
            return;
        }
        this.f5497a = new M0(window, iVar);
    }
}
