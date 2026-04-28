package Eb;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.ShortCompanionObject;

/* JADX INFO: loaded from: classes4.dex */
public final class z0 implements Ab.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z0 f2569a = new z0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final H f2570b;

    static {
        Intrinsics.checkNotNullParameter(ShortCompanionObject.INSTANCE, "<this>");
        f2570b = X.a(k0.f2511a, "kotlin.UShort");
    }

    @Override // Ab.c
    public final Object deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return new J9.x(decoder.w(f2570b).p());
    }

    @Override // Ab.c
    public final Cb.g getDescriptor() {
        return f2570b;
    }

    @Override // Ab.c
    public final void serialize(Db.d encoder, Object obj) {
        short s3 = ((J9.x) obj).f4495a;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.p(f2570b).u(s3);
    }
}
