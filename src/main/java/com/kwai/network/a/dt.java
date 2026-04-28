package com.kwai.network.a;

import android.content.Context;
import g8.EnumC3521a;

/* JADX INFO: loaded from: classes3.dex */
@qs({EnumC3521a.f32385c, EnumC3521a.f32384b})
public final class dt extends ys {
    @Override // com.kwai.network.a.ys
    public int a() {
        return 1001001;
    }

    @Override // com.kwai.network.a.ys
    public String b() {
        return "GaidInitTask";
    }

    @Override // com.kwai.network.a.ys
    public String a(Throwable th) {
        String string;
        if (th == null || (string = th.toString()) == null) {
            string = "";
        }
        return "gaid失败。t = ".concat(string);
    }

    @Override // com.kwai.network.a.ys
    public void a(Context context) {
        c7.b();
    }
}
