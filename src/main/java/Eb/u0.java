package Eb;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class u0 extends AbstractC0429a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f2546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2547b;

    @Override // Eb.AbstractC0429a0
    public final Object a() {
        long[] storage = Arrays.copyOf(this.f2546a, this.f2547b);
        Intrinsics.checkNotNullExpressionValue(storage, "copyOf(this, newSize)");
        Intrinsics.checkNotNullParameter(storage, "storage");
        return new J9.v(storage);
    }

    @Override // Eb.AbstractC0429a0
    public final void b(int i7) {
        long[] jArr = this.f2546a;
        if (jArr.length < i7) {
            int length = jArr.length * 2;
            if (i7 < length) {
                i7 = length;
            }
            long[] storage = Arrays.copyOf(jArr, i7);
            Intrinsics.checkNotNullExpressionValue(storage, "copyOf(this, newSize)");
            Intrinsics.checkNotNullParameter(storage, "storage");
            this.f2546a = storage;
        }
    }

    @Override // Eb.AbstractC0429a0
    public final int d() {
        return this.f2547b;
    }
}
