package com.bytedance.sdk.openadsdk.component.reward;

import android.os.SystemClock;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.utils.pOH;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class par {
    private boolean HFI;
    private long JXf;
    private final ZAy ZAy;
    private long ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private long f18444pc;
    private boolean ys;

    public interface ZAy {
        void ZAy();
    }

    public par(ZAy zAy) {
        this.ys = true;
        this.ZAy = zAy;
        int iZAy = com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("reward_callback_fallback", 0);
        if (iZAy != 0) {
            this.ys = false;
            if (iZAy == 2) {
                this.HFI = true;
            }
        }
    }

    public static void ZAy(hjQ hjq, boolean z3, final int i7) {
        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(System.currentTimeMillis(), hjq, pOH.ZAy(hjq), z3 ? "reward_callback" : "reward_fail_callback", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.component.reward.par.1
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("reason", i7);
                    jSONObject2.put("pag_json_data", jSONObject3);
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public void JXf() {
        this.ys = true;
    }

    public void ed() {
        if (this.ys) {
            return;
        }
        this.JXf = SystemClock.elapsedRealtime();
    }

    public void pc() {
        if (this.ZAy != null) {
            long jElapsedRealtime = (this.f18444pc + (this.JXf > 0 ? SystemClock.elapsedRealtime() - this.JXf : 0L)) / 1000;
            if (this.ys) {
                return;
            }
            if (this.HFI || jElapsedRealtime >= this.ed) {
                this.ZAy.ZAy();
            }
        }
    }

    public void ZAy(long j) {
        if (j <= this.ed) {
            return;
        }
        this.ed = j;
    }

    public void ZAy() {
        if (!this.ys && this.JXf > 0) {
            this.f18444pc = (SystemClock.elapsedRealtime() - this.JXf) + this.f18444pc;
            this.JXf = 0L;
        }
    }
}
