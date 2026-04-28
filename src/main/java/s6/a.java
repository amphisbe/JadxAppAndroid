package s6;

import G0.t;
import android.util.Log;
import com.ss.ttvideoengine.strategy.f;
import java.util.concurrent.atomic.AtomicReference;
import p6.o;
import y6.C4704l0;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f37250c = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f37251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference f37252b = new AtomicReference(null);

    public a(o oVar) {
        this.f37251a = oVar;
        oVar.a(new f(this, 12));
    }

    public final b a(String str) {
        a aVar = (a) this.f37252b.get();
        return aVar == null ? f37250c : aVar.a(str);
    }

    public final boolean b() {
        a aVar = (a) this.f37252b.get();
        return aVar != null && aVar.b();
    }

    public final boolean c(String str) {
        a aVar = (a) this.f37252b.get();
        return aVar != null && aVar.c(str);
    }

    public final void d(String str, long j, C4704l0 c4704l0) {
        String strL = Z1.a.l("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", strL, null);
        }
        this.f37251a.a(new t(str, j, c4704l0));
    }
}
