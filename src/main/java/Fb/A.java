package Fb;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes4.dex */
public final class A implements Ab.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final A f3078a = new A();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Cb.h f3079b = T8.a.f("kotlinx.serialization.json.JsonPrimitive", Cb.e.k, new Cb.g[0], Cb.k.f1092e);

    @Override // Ab.c
    public final Object deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        j jVarH = Yb.l.G(decoder).h();
        if (jVarH instanceof z) {
            return (z) jVarH;
        }
        throw Gb.l.d(-1, "Unexpected JSON element, expected JsonPrimitive, had " + Reflection.getOrCreateKotlinClass(jVarH.getClass()), jVarH.toString());
    }

    @Override // Ab.c
    public final Cb.g getDescriptor() {
        return f3079b;
    }

    @Override // Ab.c
    public final void serialize(Db.d encoder, Object obj) {
        z value = (z) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        Yb.l.H(encoder);
        if (value instanceof u) {
            encoder.v(v.f3128a, u.f3127a);
        } else {
            encoder.v(r.f3124a, (q) value);
        }
    }
}
