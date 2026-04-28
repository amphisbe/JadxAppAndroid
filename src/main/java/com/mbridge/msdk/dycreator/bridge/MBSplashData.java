package com.mbridge.msdk.dycreator.bridge;

import com.mbridge.msdk.dycreator.viewdata.base.a;
import com.mbridge.msdk.dycreator.wrapper.DyOption;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: loaded from: classes3.dex */
public class MBSplashData implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DyOption f24889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f24890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f24891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f24892d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f24893e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CampaignEx f24894f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f24895g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f24896h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f24897i;
    private float j;
    private int k = 0;

    public MBSplashData(DyOption dyOption) {
        this.f24889a = dyOption;
        this.f24894f = dyOption.getCampaignEx();
    }

    public String getAdClickText() {
        return this.f24891c;
    }

    public String getAppInfo() {
        return this.f24890b;
    }

    @Override // com.mbridge.msdk.dycreator.viewdata.base.a
    public CampaignEx getBindData() {
        return this.f24894f;
    }

    public int getClickType() {
        return this.k;
    }

    public String getCountDownText() {
        return this.f24892d;
    }

    public DyOption getDyOption() {
        return this.f24889a;
    }

    @Override // com.mbridge.msdk.dycreator.viewdata.base.a
    public DyOption getEffectData() {
        return this.f24889a;
    }

    public int getLogoImage() {
        return this.f24896h;
    }

    public String getLogoText() {
        return this.f24893e;
    }

    public int getNoticeImage() {
        return this.f24895g;
    }

    public float getxInScreen() {
        return this.f24897i;
    }

    public float getyInScreen() {
        return this.j;
    }

    public void setAdClickText(String str) {
        this.f24891c = str;
    }

    public void setAppInfo(String str) {
        this.f24890b = str;
    }

    public void setClickType(int i7) {
        this.k = i7;
    }

    public void setCountDownText(String str) {
        this.f24892d = str;
    }

    public void setLogoImage(int i7) {
        this.f24896h = i7;
    }

    public void setLogoText(String str) {
        this.f24893e = str;
    }

    public void setNoticeImage(int i7) {
        this.f24895g = i7;
    }

    public void setxInScreen(float f5) {
        this.f24897i = f5;
    }

    public void setyInScreen(float f5) {
        this.j = f5;
    }
}
