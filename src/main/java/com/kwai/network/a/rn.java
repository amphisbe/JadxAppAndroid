package com.kwai.network.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class rn implements zk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final List<zk> f23216a;

    public rn(@NonNull ul ulVar, @NonNull zk zkVar) {
        ArrayList arrayList = new ArrayList();
        this.f23216a = arrayList;
        arrayList.add(new xn(ulVar));
        arrayList.add(new sn(ulVar));
        arrayList.add(zkVar);
    }

    @Override // com.kwai.network.a.zk
    @NonNull
    public String a(@NonNull String str) {
        Iterator<zk> it = this.f23216a.iterator();
        String strA = "";
        while (it.hasNext()) {
            strA = it.next().a(str);
            if (!TextUtils.isEmpty(strA)) {
                break;
            }
        }
        return strA;
    }
}
