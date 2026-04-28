package y2;

import m.AbstractC3879d;
import y0.AbstractC4653o;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f39256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f39257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f39258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f39259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f39260e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f39261f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f39262g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f39263h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f39264i;
    public int j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f39265l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f39266m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f39267n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public a2.f f39268o;

    public final String a() {
        String str = this.f39260e;
        return AbstractC4667b.n(str) ? "" : str;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("process: ");
        String str = this.f39267n;
        sb2.append(str == null ? "" : str.replace(":", "_"));
        String str2 = g.f39270b;
        sb2.append(str2);
        sb2.append("logSwitch: ");
        sb2.append(this.f39258c);
        sb2.append(str2);
        sb2.append("consoleSwitch: ");
        sb2.append(this.f39259d);
        sb2.append(str2);
        sb2.append("tag: ");
        AbstractC3879d.v(sb2, a().equals("") ? "null" : a(), str2, "headSwitch: ");
        sb2.append(this.f39262g);
        sb2.append(str2);
        sb2.append("fileSwitch: false");
        sb2.append(str2);
        sb2.append("dir: ");
        AbstractC3879d.v(sb2, this.f39256a, str2, "filePrefix: ");
        AbstractC3879d.v(sb2, this.f39257b, str2, "borderSwitch: ");
        sb2.append(this.f39263h);
        sb2.append(str2);
        sb2.append("singleTagSwitch: ");
        sb2.append(this.f39264i);
        sb2.append(str2);
        sb2.append("consoleFilter: ");
        char[] cArr = g.f39269a;
        sb2.append(cArr[this.j - 2]);
        sb2.append(str2);
        sb2.append("fileFilter: ");
        sb2.append(cArr[this.k - 2]);
        sb2.append(str2);
        sb2.append("stackDeep: ");
        AbstractC4653o.c(this.f39265l, str2, "stackOffset: 0", str2, sb2);
        sb2.append("saveDays: ");
        sb2.append(this.f39266m);
        sb2.append(str2);
        sb2.append("formatter: ");
        sb2.append(g.f39273e);
        sb2.append(str2);
        sb2.append("fileWriter: null");
        sb2.append(str2);
        AbstractC3879d.w(sb2, "onConsoleOutputListener: null", str2, "onFileOutputListener: null", str2);
        sb2.append("fileExtraHeader: ");
        sb2.append(this.f39268o.q());
        return sb2.toString();
    }
}
