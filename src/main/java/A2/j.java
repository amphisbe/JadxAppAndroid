package a2;

import androidx.work.r;
import m.AbstractC3879d;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f9084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9085b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f9086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f9087d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.work.i f9088e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.work.i f9089f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f9090g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f9091h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f9092i;
    public androidx.work.c j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9093l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f9094m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f9095n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f9096o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f9097p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f9098q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f9099r;

    static {
        r.e("WorkSpec");
    }

    public j(String str, String str2) {
        androidx.work.i iVar = androidx.work.i.f10385c;
        this.f9088e = iVar;
        this.f9089f = iVar;
        this.j = androidx.work.c.f10365i;
        this.f9093l = 1;
        this.f9094m = 30000L;
        this.f9097p = -1L;
        this.f9099r = 1;
        this.f9084a = str;
        this.f9086c = str2;
    }

    public final long a() {
        int i7;
        if (this.f9085b == 1 && (i7 = this.k) > 0) {
            return Math.min(18000000L, this.f9093l == 2 ? this.f9094m * ((long) i7) : (long) Math.scalb(this.f9094m, i7 - 1)) + this.f9095n;
        }
        if (!c()) {
            long jCurrentTimeMillis = this.f9095n;
            if (jCurrentTimeMillis == 0) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            return jCurrentTimeMillis + this.f9090g;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        long j = this.f9095n;
        if (j == 0) {
            j = this.f9090g + jCurrentTimeMillis2;
        }
        long j9 = this.f9092i;
        long j10 = this.f9091h;
        if (j9 != j10) {
            return j + j10 + (j == 0 ? j9 * (-1) : 0L);
        }
        return j + (j != 0 ? j10 : 0L);
    }

    public final boolean b() {
        return !androidx.work.c.f10365i.equals(this.j);
    }

    public final boolean c() {
        return this.f9091h != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j.class != obj.getClass()) {
            return false;
        }
        j jVar = (j) obj;
        if (this.f9090g != jVar.f9090g || this.f9091h != jVar.f9091h || this.f9092i != jVar.f9092i || this.k != jVar.k || this.f9094m != jVar.f9094m || this.f9095n != jVar.f9095n || this.f9096o != jVar.f9096o || this.f9097p != jVar.f9097p || this.f9098q != jVar.f9098q || !this.f9084a.equals(jVar.f9084a) || this.f9085b != jVar.f9085b || !this.f9086c.equals(jVar.f9086c)) {
            return false;
        }
        String str = this.f9087d;
        if (str == null ? jVar.f9087d == null : str.equals(jVar.f9087d)) {
            return this.f9088e.equals(jVar.f9088e) && this.f9089f.equals(jVar.f9089f) && this.j.equals(jVar.j) && this.f9093l == jVar.f9093l && this.f9099r == jVar.f9099r;
        }
        return false;
    }

    public final int hashCode() {
        int iF = AbstractC3879d.f((AbstractC4428f.d(this.f9085b) + (this.f9084a.hashCode() * 31)) * 31, 31, this.f9086c);
        String str = this.f9087d;
        int iHashCode = (this.f9089f.hashCode() + ((this.f9088e.hashCode() + ((iF + (str != null ? str.hashCode() : 0)) * 31)) * 31)) * 31;
        long j = this.f9090g;
        int i7 = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j9 = this.f9091h;
        int i9 = (i7 + ((int) (j9 ^ (j9 >>> 32)))) * 31;
        long j10 = this.f9092i;
        int iD = (AbstractC4428f.d(this.f9093l) + ((((this.j.hashCode() + ((i9 + ((int) (j10 ^ (j10 >>> 32)))) * 31)) * 31) + this.k) * 31)) * 31;
        long j11 = this.f9094m;
        int i10 = (iD + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        long j12 = this.f9095n;
        int i11 = (i10 + ((int) (j12 ^ (j12 >>> 32)))) * 31;
        long j13 = this.f9096o;
        int i12 = (i11 + ((int) (j13 ^ (j13 >>> 32)))) * 31;
        long j14 = this.f9097p;
        return AbstractC4428f.d(this.f9099r) + ((((i12 + ((int) (j14 ^ (j14 >>> 32)))) * 31) + (this.f9098q ? 1 : 0)) * 31);
    }

    public final String toString() {
        return com.mbridge.msdk.video.bt.component.e.i(new StringBuilder("{WorkSpec: "), this.f9084a, "}");
    }
}
