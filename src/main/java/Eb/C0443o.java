package Eb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Eb.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0443o implements Ab.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0443o f2527a = new C0443o();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d0 f2528b = new d0("kotlin.Char", Cb.e.f1072e);

    @Override // Ab.c
    public final Object deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Character.valueOf(decoder.u());
    }

    @Override // Ab.c
    public final Cb.g getDescriptor() {
        return f2528b;
    }

    @Override // Ab.c
    public final void serialize(Db.d encoder, Object obj) {
        char cCharValue = ((Character) obj).charValue();
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.B(cCharValue);
    }
}
