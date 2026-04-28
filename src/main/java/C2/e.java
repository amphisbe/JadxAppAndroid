package c2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class e extends U8.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f11958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f11959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f11960e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f11961f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f11962g;

    public e(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        super(10);
        this.f11958c = atomicReferenceFieldUpdater;
        this.f11959d = atomicReferenceFieldUpdater2;
        this.f11960e = atomicReferenceFieldUpdater3;
        this.f11961f = atomicReferenceFieldUpdater4;
        this.f11962g = atomicReferenceFieldUpdater5;
    }

    @Override // U8.b
    public final void E(h hVar, h hVar2) {
        this.f11959d.lazySet(hVar, hVar2);
    }

    @Override // U8.b
    public final void F(h hVar, Thread thread) {
        this.f11958c.lazySet(hVar, thread);
    }

    @Override // U8.b
    public final boolean g(i iVar, C1032d c1032d, C1032d c1032d2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f11961f;
            if (atomicReferenceFieldUpdater.compareAndSet(iVar, c1032d, c1032d2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(iVar) == c1032d);
        return false;
    }

    @Override // U8.b
    public final boolean h(i iVar, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f11962g;
            if (atomicReferenceFieldUpdater.compareAndSet(iVar, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(iVar) == obj);
        return false;
    }

    @Override // U8.b
    public final boolean i(i iVar, h hVar, h hVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f11960e;
            if (atomicReferenceFieldUpdater.compareAndSet(iVar, hVar, hVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(iVar) == hVar);
        return false;
    }
}
