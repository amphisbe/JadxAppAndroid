package Eb;

import kotlin.jvm.internal.DoubleCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Eb.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0447t extends c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0447t f2541c;

    static {
        Intrinsics.checkNotNullParameter(DoubleCompanionObject.INSTANCE, "<this>");
        f2541c = new C0447t(C0448u.f2544a);
    }

    @Override // Eb.AbstractC0428a
    public final int d(Object obj) {
        double[] dArr = (double[]) obj;
        Intrinsics.checkNotNullParameter(dArr, "<this>");
        return dArr.length;
    }

    @Override // Eb.r, Eb.AbstractC0428a
    public final void f(Db.a decoder, int i7, Object obj, boolean z3) {
        C0446s builder = (C0446s) obj;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        double dL = decoder.l(this.f2488b, i7);
        builder.getClass();
        builder.b(builder.d() + 1);
        double[] dArr = builder.f2538a;
        int i9 = builder.f2539b;
        builder.f2539b = i9 + 1;
        dArr[i9] = dL;
    }

    @Override // Eb.AbstractC0428a
    public final Object g(Object obj) {
        double[] bufferWithData = (double[]) obj;
        Intrinsics.checkNotNullParameter(bufferWithData, "<this>");
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        C0446s c0446s = new C0446s();
        c0446s.f2538a = bufferWithData;
        c0446s.f2539b = bufferWithData.length;
        c0446s.b(10);
        return c0446s;
    }

    @Override // Eb.c0
    public final Object j() {
        return new double[0];
    }

    @Override // Eb.c0
    public final void k(Db.b encoder, Object obj, int i7) {
        double[] content = (double[]) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i9 = 0; i9 < i7; i9++) {
            encoder.t(this.f2488b, i9, content[i9]);
        }
    }
}
