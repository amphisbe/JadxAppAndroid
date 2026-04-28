package f2;

import A0.o;
import Za.J;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import d4.C3303a;
import dc.A;
import dc.n;
import h2.C3587a;
import h2.C3594h;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ob.M;
import r6.C4350b;
import vb.C4545e;
import vb.ExecutorC4544d;

/* JADX INFO: renamed from: f2.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3430d extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f31745e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Y1.h f31746f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3430d(Y1.h hVar, int i7) {
        super(0);
        this.f31745e = i7;
        this.f31746f = hVar;
    }

    @Override // W9.a
    public final Object invoke() {
        C3303a c3303a;
        n2.h j;
        int i7;
        int largeMemoryClass;
        C3594h c3594hA;
        switch (this.f31745e) {
            case 0:
                Context context = (Context) this.f31746f.f8618b;
                n2.a aVar = new n2.a(context);
                n2.i oVar = aVar.f34876d ? new o(14) : new C4350b();
                if (aVar.f34875c) {
                    double d9 = aVar.f34874b;
                    if (d9 > 0.0d) {
                        Bitmap.Config[] configArr = u2.g.f37762a;
                        try {
                            Object systemService = C.h.getSystemService(context, ActivityManager.class);
                            Intrinsics.checkNotNull(systemService);
                            ActivityManager activityManager = (ActivityManager) systemService;
                            largeMemoryClass = (context.getApplicationInfo().flags & 1048576) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass();
                        } catch (Exception unused) {
                            largeMemoryClass = 256;
                        }
                        double d10 = d9 * ((double) largeMemoryClass);
                        double d11 = 1024;
                        i7 = (int) (d10 * d11 * d11);
                    } else {
                        i7 = 0;
                    }
                    if (i7 > 0) {
                        j = new J(i7, oVar);
                        return new n2.d(j, oVar);
                    }
                    c3303a = new C3303a(oVar, 16);
                    break;
                } else {
                    c3303a = new C3303a(oVar, 16);
                }
                j = c3303a;
                return new n2.d(j, oVar);
            default:
                u2.k kVar = u2.k.f37775a;
                Context context2 = (Context) this.f31746f.f8618b;
                synchronized (kVar) {
                    try {
                        c3594hA = u2.k.f37776b;
                        if (c3594hA == null) {
                            C3587a c3587a = new C3587a();
                            c3587a.f32583b = n.f31240a;
                            c3587a.f32584c = 0.02d;
                            c3587a.f32585d = 10485760L;
                            c3587a.f32586e = 262144000L;
                            C4545e c4545e = M.f35587a;
                            c3587a.f32587f = ExecutorC4544d.f38378a;
                            Bitmap.Config[] configArr2 = u2.g.f37762a;
                            File cacheDir = context2.getCacheDir();
                            if (cacheDir == null) {
                                throw new IllegalStateException("cacheDir == null");
                            }
                            cacheDir.mkdirs();
                            File fileF = U9.j.F(cacheDir, "image_cache");
                            String str = A.f31173b;
                            c3587a.f32582a = B8.c.n(fileF);
                            c3594hA = c3587a.a();
                            u2.k.f37776b = c3594hA;
                        }
                    } finally {
                    }
                }
                return c3594hA;
        }
    }
}
