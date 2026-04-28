package Eb;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Eb.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0435g extends AbstractC0429a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f2499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2500b;

    @Override // Eb.AbstractC0429a0
    public final Object a() {
        byte[] bArrCopyOf = Arrays.copyOf(this.f2499a, this.f2500b);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, newSize)");
        return bArrCopyOf;
    }

    @Override // Eb.AbstractC0429a0
    public final void b(int i7) {
        byte[] bArr = this.f2499a;
        if (bArr.length < i7) {
            int length = bArr.length * 2;
            if (i7 < length) {
                i7 = length;
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i7);
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, newSize)");
            this.f2499a = bArrCopyOf;
        }
    }

    @Override // Eb.AbstractC0429a0
    public final int d() {
        return this.f2500b;
    }
}
