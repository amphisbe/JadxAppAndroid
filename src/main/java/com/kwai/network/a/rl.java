package com.kwai.network.a;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.kwai.network.a.cl;
import com.kwai.network.a.wj;

/* JADX INFO: loaded from: classes3.dex */
public class rl extends sl implements bi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public wj.a f23208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final mi f23209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final hi f23210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ji f23211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final gi f23212e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final fi f23213f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ki f23214g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final li f23215h;

    public rl(Context context) {
        super(context);
        this.f23209b = new mi(this);
        this.f23210c = new hi();
        this.f23211d = new ji();
        this.f23212e = new gi();
        this.f23213f = new fi();
        this.f23214g = new ki();
        this.f23215h = new li();
    }

    public int getLoopingCount() {
        return this.f23212e.f22209c;
    }

    @Override // com.kwai.network.a.sl, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cl clVar = this.f23209b.f22736b;
        if (clVar != null) {
            clVar.release();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i7, int i9) {
        mi miVar = this.f23209b;
        wj.a aVar = this.f23208a;
        String str = aVar.j;
        String str2 = aVar.k;
        cl clVar = miVar.f22736b;
        if (clVar != null) {
            clVar.a(str, str2);
        }
        mi miVar2 = this.f23209b;
        ji jiVar = this.f23211d;
        cl clVar2 = miVar2.f22736b;
        if (clVar2 != null) {
            clVar2.a((cl.d) jiVar);
        }
        mi miVar3 = this.f23209b;
        hi hiVar = this.f23210c;
        cl clVar3 = miVar3.f22736b;
        if (clVar3 != null) {
            clVar3.a(hiVar);
        }
        mi miVar4 = this.f23209b;
        ki kiVar = this.f23214g;
        cl clVar4 = miVar4.f22736b;
        if (clVar4 != null) {
            clVar4.a(kiVar);
        }
        mi miVar5 = this.f23209b;
        li liVar = this.f23215h;
        cl clVar5 = miVar5.f22736b;
        if (clVar5 != null) {
            clVar5.a(liVar);
        }
        mi miVar6 = this.f23209b;
        gi giVar = this.f23212e;
        cl clVar6 = miVar6.f22736b;
        if (clVar6 != null) {
            clVar6.a(giVar);
        }
        mi miVar7 = this.f23209b;
        fi fiVar = this.f23213f;
        cl clVar7 = miVar7.f22736b;
        if (clVar7 != null) {
            clVar7.a(fiVar);
        }
        mi miVar8 = this.f23209b;
        ji jiVar2 = this.f23211d;
        cl clVar8 = miVar8.f22736b;
        if (clVar8 != null) {
            clVar8.a((cl.g) jiVar2);
        }
        this.f23209b.a(new Surface(surfaceTexture));
        mi miVar9 = this.f23209b;
        miVar9.getClass();
        try {
            cl clVar9 = miVar9.f22736b;
            if (clVar9 != null) {
                clVar9.d();
            }
        } catch (IllegalStateException e2) {
            e2.printStackTrace();
            u8.a(miVar9.f22738d, "media prepareAsync failed", e2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        this.f23209b.a(new Surface(surfaceTexture));
    }

    public void setAutoPlay(boolean z3) {
        this.f23214g.f22534b = z3;
    }

    public void setDispatchEventService(@Nullable ti tiVar) {
        this.f23212e.f22207a = tiVar;
        this.f23211d.f22449a = tiVar;
        this.f23209b.f22737c = tiVar;
    }

    public void setLogService(@Nullable bl blVar) {
        this.f23209b.f22738d = blVar;
    }
}
