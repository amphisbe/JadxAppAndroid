package y0;

import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: renamed from: y0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4639a implements InterfaceC4644f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.facebook.appevents.l f39034h = new com.facebook.appevents.l(28);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f39035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f39036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uri[] f39037c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f39038d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long[] f39039e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f39040f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f39041g;

    public C4639a(long j, int i7, int[] iArr, Uri[] uriArr, long[] jArr, long j9, boolean z3) {
        A0.b.e(iArr.length == uriArr.length);
        this.f39035a = j;
        this.f39036b = i7;
        this.f39038d = iArr;
        this.f39037c = uriArr;
        this.f39039e = jArr;
        this.f39040f = j9;
        this.f39041g = z3;
    }

    public final int a(int i7) {
        int i9;
        int i10 = i7 + 1;
        while (true) {
            int[] iArr = this.f39038d;
            if (i10 >= iArr.length || this.f39041g || (i9 = iArr[i10]) == 0 || i9 == 1) {
                break;
            }
            i10++;
        }
        return i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4639a.class != obj.getClass()) {
            return false;
        }
        C4639a c4639a = (C4639a) obj;
        return this.f39035a == c4639a.f39035a && this.f39036b == c4639a.f39036b && Arrays.equals(this.f39037c, c4639a.f39037c) && Arrays.equals(this.f39038d, c4639a.f39038d) && Arrays.equals(this.f39039e, c4639a.f39039e) && this.f39040f == c4639a.f39040f && this.f39041g == c4639a.f39041g;
    }

    public final int hashCode() {
        int i7 = this.f39036b * 31;
        long j = this.f39035a;
        int iHashCode = (Arrays.hashCode(this.f39039e) + ((Arrays.hashCode(this.f39038d) + ((((i7 + ((int) (j ^ (j >>> 32)))) * 31) + Arrays.hashCode(this.f39037c)) * 31)) * 31)) * 31;
        long j9 = this.f39040f;
        return ((iHashCode + ((int) (j9 ^ (j9 >>> 32)))) * 31) + (this.f39041g ? 1 : 0);
    }
}
