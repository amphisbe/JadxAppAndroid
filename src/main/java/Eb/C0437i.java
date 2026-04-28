package Eb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Eb.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0437i implements Ab.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0437i f2505a = new C0437i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d0 f2506b = new d0("kotlin.Byte", Cb.e.f1071d);

    @Override // Ab.c
    public final Object deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Byte.valueOf(decoder.D());
    }

    @Override // Ab.c
    public final Cb.g getDescriptor() {
        return f2506b;
    }

    @Override // Ab.c
    public final void serialize(Db.d encoder, Object obj) {
        byte bByteValue = ((Number) obj).byteValue();
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.g(bByteValue);
    }
}
