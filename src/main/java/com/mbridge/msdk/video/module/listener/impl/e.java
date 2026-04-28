package com.mbridge.msdk.video.module.listener.impl;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.applovin.impl.N;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.l0;
import com.mbridge.msdk.foundation.tools.p0;

/* JADX INFO: loaded from: classes3.dex */
public class e implements com.mbridge.msdk.foundation.same.image.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected ImageView f29910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CampaignEx f29911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f29912c;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f29913a;

        public a(String str) {
            this.f29913a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                com.mbridge.msdk.foundation.db.n nVarA = com.mbridge.msdk.foundation.db.n.a(com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
                if (e.this.f29911b == null) {
                    p0.a("ImageLoaderListener", "campaign is null");
                    return;
                }
                com.mbridge.msdk.foundation.entity.n nVar = new com.mbridge.msdk.foundation.entity.n();
                nVar.j("2000044");
                nVar.c(l0.s(com.mbridge.msdk.foundation.controller.c.m().d()));
                nVar.b(e.this.f29911b.getId());
                nVar.i(e.this.f29911b.getImageUrl());
                nVar.n(e.this.f29911b.getRequestId());
                nVar.o(e.this.f29911b.getRequestIdNotice());
                nVar.u(e.this.f29912c);
                nVar.m(this.f29913a);
                nVarA.a(nVar);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public e(ImageView imageView) {
        this.f29910a = imageView;
    }

    @Override // com.mbridge.msdk.foundation.same.image.c
    public void onFailedLoad(String str, String str2) {
        a aVar = new a(str);
        if (com.mbridge.msdk.foundation.controller.d.a().e()) {
            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(aVar);
        } else {
            aVar.run();
        }
        N.B("desc:", str, "ImageLoaderListener");
    }

    @Override // com.mbridge.msdk.foundation.same.image.c
    public void onSuccessLoad(Bitmap bitmap, String str) {
        try {
            if (bitmap == null) {
                p0.b("ImageLoaderListener", "bitmap=null");
            } else {
                if (this.f29910a == null || bitmap.isRecycled()) {
                    return;
                }
                this.f29910a.setImageBitmap(bitmap);
                this.f29910a.setVisibility(0);
            }
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                th.printStackTrace();
            }
        }
    }

    public e(ImageView imageView, CampaignEx campaignEx, String str) {
        this.f29910a = imageView;
        this.f29911b = campaignEx;
        this.f29912c = str;
    }
}
