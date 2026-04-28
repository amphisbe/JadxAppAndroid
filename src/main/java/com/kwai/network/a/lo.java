package com.kwai.network.a;

import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class lo extends ao {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List<e2> f22666d;

    public lo(@NonNull ul ulVar, @NonNull Map<Integer, ln> map) {
        super(ulVar, map);
    }

    @Override // com.kwai.network.a.io
    public void a() {
        if (this.f22666d == null) {
            return;
        }
        gc.a("ADBrowserLogger", "ADVisibilityTransitionExecutor mVisibilityTransitions" + u8.c(this.f22666d));
        ArrayList arrayList = new ArrayList();
        for (e2 e2Var : this.f22666d) {
            if (e2Var != null) {
                if (this.f21754a.containsKey(Integer.valueOf(e2Var.f21977a))) {
                    ln lnVar = this.f21754a.get(Integer.valueOf(e2Var.f21977a));
                    View viewC = lnVar.c();
                    if (e2Var.f21978b > 0) {
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewC, (Property<View, Float>) View.ALPHA, e2Var.f21979c, e2Var.f21980d);
                        objectAnimatorOfFloat.setDuration(e2Var.f21978b);
                        objectAnimatorOfFloat.addListener(new ko(this, e2Var, lnVar, viewC));
                        arrayList.add(objectAnimatorOfFloat);
                    } else if (e2Var.f21981e) {
                        gc.a("ADBrowserLogger", "ADVisibilityTransitionExecutor 直接隐藏场景" + lnVar.k());
                        lnVar.a(4);
                    } else {
                        gc.a("ADBrowserLogger", "ADVisibilityTransitionExecutor 直接展示场景" + lnVar.k());
                        lnVar.a(0);
                    }
                } else {
                    gc.f("ADBrowserLogger", "ADVisibilityTransitionExecutor 无任何可执行的场景");
                }
            }
        }
        a(arrayList);
    }
}
