package ea;

import Za.AbstractC0685y;
import ba.EnumC1011p;
import ba.InterfaceC1012q;
import ka.InterfaceC3798M;
import ka.InterfaceC3800O;
import ka.InterfaceC3809d;
import ka.InterfaceC3827v;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import na.C4061Q;

/* JADX INFO: loaded from: classes4.dex */
public final class Y implements InterfaceC1012q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ ba.z[] f31516e = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Y.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Y.class), "annotations", "getAnnotations()Ljava/util/List;"))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f31517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final EnumC1011p f31519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v0 f31520d;

    public Y(r callable, int i7, EnumC1011p kind, W9.a computeDescriptor) {
        Intrinsics.checkNotNullParameter(callable, "callable");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(computeDescriptor, "computeDescriptor");
        this.f31517a = callable;
        this.f31518b = i7;
        this.f31519c = kind;
        this.f31520d = com.bumptech.glide.c.r(null, computeDescriptor);
        com.bumptech.glide.c.r(null, new W(this, 0));
    }

    public final InterfaceC3798M a() {
        ba.z zVar = f31516e[0];
        Object objInvoke = this.f31520d.invoke();
        Intrinsics.checkNotNullExpressionValue(objInvoke, "getValue(...)");
        return (InterfaceC3798M) objInvoke;
    }

    public final r0 b() {
        AbstractC0685y type = a().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return new r0(type, new W(this, 1));
    }

    public final boolean c() {
        InterfaceC3798M interfaceC3798MA = a();
        C4061Q c4061q = interfaceC3798MA instanceof C4061Q ? (C4061Q) interfaceC3798MA : null;
        if (c4061q != null) {
            return Pa.e.a(c4061q);
        }
        return false;
    }

    public final boolean d() {
        InterfaceC3798M interfaceC3798MA = a();
        return (interfaceC3798MA instanceof C4061Q) && ((C4061Q) interfaceC3798MA).j != null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Y) {
            Y y10 = (Y) obj;
            if (Intrinsics.areEqual(this.f31517a, y10.f31517a)) {
                if (this.f31518b == y10.f31518b) {
                    return true;
                }
            }
        }
        return false;
    }

    public final String getName() {
        InterfaceC3798M interfaceC3798MA = a();
        C4061Q c4061q = interfaceC3798MA instanceof C4061Q ? (C4061Q) interfaceC3798MA : null;
        if (c4061q == null || c4061q.d().U()) {
            return null;
        }
        Ia.f name = c4061q.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        if (name.f4116b) {
            return null;
        }
        return name.b();
    }

    public final int hashCode() {
        return Integer.hashCode(this.f31518b) + (this.f31517a.hashCode() * 31);
    }

    public final String toString() {
        String strB;
        Ka.i iVar = y0.f31636a;
        Intrinsics.checkNotNullParameter(this, "parameter");
        StringBuilder sb2 = new StringBuilder();
        int iOrdinal = this.f31519c.ordinal();
        if (iOrdinal == 0) {
            sb2.append("instance parameter");
        } else if (iOrdinal == 1) {
            sb2.append("extension receiver parameter");
        } else {
            if (iOrdinal != 2) {
                throw new A0.f();
            }
            sb2.append("parameter #" + this.f31518b + ' ' + getName());
        }
        sb2.append(" of ");
        InterfaceC3809d interfaceC3809dF = this.f31517a.f();
        if (interfaceC3809dF instanceof InterfaceC3800O) {
            strB = y0.c((InterfaceC3800O) interfaceC3809dF);
        } else {
            if (!(interfaceC3809dF instanceof InterfaceC3827v)) {
                throw new IllegalStateException(("Illegal callable: " + interfaceC3809dF).toString());
            }
            strB = y0.b((InterfaceC3827v) interfaceC3809dF);
        }
        sb2.append(strB);
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
