package com.bytedance.adsdk.ugeno.core.ed;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.core.GEA;
import com.bytedance.adsdk.ugeno.core.TH;
import com.bytedance.adsdk.ugeno.core.cMH;
import com.bytedance.adsdk.ugeno.qQ.JEb;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ed implements JEb.ZAy {
    private Handler HFI = new JEb(Looper.getMainLooper(), this);
    private Context JXf;
    private int ZAy;
    private GEA ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private TH f17229pc;
    private com.bytedance.adsdk.ugeno.ed.JXf ys;

    public ed(Context context, TH th, com.bytedance.adsdk.ugeno.ed.JXf jXf) {
        this.JXf = context;
        this.f17229pc = th;
        this.ys = jXf;
    }

    public void ZAy(GEA gea) {
        this.ed = gea;
    }

    public void ZAy() {
        TH th = this.f17229pc;
        if (th == null) {
            return;
        }
        try {
            int i7 = Integer.parseInt(com.bytedance.adsdk.ugeno.JXf.ed.ZAy(th.JXf().optString("delay"), this.ys.QgL()));
            this.ZAy = i7;
            this.HFI.sendEmptyMessageDelayed(1001, i7);
        } catch (NumberFormatException unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.qQ.JEb.ZAy
    public void ZAy(Message message) {
        if (message.what != 1001) {
            return;
        }
        JSONObject jSONObjectJXf = this.f17229pc.JXf();
        if (TextUtils.equals(jSONObjectJXf.optString("type"), "onAnimation")) {
            String strOptString = jSONObjectJXf.optString("nodeId");
            com.bytedance.adsdk.ugeno.ed.JXf jXf = this.ys;
            com.bytedance.adsdk.ugeno.ed.JXf jXfPc = jXf.ed(jXf).pc(strOptString);
            new cMH(jXfPc.par(), com.bytedance.adsdk.ugeno.core.ZAy.ZAy(jSONObjectJXf.optJSONObject("animatorSet"), jXfPc)).ZAy();
        } else {
            GEA gea = this.ed;
            if (gea != null) {
                TH th = this.f17229pc;
                com.bytedance.adsdk.ugeno.ed.JXf jXf2 = this.ys;
                gea.ZAy(th, jXf2, jXf2);
            }
        }
        this.HFI.removeMessages(1001);
    }
}
