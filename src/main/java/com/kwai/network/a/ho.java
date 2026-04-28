package com.kwai.network.a;

import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ho extends ao {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public List<q1> f22319d;

    public ho(@NonNull ul ulVar, @NonNull Map<Integer, ln> map) {
        super(ulVar, map);
    }

    @Override // com.kwai.network.a.io
    public void a() {
        if (this.f22319d == null) {
            return;
        }
        gc.a("ADBrowserLogger", "ADTemplateTransitionExecutor mVisibilityTransitions" + u8.c(this.f22319d));
        ArrayList arrayList = new ArrayList();
        for (q1 q1Var : this.f22319d) {
            if (q1Var == null) {
                gc.c("ADBrowserLogger", "ADTemplateTransitionExecutor ADTemplateTransitionModel不合法");
            } else if (jn.b(q1Var.f23055a)) {
                if (this.f21754a.containsKey(Integer.valueOf(q1Var.f23055a))) {
                    ln lnVar = this.f21754a.get(Integer.valueOf(q1Var.f23055a));
                    int i7 = q1Var.f23057c;
                    if (1 == i7 || 2 == i7) {
                        boolean zB = u8.b();
                        View viewC = lnVar.c();
                        ViewGroup.LayoutParams layoutParams = viewC.getLayoutParams();
                        int iF = lnVar.f() + (layoutParams instanceof RelativeLayout.LayoutParams ? ((RelativeLayout.LayoutParams) layoutParams).getMarginStart() : 0);
                        float[] fArr = new float[2];
                        int canvasWidth = zB ? this.f21755b.f23418b.getCanvasWidth() + iF : -iF;
                        if (1 == q1Var.f23057c) {
                            fArr[0] = canvasWidth;
                            fArr[1] = 0.0f;
                        } else {
                            fArr[0] = 0.0f;
                            fArr[1] = canvasWidth;
                        }
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewC, (Property<View, Float>) View.TRANSLATION_X, fArr);
                        objectAnimatorOfFloat.setDuration(q1Var.f23056b);
                        objectAnimatorOfFloat.addListener(new go(this, q1Var, lnVar, viewC));
                        arrayList.add(objectAnimatorOfFloat);
                    } else {
                        gc.c("ADBrowserLogger", "ADTemplateTransitionExecutor 暂不支持的模板类型 transitionModel.template：" + q1Var.f23057c);
                    }
                } else {
                    gc.f("ADBrowserLogger", "ADTemplateTransitionExecutor 无任何可执行的场景");
                }
            }
        }
        a(arrayList);
    }
}
