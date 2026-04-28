package ob;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: ob.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4139c extends l0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f35610h = AtomicReferenceFieldUpdater.newUpdater(C4139c.class, Object.class, "_disposer$volatile");
    private volatile /* synthetic */ Object _disposer$volatile;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C4155k f35611e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public O f35612f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C4143e f35613g;

    public C4139c(C4143e c4143e, C4155k c4155k) {
        this.f35613g = c4143e;
        this.f35611e = c4155k;
    }

    @Override // ob.l0
    public final boolean i() {
        return false;
    }

    @Override // ob.l0
    public final void j(Throwable th) {
        C4155k c4155k = this.f35611e;
        if (th != null) {
            c4155k.getClass();
            G1.a aVarD = c4155k.D(new C4164t(false, th), null);
            if (aVarD != null) {
                c4155k.p(aVarD);
                C4141d c4141d = (C4141d) f35610h.get(this);
                if (c4141d != null) {
                    c4141d.b();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C4143e.f35616b;
        C4143e c4143e = this.f35613g;
        if (atomicIntegerFieldUpdater.decrementAndGet(c4143e) == 0) {
            F[] fArr = c4143e.f35617a;
            ArrayList arrayList = new ArrayList(fArr.length);
            for (F f5 : fArr) {
                arrayList.add(f5.d());
            }
            c4155k.resumeWith(arrayList);
        }
    }
}
