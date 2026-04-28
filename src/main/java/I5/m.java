package I5;

import M.AbstractC0561e0;
import M.S;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.formal.shortsky.R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import i.x;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class m extends x {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f4058q = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public BottomSheetBehavior f4059f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public FrameLayout f4060g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CoordinatorLayout f4061h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public FrameLayout f4062i;
    public boolean j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4063l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public l f4064m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4065n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public com.facebook.applinks.a f4066o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public k f4067p;

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
        if (this.f4059f == null) {
            f();
        }
        super.cancel();
    }

    public final void f() {
        if (this.f4060g == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), R.layout.design_bottom_sheet_dialog, null);
            this.f4060g = frameLayout;
            this.f4061h = (CoordinatorLayout) frameLayout.findViewById(R.id.coordinator);
            FrameLayout frameLayout2 = (FrameLayout) this.f4060g.findViewById(R.id.design_bottom_sheet);
            this.f4062i = frameLayout2;
            BottomSheetBehavior bottomSheetBehaviorB = BottomSheetBehavior.B(frameLayout2);
            this.f4059f = bottomSheetBehaviorB;
            k kVar = this.f4067p;
            ArrayList arrayList = bottomSheetBehaviorB.f20116W;
            if (!arrayList.contains(kVar)) {
                arrayList.add(kVar);
            }
            this.f4059f.G(this.j);
            this.f4066o = new com.facebook.applinks.a(this.f4059f, this.f4062i);
        }
    }

    public final FrameLayout g(View view, int i7, ViewGroup.LayoutParams layoutParams) {
        int i9 = 0;
        f();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f4060g.findViewById(R.id.coordinator);
        if (i7 != 0 && view == null) {
            view = getLayoutInflater().inflate(i7, (ViewGroup) coordinatorLayout, false);
        }
        if (this.f4065n) {
            FrameLayout frameLayout = this.f4062i;
            A4.i iVar = new A4.i(this, 15);
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            S.u(frameLayout, iVar);
        }
        this.f4062i.removeAllViews();
        if (layoutParams == null) {
            this.f4062i.addView(view);
        } else {
            this.f4062i.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(R.id.touch_outside).setOnClickListener(new h(this, i9));
        AbstractC0561e0.p(this.f4062i, new i(this, i9));
        this.f4062i.setOnTouchListener(new j(0));
        return this.f4060g;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            boolean z3 = this.f4065n && Color.alpha(window.getNavigationBarColor()) < 255;
            FrameLayout frameLayout = this.f4060g;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z3);
            }
            CoordinatorLayout coordinatorLayout = this.f4061h;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z3);
            }
            T8.a.t(window, !z3);
            l lVar = this.f4064m;
            if (lVar != null) {
                lVar.e(window);
            }
        }
        com.facebook.applinks.a aVar = this.f4066o;
        if (aVar == null) {
            return;
        }
        boolean z7 = this.j;
        View view = (View) aVar.f19559d;
        T5.d dVar = (T5.d) aVar.f19557b;
        if (z7) {
            if (dVar != null) {
                dVar.b((T5.b) aVar.f19558c, view, false);
            }
        } else if (dVar != null) {
            dVar.c(view);
        }
    }

    @Override // i.x, d.q, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(0);
            window.addFlags(Integer.MIN_VALUE);
            window.setLayout(-1, -1);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        T5.d dVar;
        l lVar = this.f4064m;
        if (lVar != null) {
            lVar.e(null);
        }
        com.facebook.applinks.a aVar = this.f4066o;
        if (aVar == null || (dVar = (T5.d) aVar.f19557b) == null) {
            return;
        }
        dVar.c((View) aVar.f19559d);
    }

    @Override // d.q, android.app.Dialog
    public final void onStart() {
        super.onStart();
        BottomSheetBehavior bottomSheetBehavior = this.f4059f;
        if (bottomSheetBehavior == null || bottomSheetBehavior.f20105L != 5) {
            return;
        }
        bottomSheetBehavior.I(4);
    }

    @Override // android.app.Dialog
    public final void setCancelable(boolean z3) {
        com.facebook.applinks.a aVar;
        super.setCancelable(z3);
        if (this.j != z3) {
            this.j = z3;
            BottomSheetBehavior bottomSheetBehavior = this.f4059f;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.G(z3);
            }
            if (getWindow() == null || (aVar = this.f4066o) == null) {
                return;
            }
            boolean z7 = this.j;
            View view = (View) aVar.f19559d;
            T5.d dVar = (T5.d) aVar.f19557b;
            if (z7) {
                if (dVar != null) {
                    dVar.b((T5.b) aVar.f19558c, view, false);
                }
            } else if (dVar != null) {
                dVar.c(view);
            }
        }
    }

    @Override // android.app.Dialog
    public final void setCanceledOnTouchOutside(boolean z3) {
        super.setCanceledOnTouchOutside(z3);
        if (z3 && !this.j) {
            this.j = true;
        }
        this.k = z3;
        this.f4063l = true;
    }

    @Override // i.x, d.q, android.app.Dialog
    public final void setContentView(int i7) {
        super.setContentView(g(null, i7, null));
    }

    @Override // i.x, d.q, android.app.Dialog
    public final void setContentView(View view) {
        super.setContentView(g(view, 0, null));
    }

    @Override // i.x, d.q, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(g(view, 0, layoutParams));
    }
}
