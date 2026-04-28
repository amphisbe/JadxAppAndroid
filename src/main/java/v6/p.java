package v6;

import Za.J;
import android.content.Context;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import r6.C4349a;

/* JADX INFO: loaded from: classes3.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f38262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f38263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J f38264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f38265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.viewpager.widget.b f38266e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.viewpager.widget.b f38267f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public l f38268g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final w f38269h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final B6.e f38270i;
    public final C4349a j;
    public final C4349a k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i f38271l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final s6.a f38272m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final o7.h f38273n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final w6.e f38274o;

    public p(k6.g gVar, w wVar, s6.a aVar, s sVar, C4349a c4349a, C4349a c4349a2, B6.e eVar, i iVar, o7.h hVar, w6.e eVar2) {
        this.f38263b = sVar;
        gVar.a();
        this.f38262a = gVar.f33934a;
        this.f38269h = wVar;
        this.f38272m = aVar;
        this.j = c4349a;
        this.k = c4349a2;
        this.f38270i = eVar;
        this.f38271l = iVar;
        this.f38273n = hVar;
        this.f38274o = eVar2;
        this.f38265d = System.currentTimeMillis();
        this.f38264c = new J(23);
    }

    public final void a(D6.e eVar) {
        w6.e.a();
        w6.e.a();
        this.f38266e.h();
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Initialization marker file was created.", null);
        }
        try {
            try {
                this.j.f(new n(this));
                this.f38268g.f();
            } catch (Exception e2) {
                Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during asynchronous initialization.", e2);
            }
            if (!eVar.h().f1481b.f1295a) {
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "Collection of crash reports disabled in Crashlytics settings.", null);
                }
                throw new RuntimeException("Collection of crash reports disabled in Crashlytics settings.");
            }
            if (!this.f38268g.d(eVar)) {
                Log.w("FirebaseCrashlytics", "Previous sessions could not be finalized.", null);
            }
            this.f38268g.g(((TaskCompletionSource) ((AtomicReference) eVar.f1496i).get()).getTask());
            c();
        } catch (Throwable th) {
            c();
            throw th;
        }
    }

    public final void b(D6.e eVar) {
        Future<?> futureSubmit = this.f38274o.f38555a.f38547a.submit(new m(this, eVar, 1));
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously.", null);
        }
        try {
            futureSubmit.get(3L, TimeUnit.SECONDS);
        } catch (InterruptedException e2) {
            Log.e("FirebaseCrashlytics", "Crashlytics was interrupted during initialization.", e2);
            Thread.currentThread().interrupt();
        } catch (ExecutionException e10) {
            Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during initialization.", e10);
        } catch (TimeoutException e11) {
            Log.e("FirebaseCrashlytics", "Crashlytics timed out during initialization.", e11);
        }
    }

    public final void c() {
        w6.e.a();
        try {
            androidx.viewpager.widget.b bVar = this.f38266e;
            String str = (String) bVar.f10326b;
            B6.e eVar = (B6.e) bVar.f10327c;
            eVar.getClass();
            if (new File((File) eVar.f548c, str).delete()) {
                return;
            }
            Log.w("FirebaseCrashlytics", "Initialization marker file was not properly removed.", null);
        } catch (Exception e2) {
            Log.e("FirebaseCrashlytics", "Problem encountered deleting Crashlytics initialization marker.", e2);
        }
    }
}
