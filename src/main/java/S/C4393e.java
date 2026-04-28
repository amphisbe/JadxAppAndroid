package s;

/* JADX INFO: renamed from: s.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4393e extends com.bumptech.glide.e {
    @Override // com.bumptech.glide.e
    public final void A(C4394f c4394f, C4394f c4394f2) {
        c4394f.f37181b = c4394f2;
    }

    @Override // com.bumptech.glide.e
    public final void B(C4394f c4394f, Thread thread) {
        c4394f.f37180a = thread;
    }

    @Override // com.bumptech.glide.e
    public final boolean d(AbstractC4395g abstractC4395g, C4391c c4391c, C4391c c4391c2) {
        synchronized (abstractC4395g) {
            try {
                if (abstractC4395g.f37187b != c4391c) {
                    return false;
                }
                abstractC4395g.f37187b = c4391c2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.e
    public final boolean e(AbstractC4395g abstractC4395g, Object obj, Object obj2) {
        synchronized (abstractC4395g) {
            try {
                if (abstractC4395g.f37186a != obj) {
                    return false;
                }
                abstractC4395g.f37186a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.e
    public final boolean f(AbstractC4395g abstractC4395g, C4394f c4394f, C4394f c4394f2) {
        synchronized (abstractC4395g) {
            try {
                if (abstractC4395g.f37188c != c4394f) {
                    return false;
                }
                abstractC4395g.f37188c = c4394f2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
