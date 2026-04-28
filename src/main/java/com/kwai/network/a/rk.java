package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.qj;
import com.kwai.network.a.zj;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class rk extends xk<zj.a, zj> {
    @Override // com.kwai.network.a.jk
    @NonNull
    public aj a() {
        return new zj.a();
    }

    @Override // com.kwai.network.a.jk
    public int b() {
        return 6;
    }

    @Override // com.kwai.network.a.jk
    @NonNull
    public qj a(@NonNull qj.b bVar) {
        return new zj(bVar);
    }

    @Override // com.kwai.network.a.jk
    @NonNull
    public aj a(@NonNull hj hjVar, @NonNull wi wiVar, @NonNull aj ajVar, @Nullable g2 g2Var, @NonNull Map map) {
        k2 k2Var;
        zj.a aVar = (zj.a) ajVar;
        if (g2Var != null && (k2Var = g2Var.f22117f) != null) {
            aVar.f23928f = new wh().a(hjVar.f22311b, wiVar, hjVar.f22312c, k2Var.f22475a, map);
            aVar.f23929g = Arrays.asList(k2Var.f22476b);
        }
        return (zj.a) super.a(hjVar, wiVar, aVar, g2Var, map);
    }
}
