package I5;

import M.AbstractC0561e0;
import M.L0;
import M.M0;
import M.O0;
import M.P0;
import M.S;
import android.content.res.ColorStateList;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.WeakHashMap;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Boolean f4054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final L0 f4055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Window f4056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4057d;

    public l(FrameLayout frameLayout, L0 l0) {
        ColorStateList colorStateListG;
        this.f4055b = l0;
        Z5.g gVar = BottomSheetBehavior.B(frameLayout).f20133i;
        if (gVar != null) {
            colorStateListG = gVar.f8783a.f8770c;
        } else {
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            colorStateListG = S.g(frameLayout);
        }
        if (colorStateListG != null) {
            this.f4054a = Boolean.valueOf(com.facebook.appevents.g.r(colorStateListG.getDefaultColor()));
            return;
        }
        ColorStateList colorStateListM = AbstractC4550a.m(frameLayout.getBackground());
        Integer numValueOf = colorStateListM != null ? Integer.valueOf(colorStateListM.getDefaultColor()) : null;
        if (numValueOf != null) {
            this.f4054a = Boolean.valueOf(com.facebook.appevents.g.r(numValueOf.intValue()));
        } else {
            this.f4054a = null;
        }
    }

    @Override // I5.d
    public final void a(View view) {
        d(view);
    }

    @Override // I5.d
    public final void b(View view) {
        d(view);
    }

    @Override // I5.d
    public final void c(int i7, View view) {
        d(view);
    }

    public final void d(View view) {
        U8.b m02;
        U8.b m03;
        int top = view.getTop();
        L0 l0 = this.f4055b;
        if (top < l0.d()) {
            Window window = this.f4056c;
            if (window != null) {
                Boolean bool = this.f4054a;
                boolean zBooleanValue = bool == null ? this.f4057d : bool.booleanValue();
                A4.i iVar = new A4.i(window.getDecorView());
                if (Build.VERSION.SDK_INT >= 30) {
                    O0 o02 = new O0(window.getInsetsController(), iVar);
                    o02.f5496e = window;
                    m03 = o02;
                } else {
                    m03 = new M0(window, iVar);
                }
                m03.H(zBooleanValue);
            }
            view.setPadding(view.getPaddingLeft(), l0.d() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
            return;
        }
        if (view.getTop() != 0) {
            Window window2 = this.f4056c;
            if (window2 != null) {
                boolean z3 = this.f4057d;
                A4.i iVar2 = new A4.i(window2.getDecorView());
                if (Build.VERSION.SDK_INT >= 30) {
                    O0 o03 = new O0(window2.getInsetsController(), iVar2);
                    o03.f5496e = window2;
                    m02 = o03;
                } else {
                    m02 = new M0(window2, iVar2);
                }
                m02.H(z3);
            }
            view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
        }
    }

    public final void e(Window window) {
        if (this.f4056c == window) {
            return;
        }
        this.f4056c = window;
        if (window != null) {
            this.f4057d = new P0(window, window.getDecorView()).f5497a.y();
        }
    }
}
