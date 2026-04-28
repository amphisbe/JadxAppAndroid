package com.bytedance.sdk.openadsdk.pc;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class qQ {
    private long JXf;
    private long ZAy;
    private long ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private long f18663pc;
    private long ys;

    public void JXf(long j) {
        if (this.JXf <= 0) {
            this.JXf = j;
        }
    }

    public void ZAy(long j) {
        if (this.ZAy <= 0) {
            this.ZAy = j;
        }
    }

    public void ed(long j) {
        if (this.ed <= 0) {
            this.ed = j;
        }
    }

    public void pc(long j) {
        if (this.f18663pc <= 0) {
            this.f18663pc = j;
        }
    }

    public void ys(long j) {
        if (this.ys <= 0) {
            this.ys = j;
        }
    }

    public boolean ZAy() {
        return this.ZAy > 0;
    }

    public JSONObject ed() {
        return ZAy((JSONObject) null);
    }

    public void ZAy(long j, float f5) {
        if (f5 > 0.0f) {
            ZAy(j);
        }
        double d9 = f5;
        if (d9 >= 0.25d) {
            ZAy(j);
            ed(j);
        }
        if (d9 >= 0.5d) {
            ZAy(j);
            ed(j);
            JXf(j);
        }
        if (d9 >= 0.75d) {
            ZAy(j);
            ed(j);
            JXf(j);
            pc(j);
        }
        if (f5 >= 1.0f) {
            ZAy(j);
            ed(j);
            JXf(j);
            pc(j);
            ys(j);
        }
    }

    public JSONObject ZAy(JSONObject jSONObject) {
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (Exception unused) {
            }
        }
        long j = this.ZAy;
        if (j > 0) {
            jSONObject.put("show_start", j);
            long j9 = this.ed;
            if (j9 > 0) {
                jSONObject.put("show_firstQuartile", j9);
                long j10 = this.JXf;
                if (j10 > 0) {
                    jSONObject.put("show_mid", j10);
                    long j11 = this.f18663pc;
                    if (j11 > 0) {
                        jSONObject.put("show_thirdQuartile", j11);
                        long j12 = this.ys;
                        if (j12 > 0) {
                            jSONObject.put("show_full", j12);
                        }
                    }
                }
            }
        }
        return jSONObject;
    }
}
