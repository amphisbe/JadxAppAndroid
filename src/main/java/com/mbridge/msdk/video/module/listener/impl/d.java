package com.mbridge.msdk.video.module.listener.impl;

import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes3.dex */
public class d extends k {
    public d(CampaignEx campaignEx, com.mbridge.msdk.videocommon.download.a aVar, com.mbridge.msdk.videocommon.entity.c cVar, String str, String str2, com.mbridge.msdk.video.module.listener.a aVar2, int i7, boolean z3) {
        super(campaignEx, aVar, cVar, str, str2, aVar2, i7, z3);
    }

    @Override // com.mbridge.msdk.video.module.listener.impl.k, com.mbridge.msdk.video.module.listener.impl.f, com.mbridge.msdk.video.module.listener.a
    public void a(int i7, Object obj) {
        super.a(i7, obj);
        if (this.f29918a) {
            try {
                CampaignEx campaignEx = this.f29919b;
                if (campaignEx != null && campaignEx.getDynamicTempCode() == 5) {
                    a(obj.toString());
                }
            } catch (Exception unused) {
            }
            if (i7 != 105 && i7 != 106 && i7 != 113) {
                if (i7 == 122) {
                    g();
                    return;
                }
                switch (i7) {
                    case 109:
                        a(2);
                        b(2);
                        break;
                    case 110:
                        a(1);
                        b(1);
                        break;
                    case 111:
                        b(1);
                        break;
                }
            }
            com.mbridge.msdk.video.module.report.b.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.f29919b);
            if (i7 != 105) {
                String noticeUrl = this.f29919b.getNoticeUrl();
                if (!TextUtils.isEmpty(noticeUrl)) {
                    if (noticeUrl.contains(com.mbridge.msdk.foundation.same.a.f25485m)) {
                        noticeUrl = noticeUrl.replace(Z1.a.m(new StringBuilder(), com.mbridge.msdk.foundation.same.a.f25485m, "=", Uri.parse(noticeUrl).getQueryParameter(com.mbridge.msdk.foundation.same.a.f25485m)), com.mbridge.msdk.foundation.same.a.f25485m + "=2");
                    } else {
                        noticeUrl = com.mbridge.msdk.video.bt.component.e.i(AbstractC4428f.c(noticeUrl, "&"), com.mbridge.msdk.foundation.same.a.f25485m, "=2");
                    }
                }
                com.mbridge.msdk.click.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.f29919b, this.f29924g, noticeUrl, true, false, com.mbridge.msdk.click.retry.a.f24563o);
            }
        }
    }
}
