package com.kwai.network.a;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.qj;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class vk extends xk<lj, dk> {
    @Override // com.kwai.network.a.jk
    @NonNull
    public aj a() {
        return new lj();
    }

    @Override // com.kwai.network.a.jk
    public int b() {
        return 11;
    }

    @Override // com.kwai.network.a.jk
    @NonNull
    public qj a(@NonNull qj.b bVar) {
        return new dk(bVar);
    }

    @Override // com.kwai.network.a.jk
    @NonNull
    public aj a(@NonNull hj hjVar, @NonNull wi wiVar, @NonNull aj ajVar, @Nullable g2 g2Var, @NonNull Map map) {
        c3 c3Var;
        lj ljVar = (lj) ajVar;
        if (g2Var != null && (c3Var = g2Var.f22116e) != null) {
            Context context = hjVar.f22311b;
            j2 j2Var = c3Var.f21856a;
            ljVar.f22650f = j2Var != null && j2Var.f22407a;
        }
        return (lj) super.a(hjVar, wiVar, ljVar, g2Var, map);
    }
}
