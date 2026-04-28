package q6;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f36362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Runnable f36363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f36364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f36365e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TimeUnit f36366f;

    public /* synthetic */ d(g gVar, Runnable runnable, long j, long j9, TimeUnit timeUnit, int i7) {
        this.f36361a = i7;
        this.f36362b = gVar;
        this.f36363c = runnable;
        this.f36364d = j;
        this.f36365e = j9;
        this.f36366f = timeUnit;
    }

    @Override // q6.h
    public final ScheduledFuture a(o7.h hVar) {
        switch (this.f36361a) {
            case 0:
                g gVar = this.f36362b;
                gVar.getClass();
                return gVar.f36375b.scheduleAtFixedRate(new e(gVar, this.f36363c, hVar, 0), this.f36364d, this.f36365e, this.f36366f);
            default:
                g gVar2 = this.f36362b;
                gVar2.getClass();
                return gVar2.f36375b.scheduleWithFixedDelay(new e(gVar2, this.f36363c, hVar, 2), this.f36364d, this.f36365e, this.f36366f);
        }
    }
}
