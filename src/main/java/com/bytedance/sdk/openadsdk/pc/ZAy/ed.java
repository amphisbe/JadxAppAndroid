package com.bytedance.sdk.openadsdk.pc.ZAy;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ed {

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    public int f18660pc;
    public AtomicInteger ZAy = new AtomicInteger(0);
    public AtomicInteger ed = new AtomicInteger(0);
    public AtomicLong JXf = new AtomicLong(0);
    public AtomicInteger ys = new AtomicInteger(0);
    public Map<Integer, Integer> HFI = new HashMap();
    public AtomicBoolean qQ = new AtomicBoolean(false);

    public ed(int i7) {
        this.f18660pc = i7;
    }

    public JSONObject ZAy() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", this.ZAy.get());
            jSONObject.put("fail", this.ed.get());
            jSONObject.put("type", this.f18660pc);
            jSONObject.put("duration", this.JXf.get() / ((long) this.ZAy.get()));
            JSONObject jSONObject2 = new JSONObject();
            if (this.HFI.size() > 0) {
                for (Map.Entry<Integer, Integer> entry : this.HFI.entrySet()) {
                    jSONObject2.put(String.valueOf(entry.getKey()), entry.getValue());
                }
            }
            jSONObject.put("fail_error_code", jSONObject2);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public JSONObject ed() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", this.ZAy.get());
            jSONObject.put("fail", this.ed.get());
            jSONObject.put("type", this.f18660pc);
            jSONObject.put("time", this.ys.get());
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }
}
