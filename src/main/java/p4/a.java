package P4;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f6320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f6322c;

    public a(int[] shape) {
        Intrinsics.checkNotNullParameter(shape, "shape");
        this.f6320a = shape;
        int iA = g.a(shape);
        this.f6321b = iA;
        this.f6322c = new float[iA];
    }
}
