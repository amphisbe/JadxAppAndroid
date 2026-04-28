package com.mbridge.msdk.video.module.listener.impl;

import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: loaded from: classes3.dex */
public class h extends k {
    public h(CampaignEx campaignEx, com.mbridge.msdk.videocommon.download.a aVar, com.mbridge.msdk.videocommon.entity.c cVar, String str, String str2, com.mbridge.msdk.video.module.listener.a aVar2, int i7, boolean z3) {
        super(campaignEx, aVar, cVar, str, str2, aVar2, i7, z3);
    }

    @Override // com.mbridge.msdk.video.module.listener.impl.k, com.mbridge.msdk.video.module.listener.impl.f, com.mbridge.msdk.video.module.listener.a
    public void a(int i7, Object obj) {
        if (i7 == 100) {
            j();
            h();
            i();
            b(2);
        } else if (i7 == 109) {
            a(2);
        } else if (i7 == 122) {
            g();
        } else if (i7 != 129) {
            String str = "";
            if (i7 == 118) {
                if (obj != null && (obj instanceof String)) {
                    str = (String) obj;
                }
                a(3, str);
            } else if (i7 == 119) {
                if (obj != null && (obj instanceof String)) {
                    str = (String) obj;
                }
                a(4, str);
            }
        } else {
            CampaignEx campaignEx = this.f29919b;
            if (campaignEx != null && campaignEx.getPlayable_ads_without_video() == 2) {
                j();
                h();
                i();
                b(1);
            }
        }
        super.a(i7, obj);
    }
}
