package y6;

import java.util.List;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f39464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f39465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f39466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f39467d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Long f39468e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f39469f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public K f39470g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C4702k0 f39471h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C4700j0 f39472i;
    public N j;
    public List k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f39473l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte f39474m;

    public final J a() {
        String str;
        String str2;
        K k;
        if (this.f39474m == 7 && (str = this.f39464a) != null && (str2 = this.f39465b) != null && (k = this.f39470g) != null) {
            return new J(str, str2, this.f39466c, this.f39467d, this.f39468e, this.f39469f, k, this.f39471h, this.f39472i, this.j, this.k, this.f39473l);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f39464a == null) {
            sb2.append(" generator");
        }
        if (this.f39465b == null) {
            sb2.append(" identifier");
        }
        if ((this.f39474m & 1) == 0) {
            sb2.append(" startedAt");
        }
        if ((this.f39474m & 2) == 0) {
            sb2.append(" crashed");
        }
        if (this.f39470g == null) {
            sb2.append(" app");
        }
        if ((this.f39474m & 4) == 0) {
            sb2.append(" generatorType");
        }
        throw new IllegalStateException(AbstractC3879d.o("Missing required properties:", sb2));
    }
}
