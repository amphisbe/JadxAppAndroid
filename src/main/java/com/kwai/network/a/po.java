package com.kwai.network.a;

import androidx.annotation.NonNull;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class po extends mo<c1> {
    public po(@NonNull ul ulVar, @NonNull Map<Integer, ln> map, @NonNull c1 c1Var) {
        super(ulVar, map, c1Var);
    }

    @Override // com.kwai.network.a.so
    public boolean a() {
        gc.a("ADBrowserLogger", "触发器将要执行了execute 触发器类型：ADGeneralTrigger 触发器key: " + e());
        d();
        return true;
    }

    @Override // com.kwai.network.a.so
    public void b() {
        c();
    }
}
