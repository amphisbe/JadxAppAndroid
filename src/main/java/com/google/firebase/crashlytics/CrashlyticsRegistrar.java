package com.google.firebase.crashlytics;

import P6.e;
import Y6.a;
import Y6.d;
import Yb.l;
import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import com.ss.ttvideoengine.strategy.f;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import k6.g;
import kotlin.jvm.internal.Intrinsics;
import m6.InterfaceC3923a;
import o6.InterfaceC4124a;
import o6.InterfaceC4125b;
import o6.c;
import p6.C4212a;
import p6.C4213b;
import p6.C4220i;
import p6.q;
import r6.C4350b;

/* JADX INFO: loaded from: classes3.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f20502d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f20503a = new q(InterfaceC4124a.class, ExecutorService.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f20504b = new q(InterfaceC4125b.class, ExecutorService.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f20505c = new q(c.class, ExecutorService.class);

    static {
        d subscriberName = d.f8653a;
        Y6.c cVar = Y6.c.f8651a;
        Intrinsics.checkNotNullParameter(subscriberName, "subscriberName");
        Map dependencies = Y6.c.f8652b;
        if (dependencies.containsKey(subscriberName)) {
            Log.d("SessionsDependencies", "Dependency " + subscriberName + " already added.");
            return;
        }
        Intrinsics.checkNotNullExpressionValue(dependencies, "dependencies");
        dependencies.put(subscriberName, new a(new xb.c(true)));
        Log.d("SessionsDependencies", "Dependency to " + subscriberName + " added.");
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        C4212a c4212aA = C4213b.a(C4350b.class);
        c4212aA.f36037a = "fire-cls";
        c4212aA.a(C4220i.a(g.class));
        c4212aA.a(C4220i.a(e.class));
        c4212aA.a(new C4220i(this.f20503a, 1, 0));
        c4212aA.a(new C4220i(this.f20504b, 1, 0));
        c4212aA.a(new C4220i(this.f20505c, 1, 0));
        c4212aA.a(new C4220i(s6.a.class, 0, 2));
        c4212aA.a(new C4220i(InterfaceC3923a.class, 0, 2));
        c4212aA.a(new C4220i(W6.a.class, 0, 2));
        c4212aA.f36042f = new f(this, 11);
        c4212aA.c();
        return Arrays.asList(c4212aA.b(), l.M("fire-cls", "19.3.0"));
    }
}
