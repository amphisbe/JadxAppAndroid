package M;

import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public final class M0 extends U8.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Window f5490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final A4.i f5491d;

    public M0(Window window, A4.i iVar) {
        super(5);
        this.f5490c = window;
        this.f5491d = iVar;
    }

    @Override // U8.b
    public final void G(boolean z3) {
        if (!z3) {
            X(16);
            return;
        }
        Window window = this.f5490c;
        window.clearFlags(134217728);
        window.addFlags(Integer.MIN_VALUE);
        W(16);
    }

    @Override // U8.b
    public final void H(boolean z3) {
        if (!z3) {
            X(8192);
            return;
        }
        Window window = this.f5490c;
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        W(8192);
    }

    @Override // U8.b
    public final void I() {
        X(2048);
        W(4096);
    }

    @Override // U8.b
    public final void K() {
        for (int i7 = 1; i7 <= 256; i7 <<= 1) {
            if ((8 & i7) != 0) {
                if (i7 == 1) {
                    X(4);
                    this.f5490c.clearFlags(1024);
                } else if (i7 == 2) {
                    X(2);
                } else if (i7 == 8) {
                    ((V6.c) this.f5491d.f153b).H();
                }
            }
        }
    }

    public final void W(int i7) {
        View decorView = this.f5490c.getDecorView();
        decorView.setSystemUiVisibility(i7 | decorView.getSystemUiVisibility());
    }

    public final void X(int i7) {
        View decorView = this.f5490c.getDecorView();
        decorView.setSystemUiVisibility((~i7) & decorView.getSystemUiVisibility());
    }

    @Override // U8.b
    public final int t() {
        return 0;
    }

    @Override // U8.b
    public final void w(int i7) {
        for (int i9 = 1; i9 <= 256; i9 <<= 1) {
            if ((i7 & i9) != 0) {
                if (i9 == 1) {
                    W(4);
                } else if (i9 == 2) {
                    W(2);
                } else if (i9 == 8) {
                    ((V6.c) this.f5491d.f153b).B();
                }
            }
        }
    }

    @Override // U8.b
    public final boolean y() {
        return (this.f5490c.getDecorView().getSystemUiVisibility() & 8192) != 0;
    }
}
