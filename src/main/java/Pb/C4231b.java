package pb;

import E4.r;
import N9.i;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import ob.C4148g0;
import ob.C4155k;
import ob.H;
import ob.InterfaceC4150h0;
import ob.M;
import ob.O;
import ob.r0;
import ob.u0;
import vb.C4545e;
import vb.ExecutorC4544d;

/* JADX INFO: renamed from: pb.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4231b extends r0 implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f36103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f36104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f36105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C4231b f36106d;

    public C4231b(Handler handler, String str, boolean z3) {
        this.f36103a = handler;
        this.f36104b = str;
        this.f36105c = z3;
        this.f36106d = z3 ? this : new C4231b(handler, str, true);
    }

    @Override // ob.AbstractC4167w
    public final void dispatch(i iVar, Runnable runnable) {
        if (this.f36103a.post(runnable)) {
            return;
        }
        m(iVar, runnable);
    }

    @Override // ob.H
    public final O e(long j, final Runnable runnable, i iVar) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.f36103a.postDelayed(runnable, j)) {
            return new O() { // from class: pb.a
                @Override // ob.O
                public final void dispose() {
                    this.f36101a.f36103a.removeCallbacks(runnable);
                }
            };
        }
        m(iVar, runnable);
        return u0.f35660a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C4231b) {
            C4231b c4231b = (C4231b) obj;
            if (c4231b.f36103a == this.f36103a && c4231b.f36105c == this.f36105c) {
                return true;
            }
        }
        return false;
    }

    @Override // ob.H
    public final void f(long j, C4155k c4155k) {
        j6.b bVar = new j6.b(14, c4155k, this);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.f36103a.postDelayed(bVar, j)) {
            c4155k.u(new r(3, this, bVar));
        } else {
            m(c4155k.f35634e, bVar);
        }
    }

    public final int hashCode() {
        return System.identityHashCode(this.f36103a) ^ (this.f36105c ? 1231 : 1237);
    }

    @Override // ob.AbstractC4167w
    public final boolean isDispatchNeeded(i iVar) {
        return (this.f36105c && Intrinsics.areEqual(Looper.myLooper(), this.f36103a.getLooper())) ? false : true;
    }

    @Override // ob.r0
    public final r0 l() {
        return this.f36106d;
    }

    public final void m(i iVar, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        InterfaceC4150h0 interfaceC4150h0 = (InterfaceC4150h0) iVar.get(C4148g0.f35625a);
        if (interfaceC4150h0 != null) {
            interfaceC4150h0.a(cancellationException);
        }
        C4545e c4545e = M.f35587a;
        ExecutorC4544d.f38378a.dispatch(iVar, runnable);
    }

    @Override // ob.r0, ob.AbstractC4167w
    public final String toString() {
        r0 r0VarL;
        String str;
        C4545e c4545e = M.f35587a;
        r0 r0Var = tb.r.f37683a;
        if (this == r0Var) {
            str = "Dispatchers.Main";
        } else {
            try {
                r0VarL = r0Var.l();
            } catch (UnsupportedOperationException unused) {
                r0VarL = null;
            }
            str = this == r0VarL ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.f36104b;
        if (string == null) {
            string = this.f36103a.toString();
        }
        return this.f36105c ? AbstractC3879d.m(string, ".immediate") : string;
    }

    public C4231b(Handler handler) {
        this(handler, null, false);
    }
}
