package Eb;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.ShortCompanionObject;

/* JADX INFO: loaded from: classes4.dex */
public final class j0 extends c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j0 f2510c;

    static {
        Intrinsics.checkNotNullParameter(ShortCompanionObject.INSTANCE, "<this>");
        f2510c = new j0(k0.f2511a);
    }

    @Override // Eb.AbstractC0428a
    public final int d(Object obj) {
        short[] sArr = (short[]) obj;
        Intrinsics.checkNotNullParameter(sArr, "<this>");
        return sArr.length;
    }

    @Override // Eb.r, Eb.AbstractC0428a
    public final void f(Db.a decoder, int i7, Object obj, boolean z3) {
        i0 builder = (i0) obj;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        short sF = decoder.f(this.f2488b, i7);
        builder.getClass();
        builder.b(builder.d() + 1);
        short[] sArr = builder.f2507a;
        int i9 = builder.f2508b;
        builder.f2508b = i9 + 1;
        sArr[i9] = sF;
    }

    @Override // Eb.AbstractC0428a
    public final Object g(Object obj) {
        short[] bufferWithData = (short[]) obj;
        Intrinsics.checkNotNullParameter(bufferWithData, "<this>");
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        i0 i0Var = new i0();
        i0Var.f2507a = bufferWithData;
        i0Var.f2508b = bufferWithData.length;
        i0Var.b(10);
        return i0Var;
    }

    @Override // Eb.c0
    public final Object j() {
        return new short[0];
    }

    @Override // Eb.c0
    public final void k(Db.b encoder, Object obj, int i7) {
        short[] content = (short[]) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i9 = 0; i9 < i7; i9++) {
            encoder.n(this.f2488b, i9, content[i9]);
        }
    }
}
