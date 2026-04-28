package O2;

import B2.l;
import D2.m;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.bumptech.glide.j;
import com.bumptech.glide.k;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A2.d f6083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f6084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f6085c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f6086d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final E2.a f6087e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6088f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6089g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j f6090h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public d f6091i;
    public boolean j;
    public d k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Bitmap f6092l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public d f6093m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f6094n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f6095o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f6096p;

    public g(com.bumptech.glide.b bVar, A2.d dVar, int i7, int i9, Bitmap bitmap) {
        J2.c cVar = J2.c.f4331b;
        E2.a aVar = bVar.f16563a;
        com.bumptech.glide.f fVar = bVar.f16565c;
        Context baseContext = fVar.getBaseContext();
        X2.g.c(baseContext, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        k kVarB = com.bumptech.glide.b.b(baseContext).f16568f.b(baseContext);
        Context baseContext2 = fVar.getBaseContext();
        X2.g.c(baseContext2, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        k kVarB2 = com.bumptech.glide.b.b(baseContext2).f16568f.b(baseContext2);
        kVarB2.getClass();
        j jVarS = new j(kVarB2.f16602a, kVarB2, Bitmap.class, kVarB2.f16603b).a(k.k).a(((T2.e) ((T2.e) ((T2.e) new T2.e().d(m.f1332b)).q()).n()).h(i7, i9));
        this.f6085c = new ArrayList();
        this.f6086d = kVarB;
        Handler handler = new Handler(Looper.getMainLooper(), new f(this, 0));
        this.f6087e = aVar;
        this.f6084b = handler;
        this.f6090h = jVarS;
        this.f6083a = dVar;
        c(cVar, bitmap);
    }

    public final void a() {
        int i7;
        if (!this.f6088f || this.f6089g) {
            return;
        }
        d dVar = this.f6093m;
        if (dVar != null) {
            this.f6093m = null;
            b(dVar);
            return;
        }
        this.f6089g = true;
        A2.d dVar2 = this.f6083a;
        A2.b bVar = dVar2.f126l;
        int i9 = bVar.f106c;
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) ((i9 <= 0 || (i7 = dVar2.k) < 0) ? 0 : (i7 < 0 || i7 >= i9) ? -1 : ((A2.a) bVar.f108e.get(i7)).f103i));
        int i10 = (dVar2.k + 1) % dVar2.f126l.f106c;
        dVar2.k = i10;
        this.k = new d(this.f6084b, i10, jUptimeMillis);
        j jVarW = this.f6090h.a((T2.e) new T2.e().m(new W2.b(Double.valueOf(Math.random())))).w(dVar2);
        jVarW.v(this.k, jVarW);
    }

    public final void b(d dVar) {
        this.f6089g = false;
        boolean z3 = this.j;
        Handler handler = this.f6084b;
        if (z3) {
            handler.obtainMessage(2, dVar).sendToTarget();
            return;
        }
        if (!this.f6088f) {
            this.f6093m = dVar;
            return;
        }
        if (dVar.f6080g != null) {
            Bitmap bitmap = this.f6092l;
            if (bitmap != null) {
                this.f6087e.c(bitmap);
                this.f6092l = null;
            }
            d dVar2 = this.f6091i;
            this.f6091i = dVar;
            ArrayList arrayList = this.f6085c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                b bVar = (b) ((e) arrayList.get(size));
                Object callback = bVar.getCallback();
                while (callback instanceof Drawable) {
                    callback = ((Drawable) callback).getCallback();
                }
                if (callback == null) {
                    bVar.stop();
                    bVar.invalidateSelf();
                } else {
                    bVar.invalidateSelf();
                    d dVar3 = ((g) bVar.f6064a.f5245b).f6091i;
                    if ((dVar3 != null ? dVar3.f6078e : -1) == r5.f6083a.f126l.f106c - 1) {
                        bVar.f6069f++;
                    }
                    int i7 = bVar.f6070g;
                    if (i7 != -1 && bVar.f6069f >= i7) {
                        bVar.stop();
                    }
                }
            }
            if (dVar2 != null) {
                handler.obtainMessage(2, dVar2).sendToTarget();
            }
        }
        a();
    }

    public final void c(l lVar, Bitmap bitmap) {
        X2.g.c(lVar, "Argument must not be null");
        X2.g.c(bitmap, "Argument must not be null");
        this.f6092l = bitmap;
        this.f6090h = this.f6090h.a(new T2.e().o(lVar, true));
        this.f6094n = X2.m.c(bitmap);
        this.f6095o = bitmap.getWidth();
        this.f6096p = bitmap.getHeight();
    }
}
