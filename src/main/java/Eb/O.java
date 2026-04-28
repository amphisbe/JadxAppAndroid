package Eb;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: classes4.dex */
public final class O extends c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final O f2454c;

    static {
        Intrinsics.checkNotNullParameter(LongCompanionObject.INSTANCE, "<this>");
        f2454c = new O(P.f2455a);
    }

    @Override // Eb.AbstractC0428a
    public final int d(Object obj) {
        long[] jArr = (long[]) obj;
        Intrinsics.checkNotNullParameter(jArr, "<this>");
        return jArr.length;
    }

    @Override // Eb.r, Eb.AbstractC0428a
    public final void f(Db.a decoder, int i7, Object obj, boolean z3) {
        N builder = (N) obj;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        long jC = decoder.C(this.f2488b, i7);
        builder.getClass();
        builder.b(builder.d() + 1);
        long[] jArr = builder.f2452a;
        int i9 = builder.f2453b;
        builder.f2453b = i9 + 1;
        jArr[i9] = jC;
    }

    @Override // Eb.AbstractC0428a
    public final Object g(Object obj) {
        long[] bufferWithData = (long[]) obj;
        Intrinsics.checkNotNullParameter(bufferWithData, "<this>");
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        N n10 = new N();
        n10.f2452a = bufferWithData;
        n10.f2453b = bufferWithData.length;
        n10.b(10);
        return n10;
    }

    @Override // Eb.c0
    public final Object j() {
        return new long[0];
    }

    @Override // Eb.c0
    public final void k(Db.b encoder, Object obj, int i7) {
        long[] content = (long[]) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i9 = 0; i9 < i7; i9++) {
            encoder.e(this.f2488b, i9, content[i9]);
        }
    }
}
