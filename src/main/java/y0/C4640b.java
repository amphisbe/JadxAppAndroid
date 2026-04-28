package y0;

import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: renamed from: y0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4640b implements InterfaceC4644f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C4640b f39044f = new C4640b(new C4639a[0], 0, -9223372036854775807L, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C4639a f39045g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.facebook.appevents.l f39046h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f39047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f39048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f39049c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f39050d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C4639a[] f39051e;

    static {
        int iMax = Math.max(0, 0);
        int[] iArrCopyOf = Arrays.copyOf(new int[0], iMax);
        Arrays.fill(iArrCopyOf, 0, iMax, 0);
        int iMax2 = Math.max(0, 0);
        long[] jArrCopyOf = Arrays.copyOf(new long[0], iMax2);
        Arrays.fill(jArrCopyOf, 0, iMax2, -9223372036854775807L);
        f39045g = new C4639a(0L, 0, iArrCopyOf, (Uri[]) Arrays.copyOf(new Uri[0], 0), jArrCopyOf, 0L, false);
        f39046h = new com.facebook.appevents.l(27);
    }

    public C4640b(C4639a[] c4639aArr, long j, long j9, int i7) {
        this.f39048b = j;
        this.f39049c = j9;
        this.f39047a = c4639aArr.length + i7;
        this.f39051e = c4639aArr;
        this.f39050d = i7;
    }

    public final C4639a a(int i7) {
        int i9 = this.f39050d;
        return i7 < i9 ? f39045g : this.f39051e[i7 - i9];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4640b.class != obj.getClass()) {
            return false;
        }
        C4640b c4640b = (C4640b) obj;
        return A0.A.a(null, null) && this.f39047a == c4640b.f39047a && this.f39048b == c4640b.f39048b && this.f39049c == c4640b.f39049c && this.f39050d == c4640b.f39050d && Arrays.equals(this.f39051e, c4640b.f39051e);
    }

    public final int hashCode() {
        return (((((((this.f39047a * 961) + ((int) this.f39048b)) * 31) + ((int) this.f39049c)) * 31) + this.f39050d) * 31) + Arrays.hashCode(this.f39051e);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AdPlaybackState(adsId=null, adResumePositionUs=");
        sb2.append(this.f39048b);
        sb2.append(", adGroups=[");
        int i7 = 0;
        while (true) {
            C4639a[] c4639aArr = this.f39051e;
            if (i7 >= c4639aArr.length) {
                sb2.append("])");
                return sb2.toString();
            }
            sb2.append("adGroup(timeUs=");
            sb2.append(c4639aArr[i7].f39035a);
            sb2.append(", ads=[");
            for (int i9 = 0; i9 < c4639aArr[i7].f39038d.length; i9++) {
                sb2.append("ad(state=");
                int i10 = c4639aArr[i7].f39038d[i9];
                if (i10 == 0) {
                    sb2.append('_');
                } else if (i10 == 1) {
                    sb2.append('R');
                } else if (i10 == 2) {
                    sb2.append('S');
                } else if (i10 == 3) {
                    sb2.append('P');
                } else if (i10 != 4) {
                    sb2.append('?');
                } else {
                    sb2.append('!');
                }
                sb2.append(", durationUs=");
                sb2.append(c4639aArr[i7].f39039e[i9]);
                sb2.append(')');
                if (i9 < c4639aArr[i7].f39038d.length - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append("])");
            if (i7 < c4639aArr.length - 1) {
                sb2.append(", ");
            }
            i7++;
        }
    }
}
