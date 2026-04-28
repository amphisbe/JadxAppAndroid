package com.google.firebase.sessions;

import K9.p;
import N9.i;
import O6.b;
import P6.e;
import X6.C0650m;
import X6.C0652o;
import X6.E;
import X6.I;
import X6.InterfaceC0657u;
import X6.L;
import X6.N;
import X6.V;
import X6.W;
import Yb.l;
import Z6.k;
import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import k6.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import o6.InterfaceC4124a;
import o6.InterfaceC4125b;
import ob.AbstractC4167w;
import p6.C4212a;
import p6.C4213b;
import p6.C4220i;
import p6.InterfaceC4214c;
import p6.q;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0001\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\b\u001a0\u0012,\u0012*\u0012\u000e\b\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006 \u0007*\u0014\u0012\u000e\b\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;", "Lcom/google/firebase/components/ComponentRegistrar;", "<init>", "()V", "", "Lp6/b;", "", "kotlin.jvm.PlatformType", "getComponents", "()Ljava/util/List;", "Companion", "X6/o", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {
    private static final C0652o Companion = new C0652o();
    private static final String LIBRARY_NAME = "fire-sessions";
    private static final q backgroundDispatcher;
    private static final q blockingDispatcher;
    private static final q firebaseApp;
    private static final q firebaseInstallationsApi;
    private static final q sessionLifecycleServiceBinder;
    private static final q sessionsSettings;
    private static final q transportFactory;

    static {
        q qVarA = q.a(g.class);
        Intrinsics.checkNotNullExpressionValue(qVarA, "unqualified(FirebaseApp::class.java)");
        firebaseApp = qVarA;
        q qVarA2 = q.a(e.class);
        Intrinsics.checkNotNullExpressionValue(qVarA2, "unqualified(FirebaseInstallationsApi::class.java)");
        firebaseInstallationsApi = qVarA2;
        q qVar = new q(InterfaceC4124a.class, AbstractC4167w.class);
        Intrinsics.checkNotNullExpressionValue(qVar, "qualified(Background::cl…neDispatcher::class.java)");
        backgroundDispatcher = qVar;
        q qVar2 = new q(InterfaceC4125b.class, AbstractC4167w.class);
        Intrinsics.checkNotNullExpressionValue(qVar2, "qualified(Blocking::clas…neDispatcher::class.java)");
        blockingDispatcher = qVar2;
        q qVarA3 = q.a(l5.e.class);
        Intrinsics.checkNotNullExpressionValue(qVarA3, "unqualified(TransportFactory::class.java)");
        transportFactory = qVarA3;
        q qVarA4 = q.a(k.class);
        Intrinsics.checkNotNullExpressionValue(qVarA4, "unqualified(SessionsSettings::class.java)");
        sessionsSettings = qVarA4;
        q qVarA5 = q.a(V.class);
        Intrinsics.checkNotNullExpressionValue(qVarA5, "unqualified(SessionLifec…erviceBinder::class.java)");
        sessionLifecycleServiceBinder = qVarA5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C0650m getComponents$lambda$0(InterfaceC4214c interfaceC4214c) {
        Object objG = interfaceC4214c.g(firebaseApp);
        Intrinsics.checkNotNullExpressionValue(objG, "container[firebaseApp]");
        Object objG2 = interfaceC4214c.g(sessionsSettings);
        Intrinsics.checkNotNullExpressionValue(objG2, "container[sessionsSettings]");
        Object objG3 = interfaceC4214c.g(backgroundDispatcher);
        Intrinsics.checkNotNullExpressionValue(objG3, "container[backgroundDispatcher]");
        Object objG4 = interfaceC4214c.g(sessionLifecycleServiceBinder);
        Intrinsics.checkNotNullExpressionValue(objG4, "container[sessionLifecycleServiceBinder]");
        return new C0650m((g) objG, (k) objG2, (i) objG3, (V) objG4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final N getComponents$lambda$1(InterfaceC4214c interfaceC4214c) {
        return new N();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final I getComponents$lambda$2(InterfaceC4214c interfaceC4214c) {
        Object objG = interfaceC4214c.g(firebaseApp);
        Intrinsics.checkNotNullExpressionValue(objG, "container[firebaseApp]");
        g gVar = (g) objG;
        Object objG2 = interfaceC4214c.g(firebaseInstallationsApi);
        Intrinsics.checkNotNullExpressionValue(objG2, "container[firebaseInstallationsApi]");
        e eVar = (e) objG2;
        Object objG3 = interfaceC4214c.g(sessionsSettings);
        Intrinsics.checkNotNullExpressionValue(objG3, "container[sessionsSettings]");
        k kVar = (k) objG3;
        b bVarB = interfaceC4214c.b(transportFactory);
        Intrinsics.checkNotNullExpressionValue(bVarB, "container.getProvider(transportFactory)");
        A4.i iVar = new A4.i(bVarB);
        Object objG4 = interfaceC4214c.g(backgroundDispatcher);
        Intrinsics.checkNotNullExpressionValue(objG4, "container[backgroundDispatcher]");
        return new L(gVar, eVar, kVar, iVar, (i) objG4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k getComponents$lambda$3(InterfaceC4214c interfaceC4214c) {
        Object objG = interfaceC4214c.g(firebaseApp);
        Intrinsics.checkNotNullExpressionValue(objG, "container[firebaseApp]");
        Object objG2 = interfaceC4214c.g(blockingDispatcher);
        Intrinsics.checkNotNullExpressionValue(objG2, "container[blockingDispatcher]");
        Object objG3 = interfaceC4214c.g(backgroundDispatcher);
        Intrinsics.checkNotNullExpressionValue(objG3, "container[backgroundDispatcher]");
        Object objG4 = interfaceC4214c.g(firebaseInstallationsApi);
        Intrinsics.checkNotNullExpressionValue(objG4, "container[firebaseInstallationsApi]");
        return new k((g) objG, (i) objG2, (i) objG3, (e) objG4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC0657u getComponents$lambda$4(InterfaceC4214c interfaceC4214c) {
        g gVar = (g) interfaceC4214c.g(firebaseApp);
        gVar.a();
        Context context = gVar.f33934a;
        Intrinsics.checkNotNullExpressionValue(context, "container[firebaseApp].applicationContext");
        Object objG = interfaceC4214c.g(backgroundDispatcher);
        Intrinsics.checkNotNullExpressionValue(objG, "container[backgroundDispatcher]");
        return new E(context, (i) objG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final V getComponents$lambda$5(InterfaceC4214c interfaceC4214c) {
        Object objG = interfaceC4214c.g(firebaseApp);
        Intrinsics.checkNotNullExpressionValue(objG, "container[firebaseApp]");
        return new W((g) objG);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C4213b> getComponents() {
        C4212a c4212aA = C4213b.a(C0650m.class);
        c4212aA.f36037a = LIBRARY_NAME;
        q qVar = firebaseApp;
        c4212aA.a(C4220i.b(qVar));
        q qVar2 = sessionsSettings;
        c4212aA.a(C4220i.b(qVar2));
        q qVar3 = backgroundDispatcher;
        c4212aA.a(C4220i.b(qVar3));
        c4212aA.a(C4220i.b(sessionLifecycleServiceBinder));
        c4212aA.f36042f = new B4.b(18);
        c4212aA.c();
        C4213b c4213bB = c4212aA.b();
        C4212a c4212aA2 = C4213b.a(N.class);
        c4212aA2.f36037a = "session-generator";
        c4212aA2.f36042f = new B4.b(19);
        C4213b c4213bB2 = c4212aA2.b();
        C4212a c4212aA3 = C4213b.a(I.class);
        c4212aA3.f36037a = "session-publisher";
        c4212aA3.a(new C4220i(qVar, 1, 0));
        q qVar4 = firebaseInstallationsApi;
        c4212aA3.a(C4220i.b(qVar4));
        c4212aA3.a(new C4220i(qVar2, 1, 0));
        c4212aA3.a(new C4220i(transportFactory, 1, 1));
        c4212aA3.a(new C4220i(qVar3, 1, 0));
        c4212aA3.f36042f = new B4.b(20);
        C4213b c4213bB3 = c4212aA3.b();
        C4212a c4212aA4 = C4213b.a(k.class);
        c4212aA4.f36037a = "sessions-settings";
        c4212aA4.a(new C4220i(qVar, 1, 0));
        c4212aA4.a(C4220i.b(blockingDispatcher));
        c4212aA4.a(new C4220i(qVar3, 1, 0));
        c4212aA4.a(new C4220i(qVar4, 1, 0));
        c4212aA4.f36042f = new B4.b(21);
        C4213b c4213bB4 = c4212aA4.b();
        C4212a c4212aA5 = C4213b.a(InterfaceC0657u.class);
        c4212aA5.f36037a = "sessions-datastore";
        c4212aA5.a(new C4220i(qVar, 1, 0));
        c4212aA5.a(new C4220i(qVar3, 1, 0));
        c4212aA5.f36042f = new B4.b(22);
        C4213b c4213bB5 = c4212aA5.b();
        C4212a c4212aA6 = C4213b.a(V.class);
        c4212aA6.f36037a = "sessions-service-binder";
        c4212aA6.a(new C4220i(qVar, 1, 0));
        c4212aA6.f36042f = new B4.b(23);
        return p.f0(c4213bB, c4213bB2, c4213bB3, c4213bB4, c4213bB5, c4212aA6.b(), l.M(LIBRARY_NAME, "2.0.7"));
    }
}
