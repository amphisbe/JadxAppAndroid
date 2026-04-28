package com.google.firebase.analytics.connector.internal;

import M6.b;
import N6.e;
import T6.a;
import X2.f;
import Yb.l;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzdy;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import k6.g;
import m6.C3924b;
import m6.InterfaceC3923a;
import n6.C4034b;
import p6.C4212a;
import p6.C4213b;
import p6.C4220i;
import p6.C4222k;
import p6.InterfaceC4214c;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@KeepForSdk
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    public static InterfaceC3923a lambda$getComponents$0(InterfaceC4214c interfaceC4214c) {
        boolean z3;
        g gVar = (g) interfaceC4214c.a(g.class);
        Context context = (Context) interfaceC4214c.a(Context.class);
        b bVar = (b) interfaceC4214c.a(b.class);
        Preconditions.checkNotNull(gVar);
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(bVar);
        Preconditions.checkNotNull(context.getApplicationContext());
        if (C3924b.f34514c == null) {
            synchronized (C3924b.class) {
                if (C3924b.f34514c == null) {
                    Bundle bundle = new Bundle(1);
                    gVar.a();
                    if ("[DEFAULT]".equals(gVar.f33935b)) {
                        ((C4222k) bVar).a(new f(3), new e(29));
                        gVar.a();
                        a aVar = (a) gVar.f33940g.get();
                        synchronized (aVar) {
                            z3 = aVar.f7601b;
                        }
                        bundle.putBoolean("dataCollectionDefaultEnabled", z3);
                    }
                    C3924b.f34514c = new C3924b(zzdy.zza(context, (String) null, (String) null, (String) null, bundle).zzb());
                }
            }
        }
        return C3924b.f34514c;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    @Keep
    @SuppressLint({"MissingPermission"})
    @KeepForSdk
    public List<C4213b> getComponents() {
        C4212a c4212aA = C4213b.a(InterfaceC3923a.class);
        c4212aA.a(C4220i.a(g.class));
        c4212aA.a(C4220i.a(Context.class));
        c4212aA.a(C4220i.a(b.class));
        c4212aA.f36042f = new C4034b();
        c4212aA.c();
        return Arrays.asList(c4212aA.b(), l.M("fire-analytics", "22.1.2"));
    }
}
