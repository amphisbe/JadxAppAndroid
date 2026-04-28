package b2;

import android.content.Context;
import c2.C1029a;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c2.k f10524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UUID f10525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.work.k f10526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f10527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f10528e;

    public n(o oVar, c2.k kVar, UUID uuid, androidx.work.k kVar2, Context context) {
        this.f10528e = oVar;
        this.f10524a = kVar;
        this.f10525b = uuid;
        this.f10526c = kVar2;
        this.f10527d = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (!(this.f10524a.f11972a instanceof C1029a)) {
                String string = this.f10525b.toString();
                int i7 = this.f10528e.f10531c.i(string);
                if (i7 == 0 || Z1.a.a(i7)) {
                    throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                }
                this.f10528e.f10530b.f(string, this.f10526c);
                this.f10527d.startService(Z1.b.a(this.f10527d, string, this.f10526c));
            }
            this.f10524a.i(null);
        } catch (Throwable th) {
            this.f10524a.j(th);
        }
    }
}
