package Tb;

import Pb.C0593a;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Sb.b f7679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rb.g f7680c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConcurrentLinkedQueue f7681d;

    public m(Sb.c taskRunner, TimeUnit timeUnit) {
        Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        this.f7678a = timeUnit.toNanos(5L);
        this.f7679b = taskRunner.e();
        this.f7680c = new Rb.g(this, com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), Qb.c.f6784g, " ConnectionPool"), 2);
        this.f7681d = new ConcurrentLinkedQueue();
    }

    public final boolean a(C0593a address, j call, ArrayList arrayList, boolean z3) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(call, "call");
        Iterator it = this.f7681d.iterator();
        while (true) {
            if (!it.hasNext()) {
                return false;
            }
            l connection = (l) it.next();
            Intrinsics.checkNotNullExpressionValue(connection, "connection");
            synchronized (connection) {
                if (z3) {
                    if (!(connection.f7669g != null)) {
                        continue;
                    }
                }
                if (connection.h(address, arrayList)) {
                    call.a(connection);
                    return true;
                }
            }
        }
    }

    public final int b(l lVar, long j) {
        byte[] bArr = Qb.c.f6778a;
        ArrayList arrayList = lVar.f7676p;
        int i7 = 0;
        while (i7 < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i7);
            if (reference.get() != null) {
                i7++;
            } else {
                Intrinsics.checkNotNull(reference, "null cannot be cast to non-null type okhttp3.internal.connection.RealCall.CallReference");
                String str = "A connection to " + lVar.f7664b.f6560a.f6555h + " was leaked. Did you forget to close a response body?";
                Yb.n nVar = Yb.n.f8716a;
                Yb.n.f8716a.j(((h) reference).f7646a, str);
                arrayList.remove(i7);
                lVar.j = true;
                if (arrayList.isEmpty()) {
                    lVar.f7677q = j - this.f7678a;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }
}
