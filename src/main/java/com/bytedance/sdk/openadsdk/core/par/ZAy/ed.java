package com.bytedance.sdk.openadsdk.core.par.ZAy;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.par.ed.JXf;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import java.io.File;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class ed {
    public ZAy HFI;
    protected int JXf;
    public int ZAy;
    protected final Context ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    protected double f18578pc;
    public int ys;

    public static class ZAy {
        public boolean JXf;
        public int ZAy;
        public int ed;
    }

    public ed(Context context, int i7, int i9) {
        this.JXf = 0;
        this.f18578pc = 0.0d;
        if (i9 > 0 && i7 > 0) {
            this.f18578pc = ((double) i7) / ((double) i9);
        }
        float fCjQ = DZJ.CjQ(context);
        if (fCjQ != 0.0f && i7 > 0) {
            this.JXf = (int) (i7 / fCjQ);
        }
        this.ed = context.getApplicationContext();
    }

    public abstract com.bytedance.sdk.openadsdk.core.par.ZAy ZAy(String str, File file, List<JXf> list);

    public void ZAy(Exception exc, int i7) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("exception", exc.getMessage());
            jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i7);
            com.bytedance.sdk.openadsdk.GEA.JXf.ZAy().ZAy("load_vast", jSONObject);
        } catch (Exception unused) {
        }
    }

    public boolean ZAy(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        try {
            return Integer.parseInt(str) < 2;
        } catch (NumberFormatException unused) {
            return true;
        }
    }

    public String ZAy(String str, List<JXf> list) {
        int i7 = this.ZAy;
        String strPc = null;
        if (i7 >= 5) {
            return null;
        }
        this.ZAy = i7 + 1;
        if (str == null) {
            return null;
        }
        try {
            com.bytedance.sdk.component.qQ.ed.ed edVarJXf = com.bytedance.sdk.openadsdk.YF.ed.ed().JXf().JXf();
            edVarJXf.ed(str);
            com.bytedance.sdk.component.qQ.ed edVarZAy = edVarJXf.ZAy();
            strPc = edVarZAy.pc();
            edVarZAy.ZAy();
            return strPc;
        } catch (Exception e2) {
            ZAy(e2, 0);
            if (list.isEmpty()) {
                return strPc;
            }
            JXf.ed((hjQ) null, list, com.bytedance.sdk.openadsdk.core.par.ZAy.ZAy.WRAPPER_TIMEOUT, -1L, (String) null, (String) null);
            return strPc;
        }
    }
}
