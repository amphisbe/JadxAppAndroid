package Rb;

import Tb.m;
import Wb.l;
import Wb.q;
import dc.C3335f;
import java.io.IOException;
import java.net.Socket;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends Sb.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f7101e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f7102f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(Object obj, String str, int i7) {
        super(str, true);
        this.f7101e = i7;
        this.f7102f = obj;
    }

    @Override // Sb.a
    public final long a() throws Throwable {
        switch (this.f7101e) {
            case 0:
                h hVar = (h) this.f7102f;
                synchronized (hVar) {
                    if (hVar.f7120n && !hVar.f7121o) {
                        try {
                            hVar.u();
                        } catch (IOException unused) {
                            hVar.f7122p = true;
                        }
                        try {
                            if (hVar.l()) {
                                hVar.q();
                                hVar.k = 0;
                            }
                        } catch (IOException unused2) {
                            hVar.f7123q = true;
                            hVar.f7117i = U8.b.c(new C3335f());
                        }
                        break;
                    }
                }
                return -1L;
            case 1:
                ((l) this.f7102f).invoke();
                return -1L;
            case 2:
                m mVar = (m) this.f7102f;
                long jNanoTime = System.nanoTime();
                int i7 = 0;
                long j = Long.MIN_VALUE;
                Tb.l lVar = null;
                int i9 = 0;
                for (Tb.l connection : mVar.f7681d) {
                    Intrinsics.checkNotNullExpressionValue(connection, "connection");
                    synchronized (connection) {
                        if (mVar.b(connection, jNanoTime) > 0) {
                            i9++;
                        } else {
                            i7++;
                            long j9 = jNanoTime - connection.f7677q;
                            if (j9 > j) {
                                lVar = connection;
                                j = j9;
                            }
                        }
                    }
                }
                long j10 = mVar.f7678a;
                if (j < j10 && i7 <= 5) {
                    if (i7 > 0) {
                        return j10 - j;
                    }
                    if (i9 > 0) {
                        return j10;
                    }
                    return -1L;
                }
                Intrinsics.checkNotNull(lVar);
                synchronized (lVar) {
                    if (!lVar.f7676p.isEmpty()) {
                        return 0L;
                    }
                    if (lVar.f7677q + j != jNanoTime) {
                        return 0L;
                    }
                    lVar.j = true;
                    mVar.f7681d.remove(lVar);
                    Socket socket = lVar.f7666d;
                    Intrinsics.checkNotNull(socket);
                    Qb.c.d(socket);
                    if (!mVar.f7681d.isEmpty()) {
                        return 0L;
                    }
                    mVar.f7679b.a();
                    return 0L;
                }
            default:
                q qVar = (q) this.f7102f;
                qVar.getClass();
                try {
                    qVar.f8227w.h(2, 0, false);
                    return -1L;
                } catch (IOException e2) {
                    qVar.c(e2);
                    return -1L;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(String str, Object obj, int i7) {
        super(str, true);
        this.f7101e = i7;
        this.f7102f = obj;
    }
}
