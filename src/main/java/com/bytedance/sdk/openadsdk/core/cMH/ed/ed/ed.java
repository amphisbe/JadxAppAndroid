package com.bytedance.sdk.openadsdk.core.cMH.ed.ed;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class ed extends com.bytedance.adsdk.ugeno.ed.ZAy<com.bytedance.adsdk.ugeno.JEb.ed.ZAy> {
    public ed(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.ed.JXf
    /* JADX INFO: renamed from: JXf, reason: merged with bridge method [inline-methods] */
    public com.bytedance.adsdk.ugeno.JEb.ed.ZAy ZAy() {
        ZAy zAy = new ZAy(this.ed);
        zAy.ZAy(this);
        return zAy;
    }

    public com.bytedance.adsdk.ugeno.JEb.ed.ZAy pc() {
        return ((ZAy) this.ys).getPlayableView();
    }
}
