package i;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import l.AbstractC3833b;
import l.InterfaceC3832a;
import r.C4297a;

/* JADX INFO: renamed from: i.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3658l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1.G f33052a = new C1.G(new X2.f(2));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f33053b = -100;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static I.m f33054c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static I.m f33055d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Boolean f33056e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f33057f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final r.f f33058g = new r.f(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f33059h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Object f33060i = new Object();

    public static boolean c(Context context) {
        if (f33056e == null) {
            try {
                int i7 = AbstractServiceC3640B.f32955a;
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) AbstractServiceC3640B.class), AbstractC3639A.a() | 128).metaData;
                if (bundle != null) {
                    f33056e = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                f33056e = Boolean.FALSE;
            }
        }
        return f33056e.booleanValue();
    }

    public static void g(v vVar) {
        synchronized (f33059h) {
            try {
                r.f fVar = f33058g;
                fVar.getClass();
                C4297a c4297a = new C4297a(fVar);
                while (c4297a.hasNext()) {
                    AbstractC3658l abstractC3658l = (AbstractC3658l) ((WeakReference) c4297a.next()).get();
                    if (abstractC3658l == vVar || abstractC3658l == null) {
                        c4297a.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void a();

    public abstract void b();

    public abstract void d();

    public abstract void f();

    public abstract boolean h(int i7);

    public abstract void i(int i7);

    public abstract void j(View view);

    public abstract void k(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void l(CharSequence charSequence);

    public abstract AbstractC3833b m(InterfaceC3832a interfaceC3832a);
}
