package com.kwai.network.a;

import android.content.Context;
import com.kuaishou.commercial.utility.ioc.ServiceManager;

/* JADX INFO: loaded from: classes3.dex */
public final class at extends ys {
    @Override // com.kwai.network.a.ys
    public int a() {
        return 1002011;
    }

    @Override // com.kwai.network.a.ys
    public String b() {
        return "DataMonitorInitTask";
    }

    @Override // com.kwai.network.a.ys
    public String a(Throwable th) {
        return "DataMonitorInitTask init error";
    }

    @Override // com.kwai.network.a.ys
    public void a(Context context) {
        ServiceManager.register(w.class, new zr());
    }
}
