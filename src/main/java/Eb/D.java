package Eb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class D implements Ab.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final D f2435a = new D();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d0 f2436b = new d0("kotlin.Float", Cb.e.f1074g);

    @Override // Ab.c
    public final Object deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Float.valueOf(decoder.q());
    }

    @Override // Ab.c
    public final Cb.g getDescriptor() {
        return f2436b;
    }

    @Override // Ab.c
    public final void serialize(Db.d encoder, Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.y(fFloatValue);
    }
}
