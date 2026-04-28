package D2;

import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import n3.C4015c;

/* JADX INFO: loaded from: classes.dex */
public final class G implements h, InterfaceC0377g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f1256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f1257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0375e f1259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f1260e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile H2.p f1261f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C0376f f1262g;

    public G(i iVar, k kVar) {
        this.f1256a = iVar;
        this.f1257b = kVar;
    }

    @Override // D2.h
    public final boolean a() {
        Object obj = this.f1260e;
        if (obj != null) {
            this.f1260e = null;
            int i7 = X2.h.f8298b;
            long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            try {
                B2.b bVarD = this.f1256a.d(obj);
                com.facebook.applinks.a aVar = new com.facebook.applinks.a(2, bVarD, obj, this.f1256a.f1287i);
                B2.e eVar = this.f1261f.f3766a;
                i iVar = this.f1256a;
                this.f1262g = new C0376f(eVar, iVar.f1290n);
                iVar.f1286h.a().a(this.f1262g, aVar);
                if (Log.isLoggable("SourceGenerator", 2)) {
                    Log.v("SourceGenerator", "Finished encoding source to cache, key: " + this.f1262g + ", data: " + obj + ", encoder: " + bVarD + ", duration: " + X2.h.a(jElapsedRealtimeNanos));
                }
                this.f1261f.f3768c.a();
                this.f1259d = new C0375e(Collections.singletonList(this.f1261f.f3766a), this.f1256a, this);
            } catch (Throwable th) {
                this.f1261f.f3768c.a();
                throw th;
            }
        }
        C0375e c0375e = this.f1259d;
        if (c0375e != null && c0375e.a()) {
            return true;
        }
        this.f1259d = null;
        this.f1261f = null;
        boolean z3 = false;
        while (!z3 && this.f1258c < this.f1256a.b().size()) {
            ArrayList arrayListB = this.f1256a.b();
            int i9 = this.f1258c;
            this.f1258c = i9 + 1;
            this.f1261f = (H2.p) arrayListB.get(i9);
            if (this.f1261f != null && (this.f1256a.f1292p.a(this.f1261f.f3768c.getDataSource()) || this.f1256a.c(this.f1261f.f3768c.b()) != null)) {
                this.f1261f.f3768c.c(this.f1256a.f1291o, new C4015c(6, this, this.f1261f));
                z3 = true;
            }
        }
        return z3;
    }

    @Override // D2.InterfaceC0377g
    public final void b(B2.e eVar, Exception exc, com.bumptech.glide.load.data.e eVar2, int i7) {
        this.f1257b.b(eVar, exc, eVar2, this.f1261f.f3768c.getDataSource());
    }

    @Override // D2.InterfaceC0377g
    public final void c(B2.e eVar, Object obj, com.bumptech.glide.load.data.e eVar2, int i7, B2.e eVar3) {
        this.f1257b.c(eVar, obj, eVar2, this.f1261f.f3768c.getDataSource(), eVar);
    }

    @Override // D2.h
    public final void cancel() {
        H2.p pVar = this.f1261f;
        if (pVar != null) {
            pVar.f3768c.cancel();
        }
    }
}
