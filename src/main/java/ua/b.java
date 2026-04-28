package ua;

import K9.F;
import K9.t;
import K9.x;
import Va.A;
import Ya.l;
import Za.AbstractC0685y;
import Za.B;
import ba.z;
import java.util.Map;
import ka.InterfaceC3803S;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import qa.C4286d;
import va.InterfaceC4540g;
import wa.C4568a;
import za.InterfaceC4748a;

/* JADX INFO: loaded from: classes4.dex */
public class b implements InterfaceC4540g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ z[] f37870e = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(b.class), "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;"))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ia.c f37871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC3803S f37872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ya.i f37873c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC4748a f37874d;

    public b(A5.e c5, C4286d c4286d, Ia.c fqName) {
        InterfaceC3803S NO_SOURCE;
        Intrinsics.checkNotNullParameter(c5, "c");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        this.f37871a = fqName;
        if (c4286d != null) {
            NO_SOURCE = ((C4568a) c5.f190b).j.a(c4286d);
        } else {
            NO_SOURCE = InterfaceC3803S.f33984a;
            Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
        }
        this.f37872b = NO_SOURCE;
        l lVar = ((C4568a) c5.f190b).f38600a;
        A a3 = new A(14, c5, this);
        lVar.getClass();
        this.f37873c = new Ya.i(lVar, a3);
        this.f37874d = c4286d != null ? (InterfaceC4748a) t.D0(c4286d.b()) : null;
    }

    @Override // la.InterfaceC3855b
    public Map a() {
        F.x();
        return x.f4883a;
    }

    @Override // la.InterfaceC3855b
    public final Ia.c b() {
        return this.f37871a;
    }

    @Override // la.InterfaceC3855b
    public final InterfaceC3803S getSource() {
        return this.f37872b;
    }

    @Override // la.InterfaceC3855b
    public final AbstractC0685y getType() {
        Object objV = U8.b.v(this.f37873c, f37870e[0]);
        Intrinsics.checkNotNullExpressionValue(objV, "getValue(...)");
        return (B) objV;
    }
}
