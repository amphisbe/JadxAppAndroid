package Eb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class s0 extends c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final s0 f2540c;

    static {
        Intrinsics.checkNotNullParameter(J9.s.f4487b, "<this>");
        f2540c = new s0(t0.f2542a);
    }

    @Override // Eb.AbstractC0428a
    public final int d(Object obj) {
        int[] collectionSize = ((J9.t) obj).f4489a;
        Intrinsics.checkNotNullParameter(collectionSize, "$this$collectionSize");
        return collectionSize.length;
    }

    @Override // Eb.r, Eb.AbstractC0428a
    public final void f(Db.a decoder, int i7, Object obj, boolean z3) {
        r0 builder = (r0) obj;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        int i9 = decoder.A(this.f2488b, i7).i();
        builder.getClass();
        builder.b(builder.d() + 1);
        int[] iArr = builder.f2536a;
        int i10 = builder.f2537b;
        builder.f2537b = i10 + 1;
        iArr[i10] = i9;
    }

    @Override // Eb.AbstractC0428a
    public final Object g(Object obj) {
        int[] toBuilder = ((J9.t) obj).f4489a;
        Intrinsics.checkNotNullParameter(toBuilder, "$this$toBuilder");
        r0 r0Var = new r0();
        r0Var.f2536a = toBuilder;
        r0Var.f2537b = toBuilder.length;
        r0Var.b(10);
        return r0Var;
    }

    @Override // Eb.c0
    public final Object j() {
        int[] storage = new int[0];
        Intrinsics.checkNotNullParameter(storage, "storage");
        return new J9.t(storage);
    }

    @Override // Eb.c0
    public final void k(Db.b encoder, Object obj, int i7) {
        int[] content = ((J9.t) obj).f4489a;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i9 = 0; i9 < i7; i9++) {
            encoder.r(this.f2488b, i9).D(content[i9]);
        }
    }
}
