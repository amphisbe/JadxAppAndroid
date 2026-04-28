package L;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class e extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f5003c;

    public e(int i7) {
        super(i7);
        this.f5003c = new Object();
    }

    @Override // L.d, L.c
    public final boolean a(Object instance) {
        boolean zA;
        Intrinsics.checkNotNullParameter(instance, "instance");
        synchronized (this.f5003c) {
            zA = super.a(instance);
        }
        return zA;
    }

    @Override // L.d, L.c
    public final Object c() {
        Object objC;
        synchronized (this.f5003c) {
            objC = super.c();
        }
        return objC;
    }
}
