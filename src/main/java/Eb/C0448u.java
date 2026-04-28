package Eb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Eb.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0448u implements Ab.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0448u f2544a = new C0448u();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d0 f2545b = new d0("kotlin.Double", Cb.e.f1073f);

    @Override // Ab.c
    public final Object deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Double.valueOf(decoder.r());
    }

    @Override // Ab.c
    public final Cb.g getDescriptor() {
        return f2545b;
    }

    @Override // Ab.c
    public final void serialize(Db.d encoder, Object obj) {
        double dDoubleValue = ((Number) obj).doubleValue();
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.f(dDoubleValue);
    }
}
