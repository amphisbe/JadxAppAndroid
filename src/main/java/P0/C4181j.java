package p0;

import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: renamed from: p0.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4181j extends com.facebook.appevents.i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.facebook.appevents.i f35781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ThreadPoolExecutor f35782e;

    public C4181j(com.facebook.appevents.i iVar, ThreadPoolExecutor threadPoolExecutor) {
        this.f35781d = iVar;
        this.f35782e = threadPoolExecutor;
    }

    @Override // com.facebook.appevents.i
    public final void o(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.f35782e;
        try {
            this.f35781d.o(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // com.facebook.appevents.i
    public final void p(Y1.h hVar) {
        ThreadPoolExecutor threadPoolExecutor = this.f35782e;
        try {
            this.f35781d.p(hVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
