package com.bytedance.adsdk.ugeno.core.ed;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.adsdk.ugeno.core.GEA;
import com.bytedance.adsdk.ugeno.core.TH;
import com.bytedance.adsdk.ugeno.qQ.JEb;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class HFI implements JEb.ZAy {
    private com.bytedance.adsdk.ugeno.ed.JXf HFI;
    private GEA JXf;
    private boolean ZAy;
    private int ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private Context f17227pc;
    private Handler qQ = new JEb(Looper.getMainLooper(), this);
    private TH ys;

    public HFI(Context context, TH th, com.bytedance.adsdk.ugeno.ed.JXf jXf) {
        this.f17227pc = context;
        this.ys = th;
        this.HFI = jXf;
    }

    public void ZAy(GEA gea) {
        this.JXf = gea;
    }

    public void ZAy() {
        TH th = this.ys;
        if (th == null) {
            return;
        }
        JSONObject jSONObjectJXf = th.JXf();
        try {
            this.ed = Integer.parseInt(com.bytedance.adsdk.ugeno.JXf.ed.ZAy(jSONObjectJXf.optString("interval", "8000"), this.HFI.QgL()));
            this.ZAy = jSONObjectJXf.optBoolean("repeat");
            this.qQ.sendEmptyMessageDelayed(1001, this.ed);
        } catch (NumberFormatException unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.qQ.JEb.ZAy
    public void ZAy(Message message) {
        if (message.what != 1001) {
            return;
        }
        GEA gea = this.JXf;
        if (gea != null) {
            TH th = this.ys;
            com.bytedance.adsdk.ugeno.ed.JXf jXf = this.HFI;
            gea.ZAy(th, jXf, jXf);
        }
        if (this.ZAy) {
            this.qQ.sendEmptyMessageDelayed(1001, this.ed);
        } else {
            this.qQ.removeMessages(1001);
        }
    }
}
