package a6;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* JADX INFO: renamed from: a6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0703a extends android.support.v4.media.session.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f9111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SideSheetBehavior f9112d;

    public /* synthetic */ C0703a(SideSheetBehavior sideSheetBehavior, int i7) {
        this.f9111c = i7;
        this.f9112d = sideSheetBehavior;
    }

    @Override // android.support.v4.media.session.a
    public final int A(View view) {
        switch (this.f9111c) {
            case 0:
                return view.getRight() + this.f9112d.f20308o;
            default:
                return view.getLeft() - this.f9112d.f20308o;
        }
    }

    @Override // android.support.v4.media.session.a
    public final int B(CoordinatorLayout coordinatorLayout) {
        switch (this.f9111c) {
            case 0:
                return coordinatorLayout.getLeft();
            default:
                return coordinatorLayout.getRight();
        }
    }

    @Override // android.support.v4.media.session.a
    public final int C() {
        switch (this.f9111c) {
            case 0:
                return 1;
            default:
                return 0;
        }
    }

    @Override // android.support.v4.media.session.a
    public final boolean F(float f5) {
        switch (this.f9111c) {
            case 0:
                if (f5 > 0.0f) {
                }
                break;
            default:
                if (f5 < 0.0f) {
                }
                break;
        }
        return false;
    }

    @Override // android.support.v4.media.session.a
    public final boolean H(View view) {
        switch (this.f9111c) {
            case 0:
                if (view.getRight() < (v() - x()) / 2) {
                }
                break;
            default:
                if (view.getLeft() > (v() + this.f9112d.f20306m) / 2) {
                }
                break;
        }
        return false;
    }

    @Override // android.support.v4.media.session.a
    public final boolean I(float f5, float f10) {
        switch (this.f9111c) {
            case 0:
                if (Math.abs(f5) > Math.abs(f10)) {
                    float fAbs = Math.abs(f5);
                    this.f9112d.getClass();
                    if (fAbs > 500) {
                    }
                }
                break;
            default:
                if (Math.abs(f5) > Math.abs(f10)) {
                    float fAbs2 = Math.abs(f5);
                    this.f9112d.getClass();
                    if (fAbs2 > 500) {
                    }
                }
                break;
        }
        return false;
    }

    @Override // android.support.v4.media.session.a
    public final boolean P(View view, float f5) {
        switch (this.f9111c) {
            case 0:
                float left = view.getLeft();
                SideSheetBehavior sideSheetBehavior = this.f9112d;
                float fAbs = Math.abs((f5 * sideSheetBehavior.k) + left);
                sideSheetBehavior.getClass();
                if (fAbs > 0.5f) {
                }
                break;
            default:
                float right = view.getRight();
                SideSheetBehavior sideSheetBehavior2 = this.f9112d;
                float fAbs2 = Math.abs((f5 * sideSheetBehavior2.k) + right);
                sideSheetBehavior2.getClass();
                if (fAbs2 > 0.5f) {
                }
                break;
        }
        return false;
    }

    @Override // android.support.v4.media.session.a
    public final void R(ViewGroup.MarginLayoutParams marginLayoutParams, int i7) {
        switch (this.f9111c) {
            case 0:
                marginLayoutParams.leftMargin = i7;
                break;
            default:
                marginLayoutParams.rightMargin = i7;
                break;
        }
    }

    @Override // android.support.v4.media.session.a
    public final void S(ViewGroup.MarginLayoutParams marginLayoutParams, int i7, int i9) {
        switch (this.f9111c) {
            case 0:
                if (i7 <= this.f9112d.f20306m) {
                    marginLayoutParams.leftMargin = i9;
                }
                break;
            default:
                int i10 = this.f9112d.f20306m;
                if (i7 <= i10) {
                    marginLayoutParams.rightMargin = i10 - i7;
                }
                break;
        }
    }

    @Override // android.support.v4.media.session.a
    public final int g(ViewGroup.MarginLayoutParams marginLayoutParams) {
        switch (this.f9111c) {
            case 0:
                return marginLayoutParams.leftMargin;
            default:
                return marginLayoutParams.rightMargin;
        }
    }

    @Override // android.support.v4.media.session.a
    public final float h(int i7) {
        switch (this.f9111c) {
            case 0:
                float fX = x();
                return (i7 - fX) / (v() - fX);
            default:
                float f5 = this.f9112d.f20306m;
                return (f5 - i7) / (f5 - v());
        }
    }

    @Override // android.support.v4.media.session.a
    public final int t(ViewGroup.MarginLayoutParams marginLayoutParams) {
        switch (this.f9111c) {
            case 0:
                return marginLayoutParams.leftMargin;
            default:
                return marginLayoutParams.rightMargin;
        }
    }

    @Override // android.support.v4.media.session.a
    public final int v() {
        switch (this.f9111c) {
            case 0:
                SideSheetBehavior sideSheetBehavior = this.f9112d;
                return Math.max(0, sideSheetBehavior.f20307n + sideSheetBehavior.f20308o);
            default:
                SideSheetBehavior sideSheetBehavior2 = this.f9112d;
                return Math.max(0, (sideSheetBehavior2.f20306m - sideSheetBehavior2.f20305l) - sideSheetBehavior2.f20308o);
        }
    }

    @Override // android.support.v4.media.session.a
    public final int x() {
        switch (this.f9111c) {
            case 0:
                SideSheetBehavior sideSheetBehavior = this.f9112d;
                return (-sideSheetBehavior.f20305l) - sideSheetBehavior.f20308o;
            default:
                return this.f9112d.f20306m;
        }
    }

    @Override // android.support.v4.media.session.a
    public final int y() {
        switch (this.f9111c) {
            case 0:
                return this.f9112d.f20308o;
            default:
                return this.f9112d.f20306m;
        }
    }

    @Override // android.support.v4.media.session.a
    public final int z() {
        switch (this.f9111c) {
            case 0:
                return -this.f9112d.f20305l;
            default:
                return v();
        }
    }
}
