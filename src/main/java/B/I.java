package B;

/* JADX INFO: loaded from: classes.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f349c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f350d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f351e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f352f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f353g;

    public char a() {
        return this.f347a.charAt(this.f348b);
    }

    public boolean b() {
        return this.f348b < this.f347a.length() - this.f350d;
    }

    public void c(int i7, boolean z3) {
        if (z3) {
            this.f350d = i7 | this.f350d;
        } else {
            this.f350d = (~i7) & this.f350d;
        }
    }

    public void d(int i7) {
        n7.g gVar = (n7.g) this.f353g;
        if (gVar == null || i7 > gVar.f35023b) {
            this.f353g = n7.g.e(i7, (n7.h) this.f351e);
        }
    }

    public void e(char c5) {
        ((StringBuilder) this.f352f).append(c5);
    }
}
