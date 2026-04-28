package Eb;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Eb.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0441m extends AbstractC0429a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public char[] f2516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2517b;

    @Override // Eb.AbstractC0429a0
    public final Object a() {
        char[] cArrCopyOf = Arrays.copyOf(this.f2516a, this.f2517b);
        Intrinsics.checkNotNullExpressionValue(cArrCopyOf, "copyOf(this, newSize)");
        return cArrCopyOf;
    }

    @Override // Eb.AbstractC0429a0
    public final void b(int i7) {
        char[] cArr = this.f2516a;
        if (cArr.length < i7) {
            int length = cArr.length * 2;
            if (i7 < length) {
                i7 = length;
            }
            char[] cArrCopyOf = Arrays.copyOf(cArr, i7);
            Intrinsics.checkNotNullExpressionValue(cArrCopyOf, "copyOf(this, newSize)");
            this.f2516a = cArrCopyOf;
        }
    }

    @Override // Eb.AbstractC0429a0
    public final int d() {
        return this.f2517b;
    }
}
