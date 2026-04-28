package K0;

import A0.A;
import A0.n;
import F0.AbstractC0458e;
import F0.C0466m;
import F0.C0473u;
import F0.T;
import F0.V;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.common.Player$Listener;
import java.util.ArrayList;
import java.util.Iterator;
import qc.c;
import y0.B;
import y0.C;
import y0.C4655q;
import y0.E;
import y0.F;

/* JADX INFO: loaded from: classes.dex */
public final class b extends AbstractC0458e implements Handler.Callback {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final a f4606l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final T f4607m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Handler f4608n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final W0.a f4609o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public fc.a f4610p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f4611q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f4612r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f4613s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f4614t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public F f4615u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(T t10, Looper looper) {
        Handler handler;
        super(5);
        a aVar = a.f4605a;
        this.f4607m = t10;
        if (looper == null) {
            handler = null;
        } else {
            int i7 = A.f7a;
            handler = new Handler(looper, this);
        }
        this.f4608n = handler;
        this.f4606l = aVar;
        this.f4609o = new W0.a(1);
        this.f4614t = -9223372036854775807L;
    }

    @Override // F0.AbstractC0458e
    public final String d() {
        return "MetadataRenderer";
    }

    @Override // F0.AbstractC0458e
    public final boolean f() {
        return this.f4612r;
    }

    @Override // F0.AbstractC0458e
    public final boolean g() {
        return true;
    }

    @Override // F0.AbstractC0458e
    public final void h() {
        this.f4615u = null;
        this.f4614t = -9223372036854775807L;
        this.f4610p = null;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            throw new IllegalStateException();
        }
        w((F) message.obj);
        return true;
    }

    @Override // F0.AbstractC0458e
    public final void j(long j, boolean z3) {
        this.f4615u = null;
        this.f4614t = -9223372036854775807L;
        this.f4611q = false;
        this.f4612r = false;
    }

    @Override // F0.AbstractC0458e
    public final void n(C4655q[] c4655qArr, long j, long j9) {
        this.f4610p = this.f4606l.a(c4655qArr[0]);
    }

    @Override // F0.AbstractC0458e
    public final void p(long j, long j9) {
        boolean z3 = true;
        while (z3) {
            if (!this.f4611q && this.f4615u == null) {
                W0.a aVar = this.f4609o;
                aVar.o();
                c cVar = this.f2761b;
                cVar.c();
                int iO = o(cVar, aVar, 0);
                if (iO == -4) {
                    if (aVar.f(4)) {
                        this.f4611q = true;
                    } else {
                        aVar.f8076i = this.f4613s;
                        aVar.r();
                        fc.a aVar2 = this.f4610p;
                        int i7 = A.f7a;
                        F fJ = aVar2.j(aVar);
                        if (fJ != null) {
                            ArrayList arrayList = new ArrayList(fJ.f38973a.length);
                            v(fJ, arrayList);
                            if (!arrayList.isEmpty()) {
                                this.f4615u = new F(arrayList);
                                this.f4614t = aVar.f2061f;
                            }
                        }
                    }
                } else if (iO == -5) {
                    C4655q c4655q = (C4655q) cVar.f36530c;
                    c4655q.getClass();
                    this.f4613s = c4655q.f39182p;
                }
            }
            F f5 = this.f4615u;
            if (f5 == null || this.f4614t > j) {
                z3 = false;
            } else {
                Handler handler = this.f4608n;
                if (handler != null) {
                    handler.obtainMessage(0, f5).sendToTarget();
                } else {
                    w(f5);
                }
                this.f4615u = null;
                this.f4614t = -9223372036854775807L;
                z3 = true;
            }
            if (this.f4611q && this.f4615u == null) {
                this.f4612r = true;
            }
        }
    }

    @Override // F0.AbstractC0458e
    public final int t(C4655q c4655q) {
        if (this.f4606l.b(c4655q)) {
            return c4655q.f39167E == 0 ? 4 : 2;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void v(y0.F r6, java.util.ArrayList r7) {
        /*
            r5 = this;
            r0 = 0
        L1:
            y0.E[] r1 = r6.f38973a
            int r2 = r1.length
            if (r0 >= r2) goto L46
            r2 = r1[r0]
            y0.q r2 = r2.m()
            if (r2 == 0) goto L3e
            K0.a r3 = r5.f4606l
            boolean r4 = r3.b(r2)
            if (r4 == 0) goto L3e
            fc.a r2 = r3.a(r2)
            r1 = r1[r0]
            byte[] r1 = r1.U()
            r1.getClass()
            W0.a r3 = r5.f4609o
            r3.o()
            int r4 = r1.length
            r3.q(r4)
            java.nio.ByteBuffer r4 = r3.f2059d
            r4.put(r1)
            r3.r()
            y0.F r1 = r2.j(r3)
            if (r1 == 0) goto L43
            r5.v(r1, r7)
            goto L43
        L3e:
            r1 = r1[r0]
            r7.add(r1)
        L43:
            int r0 = r0 + 1
            goto L1
        L46:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: K0.b.v(y0.F, java.util.ArrayList):void");
    }

    public final void w(F f5) {
        V v10 = this.f4607m.f2706a;
        v10.f2714g.onMetadata(f5);
        C0473u c0473u = v10.f2712e;
        B bA = c0473u.f2868y.a();
        int i7 = 0;
        while (true) {
            E[] eArr = f5.f38973a;
            if (i7 >= eArr.length) {
                break;
            }
            eArr[i7].K(bA);
            i7++;
        }
        c0473u.f2868y = new C(bA);
        C cD0 = c0473u.D0();
        if (!cD0.equals(c0473u.f2867x)) {
            c0473u.f2867x = cD0;
            C0466m c0466m = new C0466m(c0473u, 0);
            n nVar = c0473u.f2853h;
            nVar.b(14, c0466m);
            nVar.a();
        }
        Iterator it = v10.f2713f.iterator();
        while (it.hasNext()) {
            ((Player$Listener) it.next()).onMetadata(f5);
        }
    }
}
