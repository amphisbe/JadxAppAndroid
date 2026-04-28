package Gb;

import Eb.b0;
import Eb.m0;
import Fb.AbstractC0478b;
import com.adjust.sdk.Constants;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import w1.AbstractC4549a;

/* JADX INFO: renamed from: Gb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0479a implements Fb.i, Db.c, Db.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f3409a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC0478b f3411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Fb.h f3412d;

    public AbstractC0479a(AbstractC0478b abstractC0478b) {
        this.f3411c = abstractC0478b;
        this.f3412d = abstractC0478b.f3081a;
    }

    public static Fb.q F(Fb.z zVar, String str) {
        Fb.q qVar = zVar instanceof Fb.q ? (Fb.q) zVar : null;
        if (qVar != null) {
            return qVar;
        }
        throw l.c(-1, "Unexpected 'null' when " + str + " was expected");
    }

    @Override // Db.a
    public final Db.c A(b0 descriptor, int i7) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return N(T(descriptor, i7), descriptor.g(i7));
    }

    @Override // Db.c
    public boolean B() {
        return !(H() instanceof Fb.u);
    }

    @Override // Db.a
    public final long C(Cb.g descriptor, int i7) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return O(T(descriptor, i7));
    }

    @Override // Db.c
    public final byte D() {
        return J(V());
    }

    @Override // Db.a
    public final float E(Cb.g descriptor, int i7) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return M(T(descriptor, i7));
    }

    public abstract Fb.j G(String str);

    public final Fb.j H() {
        Fb.j jVarG;
        String str = (String) K9.t.M0(this.f3409a);
        return (str == null || (jVarG = G(str)) == null) ? U() : jVarG;
    }

    public final boolean I(Object obj) {
        String tag = (String) obj;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Fb.z zVarS = S(tag);
        if (!this.f3411c.f3081a.f3103c && F(zVarS, "boolean").f3122a) {
            throw l.d(-1, AbstractC4549a.g("Boolean literal for key '", tag, "' should be unquoted.\nUse 'isLenient = true' in 'Json {}` builder to accept non-compliant JSON."), H().toString());
        }
        try {
            Boolean boolY = Yb.d.Y(zVarS);
            if (boolY != null) {
                return boolY.booleanValue();
            }
            throw new IllegalArgumentException();
        } catch (IllegalArgumentException unused) {
            W("boolean");
            throw null;
        }
    }

    public final byte J(Object obj) {
        String tag = (String) obj;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Fb.z zVarS = S(tag);
        try {
            Intrinsics.checkNotNullParameter(zVarS, "<this>");
            int i7 = Integer.parseInt(zVarS.b());
            Byte bValueOf = (-128 > i7 || i7 > 127) ? null : Byte.valueOf((byte) i7);
            if (bValueOf != null) {
                return bValueOf.byteValue();
            }
            W("byte");
            throw null;
        } catch (IllegalArgumentException unused) {
            W("byte");
            throw null;
        }
    }

    public final char K(Object obj) {
        String tag = (String) obj;
        Intrinsics.checkNotNullParameter(tag, "tag");
        try {
            String strB = S(tag).b();
            Intrinsics.checkNotNullParameter(strB, "<this>");
            int length = strB.length();
            if (length == 0) {
                throw new NoSuchElementException("Char sequence is empty.");
            }
            if (length == 1) {
                return strB.charAt(0);
            }
            throw new IllegalArgumentException("Char sequence has more than one element.");
        } catch (IllegalArgumentException unused) {
            W("char");
            throw null;
        }
    }

    public final double L(Object obj) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "tag");
        Fb.z zVarS = S(key);
        try {
            Intrinsics.checkNotNullParameter(zVarS, "<this>");
            double d9 = Double.parseDouble(zVarS.b());
            if (this.f3411c.f3081a.k || !(Double.isInfinite(d9) || Double.isNaN(d9))) {
                return d9;
            }
            Double value = Double.valueOf(d9);
            String output = H().toString();
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(output, "output");
            throw l.c(-1, l.p(value, key, output));
        } catch (IllegalArgumentException unused) {
            W("double");
            throw null;
        }
    }

    public final float M(Object obj) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "tag");
        Fb.z zVarS = S(key);
        try {
            Intrinsics.checkNotNullParameter(zVarS, "<this>");
            float f5 = Float.parseFloat(zVarS.b());
            if (this.f3411c.f3081a.k || !(Float.isInfinite(f5) || Float.isNaN(f5))) {
                return f5;
            }
            Float value = Float.valueOf(f5);
            String output = H().toString();
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(output, "output");
            throw l.c(-1, l.p(value, key, output));
        } catch (IllegalArgumentException unused) {
            W("float");
            throw null;
        }
    }

    public final Db.c N(Object obj, Cb.g inlineDescriptor) {
        String tag = (String) obj;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(inlineDescriptor, "inlineDescriptor");
        if (x.a(inlineDescriptor)) {
            return new g(new y(S(tag).b()), this.f3411c);
        }
        Intrinsics.checkNotNullParameter(inlineDescriptor, "inlineDescriptor");
        this.f3409a.add(tag);
        return this;
    }

    public final long O(Object obj) {
        String tag = (String) obj;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Fb.z zVarS = S(tag);
        try {
            Intrinsics.checkNotNullParameter(zVarS, "<this>");
            return Long.parseLong(zVarS.b());
        } catch (IllegalArgumentException unused) {
            W(Constants.LONG);
            throw null;
        }
    }

    public final short P(Object obj) {
        String tag = (String) obj;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Fb.z zVarS = S(tag);
        try {
            Intrinsics.checkNotNullParameter(zVarS, "<this>");
            int i7 = Integer.parseInt(zVarS.b());
            Short shValueOf = (-32768 > i7 || i7 > 32767) ? null : Short.valueOf((short) i7);
            if (shValueOf != null) {
                return shValueOf.shortValue();
            }
            W("short");
            throw null;
        } catch (IllegalArgumentException unused) {
            W("short");
            throw null;
        }
    }

    public final String Q(Object obj) {
        String tag = (String) obj;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Fb.z zVarS = S(tag);
        if (!this.f3411c.f3081a.f3103c && !F(zVarS, "string").f3122a) {
            throw l.d(-1, AbstractC4549a.g("String literal for key '", tag, "' should be quoted.\nUse 'isLenient = true' in 'Json {}` builder to accept non-compliant JSON."), H().toString());
        }
        if (zVarS instanceof Fb.u) {
            throw l.d(-1, "Unexpected 'null' value instead of string literal", H().toString());
        }
        return zVarS.b();
    }

    public String R(Cb.g desc, int i7) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        return desc.e(i7);
    }

    public final Fb.z S(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Fb.j jVarG = G(tag);
        Fb.z zVar = jVarG instanceof Fb.z ? (Fb.z) jVarG : null;
        if (zVar != null) {
            return zVar;
        }
        throw l.d(-1, "Expected JsonPrimitive at " + tag + ", found " + jVarG, H().toString());
    }

    public final String T(Cb.g gVar, int i7) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        String childName = R(gVar, i7);
        Intrinsics.checkNotNullParameter(childName, "nestedName");
        String parentName = (String) K9.t.M0(this.f3409a);
        if (parentName == null) {
            parentName = "";
        }
        Intrinsics.checkNotNullParameter(parentName, "parentName");
        Intrinsics.checkNotNullParameter(childName, "childName");
        return childName;
    }

    public abstract Fb.j U();

    public final Object V() {
        ArrayList arrayList = this.f3409a;
        Object objRemove = arrayList.remove(K9.p.e0(arrayList));
        this.f3410b = true;
        return objRemove;
    }

    public final void W(String str) {
        throw l.d(-1, com.mbridge.msdk.video.bt.component.e.f('\'', "Failed to parse '", str), H().toString());
    }

    @Override // Db.c, Db.a
    public final Z5.e a() {
        return this.f3411c.f3082b;
    }

    @Override // Db.c
    public Db.a b(Cb.g descriptor) {
        Db.a pVar;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Fb.j jVarH = H();
        U8.b kind = descriptor.getKind();
        boolean z3 = Intrinsics.areEqual(kind, Cb.m.f1096d) ? true : kind instanceof Cb.d;
        AbstractC0478b abstractC0478b = this.f3411c;
        if (z3) {
            if (!(jVarH instanceof Fb.c)) {
                throw l.c(-1, "Expected " + Reflection.getOrCreateKotlinClass(Fb.c.class) + " as the serialized body of " + descriptor.h() + ", but had " + Reflection.getOrCreateKotlinClass(jVarH.getClass()));
            }
            pVar = new q(abstractC0478b, (Fb.c) jVarH);
        } else if (Intrinsics.areEqual(kind, Cb.m.f1097e)) {
            Cb.g gVarF = l.f(descriptor.g(0), abstractC0478b.f3082b);
            U8.b kind2 = gVarF.getKind();
            if ((kind2 instanceof Cb.f) || Intrinsics.areEqual(kind2, Cb.l.f1094d)) {
                if (!(jVarH instanceof Fb.w)) {
                    throw l.c(-1, "Expected " + Reflection.getOrCreateKotlinClass(Fb.w.class) + " as the serialized body of " + descriptor.h() + ", but had " + Reflection.getOrCreateKotlinClass(jVarH.getClass()));
                }
                pVar = new r(abstractC0478b, (Fb.w) jVarH);
            } else {
                if (!abstractC0478b.f3081a.f3104d) {
                    throw l.b(gVarF);
                }
                if (!(jVarH instanceof Fb.c)) {
                    throw l.c(-1, "Expected " + Reflection.getOrCreateKotlinClass(Fb.c.class) + " as the serialized body of " + descriptor.h() + ", but had " + Reflection.getOrCreateKotlinClass(jVarH.getClass()));
                }
                pVar = new q(abstractC0478b, (Fb.c) jVarH);
            }
        } else {
            if (!(jVarH instanceof Fb.w)) {
                throw l.c(-1, "Expected " + Reflection.getOrCreateKotlinClass(Fb.w.class) + " as the serialized body of " + descriptor.h() + ", but had " + Reflection.getOrCreateKotlinClass(jVarH.getClass()));
            }
            pVar = new p(abstractC0478b, (Fb.w) jVarH);
        }
        return pVar;
    }

    @Override // Db.a
    public void c(Cb.g descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }

    @Override // Fb.i
    public final AbstractC0478b d() {
        return this.f3411c;
    }

    @Override // Db.c
    public final int e(Cb.g enumDescriptor) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        String tag = (String) V();
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        return l.l(enumDescriptor, this.f3411c, S(tag).b(), "");
    }

    @Override // Db.a
    public final short f(b0 descriptor, int i7) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return P(T(descriptor, i7));
    }

    @Override // Db.c
    public final Object g(Ab.c deserializer) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return l.i(this, deserializer);
    }

    @Override // Fb.i
    public final Fb.j h() {
        return H();
    }

    @Override // Db.c
    public final int i() {
        String tag = (String) V();
        Intrinsics.checkNotNullParameter(tag, "tag");
        Fb.z zVarS = S(tag);
        try {
            Intrinsics.checkNotNullParameter(zVarS, "<this>");
            return Integer.parseInt(zVarS.b());
        } catch (IllegalArgumentException unused) {
            W("int");
            throw null;
        }
    }

    @Override // Db.c
    public final long k() {
        return O(V());
    }

    @Override // Db.a
    public final double l(b0 descriptor, int i7) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return L(T(descriptor, i7));
    }

    @Override // Db.a
    public final Object m(Cb.g descriptor, int i7, Ab.c deserializer, Object obj) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        String strT = T(descriptor, i7);
        m0 m0Var = new m0(this, deserializer, obj, 1);
        this.f3409a.add(strT);
        Object objInvoke = m0Var.invoke();
        if (!this.f3410b) {
            V();
        }
        this.f3410b = false;
        return objInvoke;
    }

    @Override // Db.a
    public final boolean n(Cb.g descriptor, int i7) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return I(T(descriptor, i7));
    }

    @Override // Db.a
    public final Object o(Cb.g descriptor, int i7, Ab.c deserializer, Object obj) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        String strT = T(descriptor, i7);
        m0 m0Var = new m0(this, deserializer, obj, 0);
        this.f3409a.add(strT);
        Object objInvoke = m0Var.invoke();
        if (!this.f3410b) {
            V();
        }
        this.f3410b = false;
        return objInvoke;
    }

    @Override // Db.c
    public final short p() {
        return P(V());
    }

    @Override // Db.c
    public final float q() {
        return M(V());
    }

    @Override // Db.c
    public final double r() {
        return L(V());
    }

    @Override // Db.a
    public final int s(Cb.g descriptor, int i7) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        String tag = T(descriptor, i7);
        Intrinsics.checkNotNullParameter(tag, "tag");
        Fb.z zVarS = S(tag);
        try {
            Intrinsics.checkNotNullParameter(zVarS, "<this>");
            return Integer.parseInt(zVarS.b());
        } catch (IllegalArgumentException unused) {
            W("int");
            throw null;
        }
    }

    @Override // Db.c
    public final boolean t() {
        return I(V());
    }

    @Override // Db.c
    public final char u() {
        return K(V());
    }

    @Override // Db.a
    public final char v(b0 descriptor, int i7) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return K(T(descriptor, i7));
    }

    @Override // Db.c
    public final Db.c w(Cb.g descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return N(V(), descriptor);
    }

    @Override // Db.a
    public final String x(Cb.g descriptor, int i7) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return Q(T(descriptor, i7));
    }

    @Override // Db.c
    public final String y() {
        return Q(V());
    }

    @Override // Db.a
    public final byte z(b0 descriptor, int i7) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return J(T(descriptor, i7));
    }
}
