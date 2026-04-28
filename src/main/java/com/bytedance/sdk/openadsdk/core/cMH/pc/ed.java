package com.bytedance.sdk.openadsdk.core.cMH.pc;

import android.R;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.adsdk.ugeno.core.NJ;
import com.bytedance.adsdk.ugeno.core.TH;
import com.bytedance.adsdk.ugeno.ed.JXf;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.pc;
import com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.qQ;
import com.bytedance.sdk.openadsdk.core.SEt;
import com.bytedance.sdk.openadsdk.core.cMH.ZAy.ed;
import com.bytedance.sdk.openadsdk.core.cMH.pc.ZAy;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ed implements NJ, ZAy.InterfaceC0127ZAy {
    protected static int ZAy = 8;
    private String CjQ;
    private float GEA;
    private String HFI;
    private JSONObject JEb;
    private final Activity JXf;
    private float NJ;
    private String QgL;
    private View TH;
    private boolean VN = true;
    private long YF;
    private long blP;
    private float bzE;
    private final com.bytedance.sdk.openadsdk.core.cMH.qQ.ed cMH;
    private ZAy ed;
    private com.bytedance.sdk.openadsdk.core.cMH.qQ.ZAy par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final hjQ f18524pc;
    private String qQ;
    private float uLe;
    private final com.bytedance.sdk.openadsdk.core.cMH.CjQ.ZAy ys;

    public ed(Activity activity, hjQ hjq, com.bytedance.sdk.openadsdk.core.cMH.CjQ.ZAy zAy, String str, com.bytedance.sdk.openadsdk.core.cMH.qQ.ed edVar) {
        this.JXf = activity;
        this.QgL = str;
        this.f18524pc = hjq;
        this.cMH = edVar;
        this.ys = zAy;
    }

    private void ed() {
        int iDs = this.f18524pc.Ds();
        if (iDs != 2 && iDs != 3) {
            if (iDs == 4) {
                qQ.ZAy(this.JXf, this.QgL).JXf(this.f18524pc);
                return;
            } else {
                if (iDs != 5) {
                    return;
                }
                pOH.ed(this.JXf, this.f18524pc.as());
                return;
            }
        }
        if (iDs == 3) {
            String strQOE = this.f18524pc.qOE();
            if (!TextUtils.isEmpty(strQOE) && strQOE.contains("play.google.com/store")) {
                if (pc.ZAy(this.JXf, strQOE, strQOE.substring(strQOE.indexOf("?id=") + 4), this.QgL, this.f18524pc)) {
                    return;
                }
            }
        }
        Activity activity = this.JXf;
        hjQ hjq = this.f18524pc;
        int iZAy = pOH.ZAy(this.QgL);
        String str = this.QgL;
        SEt.ZAy(activity, hjq, iZAy, null, null, str, qQ.ZAy(this.JXf, str), true, 0);
    }

    public void ZAy() {
        if (this.f18524pc == null) {
            this.cMH.ZAy(1, "material is null", "net");
            return;
        }
        if (this.ys == null) {
            this.cMH.ZAy(1, "material ugen template is null", "net");
            return;
        }
        this.ed = new ZAy(this.JXf);
        this.CjQ = this.ys.JXf();
        this.HFI = this.ys.ZAy();
        this.qQ = this.ys.ed();
        this.JEb = this.f18524pc.Hfu();
        this.cMH.ZAy(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD);
        com.bytedance.sdk.openadsdk.core.cMH.ZAy.ed.ZAy().ZAy(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, this.CjQ, this.HFI, this.qQ, "", new ed.ZAy() { // from class: com.bytedance.sdk.openadsdk.core.cMH.pc.ed.1
            @Override // com.bytedance.sdk.openadsdk.core.cMH.ZAy.ed.ZAy
            public void ZAy(JSONObject jSONObject, String str) {
                ed edVar = ed.this;
                edVar.ZAy(jSONObject, edVar.JEb);
                ed.this.cMH.ed(str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.cMH.ZAy.ed.ZAy
            public void ZAy(int i7, String str, String str2) {
                ed.this.cMH.ZAy(i7, str, str2);
            }
        });
    }

    public void ZAy(View view) {
        this.TH = view;
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.cMH.qQ.ZAy zAy) {
        this.par = zAy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(JSONObject jSONObject, JSONObject jSONObject2) {
        this.ed.ZAy((ZAy.InterfaceC0127ZAy) this);
        this.ed.ZAy((NJ) this);
        this.cMH.ZAy();
        this.ed.ZAy(jSONObject, jSONObject2, new com.bytedance.sdk.openadsdk.core.cMH.qQ.pc() { // from class: com.bytedance.sdk.openadsdk.core.cMH.pc.ed.2
            @Override // com.bytedance.sdk.openadsdk.core.cMH.qQ.pc
            public void ZAy(int i7, String str) {
                if (ed.this.cMH != null) {
                    ed.this.cMH.ZAy(i7, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.cMH.qQ.pc
            public void ZAy(JXf<View> jXf) {
                if (ed.this.cMH != null) {
                    ed.this.cMH.ZAy(jXf);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.cMH.pc.ZAy.InterfaceC0127ZAy
    public void ZAy(TH th) {
        String strOptString = th.JXf().optString("type");
        strOptString.getClass();
        switch (strOptString) {
            case "privacy":
                if (this.JXf != null && !TextUtils.isEmpty(uLe.pc().gp())) {
                    TTWebsiteActivity.ZAy(this.JXf, this.f18524pc, this.QgL);
                    break;
                }
                break;
            case "close":
                com.bytedance.sdk.openadsdk.core.cMH.qQ.ZAy zAy = this.par;
                if (zAy != null) {
                    zAy.ed();
                    break;
                }
                break;
            case "creative":
                if (this.JXf != null && this.f18524pc != null) {
                    ed();
                    ComponentCallbacks2 componentCallbacks2 = this.JXf;
                    if (componentCallbacks2 instanceof com.bytedance.sdk.openadsdk.core.QgL.pc.ed) {
                        ((com.bytedance.sdk.openadsdk.core.QgL.pc.ed) componentCallbacks2).HFI();
                    }
                    ZAy(th, this.f18524pc);
                    break;
                }
                break;
        }
    }

    private void ZAy(TH th, hjQ hjq) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("down_x", this.bzE);
            jSONObject.put("down_y", this.GEA);
            jSONObject.put("down_time", this.YF);
            jSONObject.put("up_x", this.NJ);
            jSONObject.put("up_y", this.uLe);
            jSONObject.put("up_time", this.blP);
            View viewPar = th.ZAy().par();
            int i7 = 1;
            if (viewPar != null) {
                JSONObject jSONObject2 = new JSONObject();
                int[] iArr = new int[2];
                float width = viewPar.getWidth();
                float height = viewPar.getHeight();
                viewPar.getLocationOnScreen(iArr);
                float f5 = iArr[0];
                float f10 = iArr[1];
                jSONObject2.put("width", width);
                jSONObject2.put("height", height);
                jSONObject2.put(TtmlNode.LEFT, f5);
                jSONObject2.put("top", f10);
                jSONObject.put("rectInfo", jSONObject2);
            }
            View view = this.TH;
            if (view != null) {
                int[] iArr2 = new int[2];
                view.getLocationOnScreen(iArr2);
                jSONObject.put("button_x", iArr2[0]);
                jSONObject.put("button_y", iArr2[1]);
                jSONObject.put("button_width", this.TH.getWidth());
                jSONObject.put("button_height", this.TH.getHeight());
            }
            View viewFindViewById = this.JXf.findViewById(R.id.content);
            if (viewFindViewById != null) {
                int[] iArr3 = new int[2];
                viewFindViewById.getLocationOnScreen(iArr3);
                jSONObject.put("ad_x", iArr3[0]);
                jSONObject.put("ad_y", iArr3[1]);
                jSONObject.put("width", viewFindViewById.getWidth());
                jSONObject.put("height", viewFindViewById.getHeight());
            }
            jSONObject.put("click_area_type", th.ZAy().SEt());
            jSONObject.put("brick_id", th.ZAy().uBq());
            jSONObject.put("endcard_id", this.HFI);
            jSONObject.put("click_scence", 2);
            if (!this.VN) {
                i7 = 2;
            }
            jSONObject.put("user_behavior_type", i7);
            com.bytedance.sdk.openadsdk.core.cMH.qQ.ZAy zAy = this.par;
            if (zAy != null) {
                jSONObject.put("endcard_type", zAy.ZAy());
            }
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, this.QgL, CampaignEx.JSON_NATIVE_VIDEO_CLICK, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.NJ
    public void ZAy(JXf jXf, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.YF = System.currentTimeMillis();
            this.bzE = motionEvent.getRawX();
            this.GEA = motionEvent.getRawY();
            this.VN = true;
            return;
        }
        if (action != 1) {
            if (action != 2) {
                return;
            }
            if (Math.abs(motionEvent.getRawX() - this.bzE) >= ZAy || Math.abs(motionEvent.getRawY() - this.GEA) >= ZAy) {
                this.VN = false;
                return;
            }
            return;
        }
        this.NJ = motionEvent.getRawX();
        this.uLe = motionEvent.getRawY();
        if (Math.abs(this.NJ - this.bzE) >= ZAy || Math.abs(this.uLe - this.GEA) >= ZAy) {
            this.VN = false;
        }
        this.blP = System.currentTimeMillis();
    }
}
