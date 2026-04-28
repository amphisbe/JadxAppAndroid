package androidx.work;

import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public final class t extends C8.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Throwable f10433b;

    public t(Throwable th) {
        this.f10433b = th;
    }

    public final String toString() {
        return AbstractC4549a.g("FAILURE (", this.f10433b.getMessage(), ")");
    }
}
