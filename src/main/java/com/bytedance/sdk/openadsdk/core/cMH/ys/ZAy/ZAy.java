package com.bytedance.sdk.openadsdk.core.cMH.ys.ZAy;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.ed.JXf;
import com.bytedance.adsdk.ugeno.pc.HFI;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ZAy extends com.bytedance.adsdk.ugeno.pc.ed.ZAy {
    public ZAy(JXf jXf, String str, HFI.ZAy zAy) {
        super(jXf, str, zAy);
    }

    @Override // com.bytedance.adsdk.ugeno.pc.ed.ZAy
    public void ZAy() {
        JXf jXf;
        JXf jXfEd;
        Map<String, String> map = this.HFI;
        if (map == null || map.isEmpty()) {
            return;
        }
        String str = this.HFI.get("id");
        if (TextUtils.isEmpty(str) || (jXfEd = (jXf = this.JXf).ed(jXf)) == null) {
            return;
        }
        JXf jXfPc = jXfEd.pc(str);
        if (jXfPc instanceof com.bytedance.sdk.openadsdk.core.cMH.ed.ZAy.ZAy) {
            com.bytedance.sdk.openadsdk.core.cMH.ed.ZAy.ZAy zAy = (com.bytedance.sdk.openadsdk.core.cMH.ed.ZAy.ZAy) jXfPc;
            zAy.pc();
            zAy.ZAy(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.core.cMH.ys.ZAy.ZAy.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    ZAy.this.JXf();
                }
            });
        }
    }

    @Override // com.bytedance.adsdk.ugeno.pc.ed.ZAy
    public void ed() {
    }
}
