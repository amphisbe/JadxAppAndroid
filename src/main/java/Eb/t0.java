package Eb;

import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class t0 implements Ab.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t0 f2542a = new t0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final H f2543b;

    static {
        Intrinsics.checkNotNullParameter(IntCompanionObject.INSTANCE, "<this>");
        f2543b = X.a(L.f2449a, "kotlin.UInt");
    }

    @Override // Ab.c
    public final Object deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return new J9.s(decoder.w(f2543b).i());
    }

    @Override // Ab.c
    public final Cb.g getDescriptor() {
        return f2543b;
    }

    @Override // Ab.c
    public final void serialize(Db.d encoder, Object obj) {
        int i7 = ((J9.s) obj).f4488a;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.p(f2543b).D(i7);
    }
}
