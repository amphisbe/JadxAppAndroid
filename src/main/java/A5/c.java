package A5;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f175e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f176f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f177g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f178h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f179i;
    public float j;
    public float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f180l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f181m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f183o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f184p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f185q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f186r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f171a = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f172b = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f173c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f174d = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList f182n = new ArrayList();

    public final int a() {
        return this.f178h - this.f179i;
    }

    public final void b(View view, int i7, int i9, int i10, int i11) {
        b bVar = (b) view.getLayoutParams();
        this.f171a = Math.min(this.f171a, (view.getLeft() - bVar.I()) - i7);
        this.f172b = Math.min(this.f172b, (view.getTop() - bVar.o()) - i9);
        this.f173c = Math.max(this.f173c, bVar.P() + view.getRight() + i10);
        this.f174d = Math.max(this.f174d, bVar.G() + view.getBottom() + i11);
    }
}
