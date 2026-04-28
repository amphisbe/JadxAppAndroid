package com.bumptech.glide;

import D2.o;
import D2.y;
import H2.t;
import H2.x;
import H2.z;
import K2.B;
import K2.C0510a;
import K2.C0511b;
import K2.C0514e;
import K2.C0515f;
import K2.G;
import K2.m;
import K2.p;
import Pb.C;
import R1.q;
import android.content.ComponentCallbacks2;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import c3.C1034b;
import com.bumptech.glide.load.data.l;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import n3.C4015c;
import r6.C4350b;

/* JADX INFO: loaded from: classes.dex */
public final class b implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile b f16562i;
    public static volatile boolean j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E2.a f16563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F2.e f16564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f16565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C1034b f16566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final E2.f f16567e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Q2.j f16568f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final B8.c f16569g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f16570h = new ArrayList();

    public b(Context context, o oVar, F2.e eVar, E2.a aVar, E2.f fVar, Q2.j jVar, B8.c cVar, C4350b c4350b, r.e eVar2, List list, Z6.a aVar2) {
        B2.j c0514e;
        B2.j c0510a;
        this.f16563a = aVar;
        this.f16567e = fVar;
        this.f16564b = eVar;
        this.f16568f = jVar;
        this.f16569g = cVar;
        Resources resources = context.getResources();
        C1034b c1034b = new C1034b();
        c1034b.f11999h = new C4015c(24);
        c1034b.f12000i = new S2.c();
        com.facebook.applinks.a aVar3 = new com.facebook.applinks.a(new L.e(20), new B8.c(16), new N6.e(16));
        c1034b.j = aVar3;
        c1034b.f11992a = new t(aVar3);
        c1034b.f11993b = new P2.c(1);
        c1034b.f11994c = new qc.c((byte) 0, 22);
        c1034b.f11995d = new C(1);
        c1034b.f11996e = new com.bumptech.glide.load.data.h();
        c1034b.f11997f = new P2.c(0);
        c1034b.f11998g = new S2.b();
        List listAsList = Arrays.asList("Gif", "Bitmap", "BitmapDrawable");
        ArrayList arrayList = new ArrayList(listAsList.size());
        arrayList.add("legacy_prepend_all");
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        arrayList.add("legacy_append");
        qc.c cVar2 = (qc.c) c1034b.f11994c;
        synchronized (cVar2) {
            try {
                ArrayList<String> arrayList2 = new ArrayList((ArrayList) cVar2.f36529b);
                ((ArrayList) cVar2.f36529b).clear();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((ArrayList) cVar2.f36529b).add((String) it2.next());
                }
                for (String str : arrayList2) {
                    if (!arrayList.contains(str)) {
                        ((ArrayList) cVar2.f36529b).add(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f16566d = c1034b;
        m mVar = new m();
        S2.b bVar = (S2.b) c1034b.f11998g;
        synchronized (bVar) {
            bVar.f7242a.add(mVar);
        }
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 27) {
            K2.t tVar = new K2.t();
            S2.b bVar2 = (S2.b) c1034b.f11998g;
            synchronized (bVar2) {
                bVar2.f7242a.add(tVar);
            }
        }
        ArrayList arrayListG = c1034b.g();
        O2.a aVar4 = new O2.a(context, arrayListG, aVar, fVar);
        G g10 = new G(aVar, new Rb.c(9));
        p pVar = new p(c1034b.g(), resources.getDisplayMetrics(), aVar, fVar);
        if (!((Map) aVar2.f8862b).containsKey(c.class) || i7 < 28) {
            c0514e = new C0514e(pVar, 0);
            c0510a = new C0510a(3, pVar, fVar);
        } else {
            c0510a = new C0515f(1);
            c0514e = new C0515f(0);
        }
        M2.b bVar3 = new M2.b(context);
        q qVar = new q(resources, 15);
        x xVar = new x(resources, 1);
        A4.i iVar = new A4.i(resources, 11);
        x xVar2 = new x(resources, 0);
        C0511b c0511b = new C0511b(fVar);
        A0.o oVar2 = new A0.o(8);
        P2.d dVar = new P2.d(1);
        ContentResolver contentResolver = context.getContentResolver();
        c1034b.b(ByteBuffer.class, new z(5));
        c1034b.b(InputStream.class, new A4.i(fVar, 12));
        c1034b.e("Bitmap", ByteBuffer.class, Bitmap.class, c0514e);
        c1034b.e("Bitmap", InputStream.class, Bitmap.class, c0510a);
        c1034b.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new C0514e(pVar, 1));
        c1034b.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, g10);
        c1034b.e("Bitmap", AssetFileDescriptor.class, Bitmap.class, new G(aVar, new C4350b()));
        z zVar = z.f3792b;
        c1034b.d(Bitmap.class, Bitmap.class, zVar);
        c1034b.e("Bitmap", Bitmap.class, Bitmap.class, new B(0));
        c1034b.c(Bitmap.class, c0511b);
        c1034b.e("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new C0510a(resources, c0514e));
        c1034b.e("BitmapDrawable", InputStream.class, BitmapDrawable.class, new C0510a(resources, c0510a));
        c1034b.e("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new C0510a(resources, g10));
        c1034b.c(BitmapDrawable.class, new C4015c(18, aVar, c0511b, false));
        c1034b.e("Gif", InputStream.class, O2.b.class, new O2.i(arrayListG, aVar4, fVar));
        c1034b.e("Gif", ByteBuffer.class, O2.b.class, aVar4);
        c1034b.c(O2.b.class, new B8.c(11));
        c1034b.d(A2.d.class, A2.d.class, zVar);
        c1034b.e("Bitmap", A2.d.class, Bitmap.class, new M2.b(aVar));
        c1034b.e("legacy_append", Uri.class, Drawable.class, bVar3);
        c1034b.e("legacy_append", Uri.class, Bitmap.class, new C0510a(2, bVar3, aVar));
        c1034b.i(new L2.a(0));
        c1034b.d(File.class, ByteBuffer.class, new z(6));
        c1034b.d(File.class, InputStream.class, new H2.e(new z(9)));
        c1034b.e("legacy_append", File.class, File.class, new B(2));
        c1034b.d(File.class, ParcelFileDescriptor.class, new H2.e(new z(8)));
        c1034b.d(File.class, File.class, zVar);
        c1034b.i(new l(fVar));
        c1034b.i(new L2.a(2));
        Class cls = Integer.TYPE;
        c1034b.d(cls, InputStream.class, qVar);
        c1034b.d(cls, ParcelFileDescriptor.class, iVar);
        c1034b.d(Integer.class, InputStream.class, qVar);
        c1034b.d(Integer.class, ParcelFileDescriptor.class, iVar);
        c1034b.d(Integer.class, Uri.class, xVar);
        c1034b.d(cls, AssetFileDescriptor.class, xVar2);
        c1034b.d(Integer.class, AssetFileDescriptor.class, xVar2);
        c1034b.d(cls, Uri.class, xVar);
        c1034b.d(String.class, InputStream.class, new q(13));
        c1034b.d(Uri.class, InputStream.class, new q(13));
        c1034b.d(String.class, InputStream.class, new z(13));
        c1034b.d(String.class, ParcelFileDescriptor.class, new z(12));
        c1034b.d(String.class, AssetFileDescriptor.class, new z(11));
        c1034b.d(Uri.class, InputStream.class, new A4.i(context.getAssets(), 9));
        c1034b.d(Uri.class, ParcelFileDescriptor.class, new V6.c(context.getAssets(), 10));
        c1034b.d(Uri.class, InputStream.class, new q(context, 18));
        c1034b.d(Uri.class, InputStream.class, new H2.k(context, 1));
        if (i7 >= 29) {
            c1034b.d(Uri.class, InputStream.class, new I2.c(context, InputStream.class));
            c1034b.d(Uri.class, ParcelFileDescriptor.class, new I2.c(context, ParcelFileDescriptor.class));
        }
        c1034b.d(Uri.class, InputStream.class, new A4.i(contentResolver, 13));
        c1034b.d(Uri.class, ParcelFileDescriptor.class, new V6.c(contentResolver, 11));
        c1034b.d(Uri.class, AssetFileDescriptor.class, new q(contentResolver, 16));
        c1034b.d(Uri.class, InputStream.class, new z(14));
        c1034b.d(URL.class, InputStream.class, new C4350b());
        c1034b.d(Uri.class, File.class, new H2.k(context, 0));
        c1034b.d(H2.f.class, InputStream.class, new A4.i(14));
        c1034b.d(byte[].class, ByteBuffer.class, new z(2));
        c1034b.d(byte[].class, InputStream.class, new z(4));
        c1034b.d(Uri.class, Uri.class, zVar);
        c1034b.d(Drawable.class, Drawable.class, zVar);
        c1034b.e("legacy_append", Drawable.class, Drawable.class, new B(1));
        c1034b.j(Bitmap.class, BitmapDrawable.class, new x(resources, 2));
        c1034b.j(Bitmap.class, byte[].class, oVar2);
        c1034b.j(Drawable.class, byte[].class, new com.facebook.applinks.a(24, aVar, oVar2, dVar));
        c1034b.j(O2.b.class, byte[].class, dVar);
        G g11 = new G(aVar, new B8.c(9));
        c1034b.e("legacy_append", ByteBuffer.class, Bitmap.class, g11);
        c1034b.e("legacy_append", ByteBuffer.class, BitmapDrawable.class, new C0510a(resources, g11));
        this.f16565c = new f(context, fVar, c1034b, new B8.c(15), c4350b, eVar2, list, oVar, aVar2);
    }

    public static void a(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        Context context2;
        E2.a cVar;
        if (j) {
            throw new IllegalStateException("You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead");
        }
        j = true;
        r.e eVar = new r.e();
        y yVar = new y(1);
        C4350b c4350b = new C4350b();
        Context applicationContext = context.getApplicationContext();
        Collections.emptyList();
        if (Log.isLoggable("ManifestParser", 3)) {
            Log.d("ManifestParser", "Loading Glide modules");
        }
        ArrayList arrayList = new ArrayList();
        try {
            ApplicationInfo applicationInfo = applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), 128);
            if (applicationInfo.metaData != null) {
                if (Log.isLoggable("ManifestParser", 2)) {
                    Log.v("ManifestParser", "Got app info metadata: " + applicationInfo.metaData);
                }
                for (String str : applicationInfo.metaData.keySet()) {
                    if ("GlideModule".equals(applicationInfo.metaData.get(str))) {
                        C8.a.r(str);
                        throw null;
                    }
                }
                if (Log.isLoggable("ManifestParser", 3)) {
                    Log.d("ManifestParser", "Finished loading Glide modules");
                }
            } else if (Log.isLoggable("ManifestParser", 3)) {
                Log.d("ManifestParser", "Got null app info metadata");
            }
            if (generatedAppGlideModule != null && !generatedAppGlideModule.O().isEmpty()) {
                generatedAppGlideModule.O();
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    throw com.mbridge.msdk.video.bt.component.e.e(it);
                }
            }
            if (Log.isLoggable("Glide", 3)) {
                Iterator it2 = arrayList.iterator();
                if (it2.hasNext()) {
                    throw com.mbridge.msdk.video.bt.component.e.e(it2);
                }
            }
            Iterator it3 = arrayList.iterator();
            if (it3.hasNext()) {
                throw com.mbridge.msdk.video.bt.component.e.e(it3);
            }
            if (G2.b.f3235c == 0) {
                G2.b.f3235c = Math.min(4, Runtime.getRuntime().availableProcessors());
            }
            int i7 = G2.b.f3235c;
            if (TextUtils.isEmpty("source")) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: source");
            }
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            G2.b bVar = new G2.b(new ThreadPoolExecutor(i7, i7, 0L, timeUnit, new PriorityBlockingQueue(), new G2.a("source", false)));
            if (TextUtils.isEmpty("disk-cache")) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: disk-cache");
            }
            G2.b bVar2 = new G2.b(new ThreadPoolExecutor(1, 1, 0L, timeUnit, new PriorityBlockingQueue(), new G2.a("disk-cache", true)));
            if (G2.b.f3235c == 0) {
                G2.b.f3235c = Math.min(4, Runtime.getRuntime().availableProcessors());
            }
            int i9 = G2.b.f3235c >= 4 ? 2 : 1;
            if (TextUtils.isEmpty("animation")) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: animation");
            }
            G2.b bVar3 = new G2.b(new ThreadPoolExecutor(i9, i9, 0L, timeUnit, new PriorityBlockingQueue(), new G2.a("animation", true)));
            E5.h hVar = new E5.h(new F2.f(applicationContext));
            B8.c cVar2 = new B8.c(12);
            int i10 = hVar.f2363a;
            if (i10 > 0) {
                context2 = applicationContext;
                cVar = new E2.g(i10);
            } else {
                context2 = applicationContext;
                cVar = new B8.c(5);
            }
            E2.f fVar = new E2.f(hVar.f2365c);
            F2.e eVar2 = new F2.e(hVar.f2364b);
            Context context3 = context2;
            o oVar = new o(eVar2, new q(context3), bVar2, bVar, new G2.b(new ThreadPoolExecutor(0, Integer.MAX_VALUE, G2.b.f3234b, timeUnit, new SynchronousQueue(), new G2.a("source-unlimited", false))), bVar3);
            List listEmptyList = Collections.emptyList();
            Z6.a aVar = new Z6.a(yVar);
            b bVar4 = new b(context3, oVar, eVar2, cVar, fVar, new Q2.j(aVar), cVar2, c4350b, eVar, listEmptyList, aVar);
            Iterator it4 = arrayList.iterator();
            if (it4.hasNext()) {
                throw com.mbridge.msdk.video.bt.component.e.e(it4);
            }
            context3.registerComponentCallbacks(bVar4);
            f16562i = bVar4;
            j = false;
        } catch (PackageManager.NameNotFoundException e2) {
            throw new RuntimeException("Unable to find metadata to parse GlideModules", e2);
        }
    }

    public static b b(Context context) {
        GeneratedAppGlideModule generatedAppGlideModule;
        if (f16562i == null) {
            try {
                generatedAppGlideModule = (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext().getApplicationContext());
            } catch (ClassNotFoundException unused) {
                if (Log.isLoggable("Glide", 5)) {
                    Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
                }
                generatedAppGlideModule = null;
            } catch (IllegalAccessException e2) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e2);
            } catch (InstantiationException e10) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e10);
            } catch (NoSuchMethodException e11) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e11);
            } catch (InvocationTargetException e12) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e12);
            }
            synchronized (b.class) {
                try {
                    if (f16562i == null) {
                        a(context, generatedAppGlideModule);
                    }
                } finally {
                }
            }
        }
        return f16562i;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        char[] cArr = X2.m.f8308a;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalArgumentException("You must call this method on the main thread");
        }
        this.f16564b.e(0L);
        this.f16563a.d();
        E2.f fVar = this.f16567e;
        synchronized (fVar) {
            fVar.b(0);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i7) {
        long j9;
        char[] cArr = X2.m.f8308a;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalArgumentException("You must call this method on the main thread");
        }
        synchronized (this.f16570h) {
            try {
                Iterator it = this.f16570h.iterator();
                while (it.hasNext()) {
                    ((k) it.next()).getClass();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        F2.e eVar = this.f16564b;
        eVar.getClass();
        if (i7 >= 40) {
            eVar.e(0L);
        } else if (i7 >= 20 || i7 == 15) {
            synchronized (eVar) {
                j9 = eVar.f8302b;
            }
            eVar.e(j9 / 2);
        }
        this.f16563a.a(i7);
        E2.f fVar = this.f16567e;
        synchronized (fVar) {
            if (i7 >= 40) {
                synchronized (fVar) {
                    fVar.b(0);
                }
            } else if (i7 >= 20 || i7 == 15) {
                fVar.b(fVar.f2103e / 2);
            }
        }
    }
}
