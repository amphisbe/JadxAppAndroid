package Eb;

import kotlin.jvm.internal.BooleanCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Eb.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0433e extends c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0433e f2493c;

    static {
        Intrinsics.checkNotNullParameter(BooleanCompanionObject.INSTANCE, "<this>");
        f2493c = new C0433e(C0434f.f2495a);
    }

    @Override // Eb.AbstractC0428a
    public final int d(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        Intrinsics.checkNotNullParameter(zArr, "<this>");
        return zArr.length;
    }

    @Override // Eb.r, Eb.AbstractC0428a
    public final void f(Db.a decoder, int i7, Object obj, boolean z3) {
        C0432d builder = (C0432d) obj;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        boolean zN = decoder.n(this.f2488b, i7);
        builder.getClass();
        builder.b(builder.d() + 1);
        boolean[] zArr = builder.f2489a;
        int i9 = builder.f2490b;
        builder.f2490b = i9 + 1;
        zArr[i9] = zN;
    }

    @Override // Eb.AbstractC0428a
    public final Object g(Object obj) {
        boolean[] bufferWithData = (boolean[]) obj;
        Intrinsics.checkNotNullParameter(bufferWithData, "<this>");
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        C0432d c0432d = new C0432d();
        c0432d.f2489a = bufferWithData;
        c0432d.f2490b = bufferWithData.length;
        c0432d.b(10);
        return c0432d;
    }

    @Override // Eb.c0
    public final Object j() {
        return new boolean[0];
    }

    @Override // Eb.c0
    public final void k(Db.b encoder, Object obj, int i7) {
        boolean[] content = (boolean[]) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i9 = 0; i9 < i7; i9++) {
            encoder.l(this.f2488b, i9, content[i9]);
        }
    }
}
