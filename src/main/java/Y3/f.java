package y3;

import W9.p;
import android.os.Handler;
import android.os.Looper;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import d6.w;
import java.io.Closeable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;
import ob.M;
import tb.C4465c;
import tb.r;
import vb.C4545e;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements Serializable, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f39311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TimeUnit f39312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f39313c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f39314d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f39315e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f39316f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f39317g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f39318h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C4465c f39319i;
    public long j;
    public int k;

    public f(long j, TimeUnit unit, long j9, int i7) {
        j9 = (i7 & 8) != 0 ? 0L : j9;
        Intrinsics.checkNotNullParameter(unit, "unit");
        this.f39311a = j;
        this.f39312b = unit;
        this.f39313c = j9;
        this.f39314d = 0L;
        this.f39315e = new ArrayList();
        this.f39316f = new ArrayList();
        this.j = j9;
        this.k = 2;
    }

    public static void f(f fVar, LifecycleOwner lifecycleOwner) {
        Lifecycle.Event lifeEvent = Lifecycle.Event.ON_DESTROY;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(lifeEvent, "lifeEvent");
        c cVar = new c(lifecycleOwner, lifeEvent, fVar);
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            cVar.invoke();
        } else {
            new Handler(Looper.getMainLooper()).post(new w(cVar, 9));
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        d();
    }

    public final void d() {
        if (this.k == 2) {
            return;
        }
        C4465c c4465c = this.f39319i;
        if (c4465c != null) {
            AbstractC4133C.i(c4465c);
        }
        this.k = 2;
    }

    public final void e(p block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.f39316f.add(block);
    }

    public final void h() {
        if (this.k == 1) {
            return;
        }
        this.k = 1;
        this.j = this.f39313c;
        long millis = this.f39312b.toMillis(this.f39314d);
        C4545e c4545e = M.f35587a;
        C4465c c4465cB = AbstractC4133C.b(r.f37683a);
        this.f39319i = c4465cB;
        AbstractC4133C.w(c4465cB, null, null, new C4671a(this, millis, null), 3);
    }

    public final void i(p block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.f39315e.add(block);
    }
}
