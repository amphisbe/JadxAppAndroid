package com.bytedance.sdk.openadsdk.JEb;

import android.os.SystemClock;
import android.text.TextUtils;
import com.applovin.impl.N;
import com.bytedance.sdk.component.ys.NJ;
import com.bytedance.sdk.component.ys.par;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.kuaishou.security.kste.logic.util.PerfUtils;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ed<T> implements NJ<T> {
    private final NJ<T> JXf;
    private final long ZAy = SystemClock.elapsedRealtime();
    private final String ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final hjQ f18308pc;

    public ed(final hjQ hjq, String str, NJ<T> nj) {
        this.JXf = nj;
        this.f18308pc = hjq;
        this.ed = str;
        if (pc.ed()) {
            com.bytedance.sdk.openadsdk.uLe.JXf.ZAy(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.JEb.ed.1
                @Override // com.bytedance.sdk.openadsdk.uLe.pc
                public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                    com.bytedance.sdk.openadsdk.uLe.ed.ZAy zAyE = N.e("load_img");
                    hjQ hjq2 = hjq;
                    if (hjq2 != null) {
                        zAyE.JXf(hjq2.gp(PerfUtils.NATIVE_SECURITY_SESSION_ID));
                        zAyE.pc(pOH.JXf(hjq.uyq()));
                    }
                    zAyE.ZAy(BuildConfig.VERSION_NAME);
                    return zAyE;
                }
            });
        }
    }

    @Override // com.bytedance.sdk.component.ys.NJ
    public void ZAy(par<T> parVar) {
        NJ<T> nj = this.JXf;
        if (nj != null) {
            nj.ZAy(parVar);
        }
        if (this.f18308pc != null) {
            final long jElapsedRealtime = SystemClock.elapsedRealtime() - this.ZAy;
            final int iQQ = parVar.qQ() / 1024;
            final int i7 = parVar.HFI() ? 1 : 0;
            com.bytedance.sdk.openadsdk.GEA.JXf.ZAy("load_image_success", false, new com.bytedance.sdk.openadsdk.GEA.ed() { // from class: com.bytedance.sdk.openadsdk.JEb.ed.2
                @Override // com.bytedance.sdk.openadsdk.GEA.ed
                public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", jElapsedRealtime);
                    jSONObject.put("url", ed.this.ed);
                    jSONObject.put("preload_size", iQQ);
                    jSONObject.put("local_cache", i7);
                    jSONObject.put("image_mode", ed.this.f18308pc.GZ());
                    jSONObject.put("use_new_img", pc.ed() ? 1 : 0);
                    return com.bytedance.sdk.openadsdk.GEA.ZAy.pc.ed().ZAy("load_image_success").ZAy(ed.this.f18308pc.uyq()).ed(jSONObject.toString());
                }
            });
            if (pc.ed()) {
                com.bytedance.sdk.openadsdk.uLe.JXf.ed(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.JEb.ed.3
                    @Override // com.bytedance.sdk.openadsdk.uLe.pc
                    public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                        com.bytedance.sdk.openadsdk.uLe.ed.ZAy zAyE = N.e("load_img");
                        if (ed.this.f18308pc != null) {
                            zAyE.JXf(ed.this.f18308pc.gp(PerfUtils.NATIVE_SECURITY_SESSION_ID));
                            zAyE.pc(pOH.JXf(ed.this.f18308pc.uyq()));
                        }
                        zAyE.ZAy(BuildConfig.VERSION_NAME);
                        return zAyE;
                    }
                });
            }
        }
    }

    @Override // com.bytedance.sdk.component.ys.NJ
    public void ZAy(final int i7, final String str, final Throwable th) {
        NJ<T> nj = this.JXf;
        if (nj != null) {
            nj.ZAy(i7, str, th);
        }
        hjQ hjq = this.f18308pc;
        if (hjq != null) {
            if (!TextUtils.isEmpty(pOH.ZAy(hjq))) {
                final long jElapsedRealtime = SystemClock.elapsedRealtime() - this.ZAy;
                com.bytedance.sdk.openadsdk.GEA.JXf.ZAy("load_image_error", false, new com.bytedance.sdk.openadsdk.GEA.ed() { // from class: com.bytedance.sdk.openadsdk.JEb.ed.4
                    @Override // com.bytedance.sdk.openadsdk.GEA.ed
                    public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("duration", jElapsedRealtime);
                        jSONObject.put("url", ed.this.ed);
                        jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i7);
                        Throwable th2 = th;
                        if (th2 instanceof NullPointerException) {
                            ApmHelper.reportCustomError("image load fail", "image_load", th2);
                        }
                        jSONObject.put("error_message", str);
                        jSONObject.put("image_mode", ed.this.f18308pc.GZ());
                        jSONObject.put("use_new_img", pc.ed() ? 1 : 0);
                        return com.bytedance.sdk.openadsdk.GEA.ZAy.pc.ed().ZAy("load_image_error").ZAy(ed.this.f18308pc.uyq()).ed(jSONObject.toString());
                    }
                });
            }
            if (pc.ed()) {
                com.bytedance.sdk.openadsdk.uLe.JXf.JXf(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.JEb.ed.5
                    @Override // com.bytedance.sdk.openadsdk.uLe.pc
                    public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                        com.bytedance.sdk.openadsdk.uLe.ed.ZAy zAyE = N.e("load_img");
                        if (ed.this.f18308pc != null) {
                            zAyE.JXf(ed.this.f18308pc.gp(PerfUtils.NATIVE_SECURITY_SESSION_ID));
                            zAyE.pc(pOH.JXf(ed.this.f18308pc.uyq()));
                        }
                        zAyE.ZAy(BuildConfig.VERSION_NAME);
                        return zAyE;
                    }
                });
            }
        }
    }
}
