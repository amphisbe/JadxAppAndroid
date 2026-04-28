package com.bytedance.sdk.openadsdk.core.cMH.JEb;

import android.content.Context;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.adsdk.ugeno.core.GEA;
import com.bytedance.adsdk.ugeno.core.NJ;
import com.bytedance.adsdk.ugeno.core.QgL;
import com.bytedance.adsdk.ugeno.core.TH;
import com.bytedance.adsdk.ugeno.core.par;
import com.bytedance.adsdk.ugeno.ed.JXf;
import com.bytedance.adsdk.ugeno.pc.HFI;
import com.bytedance.sdk.openadsdk.core.cMH.qQ.pc;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ZAy implements GEA, NJ {
    private JXf JXf;
    private Context ZAy;
    private QgL ed;

    public ZAy(Context context) {
        this.ZAy = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, pc pcVar) {
        this.ed = new QgL(this.ZAy);
        ZAy();
        this.ed.ZAy((GEA) this);
        this.ed.ZAy((NJ) this);
        if (jSONObject == null || jSONObject2 == null) {
            if (pcVar != null) {
                pcVar.ZAy(133, "template or data is null");
                return;
            }
            return;
        }
        try {
            JXf<View> jXfZAy = this.ed.ZAy(jSONObject, jSONObject2, jSONObject3);
            this.JXf = jXfZAy;
            if (jXfZAy != null) {
                pcVar.ZAy(jXfZAy);
            } else if (pcVar != null) {
                pcVar.ZAy(AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS, "ugen render fail");
            }
        } catch (NoClassDefFoundError unused) {
            if (pcVar != null) {
                pcVar.ZAy(138, "ugen render yoga error");
            }
        } catch (UnsatisfiedLinkError unused2) {
            if (pcVar != null) {
                pcVar.ZAy(139, "ugen render yoga error");
            }
        } catch (Throwable unused3) {
            if (pcVar != null) {
                pcVar.ZAy(138, "ugen render error");
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.GEA
    public void ZAy(TH th, GEA.ed edVar, GEA.ZAy zAy) {
    }

    @Override // com.bytedance.adsdk.ugeno.core.NJ
    public void ZAy(JXf jXf, MotionEvent motionEvent) {
    }

    @Override // com.bytedance.adsdk.ugeno.core.GEA
    public void ZAy(JXf jXf, String str, HFI.ZAy zAy) {
    }

    public void ZAy(final JSONObject jSONObject, final JSONObject jSONObject2, final JSONObject jSONObject3, final pc pcVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            ed(jSONObject, jSONObject2, jSONObject3, pcVar);
        } else {
            Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.cMH.JEb.ZAy.1
                @Override // java.lang.Runnable
                public void run() {
                    ZAy.this.ed(jSONObject, jSONObject2, jSONObject3, pcVar);
                }
            });
        }
    }

    private void ZAy() {
        par parVar = new par();
        parVar.ZAy(this.ZAy);
        this.ed.ZAy("page", parVar);
    }
}
