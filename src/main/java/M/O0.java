package M;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* JADX INFO: loaded from: classes.dex */
public final class O0 extends U8.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WindowInsetsController f5494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final A4.i f5495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Window f5496e;

    public O0(WindowInsetsController windowInsetsController, A4.i iVar) {
        super(5);
        this.f5494c = windowInsetsController;
        this.f5495d = iVar;
    }

    @Override // U8.b
    public final void G(boolean z3) {
        Window window = this.f5496e;
        if (z3) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
            }
            this.f5494c.setSystemBarsAppearance(16, 16);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-17));
        }
        this.f5494c.setSystemBarsAppearance(0, 16);
    }

    @Override // U8.b
    public final void H(boolean z3) {
        Window window = this.f5496e;
        if (z3) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
            }
            this.f5494c.setSystemBarsAppearance(8, 8);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-8193));
        }
        this.f5494c.setSystemBarsAppearance(0, 8);
    }

    @Override // U8.b
    public final void I() {
        this.f5494c.setSystemBarsBehavior(2);
    }

    @Override // U8.b
    public final void K() {
        ((V6.c) this.f5495d.f153b).H();
        this.f5494c.show(0);
    }

    @Override // U8.b
    public final int t() {
        return this.f5494c.getSystemBarsBehavior();
    }

    @Override // U8.b
    public final void w(int i7) {
        if ((i7 & 8) != 0) {
            ((V6.c) this.f5495d.f153b).B();
        }
        this.f5494c.hide(i7 & (-9));
    }

    @Override // U8.b
    public final boolean y() {
        this.f5494c.setSystemBarsAppearance(0, 0);
        return (this.f5494c.getSystemBarsAppearance() & 8) != 0;
    }
}
