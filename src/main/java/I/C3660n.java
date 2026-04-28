package i;

import M.AbstractC0561e0;
import M.InterfaceC0592z;
import M.L0;
import M.T;
import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import com.formal.shortsky.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import m.InterfaceC3900y;
import m.MenuC3888m;
import n.r1;

/* JADX INFO: renamed from: i.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3660n implements InterfaceC0592z, InterfaceC3900y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f33063a;

    public /* synthetic */ C3660n(v vVar) {
        this.f33063a = vVar;
    }

    @Override // m.InterfaceC3900y
    public void a(MenuC3888m menuC3888m, boolean z3) {
        u uVar;
        MenuC3888m menuC3888mK = menuC3888m.k();
        int i7 = 0;
        boolean z7 = menuC3888mK != menuC3888m;
        if (z7) {
            menuC3888m = menuC3888mK;
        }
        v vVar = this.f33063a;
        u[] uVarArr = vVar.f33104L;
        int length = uVarArr != null ? uVarArr.length : 0;
        while (true) {
            if (i7 < length) {
                uVar = uVarArr[i7];
                if (uVar != null && uVar.f33083h == menuC3888m) {
                    break;
                } else {
                    i7++;
                }
            } else {
                uVar = null;
                break;
            }
        }
        if (uVar != null) {
            if (!z7) {
                vVar.s(uVar, z3);
            } else {
                vVar.q(uVar.f33076a, uVar, menuC3888mK);
                vVar.s(uVar, true);
            }
        }
    }

    @Override // m.InterfaceC3900y
    public boolean g(MenuC3888m menuC3888m) {
        Window.Callback callback;
        if (menuC3888m != menuC3888m.k()) {
            return true;
        }
        v vVar = this.f33063a;
        if (!vVar.f33099F || (callback = vVar.f33126l.getCallback()) == null || vVar.f33109Q) {
            return true;
        }
        callback.onMenuOpened(108, menuC3888m);
        return true;
    }

    @Override // M.InterfaceC0592z
    public L0 onApplyWindowInsets(View view, L0 l0) {
        boolean z3;
        View view2;
        L0 l0F;
        boolean z7;
        int iD = l0.d();
        v vVar = this.f33063a;
        vVar.getClass();
        int iD2 = l0.d();
        ActionBarContextView actionBarContextView = vVar.f33136v;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z3 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vVar.f33136v.getLayoutParams();
            if (vVar.f33136v.isShown()) {
                if (vVar.f33121c0 == null) {
                    vVar.f33121c0 = new Rect();
                    vVar.f33122d0 = new Rect();
                }
                Rect rect = vVar.f33121c0;
                Rect rect2 = vVar.f33122d0;
                rect.set(l0.b(), l0.d(), l0.c(), l0.a());
                ViewGroup viewGroup = vVar.f33094A;
                Method method = r1.f34806a;
                if (method != null) {
                    try {
                        method.invoke(viewGroup, rect, rect2);
                    } catch (Exception e2) {
                        Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e2);
                    }
                }
                int i7 = rect.top;
                int i9 = rect.left;
                int i10 = rect.right;
                ViewGroup viewGroup2 = vVar.f33094A;
                WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                L0 l0A = T.a(viewGroup2);
                int iB = l0A == null ? 0 : l0A.b();
                int iC = l0A == null ? 0 : l0A.c();
                if (marginLayoutParams.topMargin == i7 && marginLayoutParams.leftMargin == i9 && marginLayoutParams.rightMargin == i10) {
                    z7 = false;
                } else {
                    marginLayoutParams.topMargin = i7;
                    marginLayoutParams.leftMargin = i9;
                    marginLayoutParams.rightMargin = i10;
                    z7 = true;
                }
                Context context = vVar.k;
                if (i7 <= 0 || vVar.f33096C != null) {
                    View view3 = vVar.f33096C;
                    if (view3 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
                        int i11 = marginLayoutParams2.height;
                        int i12 = marginLayoutParams.topMargin;
                        if (i11 != i12 || marginLayoutParams2.leftMargin != iB || marginLayoutParams2.rightMargin != iC) {
                            marginLayoutParams2.height = i12;
                            marginLayoutParams2.leftMargin = iB;
                            marginLayoutParams2.rightMargin = iC;
                            vVar.f33096C.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view4 = new View(context);
                    vVar.f33096C = view4;
                    view4.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iB;
                    layoutParams.rightMargin = iC;
                    vVar.f33094A.addView(vVar.f33096C, -1, layoutParams);
                }
                View view5 = vVar.f33096C;
                z = view5 != null;
                if (z && view5.getVisibility() != 0) {
                    View view6 = vVar.f33096C;
                    view6.setBackgroundColor((view6.getWindowSystemUiVisibility() & 8192) != 0 ? C.h.getColor(context, R.color.abc_decor_view_status_guard_light) : C.h.getColor(context, R.color.abc_decor_view_status_guard));
                }
                if (!vVar.H && z) {
                    iD2 = 0;
                }
                z3 = z;
                z = z7;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z3 = false;
            } else {
                z3 = false;
                z = false;
            }
            if (z) {
                vVar.f33136v.setLayoutParams(marginLayoutParams);
            }
        }
        View view7 = vVar.f33096C;
        if (view7 != null) {
            view7.setVisibility(z3 ? 0 : 8);
        }
        if (iD != iD2) {
            l0F = l0.f(l0.b(), iD2, l0.c(), l0.a());
            view2 = view;
        } else {
            view2 = view;
            l0F = l0;
        }
        return AbstractC0561e0.j(view2, l0F);
    }
}
