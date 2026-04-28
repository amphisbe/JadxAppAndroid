package Wb;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends Sb.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f8183e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f8184f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f8185g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(String str, Object obj, Object obj2, int i7) {
        super(str, true);
        this.f8183e = i7;
        this.f8184f = obj;
        this.f8185g = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [T, Wb.C] */
    @Override // Sb.a
    public final long a() {
        long jA;
        y[] yVarArr;
        int i7 = 0;
        switch (this.f8183e) {
            case 0:
                q qVar = (q) this.f8184f;
                qVar.f8207a.a(qVar, (C) ((Ref.ObjectRef) this.f8185g).element);
                return -1L;
            case 1:
                try {
                    ((q) this.f8184f).f8207a.b((y) this.f8185g);
                    break;
                } catch (IOException e2) {
                    Yb.n nVar = Yb.n.f8716a;
                    Yb.n nVar2 = Yb.n.f8716a;
                    String str = "Http2Connection.Listener failure for " + ((q) this.f8184f).f8209c;
                    nVar2.getClass();
                    Yb.n.i(4, str, e2);
                    try {
                        ((y) this.f8185g).c(EnumC0635b.PROTOCOL_ERROR, e2);
                        break;
                    } catch (IOException unused) {
                    }
                }
                return -1L;
            default:
                l lVar = (l) this.f8184f;
                C settings = (C) this.f8185g;
                Intrinsics.checkNotNullParameter(settings, "settings");
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                q qVar2 = lVar.f8190b;
                synchronized (qVar2.f8227w) {
                    synchronized (qVar2) {
                        try {
                            C c5 = qVar2.f8221q;
                            ?? c8 = new C();
                            c8.b(c5);
                            c8.b(settings);
                            objectRef.element = c8;
                            jA = ((long) c8.a()) - ((long) c5.a());
                            yVarArr = (jA == 0 || qVar2.f8208b.isEmpty()) ? null : (y[]) qVar2.f8208b.values().toArray(new y[0]);
                            C c10 = (C) objectRef.element;
                            Intrinsics.checkNotNullParameter(c10, "<set-?>");
                            qVar2.f8221q = c10;
                            qVar2.j.c(new j(qVar2.f8209c + " onSettings", qVar2, objectRef, i7), 0L);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    try {
                        qVar2.f8227w.a((C) objectRef.element);
                    } catch (IOException e10) {
                        qVar2.c(e10);
                    }
                    break;
                }
                if (yVarArr != null) {
                    int length = yVarArr.length;
                    while (i7 < length) {
                        y yVar = yVarArr[i7];
                        synchronized (yVar) {
                            yVar.f8264f += jA;
                            if (jA > 0) {
                                Intrinsics.checkNotNull(yVar, "null cannot be cast to non-null type java.lang.Object");
                                yVar.notifyAll();
                            }
                        }
                        i7++;
                    }
                }
                return -1L;
        }
    }
}
