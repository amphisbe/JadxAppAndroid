package Eb;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: classes4.dex */
public final class w0 implements Ab.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w0 f2556a = new w0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final H f2557b;

    static {
        Intrinsics.checkNotNullParameter(LongCompanionObject.INSTANCE, "<this>");
        f2557b = X.a(P.f2455a, "kotlin.ULong");
    }

    @Override // Ab.c
    public final Object deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return new J9.u(decoder.w(f2557b).k());
    }

    @Override // Ab.c
    public final Cb.g getDescriptor() {
        return f2557b;
    }

    @Override // Ab.c
    public final void serialize(Db.d encoder, Object obj) {
        long j = ((J9.u) obj).f4491a;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.p(f2557b).q(j);
    }
}
