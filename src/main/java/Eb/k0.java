package Eb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class k0 implements Ab.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k0 f2511a = new k0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d0 f2512b = new d0("kotlin.Short", Cb.e.j);

    @Override // Ab.c
    public final Object deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Short.valueOf(decoder.p());
    }

    @Override // Ab.c
    public final Cb.g getDescriptor() {
        return f2512b;
    }

    @Override // Ab.c
    public final void serialize(Db.d encoder, Object obj) {
        short sShortValue = ((Number) obj).shortValue();
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.u(sShortValue);
    }
}
