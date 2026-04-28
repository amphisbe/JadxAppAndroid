package com.bytedance.sdk.openadsdk.component.reward;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.component.utils.ed;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.activity.TTAdActivity;
import com.bytedance.sdk.openadsdk.activity.TTRewardExpressVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uH;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.RMZ;
import com.bytedance.sdk.openadsdk.utils.zJF;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class CjQ extends PAGRewardedAd {
    private boolean CjQ;
    private boolean JEb;
    private final AdSlot JXf;
    private final Context ZAy;
    private final com.bytedance.sdk.openadsdk.core.model.ZAy ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.ZAy.ys.ZAy f18414pc;
    private boolean ys;
    private final AtomicBoolean HFI = new AtomicBoolean(false);
    private final String qQ = zJF.ZAy();

    public CjQ(Context context, com.bytedance.sdk.openadsdk.core.model.ZAy zAy, AdSlot adSlot) {
        this.ZAy = context;
        this.ed = zAy;
        this.JXf = adSlot;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        com.bytedance.sdk.openadsdk.core.model.ZAy zAy = this.ed;
        if (zAy == null || zAy.HFI() == null || this.ed.HFI().oS() == null) {
            return null;
        }
        try {
            return this.ed.HFI().oS().get(str);
        } catch (Throwable th) {
            VN.JXf("TTRewardVideoAdImpl", th.getMessage());
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        com.bytedance.sdk.openadsdk.core.model.ZAy zAy = this.ed;
        if (zAy == null || zAy.HFI() == null) {
            return null;
        }
        return this.ed.HFI().oS();
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d9, String str, String str2) {
        if (this.JEb) {
            return;
        }
        RMZ.ZAy(this.ed.HFI(), d9, str, str2);
        this.JEb = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void setAdInteractionCallback(PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback) {
        this.f18414pc = new JEb(pAGRewardedAdInteractionCallback);
        ZAy(0);
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void setAdInteractionListener(PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener) {
        this.f18414pc = new JEb(pAGRewardedAdInteractionListener);
        ZAy(0);
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void show(Activity activity) {
        if (activity != null && activity.isFinishing()) {
            activity = null;
        }
        com.bytedance.sdk.openadsdk.core.model.ZAy zAy = this.ed;
        if (zAy == null || !zAy.ys()) {
            return;
        }
        final hjQ hjqHFI = this.ed.HFI();
        if (!com.bykv.vk.openvk.ZAy.ZAy.ed.ed.ZAy.ZAy()) {
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjqHFI, "fullscreen_interstitial_ad", "showFullScreenVideoAd error2: not main looper");
            throw new IllegalStateException("Cannot be called in a child thread —— TTRewardVideoAd.showRewardVideoAd");
        }
        List<hjQ> listPc = this.ed.pc();
        if (listPc != null) {
            Iterator<hjQ> it = listPc.iterator();
            while (it.hasNext()) {
                IPMiBroadcastReceiver.ZAy(this.ZAy, it.next());
            }
        }
        if (this.HFI.compareAndSet(false, true)) {
            if (hjqHFI == null || hjqHFI.JA() == null) {
                com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjqHFI, "fullscreen_interstitial_ad", "materialMeta error ");
                return;
            }
            Context contextZAy = activity == null ? this.ZAy : activity;
            if (contextZAy == null) {
                contextZAy = uLe.ZAy();
            }
            Intent intent = ZAy(this.ed) ? new Intent(contextZAy, (Class<?>) TTAdActivity.class) : ZAy(hjqHFI) ? new Intent(contextZAy, (Class<?>) TTRewardExpressVideoActivity.class) : new Intent(contextZAy, (Class<?>) TTRewardVideoActivity.class);
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ed.ZAy(intent, activity, this.ys, this.ed, this.qQ);
            intent.putExtra("media_extra", this.JXf.getMediaExtra());
            intent.putExtra(TTVideoEngineInterface.PLAY_API_KEY_USERID, this.JXf.getUserID());
            intent.putExtra("start_show_time", SystemClock.elapsedRealtime());
            if (!com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
                uH.ZAy().ZAy(this.f18414pc);
                this.f18414pc = null;
            }
            final boolean z3 = com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("start_activity_async", 0) == 1;
            if (z3) {
                com.bytedance.sdk.openadsdk.uLe.JXf.ZAy(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.component.reward.CjQ.1
                    @Override // com.bytedance.sdk.openadsdk.uLe.pc
                    public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                        com.bytedance.sdk.openadsdk.uLe.ed.ZAy zAy2 = new com.bytedance.sdk.openadsdk.uLe.ed.ZAy();
                        zAy2.ed("start_activity");
                        zAy2.pc("rewarded_video");
                        return zAy2;
                    }
                });
            }
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            com.bytedance.sdk.component.utils.ed.ZAy(contextZAy, intent, new ed.InterfaceC0090ed() { // from class: com.bytedance.sdk.openadsdk.component.reward.CjQ.2
                @Override // com.bytedance.sdk.component.utils.ed.InterfaceC0090ed
                public void ZAy() {
                    if (z3) {
                        com.bytedance.sdk.openadsdk.uLe.JXf.ed(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.component.reward.CjQ.2.1
                            @Override // com.bytedance.sdk.openadsdk.uLe.pc
                            public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                                com.bytedance.sdk.openadsdk.uLe.ed.ZAy zAy2 = new com.bytedance.sdk.openadsdk.uLe.ed.ZAy();
                                zAy2.ed("start_activity");
                                zAy2.pc("rewarded_video");
                                return zAy2;
                            }
                        });
                        final long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                        com.bytedance.sdk.openadsdk.GEA.JXf.ZAy("start_activity_action", false, new com.bytedance.sdk.openadsdk.GEA.ed() { // from class: com.bytedance.sdk.openadsdk.component.reward.CjQ.2.2
                            @Override // com.bytedance.sdk.openadsdk.GEA.ed
                            public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("duration", jElapsedRealtime2);
                                return com.bytedance.sdk.openadsdk.GEA.ZAy.pc.ed().ZAy("start_activity_action").ed(jSONObject.toString());
                            }
                        });
                    }
                }

                @Override // com.bytedance.sdk.component.utils.ed.InterfaceC0090ed
                public void ZAy(Throwable th) {
                    com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjqHFI, "fullscreen_interstitial_ad", "activity start  fail ");
                    if (z3) {
                        com.bytedance.sdk.openadsdk.uLe.JXf.JXf(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.component.reward.CjQ.2.3
                            @Override // com.bytedance.sdk.openadsdk.uLe.pc
                            public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                                com.bytedance.sdk.openadsdk.uLe.ed.ZAy zAy2 = new com.bytedance.sdk.openadsdk.uLe.ed.ZAy();
                                zAy2.ed("start_activity");
                                zAy2.pc("rewarded_video");
                                return zAy2;
                            }
                        });
                    }
                }
            }, true);
            ZAy.ZAy(this.ed.HFI(), this.ys, true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d9) {
        if (this.CjQ) {
            return;
        }
        RMZ.ZAy(this.ed.HFI(), d9);
        this.CjQ = true;
    }

    public void ZAy() {
        if (this.HFI.get()) {
            return;
        }
        this.ys = true;
    }

    private static boolean ZAy(hjQ hjq) {
        if (hjq == null) {
            return false;
        }
        return hjq.ys();
    }

    private void ZAy(final int i7) {
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            Dvk.JXf(new com.bytedance.sdk.component.CjQ.CjQ("Reward_registerMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.component.reward.CjQ.3
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.multipro.aidl.ZAy ZAy = com.bytedance.sdk.openadsdk.multipro.aidl.ZAy.ZAy();
                    if (i7 != 0 || CjQ.this.f18414pc == null) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.multipro.aidl.ed.pc pcVar = new com.bytedance.sdk.openadsdk.multipro.aidl.ed.pc(CjQ.this.f18414pc);
                    IListenerManager iListenerManagerAsInterface = IListenerManager.Stub.asInterface(ZAy.ZAy(0));
                    if (iListenerManagerAsInterface != null) {
                        try {
                            iListenerManagerAsInterface.registerRewardVideoListener(CjQ.this.qQ, pcVar);
                        } catch (RemoteException e2) {
                            VN.JXf("TTRewardVideoAdImpl", e2.getMessage());
                        }
                    }
                }
            }, 5);
        }
    }

    public static boolean ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy) {
        hjQ hjqHFI;
        if (zAy == null || (hjqHFI = zAy.HFI()) == null || com.bytedance.sdk.openadsdk.core.model.VN.JXf(hjqHFI)) {
            return false;
        }
        if (hjqHFI.pOH()) {
            return true;
        }
        try {
            String strZAy = com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("rviv_new_arch", (String) null);
            if (TextUtils.isEmpty(strZAy)) {
                return false;
            }
            JSONArray jSONArray = new JSONArray(strZAy);
            for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                int i9 = jSONArray.getInt(i7);
                if (hjQ.iXK(hjqHFI.iXK())) {
                    if (hjqHFI.pOH() && hjqHFI.iXK() == i9) {
                        return true;
                    }
                } else if (hjqHFI.iXK() == i9) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }
}
