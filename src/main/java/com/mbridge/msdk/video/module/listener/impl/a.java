package com.mbridge.msdk.video.module.listener.impl;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.p0;

/* JADX INFO: loaded from: classes3.dex */
public class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f29905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CampaignEx f29906b;

    public a(Activity activity, CampaignEx campaignEx) {
        this.f29905a = activity;
        this.f29906b = campaignEx;
    }

    @Override // com.mbridge.msdk.video.module.listener.impl.f, com.mbridge.msdk.video.module.listener.a
    public void a(int i7, Object obj) {
        super.a(i7, obj);
        if (i7 != 106 || this.f29905a == null || this.f29906b == null) {
            return;
        }
        try {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            String strA = com.mbridge.msdk.click.c.a(this.f29906b.getClickURL(), "-999", "-999");
            if (!TextUtils.isEmpty(strA)) {
                intent.setData(Uri.parse(strA));
                this.f29905a.startActivity(intent);
            }
        } catch (Throwable th) {
            p0.b("NotifyListener", th.getMessage(), th);
        }
        this.f29905a.finish();
    }
}
