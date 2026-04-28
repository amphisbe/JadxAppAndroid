package k6;

import I.q;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.Trace;
import android.util.Log;
import com.google.android.gms.common.api.internal.BackgroundDetector;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.util.ProcessUtils;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.provider.FirebaseInitProvider;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p6.C4213b;
import p6.C4217f;
import p6.m;
import q6.k;

/* JADX INFO: loaded from: classes3.dex */
public final class g {
    public static final Object k = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final r.e f33933l = new r.e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f33934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f33935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f33936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C4217f f33937d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final m f33940g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final O6.b f33941h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f33938e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f33939f = new AtomicBoolean();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CopyOnWriteArrayList f33942i = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList j = new CopyOnWriteArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.List] */
    public g(Context context, String str, h hVar) {
        ?? arrayList;
        int i7 = 2;
        this.f33934a = (Context) Preconditions.checkNotNull(context);
        this.f33935b = Preconditions.checkNotEmpty(str);
        this.f33936c = (h) Preconditions.checkNotNull(hVar);
        C3776a c3776a = FirebaseInitProvider.f20506a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList arrayList2 = new ArrayList();
        Bundle bundle = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                Log.w("ComponentDiscovery", "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) ComponentDiscoveryService.class), 128);
                if (serviceInfo == null) {
                    Log.w("ComponentDiscovery", ComponentDiscoveryService.class + " has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("ComponentDiscovery", "Application info not found.");
        }
        if (bundle == null) {
            Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
            arrayList = Collections.emptyList();
        } else {
            arrayList = new ArrayList();
            for (String str2 : bundle.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str2)) && str2.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str2.substring(31));
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new P6.b((String) it.next(), 1));
        }
        Trace.endSection();
        Trace.beginSection("Runtime");
        k kVar = k.f36383a;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        arrayList3.addAll(arrayList2);
        arrayList3.add(new P6.b(new FirebaseCommonRegistrar(), i7));
        arrayList3.add(new P6.b(new ExecutorsRegistrar(), i7));
        arrayList4.add(C4213b.c(context, Context.class, new Class[0]));
        arrayList4.add(C4213b.c(this, g.class, new Class[0]));
        arrayList4.add(C4213b.c(hVar, h.class, new Class[0]));
        Z5.e eVar = new Z5.e(16);
        if (q.a(context) && FirebaseInitProvider.f20507b.get()) {
            arrayList4.add(C4213b.c(c3776a, C3776a.class, new Class[0]));
        }
        C4217f c4217f = new C4217f(arrayList3, arrayList4, eVar);
        this.f33937d = c4217f;
        Trace.endSection();
        this.f33940g = new m(new N6.b(this, context));
        this.f33941h = c4217f.d(N6.d.class);
        C3779d c3779d = new C3779d(this);
        a();
        if (this.f33938e.get()) {
            BackgroundDetector.getInstance().isInBackground();
        }
        this.f33942i.add(c3779d);
        Trace.endSection();
    }

    public static g c() {
        g gVar;
        synchronized (k) {
            try {
                gVar = (g) f33933l.getOrDefault("[DEFAULT]", null);
                if (gVar == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + ProcessUtils.getMyProcessName() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
                ((N6.d) gVar.f33941h.get()).b();
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVar;
    }

    public static g f(Context context) {
        synchronized (k) {
            try {
                if (f33933l.containsKey("[DEFAULT]")) {
                    return c();
                }
                h hVarA = h.a(context);
                if (hVarA == null) {
                    Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                    return null;
                }
                return g(context, hVarA);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static g g(Context context, h hVar) {
        g gVar;
        AtomicReference atomicReference = C3780e.f33930a;
        if (PlatformVersion.isAtLeastIceCreamSandwich() && (context.getApplicationContext() instanceof Application)) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = C3780e.f33930a;
            if (atomicReference2.get() == null) {
                C3780e c3780e = new C3780e();
                while (true) {
                    if (atomicReference2.compareAndSet(null, c3780e)) {
                        BackgroundDetector.initialize(application);
                        BackgroundDetector.getInstance().addListener(c3780e);
                        break;
                    }
                    if (atomicReference2.get() != null) {
                        break;
                    }
                }
            }
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (k) {
            r.e eVar = f33933l;
            Preconditions.checkState(!eVar.containsKey("[DEFAULT]"), "FirebaseApp name [DEFAULT] already exists!");
            Preconditions.checkNotNull(context, "Application context cannot be null.");
            gVar = new g(context, "[DEFAULT]", hVar);
            eVar.put("[DEFAULT]", gVar);
        }
        gVar.e();
        return gVar;
    }

    public final void a() {
        Preconditions.checkState(!this.f33939f.get(), "FirebaseApp was deleted");
    }

    public final Object b(Class cls) {
        a();
        return this.f33937d.a(cls);
    }

    public final String d() {
        StringBuilder sb2 = new StringBuilder();
        a();
        sb2.append(Base64Utils.encodeUrlSafeNoPadding(this.f33935b.getBytes(Charset.defaultCharset())));
        sb2.append("+");
        a();
        sb2.append(Base64Utils.encodeUrlSafeNoPadding(this.f33936c.f33944b.getBytes(Charset.defaultCharset())));
        return sb2.toString();
    }

    public final void e() {
        HashMap map;
        if (!q.a(this.f33934a)) {
            StringBuilder sb2 = new StringBuilder("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
            a();
            sb2.append(this.f33935b);
            Log.i("FirebaseApp", sb2.toString());
            Context context = this.f33934a;
            AtomicReference atomicReference = C3781f.f33931b;
            if (atomicReference.get() == null) {
                C3781f c3781f = new C3781f(context);
                while (!atomicReference.compareAndSet(null, c3781f)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                context.registerReceiver(c3781f, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                return;
            }
            return;
        }
        StringBuilder sb3 = new StringBuilder("Device unlocked: initializing all Firebase APIs for app ");
        a();
        sb3.append(this.f33935b);
        Log.i("FirebaseApp", sb3.toString());
        C4217f c4217f = this.f33937d;
        a();
        boolean zEquals = "[DEFAULT]".equals(this.f33935b);
        AtomicReference atomicReference2 = c4217f.f36058f;
        Boolean boolValueOf = Boolean.valueOf(zEquals);
        while (true) {
            if (atomicReference2.compareAndSet(null, boolValueOf)) {
                synchronized (c4217f) {
                    map = new HashMap(c4217f.f36053a);
                }
                c4217f.h(map, zEquals);
                break;
            } else if (atomicReference2.get() != null) {
                break;
            }
        }
        ((N6.d) this.f33941h.get()).b();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        gVar.a();
        return this.f33935b.equals(gVar.f33935b);
    }

    public final int hashCode() {
        return this.f33935b.hashCode();
    }

    public final String toString() {
        return Objects.toStringHelper(this).add("name", this.f33935b).add("options", this.f33936c).toString();
    }
}
