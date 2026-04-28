package Eb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Eb.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0434f implements Ab.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0434f f2495a = new C0434f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d0 f2496b = new d0("kotlin.Boolean", Cb.e.f1070c);

    @Override // Ab.c
    public final Object deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Boolean.valueOf(decoder.t());
    }

    @Override // Ab.c
    public final Cb.g getDescriptor() {
        return f2496b;
    }

    @Override // Ab.c
    public final void serialize(Db.d encoder, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.w(zBooleanValue);
    }
}
