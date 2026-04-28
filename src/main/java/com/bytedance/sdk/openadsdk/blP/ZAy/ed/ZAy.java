package com.bytedance.sdk.openadsdk.blP.ZAy.ed;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.CjQ.CjQ;
import com.bytedance.sdk.openadsdk.core.settings.TH;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private static volatile ZAy f18382pc;
    private AtomicLong ZAy = new AtomicLong(0);
    private int ed = 0;
    private String JXf = "";

    private ZAy() {
    }

    public static ZAy ZAy() {
        if (f18382pc == null) {
            synchronized (ZAy.class) {
                try {
                    if (f18382pc == null) {
                        ZAy zAy = new ZAy();
                        f18382pc = zAy;
                        zAy.JXf();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f18382pc;
    }

    public boolean JXf() {
        return TH.JA().Vgq("gaid");
    }

    public String ed() {
        return JXf() ? this.JXf : "";
    }

    public void ZAy(String str) {
        this.JXf = str;
    }

    public void ZAy(boolean z3) {
        if (this.ed == 1 || !TextUtils.isEmpty(ed())) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (z3 || this.ZAy.get() <= jElapsedRealtime) {
            this.ZAy.set(jElapsedRealtime + 300000);
            Dvk.ZAy((CjQ) new DeviceUtils.JXf());
        }
    }

    public void ZAy(int i7) {
        this.ed = i7;
    }

    public void ZAy(JSONObject jSONObject) {
        if (!JXf() || jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("gaid", this.JXf);
        } catch (JSONException unused) {
        }
    }
}
