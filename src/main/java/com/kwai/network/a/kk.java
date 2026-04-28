package com.kwai.network.a;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.qj;
import com.kwai.network.a.rj;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class kk extends pk<rj.a, rj> {
    @Override // com.kwai.network.a.jk
    @NonNull
    public aj a() {
        return new rj.a();
    }

    @Override // com.kwai.network.a.jk
    public int b() {
        return 1;
    }

    @Override // com.kwai.network.a.jk
    @NonNull
    public qj a(@NonNull qj.b bVar) {
        return new rj(bVar);
    }

    @Override // com.kwai.network.a.jk
    @NonNull
    public aj a(@NonNull hj hjVar, @NonNull wi wiVar, @NonNull aj ajVar, @Nullable g2 g2Var, @NonNull Map map) {
        t2 t2Var;
        rj.a aVar = (rj.a) ajVar;
        if (g2Var != null && (t2Var = g2Var.f22114c) != null) {
            Context context = hjVar.f22311b;
            if (wiVar != null) {
                zk zkVar = (zk) ((yk) wiVar).a(zk.class);
                boolean zB = u8.b();
                String strA = u8.a(zkVar, t2Var.f23283a);
                String strA2 = u8.a(zkVar, t2Var.f23286d);
                String strA3 = u8.a(zkVar, t2Var.f23284b);
                String strA4 = u8.a(zkVar, t2Var.f23287e);
                aVar.f23206h = u8.a(t2Var.f23285c);
                if (!TextUtils.isEmpty(strA2) && zB) {
                    strA = strA2;
                }
                aVar.f23204f = strA;
                aVar.f23207i = u8.a(wiVar, t2Var.f23288f, 0);
                if (!TextUtils.isEmpty(strA4) && zB) {
                    strA3 = strA4;
                }
                aVar.f23205g = strA3;
            }
        }
        return (rj.a) super.a(hjVar, wiVar, aVar, g2Var, map);
    }
}
