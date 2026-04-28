package Xa;

import Ja.AbstractC0496c;
import K9.AbstractC0528l;
import Za.AbstractC0685y;
import ea.B0;
import ea.C3379A;
import ea.C3405w;
import java.io.ByteArrayInputStream;
import java.lang.reflect.Type;
import ka.C3804T;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import kotlin.jvm.internal.Intrinsics;
import na.AbstractC4069g;
import na.C4068f;

/* JADX INFO: loaded from: classes4.dex */
public final class q implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f8541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f8542d;

    public /* synthetic */ q(int i7, Object obj, Object obj2, Object obj3) {
        this.f8539a = i7;
        this.f8540b = obj;
        this.f8541c = obj2;
        this.f8542d = obj3;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f8539a) {
            case 0:
                return ((AbstractC0496c) this.f8540b).b((ByteArrayInputStream) this.f8541c, ((Va.j) ((s) this.f8542d).f8553b.f1488a).f8008p);
            case 1:
                C3405w this$0 = (C3405w) this.f8541c;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                C3379A this$1 = (C3379A) this.f8542d;
                Intrinsics.checkNotNullParameter(this$1, "this$1");
                InterfaceC3814i interfaceC3814iD = ((AbstractC0685y) this.f8540b).h0().d();
                if (!(interfaceC3814iD instanceof InterfaceC3811f)) {
                    throw new V9.a("Supertype not a class: " + interfaceC3814iD);
                }
                Class clsK = B0.k((InterfaceC3811f) interfaceC3814iD);
                if (clsK == null) {
                    throw new V9.a("Unsupported superclass of " + this$0 + ": " + interfaceC3814iD);
                }
                boolean zAreEqual = Intrinsics.areEqual(this$1.f31473b.getSuperclass(), clsK);
                Class cls = this$1.f31473b;
                if (zAreEqual) {
                    Type genericSuperclass = cls.getGenericSuperclass();
                    Intrinsics.checkNotNull(genericSuperclass);
                    return genericSuperclass;
                }
                Class<?>[] interfaces = cls.getInterfaces();
                Intrinsics.checkNotNullExpressionValue(interfaces, "getInterfaces(...)");
                int iX0 = AbstractC0528l.x0(clsK, interfaces);
                if (iX0 >= 0) {
                    Type type = cls.getGenericInterfaces()[iX0];
                    Intrinsics.checkNotNull(type);
                    return type;
                }
                throw new V9.a("No superclass of " + this$0 + " in Java reflection for " + interfaceC3814iD);
            default:
                return new C4068f((AbstractC4069g) this.f8542d, (Ya.o) this.f8540b, (C3804T) this.f8541c);
        }
    }

    public q(AbstractC4069g abstractC4069g, Ya.o oVar, C3804T c3804t) {
        this.f8539a = 2;
        this.f8542d = abstractC4069g;
        this.f8540b = oVar;
        this.f8541c = c3804t;
    }
}
