package com.bytedance.sdk.openadsdk.core.model;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.core.ed.JXf;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class QgL {
    private final float CjQ;
    private final SparseArray<JXf.ZAy> GEA;
    private final float HFI;
    private final long JEb;
    private final int[] JXf;
    private final int NJ;
    private final int QgL;
    private final int TH;
    private final String YF;
    private final int[] ZAy;
    private final JSONObject blP;
    private final int bzE;
    private final long cMH;
    private final int[] ed;
    private final int par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final int[] f18538pc;
    private final float qQ;
    private final JSONObject uLe;
    private final float ys;

    public static class ZAy {
        private float CjQ;
        private int GEA;
        private float HFI;
        private float JEb;
        float JXf;
        private int NJ;
        private int[] QgL;
        private int[] TH;
        private int VN;
        private int YF;
        float ZAy;
        private String blP;
        private int bzE;
        private int[] cMH;
        int ed;
        private JSONObject lw;
        private JSONObject nZD;
        private int[] par;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private long f18539pc;
        private float qQ;
        private SparseArray<JXf.ZAy> uLe;
        private long ys;

        public ZAy HFI(float f5) {
            this.JEb = f5;
            return this;
        }

        public ZAy JXf(int i7) {
            this.ed = i7;
            return this;
        }

        public ZAy ZAy(int i7) {
            this.VN = i7;
            return this;
        }

        public ZAy ed(JSONObject jSONObject) {
            this.lw = jSONObject;
            return this;
        }

        public ZAy pc(float f5) {
            this.qQ = f5;
            return this;
        }

        public ZAy ys(float f5) {
            this.CjQ = f5;
            return this;
        }

        public ZAy HFI(int i7) {
            this.NJ = i7;
            return this;
        }

        public ZAy JXf(float f5) {
            this.HFI = f5;
            return this;
        }

        public ZAy ZAy(JSONObject jSONObject) {
            this.nZD = jSONObject;
            return this;
        }

        public ZAy ed(int i7) {
            this.YF = i7;
            return this;
        }

        public ZAy pc(int[] iArr) {
            this.TH = iArr;
            return this;
        }

        public ZAy ys(int i7) {
            this.GEA = i7;
            return this;
        }

        public ZAy JXf(int[] iArr) {
            this.QgL = iArr;
            return this;
        }

        public ZAy ZAy(SparseArray<JXf.ZAy> sparseArray) {
            this.uLe = sparseArray;
            return this;
        }

        public ZAy ed(float f5) {
            this.JXf = f5;
            return this;
        }

        public ZAy pc(int i7) {
            this.bzE = i7;
            return this;
        }

        public ZAy ZAy(float f5) {
            this.ZAy = f5;
            return this;
        }

        public ZAy ed(long j) {
            this.ys = j;
            return this;
        }

        public ZAy ZAy(long j) {
            this.f18539pc = j;
            return this;
        }

        public ZAy ed(int[] iArr) {
            this.par = iArr;
            return this;
        }

        public ZAy ZAy(int[] iArr) {
            this.cMH = iArr;
            return this;
        }

        public ZAy ZAy(String str) {
            this.blP = str;
            return this;
        }

        public QgL ZAy() {
            return new QgL(this);
        }
    }

    public JSONObject ZAy() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = this.blP;
            if (jSONObject2 != null) {
                try {
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject.putOpt(next, this.blP.opt(next));
                    }
                } catch (Exception unused) {
                }
            }
            int[] iArr = this.ZAy;
            if (iArr != null && iArr.length == 2) {
                jSONObject.putOpt("ad_x", Integer.valueOf(iArr[0])).putOpt("ad_y", Integer.valueOf(this.ZAy[1]));
            }
            int[] iArr2 = this.ed;
            if (iArr2 != null && iArr2.length == 2) {
                jSONObject.putOpt("width", Integer.valueOf(iArr2[0])).putOpt("height", Integer.valueOf(this.ed[1]));
            }
            int[] iArr3 = this.JXf;
            if (iArr3 != null && iArr3.length == 2) {
                jSONObject.putOpt("button_x", Integer.valueOf(iArr3[0])).putOpt("button_y", Integer.valueOf(this.JXf[1]));
            }
            int[] iArr4 = this.f18538pc;
            if (iArr4 != null && iArr4.length == 2) {
                jSONObject.putOpt("button_width", Integer.valueOf(iArr4[0])).putOpt("button_height", Integer.valueOf(this.f18538pc[1]));
            }
            jSONObject.putOpt("down_x", Float.toString(this.ys)).putOpt("down_y", Float.toString(this.HFI)).putOpt("up_x", Float.toString(this.qQ)).putOpt("up_y", Float.toString(this.CjQ)).putOpt("down_time", Long.valueOf(this.JEb)).putOpt("up_time", Long.valueOf(this.cMH)).putOpt("toolType", Integer.valueOf(this.par)).putOpt("deviceId", Integer.valueOf(this.QgL)).putOpt("source", Integer.valueOf(this.TH)).putOpt("ft", ZAy(this.GEA, this.bzE)).putOpt("click_area_type", this.YF);
            int i7 = this.NJ;
            if (i7 > 0) {
                jSONObject.putOpt("areaType", Integer.valueOf(i7));
            }
            JSONObject jSONObject3 = this.uLe;
            if (jSONObject3 != null) {
                jSONObject.putOpt("rectInfo", jSONObject3);
            }
        } catch (Exception unused2) {
        }
        return jSONObject;
    }

    private QgL(ZAy zAy) {
        this.ZAy = zAy.par;
        this.ed = zAy.QgL;
        this.f18538pc = zAy.TH;
        this.JXf = zAy.cMH;
        this.ys = zAy.JEb;
        this.HFI = zAy.CjQ;
        this.qQ = zAy.qQ;
        this.CjQ = zAy.HFI;
        this.JEb = zAy.ys;
        this.cMH = zAy.f18539pc;
        this.par = zAy.bzE;
        this.QgL = zAy.GEA;
        this.TH = zAy.NJ;
        this.bzE = zAy.YF;
        this.GEA = zAy.uLe;
        this.YF = zAy.blP;
        this.NJ = zAy.VN;
        this.uLe = zAy.nZD;
        this.blP = zAy.lw;
    }

    public static JSONObject ZAy(SparseArray<JXf.ZAy> sparseArray, int i7) {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            if (sparseArray != null) {
                for (int i9 = 0; i9 < sparseArray.size(); i9++) {
                    JXf.ZAy zAyValueAt = sparseArray.valueAt(i9);
                    if (zAyValueAt != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.putOpt("force", Double.valueOf(zAyValueAt.JXf)).putOpt("mr", Double.valueOf(zAyValueAt.ed)).putOpt("phase", Integer.valueOf(zAyValueAt.ZAy)).putOpt(CampaignEx.JSON_KEY_ST_TS, Long.valueOf(zAyValueAt.f18527pc));
                        jSONArray.put(jSONObject2);
                        jSONObject.putOpt("ftc", Integer.valueOf(i7)).putOpt("info", jSONArray);
                    }
                }
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }
}
