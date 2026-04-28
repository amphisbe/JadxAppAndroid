package com.mbridge.msdk.advanced.middle;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.j;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.NativeAdvancedAdListener;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private NativeAdvancedAdListener f24320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f24321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MBridgeIds f24322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f24323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f24324e;

    public b(c cVar, MBridgeIds mBridgeIds) {
        this.f24321b = cVar;
        this.f24322c = mBridgeIds;
        this.f24323d = mBridgeIds.getUnitId();
    }

    public void a(NativeAdvancedAdListener nativeAdvancedAdListener) {
        this.f24320a = nativeAdvancedAdListener;
    }

    public void a(String str) {
        this.f24324e = str;
    }

    public void a(CampaignEx campaignEx, int i7) {
        c cVar;
        p0.b("NativeAdvancedLoadManager", "onLoadSuccessed: " + i7);
        c cVar2 = this.f24321b;
        if (cVar2 == null || !cVar2.g() || campaignEx == null) {
            return;
        }
        NativeAdvancedAdListener nativeAdvancedAdListener = this.f24320a;
        if (nativeAdvancedAdListener != null && this.f24321b != null) {
            nativeAdvancedAdListener.onLoadSuccessed(this.f24322c);
        }
        this.f24321b.a(false);
        ArrayList arrayList = new ArrayList();
        arrayList.add(campaignEx);
        j.a(com.mbridge.msdk.foundation.controller.c.m().d(), arrayList, this.f24323d, campaignEx.isBidCampaign());
        if (i7 != 2 || (cVar = this.f24321b) == null) {
            return;
        }
        cVar.a(campaignEx, true);
    }

    public void a(com.mbridge.msdk.foundation.error.b bVar, int i7) {
        c cVar = this.f24321b;
        if (cVar == null || !cVar.g()) {
            return;
        }
        String str = "";
        if (bVar != null) {
            String strG = bVar.g();
            if (!TextUtils.isEmpty(strG)) {
                str = strG;
            }
        }
        NativeAdvancedAdListener nativeAdvancedAdListener = this.f24320a;
        if (nativeAdvancedAdListener != null) {
            nativeAdvancedAdListener.onLoadFailed(this.f24322c, str);
        }
        this.f24321b.a(false);
        j.a(com.mbridge.msdk.foundation.controller.c.m().d(), str, this.f24323d, !TextUtils.isEmpty(this.f24324e), bVar != null ? bVar.a() : null);
    }
}
