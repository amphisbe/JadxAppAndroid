package Gb;

import Eb.b0;
import Fb.AbstractC0478b;
import a.AbstractC0687a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public class o implements Fb.o, Db.d, Db.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f3434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC0478b f3435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final W9.l f3436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Fb.h f3437d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3438e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f3439f;

    public o(AbstractC0478b abstractC0478b, W9.l lVar, char c5) {
        this.f3434a = new ArrayList();
        this.f3435b = abstractC0478b;
        this.f3436c = lVar;
        this.f3437d = abstractC0478b.f3081a;
    }

    @Override // Db.b
    public final void A(Cb.g descriptor, int i7, String value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(value, "value");
        String tag = L(descriptor, i7);
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(value, "value");
        N(Yb.d.H(value), tag);
    }

    @Override // Db.d
    public final void B(char c5) {
        String tag = (String) M();
        Intrinsics.checkNotNullParameter(tag, "tag");
        N(Yb.d.H(String.valueOf(c5)), tag);
    }

    @Override // Db.d
    public final Db.b C(Cb.g descriptor, int i7) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return b(descriptor);
    }

    @Override // Db.d
    public final void D(int i7) {
        String tag = (String) M();
        Intrinsics.checkNotNullParameter(tag, "tag");
        N(Yb.d.G(Integer.valueOf(i7)), tag);
    }

    @Override // Fb.o
    public final void E(Fb.j element) {
        Intrinsics.checkNotNullParameter(element, "element");
        v(Fb.m.f3119a, element);
    }

    @Override // Db.d
    public final void F(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        String tag = (String) M();
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(value, "value");
        N(Yb.d.H(value), tag);
    }

    public final void G(Cb.g descriptor, int i7, Ab.c serializer, Object obj) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        this.f3434a.add(L(descriptor, i7));
        AbstractC0687a.h(this, serializer, obj);
    }

    public final void H(Object obj, double d9) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "tag");
        N(Yb.d.G(Double.valueOf(d9)), key);
        if (this.f3437d.k) {
            return;
        }
        if (Double.isInfinite(d9) || Double.isNaN(d9)) {
            Double value = Double.valueOf(d9);
            String output = K().toString();
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(output, "output");
            throw new h(l.p(value, key, output), 1);
        }
    }

    public final void I(Object obj, float f5) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "tag");
        N(Yb.d.G(Float.valueOf(f5)), key);
        if (this.f3437d.k) {
            return;
        }
        if (Float.isInfinite(f5) || Float.isNaN(f5)) {
            Float value = Float.valueOf(f5);
            String output = K().toString();
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(output, "output");
            throw new h(l.p(value, key, output), 1);
        }
    }

    public final Db.d J(Object obj, Cb.g inlineDescriptor) {
        String tag = (String) obj;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(inlineDescriptor, "inlineDescriptor");
        if (x.a(inlineDescriptor)) {
            return new b(this, tag);
        }
        Intrinsics.checkNotNullParameter(inlineDescriptor, "inlineDescriptor");
        this.f3434a.add(tag);
        return this;
    }

    public Fb.j K() {
        switch (this.f3438e) {
            case 0:
                Fb.j jVar = (Fb.j) this.f3439f;
                if (jVar != null) {
                    return jVar;
                }
                throw new IllegalArgumentException("Primitive element has not been recorded. Is call to .encodeXxx is missing in serializer?");
            case 1:
                return new Fb.w((LinkedHashMap) this.f3439f);
            default:
                return new Fb.c((ArrayList) this.f3439f);
        }
    }

    public final String L(Cb.g descriptor, int i7) {
        String childName;
        Intrinsics.checkNotNullParameter(descriptor, "<this>");
        switch (this.f3438e) {
            case 2:
                Intrinsics.checkNotNullParameter(descriptor, "descriptor");
                childName = String.valueOf(i7);
                break;
            default:
                Intrinsics.checkNotNullParameter(descriptor, "descriptor");
                childName = descriptor.e(i7);
                break;
        }
        Intrinsics.checkNotNullParameter(childName, "nestedName");
        String parentName = (String) K9.t.M0(this.f3434a);
        if (parentName == null) {
            parentName = "";
        }
        Intrinsics.checkNotNullParameter(parentName, "parentName");
        Intrinsics.checkNotNullParameter(childName, "childName");
        return childName;
    }

    public final Object M() {
        ArrayList arrayList = this.f3434a;
        if (arrayList.isEmpty()) {
            throw new Ab.i("No tag in stack for requested element");
        }
        return arrayList.remove(K9.p.e0(arrayList));
    }

    public void N(Fb.j element, String key) {
        switch (this.f3438e) {
            case 0:
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(element, "element");
                if (key != "primitive") {
                    throw new IllegalArgumentException("This output can only consume primitives with 'primitive' tag");
                }
                if (((Fb.j) this.f3439f) != null) {
                    throw new IllegalArgumentException("Primitive element was already recorded. Does call to .encodeXxx happen more than once?");
                }
                this.f3439f = element;
                return;
            case 1:
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(element, "element");
                ((LinkedHashMap) this.f3439f).put(key, element);
                return;
            default:
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(element, "element");
                ((ArrayList) this.f3439f).add(Integer.parseInt(key), element);
                return;
        }
    }

    @Override // Db.d
    public final Z5.e a() {
        return this.f3435b.f3082b;
    }

    @Override // Db.d
    public final Db.b b(Cb.g descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        W9.l nodeConsumer = K9.t.M0(this.f3434a) == null ? this.f3436c : new Ab.a(this, 7);
        U8.b kind = descriptor.getKind();
        boolean z3 = Intrinsics.areEqual(kind, Cb.m.f1096d) ? true : kind instanceof Cb.d;
        AbstractC0478b json = this.f3435b;
        if (z3) {
            return new o(json, nodeConsumer, 2);
        }
        if (!Intrinsics.areEqual(kind, Cb.m.f1097e)) {
            return new o(json, nodeConsumer, 1);
        }
        Cb.g gVarF = l.f(descriptor.g(0), json.f3082b);
        U8.b kind2 = gVarF.getKind();
        if (!(kind2 instanceof Cb.f) && !Intrinsics.areEqual(kind2, Cb.l.f1094d)) {
            if (json.f3081a.f3104d) {
                return new o(json, nodeConsumer, 2);
            }
            throw l.b(gVarF);
        }
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(nodeConsumer, "nodeConsumer");
        s sVar = new s(json, nodeConsumer, 1);
        sVar.f3451h = true;
        return sVar;
    }

    @Override // Db.b
    public final void c(Cb.g descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (!this.f3434a.isEmpty()) {
            M();
        }
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.f3436c.invoke(K());
    }

    @Override // Fb.o
    public final AbstractC0478b d() {
        return this.f3435b;
    }

    @Override // Db.b
    public final void e(Cb.g descriptor, int i7, long j) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        String tag = L(descriptor, i7);
        Intrinsics.checkNotNullParameter(tag, "tag");
        N(Yb.d.G(Long.valueOf(j)), tag);
    }

    @Override // Db.d
    public final void f(double d9) {
        H(M(), d9);
    }

    @Override // Db.d
    public final void g(byte b8) {
        String tag = (String) M();
        Intrinsics.checkNotNullParameter(tag, "tag");
        N(Yb.d.G(Byte.valueOf(b8)), tag);
    }

    @Override // Db.b
    public final void h(b0 descriptor, int i7, char c5) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        String tag = L(descriptor, i7);
        Intrinsics.checkNotNullParameter(tag, "tag");
        N(Yb.d.H(String.valueOf(c5)), tag);
    }

    @Override // Db.b
    public void i(Cb.g descriptor, int i7, Ab.c serializer, Object obj) {
        switch (this.f3438e) {
            case 1:
                Intrinsics.checkNotNullParameter(descriptor, "descriptor");
                Intrinsics.checkNotNullParameter(serializer, "serializer");
                if (obj != null || this.f3437d.f3106f) {
                    G(descriptor, i7, serializer, obj);
                }
                break;
            default:
                G(descriptor, i7, serializer, obj);
                break;
        }
    }

    @Override // Db.b
    public final void j(b0 descriptor, int i7, byte b8) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        String tag = L(descriptor, i7);
        Intrinsics.checkNotNullParameter(tag, "tag");
        N(Yb.d.G(Byte.valueOf(b8)), tag);
    }

    @Override // Db.b
    public final void k(Cb.g descriptor, int i7, float f5) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        I(L(descriptor, i7), f5);
    }

    @Override // Db.b
    public final void l(Cb.g descriptor, int i7, boolean z3) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        String tag = L(descriptor, i7);
        Intrinsics.checkNotNullParameter(tag, "tag");
        N(new Fb.q(Boolean.valueOf(z3), false), tag);
    }

    @Override // Db.b
    public final void m(Cb.g descriptor, int i7, Ab.c serializer, Object obj) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        this.f3434a.add(L(descriptor, i7));
        v(serializer, obj);
    }

    @Override // Db.b
    public final void n(b0 descriptor, int i7, short s3) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        String tag = L(descriptor, i7);
        Intrinsics.checkNotNullParameter(tag, "tag");
        N(Yb.d.G(Short.valueOf(s3)), tag);
    }

    @Override // Db.b
    public final boolean o(Cb.g descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this.f3437d.f3101a;
    }

    @Override // Db.d
    public final Db.d p(Cb.g descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return J(M(), descriptor);
    }

    @Override // Db.d
    public final void q(long j) {
        String tag = (String) M();
        Intrinsics.checkNotNullParameter(tag, "tag");
        N(Yb.d.G(Long.valueOf(j)), tag);
    }

    @Override // Db.b
    public final Db.d r(b0 descriptor, int i7) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return J(L(descriptor, i7), descriptor.g(i7));
    }

    @Override // Db.d
    public final void s() {
        String tag = (String) K9.t.M0(this.f3434a);
        if (tag == null) {
            this.f3436c.invoke(Fb.u.f3127a);
        } else {
            Intrinsics.checkNotNullParameter(tag, "tag");
            N(Fb.u.f3127a, tag);
        }
    }

    @Override // Db.b
    public final void t(b0 descriptor, int i7, double d9) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        H(L(descriptor, i7), d9);
    }

    @Override // Db.d
    public final void u(short s3) {
        String tag = (String) M();
        Intrinsics.checkNotNullParameter(tag, "tag");
        N(Yb.d.G(Short.valueOf(s3)), tag);
    }

    @Override // Db.d
    public final void v(Ab.c serializer, Object obj) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Object objM0 = K9.t.M0(this.f3434a);
        AbstractC0478b json = this.f3435b;
        if (objM0 == null) {
            Cb.g gVarF = l.f(serializer.getDescriptor(), json.f3082b);
            if ((gVarF.getKind() instanceof Cb.f) || gVarF.getKind() == Cb.l.f1094d) {
                Intrinsics.checkNotNullParameter(json, "json");
                W9.l nodeConsumer = this.f3436c;
                Intrinsics.checkNotNullParameter(nodeConsumer, "nodeConsumer");
                o oVar = new o(json, nodeConsumer, 0);
                oVar.f3434a.add("primitive");
                oVar.v(serializer, obj);
                Cb.g descriptor = serializer.getDescriptor();
                Intrinsics.checkNotNullParameter(descriptor, "descriptor");
                oVar.f3436c.invoke(oVar.K());
                return;
            }
        }
        if (!(serializer instanceof Ab.g) || json.f3081a.f3109i) {
            serializer.serialize(this, obj);
            return;
        }
        l.h(((Ab.g) serializer).getDescriptor(), json);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Any");
        J4.i.f((Ab.g) serializer, this, obj);
        throw null;
    }

    @Override // Db.d
    public final void w(boolean z3) {
        String tag = (String) M();
        Intrinsics.checkNotNullParameter(tag, "tag");
        N(new Fb.q(Boolean.valueOf(z3), false), tag);
    }

    @Override // Db.d
    public final void x(Cb.g enumDescriptor, int i7) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        String tag = (String) M();
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        N(Yb.d.H(enumDescriptor.e(i7)), tag);
    }

    @Override // Db.d
    public final void y(float f5) {
        I(M(), f5);
    }

    @Override // Db.b
    public final void z(int i7, int i9, Cb.g descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        String tag = L(descriptor, i7);
        Intrinsics.checkNotNullParameter(tag, "tag");
        N(Yb.d.G(Integer.valueOf(i9)), tag);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public o(AbstractC0478b json, W9.l nodeConsumer, int i7) {
        this(json, nodeConsumer, (char) 0);
        this.f3438e = i7;
        switch (i7) {
            case 1:
                Intrinsics.checkNotNullParameter(json, "json");
                Intrinsics.checkNotNullParameter(nodeConsumer, "nodeConsumer");
                this(json, nodeConsumer, (char) 0);
                this.f3439f = new LinkedHashMap();
                break;
            case 2:
                Intrinsics.checkNotNullParameter(json, "json");
                Intrinsics.checkNotNullParameter(nodeConsumer, "nodeConsumer");
                this(json, nodeConsumer, (char) 0);
                this.f3439f = new ArrayList();
                break;
            default:
                break;
        }
    }
}
