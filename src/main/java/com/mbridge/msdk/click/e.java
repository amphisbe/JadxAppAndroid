package com.mbridge.msdk.click;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.click.entity.JumpLoaderResult;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: loaded from: classes3.dex */
public class e extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f24457e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.mbridge.msdk.foundation.same.task.b f24460h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private p f24461i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    JumpLoaderResult f24454b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f24455c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f24456d = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private g f24458f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f24459g = true;
    private Handler j = new Handler(Looper.getMainLooper());

    public e(Context context) {
        this.f24460h = new com.mbridge.msdk.foundation.same.task.b(context);
        this.f24461i = new p(context);
    }

    public void a(String str, CampaignEx campaignEx, g gVar, String str2, boolean z3, boolean z7, int i7) {
        String id;
        this.f24456d = str2;
        this.f24458f = gVar;
        this.f24454b = null;
        this.f24457e = i7;
        if (campaignEx != null) {
            z = "5".equals(campaignEx.getClick_mode()) || "6".equals(campaignEx.getClick_mode());
            id = campaignEx.getId();
        } else {
            id = "";
        }
        this.f24461i.a(str2, gVar, z, id, str, campaignEx, z3, z7, i7);
    }

    public void a(String str, CampaignEx campaignEx, g gVar) {
        this.f24456d = new String(campaignEx.getClickURL());
        this.f24458f = gVar;
        this.f24454b = null;
        this.f24461i.a(campaignEx.getClickURL(), gVar, "5".equals(campaignEx.getClick_mode()) || "6".equals(campaignEx.getClick_mode()), campaignEx.getId(), str, campaignEx, true, false, com.mbridge.msdk.click.retry.a.f24564p);
    }

    public void a() {
        this.f24459g = false;
    }
}
