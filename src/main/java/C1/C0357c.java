package C1;

import android.os.CancellationSignal;
import androidx.fragment.app.N;
import com.facebook.internal.EnumC3001h;
import f.C3410a;
import java.io.IOException;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ob.x0;
import s.C4396h;
import s.C4398j;

/* JADX INFO: renamed from: C1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0357c extends Lambda implements W9.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f750e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f751f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f752g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0357c(int i7, Object obj, Object obj2) {
        super(1);
        this.f750e = i7;
        this.f751f = obj;
        this.f752g = obj2;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        switch (this.f750e) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) this.f751f;
                Intrinsics.checkNotNullParameter(cancellationSignal, "cancellationSignal");
                cancellationSignal.cancel();
                ((x0) this.f752g).a(null);
                return J9.A.f4453a;
            case 1:
                IOException it = (IOException) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                Rb.h hVar = (Rb.h) this.f751f;
                G1.b bVar = (G1.b) this.f752g;
                synchronized (hVar) {
                    bVar.d();
                }
                return J9.A.f4453a;
            case 2:
                C3410a result = (C3410a) obj;
                Intrinsics.checkNotNullParameter(result, "result");
                if (result.f31676a == -1) {
                    ((com.facebook.login.v) this.f751f).l().i(EnumC3001h.Login.a(), result.f31676a, result.f31677b);
                } else {
                    ((N) this.f752g).finish();
                }
                return J9.A.f4453a;
            default:
                Throwable th = (Throwable) obj;
                C4396h c4396h = (C4396h) this.f751f;
                if (th == null) {
                    Object objB = ((ob.G) this.f752g).B();
                    c4396h.f37192d = true;
                    C4398j c4398j = c4396h.f37190b;
                    if (c4398j != null && c4398j.f37195b.i(objB)) {
                        c4396h.f37189a = null;
                        c4396h.f37190b = null;
                        c4396h.f37191c = null;
                    }
                } else if (th instanceof CancellationException) {
                    c4396h.f37192d = true;
                    C4398j c4398j2 = c4396h.f37190b;
                    if (c4398j2 != null && c4398j2.f37195b.cancel(true)) {
                        c4396h.f37189a = null;
                        c4396h.f37190b = null;
                        c4396h.f37191c = null;
                    }
                } else {
                    c4396h.f37192d = true;
                    C4398j c4398j3 = c4396h.f37190b;
                    if (c4398j3 != null && c4398j3.f37195b.j(th)) {
                        c4396h.f37189a = null;
                        c4396h.f37190b = null;
                        c4396h.f37191c = null;
                    }
                }
                return J9.A.f4453a;
        }
    }
}
