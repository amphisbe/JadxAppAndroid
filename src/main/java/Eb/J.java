package Eb;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class J extends AbstractC0429a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f2446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2447b;

    @Override // Eb.AbstractC0429a0
    public final Object a() {
        int[] iArrCopyOf = Arrays.copyOf(this.f2446a, this.f2447b);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
        return iArrCopyOf;
    }

    @Override // Eb.AbstractC0429a0
    public final void b(int i7) {
        int[] iArr = this.f2446a;
        if (iArr.length < i7) {
            int length = iArr.length * 2;
            if (i7 < length) {
                i7 = length;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i7);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.f2446a = iArrCopyOf;
        }
    }

    @Override // Eb.AbstractC0429a0
    public final int d() {
        return this.f2447b;
    }
}
