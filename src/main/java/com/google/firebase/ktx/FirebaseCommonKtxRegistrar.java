package com.google.firebase.ktx;

import K9.p;
import U6.a;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o6.InterfaceC4124a;
import o6.InterfaceC4125b;
import o6.c;
import o6.d;
import ob.AbstractC4167w;
import p6.C4212a;
import p6.C4213b;
import p6.C4220i;
import p6.q;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/firebase/ktx/FirebaseCommonKtxRegistrar;", "Lcom/google/firebase/components/ComponentRegistrar;", "<init>", "()V", "", "Lp6/b;", "getComponents", "()Ljava/util/List;", "com.google.firebase-firebase-common"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFirebase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Firebase.kt\ncom/google/firebase/ktx/FirebaseCommonKtxRegistrar\n+ 2 Firebase.kt\ncom/google/firebase/ktx/FirebaseKt\n*L\n1#1,158:1\n152#2,6:159\n152#2,6:165\n152#2,6:171\n152#2,6:177\n*S KotlinDebug\n*F\n+ 1 Firebase.kt\ncom/google/firebase/ktx/FirebaseCommonKtxRegistrar\n*L\n143#1:159,6\n144#1:165,6\n145#1:171,6\n146#1:177,6\n*E\n"})
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C4213b> getComponents() {
        C4212a c4212aB = C4213b.b(new q(InterfaceC4124a.class, AbstractC4167w.class));
        c4212aB.a(new C4220i(new q(InterfaceC4124a.class, Executor.class), 1, 0));
        c4212aB.f36042f = a.f7839b;
        C4213b c4213bB = c4212aB.b();
        Intrinsics.checkNotNullExpressionValue(c4213bB, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        C4212a c4212aB2 = C4213b.b(new q(c.class, AbstractC4167w.class));
        c4212aB2.a(new C4220i(new q(c.class, Executor.class), 1, 0));
        c4212aB2.f36042f = a.f7840c;
        C4213b c4213bB2 = c4212aB2.b();
        Intrinsics.checkNotNullExpressionValue(c4213bB2, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        C4212a c4212aB3 = C4213b.b(new q(InterfaceC4125b.class, AbstractC4167w.class));
        c4212aB3.a(new C4220i(new q(InterfaceC4125b.class, Executor.class), 1, 0));
        c4212aB3.f36042f = a.f7841d;
        C4213b c4213bB3 = c4212aB3.b();
        Intrinsics.checkNotNullExpressionValue(c4213bB3, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        C4212a c4212aB4 = C4213b.b(new q(d.class, AbstractC4167w.class));
        c4212aB4.a(new C4220i(new q(d.class, Executor.class), 1, 0));
        c4212aB4.f36042f = a.f7842e;
        C4213b c4213bB4 = c4212aB4.b();
        Intrinsics.checkNotNullExpressionValue(c4213bB4, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        return p.f0(c4213bB, c4213bB2, c4213bB3, c4213bB4);
    }
}
