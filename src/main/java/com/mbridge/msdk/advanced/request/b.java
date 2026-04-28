package com.mbridge.msdk.advanced.request;

import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.tracker.network.g;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b extends d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f24361d;

    public b(int i7) {
        this.f24361d = i7;
    }

    public abstract void a(CampaignUnit campaignUnit, int i7);

    @Override // com.mbridge.msdk.advanced.request.d
    public void a(List<Frame> list) {
    }

    public abstract void b(int i7, String str);

    @Override // com.mbridge.msdk.advanced.request.d
    public void a(List<g> list, CampaignUnit campaignUnit) {
        a(campaignUnit, this.f24361d);
    }

    @Override // com.mbridge.msdk.advanced.request.d
    public void a(int i7, String str) {
        b(i7, str);
    }
}
