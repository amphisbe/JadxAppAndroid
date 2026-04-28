package com.mbridge.msdk.dycreator.baseview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.Button;
import com.applovin.impl.N;
import com.mbridge.msdk.dycreator.baseview.inter.InterBase;
import com.mbridge.msdk.dycreator.utils.a;
import com.mbridge.msdk.dycreator.utils.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class MBButton extends Button implements InterBase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, String> f24589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, Boolean> f24590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f24591c;

    public MBButton(Context context) {
        super(context);
        this.f24591c = "";
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getActionDes() {
        Map<String, String> map = this.f24589a;
        return (map == null || !map.containsKey("mbridgeAction")) ? "" : this.f24589a.get("mbridgeAction");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getBindDataDes() {
        Map<String, String> map = this.f24589a;
        return (map == null || !map.containsKey("mbridgeData")) ? "" : this.f24589a.get("mbridgeData");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getEffectDes() {
        Map<String, String> map = this.f24589a;
        return (map == null || !map.containsKey("mbridgeEffect")) ? "" : this.f24589a.get("mbridgeEffect");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getReportDes() {
        Map<String, String> map = this.f24589a;
        return (map == null || !map.containsKey("mbridgeReport")) ? "" : this.f24589a.get("mbridgeReport");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getStrategyDes() {
        Map<String, String> map = this.f24589a;
        return (map == null || !map.containsKey("mbridgeStrategy")) ? "" : this.f24589a.get("mbridgeStrategy");
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Map<String, Boolean> map = this.f24590b;
        if (map != null && map.containsKey("mbridgeAttached") && this.f24590b.get("mbridgeAttached").booleanValue()) {
            N.g("mbridgeAttached").b(this.f24591c);
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Map<String, Boolean> map = this.f24590b;
        if (map != null && map.containsKey("mbridgeDetached") && this.f24590b.get("mbridgeDetached").booleanValue()) {
            N.g("mbridgeDetached").b(this.f24591c);
        }
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public void setDynamicReport(String str, CampaignEx campaignEx) {
        this.f24590b = c.a(str);
        if (campaignEx != null) {
            this.f24591c = campaignEx.getCampaignUnitId();
        }
    }

    public MBButton(Context context, AttributeSet attributeSet) {
        super(context);
        this.f24591c = "";
        this.f24589a = c.a(context, attributeSet);
        a.a(this, attributeSet);
        c.a(this.f24589a, this);
    }

    public MBButton(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f24591c = "";
    }
}
