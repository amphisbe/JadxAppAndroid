package q2;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import k0.n;
import kotlin.jvm.internal.Intrinsics;
import ob.C4155k;

/* JADX INFO: renamed from: q2.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4248e implements InterfaceC4250g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f36170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f36171b;

    public C4248e(ImageView imageView, boolean z3) {
        this.f36170a = imageView;
        this.f36171b = z3;
    }

    public static I4.d b(int i7, int i9, int i10) {
        if (i7 == -2) {
            return C4245b.f36168b;
        }
        int i11 = i7 - i10;
        if (i11 > 0) {
            return new C4244a(i11);
        }
        int i12 = i9 - i10;
        if (i12 > 0) {
            return new C4244a(i12);
        }
        return null;
    }

    @Override // q2.InterfaceC4250g
    public Object a(f2.h frame) {
        Object objC = c();
        if (objC == null) {
            C4155k c4155k = new C4155k(1, fc.a.t(frame));
            c4155k.s();
            ViewTreeObserver viewTreeObserver = this.f36170a.getViewTreeObserver();
            ViewTreeObserverOnPreDrawListenerC4251h viewTreeObserverOnPreDrawListenerC4251h = new ViewTreeObserverOnPreDrawListenerC4251h(this, viewTreeObserver, c4155k);
            viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC4251h);
            c4155k.u(new n(1, this, viewTreeObserver, viewTreeObserverOnPreDrawListenerC4251h));
            objC = c4155k.r();
            if (objC == O9.a.f6161a) {
                Intrinsics.checkNotNullParameter(frame, "frame");
            }
        }
        return objC;
    }

    public C4249f c() {
        ImageView imageView = this.f36170a;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int i7 = layoutParams != null ? layoutParams.width : -1;
        int width = imageView.getWidth();
        boolean z3 = this.f36171b;
        I4.d dVarB = b(i7, width, z3 ? imageView.getPaddingRight() + imageView.getPaddingLeft() : 0);
        if (dVarB == null) {
            return null;
        }
        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
        I4.d dVarB2 = b(layoutParams2 != null ? layoutParams2.height : -1, imageView.getHeight(), z3 ? imageView.getPaddingTop() + imageView.getPaddingBottom() : 0);
        if (dVarB2 == null) {
            return null;
        }
        return new C4249f(dVarB, dVarB2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4248e) {
            C4248e c4248e = (C4248e) obj;
            if (Intrinsics.areEqual(this.f36170a, c4248e.f36170a) && this.f36171b == c4248e.f36171b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f36171b) + (this.f36170a.hashCode() * 31);
    }
}
