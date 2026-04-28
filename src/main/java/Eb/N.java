package Eb;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class N extends AbstractC0429a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f2452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2453b;

    @Override // Eb.AbstractC0429a0
    public final Object a() {
        long[] jArrCopyOf = Arrays.copyOf(this.f2452a, this.f2453b);
        Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(this, newSize)");
        return jArrCopyOf;
    }

    @Override // Eb.AbstractC0429a0
    public final void b(int i7) {
        long[] jArr = this.f2452a;
        if (jArr.length < i7) {
            int length = jArr.length * 2;
            if (i7 < length) {
                i7 = length;
            }
            long[] jArrCopyOf = Arrays.copyOf(jArr, i7);
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(this, newSize)");
            this.f2452a = jArrCopyOf;
        }
    }

    @Override // Eb.AbstractC0429a0
    public final int d() {
        return this.f2453b;
    }
}
