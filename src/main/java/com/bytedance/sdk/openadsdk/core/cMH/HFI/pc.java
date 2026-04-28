package com.bytedance.sdk.openadsdk.core.cMH.HFI;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.TextView;
import com.bytedance.adsdk.ugeno.core.TH;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.core.YF;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.ss.texturerender.TextureRenderKeys;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class pc {
    private final hjQ CjQ;
    private boolean GEA;
    private final String JEb;
    private com.bytedance.adsdk.ugeno.ed.JXf JXf;
    private JSONArray NJ;
    private final JSONObject QgL;
    private boolean TH;
    private boolean bzE;
    private com.bytedance.sdk.openadsdk.core.widget.ys cMH;
    private JSONObject par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private com.bytedance.adsdk.ugeno.ed.JXf f18510pc;
    private final Context qQ;
    private com.bytedance.adsdk.ugeno.ed.JXf ys;
    private int ZAy = -1;
    private int ed = -1;
    private final String HFI = "UGenSwiperEvent";

    public pc(Context context, hjQ hjq, String str, JSONObject jSONObject) {
        this.qQ = context;
        this.CjQ = hjq;
        this.JEb = str;
        this.QgL = jSONObject;
    }

    public JSONObject pc() {
        return this.par;
    }

    public void JXf() {
        int i7;
        com.bytedance.adsdk.ugeno.ed.JXf jXf = this.ys;
        if (!(jXf instanceof com.bytedance.adsdk.ugeno.JXf) || (i7 = this.ZAy) == -1) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.JXf) jXf).ZAy(i7 + 1);
    }

    public void ed() {
        int i7;
        com.bytedance.adsdk.ugeno.ed.JXf jXf = this.ys;
        if (!(jXf instanceof com.bytedance.adsdk.ugeno.JXf) || (i7 = this.ZAy) == -1) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.JXf) jXf).ZAy(i7 - 1);
    }

    public void ZAy(com.bytedance.adsdk.ugeno.ed.JXf<View> jXf) {
        com.bytedance.adsdk.ugeno.ed.JXf<T> jXfPc = jXf.pc("swiperLayout");
        this.ys = jXfPc;
        if (jXfPc instanceof com.bytedance.adsdk.ugeno.JXf) {
            this.NJ = this.QgL.optJSONArray("dpa_data");
            this.JXf = jXf.pc("swiperLeftArrow");
            this.f18510pc = jXf.pc("swiperRightArrow");
            ((com.bytedance.adsdk.ugeno.JXf) this.ys).ZAy(new com.bytedance.adsdk.ugeno.HFI.JXf() { // from class: com.bytedance.sdk.openadsdk.core.cMH.HFI.pc.1
                @Override // com.bytedance.adsdk.ugeno.HFI.JXf
                public void ZAy(boolean z3, int i7) {
                }

                @Override // com.bytedance.adsdk.ugeno.HFI.JXf
                public void ZAy(boolean z3, int i7, float f5, int i9) {
                }

                @Override // com.bytedance.adsdk.ugeno.HFI.JXf
                public void ZAy(boolean z3, int i7, int i9, boolean z7, boolean z10) {
                    pc.this.ed = i7;
                    pc.this.ZAy = i9;
                    pc.this.TH = z3;
                    pc.this.bzE = z7;
                    pc.this.GEA = z10;
                    pc.this.ZAy(z3, z7, z10);
                    pc.this.ZAy(i7);
                }
            });
        }
    }

    public void ZAy() {
        ZAy(this.TH, this.bzE, this.GEA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(boolean z3, boolean z7, boolean z10) {
        com.bytedance.adsdk.ugeno.ed.JXf jXf = this.JXf;
        if (jXf == null || this.f18510pc == null) {
            return;
        }
        View viewPar = jXf.par();
        View viewPar2 = this.f18510pc.par();
        JSONArray jSONArray = this.NJ;
        if (jSONArray != null && jSONArray.length() == 1) {
            viewPar.setVisibility(8);
            viewPar2.setVisibility(8);
            return;
        }
        if (z3) {
            return;
        }
        if (z7) {
            if (viewPar instanceof TextView) {
                ZAy((TextView) viewPar, 90);
            }
            if (viewPar2 instanceof TextView) {
                ZAy((TextView) viewPar2, 255);
                return;
            }
            return;
        }
        if (z10) {
            if (viewPar instanceof TextView) {
                ZAy((TextView) viewPar, 255);
            }
            if (viewPar2 instanceof TextView) {
                ZAy((TextView) viewPar2, 90);
                return;
            }
            return;
        }
        if (viewPar instanceof TextView) {
            ZAy((TextView) viewPar, 255);
        }
        if (viewPar2 instanceof TextView) {
            ZAy((TextView) viewPar2, 255);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(int i7) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(TextureRenderKeys.KEY_IS_INDEX, i7);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.pc.JXf.ed(this.CjQ, this.JEb, "carousel_show", jSONObject);
    }

    private void ZAy(TextView textView, int i7) {
        int currentTextColor = textView.getCurrentTextColor();
        textView.setTextColor(Color.argb(i7, Color.red(currentTextColor), Color.green(currentTextColor), Color.blue(currentTextColor)));
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.widget.ys ysVar) {
        this.cMH = ysVar;
    }

    public boolean ZAy(TH th) {
        JSONObject jSONObjectOptJSONObject;
        this.par = null;
        int i7 = this.ed;
        if (i7 != -1 && i7 != 0) {
            try {
                JSONObject jSONObjectJXf = th.JXf();
                if (jSONObjectJXf != null && (jSONObjectOptJSONObject = jSONObjectJXf.optJSONObject("related_dpa_click")) != null) {
                    boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("enableOpenExternalUrl");
                    int iOptInt = jSONObjectOptJSONObject.optInt("landingStyle");
                    if (zOptBoolean && iOptInt != -1) {
                        if (this.NJ != null) {
                            String strZAy = com.bytedance.adsdk.ugeno.JXf.ed.ZAy(jSONObjectOptJSONObject.optString("url"), this.NJ.optJSONObject(this.ed));
                            String strZAy2 = com.bytedance.adsdk.ugeno.JXf.ed.ZAy(jSONObjectOptJSONObject.optString("fallback_url"), this.NJ.optJSONObject(this.ed));
                            jSONObjectOptJSONObject.put("url", strZAy);
                            jSONObjectOptJSONObject.put("fallback_url", strZAy2);
                            ZAy(jSONObjectOptJSONObject, this.NJ.optJSONObject(this.ed));
                        }
                        ZAy(jSONObjectOptJSONObject, th.ZAy().par());
                        return true;
                    }
                    return false;
                }
            } catch (Throwable th2) {
                VN.JXf("UGenSwiperEvent", th2.getMessage());
            }
        }
        return false;
    }

    private void ZAy(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null || jSONObject2 == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("clickInfo");
        this.par = jSONObjectOptJSONObject;
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    this.par.putOpt(next, com.bytedance.adsdk.ugeno.JXf.ed.ZAy((String) this.par.opt(next), jSONObject2));
                } catch (Throwable unused) {
                }
            }
            try {
                jSONObject.putOpt("clickInfo", this.par);
            } catch (Throwable unused2) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean ZAy(int r4, java.lang.String r5, java.lang.String r6) {
        /*
            r3 = this;
            r0 = 0
            r1 = 1
            if (r4 == r1) goto L1f
            r2 = 2
            if (r4 == r2) goto Lb
            r6 = 3
            if (r4 == r6) goto L1f
            goto L26
        Lb:
            boolean r4 = android.text.TextUtils.isEmpty(r5)
            if (r4 == 0) goto L18
            boolean r4 = android.text.TextUtils.isEmpty(r6)
            if (r4 == 0) goto L18
            goto L27
        L18:
            boolean r4 = com.bytedance.sdk.component.utils.YF.ZAy(r6)
            if (r4 != 0) goto L26
            goto L27
        L1f:
            boolean r4 = com.bytedance.sdk.component.utils.YF.ZAy(r5)
            if (r4 != 0) goto L26
            goto L27
        L26:
            r0 = r1
        L27:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.cMH.HFI.pc.ZAy(int, java.lang.String, java.lang.String):boolean");
    }

    private void ZAy(JSONObject jSONObject, View view) {
        if (ZAy(jSONObject.optInt("landingStyle"), jSONObject.optString("url"), jSONObject.optString("fallback_url"))) {
            YF.ZAy(ZAy(view), this.qQ instanceof Activity, jSONObject, this.CjQ, this.JEb, pOH.ZAy(this.JEb), null, this.cMH);
        }
    }

    private Context ZAy(View view) {
        Activity activityZAy = view != null ? com.bytedance.sdk.component.utils.ed.ZAy(view) : null;
        return activityZAy == null ? this.qQ : activityZAy;
    }
}
