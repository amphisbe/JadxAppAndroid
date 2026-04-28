package ua;

import Ya.l;
import ba.z;
import ha.o;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import qa.C4286d;
import wa.C4568a;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ z[] f37883g = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(g.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Ya.i f37884f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(C4286d c4286d, A5.e c5) {
        super(c5, c4286d, o.f32901m);
        Intrinsics.checkNotNullParameter(c5, "c");
        l lVar = ((C4568a) c5.f190b).f38600a;
        f fVar = f.f37882a;
        lVar.getClass();
        this.f37884f = new Ya.i(lVar, fVar);
    }

    @Override // ua.b, la.InterfaceC3855b
    public final Map a() {
        return (Map) U8.b.v(this.f37884f, f37883g[0]);
    }
}
