package Eb;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class B extends AbstractC0429a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float[] f2432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2433b;

    @Override // Eb.AbstractC0429a0
    public final Object a() {
        float[] fArrCopyOf = Arrays.copyOf(this.f2432a, this.f2433b);
        Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(this, newSize)");
        return fArrCopyOf;
    }

    @Override // Eb.AbstractC0429a0
    public final void b(int i7) {
        float[] fArr = this.f2432a;
        if (fArr.length < i7) {
            int length = fArr.length * 2;
            if (i7 < length) {
                i7 = length;
            }
            float[] fArrCopyOf = Arrays.copyOf(fArr, i7);
            Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(this, newSize)");
            this.f2432a = fArrCopyOf;
        }
    }

    @Override // Eb.AbstractC0429a0
    public final int d() {
        return this.f2433b;
    }
}
