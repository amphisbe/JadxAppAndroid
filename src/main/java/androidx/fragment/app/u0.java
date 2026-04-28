package androidx.fragment.app;

import androidx.view.Lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Fragment f10153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10154c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10155d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10156e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10157f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10158g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Lifecycle.State f10159h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Lifecycle.State f10160i;

    public u0(Fragment fragment, int i7) {
        this.f10152a = i7;
        this.f10153b = fragment;
        Lifecycle.State state = Lifecycle.State.RESUMED;
        this.f10159h = state;
        this.f10160i = state;
    }

    public u0(Fragment fragment, int i7, int i9) {
        this.f10152a = i7;
        this.f10153b = fragment;
        Lifecycle.State state = Lifecycle.State.RESUMED;
        this.f10159h = state;
        this.f10160i = state;
    }
}
