package com.mbridge.msdk.mbnative.controller;

import android.content.Context;
import android.os.Handler;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.setting.l;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Handler f26508a;

    public abstract void a(int i7, long j, int i9, l lVar, String str, String str2, com.mbridge.msdk.preload.listenter.a aVar, boolean z3);

    public void a(Context context, CampaignEx campaignEx) {
    }

    public void a(CampaignUnit campaignUnit) {
    }

    public void a(com.mbridge.msdk.foundation.same.net.wrapper.e eVar, int i7) {
    }

    public synchronized void a(int i7, long j, int i9, l lVar, String str, String str2, boolean z3, com.mbridge.msdk.preload.listenter.a aVar) {
        try {
            a(i7, j, i9, lVar, str, str2, aVar, z3);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
