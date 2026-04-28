package M8;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f5777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f5778d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f5779e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f5780f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f5781g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a[] f5782h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5784b;

    static {
        a aVar = new a(0, false);
        f5777c = aVar;
        a aVar2 = new a(1, true);
        a aVar3 = new a(2, false);
        f5778d = aVar3;
        a aVar4 = new a(3, true);
        a aVar5 = new a(4, false);
        f5779e = aVar5;
        a aVar6 = new a(5, true);
        a aVar7 = new a(6, false);
        f5780f = aVar7;
        a aVar8 = new a(7, true);
        a aVar9 = new a(8, false);
        a aVar10 = new a(9, true);
        f5781g = aVar10;
        f5782h = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10, new a(10, false), new a(10, true)};
    }

    public a(int i7, boolean z3) {
        this.f5783a = i7;
        this.f5784b = z3;
    }

    public final boolean a(a aVar) {
        int i7 = aVar.f5783a;
        int i9 = this.f5783a;
        return i9 < i7 || ((!this.f5784b || f5781g == this) && i9 == i7);
    }
}
