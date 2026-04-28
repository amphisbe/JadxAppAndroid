package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.Vgq;
import com.bytedance.sdk.component.utils.YF;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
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
public class TH {
    private static volatile TH ZAy;
    private final Context ed;
    private com.bytedance.sdk.component.CjQ.CjQ ys;
    private final AtomicBoolean JXf = new AtomicBoolean(false);

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final List<ed> f18421pc = Collections.synchronizedList(new ArrayList());
    private final Vgq.ZAy HFI = new Vgq.ZAy() { // from class: com.bytedance.sdk.openadsdk.component.reward.TH.2
        @Override // com.bytedance.sdk.component.utils.Vgq.ZAy
        public void ZAy(Context context, Intent intent, boolean z3, int i7) {
            if (z3) {
                if (TH.this.ys == null) {
                    TH th = TH.this;
                    th.ys = new com.bytedance.sdk.openadsdk.component.reward.ed("net connect task", th.f18421pc);
                }
                com.bytedance.sdk.component.utils.JEb.ZAy().post(TH.this.ys);
            }
        }
    };

    public static class JXf implements PAGRewardedAdLoadListener {
        private final AtomicInteger JXf;
        private final PAGRewardedAdLoadListener ZAy;
        private final AtomicBoolean ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private final com.bytedance.sdk.openadsdk.core.model.ZAy f18426pc;

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.HFI
        public void onError(int i7, String str) {
            if (this.JXf.decrementAndGet() > 0 || this.ZAy == null || !this.ed.compareAndSet(false, true)) {
                return;
            }
            this.ZAy.onError(i7, str);
            com.bytedance.sdk.openadsdk.GEA.JXf.ZAy("choose_ad_load_error", false, new com.bytedance.sdk.openadsdk.GEA.ed() { // from class: com.bytedance.sdk.openadsdk.component.reward.TH.JXf.1
                @Override // com.bytedance.sdk.openadsdk.GEA.ed
                public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("req_id", JXf.this.f18426pc.ed());
                    return com.bytedance.sdk.openadsdk.GEA.ZAy.pc.ed().ZAy("choose_ad_load_error").ed(jSONObject.toString());
                }
            });
        }

        private JXf(PAGRewardedAdLoadListener pAGRewardedAdLoadListener, com.bytedance.sdk.openadsdk.core.model.ZAy zAy) {
            this.ed = new AtomicBoolean(false);
            this.ZAy = pAGRewardedAdLoadListener;
            this.f18426pc = zAy;
            this.JXf = new AtomicInteger(ZAy());
        }

        private int ZAy() {
            if (!this.f18426pc.ys()) {
                return 0;
            }
            int i7 = 0;
            for (int i9 = 0; i9 < this.f18426pc.pc().size(); i9++) {
                hjQ hjq = this.f18426pc.pc().get(i9);
                if (hjq != null && !Ztl.JXf(hjq) && hjq.JA() != null) {
                    i7++;
                }
            }
            return i7;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(PAGRewardedAd pAGRewardedAd) {
            this.JXf.decrementAndGet();
            if (this.ZAy == null || !this.ed.compareAndSet(false, true)) {
                return;
            }
            this.ZAy.onAdLoaded(pAGRewardedAd);
        }
    }

    public static class ZAy implements PAGRewardedAdLoadListener {
        private final com.bytedance.sdk.openadsdk.core.model.ZAy JXf;
        private final Context ZAy;
        private final AdSlot ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private final PAGRewardedAdLoadListener f18427pc;
        private final boolean ys;

        public ZAy(Context context, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.ZAy zAy, PAGRewardedAdLoadListener pAGRewardedAdLoadListener, boolean z3) {
            this.ZAy = context;
            this.ed = adSlot;
            this.JXf = zAy;
            this.f18427pc = pAGRewardedAdLoadListener;
            this.ys = z3;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(PAGRewardedAd pAGRewardedAd) {
            TH.ZAy(this.ZAy).ZAy(this.ed, this.JXf, this.f18427pc, pAGRewardedAd, this.ys);
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.HFI
        public void onError(int i7, String str) {
            PAGRewardedAdLoadListener pAGRewardedAdLoadListener = this.f18427pc;
            if (pAGRewardedAdLoadListener != null) {
                pAGRewardedAdLoadListener.onError(i7, str);
            }
        }
    }

    public static class ed extends com.bytedance.sdk.component.CjQ.CjQ {
        final com.bytedance.sdk.openadsdk.core.model.ZAy JXf;
        final hjQ ZAy;
        final AdSlot ed;

        public ed(hjQ hjq, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.ZAy zAy) {
            super("Reward Task");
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
            com.bytedance.sdk.openadsdk.core.QgL.ys.ZAy.ZAy(edVarZAy, new com.bykv.vk.openvk.ZAy.ZAy.ZAy.ys.ed() { // from class: com.bytedance.sdk.openadsdk.component.reward.TH.ed.1
                @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ys.ZAy.InterfaceC0046ZAy
                public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf, int i7, String str) {
                }

                @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ys.ZAy.InterfaceC0046ZAy
                public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf, int i7) {
                    QgL qgLZAy = QgL.ZAy(uLe.ZAy());
                    ed edVar = ed.this;
                    qgLZAy.ZAy(edVar.ed, edVar.JXf);
                }
            });
        }
    }

    private TH(Context context) {
        this.ed = context == null ? uLe.ZAy() : context.getApplicationContext();
        ed();
    }

    private void pc(final AdSlot adSlot, final PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        if (com.bytedance.sdk.component.utils.GEA.pc()) {
            com.bykv.vk.openvk.ZAy.ZAy.ZAy.qQ.ed.ZAy(adSlot.getBidAdm());
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        com.bytedance.sdk.openadsdk.core.model.Vgq vgq = new com.bytedance.sdk.openadsdk.core.model.Vgq();
        vgq.ed = 1;
        if (uLe.pc().par(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            vgq.JEb = 2;
        }
        uLe.JXf().ZAy(adSlot, vgq, 7, new lw.ZAy() { // from class: com.bytedance.sdk.openadsdk.component.reward.TH.7
            @Override // com.bytedance.sdk.openadsdk.core.lw.ZAy
            public void ZAy(int i7, String str) {
                PAGRewardedAdLoadListener pAGRewardedAdLoadListener2 = pAGRewardedAdLoadListener;
                if (pAGRewardedAdLoadListener2 != null) {
                    pAGRewardedAdLoadListener2.onError(i7, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.lw.ZAy
            public void ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy, com.bytedance.sdk.openadsdk.core.model.JXf jXf) {
                if (zAy.pc() != null && !zAy.pc().isEmpty()) {
                    GEA gea = new GEA(TH.this.ed, zAy, adSlot);
                    if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                        com.bytedance.sdk.openadsdk.VN.ZAy.pc.ZAy().ZAy(zAy.pc().isEmpty() ? null : zAy.pc().get(0));
                        com.bytedance.sdk.openadsdk.GEA.JXf.ZAy(zAy.HFI(), System.currentTimeMillis() - jCurrentTimeMillis);
                    }
                    if (pAGRewardedAdLoadListener != null && uLe.pc().uLe() == 0) {
                        TH.this.ZAy(adSlot, zAy, pAGRewardedAdLoadListener, (PAGRewardedAd) gea.ZAy(), false);
                    }
                    TH.this.ZAy(zAy, gea, adSlot, false, pAGRewardedAdLoadListener);
                    return;
                }
                PAGRewardedAdLoadListener pAGRewardedAdLoadListener2 = pAGRewardedAdLoadListener;
                if (pAGRewardedAdLoadListener2 != null) {
                    pAGRewardedAdLoadListener2.onError(-3, com.bytedance.sdk.openadsdk.core.CjQ.ZAy(-3));
                    jXf.ZAy(-3);
                    jXf.JXf(6);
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
        JXf();
    }

    private void JXf(final AdSlot adSlot) {
        if (QgL.ZAy(this.ed).ed(adSlot.getCodeId(), false) != null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.model.Vgq vgq = new com.bytedance.sdk.openadsdk.core.model.Vgq();
        vgq.ed = 2;
        if (uLe.pc().par(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            vgq.JEb = 2;
        }
        uLe.JXf().ZAy(adSlot, vgq, 7, new lw.ZAy() { // from class: com.bytedance.sdk.openadsdk.component.reward.TH.3
            @Override // com.bytedance.sdk.openadsdk.core.lw.ZAy
            public void ZAy(int i7, String str) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.lw.ZAy
            public void ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy, com.bytedance.sdk.openadsdk.core.model.JXf jXf) {
                if (zAy.pc() == null || zAy.pc().isEmpty()) {
                    return;
                }
                TH.this.ZAy(zAy, new GEA(TH.this.ed, zAy, adSlot), adSlot, true, (PAGRewardedAdLoadListener) null);
            }
        });
    }

    private void ed(final AdSlot adSlot) {
        com.bytedance.sdk.openadsdk.core.model.Vgq vgq = new com.bytedance.sdk.openadsdk.core.model.Vgq();
        vgq.ed = 2;
        if (uLe.pc().par(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            vgq.JEb = 2;
        }
        uLe.JXf().ZAy(adSlot, vgq, 7, (VN) new nZD() { // from class: com.bytedance.sdk.openadsdk.component.reward.TH.1
            boolean ZAy = false;

            @Override // com.bytedance.sdk.openadsdk.core.nZD, com.bytedance.sdk.openadsdk.core.lw.ZAy
            public void ZAy(int i7, String str) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.nZD, com.bytedance.sdk.openadsdk.core.VN
            public String ZAy() {
                return QgL.ZAy(TH.this.ed).ZAy(adSlot.getCodeId(), false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.nZD, com.bytedance.sdk.openadsdk.core.VN
            public boolean ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy) {
                boolean zZAy = QgL.ZAy(TH.this.ed).ZAy(zAy);
                this.ZAy = zZAy;
                return zZAy;
            }

            @Override // com.bytedance.sdk.openadsdk.core.nZD, com.bytedance.sdk.openadsdk.core.lw.ZAy
            public void ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy, com.bytedance.sdk.openadsdk.core.model.JXf jXf) {
                if (this.ZAy || zAy.pc() == null || zAy.pc().isEmpty()) {
                    return;
                }
                TH.this.ZAy(zAy, new GEA(TH.this.ed, zAy, adSlot), adSlot, true, (PAGRewardedAdLoadListener) null);
            }
        });
    }

    public static TH ZAy(Context context) {
        if (ZAy == null) {
            synchronized (TH.class) {
                try {
                    if (ZAy == null) {
                        ZAy = new TH(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ZAy;
    }

    private void ed(final AdSlot adSlot, final PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        if (com.bytedance.sdk.component.utils.GEA.pc()) {
            com.bykv.vk.openvk.ZAy.ZAy.ZAy.qQ.ed.ZAy(adSlot.getBidAdm());
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        com.bytedance.sdk.openadsdk.core.model.Vgq vgq = new com.bytedance.sdk.openadsdk.core.model.Vgq();
        vgq.ed = 1;
        if (uLe.pc().par(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            vgq.JEb = 2;
        }
        uLe.JXf().ZAy(adSlot, vgq, 7, (VN) new nZD() { // from class: com.bytedance.sdk.openadsdk.component.reward.TH.4
            boolean ZAy = false;

            @Override // com.bytedance.sdk.openadsdk.core.nZD, com.bytedance.sdk.openadsdk.core.lw.ZAy
            public void ZAy(int i7, String str) {
                PAGRewardedAdLoadListener pAGRewardedAdLoadListener2 = pAGRewardedAdLoadListener;
                if (pAGRewardedAdLoadListener2 != null) {
                    pAGRewardedAdLoadListener2.onError(i7, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.nZD, com.bytedance.sdk.openadsdk.core.lw.ZAy
            public void ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy, com.bytedance.sdk.openadsdk.core.model.JXf jXf) {
                if (zAy.pc() != null && !zAy.pc().isEmpty()) {
                    GEA gea = new GEA(TH.this.ed, zAy, adSlot);
                    if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                        com.bytedance.sdk.openadsdk.VN.ZAy.pc.ZAy().ZAy(zAy.pc().isEmpty() ? null : zAy.pc().get(0));
                        com.bytedance.sdk.openadsdk.GEA.JXf.ZAy(zAy.HFI(), System.currentTimeMillis() - jCurrentTimeMillis);
                    }
                    if (pAGRewardedAdLoadListener != null && uLe.pc().uLe() == 0) {
                        TH.this.ZAy(adSlot, zAy, pAGRewardedAdLoadListener, gea.ZAy(), this.ZAy);
                    }
                    TH.this.ZAy(zAy, gea, adSlot, false, pAGRewardedAdLoadListener);
                    return;
                }
                PAGRewardedAdLoadListener pAGRewardedAdLoadListener2 = pAGRewardedAdLoadListener;
                if (pAGRewardedAdLoadListener2 != null) {
                    pAGRewardedAdLoadListener2.onError(-3, com.bytedance.sdk.openadsdk.core.CjQ.ZAy(-3));
                    jXf.ZAy(-3);
                    jXf.JXf(6);
                    com.bytedance.sdk.openadsdk.core.model.JXf.ZAy(jXf);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.nZD, com.bytedance.sdk.openadsdk.core.VN
            public String ZAy() {
                if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                    return null;
                }
                String strZAy = QgL.ZAy(TH.this.ed).ZAy(adSlot.getCodeId(), true);
                if (TextUtils.isEmpty(strZAy)) {
                    return null;
                }
                return strZAy;
            }

            @Override // com.bytedance.sdk.openadsdk.core.nZD, com.bytedance.sdk.openadsdk.core.VN
            public boolean ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy) {
                boolean zZAy = QgL.ZAy(TH.this.ed).ZAy(zAy);
                this.ZAy = zZAy;
                return zZAy;
            }
        });
    }

    private void JXf(AdSlot adSlot, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) throws Throwable {
        com.bytedance.sdk.openadsdk.core.model.ZAy zAyEd;
        if (TextUtils.isEmpty(adSlot.getBidAdm()) && (zAyEd = QgL.ZAy(this.ed).ed(adSlot.getCodeId(), true)) != null && zAyEd.ys()) {
            ZAy(zAyEd, adSlot, pAGRewardedAdLoadListener);
        } else {
            pc(adSlot, pAGRewardedAdLoadListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pc(AdSlot adSlot) {
        if (ys.ed() != 2) {
            return;
        }
        QgL.ZAy(this.ed).ZAy(adSlot.getCodeId());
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
            this.JXf.set(false);
            try {
                Vgq.ZAy(this.HFI);
            } catch (Exception unused) {
            }
        }
    }

    public void ZAy(String str, hjQ hjq) {
        QgL.ZAy(this.ed).ZAy(str, hjq);
    }

    private void ed() {
        if (this.JXf.get()) {
            return;
        }
        this.JXf.set(true);
        Vgq.ZAy(this.HFI, this.ed);
    }

    public void ZAy() {
        try {
            QgL.ZAy(this.ed).ZAy();
        } catch (Throwable unused) {
        }
    }

    public void ZAy(AdSlot adSlot, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) throws Throwable {
        if (com.bytedance.sdk.openadsdk.utils.ed.ZAy()) {
            ed(adSlot, pAGRewardedAdLoadListener);
        } else {
            JXf(adSlot, pAGRewardedAdLoadListener);
        }
    }

    private void ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy, AdSlot adSlot, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) throws Throwable {
        hjQ hjqHFI = zAy.HFI();
        for (hjQ hjq : zAy.pc()) {
            if (hjq.qzz() == null) {
                hjq.ZAy(adSlot);
            }
        }
        GEA gea = new GEA(this.ed, zAy, adSlot);
        if (!Ztl.JXf(hjqHFI)) {
            gea.ed();
        }
        if (pAGRewardedAdLoadListener != null) {
            com.bytedance.sdk.openadsdk.core.par.JXf.pc.ZAy(zAy);
            if (uLe.pc().uLe() == 0) {
                ZAy(adSlot, zAy, pAGRewardedAdLoadListener, (PAGRewardedAd) gea.ZAy(), true);
            }
            JXf jXf = new JXf(new ZAy(this.ed, adSlot, zAy, pAGRewardedAdLoadListener, true), zAy);
            for (int i7 = 0; i7 < zAy.pc().size(); i7++) {
                ZAy(zAy.pc().get(i7), adSlot, jXf, gea);
                if (zAy.cMH()) {
                    break;
                }
            }
        }
        for (final int i9 = 0; i9 < zAy.pc().size(); i9++) {
            com.bytedance.sdk.openadsdk.core.QgL.JXf.ZAy.ZAy().ZAy(zAy.pc().get(i9), new ZAy.InterfaceC0113ZAy() { // from class: com.bytedance.sdk.openadsdk.component.reward.TH.5
                @Override // com.bytedance.sdk.openadsdk.core.QgL.JXf.ZAy.InterfaceC0113ZAy
                public void ZAy(boolean z3) {
                    com.bytedance.sdk.component.utils.VN.ZAy("RewardVideoLoadManager", "onCachedResponse: i=" + i9 + ", isSuccess=" + z3);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ r4, com.bytedance.sdk.openadsdk.AdSlot r5, final com.bytedance.sdk.openadsdk.component.reward.TH.JXf r6, final com.bytedance.sdk.openadsdk.component.reward.GEA r7) {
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
            if (r1 != 0) goto L39
            int r1 = r4.DI()
            com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.ed r1 = com.bytedance.sdk.openadsdk.CacheDirFactory.getICacheDir(r1)
            java.lang.String r1 = r1.ZAy()
            com.bytedance.sdk.openadsdk.core.QgL.ZAy.ed r1 = com.bytedance.sdk.openadsdk.core.model.hjQ.ZAy(r1, r4)
            java.lang.String r2 = "material_meta"
            r1.ZAy(r2, r4)
            java.lang.String r4 = "ad_slot"
            r1.ZAy(r4, r5)
            com.bytedance.sdk.openadsdk.component.reward.TH$6 r4 = new com.bytedance.sdk.openadsdk.component.reward.TH$6
            r4.<init>()
            com.bytedance.sdk.openadsdk.core.QgL.ys.ZAy.ZAy(r1, r4)
            goto L3a
        L39:
            r0 = r2
        L3a:
            if (r0 == 0) goto L43
            com.bytedance.sdk.openadsdk.component.reward.CjQ r4 = r7.ZAy()
            r6.onAdLoaded(r4)
        L43:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.TH.ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ, com.bytedance.sdk.openadsdk.AdSlot, com.bytedance.sdk.openadsdk.component.reward.TH$JXf, com.bytedance.sdk.openadsdk.component.reward.GEA):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy, GEA gea, AdSlot adSlot, boolean z3, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        if (!z3) {
            com.bytedance.sdk.openadsdk.TH.ZAy.ZAy().ZAy(zAy.HFI());
        }
        JXf jXf = new JXf(new ZAy(this.ed, adSlot, zAy, pAGRewardedAdLoadListener, false), zAy);
        ZAy(zAy);
        for (int i7 = 0; i7 < zAy.pc().size(); i7++) {
            hjQ hjq = zAy.pc().get(i7);
            int iIXK = hjq.iXK();
            if (i7 == 0 && iIXK == 43) {
                hjq.JA().HFI(0);
            }
            ZAy(zAy, hjq, gea, adSlot, z3, jXf);
            if (zAy.cMH() && iIXK != 43) {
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
        for (final int i7 = 0; i7 < zAy.pc().size(); i7++) {
            hjQ hjq = zAy.pc().get(i7);
            if (i7 >= iNJ) {
                return;
            }
            com.bytedance.sdk.openadsdk.core.QgL.JXf.ZAy.ZAy().ZAy(hjq, new ZAy.InterfaceC0113ZAy() { // from class: com.bytedance.sdk.openadsdk.component.reward.TH.8
                @Override // com.bytedance.sdk.openadsdk.core.QgL.JXf.ZAy.InterfaceC0113ZAy
                public void ZAy(boolean z3) {
                    com.bytedance.sdk.component.utils.VN.ZAy("RewardVideoLoadManager", "onCachedResponse: i=" + i7 + ", isSuccess=" + z3);
                }
            });
        }
    }

    private void ZAy(final com.bytedance.sdk.openadsdk.core.model.ZAy zAy, hjQ hjq, final GEA gea, final AdSlot adSlot, final boolean z3, final JXf jXf) {
        if (z3 && !Ztl.JXf(hjq) && uLe.pc().zJF(adSlot.getCodeId()).f18591pc == 1 && !YF.pc(this.ed)) {
            ZAy(new ed(hjq, adSlot, zAy));
            return;
        }
        boolean z7 = false;
        boolean z10 = jXf != null && uLe.pc().uLe() == 1;
        if (!Ztl.JXf(hjq)) {
            if (hjq.JA() != null) {
                com.bytedance.sdk.openadsdk.core.QgL.ZAy.ed edVarZAy = hjQ.ZAy(CacheDirFactory.getICacheDir(hjq.DI()).ZAy(), hjq);
                edVarZAy.ZAy("material_meta", hjq);
                edVarZAy.ZAy("ad_slot", adSlot);
                com.bytedance.sdk.openadsdk.core.QgL.ys.ZAy.ZAy(edVarZAy, new com.bykv.vk.openvk.ZAy.ZAy.ZAy.ys.ed() { // from class: com.bytedance.sdk.openadsdk.component.reward.TH.9
                    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ys.ZAy.InterfaceC0046ZAy
                    public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf2, int i7) {
                        gea.ed();
                        if (z3) {
                            QgL.ZAy(TH.this.ed).ZAy(adSlot, zAy);
                        } else {
                            if (jXf == null || uLe.pc().uLe() != 1) {
                                return;
                            }
                            jXf.onAdLoaded(gea.ZAy());
                        }
                    }

                    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ys.ZAy.InterfaceC0046ZAy
                    public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf2, int i7, String str) {
                        if (jXf == null || uLe.pc().uLe() != 1) {
                            return;
                        }
                        jXf.onError(i7, str);
                    }
                });
            } else {
                z7 = z10;
            }
            z10 = z7;
        } else if (z3) {
            QgL.ZAy(this.ed).ZAy(adSlot, zAy);
        }
        if (z10) {
            jXf.onAdLoaded(gea.ZAy());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(final AdSlot adSlot, final com.bytedance.sdk.openadsdk.core.model.ZAy zAy, PAGRewardedAdLoadListener pAGRewardedAdLoadListener, PAGRewardedAd pAGRewardedAd, final boolean z3) {
        com.bytedance.sdk.openadsdk.core.bzE.ed().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.TH.10
            @Override // java.lang.Runnable
            public void run() {
                int iEd = ys.ed();
                if (!z3) {
                    if (iEd == 2) {
                        QgL.ZAy(TH.this.ed).ZAy(adSlot, zAy);
                        TH.this.pc(adSlot);
                        return;
                    }
                    return;
                }
                if (iEd == 2) {
                    TH.this.pc(adSlot);
                } else if (iEd == 1) {
                    QgL.ZAy(TH.this.ed).ZAy(adSlot.getCodeId(), (hjQ) null);
                }
            }
        });
        if (pAGRewardedAdLoadListener != null) {
            pAGRewardedAdLoadListener.onAdLoaded(pAGRewardedAd);
        }
    }

    private void ZAy(ed edVar) {
        if (edVar == null) {
            return;
        }
        if (this.f18421pc.size() > 0) {
            this.f18421pc.remove(0);
        }
        this.f18421pc.add(edVar);
    }
}
