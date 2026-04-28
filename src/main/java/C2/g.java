package c2;

/* JADX INFO: loaded from: classes.dex */
public final class g extends U8.b {
    @Override // U8.b
    public final void E(h hVar, h hVar2) {
        hVar.f11967b = hVar2;
    }

    @Override // U8.b
    public final void F(h hVar, Thread thread) {
        hVar.f11966a = thread;
    }

    @Override // U8.b
    public final boolean g(i iVar, C1032d c1032d, C1032d c1032d2) {
        synchronized (iVar) {
            try {
                if (iVar.f11973b != c1032d) {
                    return false;
                }
                iVar.f11973b = c1032d2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // U8.b
    public final boolean h(i iVar, Object obj, Object obj2) {
        synchronized (iVar) {
            try {
                if (iVar.f11972a != obj) {
                    return false;
                }
                iVar.f11972a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // U8.b
    public final boolean i(i iVar, h hVar, h hVar2) {
        synchronized (iVar) {
            try {
                if (iVar.f11974c != hVar) {
                    return false;
                }
                iVar.f11974c = hVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
