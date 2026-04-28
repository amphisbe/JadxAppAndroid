package Eb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class p0 extends c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p0 f2532c;

    static {
        Intrinsics.checkNotNullParameter(J9.q.f4484b, "<this>");
        f2532c = new p0(q0.f2533a);
    }

    @Override // Eb.AbstractC0428a
    public final int d(Object obj) {
        byte[] collectionSize = ((J9.r) obj).f4486a;
        Intrinsics.checkNotNullParameter(collectionSize, "$this$collectionSize");
        return collectionSize.length;
    }

    @Override // Eb.r, Eb.AbstractC0428a
    public final void f(Db.a decoder, int i7, Object obj, boolean z3) {
        o0 builder = (o0) obj;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        byte bD = decoder.A(this.f2488b, i7).D();
        builder.getClass();
        builder.b(builder.d() + 1);
        byte[] bArr = builder.f2529a;
        int i9 = builder.f2530b;
        builder.f2530b = i9 + 1;
        bArr[i9] = bD;
    }

    @Override // Eb.AbstractC0428a
    public final Object g(Object obj) {
        byte[] toBuilder = ((J9.r) obj).f4486a;
        Intrinsics.checkNotNullParameter(toBuilder, "$this$toBuilder");
        o0 o0Var = new o0();
        o0Var.f2529a = toBuilder;
        o0Var.f2530b = toBuilder.length;
        o0Var.b(10);
        return o0Var;
    }

    @Override // Eb.c0
    public final Object j() {
        byte[] storage = new byte[0];
        Intrinsics.checkNotNullParameter(storage, "storage");
        return new J9.r(storage);
    }

    @Override // Eb.c0
    public final void k(Db.b encoder, Object obj, int i7) {
        byte[] content = ((J9.r) obj).f4486a;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i9 = 0; i9 < i7; i9++) {
            encoder.r(this.f2488b, i9).g(content[i9]);
        }
    }
}
