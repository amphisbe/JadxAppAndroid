package com.bytedance.sdk.openadsdk.core.cMH.HFI;

import com.bytedance.adsdk.ugeno.core.YF;
import com.bytedance.sdk.component.adexpress.ed.TH;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ZAy extends TH {
    private float JXf;
    private JSONObject ZAy;
    private YF ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private float f18508pc;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.cMH.HFI.ZAy$ZAy, reason: collision with other inner class name */
    public static class C0119ZAy extends TH.ZAy {
        private float JXf;
        private JSONObject ZAy;
        private YF ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private float f18509pc;

        public C0119ZAy ed(float f5) {
            this.f18509pc = f5;
            return this;
        }

        public C0119ZAy ZAy(JSONObject jSONObject) {
            this.ZAy = jSONObject;
            return this;
        }

        @Override // com.bytedance.sdk.component.adexpress.ed.TH.ZAy
        /* JADX INFO: renamed from: ed, reason: merged with bridge method [inline-methods] */
        public ZAy ZAy() {
            return new ZAy(this);
        }

        public C0119ZAy ZAy(YF yf) {
            this.ed = yf;
            return this;
        }

        public C0119ZAy ZAy(float f5) {
            this.JXf = f5;
            return this;
        }
    }

    public ZAy(C0119ZAy c0119ZAy) {
        super(c0119ZAy);
        this.ZAy = c0119ZAy.ZAy;
        this.ed = c0119ZAy.ed;
        this.JXf = c0119ZAy.JXf;
        this.f18508pc = c0119ZAy.f18509pc;
    }

    public float RMZ() {
        return this.f18508pc;
    }

    public JSONObject gp() {
        return this.ZAy;
    }

    public float lU() {
        return this.JXf;
    }

    public YF ms() {
        return this.ed;
    }
}
