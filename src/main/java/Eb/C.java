package Eb;

import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class C extends c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C f2434c;

    static {
        Intrinsics.checkNotNullParameter(FloatCompanionObject.INSTANCE, "<this>");
        f2434c = new C(D.f2435a);
    }

    @Override // Eb.AbstractC0428a
    public final int d(Object obj) {
        float[] fArr = (float[]) obj;
        Intrinsics.checkNotNullParameter(fArr, "<this>");
        return fArr.length;
    }

    @Override // Eb.r, Eb.AbstractC0428a
    public final void f(Db.a decoder, int i7, Object obj, boolean z3) {
        B builder = (B) obj;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        float fE = decoder.E(this.f2488b, i7);
        builder.getClass();
        builder.b(builder.d() + 1);
        float[] fArr = builder.f2432a;
        int i9 = builder.f2433b;
        builder.f2433b = i9 + 1;
        fArr[i9] = fE;
    }

    @Override // Eb.AbstractC0428a
    public final Object g(Object obj) {
        float[] bufferWithData = (float[]) obj;
        Intrinsics.checkNotNullParameter(bufferWithData, "<this>");
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        B b8 = new B();
        b8.f2432a = bufferWithData;
        b8.f2433b = bufferWithData.length;
        b8.b(10);
        return b8;
    }

    @Override // Eb.c0
    public final Object j() {
        return new float[0];
    }

    @Override // Eb.c0
    public final void k(Db.b encoder, Object obj, int i7) {
        float[] content = (float[]) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i9 = 0; i9 < i7; i9++) {
            encoder.k(this.f2488b, i9, content[i9]);
        }
    }
}
