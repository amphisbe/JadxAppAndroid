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
public final class k extends b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ z[] f37892g = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(k.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Ya.i f37893f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(C4286d annotation, A5.e c5) {
        super(c5, annotation, o.f32908t);
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        Intrinsics.checkNotNullParameter(c5, "c");
        l lVar = ((C4568a) c5.f190b).f38600a;
        j jVar = new j(this, 0);
        lVar.getClass();
        this.f37893f = new Ya.i(lVar, jVar);
    }

    @Override // ua.b, la.InterfaceC3855b
    public final Map a() {
        return (Map) U8.b.v(this.f37893f, f37892g[0]);
    }
}
