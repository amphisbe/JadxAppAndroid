package h0;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: h0.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3575n extends WeakReference {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC3568g f32529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f32531c;

    public C3575n(AbstractC3574m abstractC3574m, int i7, InterfaceC3568g interfaceC3568g, ReferenceQueue referenceQueue) {
        super(abstractC3574m, referenceQueue);
        this.f32530b = i7;
        this.f32529a = interfaceC3568g;
    }

    public final boolean a() {
        boolean z3;
        Object obj = this.f32531c;
        if (obj != null) {
            this.f32529a.b(obj);
            z3 = true;
        } else {
            z3 = false;
        }
        this.f32531c = null;
        return z3;
    }
}
