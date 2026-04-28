package com.google.firebase.datatransport;

import B4.b;
import G6.a;
import Yb.l;
import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import l5.e;
import m5.C3920a;
import o5.o;
import p6.C4212a;
import p6.C4213b;
import p6.C4220i;
import p6.InterfaceC4214c;
import p6.q;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ e lambda$getComponents$0(InterfaceC4214c interfaceC4214c) {
        o.b((Context) interfaceC4214c.a(Context.class));
        return o.a().c(C3920a.f34501f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ e lambda$getComponents$1(InterfaceC4214c interfaceC4214c) {
        o.b((Context) interfaceC4214c.a(Context.class));
        return o.a().c(C3920a.f34501f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ e lambda$getComponents$2(InterfaceC4214c interfaceC4214c) {
        o.b((Context) interfaceC4214c.a(Context.class));
        return o.a().c(C3920a.f34500e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    public List<C4213b> getComponents() {
        C4212a c4212aA = C4213b.a(e.class);
        c4212aA.f36037a = LIBRARY_NAME;
        c4212aA.a(C4220i.a(Context.class));
        c4212aA.f36042f = new b(7);
        C4213b c4213bB = c4212aA.b();
        C4212a c4212aB = C4213b.b(new q(a.class, e.class));
        c4212aB.a(C4220i.a(Context.class));
        c4212aB.f36042f = new b(8);
        C4213b c4213bB2 = c4212aB.b();
        C4212a c4212aB2 = C4213b.b(new q(G6.b.class, e.class));
        c4212aB2.a(C4220i.a(Context.class));
        c4212aB2.f36042f = new b(9);
        return Arrays.asList(c4213bB, c4213bB2, c4212aB2.b(), l.M(LIBRARY_NAME, "19.0.0"));
    }
}
