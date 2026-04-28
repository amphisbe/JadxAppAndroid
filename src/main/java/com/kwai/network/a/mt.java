package com.kwai.network.a;

import android.content.Context;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import g8.EnumC3521a;

/* JADX INFO: loaded from: classes3.dex */
@qs({EnumC3521a.f32385c, EnumC3521a.f32384b})
public final class mt extends ys {
    @Override // com.kwai.network.a.ys
    public int a() {
        return 1003001;
    }

    @Override // com.kwai.network.a.ys
    public String b() {
        return "RewardInitTask";
    }

    @Override // com.kwai.network.a.ys
    public String a(Throwable th) {
        String string;
        if (th == null || (string = th.toString()) == null) {
            string = "";
        }
        return "激励始化失败。t = ".concat(string);
    }

    @Override // com.kwai.network.a.ys
    public void a(Context context) {
        ServiceManager.register(tr.class, new js());
    }
}
