package Eb;

import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class K extends c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final K f2448c;

    static {
        Intrinsics.checkNotNullParameter(IntCompanionObject.INSTANCE, "<this>");
        f2448c = new K(L.f2449a);
    }

    @Override // Eb.AbstractC0428a
    public final int d(Object obj) {
        int[] iArr = (int[]) obj;
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        return iArr.length;
    }

    @Override // Eb.r, Eb.AbstractC0428a
    public final void f(Db.a decoder, int i7, Object obj, boolean z3) {
        J builder = (J) obj;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        int iS = decoder.s(this.f2488b, i7);
        builder.getClass();
        builder.b(builder.d() + 1);
        int[] iArr = builder.f2446a;
        int i9 = builder.f2447b;
        builder.f2447b = i9 + 1;
        iArr[i9] = iS;
    }

    @Override // Eb.AbstractC0428a
    public final Object g(Object obj) {
        int[] bufferWithData = (int[]) obj;
        Intrinsics.checkNotNullParameter(bufferWithData, "<this>");
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        J j = new J();
        j.f2446a = bufferWithData;
        j.f2447b = bufferWithData.length;
        j.b(10);
        return j;
    }

    @Override // Eb.c0
    public final Object j() {
        return new int[0];
    }

    @Override // Eb.c0
    public final void k(Db.b encoder, Object obj, int i7) {
        int[] content = (int[]) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i9 = 0; i9 < i7; i9++) {
            encoder.z(i9, content[i9], this.f2488b);
        }
    }
}
