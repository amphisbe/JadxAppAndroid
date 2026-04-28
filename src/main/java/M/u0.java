package M;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class u0 extends WindowInsetsAnimation$Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I5.n f5567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f5568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f5569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f5570d;

    public u0(I5.n nVar) {
        super(0);
        this.f5570d = new HashMap();
        this.f5567a = nVar;
    }

    public final x0 a(WindowInsetsAnimation windowInsetsAnimation) {
        x0 x0Var = (x0) this.f5570d.get(windowInsetsAnimation);
        if (x0Var == null) {
            x0Var = new x0(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                x0Var.f5576a = new v0(windowInsetsAnimation);
            }
            this.f5570d.put(windowInsetsAnimation, x0Var);
        }
        return x0Var;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        I5.n nVar = this.f5567a;
        a(windowInsetsAnimation);
        ((View) nVar.f4071d).setTranslationY(0.0f);
        this.f5570d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        I5.n nVar = this.f5567a;
        a(windowInsetsAnimation);
        View view = (View) nVar.f4071d;
        int[] iArr = (int[]) nVar.f4072e;
        view.getLocationOnScreen(iArr);
        nVar.f4068a = iArr[1];
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.f5569c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.f5569c = arrayList2;
            this.f5568b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation windowInsetsAnimationK = A0.q.k(list.get(size));
            x0 x0VarA = a(windowInsetsAnimationK);
            x0VarA.f5576a.d(windowInsetsAnimationK.getFraction());
            this.f5569c.add(x0VarA);
        }
        I5.n nVar = this.f5567a;
        L0 l0H = L0.h(null, windowInsets);
        nVar.a(l0H, this.f5568b);
        return l0H.g();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        I5.n nVar = this.f5567a;
        a(windowInsetsAnimation);
        E.d dVarC = E.d.c(bounds.getLowerBound());
        E.d dVarC2 = E.d.c(bounds.getUpperBound());
        View view = (View) nVar.f4071d;
        int[] iArr = (int[]) nVar.f4072e;
        view.getLocationOnScreen(iArr);
        int i7 = nVar.f4068a - iArr[1];
        nVar.f4069b = i7;
        view.setTranslationY(i7);
        A0.q.m();
        return A0.q.i(dVarC.d(), dVarC2.d());
    }
}
