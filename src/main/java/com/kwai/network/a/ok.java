package com.kwai.network.a;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.qj;
import com.kwai.network.a.wj;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ok extends pk<wj.a, wj> {
    @Override // com.kwai.network.a.jk
    @NonNull
    public aj a() {
        return new wj.a();
    }

    @Override // com.kwai.network.a.jk
    public int b() {
        return 12;
    }

    @Override // com.kwai.network.a.jk
    @NonNull
    public qj a(@NonNull qj.b bVar) {
        return new wj(bVar);
    }

    @Override // com.kwai.network.a.jk
    @NonNull
    public aj a(@NonNull hj hjVar, @NonNull wi wiVar, @NonNull aj ajVar, @Nullable g2 g2Var, @NonNull Map map) {
        wj.a aVar = (wj.a) ajVar;
        if (g2Var != null && g2Var.f22118g != null) {
            zk zkVar = (zk) ((yk) wiVar).a(zk.class);
            Context context = hjVar.f22311b;
            h3 h3Var = g2Var.f22118g;
            j2 j2Var = h3Var.f22240i;
            boolean z3 = false;
            aVar.f23655n = j2Var != null && j2Var.f22407a;
            j2 j2Var2 = h3Var.f22232a;
            aVar.f23649f = j2Var2 != null && j2Var2.f22407a;
            j2 j2Var3 = h3Var.f22233b;
            aVar.f23650g = j2Var3 != null && j2Var3.f22407a;
            j2 j2Var4 = h3Var.f22235d;
            if (j2Var4 != null && j2Var4.f22407a) {
                z3 = true;
            }
            aVar.f23652i = z3;
            aVar.f23651h = h3Var.f22234c;
            aVar.f23653l = u8.a(zkVar, h3Var.f22237f);
            aVar.j = u8.a(zkVar, h3Var.f22236e);
            aVar.k = u8.a(zkVar, h3Var.f22238g);
            aVar.f23654m = hl.f(h3Var.f22239h);
        }
        return (wj.a) super.a(hjVar, wiVar, aVar, g2Var, map);
    }
}
