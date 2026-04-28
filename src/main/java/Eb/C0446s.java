package Eb;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Eb.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0446s extends AbstractC0429a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double[] f2538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2539b;

    @Override // Eb.AbstractC0429a0
    public final Object a() {
        double[] dArrCopyOf = Arrays.copyOf(this.f2538a, this.f2539b);
        Intrinsics.checkNotNullExpressionValue(dArrCopyOf, "copyOf(this, newSize)");
        return dArrCopyOf;
    }

    @Override // Eb.AbstractC0429a0
    public final void b(int i7) {
        double[] dArr = this.f2538a;
        if (dArr.length < i7) {
            int length = dArr.length * 2;
            if (i7 < length) {
                i7 = length;
            }
            double[] dArrCopyOf = Arrays.copyOf(dArr, i7);
            Intrinsics.checkNotNullExpressionValue(dArrCopyOf, "copyOf(this, newSize)");
            this.f2538a = dArrCopyOf;
        }
    }

    @Override // Eb.AbstractC0429a0
    public final int d() {
        return this.f2539b;
    }
}
