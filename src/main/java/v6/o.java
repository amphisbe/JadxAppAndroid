package v6;

import x6.InterfaceC4594c;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f38259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f38260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f38261d;

    public /* synthetic */ o(p pVar, long j, String str, int i7) {
        this.f38258a = i7;
        this.f38259b = pVar;
        this.f38260c = j;
        this.f38261d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f38258a) {
            case 0:
                p pVar = this.f38259b;
                pVar.f38274o.f38556b.a(new o(pVar, this.f38260c, this.f38261d, 1));
                break;
            default:
                l lVar = this.f38259b.f38268g;
                r rVar = lVar.f38250n;
                if (rVar == null || !rVar.f38286e.get()) {
                    ((InterfaceC4594c) lVar.f38247i.f38756b).d(this.f38260c, this.f38261d);
                }
                break;
        }
    }
}
