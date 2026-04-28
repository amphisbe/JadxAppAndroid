package androidx.fragment.app;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f10162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10166e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10167f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f10168g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f10169h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10170i;
    public CharSequence j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CharSequence f10171l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f10172m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ArrayList f10173n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f10174o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ArrayList f10175p;

    public final void b(u0 u0Var) {
        this.f10162a.add(u0Var);
        u0Var.f10155d = this.f10163b;
        u0Var.f10156e = this.f10164c;
        u0Var.f10157f = this.f10165d;
        u0Var.f10158g = this.f10166e;
    }

    public abstract void c(int i7, Fragment fragment, String str, int i9);

    public final void d(Fragment fragment, int i7) {
        if (i7 == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        c(i7, fragment, null, 2);
    }
}
