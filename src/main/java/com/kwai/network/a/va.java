package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class va implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vb f23472b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f23473c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final sb f23474d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ha f23475e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ab f23476f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final jb f23477g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ga f23478h;

    public va(ga gaVar, bb bbVar, ab abVar, jb jbVar) {
        this.f23478h = gaVar;
        this.f23471a = bbVar.f21802a;
        this.f23472b = bbVar.f21804c;
        this.f23473c = bbVar.f21803b;
        this.f23474d = bbVar.f21806e.b();
        this.f23475e = bbVar.f21807f;
        this.f23476f = abVar;
        this.f23477g = jbVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f23472b.a()) {
            cc.a("ImageAware was collected by GC. Task is cancelled. [%s]", this.f23473c);
            this.f23475e.a(this.f23471a, this.f23472b.d());
            return;
        }
        if (!this.f23473c.equals(this.f23476f.f21736e.get(Integer.valueOf(this.f23472b.b())))) {
            cc.a("ImageAware is reused for another image. Task is cancelled. [%s]", this.f23473c);
            this.f23475e.a(this.f23471a, this.f23472b.d());
            return;
        }
        cc.a("Display image in ImageAware (loaded from %1$s) [%2$s]", this.f23477g, this.f23473c);
        sb sbVar = this.f23474d;
        ga gaVar = this.f23478h;
        vb vbVar = this.f23472b;
        sbVar.getClass();
        vbVar.a(gaVar.f22155a);
        this.f23476f.f21736e.remove(Integer.valueOf(this.f23472b.b()));
        this.f23475e.a(this.f23471a, this.f23472b.d(), this.f23478h);
    }
}
