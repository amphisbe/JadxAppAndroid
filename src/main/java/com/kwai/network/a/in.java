package com.kwai.network.a;

import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class in extends fn<i1, String> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Map<Integer, ln> f22371b;

    public in(@NonNull ul ulVar, @NonNull i1 i1Var, @NonNull Map<Integer, ln> map) {
        super(ulVar, i1Var);
        this.f22371b = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.kwai.network.a.gn
    @Nullable
    public Object a() {
        long jE;
        Pair<ln, View> pairA = tl.a(this.f22371b, ((i1) this.f22098a).f22326b);
        if (pairA == null || ((ln) pairA.first).j() == null || ((ln) pairA.first).j().f23706b == null) {
            gc.c("ADBrowserLogger", "ADReadAttributeFunction 查找view失败，viewKey: " + ((i1) this.f22098a).f22326b);
            return null;
        }
        qj<?> qjVar = ((ln) pairA.first).j().f23706b;
        i1 i1Var = (i1) this.f22098a;
        int i7 = i1Var.f22327c;
        if (i7 == 1) {
            return String.valueOf(u8.a(i1Var.f22326b, i7, qjVar));
        }
        if (i7 != 2) {
            return null;
        }
        int i9 = i1Var.f22326b;
        bl blVarA = u8.a(qjVar);
        fl flVar = (fl) ((yk) qjVar.f23119c.f23132h).a(fl.class);
        if (i7 != 2 || flVar == null) {
            jE = 0;
        } else {
            qj<?> qjVarA = flVar.a(i9);
            if (qjVarA instanceof wj) {
                wj wjVar = (wj) qjVarA;
                jE = (wjVar.k.e() * ((long) wjVar.j.getLoopingCount())) + wjVar.k.g();
            } else {
                u8.b(blVarA, "key doesn't match the node type");
                jE = 0;
            }
        }
        return String.valueOf(jE);
    }
}
