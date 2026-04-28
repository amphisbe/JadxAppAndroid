package y6;

import java.util.List;
import m.AbstractC3879d;

/* JADX INFO: renamed from: y6.C, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4678C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f39437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f39438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f39439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f39440d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f39441e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f39442f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f39443g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f39444h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f39445i;
    public byte j;

    public final C4679D a() {
        String str;
        if (this.j == 63 && (str = this.f39438b) != null) {
            return new C4679D(this.f39437a, str, this.f39439c, this.f39440d, this.f39441e, this.f39442f, this.f39443g, this.f39444h, this.f39445i);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((this.j & 1) == 0) {
            sb2.append(" pid");
        }
        if (this.f39438b == null) {
            sb2.append(" processName");
        }
        if ((this.j & 2) == 0) {
            sb2.append(" reasonCode");
        }
        if ((this.j & 4) == 0) {
            sb2.append(" importance");
        }
        if ((this.j & 8) == 0) {
            sb2.append(" pss");
        }
        if ((this.j & 16) == 0) {
            sb2.append(" rss");
        }
        if ((this.j & 32) == 0) {
            sb2.append(" timestamp");
        }
        throw new IllegalStateException(AbstractC3879d.o("Missing required properties:", sb2));
    }
}
