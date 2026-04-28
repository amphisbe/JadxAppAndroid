package p6;

import F0.C0470q;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements O6.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.facebook.appevents.l f36075c = new com.facebook.appevents.l(19);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C4216e f36076d = new C4216e(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public O6.a f36077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile O6.b f36078b;

    public o(com.facebook.appevents.l lVar, O6.b bVar) {
        this.f36077a = lVar;
        this.f36078b = bVar;
    }

    public final void a(O6.a aVar) {
        O6.b bVar;
        O6.b bVar2;
        O6.b bVar3 = this.f36078b;
        C4216e c4216e = f36076d;
        if (bVar3 != c4216e) {
            aVar.e(bVar3);
            return;
        }
        synchronized (this) {
            bVar = this.f36078b;
            if (bVar != c4216e) {
                bVar2 = bVar;
            } else {
                this.f36077a = new C0470q(24, this.f36077a, aVar);
                bVar2 = null;
            }
        }
        if (bVar2 != null) {
            aVar.e(bVar);
        }
    }

    @Override // O6.b
    public final Object get() {
        return this.f36078b.get();
    }
}
