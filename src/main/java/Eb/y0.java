package Eb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class y0 extends c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final y0 f2565c;

    static {
        Intrinsics.checkNotNullParameter(J9.x.f4494b, "<this>");
        f2565c = new y0(z0.f2569a);
    }

    @Override // Eb.AbstractC0428a
    public final int d(Object obj) {
        short[] collectionSize = ((J9.y) obj).f4496a;
        Intrinsics.checkNotNullParameter(collectionSize, "$this$collectionSize");
        return collectionSize.length;
    }

    @Override // Eb.r, Eb.AbstractC0428a
    public final void f(Db.a decoder, int i7, Object obj, boolean z3) {
        x0 builder = (x0) obj;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        short sP = decoder.A(this.f2488b, i7).p();
        builder.getClass();
        builder.b(builder.d() + 1);
        short[] sArr = builder.f2561a;
        int i9 = builder.f2562b;
        builder.f2562b = i9 + 1;
        sArr[i9] = sP;
    }

    @Override // Eb.AbstractC0428a
    public final Object g(Object obj) {
        short[] toBuilder = ((J9.y) obj).f4496a;
        Intrinsics.checkNotNullParameter(toBuilder, "$this$toBuilder");
        x0 x0Var = new x0();
        x0Var.f2561a = toBuilder;
        x0Var.f2562b = toBuilder.length;
        x0Var.b(10);
        return x0Var;
    }

    @Override // Eb.c0
    public final Object j() {
        short[] storage = new short[0];
        Intrinsics.checkNotNullParameter(storage, "storage");
        return new J9.y(storage);
    }

    @Override // Eb.c0
    public final void k(Db.b encoder, Object obj, int i7) {
        short[] content = ((J9.y) obj).f4496a;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i9 = 0; i9 < i7; i9++) {
            encoder.r(this.f2488b, i9).u(content[i9]);
        }
    }
}
