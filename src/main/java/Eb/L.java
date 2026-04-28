package Eb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class L implements Ab.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final L f2449a = new L();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d0 f2450b = new d0("kotlin.Int", Cb.e.f1075h);

    @Override // Ab.c
    public final Object deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Integer.valueOf(decoder.i());
    }

    @Override // Ab.c
    public final Cb.g getDescriptor() {
        return f2450b;
    }

    @Override // Ab.c
    public final void serialize(Db.d encoder, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.D(iIntValue);
    }
}
