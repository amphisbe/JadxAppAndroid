package com.kwai.network.a;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import g8.EnumC3521a;

/* JADX INFO: loaded from: classes3.dex */
@qs({EnumC3521a.f32385c})
public class ct extends ys {
    @Override // com.kwai.network.a.ys
    public int a() {
        return 1002004;
    }

    @Override // com.kwai.network.a.ys
    public String b() {
        return "DownloadInitTask";
    }

    @Override // com.kwai.network.a.ys
    public String a(@Nullable Throwable th) {
        StringBuilder sb2 = new StringBuilder("网络库下载服务始化失败。t = ");
        sb2.append(th != null ? th.toString() : "");
        return sb2.toString();
    }

    @Override // com.kwai.network.a.ys
    public void a(@NonNull Context context) {
        ServiceManager.register(x.class, new as());
    }
}
