package P8;

import K8.g;
import K8.h;
import L8.b;
import L8.d;
import M8.c;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends RelativeLayout implements L8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f6380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f6381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final L8.a f6382c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public a(View view) {
        super(view.getContext(), null, 0);
        L8.a aVar = view instanceof L8.a ? (L8.a) view : null;
        this.f6380a = view;
        this.f6382c = aVar;
        boolean z3 = this instanceof b;
        c cVar = c.f5811g;
        if (z3 && (aVar instanceof L8.c)) {
            a aVar2 = (a) aVar;
            if (aVar2.getSpinnerStyle() == cVar) {
                aVar2.getView().setScaleY(-1.0f);
                return;
            }
        }
        if ((this instanceof L8.c) && (aVar instanceof b)) {
            a aVar3 = (a) aVar;
            if (aVar3.getSpinnerStyle() == cVar) {
                aVar3.getView().setScaleY(-1.0f);
            }
        }
    }

    public boolean a(boolean z3) {
        L8.a aVar = this.f6382c;
        return (aVar instanceof b) && ((b) aVar).a(z3);
    }

    public void b(h hVar, int i7, int i9) {
        L8.a aVar = this.f6382c;
        if (aVar == null || aVar == this) {
            return;
        }
        aVar.b(hVar, i7, i9);
    }

    public void c(V6.c cVar, int i7, int i9) {
        L8.a aVar = this.f6382c;
        if (aVar != null && aVar != this) {
            aVar.c(cVar, i7, i9);
            return;
        }
        View view = this.f6380a;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof g) {
                cVar.E(this, ((g) layoutParams).f4767a);
            }
        }
    }

    public void d(h hVar, M8.b bVar, M8.b bVar2) {
        L8.a aVar = this.f6382c;
        if (aVar == null || aVar == this) {
            return;
        }
        if ((this instanceof b) && (aVar instanceof L8.c)) {
            boolean z3 = bVar.f5802b;
            if (z3 && z3 && !bVar.f5803c) {
                bVar = M8.b.values()[bVar.ordinal() - 1];
            }
            boolean z7 = bVar2.f5802b;
            if (z7 && z7 && !bVar2.f5803c) {
                bVar2 = M8.b.values()[bVar2.ordinal() - 1];
            }
        } else if ((this instanceof L8.c) && (aVar instanceof b)) {
            boolean z10 = bVar.f5801a;
            if (z10 && z10 && !bVar.f5803c) {
                bVar = M8.b.values()[bVar.ordinal() + 1];
            }
            boolean z11 = bVar2.f5801a;
            if (z11 && z11 && !bVar2.f5803c) {
                bVar2 = M8.b.values()[bVar2.ordinal() + 1];
            }
        }
        aVar.d(hVar, bVar, bVar2);
    }

    public int e(h hVar, boolean z3) {
        L8.a aVar = this.f6382c;
        if (aVar == null || aVar == this) {
            return 0;
        }
        return aVar.e(hVar, z3);
    }

    public final boolean equals(Object obj) {
        if (super.equals(obj)) {
            return true;
        }
        return (obj instanceof L8.a) && getView() == ((a) ((L8.a) obj)).getView();
    }

    public void f(boolean z3, float f5, int i7, int i9, int i10) {
        L8.a aVar = this.f6382c;
        if (aVar == null || aVar == this) {
            return;
        }
        aVar.f(z3, f5, i7, i9, i10);
    }

    public void g(d dVar, int i7, int i9) {
        L8.a aVar = this.f6382c;
        if (aVar == null || aVar == this) {
            return;
        }
        aVar.g(dVar, i7, i9);
    }

    @NonNull
    public c getSpinnerStyle() {
        int i7;
        c cVar = this.f6381b;
        if (cVar != null) {
            return cVar;
        }
        L8.a aVar = this.f6382c;
        if (aVar != null && aVar != this) {
            return ((a) aVar).getSpinnerStyle();
        }
        View view = this.f6380a;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof g) {
                c cVar2 = ((g) layoutParams).f4768b;
                this.f6381b = cVar2;
                if (cVar2 != null) {
                    return cVar2;
                }
            }
            if (layoutParams != null && ((i7 = layoutParams.height) == 0 || i7 == -1)) {
                c[] cVarArr = c.f5812h;
                for (int i9 = 0; i9 < 5; i9++) {
                    c cVar3 = cVarArr[i9];
                    if (cVar3.f5815c) {
                        this.f6381b = cVar3;
                        return cVar3;
                    }
                }
            }
        }
        c cVar4 = c.f5808d;
        this.f6381b = cVar4;
        return cVar4;
    }

    @NonNull
    public View getView() {
        View view = this.f6380a;
        return view == null ? this : view;
    }

    public final boolean h() {
        L8.a aVar = this.f6382c;
        return (aVar == null || aVar == this || !((a) aVar).h()) ? false : true;
    }

    public final void i(float f5, int i7, int i9) {
        L8.a aVar = this.f6382c;
        if (aVar == null || aVar == this) {
            return;
        }
        ((a) aVar).i(f5, i7, i9);
    }

    public void setPrimaryColors(int... iArr) {
        L8.a aVar = this.f6382c;
        if (aVar == null || aVar == this) {
            return;
        }
        aVar.setPrimaryColors(iArr);
    }
}
