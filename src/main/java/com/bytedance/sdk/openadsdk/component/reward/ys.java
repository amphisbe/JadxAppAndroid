package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.Vgq;
import com.bytedance.sdk.component.utils.YF;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.core.QgL.JXf.ZAy;
import com.bytedance.sdk.openadsdk.core.VN;
import com.bytedance.sdk.openadsdk.core.lw;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.model.ycf;
import com.bytedance.sdk.openadsdk.core.nZD;
import com.bytedance.sdk.openadsdk.core.uLe;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ys {
    private static volatile ys ZAy;
    private final Context ed;
    private com.bytedance.sdk.component.CjQ.CjQ ys;
    private final AtomicBoolean JXf = new AtomicBoolean(false);

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final List<JXf> f18453pc = Collections.synchronizedList(new ArrayList());
    private final Vgq.ZAy HFI = new Vgq.ZAy() { // from class: com.bytedance.sdk.openadsdk.component.reward.ys.2
        @Override // com.bytedance.sdk.component.utils.Vgq.ZAy
        public void ZAy(Context context, Intent intent, boolean z3, int i7) {
            if (z3) {
                if (ys.this.ys == null) {
                    ys ysVar = ys.this;
                    ysVar.ys = new com.bytedance.sdk.openadsdk.component.reward.ed("fsv net connect task", ysVar.f18453pc);
                }
                com.bytedance.sdk.component.utils.JEb.ZAy().post(ys.this.ys);
            }
        }
    };

    public static class JXf extends com.bytedance.sdk.component.CjQ.CjQ {
        final com.bytedance.sdk.openadsdk.core.model.ZAy JXf;
        final hjQ ZAy;
        final AdSlot ed;

        public JXf(hjQ hjq, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.ZAy zAy) {
            super("Fullscreen Task");
            this.ZAy = hjq;
            this.ed = adSlot;
            this.JXf = zAy;
        }

        @Override // java.lang.Runnable
        public void run() {
            hjQ hjq = this.ZAy;
            if (hjq == null || hjq.JA() == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.core.QgL.ZAy.ed edVarZAy = hjQ.ZAy(CacheDirFactory.getICacheDir(this.ZAy.DI()).ZAy(), this.ZAy);
            edVarZAy.ZAy("material_meta", this.ZAy);
            edVarZAy.ZAy("ad_slot", this.ed);
            com.bytedance.sdk.openadsdk.core.QgL.ys.ZAy.ZAy(edVarZAy, new com.bykv.vk.openvk.ZAy.ZAy.ZAy.ys.ed() { // from class: com.bytedance.sdk.openadsdk.component.reward.ys.JXf.1
                @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ys.ZAy.InterfaceC0046ZAy
                public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf, int i7, String str) {
                }

                @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ys.ZAy.InterfaceC0046ZAy
                public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf, int i7) {
                    pc pcVarZAy = pc.ZAy(uLe.ZAy());
                    JXf jXf2 = JXf.this;
                    pcVarZAy.ZAy(jXf2.ed, jXf2.JXf);
                }
            });
        }
    }

    public static class ZAy implements PAGInterstitialAdLoadListener {
        private final com.bytedance.sdk.openadsdk.core.model.ZAy JXf;
        private final Context ZAy;
        private final AdSlot ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private final PAGInterstitialAdLoadListener f18458pc;
        private final boolean ys;

        public ZAy(Context context, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.ZAy zAy, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener, boolean z3) {
            this.ZAy = context;
            this.ed = adSlot;
            this.JXf = zAy;
            this.f18458pc = pAGInterstitialAdLoadListener;
            this.ys = z3;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(PAGInterstitialAd pAGInterstitialAd) {
            ys.ZAy(this.ZAy).ZAy(this.ed, this.JXf, this.f18458pc, pAGInterstitialAd, this.ys);
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.HFI
        public void onError(int i7, String str) {
            PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener = this.f18458pc;
            if (pAGInterstitialAdLoadListener != null) {
                pAGInterstitialAdLoadListener.onError(i7, str);
            }
        }
    }

    public static class ed implements PAGInterstitialAdLoadListener {
        private final AtomicInteger JXf;
        private final PAGInterstitialAdLoadListener ZAy;
        private final AtomicBoolean ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private final com.bytedance.sdk.openadsdk.core.model.ZAy f18459pc;

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.HFI
        public void onError(int i7, String str) {
            if (this.JXf.decrementAndGet() > 0 || !this.ed.compareAndSet(false, true)) {
                return;
            }
            this.ZAy.onError(i7, str);
            com.bytedance.sdk.openadsdk.GEA.JXf.ZAy("choose_ad_load_error", false, new com.bytedance.sdk.openadsdk.GEA.ed() { // from class: com.bytedance.sdk.openadsdk.component.reward.ys.ed.1
                @Override // com.bytedance.sdk.openadsdk.GEA.ed
                public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("req_id", ed.this.f18459pc.ed());
                    return com.bytedance.sdk.openadsdk.GEA.ZAy.pc.ed().ZAy("choose_ad_load_error").ed(jSONObject.toString());
                }
            });
        }

        private ed(PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener, com.bytedance.sdk.openadsdk.core.model.ZAy zAy) {
            this.ed = new AtomicBoolean(false);
            this.ZAy = pAGInterstitialAdLoadListener;
            this.f18459pc = zAy;
            this.JXf = new AtomicInteger(ZAy());
        }

        private int ZAy() {
            if (!this.f18459pc.ys()) {
                return 0;
            }
            int i7 = 0;
            for (int i9 = 0; i9 < this.f18459pc.pc().size(); i9++) {
                hjQ hjq = this.f18459pc.pc().get(i9);
                if (hjq != null && !Ztl.JXf(hjq) && hjq.JA() != null) {
                    i7++;
                }
            }
            return i7;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(PAGInterstitialAd pAGInterstitialAd) {
            this.JXf.decrementAndGet();
            if (this.ZAy == null || !this.ed.compareAndSet(false, true)) {
                return;
            }
            this.ZAy.onAdLoaded(pAGInterstitialAd);
        }
    }

    private ys(Context context) {
        this.ed = context == null ? uLe.ZAy() : context.getApplicationContext();
        JXf();
    }

    private void pc(final AdSlot adSlot, final PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        com.bytedance.sdk.openadsdk.core.model.Vgq vgq = new com.bytedance.sdk.openadsdk.core.model.Vgq();
        vgq.JXf = 1;
        if (uLe.pc().par(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            vgq.JEb = 2;
        }
        uLe.JXf().ZAy(adSlot, vgq, 8, new lw.ZAy() { // from class: com.bytedance.sdk.openadsdk.component.reward.ys.8
            @Override // com.bytedance.sdk.openadsdk.core.lw.ZAy
            public void ZAy(int i7, String str) {
                PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener2 = pAGInterstitialAdLoadListener;
                if (pAGInterstitialAdLoadListener2 != null) {
                    pAGInterstitialAdLoadListener2.onError(i7, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.lw.ZAy
            public void ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy, com.bytedance.sdk.openadsdk.core.model.JXf jXf) {
                if (zAy.pc() != null && !zAy.pc().isEmpty()) {
                    bzE bze = new bzE(ys.this.ed, zAy);
                    if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                        com.bytedance.sdk.openadsdk.VN.ZAy.pc.ZAy().ZAy(zAy.pc().isEmpty() ? null : zAy.pc().get(0));
                        com.bytedance.sdk.openadsdk.GEA.JXf.ZAy(zAy.HFI(), System.currentTimeMillis() - jCurrentTimeMillis);
                    }
                    if (pAGInterstitialAdLoadListener != null && uLe.pc().uLe() == 0) {
                        ys.this.ZAy(adSlot, zAy, pAGInterstitialAdLoadListener, (PAGInterstitialAd) bze.ZAy(), false);
                    }
                    ys.this.ZAy(zAy, bze, adSlot, false, pAGInterstitialAdLoadListener);
                    return;
                }
                PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener2 = pAGInterstitialAdLoadListener;
                if (pAGInterstitialAdLoadListener2 != null) {
                    pAGInterstitialAdLoadListener2.onError(-3, com.bytedance.sdk.openadsdk.core.CjQ.ZAy(-3));
                    jXf.ZAy(-3);
                    jXf.JXf(5);
                    com.bytedance.sdk.openadsdk.core.model.JXf.ZAy(jXf);
                }
            }
        });
    }

    public void finalize() throws Throwable {
        super.finalize();
        if (this.ys != null) {
            try {
                com.bytedance.sdk.component.utils.JEb.ZAy().removeCallbacks(this.ys);
            } catch (Exception unused) {
            }
            this.ys = null;
        }
        pc();
    }

    private void JXf(final AdSlot adSlot) {
        if (pc.ZAy(this.ed).ed(adSlot.getCodeId(), false) != null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.model.Vgq vgq = new com.bytedance.sdk.openadsdk.core.model.Vgq();
        vgq.JXf = 2;
        if (uLe.pc().par(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            vgq.JEb = 2;
        }
        uLe.JXf().ZAy(adSlot, vgq, 8, new lw.ZAy() { // from class: com.bytedance.sdk.openadsdk.component.reward.ys.3
            @Override // com.bytedance.sdk.openadsdk.core.lw.ZAy
            public void ZAy(int i7, String str) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.lw.ZAy
            public void ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy, com.bytedance.sdk.openadsdk.core.model.JXf jXf) {
                if (zAy.pc() == null || zAy.pc().isEmpty()) {
                    return;
                }
                ys.this.ZAy(zAy, new bzE(ys.this.ed, zAy), adSlot, true, (PAGInterstitialAdLoadListener) null);
            }
        });
    }

    private void ed(final AdSlot adSlot) {
        com.bytedance.sdk.openadsdk.core.model.Vgq vgq = new com.bytedance.sdk.openadsdk.core.model.Vgq();
        vgq.JXf = 2;
        if (uLe.pc().par(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            vgq.JEb = 2;
        }
        uLe.JXf().ZAy(adSlot, vgq, 8, (VN) new nZD() { // from class: com.bytedance.sdk.openadsdk.component.reward.ys.1
            boolean ZAy = false;

            @Override // com.bytedance.sdk.openadsdk.core.nZD, com.bytedance.sdk.openadsdk.core.lw.ZAy
            public void ZAy(int i7, String str) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.nZD, com.bytedance.sdk.openadsdk.core.VN
            public String ZAy() {
                return pc.ZAy(ys.this.ed).ZAy(adSlot.getCodeId(), false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.nZD, com.bytedance.sdk.openadsdk.core.VN
            public boolean ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy) {
                boolean zZAy = pc.ZAy(ys.this.ed).ZAy(zAy);
                this.ZAy = zZAy;
                return zZAy;
            }

            @Override // com.bytedance.sdk.openadsdk.core.nZD, com.bytedance.sdk.openadsdk.core.lw.ZAy
            public void ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy, com.bytedance.sdk.openadsdk.core.model.JXf jXf) {
                if (this.ZAy || zAy.pc() == null || zAy.pc().isEmpty()) {
                    return;
                }
                ys.this.ZAy(zAy, new bzE(ys.this.ed, zAy), adSlot, true, (PAGInterstitialAdLoadListener) null);
            }
        });
    }

    public static ys ZAy(Context context) {
        if (ZAy == null) {
            synchronized (ys.class) {
                try {
                    if (ZAy == null) {
                        ZAy = new ys(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ZAy;
    }

    private void ed(final AdSlot adSlot, final PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        com.bytedance.sdk.openadsdk.core.model.Vgq vgq = new com.bytedance.sdk.openadsdk.core.model.Vgq();
        vgq.JXf = 1;
        if (uLe.pc().par(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            vgq.JEb = 2;
        }
        uLe.JXf().ZAy(adSlot, vgq, 8, (VN) new nZD() { // from class: com.bytedance.sdk.openadsdk.component.reward.ys.4
            boolean ZAy = false;

            @Override // com.bytedance.sdk.openadsdk.core.nZD, com.bytedance.sdk.openadsdk.core.lw.ZAy
            public void ZAy(int i7, String str) {
                PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener2 = pAGInterstitialAdLoadListener;
                if (pAGInterstitialAdLoadListener2 != null) {
                    pAGInterstitialAdLoadListener2.onError(i7, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.nZD, com.bytedance.sdk.openadsdk.core.lw.ZAy
            public void ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy, com.bytedance.sdk.openadsdk.core.model.JXf jXf) {
                if (zAy.pc() != null && !zAy.pc().isEmpty()) {
                    bzE bze = new bzE(ys.this.ed, zAy);
                    if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                        com.bytedance.sdk.openadsdk.VN.ZAy.pc.ZAy().ZAy(zAy.pc().isEmpty() ? null : zAy.pc().get(0));
                        com.bytedance.sdk.openadsdk.GEA.JXf.ZAy(zAy.HFI(), System.currentTimeMillis() - jCurrentTimeMillis);
                    }
                    if (pAGInterstitialAdLoadListener != null && uLe.pc().uLe() == 0) {
                        ys.this.ZAy(adSlot, zAy, pAGInterstitialAdLoadListener, bze.ZAy(), this.ZAy);
                    }
                    ys.this.ZAy(zAy, bze, adSlot, false, pAGInterstitialAdLoadListener);
                    return;
                }
                PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener2 = pAGInterstitialAdLoadListener;
                if (pAGInterstitialAdLoadListener2 != null) {
                    pAGInterstitialAdLoadListener2.onError(-3, com.bytedance.sdk.openadsdk.core.CjQ.ZAy(-3));
                    jXf.ZAy(-3);
                    jXf.JXf(5);
                    com.bytedance.sdk.openadsdk.core.model.JXf.ZAy(jXf);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.nZD, com.bytedance.sdk.openadsdk.core.VN
            public String ZAy() {
                if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                    return null;
                }
                String strZAy = pc.ZAy(ys.this.ed).ZAy(adSlot.getCodeId(), true);
                if (TextUtils.isEmpty(strZAy)) {
                    return null;
                }
                return strZAy;
            }

            @Override // com.bytedance.sdk.openadsdk.core.nZD, com.bytedance.sdk.openadsdk.core.VN
            public boolean ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy) {
                boolean zZAy = pc.ZAy(ys.this.ed).ZAy(zAy);
                this.ZAy = zZAy;
                return zZAy;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pc(AdSlot adSlot) {
        if (ed() != 2) {
            return;
        }
        pc.ZAy(this.ed).ZAy(adSlot.getCodeId());
    }

    private void JXf(AdSlot adSlot, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) throws Throwable {
        com.bytedance.sdk.openadsdk.core.model.ZAy zAyEd;
        if (TextUtils.isEmpty(adSlot.getBidAdm()) && (zAyEd = pc.ZAy(this.ed).ed(adSlot.getCodeId(), true)) != null && zAyEd.ys()) {
            ZAy(adSlot, zAyEd, pAGInterstitialAdLoadListener);
        } else {
            pc(adSlot, pAGInterstitialAdLoadListener);
        }
    }

    private void pc() {
        if (this.JXf.get()) {
            this.JXf.set(false);
            try {
                Vgq.ZAy(this.HFI);
            } catch (Exception unused) {
            }
        }
    }

    public void ZAy() {
        try {
            pc.ZAy(this.ed).ZAy();
        } catch (Throwable unused) {
        }
    }

    public void ZAy(AdSlot adSlot) {
        if (adSlot == null || TextUtils.isEmpty(adSlot.getCodeId()) || !TextUtils.isEmpty(adSlot.getBidAdm())) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.utils.ed.ZAy()) {
            ed(adSlot);
        } else {
            JXf(adSlot);
        }
    }

    private void JXf() {
        if (this.JXf.get()) {
            return;
        }
        this.JXf.set(true);
        Vgq.ZAy(this.HFI, this.ed);
    }

    public static int ed() {
        return com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("ivrv_load_ad_cache_strategy", 0);
    }

    public void ZAy(AdSlot adSlot, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) throws Throwable {
        if (com.bytedance.sdk.openadsdk.utils.ed.ZAy()) {
            ed(adSlot, pAGInterstitialAdLoadListener);
        } else {
            JXf(adSlot, pAGInterstitialAdLoadListener);
        }
    }

    private void ZAy(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.ZAy zAy, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) throws Throwable {
        hjQ hjqHFI = zAy.HFI();
        for (hjQ hjq : zAy.pc()) {
            if (hjq.qzz() == null) {
                hjq.ZAy(adSlot);
            }
        }
        bzE bze = new bzE(this.ed, zAy);
        if (!Ztl.JXf(hjqHFI)) {
            bze.ed();
        }
        if (pAGInterstitialAdLoadListener != null) {
            com.bytedance.sdk.openadsdk.core.par.JXf.pc.ZAy(zAy);
            if (uLe.pc().uLe() == 0) {
                ZAy(adSlot, zAy, pAGInterstitialAdLoadListener, (PAGInterstitialAd) bze.ZAy(), true);
            }
            ed edVar = new ed(new ZAy(this.ed, adSlot, zAy, pAGInterstitialAdLoadListener, true), zAy);
            for (int i7 = 0; i7 < zAy.pc().size(); i7++) {
                ZAy(zAy.pc().get(i7), adSlot, edVar, bze);
                if (zAy.cMH()) {
                    break;
                }
            }
        }
        for (int i9 = 0; i9 < zAy.pc().size(); i9++) {
            com.bytedance.sdk.openadsdk.core.QgL.JXf.ZAy.ZAy().ZAy(zAy.pc().get(i9), new ZAy.InterfaceC0113ZAy() { // from class: com.bytedance.sdk.openadsdk.component.reward.ys.5
                @Override // com.bytedance.sdk.openadsdk.core.QgL.JXf.ZAy.InterfaceC0113ZAy
                public void ZAy(boolean z3) {
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(final AdSlot adSlot, final com.bytedance.sdk.openadsdk.core.model.ZAy zAy, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener, PAGInterstitialAd pAGInterstitialAd, final boolean z3) {
        com.bytedance.sdk.openadsdk.core.bzE.ed().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.ys.6
            @Override // java.lang.Runnable
            public void run() {
                int iEd = ys.ed();
                if (!z3) {
                    if (iEd == 2) {
                        pc.ZAy(ys.this.ed).ZAy(adSlot, zAy);
                        ys.this.pc(adSlot);
                        return;
                    }
                    return;
                }
                if (iEd == 2) {
                    ys.this.pc(adSlot);
                } else if (iEd == 1) {
                    pc.ZAy(ys.this.ed).ZAy(adSlot.getCodeId(), (hjQ) null);
                }
            }
        });
        if (pAGInterstitialAdLoadListener != null) {
            pAGInterstitialAdLoadListener.onAdLoaded(pAGInterstitialAd);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ r4, com.bytedance.sdk.openadsdk.AdSlot r5, final com.bytedance.sdk.openadsdk.component.reward.ys.ed r6, final com.bytedance.sdk.openadsdk.component.reward.bzE r7) {
        /*
            r3 = this;
            r0 = 0
            if (r6 == 0) goto Lf
            com.bytedance.sdk.openadsdk.core.settings.HFI r1 = com.bytedance.sdk.openadsdk.core.uLe.pc()
            int r1 = r1.uLe()
            r2 = 1
            if (r1 != r2) goto Lf
            goto L10
        Lf:
            r2 = r0
        L10:
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.Ztl.JXf(r4)
            if (r1 != 0) goto L3f
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.hjQ.ys(r4)
            if (r1 == 0) goto L3f
            int r1 = r4.DI()
            com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.ed r1 = com.bytedance.sdk.openadsdk.CacheDirFactory.getICacheDir(r1)
            java.lang.String r1 = r1.ZAy()
            com.bytedance.sdk.openadsdk.core.QgL.ZAy.ed r1 = com.bytedance.sdk.openadsdk.core.model.hjQ.ZAy(r1, r4)
            java.lang.String r2 = "material_meta"
            r1.ZAy(r2, r4)
            java.lang.String r4 = "ad_slot"
            r1.ZAy(r4, r5)
            com.bytedance.sdk.openadsdk.component.reward.ys$7 r4 = new com.bytedance.sdk.openadsdk.component.reward.ys$7
            r4.<init>()
            com.bytedance.sdk.openadsdk.core.QgL.ys.ZAy.ZAy(r1, r4)
            goto L40
        L3f:
            r0 = r2
        L40:
            if (r0 == 0) goto L49
            com.bytedance.sdk.openadsdk.component.reward.HFI r4 = r7.ZAy()
            r6.onAdLoaded(r4)
        L49:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.ys.ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ, com.bytedance.sdk.openadsdk.AdSlot, com.bytedance.sdk.openadsdk.component.reward.ys$ed, com.bytedance.sdk.openadsdk.component.reward.bzE):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy, bzE bze, AdSlot adSlot, boolean z3, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        if (!z3) {
            com.bytedance.sdk.openadsdk.TH.ZAy.ZAy().ZAy(zAy.HFI());
        }
        ed edVar = new ed(new ZAy(this.ed, adSlot, zAy, pAGInterstitialAdLoadListener, false), zAy);
        ZAy(zAy);
        for (int i7 = 0; i7 < zAy.pc().size(); i7++) {
            hjQ hjq = zAy.pc().get(i7);
            int iIXK = hjq.iXK();
            if (i7 == 0 && iIXK == 43) {
                hjq.JA().HFI(0);
            }
            ZAy(zAy, hjq, bze, adSlot, z3, edVar);
            if (zAy.cMH() && hjq.iXK() != 43) {
                return;
            }
        }
    }

    private void ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy) {
        ycf ycfVarQgL = zAy.QgL();
        int iNJ = zAy.cMH() ? 10 : 1;
        if (ycfVarQgL != null) {
            iNJ = ycfVarQgL.NJ();
        }
        for (final int i7 = 0; i7 < zAy.pc().size() && i7 < iNJ; i7++) {
            com.bytedance.sdk.openadsdk.core.QgL.JXf.ZAy.ZAy().ZAy(zAy.pc().get(i7), new ZAy.InterfaceC0113ZAy() { // from class: com.bytedance.sdk.openadsdk.component.reward.ys.9
                @Override // com.bytedance.sdk.openadsdk.core.QgL.JXf.ZAy.InterfaceC0113ZAy
                public void ZAy(boolean z3) {
                    com.bytedance.sdk.component.utils.VN.ZAy("ScreenVideoLoadM", "onCachedResponse: i=" + i7 + ", isSuccess=" + z3);
                }
            });
        }
    }

    private void ZAy(final com.bytedance.sdk.openadsdk.core.model.ZAy zAy, hjQ hjq, final bzE bze, final AdSlot adSlot, final boolean z3, final ed edVar) {
        if (z3 && !Ztl.JXf(hjq) && hjQ.ys(hjq) && uLe.pc().zJF(adSlot.getCodeId()).f18591pc == 1 && !YF.pc(this.ed)) {
            ZAy(new JXf(hjq, adSlot, zAy));
            return;
        }
        boolean z7 = false;
        boolean z10 = edVar != null && uLe.pc().uLe() == 1;
        if (Ztl.JXf(hjq)) {
            if (z3) {
                pc.ZAy(this.ed).ZAy(adSlot, zAy);
            }
        } else if (hjQ.ys(hjq)) {
            if (hjq.JA() != null) {
                com.bytedance.sdk.openadsdk.core.QgL.ZAy.ed edVarZAy = hjQ.ZAy(CacheDirFactory.getICacheDir(hjq.DI()).ZAy(), hjq);
                edVarZAy.ZAy("material_meta", hjq);
                edVarZAy.ZAy("ad_slot", adSlot);
                com.bytedance.sdk.openadsdk.core.QgL.ys.ZAy.ZAy(edVarZAy, new com.bykv.vk.openvk.ZAy.ZAy.ZAy.ys.ed() { // from class: com.bytedance.sdk.openadsdk.component.reward.ys.10
                    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ys.ZAy.InterfaceC0046ZAy
                    public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf, int i7) {
                        bze.ed();
                        if (z3) {
                            pc.ZAy(ys.this.ed).ZAy(adSlot, zAy);
                        } else {
                            if (edVar == null || uLe.pc().uLe() != 1) {
                                return;
                            }
                            edVar.onAdLoaded(bze.ZAy());
                        }
                    }

                    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ys.ZAy.InterfaceC0046ZAy
                    public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf, int i7, String str) {
                        if (edVar == null || uLe.pc().uLe() != 1) {
                            return;
                        }
                        edVar.onError(i7, str);
                    }
                });
            } else {
                z7 = z10;
            }
            z10 = z7;
        } else if (z3) {
            pc.ZAy(this.ed).ZAy(adSlot, zAy);
        }
        if (z10) {
            edVar.onAdLoaded(bze.ZAy());
        }
    }

    private void ZAy(JXf jXf) {
        if (jXf == null) {
            return;
        }
        if (this.f18453pc.size() > 0) {
            this.f18453pc.remove(0);
        }
        this.f18453pc.add(jXf);
    }

    public void ZAy(String str, hjQ hjq) {
        pc.ZAy(this.ed).ZAy(str, hjq);
    }
}
