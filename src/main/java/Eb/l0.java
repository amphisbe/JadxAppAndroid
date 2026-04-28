package Eb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class l0 implements Ab.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l0 f2514a = new l0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d0 f2515b = new d0("kotlin.String", Cb.e.k);

    @Override // Ab.c
    public final Object deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return decoder.y();
    }

    @Override // Ab.c
    public final Cb.g getDescriptor() {
        return f2515b;
    }

    @Override // Ab.c
    public final void serialize(Db.d encoder, Object obj) {
        String value = (String) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        encoder.F(value);
    }
}
