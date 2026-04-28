package com.mbridge.msdk.dycreator.baseview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import com.applovin.impl.N;
import com.kuaishou.weapon.p0.t;
import com.mbridge.msdk.dycreator.baseview.inter.InterBase;
import com.mbridge.msdk.dycreator.engine.b;
import com.mbridge.msdk.dycreator.engine.c;
import com.mbridge.msdk.dycreator.utils.a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.p0;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class MBHorizontalScrollView extends HorizontalScrollView implements InterBase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, String> f24606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, Boolean> f24607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f24608c;

    /* JADX INFO: renamed from: com.mbridge.msdk.dycreator.baseview.MBHorizontalScrollView$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f24609a;

        static {
            int[] iArr = new int[c.values().length];
            f24609a = iArr;
            try {
                iArr[c.layout_width.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24609a[c.layout_height.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24609a[c.layout_gravity.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24609a[c.layout_marginLeft.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f24609a[c.layout_margin.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public MBHorizontalScrollView(Context context) {
        super(context);
        this.f24608c = "";
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getActionDes() {
        Map<String, String> map = this.f24606a;
        return (map == null || !map.containsKey("mbridgeAction")) ? "" : this.f24606a.get("mbridgeAction");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getBindDataDes() {
        Map<String, String> map = this.f24606a;
        return (map == null || !map.containsKey("mbridgeData")) ? "" : this.f24606a.get("mbridgeData");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getEffectDes() {
        Map<String, String> map = this.f24606a;
        return (map == null || !map.containsKey("mbridgeEffect")) ? "" : this.f24606a.get("mbridgeEffect");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getReportDes() {
        Map<String, String> map = this.f24606a;
        return (map == null || !map.containsKey("mbridgeReport")) ? "" : this.f24606a.get("mbridgeReport");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getStrategyDes() {
        Map<String, String> map = this.f24606a;
        return (map == null || !map.containsKey("mbridgeStrategy")) ? "" : this.f24606a.get("mbridgeStrategy");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Map<String, Boolean> map = this.f24607b;
        if (map != null && map.containsKey("mbridgeAttached") && this.f24607b.get("mbridgeAttached").booleanValue()) {
            N.g("mbridgeAttached").b(this.f24608c);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Map<String, Boolean> map = this.f24607b;
        if (map != null && map.containsKey("mbridgeDetached") && this.f24607b.get("mbridgeDetached").booleanValue()) {
            N.g("mbridgeDetached").b(this.f24608c);
        }
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public void setDynamicReport(String str, CampaignEx campaignEx) {
        this.f24607b = com.mbridge.msdk.dycreator.utils.c.a(str);
        if (campaignEx != null) {
            this.f24608c = campaignEx.getCampaignUnitId();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, 0);
        HashMap mapB = b.a().b();
        layoutParams.width = -2;
        layoutParams.height = -2;
        int attributeCount = attributeSet.getAttributeCount();
        for (int i7 = 0; i7 < attributeCount; i7++) {
            c cVar = (c) mapB.get(attributeSet.getAttributeName(i7));
            if (cVar != null) {
                int i9 = AnonymousClass1.f24609a[cVar.ordinal()];
                if (i9 == 1) {
                    String attributeValue = attributeSet.getAttributeValue(i7);
                    if (attributeValue.startsWith("f") || attributeValue.startsWith(t.f21494m)) {
                        layoutParams.width = -1;
                    } else if (attributeValue.startsWith(SRStrategy.MEDIAINFO_KEY_WIDTH)) {
                        layoutParams.width = -2;
                    } else {
                        layoutParams.width = b.a().a(attributeValue);
                    }
                } else if (i9 == 2) {
                    String attributeValue2 = attributeSet.getAttributeValue(i7);
                    if (attributeValue2.startsWith("f") || attributeValue2.startsWith(t.f21494m)) {
                        layoutParams.width = -1;
                    } else if (attributeValue2.startsWith(SRStrategy.MEDIAINFO_KEY_WIDTH)) {
                        layoutParams.width = -2;
                    } else {
                        layoutParams.height = b.a().a(attributeValue2);
                    }
                } else if (i9 == 3) {
                    layoutParams.gravity = b.a().b(attributeSet.getAttributeValue(i7));
                } else if (i9 == 4) {
                    layoutParams.leftMargin = b.a().a(attributeSet.getAttributeValue(i7));
                } else if (i9 == 5) {
                    int iA = b.a().a(attributeSet.getAttributeValue(i7));
                    layoutParams.setMargins(iA, iA, iA, iA);
                }
            }
        }
        return layoutParams;
    }

    public MBHorizontalScrollView(Context context, AttributeSet attributeSet) {
        super(context);
        this.f24608c = "";
        try {
            this.f24606a = com.mbridge.msdk.dycreator.utils.c.a(context, attributeSet);
            a.a(this, attributeSet);
            setLayoutParams(generateLayoutParams(attributeSet));
            com.mbridge.msdk.dycreator.utils.c.a(this.f24606a, this);
        } catch (Exception e2) {
            p0.b("MBHorizontalScrollView", e2.getMessage());
        }
    }

    public MBHorizontalScrollView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f24608c = "";
    }
}
