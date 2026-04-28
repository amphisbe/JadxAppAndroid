package com.bytedance.sdk.openadsdk.core.cMH.pc;

import android.content.Context;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.adsdk.ugeno.core.GEA;
import com.bytedance.adsdk.ugeno.core.NJ;
import com.bytedance.adsdk.ugeno.core.QgL;
import com.bytedance.adsdk.ugeno.core.TH;
import com.bytedance.adsdk.ugeno.ed.JXf;
import com.bytedance.adsdk.ugeno.pc.HFI;
import com.bytedance.sdk.openadsdk.core.cMH.qQ.pc;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.ss.ttm.player.MediaFormat;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ZAy implements GEA, NJ {
    private InterfaceC0127ZAy JXf;
    private final Context ZAy;
    private JXf<View> ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private NJ f18522pc;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.cMH.pc.ZAy$ZAy, reason: collision with other inner class name */
    public interface InterfaceC0127ZAy {
        void ZAy(TH th);
    }

    public ZAy(Context context) {
        this.ZAy = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed(JSONObject jSONObject, JSONObject jSONObject2, pc pcVar) {
        try {
            QgL qgL = new QgL(this.ZAy);
            JXf<View> jXfZAy = qgL.ZAy(jSONObject);
            this.ed = jXfZAy;
            if (jXfZAy == null) {
                if (pcVar != null) {
                    pcVar.ZAy(AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS, "ugen render fail");
                    return;
                }
                return;
            }
            View viewPar = jXfZAy.par();
            if (viewPar != null) {
                viewPar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.cMH.pc.ZAy.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                    }
                });
            }
            qgL.ZAy((GEA) this);
            qgL.ZAy((NJ) this);
            if (jSONObject2 != null) {
                try {
                    jSONObject2.put(MediaFormat.KEY_LANGUAGE, com.bytedance.sdk.openadsdk.core.QgL.ed());
                    jSONObject2.put("os", "Android");
                } catch (JSONException unused) {
                }
            }
            qgL.ed(jSONObject2);
            if (pcVar != null) {
                pcVar.ZAy(this.ed);
            }
        } catch (Exception e2) {
            if (pcVar != null) {
                pcVar.ZAy(AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS, "ugen render fail exception is" + e2.getMessage());
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.GEA
    public void ZAy(JXf jXf, String str, HFI.ZAy zAy) {
    }

    public void ZAy(final JSONObject jSONObject, final JSONObject jSONObject2, final pc pcVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            ed(jSONObject, jSONObject2, pcVar);
        } else {
            Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.cMH.pc.ZAy.1
                @Override // java.lang.Runnable
                public void run() {
                    ZAy.this.ed(jSONObject, jSONObject2, pcVar);
                }
            });
        }
    }

    public void ZAy(InterfaceC0127ZAy interfaceC0127ZAy) {
        this.JXf = interfaceC0127ZAy;
    }

    public void ZAy(NJ nj) {
        this.f18522pc = nj;
    }

    @Override // com.bytedance.adsdk.ugeno.core.GEA
    public void ZAy(TH th, GEA.ed edVar, GEA.ZAy zAy) {
        InterfaceC0127ZAy interfaceC0127ZAy;
        if (th == null) {
            return;
        }
        if ((th.ed() == 1 || th.ed() == 4) && (interfaceC0127ZAy = this.JXf) != null) {
            interfaceC0127ZAy.ZAy(th);
        }
        if (edVar == null || th.pc() == null) {
            return;
        }
        edVar.ZAy(th.pc());
    }

    @Override // com.bytedance.adsdk.ugeno.core.NJ
    public void ZAy(JXf jXf, MotionEvent motionEvent) {
        NJ nj = this.f18522pc;
        if (nj != null) {
            nj.ZAy(jXf, motionEvent);
        }
    }
}
