package Eb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class v0 extends c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final v0 f2550c;

    static {
        Intrinsics.checkNotNullParameter(J9.u.f4490b, "<this>");
        f2550c = new v0(w0.f2556a);
    }

    @Override // Eb.AbstractC0428a
    public final int d(Object obj) {
        long[] collectionSize = ((J9.v) obj).f4492a;
        Intrinsics.checkNotNullParameter(collectionSize, "$this$collectionSize");
        return collectionSize.length;
    }

    @Override // Eb.r, Eb.AbstractC0428a
    public final void f(Db.a decoder, int i7, Object obj, boolean z3) {
        u0 builder = (u0) obj;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        long jK = decoder.A(this.f2488b, i7).k();
        builder.getClass();
        builder.b(builder.d() + 1);
        long[] jArr = builder.f2546a;
        int i9 = builder.f2547b;
        builder.f2547b = i9 + 1;
        jArr[i9] = jK;
    }

    @Override // Eb.AbstractC0428a
    public final Object g(Object obj) {
        long[] toBuilder = ((J9.v) obj).f4492a;
        Intrinsics.checkNotNullParameter(toBuilder, "$this$toBuilder");
        u0 u0Var = new u0();
        u0Var.f2546a = toBuilder;
        u0Var.f2547b = toBuilder.length;
        u0Var.b(10);
        return u0Var;
    }

    @Override // Eb.c0
    public final Object j() {
        long[] storage = new long[0];
        Intrinsics.checkNotNullParameter(storage, "storage");
        return new J9.v(storage);
    }

    @Override // Eb.c0
    public final void k(Db.b encoder, Object obj, int i7) {
        long[] content = ((J9.v) obj).f4492a;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i9 = 0; i9 < i7; i9++) {
            encoder.r(this.f2488b, i9).q(content[i9]);
        }
    }
}
