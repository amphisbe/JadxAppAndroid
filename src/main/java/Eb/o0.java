package Eb;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class o0 extends AbstractC0429a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f2529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2530b;

    @Override // Eb.AbstractC0429a0
    public final Object a() {
        byte[] storage = Arrays.copyOf(this.f2529a, this.f2530b);
        Intrinsics.checkNotNullExpressionValue(storage, "copyOf(this, newSize)");
        Intrinsics.checkNotNullParameter(storage, "storage");
        return new J9.r(storage);
    }

    @Override // Eb.AbstractC0429a0
    public final void b(int i7) {
        byte[] bArr = this.f2529a;
        if (bArr.length < i7) {
            int length = bArr.length * 2;
            if (i7 < length) {
                i7 = length;
            }
            byte[] storage = Arrays.copyOf(bArr, i7);
            Intrinsics.checkNotNullExpressionValue(storage, "copyOf(this, newSize)");
            Intrinsics.checkNotNullParameter(storage, "storage");
            this.f2529a = storage;
        }
    }

    @Override // Eb.AbstractC0429a0
    public final int d() {
        return this.f2530b;
    }
}
