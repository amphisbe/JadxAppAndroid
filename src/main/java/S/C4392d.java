package s;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: s.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4392d extends com.bumptech.glide.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f37174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f37175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f37176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f37177e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f37178f;

    public C4392d(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f37174b = atomicReferenceFieldUpdater;
        this.f37175c = atomicReferenceFieldUpdater2;
        this.f37176d = atomicReferenceFieldUpdater3;
        this.f37177e = atomicReferenceFieldUpdater4;
        this.f37178f = atomicReferenceFieldUpdater5;
    }

    @Override // com.bumptech.glide.e
    public final void A(C4394f c4394f, C4394f c4394f2) {
        this.f37175c.lazySet(c4394f, c4394f2);
    }

    @Override // com.bumptech.glide.e
    public final void B(C4394f c4394f, Thread thread) {
        this.f37174b.lazySet(c4394f, thread);
    }

    @Override // com.bumptech.glide.e
    public final boolean d(AbstractC4395g abstractC4395g, C4391c c4391c, C4391c c4391c2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f37177e;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC4395g, c4391c, c4391c2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC4395g) == c4391c);
        return false;
    }

    @Override // com.bumptech.glide.e
    public final boolean e(AbstractC4395g abstractC4395g, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f37178f;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC4395g, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC4395g) == obj);
        return false;
    }

    @Override // com.bumptech.glide.e
    public final boolean f(AbstractC4395g abstractC4395g, C4394f c4394f, C4394f c4394f2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f37176d;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC4395g, c4394f, c4394f2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC4395g) == c4394f);
        return false;
    }
}
