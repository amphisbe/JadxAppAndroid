package Eb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class P implements Ab.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final P f2455a = new P();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d0 f2456b = new d0("kotlin.Long", Cb.e.f1076i);

    @Override // Ab.c
    public final Object deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Long.valueOf(decoder.k());
    }

    @Override // Ab.c
    public final Cb.g getDescriptor() {
        return f2456b;
    }

    @Override // Ab.c
    public final void serialize(Db.d encoder, Object obj) {
        long jLongValue = ((Number) obj).longValue();
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.q(jLongValue);
    }
}
