package com.kwai.network.a;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import com.kwai.network.a.fa;
import com.kwai.network.a.ub;
import com.kwai.network.a.wa;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes3.dex */
public final class db implements Runnable, ja {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ab f21925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bb f21926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f21927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ya f21928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ub f21929e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ub f21930f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ub f21931g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final qb f21932h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f21933i;
    public final String j;
    public final vb k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ib f21934l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final wa f21935m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ha f21936n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final zb f21937o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f21938p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public jb f21939q = jb.NETWORK;

    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<db> f21940a;

        public a(db dbVar) {
            this.f21940a = new WeakReference<>(dbVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            db dbVar = this.f21940a.get();
            if (dbVar != null) {
                dbVar.f21936n.a(dbVar.f21933i, dbVar.k.d());
            }
        }
    }

    public static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<db> f21941a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final fa.a f21942b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Throwable f21943c;

        public b(db dbVar, fa.a aVar, Throwable th) {
            this.f21941a = new WeakReference<>(dbVar);
            this.f21943c = th;
            this.f21942b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            db dbVar = this.f21941a.get();
            if (dbVar != null) {
                wa waVar = dbVar.f21935m;
                Drawable drawable = waVar.f23599f;
                if (drawable != null || waVar.f23596c != 0) {
                    vb vbVar = dbVar.k;
                    Resources resources = dbVar.f21928d.f23751a;
                    int i7 = waVar.f23596c;
                    if (i7 != 0) {
                        drawable = resources.getDrawable(i7);
                    }
                    vbVar.a(drawable);
                }
                dbVar.f21936n.a(dbVar.f21933i, dbVar.k.d(), new fa(this.f21942b, this.f21943c));
            }
        }
    }

    public class c extends Exception {
        public c(db dbVar) {
        }
    }

    public db(ab abVar, bb bbVar, Handler handler) {
        this.f21925a = abVar;
        this.f21926b = bbVar;
        this.f21927c = handler;
        ya yaVar = abVar.f21732a;
        this.f21928d = yaVar;
        this.f21929e = yaVar.f23765q;
        this.f21930f = yaVar.f23768t;
        this.f21931g = yaVar.f23769u;
        this.f21932h = yaVar.f23766r;
        this.f21933i = bbVar.f21802a;
        this.j = bbVar.f21803b;
        this.k = bbVar.f21804c;
        this.f21934l = bbVar.f21805d;
        wa waVar = bbVar.f21806e;
        this.f21935m = waVar;
        this.f21936n = bbVar.f21807f;
        this.f21937o = bbVar.f21808g;
        this.f21938p = waVar.f();
    }

    public final ga a(String str) {
        return ((pb) this.f21932h).a(new rb(this.j, str, this.f21933i, this.f21934l, this.k.c(), c(), this.f21935m, this.f21936n));
    }

    public final boolean b() {
        InputStream inputStreamA = c().a(this.f21933i, this.f21935m.f23605n);
        if (inputStreamA == null) {
            cc.b("No stream for image [%s]", this.j);
            return false;
        }
        try {
            return this.f21928d.f23764p.a(this.f21933i, inputStreamA, this);
        } finally {
            C3139f.a(inputStreamA);
        }
    }

    public final ub c() {
        return this.f21925a.f21739h.get() ? this.f21930f : this.f21925a.f21740i.get() ? this.f21931g : this.f21929e;
    }

    public final boolean d() {
        if (!Thread.interrupted()) {
            return false;
        }
        cc.a("Task was interrupted [%s]", this.j);
        return true;
    }

    public final boolean e() {
        return f() || g();
    }

    public final boolean f() {
        if (!this.k.a()) {
            return false;
        }
        cc.a("ImageAware was collected by GC. Task is cancelled. [%s]", this.j);
        return true;
    }

    public final boolean g() {
        if (this.j.equals(this.f21925a.f21736e.get(Integer.valueOf(this.k.b())))) {
            return false;
        }
        cc.a("ImageAware is reused for another image. Task is cancelled. [%s]", this.j);
        return true;
    }

    public final boolean h() {
        cc.a("Cache image on disk [%s]", this.j);
        try {
            boolean zB = b();
            if (!zB) {
                return zB;
            }
            ya yaVar = this.f21928d;
            int i7 = yaVar.f23754d;
            int i9 = yaVar.f23755e;
            if (i7 <= 0 && i9 <= 0) {
                return zB;
            }
            cc.a("Resize image in disk cache [%s]", this.j);
            a(i7, i9);
            return zB;
        } catch (IOException e2) {
            cc.a(e2);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.kwai.network.a.ga i() throws com.kwai.network.a.db.c {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.db.i():com.kwai.network.a.ga");
    }

    public final boolean j() {
        AtomicBoolean atomicBoolean = this.f21925a.f21738g;
        if (atomicBoolean.get()) {
            synchronized (this.f21925a.j) {
                if (atomicBoolean.get()) {
                    cc.a("ImageLoader is paused. Waiting...  [%s]", this.j);
                    try {
                        this.f21925a.j.wait();
                        cc.a(".. Resume loading [%s]", this.j);
                    } catch (InterruptedException unused) {
                        cc.b("Task was interrupted [%s]", this.j);
                        return true;
                    }
                }
            }
        }
        return e();
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zE;
        if (j()) {
            return;
        }
        int i7 = this.f21935m.f23603l;
        if (i7 > 0) {
            cc.a("Delay %d ms before loading...  [%s]", Integer.valueOf(i7), this.j);
            try {
                Thread.sleep(this.f21935m.f23603l);
                zE = e();
            } catch (InterruptedException unused) {
                cc.b("Task was interrupted [%s]", this.j);
                zE = true;
            }
        } else {
            zE = false;
        }
        if (zE) {
            return;
        }
        ReentrantLock reentrantLock = this.f21926b.f21809h;
        cc.a("Start display image task [%s]", this.j);
        if (reentrantLock.isLocked()) {
            cc.a("Image already is loading. Waiting... [%s]", this.j);
        }
        reentrantLock.lock();
        try {
            try {
                a();
                ga gaVarA = this.f21928d.f23763o.a(this.j);
                if (gaVarA == null || !gaVarA.a()) {
                    gaVarA = i();
                    if (gaVarA != null && gaVarA.a()) {
                        a();
                        if (d()) {
                            throw new c(this);
                        }
                        if (this.f21935m.f23606o != null) {
                            cc.a("PreProcess image before caching in memory [%s]", this.j);
                            Bitmap bitmap = gaVarA.f22155a;
                            if (bitmap != null) {
                                gaVarA.f22155a = this.f21935m.f23606o.a(bitmap);
                            }
                            if (gaVarA.f22155a == null) {
                                cc.b("Pre-processor returned null [%s]", this.j);
                            }
                        }
                        if (this.f21935m.f23601h) {
                            cc.a("Cache image in memory [%s]", this.j);
                            this.f21928d.f23763o.a(this.j, gaVarA);
                        }
                    }
                    reentrantLock.unlock();
                    return;
                }
                this.f21939q = jb.MEMORY_CACHE;
                cc.a("...Get cached bitmap from memory after waiting. [%s]", this.j);
                if (this.f21935m.f23607p != null) {
                    cc.a("PostProcess image before displaying [%s]", this.j);
                    Bitmap bitmapA = this.f21935m.f23607p.a(gaVarA.f22155a);
                    gaVarA.f22155a = bitmapA;
                    if (bitmapA == null) {
                        cc.b("Post-processor returned null [%s]", this.j);
                    }
                }
                a();
                if (d()) {
                    throw new c(this);
                }
                reentrantLock.unlock();
                a(new va(gaVarA, this.f21926b, this.f21925a, this.f21939q), this.f21938p, this.f21927c, this.f21925a);
            } catch (c unused2) {
                if (!this.f21938p && !d()) {
                    a(new a(this), false, this.f21927c, this.f21925a);
                }
                reentrantLock.unlock();
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void a(fa.a aVar, Throwable th) {
        if (this.f21938p || d() || e()) {
            return;
        }
        a(new b(this, aVar, th), false, this.f21927c, this.f21925a);
    }

    public final void a() throws c {
        if (!f()) {
            if (g()) {
                throw new c(this);
            }
            return;
        }
        throw new c(this);
    }

    public final boolean a(int i7, int i9) {
        File fileA = this.f21928d.f23764p.a(this.f21933i);
        if (fileA != null && fileA.exists()) {
            ib ibVar = new ib(i7, i9);
            wa.a aVar = new wa.a();
            wa waVar = this.f21935m;
            aVar.f23611a = waVar.f23594a;
            aVar.f23612b = waVar.f23595b;
            aVar.f23613c = waVar.f23596c;
            aVar.f23614d = waVar.f23597d;
            aVar.f23615e = waVar.f23598e;
            aVar.f23616f = waVar.f23599f;
            aVar.f23617g = waVar.f23600g;
            aVar.f23618h = waVar.f23601h;
            aVar.f23619i = waVar.f23602i;
            aVar.j = waVar.j;
            aVar.k = waVar.k;
            aVar.f23620l = waVar.f23603l;
            aVar.f23621m = waVar.f23604m;
            aVar.f23622n = waVar.f23605n;
            aVar.f23623o = waVar.f23606o;
            aVar.f23624p = waVar.f23607p;
            aVar.f23625q = waVar.f23608q;
            aVar.f23626r = waVar.f23609r;
            aVar.f23627s = waVar.f23610s;
            aVar.j = hb.IN_SAMPLE_INT;
            ga gaVarA = ((pb) this.f21932h).a(new rb(this.j, ub.a.FILE.b(fileA.getAbsolutePath()), this.f21933i, ibVar, lb.FIT_INSIDE, c(), new wa(aVar), this.f21936n));
            Bitmap bitmapA = gaVarA != null ? gaVarA.f22155a : null;
            if (bitmapA != null && this.f21928d.f23756f != null) {
                cc.a("Process image before cache on disk [%s]", this.j);
                bitmapA = this.f21928d.f23756f.a(bitmapA);
                if (bitmapA == null) {
                    cc.b("Bitmap processor for disk cache returned null [%s]", this.j);
                }
            }
            if (bitmapA != null) {
                boolean zA = this.f21928d.f23764p.a(this.f21933i, bitmapA);
                bitmapA.recycle();
                return zA;
            }
        }
        return false;
    }

    public static void a(Runnable runnable, boolean z3, Handler handler, ab abVar) {
        if (z3) {
            runnable.run();
        } else if (handler == null) {
            abVar.f21735d.execute(runnable);
        } else {
            handler.post(runnable);
        }
    }
}
