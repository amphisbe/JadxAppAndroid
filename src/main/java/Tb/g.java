package Tb;

import Pb.C0611t;
import Pb.InterfaceC0603k;
import androidx.core.app.NotificationCompat;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import y6.u0;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0603k f7643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile AtomicInteger f7644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f7645c;

    public g(j jVar, InterfaceC0603k responseCallback) {
        Intrinsics.checkNotNullParameter(responseCallback, "responseCallback");
        this.f7645c = jVar;
        this.f7643a = responseCallback;
        this.f7644b = new AtomicInteger(0);
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0611t c0611t;
        String str = "OkHttp " + this.f7645c.f7649b.f6504a.h();
        j jVar = this.f7645c;
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(str);
        try {
            jVar.f7652e.h();
            boolean z3 = false;
            try {
                try {
                } catch (IOException e2) {
                    e = e2;
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    this.f7643a.onResponse(jVar, jVar.g());
                    c0611t = jVar.f7648a.f6467a;
                } catch (IOException e10) {
                    e = e10;
                    z3 = true;
                    if (z3) {
                        Yb.n nVar = Yb.n.f8716a;
                        Yb.n nVar2 = Yb.n.f8716a;
                        StringBuilder sb2 = new StringBuilder("Callback failure for ");
                        StringBuilder sb3 = new StringBuilder();
                        AbstractC3879d.v(sb3, jVar.f7660o ? "canceled " : "", NotificationCompat.CATEGORY_CALL, " to ");
                        sb3.append(jVar.f7649b.f6504a.h());
                        sb2.append(sb3.toString());
                        String string = sb2.toString();
                        nVar2.getClass();
                        Yb.n.i(4, string, e);
                    } else {
                        this.f7643a.onFailure(jVar, e);
                    }
                    c0611t = jVar.f7648a.f6467a;
                } catch (Throwable th2) {
                    th = th2;
                    z3 = true;
                    jVar.cancel();
                    if (!z3) {
                        IOException iOException = new IOException("canceled due to " + th);
                        u0.b(iOException, th);
                        this.f7643a.onFailure(jVar, iOException);
                    }
                    throw th;
                }
                c0611t.b(this);
            } catch (Throwable th3) {
                jVar.f7648a.f6467a.b(this);
                throw th3;
            }
        } finally {
            threadCurrentThread.setName(name);
        }
    }
}
