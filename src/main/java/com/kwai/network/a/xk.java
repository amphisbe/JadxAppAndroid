package com.kwai.network.a;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwai.network.a.aj;
import com.kwai.network.a.fk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class xk<T extends aj, R extends fk<T>> extends jk<T, R> {
    @Override // com.kwai.network.a.jk
    public void a(@NonNull Context context, @NonNull wi wiVar, @NonNull nj njVar, @NonNull y2 y2Var, @NonNull qj qjVar, @NonNull Map map) {
        fk fkVar = (fk) qjVar;
        y2[] y2VarArr = y2Var.f23735f;
        if (y2VarArr == null || y2VarArr.length <= 0) {
            return;
        }
        ik ikVar = new ik();
        List listAsList = Arrays.asList(y2Var.f23735f);
        ArrayList arrayList = new ArrayList();
        if (u8.a((List<?>) listAsList)) {
            Iterator it = listAsList.iterator();
            while (it.hasNext()) {
                qj<?> qjVarA = ikVar.a(context, wiVar, njVar, (y2) it.next(), map);
                if (qjVarA != null) {
                    arrayList.add(qjVarA);
                } else {
                    u8.d((bl) ((yk) wiVar).a(bl.class), "当前节点解析无效，为空 null");
                }
            }
        }
        if (u8.a(arrayList)) {
            fkVar.getClass();
            if (u8.a(arrayList)) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    fkVar.a((qj<?>) it2.next());
                }
            }
        }
    }
}
