package Eb;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class i0 extends AbstractC0429a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public short[] f2507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2508b;

    @Override // Eb.AbstractC0429a0
    public final Object a() {
        short[] sArrCopyOf = Arrays.copyOf(this.f2507a, this.f2508b);
        Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(this, newSize)");
        return sArrCopyOf;
    }

    @Override // Eb.AbstractC0429a0
    public final void b(int i7) {
        short[] sArr = this.f2507a;
        if (sArr.length < i7) {
            int length = sArr.length * 2;
            if (i7 < length) {
                i7 = length;
            }
            short[] sArrCopyOf = Arrays.copyOf(sArr, i7);
            Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(this, newSize)");
            this.f2507a = sArrCopyOf;
        }
    }

    @Override // Eb.AbstractC0429a0
    public final int d() {
        return this.f2508b;
    }
}
