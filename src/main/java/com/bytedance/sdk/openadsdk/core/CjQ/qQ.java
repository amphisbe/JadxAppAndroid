package com.bytedance.sdk.openadsdk.core.CjQ;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.core.lw;
import com.bytedance.sdk.openadsdk.core.model.Vgq;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.OB;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class qQ {
    private com.bytedance.sdk.openadsdk.core.model.hjQ CjQ;
    private final Context JXf;
    private AdSlot ZAy;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private PAGBannerAdLoadListener f18474pc;
    private final AtomicBoolean ys = new AtomicBoolean(false);
    private int HFI = 5;
    private final OB qQ = OB.JXf();
    private final com.bytedance.sdk.openadsdk.core.lw ed = com.bytedance.sdk.openadsdk.core.uLe.JXf();

    private qQ(Context context) {
        if (context != null) {
            this.JXf = context.getApplicationContext();
        } else {
            this.JXf = com.bytedance.sdk.openadsdk.core.uLe.ZAy();
        }
    }

    public static qQ ZAy(Context context) {
        return new qQ(context);
    }

    public void ZAy(AdSlot adSlot, int i7, com.bytedance.sdk.openadsdk.common.HFI hfi) {
        this.qQ.ys();
        if (this.ys.get()) {
            return;
        }
        this.HFI = i7;
        this.ys.set(true);
        this.ZAy = adSlot;
        if (hfi instanceof PAGBannerAdLoadListener) {
            this.f18474pc = (PAGBannerAdLoadListener) hfi;
        }
        ZAy(adSlot);
    }

    private void ZAy(final AdSlot adSlot) {
        if (adSlot == null) {
            return;
        }
        Vgq vgq = new Vgq();
        vgq.JEb = 2;
        if (com.bytedance.sdk.openadsdk.utils.ed.ZAy()) {
            this.ed.ZAy(adSlot, vgq, this.HFI, (com.bytedance.sdk.openadsdk.core.VN) new com.bytedance.sdk.openadsdk.core.nZD() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.qQ.1
                @Override // com.bytedance.sdk.openadsdk.core.nZD, com.bytedance.sdk.openadsdk.core.lw.ZAy
                public void ZAy(int i7, String str) {
                    qQ.this.ZAy(i7, str);
                }

                @Override // com.bytedance.sdk.openadsdk.core.nZD, com.bytedance.sdk.openadsdk.core.lw.ZAy
                public void ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy, com.bytedance.sdk.openadsdk.core.model.JXf jXf) {
                    qQ.this.ZAy(zAy, jXf, adSlot);
                }
            });
        } else {
            this.ed.ZAy(adSlot, vgq, this.HFI, new lw.ZAy() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.qQ.2
                @Override // com.bytedance.sdk.openadsdk.core.lw.ZAy
                public void ZAy(int i7, String str) {
                    qQ.this.ZAy(i7, str);
                }

                @Override // com.bytedance.sdk.openadsdk.core.lw.ZAy
                public void ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy, com.bytedance.sdk.openadsdk.core.model.JXf jXf) {
                    qQ.this.ZAy(zAy, jXf, adSlot);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy, com.bytedance.sdk.openadsdk.core.model.JXf jXf, AdSlot adSlot) {
        if (zAy.pc() != null && !zAy.pc().isEmpty()) {
            com.bytedance.sdk.openadsdk.core.model.hjQ hjqPar = zAy.par();
            this.CjQ = hjqPar;
            ZAy(hjqPar, adSlot);
            if (com.bytedance.sdk.component.utils.GEA.pc()) {
                Log.e("ExpressAdLoadManager", "onAdLoad: net work response duration = " + this.qQ.pc() + "run in  " + Thread.currentThread().getName());
            }
            if (this.ys.getAndSet(false)) {
                Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.qQ.3
                    @Override // java.lang.Runnable
                    public void run() {
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        if (qQ.this.CjQ != null) {
                            qQ qQVar = qQ.this;
                            qQVar.ZAy(qQVar.CjQ, jElapsedRealtime);
                        }
                    }
                });
                return;
            }
            return;
        }
        ZAy(-3, com.bytedance.sdk.openadsdk.core.CjQ.ZAy(-3));
        jXf.ZAy(-3);
        jXf.JXf(8);
        com.bytedance.sdk.openadsdk.core.model.JXf.ZAy(jXf);
    }

    private void ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ hjq, AdSlot adSlot) {
        for (com.bytedance.sdk.openadsdk.core.model.hjQ hjq2 : hjq.OEd()) {
            if (com.bytedance.sdk.openadsdk.core.model.hjQ.ys(hjq2) && hjq2.JA() != null && hjq2.JA().par() != null) {
                if (com.bytedance.sdk.openadsdk.core.uLe.pc().pc(String.valueOf(hjq2.mwh())) && com.bytedance.sdk.openadsdk.core.uLe.pc().RW()) {
                    com.bytedance.sdk.openadsdk.core.QgL.ZAy.ed edVarZAy = com.bytedance.sdk.openadsdk.core.model.hjQ.ZAy(CacheDirFactory.getICacheDir(hjq2.DI()).JXf(), hjq2);
                    edVarZAy.ZAy("material_meta", hjq2);
                    edVarZAy.ZAy("ad_slot", adSlot);
                    com.bytedance.sdk.openadsdk.core.QgL.ys.ZAy.ZAy(edVarZAy, null);
                }
            }
        }
    }

    private PAGBannerAd ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        int width;
        int height;
        PAGBannerSize pAGBannerSizeAh = hjq.ah();
        float fMin = Math.min(this.ZAy.getExpressViewAcceptedHeight(), 250.0f);
        if (pAGBannerSizeAh != null) {
            width = pAGBannerSizeAh.getWidth();
            height = pAGBannerSizeAh.getHeight();
        } else {
            width = 0;
            height = 0;
        }
        float expressViewAcceptedWidth = width > 0 ? width : this.ZAy.getExpressViewAcceptedWidth();
        if (height > 0) {
            fMin = height;
        }
        this.ZAy.setExpressViewAccepted(expressViewAcceptedWidth, fMin);
        return new com.bytedance.sdk.openadsdk.core.JXf.qQ(this.JXf, hjq, this.ZAy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ hjq, long j) {
        if (this.f18474pc != null) {
            PAGBannerAd pAGBannerAdZAy = ZAy(hjq);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long jPc = this.qQ.pc();
            if (!TextUtils.isEmpty(this.ZAy.getBidAdm())) {
                com.bytedance.sdk.openadsdk.GEA.JXf.ZAy(hjq, jPc);
            }
            this.f18474pc.onAdLoaded(pAGBannerAdZAy);
            ZAy(hjq, jPc, j, jElapsedRealtime);
        }
    }

    private void ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ hjq, final long j, final long j9, final long j10) {
        try {
            if (com.bytedance.sdk.openadsdk.core.uLe.pc().yZ()) {
                if (com.bytedance.sdk.openadsdk.nZD.ZAy.pc()) {
                    try {
                        if (this.HFI != 1 || hjq == null || hjq.OEd() == null || hjq.OEd().isEmpty() || hjq.JXf().ZAy() == null) {
                            return;
                        }
                        final JSONObject jSONObjectZAy = hjq.JXf().ZAy();
                        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(System.currentTimeMillis(), hjq, jSONObjectZAy.optString(ITTVideoEngineEventSource.KEY_TAG, ""), "load_ad_time", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.qQ.4
                            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
                            public JSONObject ZAy() {
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    long jOptLong = jSONObjectZAy.optLong("callback_start", 0L);
                                    long j11 = j9;
                                    long j12 = j11 - jOptLong;
                                    long j13 = j10 - j11;
                                    long jOptLong2 = jSONObjectZAy.optLong("duration", 0L);
                                    JSONObject jSONObjectOptJSONObject = jSONObjectZAy.optJSONObject("extra_data");
                                    if (jSONObjectOptJSONObject == null) {
                                        jSONObjectOptJSONObject = new JSONObject();
                                    }
                                    jSONObjectOptJSONObject.put("thread_dispatch_duration", j12);
                                    jSONObjectOptJSONObject.put("build_banner_ad_duration", j13);
                                    jSONObjectOptJSONObject.put("ad_load_duration_full", j);
                                    jSONObject.put("duration", jOptLong2);
                                    jSONObject.put("ad_extra_data", jSONObjectOptJSONObject.toString());
                                    if (com.bytedance.sdk.component.utils.GEA.pc()) {
                                        jSONObject.toString();
                                    }
                                } catch (Throwable unused) {
                                }
                                return jSONObject;
                            }
                        });
                    } catch (Throwable unused) {
                    }
                }
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(int i7, String str) {
        PAGBannerAdLoadListener pAGBannerAdLoadListener;
        if (!this.ys.getAndSet(false) || (pAGBannerAdLoadListener = this.f18474pc) == null) {
            return;
        }
        pAGBannerAdLoadListener.onError(i7, str);
    }
}
