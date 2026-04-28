package com.kwai.network.a;

import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.cl;

/* JADX INFO: loaded from: classes3.dex */
public class mi implements cl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final rl f22735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public cl f22736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public ti f22737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public bl f22738d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f22739e = false;

    public mi(@NonNull rl rlVar) {
        this.f22735a = rlVar;
    }

    @Override // com.kwai.network.a.cl
    public void a(float f5, float f10) {
        try {
            cl clVar = this.f22736b;
            if (clVar != null) {
                clVar.a(f5, f10);
            }
        } catch (IllegalStateException e2) {
            e2.printStackTrace();
            u8.a(this.f22738d, "media setVolume failed", e2);
        }
    }

    @Override // com.kwai.network.a.cl
    public void b() {
        cl clVar;
        try {
            this.f22739e = true;
            if (this.f22735a.f23214g.f22533a && (clVar = this.f22736b) != null && clVar.a()) {
                this.f22736b.b();
                ti tiVar = this.f22737c;
                if (tiVar != null) {
                    tiVar.a(5);
                }
            }
        } catch (IllegalStateException e2) {
            e2.printStackTrace();
            u8.a(this.f22738d, "media pause failed", e2);
        }
    }

    @Override // com.kwai.network.a.cl
    public int c() {
        try {
            cl clVar = this.f22736b;
            if (clVar != null) {
                return clVar.c();
            }
            return 0;
        } catch (IllegalStateException e2) {
            e2.printStackTrace();
            u8.a(this.f22738d, "media getVideoHeight failed", e2);
            return 0;
        }
    }

    @Override // com.kwai.network.a.cl
    public void d() {
        try {
            cl clVar = this.f22736b;
            if (clVar != null) {
                clVar.d();
            }
        } catch (IllegalStateException e2) {
            e2.printStackTrace();
            u8.a(this.f22738d, "media prepareAsync failed", e2);
        }
    }

    @Override // com.kwai.network.a.cl
    public long e() {
        try {
            cl clVar = this.f22736b;
            if (clVar != null) {
                return clVar.e();
            }
            return 0L;
        } catch (IllegalStateException e2) {
            e2.printStackTrace();
            u8.a(this.f22738d, "media getDuration failed", e2);
            return 0L;
        }
    }

    @Override // com.kwai.network.a.cl
    public int f() {
        try {
            cl clVar = this.f22736b;
            if (clVar != null) {
                return clVar.f();
            }
            return 0;
        } catch (IllegalStateException e2) {
            e2.printStackTrace();
            u8.a(this.f22738d, "media getVideoWidth failed", e2);
            return 0;
        }
    }

    @Override // com.kwai.network.a.cl
    public long g() {
        try {
            cl clVar = this.f22736b;
            if (clVar != null) {
                return clVar.g();
            }
            return 0L;
        } catch (IllegalStateException e2) {
            e2.printStackTrace();
            u8.a(this.f22738d, "media getCurrentPosition failed", e2);
            return 0L;
        }
    }

    @Override // com.kwai.network.a.cl
    public void release() {
        cl clVar = this.f22736b;
        if (clVar != null) {
            clVar.release();
        }
    }

    @Override // com.kwai.network.a.cl
    public void start() {
        cl clVar;
        try {
            this.f22735a.setAutoPlay(true);
            if (!this.f22735a.f23214g.f22533a || (clVar = this.f22736b) == null || clVar.a()) {
                return;
            }
            this.f22736b.start();
            ti tiVar = this.f22737c;
            if (tiVar != null) {
                tiVar.a(this.f22739e ? 7 : 6);
            }
        } catch (IllegalStateException e2) {
            e2.printStackTrace();
            u8.a(this.f22738d, "media start failed", e2);
        }
    }

    @Override // com.kwai.network.a.cl
    public void a(@NonNull Surface surface) {
        try {
            cl clVar = this.f22736b;
            if (clVar != null) {
                clVar.a(surface);
            }
        } catch (IllegalStateException e2) {
            e2.printStackTrace();
            u8.a(this.f22738d, "media setSurface failed", e2);
        }
    }

    public void a(@Nullable bl blVar) {
        this.f22738d = blVar;
    }

    @Override // com.kwai.network.a.cl
    public void a(@NonNull cl.a aVar) {
        cl clVar = this.f22736b;
        if (clVar != null) {
            clVar.a(aVar);
        }
    }

    @Override // com.kwai.network.a.cl
    public void a(@NonNull cl.b bVar) {
        cl clVar = this.f22736b;
        if (clVar != null) {
            clVar.a(bVar);
        }
    }

    @Override // com.kwai.network.a.cl
    public void a(@NonNull cl.c cVar) {
        cl clVar = this.f22736b;
        if (clVar != null) {
            clVar.a(cVar);
        }
    }

    @Override // com.kwai.network.a.cl
    public void a(@NonNull cl.d dVar) {
        cl clVar = this.f22736b;
        if (clVar != null) {
            clVar.a(dVar);
        }
    }

    @Override // com.kwai.network.a.cl
    public void a(@NonNull cl.e eVar) {
        cl clVar = this.f22736b;
        if (clVar != null) {
            clVar.a(eVar);
        }
    }

    @Override // com.kwai.network.a.cl
    public void a(@NonNull cl.f fVar) {
        cl clVar = this.f22736b;
        if (clVar != null) {
            clVar.a(fVar);
        }
    }

    @Override // com.kwai.network.a.cl
    public void a(@NonNull cl.g gVar) {
        cl clVar = this.f22736b;
        if (clVar != null) {
            clVar.a(gVar);
        }
    }

    public void a(@Nullable cl clVar) {
        this.f22736b = clVar;
    }

    public void a(@Nullable ti tiVar) {
        this.f22737c = tiVar;
    }

    @Override // com.kwai.network.a.cl
    public void a(String str, String str2) {
        cl clVar = this.f22736b;
        if (clVar != null) {
            clVar.a(str, str2);
        }
    }

    @Override // com.kwai.network.a.cl
    public boolean a() {
        try {
            cl clVar = this.f22736b;
            if (clVar != null) {
                return clVar.a();
            }
            return false;
        } catch (IllegalStateException e2) {
            e2.printStackTrace();
            u8.a(this.f22738d, "media isPlaying failed", e2);
            return false;
        }
    }

    @Override // com.kwai.network.a.cl
    public void a(long j) {
        cl clVar;
        try {
            if (!this.f22735a.f23214g.f22533a || (clVar = this.f22736b) == null) {
                return;
            }
            clVar.a(j);
        } catch (IllegalStateException e2) {
            e2.printStackTrace();
            u8.a(this.f22738d, "media seekTo failed", e2);
        }
    }
}
