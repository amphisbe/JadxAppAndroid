package com.kwai.network.a;

import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class eo extends ao {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public List<j1> f22030d;

    public eo(@NonNull ul ulVar, @NonNull Map<Integer, ln> map) {
        super(ulVar, map);
    }

    @Override // com.kwai.network.a.io
    public void a() {
        String str;
        if (this.f22030d == null) {
            gc.c("ADBrowserLogger", "ADRenderContentTransitionExecutor 执行失败 mADRenderContentTransitionModels 为空");
            return;
        }
        gc.a("ADBrowserLogger", "ADRenderContentTransitionExecutor mADRenderContentTransitionModels: " + u8.c(this.f22030d));
        for (j1 j1Var : this.f22030d) {
            if (j1Var == null) {
                str = "ADRenderContentTransitionExecutor renderContentTransitionModel为空";
            } else {
                Pair<ln, View> pairA = tl.a(this.f21754a, j1Var.f22405a);
                if (pairA == null || ((ln) pairA.first).j() == null || ((ln) pairA.first).j().f23706b == null) {
                    str = "ADRenderContentTransiti 查找view失败，viewKey: " + j1Var.f22405a;
                } else {
                    xh xhVarJ = ((ln) pairA.first).j();
                    qj<?> qjVar = xhVarJ.f23706b;
                    if (qjVar != null) {
                        qjVar.a("attribute", !jn.b(j1Var.f22405a) ? new ArrayList<>() : Collections.singletonList(Integer.valueOf(j1Var.f22405a)), j1Var.f22406b);
                        if (xhVarJ.f23706b != null) {
                            wh whVar = new wh();
                            qj<?> qjVar2 = xhVarJ.f23706b;
                            whVar.c(qjVar2);
                            whVar.a(qjVar2);
                            whVar.b(qjVar2);
                        }
                    }
                }
            }
            gc.c("ADBrowserLogger", str);
        }
    }
}
