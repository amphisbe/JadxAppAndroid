package A0;

import java.util.Collection;
import ka.InterfaceC3809d;
import q2.C4249f;

/* JADX INFO: loaded from: classes.dex */
public final class e implements jb.b, u2.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f27a;

    @Override // u2.i
    public boolean a(C4249f c4249f) {
        return this.f27a;
    }

    @Override // u2.i
    public boolean b() {
        return this.f27a;
    }

    public synchronized boolean c() {
        if (this.f27a) {
            return false;
        }
        this.f27a = true;
        notifyAll();
        return true;
    }

    @Override // jb.b
    public Iterable k(Object obj) {
        Collection collectionE;
        InterfaceC3809d interfaceC3809dA = (InterfaceC3809d) obj;
        if (this.f27a) {
            interfaceC3809dA = interfaceC3809dA != null ? interfaceC3809dA.a() : null;
        }
        return (interfaceC3809dA == null || (collectionE = interfaceC3809dA.e()) == null) ? K9.w.f4882a : collectionE;
    }
}
