package Fb;

import Eb.l0;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes4.dex */
public final class y implements Ab.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f3134a = new y();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x f3135b = x.f3131b;

    @Override // Ab.c
    public final Object deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Yb.l.G(decoder);
        AbstractC4550a.z(StringCompanionObject.INSTANCE);
        l0 l0Var = l0.f2514a;
        return new w((Map) AbstractC4550a.b(m.f3119a).deserialize(decoder));
    }

    @Override // Ab.c
    public final Cb.g getDescriptor() {
        return f3135b;
    }

    @Override // Ab.c
    public final void serialize(Db.d encoder, Object obj) {
        w value = (w) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        Yb.l.H(encoder);
        AbstractC4550a.z(StringCompanionObject.INSTANCE);
        l0 l0Var = l0.f2514a;
        AbstractC4550a.b(m.f3119a).serialize(encoder, value);
    }
}
