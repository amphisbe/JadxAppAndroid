package Eb;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class x0 extends AbstractC0429a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public short[] f2561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2562b;

    @Override // Eb.AbstractC0429a0
    public final Object a() {
        short[] storage = Arrays.copyOf(this.f2561a, this.f2562b);
        Intrinsics.checkNotNullExpressionValue(storage, "copyOf(this, newSize)");
        Intrinsics.checkNotNullParameter(storage, "storage");
        return new J9.y(storage);
    }

    @Override // Eb.AbstractC0429a0
    public final void b(int i7) {
        short[] sArr = this.f2561a;
        if (sArr.length < i7) {
            int length = sArr.length * 2;
            if (i7 < length) {
                i7 = length;
            }
            short[] storage = Arrays.copyOf(sArr, i7);
            Intrinsics.checkNotNullExpressionValue(storage, "copyOf(this, newSize)");
            Intrinsics.checkNotNullParameter(storage, "storage");
            this.f2561a = storage;
        }
    }

    @Override // Eb.AbstractC0429a0
    public final int d() {
        return this.f2562b;
    }
}
