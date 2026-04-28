package g1;

import A0.A;
import com.ss.ttm.player.C;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f32152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f32154c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f32155d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f32156e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f32157f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f32158g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f32159h;

    public r(o oVar, long[] jArr, int[] iArr, int i7, long[] jArr2, int[] iArr2, long j) {
        A0.b.e(iArr.length == jArr2.length);
        A0.b.e(jArr.length == jArr2.length);
        A0.b.e(iArr2.length == jArr2.length);
        this.f32152a = oVar;
        this.f32154c = jArr;
        this.f32155d = iArr;
        this.f32156e = i7;
        this.f32157f = jArr2;
        this.f32158g = iArr2;
        this.f32159h = j;
        this.f32153b = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | C.ENCODING_PCM_A_LAW;
        }
    }

    public final int a(long j) {
        long[] jArr = this.f32157f;
        for (int iB = A.b(jArr, j, true); iB < jArr.length; iB++) {
            if ((this.f32158g[iB] & 1) != 0) {
                return iB;
            }
        }
        return -1;
    }
}
