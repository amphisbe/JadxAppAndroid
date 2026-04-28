package com.kwai.network.a;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class jo extends ao {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public List<w1> f22459d;

    public jo(@NonNull ul ulVar, @NonNull Map<Integer, ln> map) {
        super(ulVar, map);
    }

    @Override // com.kwai.network.a.io
    public void a() {
        n1[] n1VarArr;
        if (this.f22459d == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (w1 w1Var : this.f22459d) {
            if (w1Var != null) {
                gc.a("ADBrowserLogger", "ADTranslationTransitionExecutor transitionModel:" + u8.a(w1Var));
                if (this.f21754a.containsKey(Integer.valueOf(w1Var.f23545a)) && (n1VarArr = w1Var.f23547c) != null) {
                    for (n1 n1Var : n1VarArr) {
                        if (n1Var != null) {
                            if (this.f21754a.containsKey(Integer.valueOf(n1Var.f22778a)) && (this.f21754a.containsKey(Integer.valueOf(n1Var.f22779b)) || jn.a(n1Var.f22779b))) {
                                ln lnVar = this.f21754a.get(Integer.valueOf(n1Var.f22778a));
                                View viewC = lnVar.c();
                                int iO = jn.a(n1Var.f22779b) ? -6661 : this.f21754a.get(Integer.valueOf(n1Var.f22779b)).o();
                                if (viewC.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
                                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) viewC.getLayoutParams();
                                    u8.a(layoutParams, n1Var, iO);
                                    viewC.setTranslationX(0.0f);
                                    viewC.setTranslationY(0.0f);
                                    if (w1Var.f23546b > 0) {
                                        gc.a("ADBrowserLogger", "ADTranslationTransitionExecutor 开始构建位移动画 sceneKey:" + lnVar.k());
                                        ValueAnimator valueAnimatorA = u8.a(viewC, layoutParams, n1Var.f22781d, u8.a(this.f21755b.f23417a, n1Var.f22780c), w1Var.f23546b);
                                        if (valueAnimatorA != null) {
                                            arrayList.add(valueAnimatorA);
                                        }
                                    } else {
                                        gc.a("ADBrowserLogger", "ADTranslationTransitionExecutor 不需要动画 直接改变位置关系，sceneKey:" + lnVar.k());
                                        u8.a(this.f21755b.f23417a, layoutParams, n1Var);
                                        viewC.setLayoutParams(layoutParams);
                                    }
                                } else {
                                    gc.c("ADBrowserLogger", "ADTranslationTransitionExecutor sourceSceneView.getLayoutParams()不合法 sceneKey:" + lnVar.k());
                                }
                            } else {
                                gc.c("ADBrowserLogger", "ADTranslationTransitionExecutor sceneRelationModel不合法 sceneRelationModel：" + u8.a(n1Var));
                            }
                        }
                    }
                }
            }
        }
        a(arrayList);
    }
}
