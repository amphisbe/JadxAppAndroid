package p0;

import java.util.ArrayList;
import n4.C4019d;

/* JADX INFO: renamed from: p0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4175d extends com.facebook.appevents.i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C4176e f35766d;

    public C4175d(C4176e c4176e) {
        this.f35766d = c4176e;
    }

    @Override // com.facebook.appevents.i
    public final void o(Throwable th) {
        ((C4179h) this.f35766d.f35769c).d(th);
    }

    @Override // com.facebook.appevents.i
    public final void p(Y1.h hVar) {
        C4176e c4176e = this.f35766d;
        c4176e.f35768b = hVar;
        c4176e.f35767a = new androidx.viewpager.widget.b((Y1.h) c4176e.f35768b, new C4019d(), ((C4179h) c4176e.f35769c).f35778h);
        C4179h c4179h = (C4179h) c4176e.f35769c;
        c4179h.getClass();
        ArrayList arrayList = new ArrayList();
        c4179h.f35771a.writeLock().lock();
        try {
            c4179h.f35773c = 1;
            arrayList.addAll(c4179h.f35772b);
            c4179h.f35772b.clear();
            c4179h.f35771a.writeLock().unlock();
            c4179h.f35774d.post(new J.a(arrayList, c4179h.f35773c, (Throwable) null));
        } catch (Throwable th) {
            c4179h.f35771a.writeLock().unlock();
            throw th;
        }
    }
}
