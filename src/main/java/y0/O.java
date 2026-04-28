package y0;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class O implements InterfaceC4644f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f38987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f38988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C4663z f38989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f38990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f38991e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f38992f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f38993g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f38994h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f38995i;

    public O(Object obj, int i7, C4663z c4663z, Object obj2, int i9, long j, long j9, int i10, int i11) {
        this.f38987a = obj;
        this.f38988b = i7;
        this.f38989c = c4663z;
        this.f38990d = obj2;
        this.f38991e = i9;
        this.f38992f = j;
        this.f38993g = j9;
        this.f38994h = i10;
        this.f38995i = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || O.class != obj.getClass()) {
            return false;
        }
        O o9 = (O) obj;
        return this.f38988b == o9.f38988b && this.f38991e == o9.f38991e && this.f38992f == o9.f38992f && this.f38993g == o9.f38993g && this.f38994h == o9.f38994h && this.f38995i == o9.f38995i && T8.a.i(this.f38987a, o9.f38987a) && T8.a.i(this.f38990d, o9.f38990d) && T8.a.i(this.f38989c, o9.f38989c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f38987a, Integer.valueOf(this.f38988b), this.f38989c, this.f38990d, Integer.valueOf(this.f38991e), Long.valueOf(this.f38992f), Long.valueOf(this.f38993g), Integer.valueOf(this.f38994h), Integer.valueOf(this.f38995i)});
    }
}
