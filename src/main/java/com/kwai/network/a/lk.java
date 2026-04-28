package com.kwai.network.a;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.qj;
import com.kwai.network.a.sj;
import com.kwai.network.a.w2;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class lk extends pk<sj.a, sj> {
    @Override // com.kwai.network.a.jk
    @NonNull
    public aj a() {
        return new sj.a();
    }

    @Override // com.kwai.network.a.jk
    public int b() {
        return 2;
    }

    @Override // com.kwai.network.a.jk
    @NonNull
    public qj a(@NonNull qj.b bVar) {
        return new sj(bVar);
    }

    @Override // com.kwai.network.a.jk
    @NonNull
    public aj a(@NonNull hj hjVar, @NonNull wi wiVar, @NonNull aj ajVar, @Nullable g2 g2Var, @NonNull Map map) {
        ArrayList arrayList;
        ArrayList arrayList2;
        sj.a aVar = (sj.a) ajVar;
        if (g2Var != null && g2Var.f22115d != null) {
            zk zkVar = (zk) ((yk) wiVar).a(zk.class);
            Context context = hjVar.f22311b;
            w2 w2Var = g2Var.f22115d;
            p2 p2Var = w2Var.f23549b;
            aVar.f23259g = p2Var != null ? p2Var.f22975a : 1.0f;
            p2 p2Var2 = w2Var.f23550c;
            aVar.j = p2Var2 != null ? p2Var2.f22975a : 0.0f;
            j2 j2Var = w2Var.f23553f;
            aVar.k = j2Var != null && j2Var.f22407a;
            j2 j2Var2 = w2Var.f23551d;
            aVar.f23260h = j2Var2 != null && j2Var2.f22407a;
            aVar.f23261i = hl.b(w2Var.f23552e) == 2 ? 2 : 1;
            aVar.f23258f = u8.a(zkVar, w2Var.f23548a);
            w2.c[] cVarArr = w2Var.f23554g;
            ArrayList arrayList3 = null;
            if (u8.a(cVarArr)) {
                arrayList = new ArrayList();
                for (w2.c cVar : cVarArr) {
                    if (!TextUtils.isEmpty(cVar.f23565b) && !TextUtils.isEmpty(cVar.f23564a)) {
                        arrayList.add(cVar);
                    }
                }
            } else {
                arrayList = null;
            }
            aVar.f23262l = arrayList;
            w2.a[] aVarArr = w2Var.f23555h;
            if (u8.a(aVarArr)) {
                arrayList2 = new ArrayList();
                for (w2.a aVar2 : aVarArr) {
                    if (!TextUtils.isEmpty(aVar2.f23559b) && !TextUtils.isEmpty(aVar2.f23558a)) {
                        arrayList2.add(aVar2);
                    }
                }
            } else {
                arrayList2 = null;
            }
            aVar.f23263m = arrayList2;
            w2.b[] bVarArr = w2Var.k;
            if (u8.a(bVarArr)) {
                arrayList3 = new ArrayList();
                for (w2.b bVar : bVarArr) {
                    if (u8.a(bVar.f23561a) && !TextUtils.isEmpty(bVar.f23562b)) {
                        arrayList3.add(bVar);
                    }
                }
            }
            aVar.f23264n = arrayList3;
            int iD = hl.d(w2Var.f23556i);
            aVar.f23265o = iD != 1 ? iD != 2 ? iD != 3 ? iD != 4 ? iD != 5 ? ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.CENTER : ImageView.ScaleType.FIT_CENTER : ImageView.ScaleType.FIT_START : ImageView.ScaleType.FIT_END : ImageView.ScaleType.FIT_XY;
        }
        return (sj.a) super.a(hjVar, wiVar, aVar, g2Var, map);
    }
}
