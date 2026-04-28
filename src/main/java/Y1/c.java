package Y1;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.work.r;
import com.facebook.internal.C2997d;
import d2.InterfaceC3299a;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f8601h = r.e("BrdcstRcvrCnstrntTrckr");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C2997d f8602g;

    public c(Context context, InterfaceC3299a interfaceC3299a) {
        super(context, interfaceC3299a);
        this.f8602g = new C2997d(this, 4);
    }

    @Override // Y1.d
    public final void d() {
        r.c().a(f8601h, getClass().getSimpleName().concat(": registering receiver"), new Throwable[0]);
        this.f8605b.registerReceiver(this.f8602g, f());
    }

    @Override // Y1.d
    public final void e() {
        r.c().a(f8601h, getClass().getSimpleName().concat(": unregistering receiver"), new Throwable[0]);
        this.f8605b.unregisterReceiver(this.f8602g);
    }

    public abstract IntentFilter f();

    public abstract void g(Intent intent);
}
