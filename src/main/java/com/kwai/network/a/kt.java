package com.kwai.network.a;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import g8.EnumC3521a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@qs({EnumC3521a.f32385c, EnumC3521a.f32384b})
public class kt extends ys {
    @Override // com.kwai.network.a.ys
    public int a() {
        return 1002004;
    }

    @Override // com.kwai.network.a.ys
    public String b() {
        return "NetInitTask";
    }

    @Override // com.kwai.network.a.ys
    public String a(@Nullable Throwable th) {
        StringBuilder sb2 = new StringBuilder("网络库始化失败。t = ");
        sb2.append(th != null ? th.toString() : "");
        return sb2.toString();
    }

    @Override // com.kwai.network.a.ys
    public void a(@NonNull Context context) {
        boolean z3 = b6.f21779a;
        Intrinsics.checkNotNullParameter(context, "context");
        gc.a("NetIdcManager", "initNetIdcConfig initializeCompleted = " + b6.f21779a + " isInitializing = " + b6.f21780b);
        if (!b6.f21779a && !b6.f21780b) {
            b6.f21780b = true;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
            b6.f21786h = applicationContext;
            C3139f.a(new c6(context));
        }
        ServiceManager.register(c0.class, new is());
    }
}
