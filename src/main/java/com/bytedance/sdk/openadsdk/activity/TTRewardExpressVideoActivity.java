package com.bytedance.sdk.openadsdk.activity;

import android.os.Bundle;
import com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.ZAy.NJ;
import com.bytedance.sdk.openadsdk.component.reward.view.cMH;
import com.bytedance.sdk.openadsdk.core.model.VN;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.utils.GEA;
import com.bytedance.sdk.openadsdk.utils.gp;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class TTRewardExpressVideoActivity extends TTRewardVideoActivity {
    @Override // com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity, com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public boolean ZAy(long j, boolean z3) {
        cMH cmh = this.ed.Vgq;
        com.bytedance.sdk.openadsdk.pc.qQ qQVar = (cmh == null || cmh.ZAy() == null) ? new com.bytedance.sdk.openadsdk.pc.qQ() : this.ed.Vgq.ZAy().getAdShowTime();
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ed;
        zAy.hjQ.ZAy(zAy.Vgq.ed(), qQVar);
        HashMap map = new HashMap();
        cMH cmh2 = this.ed.Vgq;
        if (cmh2 != null) {
            map.put("dynamic_show_type", Integer.valueOf(cmh2.cMH()));
            JSONObject jSONObjectZAy = this.ed.Vgq.ZAy((JSONObject) null);
            if (jSONObjectZAy != null) {
                Iterator<String> itKeys = jSONObjectZAy.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    try {
                        map.put(next, jSONObjectZAy.get(next));
                    } catch (JSONException unused) {
                    }
                }
            }
        }
        this.ed.hjQ.ZAy(new JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardExpressVideoActivity.1
            boolean ZAy;

            @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.ZAy
            public void ZAy(long j9, int i7) {
                if (this.ZAy) {
                    return;
                }
                this.ZAy = true;
                TTRewardExpressVideoActivity.this.f18347pc.removeMessages(300);
                TTRewardExpressVideoActivity.this.nZD();
                TTRewardExpressVideoActivity.this.ed.hjQ.ZAy(j9, j9);
                TTRewardExpressVideoActivity.this.ed.Vgq.ed(true);
                ((TTRewardVideoActivity) TTRewardExpressVideoActivity.this).bzE = (int) (System.currentTimeMillis() / 1000);
                TTRewardExpressVideoActivity.this.Vgq();
                if (TTRewardExpressVideoActivity.this.ed.ed.iXK() == 36) {
                    com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy2 = TTRewardExpressVideoActivity.this.ed;
                    if (zAy2.JXf) {
                        zAy2.ycf.JXf().JXf(TTRewardExpressVideoActivity.this.ed.ed);
                        GEA.ed();
                    }
                }
                if (TTRewardExpressVideoActivity.this.ed.ed.iXK() == 21 && !TTRewardExpressVideoActivity.this.ed.ed.bzE()) {
                    TTRewardExpressVideoActivity.this.ed.ed.pc(true);
                    TTRewardExpressVideoActivity.this.ed.OB.uLe();
                }
                TTRewardExpressVideoActivity tTRewardExpressVideoActivity = TTRewardExpressVideoActivity.this;
                if (tTRewardExpressVideoActivity.par && tTRewardExpressVideoActivity.ed.Vgq.par()) {
                    return;
                }
                com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy3 = TTRewardExpressVideoActivity.this.ed;
                if (!zAy3.JXf) {
                    if (zAy3.ed.XC()) {
                        if (TTRewardExpressVideoActivity.this.ed.Vgq.cMH() == 1) {
                            TTRewardExpressVideoActivity.this.ed.SEt.JXf();
                            return;
                        }
                        return;
                    } else {
                        if (!hjQ.ys(TTRewardExpressVideoActivity.this.ed.ed)) {
                            TTRewardExpressVideoActivity.this.ed.hjQ.ZAy("skip", true);
                        }
                        TTRewardExpressVideoActivity.this.finish();
                        return;
                    }
                }
                if (zAy3.ed.XC()) {
                    if (TTRewardExpressVideoActivity.this.ed.Vgq.cMH() == 1) {
                        TTRewardExpressVideoActivity.this.ed.SEt.JXf();
                    }
                } else {
                    TTRewardExpressVideoActivity.this.ZAy(false, 5);
                    if (hjQ.ys(TTRewardExpressVideoActivity.this.ed.ed)) {
                        return;
                    }
                    TTRewardExpressVideoActivity.this.ed.hjQ.ZAy("skip", true);
                }
            }

            @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.ZAy
            public void ed(long j9, int i7) {
                TTRewardExpressVideoActivity.this.f18347pc.removeMessages(300);
                VN vn = TTRewardExpressVideoActivity.this.ed.OB.GEA;
                if (vn != null) {
                    vn.cMH();
                }
                if (TTRewardExpressVideoActivity.this.ed.hjQ.HFI()) {
                    TTRewardExpressVideoActivity.this.VN();
                    return;
                }
                TTRewardExpressVideoActivity.this.Vgq();
                TTRewardExpressVideoActivity.this.ed.hjQ.blP();
                TTRewardExpressVideoActivity tTRewardExpressVideoActivity = TTRewardExpressVideoActivity.this;
                com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy2 = tTRewardExpressVideoActivity.ed;
                if (zAy2.JXf) {
                    NJ nj = zAy2.hjQ;
                    nj.ZAy(!nj.SEt() ? 1 : 0, 2);
                    TTRewardExpressVideoActivity.this.ZAy(false, 3);
                } else {
                    tTRewardExpressVideoActivity.finish();
                }
                TTRewardExpressVideoActivity.this.ed.Vgq.ZAy(true);
            }

            @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.ZAy
            public void ZAy() {
                TTRewardExpressVideoActivity.this.f18347pc.removeMessages(300);
                TTRewardExpressVideoActivity.this.nZD();
                TTRewardExpressVideoActivity.this.Vgq();
                TTRewardExpressVideoActivity tTRewardExpressVideoActivity = TTRewardExpressVideoActivity.this;
                com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy2 = tTRewardExpressVideoActivity.ed;
                if (zAy2.JXf) {
                    NJ nj = zAy2.hjQ;
                    nj.ZAy(!nj.SEt() ? 1 : 0, !TTRewardExpressVideoActivity.this.ed.hjQ.SEt() ? 1 : 0);
                    TTRewardExpressVideoActivity.this.ZAy(false, 6);
                } else {
                    tTRewardExpressVideoActivity.finish();
                }
                TTRewardExpressVideoActivity.this.ed.hjQ.blP();
            }

            @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.ZAy
            public void ZAy(long j9, long j10) {
                com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy2 = TTRewardExpressVideoActivity.this.ed;
                if (!zAy2.RW && zAy2.hjQ.HFI()) {
                    TTRewardExpressVideoActivity.this.ed.hjQ.nZD();
                }
                if (TTRewardExpressVideoActivity.this.ed.cMH.get()) {
                    return;
                }
                TTRewardExpressVideoActivity.this.f18347pc.removeMessages(300);
                if (j9 != TTRewardExpressVideoActivity.this.ed.hjQ.TH()) {
                    TTRewardExpressVideoActivity.this.nZD();
                }
                if (TTRewardExpressVideoActivity.this.ed.hjQ.HFI()) {
                    TTRewardExpressVideoActivity.this.ed.hjQ.ZAy(j9, j10);
                    int iTkq = TTRewardExpressVideoActivity.this.ed.ed.Tkq();
                    boolean z7 = TTRewardExpressVideoActivity.this.ed.Vgq.JEb() && iTkq >= 0;
                    TTRewardExpressVideoActivity tTRewardExpressVideoActivity = TTRewardExpressVideoActivity.this;
                    long j11 = j9 / 1000;
                    tTRewardExpressVideoActivity.HFI = (int) (tTRewardExpressVideoActivity.ed.hjQ.Dvk() - j11);
                    int i7 = (int) j11;
                    if ((TTRewardExpressVideoActivity.this.ed.VN.get() || TTRewardExpressVideoActivity.this.ed.par.get()) && TTRewardExpressVideoActivity.this.ed.hjQ.HFI()) {
                        TTRewardExpressVideoActivity.this.ed.hjQ.nZD();
                    }
                    TTRewardExpressVideoActivity.this.ed.OB.ys(i7);
                    if (TTRewardExpressVideoActivity.this.ed.hjQ.pc()) {
                        gp gpVar = TTRewardExpressVideoActivity.this.JEb;
                        if (gpVar != null) {
                            gpVar.ZAy(j9);
                            return;
                        }
                        return;
                    }
                    gp gpVar2 = TTRewardExpressVideoActivity.this.JEb;
                    if (gpVar2 == null || !gpVar2.ZAy()) {
                        TTRewardExpressVideoActivity.this.ed(j9, j10);
                        cMH cmh3 = TTRewardExpressVideoActivity.this.ed.Vgq;
                        if (cmh3 != null && cmh3.ZAy() != null) {
                            TTRewardExpressVideoActivity.this.ed.Vgq.ZAy().setTime(String.valueOf(TTRewardExpressVideoActivity.this.HFI), i7, 0, false);
                            TTRewardExpressVideoActivity.this.ed.Vgq.ZAy().ZAy(j9, j10);
                        }
                        TTRewardExpressVideoActivity tTRewardExpressVideoActivity2 = TTRewardExpressVideoActivity.this;
                        int i9 = tTRewardExpressVideoActivity2.HFI;
                        if (i9 > 0) {
                            if (!z7) {
                                tTRewardExpressVideoActivity2.ed.SEt.ZAy(String.valueOf(i9), null);
                                return;
                            }
                            if (i7 < iTkq) {
                                tTRewardExpressVideoActivity2.ed.SEt.ZAy(String.valueOf(i9), null);
                                return;
                            }
                            if (tTRewardExpressVideoActivity2.ed.ed.iXK() != 5 && TTRewardExpressVideoActivity.this.ed.ed.iXK() != 33) {
                                TTRewardExpressVideoActivity.this.ed.ZAy(true);
                                TTRewardExpressVideoActivity tTRewardExpressVideoActivity3 = TTRewardExpressVideoActivity.this;
                                tTRewardExpressVideoActivity3.ed.SEt.ZAy(String.valueOf(tTRewardExpressVideoActivity3.HFI), TTAdDislikeToast.getSkipText());
                                TTRewardExpressVideoActivity.this.ed.SEt.ys(true);
                                return;
                            }
                            TTRewardExpressVideoActivity tTRewardExpressVideoActivity4 = TTRewardExpressVideoActivity.this;
                            tTRewardExpressVideoActivity4.ed.SEt.ZAy(String.valueOf(tTRewardExpressVideoActivity4.HFI), null);
                        }
                    }
                }
            }
        });
        boolean zZAy = this.ed.hjQ.ZAy(j, z3, map, this.JXf);
        if (zZAy && !z3) {
            ((TTRewardVideoActivity) this).TH = (int) (System.currentTimeMillis() / 1000);
        }
        return zZAy;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        zJF();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public boolean ycf() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void ys() {
    }
}
