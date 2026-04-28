package Eb;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Eb.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0432d extends AbstractC0429a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean[] f2489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2490b;

    @Override // Eb.AbstractC0429a0
    public final Object a() {
        boolean[] zArrCopyOf = Arrays.copyOf(this.f2489a, this.f2490b);
        Intrinsics.checkNotNullExpressionValue(zArrCopyOf, "copyOf(this, newSize)");
        return zArrCopyOf;
    }

    @Override // Eb.AbstractC0429a0
    public final void b(int i7) {
        boolean[] zArr = this.f2489a;
        if (zArr.length < i7) {
            int length = zArr.length * 2;
            if (i7 < length) {
                i7 = length;
            }
            boolean[] zArrCopyOf = Arrays.copyOf(zArr, i7);
            Intrinsics.checkNotNullExpressionValue(zArrCopyOf, "copyOf(this, newSize)");
            this.f2489a = zArrCopyOf;
        }
    }

    @Override // Eb.AbstractC0429a0
    public final int d() {
        return this.f2490b;
    }
}
