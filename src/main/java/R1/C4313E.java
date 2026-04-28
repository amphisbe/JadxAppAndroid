package r1;

import m.AbstractC3879d;
import y0.AbstractC4653o;

/* JADX INFO: renamed from: r1.E, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4313E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f36628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f36630e;

    public C4313E(int i7, int i9) {
        this(Integer.MIN_VALUE, i7, i9);
    }

    public final void a() {
        int i7 = this.f36629d;
        int i9 = i7 == Integer.MIN_VALUE ? this.f36627b : i7 + this.f36628c;
        this.f36629d = i9;
        String str = this.f36626a;
        this.f36630e = AbstractC4653o.a(AbstractC3879d.g(11, str), i9, str);
    }

    public final void b() {
        if (this.f36629d == Integer.MIN_VALUE) {
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
        }
    }

    public C4313E(int i7, int i9, int i10) {
        String string;
        if (i7 != Integer.MIN_VALUE) {
            StringBuilder sb2 = new StringBuilder(12);
            sb2.append(i7);
            sb2.append("/");
            string = sb2.toString();
        } else {
            string = "";
        }
        this.f36626a = string;
        this.f36627b = i9;
        this.f36628c = i10;
        this.f36629d = Integer.MIN_VALUE;
        this.f36630e = "";
    }
}
