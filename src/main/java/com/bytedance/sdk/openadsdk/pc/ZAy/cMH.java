package com.bytedance.sdk.openadsdk.pc.ZAy;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.applovin.impl.N;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.GEA.JXf.JXf;
import com.bytedance.sdk.openadsdk.core.lw;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.zJF;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class cMH implements com.bytedance.sdk.component.HFI.ZAy.ed.JXf {
    public lw<com.bytedance.sdk.openadsdk.pc.ZAy> ZAy;
    private final JXf ed = JXf.ZAy();

    private boolean JXf(List<com.bytedance.sdk.openadsdk.pc.ZAy> list) {
        JSONObject jSONObjectJXf;
        if (list == null || list.size() == 0 || (jSONObjectJXf = list.get(0).JXf()) == null) {
            return true;
        }
        return TextUtils.isEmpty(jSONObjectJXf.optString("app_log_url"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HashMap<String, List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy>> pc(List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> list) {
        HashMap<String, List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy>> map = new HashMap<>();
        new ArrayList();
        for (int i7 = 0; i7 < list.size(); i7++) {
            com.bytedance.sdk.component.HFI.ZAy.pc.ZAy zAy = list.get(i7);
            JSONObject jSONObjectQQ = zAy.qQ();
            if (jSONObjectQQ != null) {
                String strOptString = jSONObjectQQ.optString("app_log_url");
                List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> arrayList = map.get(strOptString);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    map.put(strOptString, arrayList);
                }
                arrayList.add(zAy);
            }
        }
        return map;
    }

    public com.bytedance.sdk.openadsdk.pc.ys ed(List<JXf.ZAy> list) {
        if (this.ZAy == null) {
            this.ZAy = uLe.JXf();
        }
        if (list != null && list.size() != 0 && com.bytedance.sdk.openadsdk.core.settings.JEb.ZAy()) {
            JSONObject jSONObject = new JSONObject();
            try {
                JSONArray jSONArray = new JSONArray();
                Iterator<JXf.ZAy> it = list.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().ed);
                }
                jSONObject.put("stats_list", jSONArray);
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = jCurrentTimeMillis / 1000;
                jSONObject.put(CampaignEx.JSON_KEY_ST_TS, j);
                jSONObject.put("ts_ms", jCurrentTimeMillis);
                String strPc = com.bytedance.sdk.openadsdk.core.JEb.ed().pc();
                if (strPc == null) {
                    strPc = "";
                }
                StringBuilder sb2 = new StringBuilder(zJF.ZAy());
                sb2.append("-");
                sb2.append(jCurrentTimeMillis);
                jSONObject.put("req_sign", com.bytedance.sdk.component.utils.ys.ZAy(strPc + j + BuildConfig.VERSION_NAME));
                jSONObject.put("req_uniq", com.bytedance.sdk.component.utils.ys.ZAy(sb2.toString()));
                return this.ZAy.ed(jSONObject);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ed.JXf
    public void ZAy(final List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> list, @Nullable final com.bytedance.sdk.component.HFI.ZAy.ed.ed edVar) {
        com.bytedance.sdk.component.HFI.ZAy.pc.ZAy zAy;
        if (list == null || list.isEmpty() || !uLe.pc().JJJ() || (zAy = list.get(0)) == null) {
            return;
        }
        byte bPc = zAy.pc();
        final ArrayList arrayList = new ArrayList();
        if (bPc == 0) {
            com.bytedance.sdk.openadsdk.uLe.JXf.ZAy(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.pc.ZAy.cMH.1
                @Override // com.bytedance.sdk.openadsdk.uLe.pc
                public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                    return N.e("applog");
                }
            });
            Dvk.ZAy(new com.bytedance.sdk.component.CjQ.JXf.ed(7, "upload_ad_event") { // from class: com.bytedance.sdk.openadsdk.pc.ZAy.cMH.2
                @Override // java.lang.Runnable
                public void run() {
                    Iterator it;
                    try {
                        it = cMH.this.pc(list).entrySet().iterator();
                    } catch (Throwable th) {
                        VN.JXf("OverSeaEventUploadImp", th.getMessage());
                        it = null;
                    }
                    if (it == null) {
                        com.bytedance.sdk.component.HFI.ZAy.ed.ed edVar2 = edVar;
                        if (edVar2 != null) {
                            edVar2.ZAy(arrayList);
                            return;
                        }
                        return;
                    }
                    while (it.hasNext()) {
                        try {
                            ZAy.ZAy(ZAy.f18656pc);
                            List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> list2 = (List) ((Map.Entry) it.next()).getValue();
                            ArrayList arrayList2 = new ArrayList();
                            for (com.bytedance.sdk.component.HFI.ZAy.pc.ZAy zAy2 : list2) {
                                arrayList2.add(new com.bytedance.sdk.openadsdk.pc.ZAy(zAy2.JXf(), zAy2.qQ()));
                            }
                            com.bytedance.sdk.openadsdk.pc.ys ysVarZAy = cMH.this.ZAy(arrayList2);
                            if (edVar != null && ysVarZAy != null) {
                                boolean z3 = ysVarZAy.f18664pc;
                                if (cMH.this.ZAy(arrayList2, ysVarZAy)) {
                                    z3 = true;
                                }
                                arrayList.add(new com.bytedance.sdk.component.HFI.ZAy.ed.JXf.ZAy(new com.bytedance.sdk.component.HFI.ZAy.ed.JXf.ed(ysVarZAy.ZAy, ysVarZAy.ed, ysVarZAy.JXf, z3, ""), list2));
                                if (ysVarZAy.ed == 200) {
                                    ZAy.ZAy(ZAy.f18656pc, true);
                                    com.bytedance.sdk.openadsdk.uLe.JXf.ed(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.pc.ZAy.cMH.2.1
                                        @Override // com.bytedance.sdk.openadsdk.uLe.pc
                                        public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                                            return N.e("applog");
                                        }
                                    });
                                } else if (z3) {
                                    ZAy.ZAy(ZAy.f18656pc, false);
                                    com.bytedance.sdk.openadsdk.uLe.JXf.JXf(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.pc.ZAy.cMH.2.2
                                        @Override // com.bytedance.sdk.openadsdk.uLe.pc
                                        public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                                            return N.e("applog");
                                        }
                                    });
                                } else {
                                    com.bytedance.sdk.openadsdk.uLe.JXf.JXf(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.pc.ZAy.cMH.2.3
                                        @Override // com.bytedance.sdk.openadsdk.uLe.pc
                                        public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                                            return N.e("applog");
                                        }
                                    });
                                }
                            }
                            if (edVar != null && ysVarZAy == null) {
                                com.bytedance.sdk.openadsdk.uLe.JXf.JXf(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.pc.ZAy.cMH.2.4
                                    @Override // com.bytedance.sdk.openadsdk.uLe.pc
                                    public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                                        return N.e("applog");
                                    }
                                });
                            }
                        } catch (Throwable th2) {
                            VN.JXf("OverSeaEventUploadImp", th2.getMessage());
                        }
                    }
                    com.bytedance.sdk.component.HFI.ZAy.ed.ed edVar3 = edVar;
                    if (edVar3 != null) {
                        edVar3.ZAy(arrayList);
                    }
                }
            });
            return;
        }
        if (bPc == 1) {
            final ArrayList arrayList2 = new ArrayList();
            for (com.bytedance.sdk.component.HFI.ZAy.pc.ZAy zAy2 : list) {
                arrayList2.add(new JXf.ZAy(zAy2.JXf(), zAy2.qQ()));
            }
            ZAy.ZAy(ZAy.ys);
            if (arrayList2.size() > 0) {
                com.bytedance.sdk.openadsdk.uLe.JXf.ZAy(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.pc.ZAy.cMH.3
                    @Override // com.bytedance.sdk.openadsdk.uLe.pc
                    public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                        return N.e("stats");
                    }
                });
                Dvk.ZAy(new com.bytedance.sdk.component.CjQ.JXf.ed(6, "upload_stats_event") { // from class: com.bytedance.sdk.openadsdk.pc.ZAy.cMH.4
                    @Override // java.lang.Runnable
                    public void run() {
                        com.bytedance.sdk.openadsdk.pc.ys ysVarEd = cMH.this.ed(arrayList2);
                        if (edVar != null && ysVarEd != null) {
                            arrayList.add(new com.bytedance.sdk.component.HFI.ZAy.ed.JXf.ZAy(new com.bytedance.sdk.component.HFI.ZAy.ed.JXf.ed(ysVarEd.ZAy, ysVarEd.ed, ysVarEd.JXf, ysVarEd.f18664pc, ""), list));
                            edVar.ZAy(arrayList);
                            if (ysVarEd.ed == 200) {
                                ZAy.ZAy(ZAy.ys, true);
                                com.bytedance.sdk.openadsdk.uLe.JXf.ed(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.pc.ZAy.cMH.4.1
                                    @Override // com.bytedance.sdk.openadsdk.uLe.pc
                                    public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                                        return N.e("stats");
                                    }
                                });
                            } else if (ysVarEd.f18664pc) {
                                ZAy.ZAy(ZAy.ys, false);
                                com.bytedance.sdk.openadsdk.uLe.JXf.JXf(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.pc.ZAy.cMH.4.2
                                    @Override // com.bytedance.sdk.openadsdk.uLe.pc
                                    public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                                        return N.e("stats");
                                    }
                                });
                            } else {
                                com.bytedance.sdk.openadsdk.uLe.JXf.JXf(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.pc.ZAy.cMH.4.3
                                    @Override // com.bytedance.sdk.openadsdk.uLe.pc
                                    public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                                        return N.e("stats");
                                    }
                                });
                            }
                        }
                        if (edVar == null || ysVarEd != null) {
                            return;
                        }
                        com.bytedance.sdk.openadsdk.uLe.JXf.JXf(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.pc.ZAy.cMH.4.4
                            @Override // com.bytedance.sdk.openadsdk.uLe.pc
                            public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                                return N.e("stats");
                            }
                        });
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ZAy(List<com.bytedance.sdk.openadsdk.pc.ZAy> list, com.bytedance.sdk.openadsdk.pc.ys ysVar) {
        int i7;
        return !JXf(list) && (i7 = ysVar.ed) >= 400 && i7 < 500;
    }

    public com.bytedance.sdk.openadsdk.pc.ys ZAy(List<com.bytedance.sdk.openadsdk.pc.ZAy> list) {
        if (this.ZAy == null) {
            this.ZAy = uLe.JXf();
        }
        if (this.ZAy == null) {
            return null;
        }
        int iZei = com.bytedance.sdk.openadsdk.core.settings.TH.JA().Zei();
        if (3 == iZei) {
            return this.ZAy.ZAy(this.ed.ZAy(this.ed.ZAy(list, false), System.currentTimeMillis(), this.ed.ed(), true), this.ed.ZAy(list), true);
        }
        if (2 == iZei) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObjectEd = this.ed.ed();
            this.ZAy.ZAy(this.ed.ZAy(this.ed.ZAy(list, true), jCurrentTimeMillis, jSONObjectEd, true), this.ed.ZAy(list), true);
            return this.ZAy.ZAy(this.ed.ZAy(this.ed.ed(list), jCurrentTimeMillis, jSONObjectEd, false), this.ed.ZAy(list), false);
        }
        return this.ZAy.ZAy(this.ed.ZAy(list, System.currentTimeMillis(), this.ed.ed(), false), this.ed.ZAy(list), false);
    }
}
