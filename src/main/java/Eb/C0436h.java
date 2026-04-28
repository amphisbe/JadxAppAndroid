package Eb;

import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Eb.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0436h extends c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0436h f2504c;

    static {
        Intrinsics.checkNotNullParameter(ByteCompanionObject.INSTANCE, "<this>");
        f2504c = new C0436h(C0437i.f2505a);
    }

    @Override // Eb.AbstractC0428a
    public final int d(Object obj) {
        byte[] bArr = (byte[]) obj;
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return bArr.length;
    }

    @Override // Eb.r, Eb.AbstractC0428a
    public final void f(Db.a decoder, int i7, Object obj, boolean z3) {
        C0435g builder = (C0435g) obj;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        byte bZ = decoder.z(this.f2488b, i7);
        builder.getClass();
        builder.b(builder.d() + 1);
        byte[] bArr = builder.f2499a;
        int i9 = builder.f2500b;
        builder.f2500b = i9 + 1;
        bArr[i9] = bZ;
    }

    @Override // Eb.AbstractC0428a
    public final Object g(Object obj) {
        byte[] bufferWithData = (byte[]) obj;
        Intrinsics.checkNotNullParameter(bufferWithData, "<this>");
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        C0435g c0435g = new C0435g();
        c0435g.f2499a = bufferWithData;
        c0435g.f2500b = bufferWithData.length;
        c0435g.b(10);
        return c0435g;
    }

    @Override // Eb.c0
    public final Object j() {
        return new byte[0];
    }

    @Override // Eb.c0
    public final void k(Db.b encoder, Object obj, int i7) {
        byte[] content = (byte[]) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i9 = 0; i9 < i7; i9++) {
            encoder.j(this.f2488b, i9, content[i9]);
        }
    }
}
