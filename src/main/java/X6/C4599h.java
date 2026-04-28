package x6;

import m.AbstractC3879d;

/* JADX INFO: renamed from: x6.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4599h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C4599h f38759c = new C4599h(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f38760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f38761b;

    public C4599h(int i7, int i9) {
        this.f38760a = i7;
        this.f38761b = i9;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C4599h.class.getSimpleName());
        sb2.append("[position = ");
        sb2.append(this.f38760a);
        sb2.append(", length = ");
        return AbstractC3879d.p(sb2, this.f38761b, "]");
    }
}
