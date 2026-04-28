package com.kwai.network.a;

import android.content.Context;
import androidx.annotation.Nullable;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import g8.EnumC3521a;

/* JADX INFO: loaded from: classes3.dex */
@qs({EnumC3521a.f32385c, EnumC3521a.f32384b})
public class xs extends ys {
    @Override // com.kwai.network.a.ys
    public int a() {
        return 1002008;
    }

    @Override // com.kwai.network.a.ys
    public String b() {
        return "AdLoggerInitTask";
    }

    @Override // com.kwai.network.a.ys
    public String a(@Nullable Throwable th) {
        StringBuilder sb2 = new StringBuilder("日志库初始化异常。t = ");
        sb2.append(th != null ? th.toString() : "");
        return sb2.toString();
    }

    @Override // com.kwai.network.a.ys
    public void a(Context context) {
        ServiceManager.register(d0.class, new fs());
        c9.a();
    }
}
