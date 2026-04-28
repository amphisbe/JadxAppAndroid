package com.kwai.network.a;

import android.content.Context;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import g8.EnumC3521a;

/* JADX INFO: loaded from: classes3.dex */
@qs({EnumC3521a.f32385c, EnumC3521a.f32384b})
public class zs extends ys {
    @Override // com.kwai.network.a.ys
    public int a() {
        return 1002001;
    }

    @Override // com.kwai.network.a.ys
    public String b() {
        return "CrashInitTask";
    }

    @Override // com.kwai.network.a.ys
    public String a(Throwable th) {
        StringBuilder sb2 = new StringBuilder("Crash收集器服务初始化失败。t = ");
        sb2.append(th != null ? th.toString() : "");
        return sb2.toString();
    }

    @Override // com.kwai.network.a.ys
    public void a(Context context) {
        ServiceManager.register(y.class, new bs());
        qp.a(context);
    }
}
