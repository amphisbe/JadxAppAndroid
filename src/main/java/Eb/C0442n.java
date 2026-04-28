package Eb;

import kotlin.jvm.internal.CharCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Eb.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0442n extends c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0442n f2522c;

    static {
        Intrinsics.checkNotNullParameter(CharCompanionObject.INSTANCE, "<this>");
        f2522c = new C0442n(C0443o.f2527a);
    }

    @Override // Eb.AbstractC0428a
    public final int d(Object obj) {
        char[] cArr = (char[]) obj;
        Intrinsics.checkNotNullParameter(cArr, "<this>");
        return cArr.length;
    }

    @Override // Eb.r, Eb.AbstractC0428a
    public final void f(Db.a decoder, int i7, Object obj, boolean z3) {
        C0441m builder = (C0441m) obj;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        char cV = decoder.v(this.f2488b, i7);
        builder.getClass();
        builder.b(builder.d() + 1);
        char[] cArr = builder.f2516a;
        int i9 = builder.f2517b;
        builder.f2517b = i9 + 1;
        cArr[i9] = cV;
    }

    @Override // Eb.AbstractC0428a
    public final Object g(Object obj) {
        char[] bufferWithData = (char[]) obj;
        Intrinsics.checkNotNullParameter(bufferWithData, "<this>");
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        C0441m c0441m = new C0441m();
        c0441m.f2516a = bufferWithData;
        c0441m.f2517b = bufferWithData.length;
        c0441m.b(10);
        return c0441m;
    }

    @Override // Eb.c0
    public final Object j() {
        return new char[0];
    }

    @Override // Eb.c0
    public final void k(Db.b encoder, Object obj, int i7) {
        char[] content = (char[]) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i9 = 0; i9 < i7; i9++) {
            encoder.h(this.f2488b, i9, content[i9]);
        }
    }
}
