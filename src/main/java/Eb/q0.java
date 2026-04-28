package Eb;

import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class q0 implements Ab.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q0 f2533a = new q0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final H f2534b;

    static {
        Intrinsics.checkNotNullParameter(ByteCompanionObject.INSTANCE, "<this>");
        f2534b = X.a(C0437i.f2505a, "kotlin.UByte");
    }

    @Override // Ab.c
    public final Object deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return new J9.q(decoder.w(f2534b).D());
    }

    @Override // Ab.c
    public final Cb.g getDescriptor() {
        return f2534b;
    }

    @Override // Ab.c
    public final void serialize(Db.d encoder, Object obj) {
        byte b8 = ((J9.q) obj).f4485a;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.p(f2534b).g(b8);
    }
}
