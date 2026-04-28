package Fb;

import Eb.d0;
import Eb.e0;
import Eb.w0;
import ba.InterfaceC0999d;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import y6.u0;

/* JADX INFO: loaded from: classes4.dex */
public final class r implements Ab.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f3124a = new r();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d0 f3125b;

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.Map] */
    static {
        Cb.e kind = Cb.e.k;
        Intrinsics.checkNotNullParameter("kotlinx.serialization.json.JsonLiteral", "serialName");
        Intrinsics.checkNotNullParameter(kind, "kind");
        if (mb.u.R("kotlinx.serialization.json.JsonLiteral")) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        Object obj = e0.f2494a;
        Intrinsics.checkNotNullParameter("kotlinx.serialization.json.JsonLiteral", "serialName");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Iterator it = e0.f2494a.keySet().iterator();
        while (it.hasNext()) {
            String simpleName = ((InterfaceC0999d) it.next()).getSimpleName();
            Intrinsics.checkNotNull(simpleName);
            String strA = e0.a(simpleName);
            if ("kotlinx.serialization.json.JsonLiteral".equalsIgnoreCase("kotlin." + strA) || "kotlinx.serialization.json.JsonLiteral".equalsIgnoreCase(strA)) {
                throw new IllegalArgumentException(mb.m.D("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name kotlinx.serialization.json.JsonLiteral there already exist " + e0.a(strA) + "Serializer.\n                Please refer to SerialDescriptor documentation for additional information.\n            "));
            }
        }
        f3125b = new d0("kotlinx.serialization.json.JsonLiteral", kind);
    }

    @Override // Ab.c
    public final Object deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        j jVarH = Yb.l.G(decoder).h();
        if (jVarH instanceof q) {
            return (q) jVarH;
        }
        throw Gb.l.d(-1, "Unexpected JSON element, expected JsonLiteral, had " + Reflection.getOrCreateKotlinClass(jVarH.getClass()), jVarH.toString());
    }

    @Override // Ab.c
    public final Cb.g getDescriptor() {
        return f3125b;
    }

    @Override // Ab.c
    public final void serialize(Db.d encoder, Object obj) {
        q value = (q) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        Yb.l.H(encoder);
        boolean z3 = value.f3122a;
        String str = value.f3123b;
        if (z3) {
            encoder.F(str);
            return;
        }
        Intrinsics.checkNotNullParameter(value, "<this>");
        Long lR0 = mb.u.r0(str);
        if (lR0 != null) {
            encoder.q(lR0.longValue());
            return;
        }
        J9.u uVarL = u0.L(str);
        if (uVarL != null) {
            Intrinsics.checkNotNullParameter(J9.u.f4490b, "<this>");
            encoder.p(w0.f2557b).q(uVarL.f4491a);
            return;
        }
        Intrinsics.checkNotNullParameter(value, "<this>");
        Intrinsics.checkNotNullParameter(str, "<this>");
        Double dValueOf = null;
        try {
            if (mb.l.f34554a.b(str)) {
                dValueOf = Double.valueOf(Double.parseDouble(str));
            }
        } catch (NumberFormatException unused) {
        }
        if (dValueOf != null) {
            encoder.f(dValueOf.doubleValue());
            return;
        }
        Boolean boolY = Yb.d.Y(value);
        if (boolY != null) {
            encoder.w(boolY.booleanValue());
        } else {
            encoder.F(str);
        }
    }
}
