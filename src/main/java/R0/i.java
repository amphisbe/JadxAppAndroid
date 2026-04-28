package R0;

import java.util.Arrays;
import m.AbstractC3879d;
import y0.AbstractC4653o;

/* JADX INFO: loaded from: classes.dex */
public final class i implements B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f6854b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f6855c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long[] f6856d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long[] f6857e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f6858f;

    public i(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f6854b = iArr;
        this.f6855c = jArr;
        this.f6856d = jArr2;
        this.f6857e = jArr3;
        int length = iArr.length;
        this.f6853a = length;
        if (length > 0) {
            this.f6858f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f6858f = 0L;
        }
    }

    @Override // R0.B
    public final long getDurationUs() {
        return this.f6858f;
    }

    @Override // R0.B
    public final A getSeekPoints(long j) {
        long[] jArr = this.f6857e;
        int iF = A0.A.f(jArr, j, true);
        long j9 = jArr[iF];
        long[] jArr2 = this.f6855c;
        C c5 = new C(j9, jArr2[iF]);
        if (j9 >= j || iF == this.f6853a - 1) {
            return new A(c5, c5);
        }
        int i7 = iF + 1;
        return new A(c5, new C(jArr[i7], jArr2[i7]));
    }

    @Override // R0.B
    public final boolean isSeekable() {
        return true;
    }

    public final String toString() {
        String string = Arrays.toString(this.f6854b);
        String string2 = Arrays.toString(this.f6855c);
        String string3 = Arrays.toString(this.f6857e);
        String string4 = Arrays.toString(this.f6856d);
        StringBuilder sb2 = new StringBuilder(AbstractC3879d.g(AbstractC3879d.g(AbstractC3879d.g(AbstractC3879d.g(71, string), string2), string3), string4));
        sb2.append("ChunkIndex(length=");
        AbstractC4653o.c(this.f6853a, ", sizes=", string, ", offsets=", sb2);
        AbstractC3879d.w(sb2, string2, ", timeUs=", string3, ", durationsUs=");
        return com.mbridge.msdk.video.bt.component.e.i(sb2, string4, ")");
    }
}
