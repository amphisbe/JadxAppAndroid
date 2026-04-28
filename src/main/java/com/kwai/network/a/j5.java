package com.kwai.network.a;

import F0.C0470q;
import android.content.Context;
import android.text.TextUtils;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.a.b0;
import com.kwai.network.a.cl;
import com.kwai.network.a.l;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class j5 implements cl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final b0 f22413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public b0.a f22414b;

    public class a implements b0.a.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ cl.g f22415a;

        public a(j5 j5Var, cl.g gVar) {
            this.f22415a = gVar;
        }
    }

    public j5(@NonNull Context context) {
        b0 b0Var = (b0) ServiceManager.get(b0.class);
        this.f22413a = b0Var;
        if (b0Var != null) {
            this.f22414b = b0Var.a(context);
        } else {
            gc.c("RiaidMediaPlayerServiceImpl", "riaid media player init failed, media service is null");
        }
    }

    @Override // com.kwai.network.a.cl
    public long e() {
        b0.a aVar = this.f22414b;
        if (aVar != null) {
            return aVar.e();
        }
        return 0L;
    }

    @Override // com.kwai.network.a.cl
    public int f() {
        b0.a aVar = this.f22414b;
        if (aVar != null) {
            return aVar.f();
        }
        return 0;
    }

    @Override // com.kwai.network.a.cl
    public long g() {
        b0.a aVar = this.f22414b;
        if (aVar != null) {
            return aVar.g();
        }
        return 0L;
    }

    @Override // com.kwai.network.a.cl
    public void release() {
        b0.a aVar = this.f22414b;
        if (aVar != null) {
            aVar.release();
        }
    }

    @Override // com.kwai.network.a.cl
    public void start() {
        b0.a aVar = this.f22414b;
        if (aVar != null) {
            aVar.start();
        }
    }

    @Override // com.kwai.network.a.cl
    public void a(float f5, float f10) {
        b0.a aVar = this.f22414b;
        if (aVar != null) {
            aVar.a(f5, f10);
        }
    }

    @Override // com.kwai.network.a.cl
    public void b() {
        b0.a aVar = this.f22414b;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // com.kwai.network.a.cl
    public int c() {
        b0.a aVar = this.f22414b;
        if (aVar != null) {
            return aVar.c();
        }
        return 0;
    }

    @Override // com.kwai.network.a.cl
    public void d() {
        b0.a aVar = this.f22414b;
        if (aVar != null) {
            aVar.d();
        }
    }

    @Override // com.kwai.network.a.cl
    public void a(long j) {
        b0.a aVar = this.f22414b;
        if (aVar != null) {
            aVar.a(j);
        }
    }

    @Override // com.kwai.network.a.cl
    public void a(@NonNull Surface surface) {
        b0.a aVar = this.f22414b;
        if (aVar != null) {
            aVar.a(surface);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(cl.e eVar, b0.a aVar) {
        eVar.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(cl.f fVar, b0.a aVar, int i7, int i9, int i10, int i11) {
        fVar.a(this, i7, i9);
    }

    @Override // com.kwai.network.a.cl
    public boolean a() {
        b0.a aVar = this.f22414b;
        if (aVar != null) {
            return aVar.a();
        }
        return false;
    }

    private /* synthetic */ void a(cl.a aVar, b0.a aVar2, int i7) {
        ((fi) aVar).getClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(cl.b bVar, b0.a aVar) {
        gi giVar = (gi) bVar;
        giVar.f22209c++;
        ti tiVar = giVar.f22207a;
        if (tiVar != null) {
            tiVar.a(4);
        }
        if (giVar.f22208b) {
            a(0L);
            start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(cl.c cVar, b0.a aVar, int i7, int i9) {
        ((hi) cVar).getClass();
        return false;
    }

    private /* synthetic */ boolean a(cl.d dVar, b0.a aVar, int i7, int i9) {
        ((ji) dVar).getClass();
        return false;
    }

    @Override // com.kwai.network.a.cl
    public void a(String str, String str2) {
        b0.a aVar = this.f22414b;
        if (aVar != null) {
            try {
                l.a aVar2 = new l.a();
                aVar2.f22554b = str;
                aVar2.f22555c = str2;
                aVar2.f22553a = !TextUtils.isEmpty(str2) ? l.b.MANIFEST : l.b.URL;
                ((ip) aVar).f22377f = new l(aVar2);
            } catch (IOException e2) {
                gc.b(e2);
                gc.c("RiaidMediaPlayerServiceImpl", "setDataSource IOException, reason " + e2);
            }
        }
    }

    @Override // com.kwai.network.a.cl
    public void a(@NonNull cl.a aVar) {
        b0.a aVar2 = this.f22414b;
        if (aVar2 != null) {
            ((ip) aVar2).f22380i = new F0.r(aVar, 23);
        }
    }

    @Override // com.kwai.network.a.cl
    public void a(@NonNull cl.b bVar) {
        b0.a aVar = this.f22414b;
        if (aVar != null) {
            ((ip) aVar).f22379h = new C0470q(19, this, bVar);
        }
    }

    @Override // com.kwai.network.a.cl
    public void a(@NonNull cl.c cVar) {
        b0.a aVar = this.f22414b;
        if (aVar != null) {
            ((ip) aVar).f22381l = new C0470q(18, this, cVar);
        }
    }

    @Override // com.kwai.network.a.cl
    public void a(@NonNull cl.d dVar) {
        b0.a aVar = this.f22414b;
        if (aVar != null) {
            ((ip) aVar).f22382m = new F0.r(dVar, 24);
        }
    }

    @Override // com.kwai.network.a.cl
    public void a(@NonNull cl.e eVar) {
        b0.a aVar = this.f22414b;
        if (aVar != null) {
            ((ip) aVar).f22378g = new C0470q(20, this, eVar);
        }
    }

    @Override // com.kwai.network.a.cl
    public void a(@NonNull cl.f fVar) {
        b0.a aVar = this.f22414b;
        if (aVar != null) {
            ((ip) aVar).k = new C0470q(17, this, fVar);
        }
    }

    @Override // com.kwai.network.a.cl
    public void a(@NonNull cl.g gVar) {
        b0.a aVar = this.f22414b;
        if (aVar != null) {
            ((ip) aVar).f22383n = new a(this, gVar);
        }
    }
}
