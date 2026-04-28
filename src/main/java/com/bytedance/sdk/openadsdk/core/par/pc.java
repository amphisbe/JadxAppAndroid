package com.bytedance.sdk.openadsdk.core.par;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.par.ed.JXf;
import com.bytedance.sdk.openadsdk.core.par.ed.ZAy;
import com.bytedance.sdk.openadsdk.core.par.ed.ed;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class pc {
    private boolean GEA;
    private long NJ;
    private boolean VN;
    private boolean YF;
    private boolean blP;
    private String lw;
    private String nZD;
    private hjQ uLe;
    private final AtomicBoolean TH = new AtomicBoolean(false);
    private final AtomicBoolean bzE = new AtomicBoolean(false);
    public List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> ZAy = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> ed = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> JXf = new ArrayList();

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    public List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> f18583pc = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> ys = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> HFI = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> qQ = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> CjQ = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> JEb = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> cMH = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.par.ed.ed> par = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.par.ed.ZAy> QgL = new ArrayList();

    public void CjQ(long j) {
        if (!ZAy(j, this.JEb, null, this.GEA ? null : new JXf.ed("mute", this.uLe, j)) || this.GEA) {
            return;
        }
        com.bytedance.sdk.openadsdk.pc.JXf.ed(this.uLe, this.nZD, "track_mute", (JSONObject) null);
    }

    public void HFI(long j) {
        if (!ZAy(j, this.qQ, null, this.GEA ? null : new JXf.ed("skip", this.uLe)) || this.GEA) {
            return;
        }
        com.bytedance.sdk.openadsdk.pc.JXf.ed(this.uLe, this.nZD, "track_skip", (JSONObject) null);
    }

    public void JEb(long j) {
        if (!ZAy(j, this.cMH, null, this.GEA ? null : new JXf.ed(CampaignEx.JSON_NATIVE_VIDEO_UNMUTE, this.uLe, j)) || this.GEA) {
            return;
        }
        com.bytedance.sdk.openadsdk.pc.JXf.ed(this.uLe, this.nZD, "track_unmute", (JSONObject) null);
    }

    public void JXf(long j) {
        if (!ZAy(j, this.f18583pc, null, this.GEA ? null : new JXf.ed(CampaignEx.JSON_NATIVE_VIDEO_RESUME, this.uLe, j)) || this.GEA) {
            return;
        }
        com.bytedance.sdk.openadsdk.pc.JXf.ed(this.uLe, this.nZD, "track_resume", (JSONObject) null);
    }

    public void QgL(List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> list) {
        this.cMH.addAll(list);
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.par.ZAy.ZAy zAy) {
        if (!ZAy(-1L, this.ZAy, zAy, this.GEA ? null : new JXf.ed("error", this.uLe, 0.0f)) || this.GEA) {
            return;
        }
        com.bytedance.sdk.openadsdk.pc.JXf.ed(this.uLe, this.nZD, "track_error", (JSONObject) null);
    }

    public void cMH(List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> list) {
        this.ZAy.addAll(list);
    }

    public void ed(long j) {
        if (!ZAy(j, this.JXf, null, this.GEA ? null : new JXf.ed(CampaignEx.JSON_NATIVE_VIDEO_PAUSE, this.uLe, j)) || this.GEA) {
            return;
        }
        com.bytedance.sdk.openadsdk.pc.JXf.ed(this.uLe, this.nZD, "track_pause", (JSONObject) null);
    }

    public void par(List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> list) {
        this.JEb.addAll(list);
    }

    public void pc(long j) {
        if (!ZAy(j, this.ys, null, new JXf.ed(this.GEA ? "video_progress" : CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, this.uLe, 1.0f)) || this.GEA) {
            return;
        }
        com.bytedance.sdk.openadsdk.pc.JXf.ed(this.uLe, this.nZD, "track_complete", (JSONObject) null);
    }

    public void qQ(long j) {
        if (!ZAy(j, this.CjQ, null, new JXf.ed(this.GEA ? CampaignEx.JSON_NATIVE_VIDEO_CLICK : "clickTracking", this.uLe)) || this.GEA) {
            return;
        }
        com.bytedance.sdk.openadsdk.pc.JXf.ed(this.uLe, this.nZD, "track_video_click", (JSONObject) null);
    }

    public void ys(long j) {
        if (this.bzE.compareAndSet(false, true)) {
            ZAy(j, this.HFI, (com.bytedance.sdk.openadsdk.core.par.ZAy.ZAy) null);
        }
    }

    public void ys(List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> list) {
        this.HFI.addAll(list);
    }

    private String ed() {
        if (this.lw == null) {
            this.lw = UUID.randomUUID().toString();
        }
        return this.lw;
    }

    public void CjQ(List<com.bytedance.sdk.openadsdk.core.par.ed.ed> list) {
        this.par.addAll(list);
        Collections.sort(this.par);
    }

    public void HFI(List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> list) {
        this.qQ.addAll(list);
    }

    public void JEb(List<com.bytedance.sdk.openadsdk.core.par.ed.ZAy> list) {
        this.QgL.addAll(list);
        Collections.sort(this.QgL);
    }

    public void JXf(List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> list) {
        this.f18583pc.addAll(list);
    }

    public void ZAy(long j) {
        if (this.TH.compareAndSet(false, true)) {
            if (!ZAy(j, this.ed, null, new JXf.ed(this.GEA ? "show_impression" : "impression", this.uLe)) || this.GEA) {
                return;
            }
            com.bytedance.sdk.openadsdk.pc.JXf.ed(this.uLe, this.nZD, "track_impression", (JSONObject) null);
        }
    }

    public void pc(List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> list) {
        this.ys.addAll(list);
    }

    public void qQ(List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> list) {
        this.CjQ.addAll(list);
    }

    private JSONArray JXf() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator<com.bytedance.sdk.openadsdk.core.par.ed.ed> it = this.par.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().ed());
        }
        return jSONArray;
    }

    private JSONArray pc() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator<com.bytedance.sdk.openadsdk.core.par.ed.ZAy> it = this.QgL.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().ed());
        }
        return jSONArray;
    }

    public void ed(List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> list) {
        this.JXf.addAll(list);
    }

    public void ZAy(long j, long j9, HFI hfi) {
        JXf.ed edVar;
        if (System.currentTimeMillis() - this.NJ >= 1000 && j >= 0 && j9 > 0) {
            this.NJ = System.currentTimeMillis();
            float f5 = j / j9;
            List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> listZAy = ZAy(j, f5);
            float f10 = 0.25f;
            if (f5 >= 0.25f && !this.YF) {
                ZAy("firstQuartile");
                this.YF = true;
                if (hfi != null) {
                    ZAy(hfi, 6);
                }
                if (!this.GEA) {
                    edVar = new JXf.ed("firstQuartile", this.uLe, 0.25f);
                    f5 = f10;
                }
                f5 = f10;
                edVar = null;
            } else {
                f10 = 0.5f;
                if (f5 >= 0.5f && !this.blP) {
                    ZAy(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT);
                    this.blP = true;
                    if (hfi != null) {
                        ZAy(hfi, 7);
                    }
                    if (!this.GEA) {
                        edVar = new JXf.ed(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT, this.uLe, 0.5f);
                        f5 = f10;
                    }
                    f5 = f10;
                    edVar = null;
                } else {
                    f10 = 0.75f;
                    if (f5 >= 0.75f && !this.VN) {
                        ZAy("thirdQuartile");
                        this.VN = true;
                        if (hfi != null) {
                            ZAy(hfi, 8);
                        }
                        if (!this.GEA) {
                            edVar = new JXf.ed("thirdQuartile", this.uLe, 0.75f);
                            f5 = f10;
                        }
                        f5 = f10;
                    }
                    edVar = null;
                }
            }
            if (f5 < 0.03f) {
                f5 = 0.0f;
            }
            if (!this.GEA && !listZAy.isEmpty()) {
                com.bytedance.sdk.openadsdk.core.par.ed.JXf jXf = listZAy.get(0);
                if ((jXf instanceof com.bytedance.sdk.openadsdk.core.par.ed.ZAy) && ((com.bytedance.sdk.openadsdk.core.par.ed.ZAy) jXf).ZAy() == 0) {
                    com.bytedance.sdk.openadsdk.pc.JXf.ed(this.uLe, this.nZD, "track_start", (JSONObject) null);
                    edVar = new JXf.ed("start", this.uLe, f5);
                }
            }
            if (listZAy.isEmpty()) {
                return;
            }
            ZAy(j, listZAy, null, edVar != null ? edVar : new JXf.ed("video_progress", this.uLe, f5));
        }
    }

    private void ZAy(final HFI hfi, final int i7) {
        com.bytedance.sdk.component.utils.JEb.ed().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.par.pc.1
            @Override // java.lang.Runnable
            public void run() {
                HFI hfi2 = hfi;
                if (hfi2 != null) {
                    hfi2.ZAy(i7);
                }
            }
        });
    }

    private void ZAy(String str) {
        try {
            if (this.GEA) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(NotificationCompat.CATEGORY_EVENT, str);
                com.bytedance.sdk.openadsdk.pc.JXf.ed(this.uLe, this.nZD, "vast_play_track", jSONObject);
            } else if ("firstQuartile".equals(str)) {
                com.bytedance.sdk.openadsdk.pc.JXf.ed(this.uLe, this.nZD, "track_first_quartile", (JSONObject) null);
            } else if (CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT.equals(str)) {
                com.bytedance.sdk.openadsdk.pc.JXf.ed(this.uLe, this.nZD, "track_midpoint", (JSONObject) null);
            } else if ("thirdQuartile".equals(str)) {
                com.bytedance.sdk.openadsdk.pc.JXf.ed(this.uLe, this.nZD, "track_third_quartile", (JSONObject) null);
            }
        } catch (Throwable unused) {
        }
    }

    private boolean ZAy(long j, List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> list, com.bytedance.sdk.openadsdk.core.par.ZAy.ZAy zAy, JXf.ed edVar) {
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed edVarJA;
        hjQ hjq = this.uLe;
        String strPar = null;
        if (hjq != null && (edVarJA = hjq.JA()) != null) {
            strPar = edVarJA.par();
        }
        return com.bytedance.sdk.openadsdk.core.par.ed.JXf.ZAy(this.uLe, list, zAy, j, strPar, edVar, ed());
    }

    private boolean ZAy(long j, List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> list, com.bytedance.sdk.openadsdk.core.par.ZAy.ZAy zAy) {
        return ZAy(j, list, zAy, null);
    }

    public List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> ZAy(long j, float f5) {
        ArrayList arrayList = new ArrayList();
        for (int i7 = 0; i7 < this.par.size(); i7++) {
            com.bytedance.sdk.openadsdk.core.par.ed.ed edVar = this.par.get(i7);
            if (edVar.ZAy(f5)) {
                arrayList.add(edVar);
            }
        }
        for (int i9 = 0; i9 < this.QgL.size(); i9++) {
            com.bytedance.sdk.openadsdk.core.par.ed.ZAy zAy = this.QgL.get(i9);
            if (zAy.ZAy(j)) {
                arrayList.add(zAy);
            }
        }
        return arrayList;
    }

    public void ZAy(List<com.bytedance.sdk.openadsdk.core.par.ed.JXf> list) {
        this.ed.addAll(list);
    }

    public JSONObject ZAy() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorTrackers", com.bytedance.sdk.openadsdk.core.par.ed.JXf.ZAy(this.ZAy));
        jSONObject.put("impressionTrackers", com.bytedance.sdk.openadsdk.core.par.ed.JXf.ZAy(this.ed));
        jSONObject.put("pauseTrackers", com.bytedance.sdk.openadsdk.core.par.ed.JXf.ZAy(this.JXf));
        jSONObject.put("resumeTrackers", com.bytedance.sdk.openadsdk.core.par.ed.JXf.ZAy(this.f18583pc));
        jSONObject.put("completeTrackers", com.bytedance.sdk.openadsdk.core.par.ed.JXf.ZAy(this.ys));
        jSONObject.put("closeTrackers", com.bytedance.sdk.openadsdk.core.par.ed.JXf.ZAy(this.HFI));
        jSONObject.put("skipTrackers", com.bytedance.sdk.openadsdk.core.par.ed.JXf.ZAy(this.qQ));
        jSONObject.put("clickTrackers", com.bytedance.sdk.openadsdk.core.par.ed.JXf.ZAy(this.CjQ));
        jSONObject.put("muteTrackers", com.bytedance.sdk.openadsdk.core.par.ed.JXf.ZAy(this.JEb));
        jSONObject.put("unMuteTrackers", com.bytedance.sdk.openadsdk.core.par.ed.JXf.ZAy(this.cMH));
        jSONObject.put("fractionalTrackers", JXf());
        jSONObject.put("absoluteTrackers", pc());
        return jSONObject;
    }

    public void ZAy(JSONObject jSONObject) {
        cMH(com.bytedance.sdk.openadsdk.core.par.ed.JXf.ZAy(jSONObject.optJSONArray("errorTrackers")));
        ZAy(com.bytedance.sdk.openadsdk.core.par.ed.JXf.ZAy(jSONObject.optJSONArray("impressionTrackers")));
        ed(com.bytedance.sdk.openadsdk.core.par.ed.JXf.ZAy(jSONObject.optJSONArray("pauseTrackers"), true));
        JXf(com.bytedance.sdk.openadsdk.core.par.ed.JXf.ZAy(jSONObject.optJSONArray("resumeTrackers"), true));
        pc(com.bytedance.sdk.openadsdk.core.par.ed.JXf.ZAy(jSONObject.optJSONArray("completeTrackers")));
        ys(com.bytedance.sdk.openadsdk.core.par.ed.JXf.ZAy(jSONObject.optJSONArray("closeTrackers")));
        HFI(com.bytedance.sdk.openadsdk.core.par.ed.JXf.ZAy(jSONObject.optJSONArray("skipTrackers")));
        qQ(com.bytedance.sdk.openadsdk.core.par.ed.JXf.ZAy(jSONObject.optJSONArray("clickTrackers")));
        par(com.bytedance.sdk.openadsdk.core.par.ed.JXf.ZAy(jSONObject.optJSONArray("muteTrackers"), true));
        QgL(com.bytedance.sdk.openadsdk.core.par.ed.JXf.ZAy(jSONObject.optJSONArray("unMuteTrackers"), true));
        CjQ(com.bytedance.sdk.openadsdk.core.par.ed.JXf.ed(jSONObject.optJSONArray("fractionalTrackers")));
        JEb(com.bytedance.sdk.openadsdk.core.par.ed.JXf.JXf(jSONObject.optJSONArray("absoluteTrackers")));
    }

    public void ZAy(hjQ hjq) {
        this.uLe = hjq;
        this.nZD = hjq.pc();
        this.GEA = hjq.EuA();
    }

    public void ZAy(String str, long j) {
        if (TextUtils.isEmpty(str) || j < 0) {
            return;
        }
        JEb(Collections.singletonList(new ZAy.C0135ZAy(str, j).ZAy()));
    }

    public void ZAy(String str, float f5) {
        if (TextUtils.isEmpty(str) || f5 < 0.0f) {
            return;
        }
        CjQ(Collections.singletonList(new ed.ZAy(str, f5).ZAy()));
    }

    public void ZAy(pc pcVar) {
        cMH(pcVar.ZAy);
        ZAy(pcVar.ed);
        ed(pcVar.JXf);
        JXf(pcVar.f18583pc);
        pc(pcVar.ys);
        ys(pcVar.HFI);
        HFI(pcVar.qQ);
        qQ(pcVar.CjQ);
        par(pcVar.JEb);
        QgL(pcVar.cMH);
        CjQ(pcVar.par);
        JEb(pcVar.QgL);
    }
}
