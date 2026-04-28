package com.google.firebase.installations;

import B4.b;
import N6.f;
import P6.d;
import P6.e;
import Yb.l;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import k6.g;
import o6.InterfaceC4124a;
import o6.InterfaceC4125b;
import p6.C4212a;
import p6.C4213b;
import p6.C4220i;
import p6.InterfaceC4214c;
import p6.q;
import q6.j;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static e lambda$getComponents$0(InterfaceC4214c interfaceC4214c) {
        return new d((g) interfaceC4214c.a(g.class), interfaceC4214c.d(f.class), (ExecutorService) interfaceC4214c.g(new q(InterfaceC4124a.class, ExecutorService.class)), new j((Executor) interfaceC4214c.g(new q(InterfaceC4125b.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C4213b> getComponents() {
        C4212a c4212aA = C4213b.a(e.class);
        c4212aA.f36037a = LIBRARY_NAME;
        c4212aA.a(C4220i.a(g.class));
        c4212aA.a(new C4220i(f.class, 0, 1));
        c4212aA.a(new C4220i(new q(InterfaceC4124a.class, ExecutorService.class), 1, 0));
        c4212aA.a(new C4220i(new q(InterfaceC4125b.class, Executor.class), 1, 0));
        c4212aA.f36042f = new b(13);
        C4213b c4213bB = c4212aA.b();
        N6.e eVar = new N6.e(0);
        C4212a c4212aA2 = C4213b.a(N6.e.class);
        c4212aA2.f36041e = 1;
        c4212aA2.f36042f = new com.ss.ttvideoengine.strategy.f(eVar, 9);
        return Arrays.asList(c4213bB, c4212aA2.b(), l.M(LIBRARY_NAME, "18.0.0"));
    }
}
