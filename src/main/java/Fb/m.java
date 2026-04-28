package Fb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class m implements Ab.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f3119a = new m();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Cb.h f3120b = T8.a.f("kotlinx.serialization.json.JsonElement", Cb.c.f1069d, new Cb.g[0], l.f3116f);

    @Override // Ab.c
    public final Object deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Yb.l.G(decoder).h();
    }

    @Override // Ab.c
    public final Cb.g getDescriptor() {
        return f3120b;
    }

    @Override // Ab.c
    public final void serialize(Db.d encoder, Object obj) {
        j value = (j) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        Yb.l.H(encoder);
        if (value instanceof z) {
            encoder.v(A.f3078a, value);
        } else if (value instanceof w) {
            encoder.v(y.f3134a, value);
        } else if (value instanceof c) {
            encoder.v(e.f3088a, value);
        }
    }
}
