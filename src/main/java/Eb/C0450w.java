package Eb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Eb.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0450w {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long[] f2551e = new long[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Cb.g f2552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Gb.i f2553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f2554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long[] f2555d;

    public C0450w(Cb.g descriptor, Gb.i readIfAbsent) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(readIfAbsent, "readIfAbsent");
        this.f2552a = descriptor;
        this.f2553b = readIfAbsent;
        int iD = descriptor.d();
        if (iD <= 64) {
            this.f2554c = iD != 64 ? (-1) << iD : 0L;
            this.f2555d = f2551e;
            return;
        }
        this.f2554c = 0L;
        int i7 = (iD - 1) >>> 6;
        long[] jArr = new long[i7];
        if ((iD & 63) != 0) {
            Intrinsics.checkNotNullParameter(jArr, "<this>");
            jArr[i7 - 1] = (-1) << iD;
        }
        this.f2555d = jArr;
    }
}
