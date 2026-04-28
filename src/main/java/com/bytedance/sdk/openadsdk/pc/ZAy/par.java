package com.bytedance.sdk.openadsdk.pc.ZAy;

import android.content.Context;
import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.YF;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.unity3d.services.UnityAdsConstants;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class par implements com.bytedance.sdk.component.HFI.ZAy.ys {
    private final String ZAy = "[7502]";

    @Override // com.bytedance.sdk.component.HFI.ZAy.ys
    public boolean CjQ() {
        return true;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ys
    public long GEA() {
        long jZAy = com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("log_queue_timeout", TTVideoEngineInterface.GLOBAL_PLAYER_OPTION_MIN);
        if (jZAy < 30000 || jZAy > UnityAdsConstants.Timeout.INIT_TIMEOUT_MS) {
            return 40000L;
        }
        return jZAy;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ys
    public int HFI() {
        return 1;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ys
    public String JEb() {
        return pOH.pc();
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ys
    public boolean JXf() {
        return true;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ys
    public boolean NJ() {
        return com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("batch_log_config", "enable", 0) == 1;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ys
    public com.bytedance.sdk.component.HFI.ZAy.qQ QgL() {
        return null;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ys
    public void TH() {
        ZAy.ZAy(ZAy.HFI);
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ys
    public int YF() {
        return com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("batch_log_config", "once_max", 10);
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ys
    public com.bytedance.sdk.component.HFI.ZAy.pc.ZAy ZAy(JSONObject jSONObject) {
        return null;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ys
    public boolean bzE() {
        return BinderPoolService.ZAy;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ys
    public com.bytedance.sdk.component.HFI.ZAy.ys.JXf cMH() {
        return new qQ();
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ys
    public boolean ed() {
        return false;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ys
    public com.bytedance.sdk.component.HFI.ZAy.HFI par() {
        com.bytedance.sdk.component.HFI.ZAy.HFI hfiZAy;
        synchronized (this) {
            hfiZAy = com.bytedance.sdk.openadsdk.multipro.ZAy.ZAy.ZAy(uLe.ZAy());
        }
        return hfiZAy;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ys
    public Executor pc() {
        return Dvk.pc();
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ys
    public boolean qQ() {
        return false;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ys
    public boolean uLe() {
        return com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("batch_log_config", "log_list_reuse", 0) == 1;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ys
    public Executor ys() {
        return Dvk.CjQ();
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ys
    public int JXf(String str) {
        bzE bzeYh = com.bytedance.sdk.openadsdk.core.settings.TH.JA().Yh();
        if (bzeYh == null) {
            return 3;
        }
        return bzeYh.ZAy(str);
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ys
    public boolean ZAy() {
        return false;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ys
    public String ed(String str) {
        return com.bytedance.sdk.component.pc.ZAy.ZAy(str, com.bytedance.sdk.openadsdk.core.ZAy.ZAy());
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ys
    public boolean ZAy(Context context) {
        return YF.ZAy(context);
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ys
    public String ZAy(String str) {
        return com.bytedance.sdk.component.pc.ZAy.ed(str, com.bytedance.sdk.openadsdk.core.ZAy.ZAy());
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ys
    public void ZAy(boolean z3, int i7, long j, com.bytedance.sdk.component.HFI.ZAy.HFI.pc pcVar) {
        Runnable runnableZAy;
        if (pcVar == null) {
            return;
        }
        ZAy.ZAy(ZAy.JXf, z3, i7, j);
        if (z3) {
            com.bytedance.sdk.openadsdk.GEA.JXf.ZAy("track_link_result", false, (com.bytedance.sdk.openadsdk.GEA.ed) new TH(true, pcVar));
            return;
        }
        bzE bzeYh = com.bytedance.sdk.openadsdk.core.settings.TH.JA().Yh();
        if (bzeYh == null || pcVar.pc() >= bzeYh.ZAy(pcVar.HFI())) {
            com.bytedance.sdk.openadsdk.GEA.JXf.ZAy("track_link_result", false, (com.bytedance.sdk.openadsdk.GEA.ed) new TH(false, pcVar));
        } else {
            if (!bzeYh.ZAy() || (runnableZAy = pcVar.ZAy(com.bytedance.sdk.openadsdk.core.QgL.ZAy(uLe.ZAy()), null)) == null) {
                return;
            }
            Dvk.ZAy().schedule(runnableZAy, bzeYh.ed(pcVar.HFI()), TimeUnit.SECONDS);
        }
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ys
    public void ZAy(boolean z3) {
        ZAy.ZAy(ZAy.HFI, z3);
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ys
    public HandlerThread ZAy(String str, int i7) {
        return com.bytedance.sdk.component.utils.CjQ.ZAy(str, i7);
    }
}
