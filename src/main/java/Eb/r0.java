package Eb;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class r0 extends AbstractC0429a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f2536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2537b;

    @Override // Eb.AbstractC0429a0
    public final Object a() {
        int[] storage = Arrays.copyOf(this.f2536a, this.f2537b);
        Intrinsics.checkNotNullExpressionValue(storage, "copyOf(this, newSize)");
        Intrinsics.checkNotNullParameter(storage, "storage");
        return new J9.t(storage);
    }

    @Override // Eb.AbstractC0429a0
    public final void b(int i7) {
        int[] iArr = this.f2536a;
        if (iArr.length < i7) {
            int length = iArr.length * 2;
            if (i7 < length) {
                i7 = length;
            }
            int[] storage = Arrays.copyOf(iArr, i7);
            Intrinsics.checkNotNullExpressionValue(storage, "copyOf(this, newSize)");
            Intrinsics.checkNotNullParameter(storage, "storage");
            this.f2536a = storage;
        }
    }

    @Override // Eb.AbstractC0429a0
    public final int d() {
        return this.f2537b;
    }
}
