package com.mbridge.msdk.mbbanner.common.listener;

import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: loaded from: classes3.dex */
public interface a {
    void a(CampaignEx campaignEx);

    void a(boolean z3);

    void a(boolean z3, String str);

    void close();

    void readyStatus(int i7);

    void toggleCloseBtn(int i7);

    void triggerCloseBtn(String str);
}
