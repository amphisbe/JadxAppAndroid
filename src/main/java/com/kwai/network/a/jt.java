package com.kwai.network.a;

import android.content.Context;
import androidx.annotation.Nullable;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import g8.EnumC3521a;

/* JADX INFO: loaded from: classes3.dex */
@qs({EnumC3521a.f32385c})
public class jt extends ys {
    @Override // com.kwai.network.a.ys
    public int a() {
        return 1002006;
    }

    @Override // com.kwai.network.a.ys
    public String b() {
        return "MediaPlayerInitTask";
    }

    @Override // com.kwai.network.a.ys
    public String a(@Nullable Throwable th) {
        StringBuilder sb2 = new StringBuilder("视频初始化失败 t: ");
        sb2.append(th != null ? th.toString() : "");
        return sb2.toString();
    }

    @Override // com.kwai.network.a.ys
    public void a(Context context) {
        ServiceManager.register(b0.class, new gs());
    }
}
