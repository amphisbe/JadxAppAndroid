package com.bytedance.sdk.openadsdk.component.reward;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.os.SystemClock;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.component.utils.ed;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.activity.TTAdActivity;
import com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTInterstitialActivity;
import com.bytedance.sdk.openadsdk.activity.TTInterstitialExpressActivity;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uH;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.RMZ;
import com.bytedance.sdk.openadsdk.utils.zJF;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class HFI extends PAGInterstitialAd {
    private boolean CjQ;
    private boolean JEb;
    private com.bytedance.sdk.openadsdk.ZAy.JXf.ed JXf;
    private final Context ZAy;
    private final com.bytedance.sdk.openadsdk.core.model.ZAy ed;
    private final AtomicBoolean ys = new AtomicBoolean(false);
    private boolean HFI = false;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private boolean f18416pc = false;
    private final String qQ = zJF.ZAy();

    public HFI(Context context, com.bytedance.sdk.openadsdk.core.model.ZAy zAy) {
        this.ZAy = context;
        this.ed = zAy;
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
            VN.JXf("TTFullScreenVideoAdImpl", th.getMessage());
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

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void setAdInteractionCallback(PAGInterstitialAdInteractionCallback pAGInterstitialAdInteractionCallback) {
        this.JXf = new com.bytedance.sdk.openadsdk.component.JXf.ZAy(pAGInterstitialAdInteractionCallback);
        ZAy(1);
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void setAdInteractionListener(PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener) {
        this.JXf = new com.bytedance.sdk.openadsdk.component.JXf.ZAy(pAGInterstitialAdInteractionListener);
        ZAy(1);
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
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
            throw new IllegalStateException("Cannot be called in a child thread —— TTFullScreenVideoAd.showFullScreenVideoAd");
        }
        List<hjQ> listPc = this.ed.pc();
        if (listPc != null) {
            Iterator<hjQ> it = listPc.iterator();
            while (it.hasNext()) {
                IPMiBroadcastReceiver.ZAy(this.ZAy, it.next());
            }
        }
        if (this.ys.get()) {
            return;
        }
        this.ys.set(true);
        if (hjqHFI == null || (hjqHFI.JA() == null && hjqHFI.sSc() == null)) {
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjqHFI, "fullscreen_interstitial_ad", "materialMeta error ");
            return;
        }
        Context contextZAy = activity == null ? this.ZAy : activity;
        if (contextZAy == null) {
            contextZAy = uLe.ZAy();
        }
        Intent intent = CjQ.ZAy(this.ed) ? new Intent(contextZAy, (Class<?>) TTAdActivity.class) : ZAy(hjqHFI) ? com.bytedance.sdk.openadsdk.component.reward.ed.CjQ.ZAy(hjqHFI) ? new Intent(contextZAy, (Class<?>) TTInterstitialExpressActivity.class) : new Intent(contextZAy, (Class<?>) TTFullScreenExpressVideoActivity.class) : com.bytedance.sdk.openadsdk.component.reward.ed.CjQ.ZAy(hjqHFI) ? new Intent(contextZAy, (Class<?>) TTInterstitialActivity.class) : new Intent(contextZAy, (Class<?>) TTFullScreenVideoActivity.class);
        intent.putExtra("start_show_time", SystemClock.elapsedRealtime());
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ed.ZAy(intent, activity, this.f18416pc, this.ed, this.qQ);
        intent.putExtra("is_verity_playable", this.HFI);
        if (!com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            uH.ZAy().ZAy(this.JXf);
            this.JXf = null;
        }
        final boolean z3 = com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("start_activity_async", 0) == 1;
        if (z3) {
            com.bytedance.sdk.openadsdk.uLe.JXf.ZAy(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.component.reward.HFI.1
                @Override // com.bytedance.sdk.openadsdk.uLe.pc
                public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                    com.bytedance.sdk.openadsdk.uLe.ed.ZAy zAy2 = new com.bytedance.sdk.openadsdk.uLe.ed.ZAy();
                    zAy2.ed("start_activity");
                    zAy2.pc("fullscreen_interstitial_ad");
                    return zAy2;
                }
            });
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.bytedance.sdk.component.utils.ed.ZAy(contextZAy, intent, new ed.InterfaceC0090ed() { // from class: com.bytedance.sdk.openadsdk.component.reward.HFI.2
            @Override // com.bytedance.sdk.component.utils.ed.InterfaceC0090ed
            public void ZAy() {
                if (HFI.this.HFI) {
                    try {
                        com.bytedance.sdk.openadsdk.GEA.JXf.ZAy().ZAy(hjqHFI.JA().QgL());
                    } catch (Throwable unused) {
                    }
                }
                if (z3) {
                    com.bytedance.sdk.openadsdk.uLe.JXf.ed(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.component.reward.HFI.2.1
                        @Override // com.bytedance.sdk.openadsdk.uLe.pc
                        public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                            com.bytedance.sdk.openadsdk.uLe.ed.ZAy zAy2 = new com.bytedance.sdk.openadsdk.uLe.ed.ZAy();
                            zAy2.ed("start_activity");
                            zAy2.pc("fullscreen_interstitial_ad");
                            return zAy2;
                        }
                    });
                    final long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    com.bytedance.sdk.openadsdk.GEA.JXf.ZAy("start_activity_action", false, new com.bytedance.sdk.openadsdk.GEA.ed() { // from class: com.bytedance.sdk.openadsdk.component.reward.HFI.2.2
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
                if (HFI.this.HFI) {
                    try {
                        com.bytedance.sdk.openadsdk.GEA.JXf.ZAy().ZAy(hjqHFI.JA().QgL(), -1, th != null ? th.getMessage() : "playable tool error open");
                    } catch (Throwable unused) {
                    }
                }
                com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjqHFI, "fullscreen_interstitial_ad", "activity start  fail ");
                if (z3) {
                    com.bytedance.sdk.openadsdk.uLe.JXf.JXf(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.component.reward.HFI.2.3
                        @Override // com.bytedance.sdk.openadsdk.uLe.pc
                        public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                            com.bytedance.sdk.openadsdk.uLe.ed.ZAy zAy2 = new com.bytedance.sdk.openadsdk.uLe.ed.ZAy();
                            zAy2.ed("start_activity");
                            zAy2.pc("fullscreen_interstitial_ad");
                            return zAy2;
                        }
                    });
                }
            }
        }, true);
        ZAy.ZAy(this.ed.HFI(), this.f18416pc, false);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d9) {
        if (this.CjQ) {
            return;
        }
        RMZ.ZAy(this.ed.HFI(), d9);
        this.CjQ = true;
    }

    public void ZAy(boolean z3) {
        this.HFI = z3;
    }

    public void ZAy() {
        if (this.ys.get()) {
            return;
        }
        this.f18416pc = true;
    }

    private static boolean ZAy(hjQ hjq) {
        if (hjq == null) {
            return false;
        }
        return hjq.ys();
    }

    private void ZAy(final int i7) {
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            Dvk.JXf(new com.bytedance.sdk.component.CjQ.CjQ("FullScreen_registerMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.component.reward.HFI.3
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.multipro.aidl.ZAy ZAy = com.bytedance.sdk.openadsdk.multipro.aidl.ZAy.ZAy();
                    if (i7 != 1 || HFI.this.JXf == null) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.multipro.aidl.ed.JXf jXf = new com.bytedance.sdk.openadsdk.multipro.aidl.ed.JXf(HFI.this.JXf);
                    IListenerManager iListenerManagerAsInterface = IListenerManager.Stub.asInterface(ZAy.ZAy(1));
                    if (iListenerManagerAsInterface != null) {
                        try {
                            iListenerManagerAsInterface.registerFullVideoListener(HFI.this.qQ, jXf);
                        } catch (RemoteException e2) {
                            VN.JXf("TTFullScreenVideoAdImpl", e2.getMessage());
                        }
                    }
                }
            }, 5);
        }
    }
}
