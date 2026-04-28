package I2;

import A0.s;
import H2.q;
import H2.r;
import H2.w;
import android.content.Context;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.FrameLayout;
import com.example.shortsky.ad.model.AdInfoModel;
import com.facebook.internal.C2997d;
import i.v;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import m.MenuItemC3895t;
import r.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f3896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f3897b;

    public b(String type, Bundle data) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f3896a = type;
        this.f3897b = data;
    }

    public void c() {
        C2997d c2997d = (C2997d) this.f3896a;
        if (c2997d != null) {
            try {
                ((v) this.f3897b).k.unregisterReceiver(c2997d);
            } catch (IllegalArgumentException unused) {
            }
            this.f3896a = null;
        }
    }

    public abstract IntentFilter d();

    public abstract int e();

    public N3.b f() {
        return null;
    }

    public MenuItem g(MenuItem menuItem) {
        if (!(menuItem instanceof G.a)) {
            return menuItem;
        }
        G.a aVar = (G.a) menuItem;
        if (((k) this.f3897b) == null) {
            this.f3897b = new k();
        }
        MenuItem menuItem2 = (MenuItem) ((k) this.f3897b).getOrDefault(aVar, null);
        if (menuItem2 != null) {
            return menuItem2;
        }
        MenuItemC3895t menuItemC3895t = new MenuItemC3895t((Context) this.f3896a, aVar);
        ((k) this.f3897b).put(aVar, menuItemC3895t);
        return menuItemC3895t;
    }

    public abstract void h(M3.a aVar);

    public void i(FrameLayout root, s sVar) {
        Intrinsics.checkNotNullParameter(root, "root");
        sVar.q((AdInfoModel) this.f3897b, "unknow");
    }

    public abstract void j(J0.c cVar);

    public abstract void k();

    public void l(M3.a aVar) {
        aVar.q((AdInfoModel) this.f3897b, "unknow");
    }

    public void m() {
        c();
        IntentFilter intentFilterD = d();
        if (intentFilterD.countActions() == 0) {
            return;
        }
        if (((C2997d) this.f3896a) == null) {
            this.f3896a = new C2997d(this, 7);
        }
        ((v) this.f3897b).k.registerReceiver((C2997d) this.f3896a, intentFilterD);
    }

    @Override // H2.r
    public q q0(w wVar) {
        Class cls = (Class) this.f3897b;
        return new e((Context) this.f3896a, wVar.a(File.class, cls), wVar.a(Uri.class, cls), cls);
    }

    public b(Context context) {
        this.f3896a = context;
    }

    public b(Context context, Class cls) {
        this.f3896a = context;
        this.f3897b = cls;
    }

    public b(v vVar) {
        this.f3897b = vVar;
    }
}
