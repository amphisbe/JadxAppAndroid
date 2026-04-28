package i;

import M.AbstractC0561e0;
import M.P;
import Za.J;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: i.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3661o extends P4.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f33064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f33065d;

    public /* synthetic */ C3661o(Object obj, int i7) {
        this.f33064c = i7;
        this.f33065d = obj;
    }

    @Override // P4.f, M.InterfaceC0583p0
    public void b() {
        Object obj = this.f33065d;
        switch (this.f33064c) {
            case 0:
                ((RunnableC3659m) obj).f33062b.f33136v.setVisibility(0);
                break;
            case 1:
                v vVar = (v) obj;
                vVar.f33136v.setVisibility(0);
                if (vVar.f33136v.getParent() instanceof View) {
                    View view = (View) vVar.f33136v.getParent();
                    WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                    P.c(view);
                }
                break;
        }
    }

    @Override // M.InterfaceC0583p0
    public final void c() {
        Object obj = this.f33065d;
        switch (this.f33064c) {
            case 0:
                RunnableC3659m runnableC3659m = (RunnableC3659m) obj;
                runnableC3659m.f33062b.f33136v.setAlpha(1.0f);
                v vVar = runnableC3659m.f33062b;
                vVar.f33139y.d(null);
                vVar.f33139y = null;
                break;
            case 1:
                v vVar2 = (v) obj;
                vVar2.f33136v.setAlpha(1.0f);
                vVar2.f33139y.d(null);
                vVar2.f33139y = null;
                break;
            default:
                J j = (J) obj;
                ((v) j.f8937c).f33136v.setVisibility(8);
                v vVar3 = (v) j.f8937c;
                PopupWindow popupWindow = vVar3.f33137w;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (vVar3.f33136v.getParent() instanceof View) {
                    View view = (View) vVar3.f33136v.getParent();
                    WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                    P.c(view);
                }
                vVar3.f33136v.e();
                vVar3.f33139y.d(null);
                vVar3.f33139y = null;
                ViewGroup viewGroup = vVar3.f33094A;
                WeakHashMap weakHashMap2 = AbstractC0561e0.f5514a;
                P.c(viewGroup);
                break;
        }
    }
}
