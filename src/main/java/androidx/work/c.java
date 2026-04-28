package androidx.work;

import java.util.HashSet;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f10365i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10370e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10366a = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f10371f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f10372g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e f10373h = new e();

    static {
        e eVar = new e();
        c cVar = new c();
        cVar.f10366a = 1;
        cVar.f10371f = -1L;
        cVar.f10372g = -1L;
        new HashSet();
        cVar.f10367b = false;
        cVar.f10368c = false;
        cVar.f10366a = 1;
        cVar.f10369d = false;
        cVar.f10370e = false;
        cVar.f10373h = eVar;
        cVar.f10371f = -1L;
        cVar.f10372g = -1L;
        f10365i = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f10367b == cVar.f10367b && this.f10368c == cVar.f10368c && this.f10369d == cVar.f10369d && this.f10370e == cVar.f10370e && this.f10371f == cVar.f10371f && this.f10372g == cVar.f10372g && this.f10366a == cVar.f10366a) {
            return this.f10373h.equals(cVar.f10373h);
        }
        return false;
    }

    public final int hashCode() {
        int iD = ((((((((AbstractC4428f.d(this.f10366a) * 31) + (this.f10367b ? 1 : 0)) * 31) + (this.f10368c ? 1 : 0)) * 31) + (this.f10369d ? 1 : 0)) * 31) + (this.f10370e ? 1 : 0)) * 31;
        long j = this.f10371f;
        int i7 = (iD + ((int) (j ^ (j >>> 32)))) * 31;
        long j9 = this.f10372g;
        return this.f10373h.f10376a.hashCode() + ((i7 + ((int) (j9 ^ (j9 >>> 32)))) * 31);
    }
}
