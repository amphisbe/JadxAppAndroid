package com.bytedance.sdk.openadsdk.core.cMH.ys.ed;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ZAy extends com.bytedance.adsdk.ugeno.pc.pc.JXf {
    private String par;

    public ZAy(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.pc.pc.JXf
    public boolean ZAy(Object... objArr) {
        com.bytedance.adsdk.ugeno.ed.JXf jXf;
        com.bytedance.adsdk.ugeno.ed.JXf jXfEd;
        Map<String, String> map = this.ys;
        if (map != null && map.size() > 0) {
            String str = this.ys.get("id");
            this.par = this.ys.get("state");
            if (TextUtils.isEmpty(str) || (jXfEd = (jXf = this.ed).ed(jXf)) == null) {
                return false;
            }
            com.bytedance.adsdk.ugeno.ed.JXf jXfPc = jXfEd.pc(str);
            if (jXfPc instanceof com.bytedance.sdk.openadsdk.core.cMH.ed.ZAy.ZAy) {
                ((com.bytedance.sdk.openadsdk.core.cMH.ed.ZAy.ZAy) jXfPc).ZAy(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.core.cMH.ys.ed.ZAy.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        if (!TextUtils.equals(ZAy.this.par, CampaignEx.JSON_NATIVE_VIDEO_COMPLETE) || ((com.bytedance.adsdk.ugeno.pc.pc.JXf) ZAy.this).ZAy == null) {
                            return;
                        }
                        ((com.bytedance.adsdk.ugeno.pc.pc.JXf) ZAy.this).ZAy.ZAy(((com.bytedance.adsdk.ugeno.pc.pc.JXf) ZAy.this).ed, ((com.bytedance.adsdk.ugeno.pc.pc.JXf) ZAy.this).HFI, ((com.bytedance.adsdk.ugeno.pc.pc.JXf) ZAy.this).JXf.ed());
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        super.onAnimationStart(animator);
                        if (!TextUtils.equals(ZAy.this.par, "start") || ((com.bytedance.adsdk.ugeno.pc.pc.JXf) ZAy.this).ZAy == null) {
                            return;
                        }
                        ((com.bytedance.adsdk.ugeno.pc.pc.JXf) ZAy.this).ZAy.ZAy(((com.bytedance.adsdk.ugeno.pc.pc.JXf) ZAy.this).ed, ((com.bytedance.adsdk.ugeno.pc.pc.JXf) ZAy.this).HFI, ((com.bytedance.adsdk.ugeno.pc.pc.JXf) ZAy.this).JXf.ed());
                    }
                });
            }
        }
        return false;
    }
}
