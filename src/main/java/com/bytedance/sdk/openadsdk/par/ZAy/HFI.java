package com.bytedance.sdk.openadsdk.par.ZAy;

import com.bytedance.sdk.component.ZAy.uLe;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.ms;
import com.bytedance.vodsetting.Module;
import com.ss.ttvideoengine.log.VideoEventOneOutSync;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class HFI extends com.bytedance.sdk.component.ZAy.ys<JSONObject, JSONObject> {
    private final WeakReference<ms> ZAy;

    public HFI(ms msVar) {
        this.ZAy = new WeakReference<>(msVar);
    }

    public static void ZAy(uLe ule, ms msVar) {
        ule.ZAy("interactiveFinish", new HFI(msVar));
    }

    @Override // com.bytedance.sdk.component.ZAy.ys
    public JSONObject ZAy(JSONObject jSONObject, com.bytedance.sdk.component.ZAy.HFI hfi) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        WeakReference<ms> weakReference = this.ZAy;
        if (weakReference != null && weakReference.get() != null) {
            ms msVar = this.ZAy.get();
            hjQ hjqPc = msVar.pc();
            try {
                boolean z3 = true;
                int i7 = 0;
                if (jSONObject.optInt(VideoEventOneOutSync.END_TYPE_FINISH, 1) != 1) {
                    z3 = false;
                }
                int iOptInt = jSONObject.optInt("reduce_duration", -1);
                int iDGj = hjqPc != null ? hjqPc.dGj() : 0;
                if (iOptInt >= 0 && iDGj >= 0) {
                    iOptInt = Math.min(iOptInt, iDGj);
                } else if (iOptInt < 0) {
                    iOptInt = iDGj >= 0 ? iDGj : 0;
                }
                if (z3) {
                    msVar.JXf(iOptInt);
                } else {
                    i7 = -1;
                }
                jSONObject2.put(Module.ResponseKey.Code, i7);
                jSONObject2.put("reduce_duration", iOptInt);
            } catch (JSONException e2) {
                VN.JXf("InteractiveFinishMethod", e2.getMessage());
            }
        }
        return jSONObject2;
    }
}
