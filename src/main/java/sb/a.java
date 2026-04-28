package Sb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f7384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f7385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f7386d;

    public a(String name, boolean z3) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f7383a = name;
        this.f7384b = z3;
        this.f7386d = -1L;
    }

    public abstract long a();

    public final String toString() {
        return this.f7383a;
    }
}
