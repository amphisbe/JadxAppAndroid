package com.mbridge.msdk.reward.adapter;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CopyOnWriteArrayList<CampaignEx> f27225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CampaignEx f27226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f27227c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f27228d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f27229e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f27230f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f27231g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f27232h = 0;

    public void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
        this.f27225a = copyOnWriteArrayList;
    }

    public CopyOnWriteArrayList<CampaignEx> b() {
        return this.f27225a;
    }

    public int c() {
        return this.f27231g;
    }

    public int d() {
        return this.f27230f;
    }

    public boolean e() {
        return this.f27227c;
    }

    public void a(boolean z3) {
        this.f27227c = z3;
    }

    public void a(CampaignEx campaignEx) {
        if (campaignEx != null) {
            this.f27226b = campaignEx;
            this.f27228d = campaignEx.getSecondRequestIndex();
            this.f27229e = campaignEx.getSecondShowIndex();
            this.f27230f = campaignEx.getFilterCallBackState();
            this.f27232h = campaignEx.getFilterAdsShowCallState();
            this.f27231g = campaignEx.getFilterAdsVideoCallState();
        }
    }

    public boolean a() {
        return this.f27228d == 1 && this.f27227c;
    }
}
