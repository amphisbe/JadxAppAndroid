package com.bytedance.sdk.openadsdk.core.model;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.core.ed.JXf;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class NJ implements com.bytedance.sdk.component.adexpress.JXf {
    public final int CjQ;
    public final boolean GEA;
    public final long HFI;
    public final int JEb;
    public final float JXf;
    public int NJ;
    public int QgL;
    public JSONObject TH;
    public boolean YF;
    public final float ZAy;
    public int blP;
    public SparseArray<JXf.ZAy> bzE;
    public final int cMH;
    public final float ed;
    public final String par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    public final float f18536pc;
    public final int qQ;
    public JSONObject uLe;
    public final long ys;

    public static class ZAy {
        private int CjQ;
        private JSONObject GEA;
        private float HFI;
        private int JEb;
        private long JXf;
        private int NJ;
        private int QgL;
        private String TH;
        private boolean YF = false;
        protected SparseArray<JXf.ZAy> ZAy = new SparseArray<>();
        private boolean blP;
        private int bzE;
        private int cMH;
        private long ed;
        private int par;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private float f18537pc;
        private float qQ;
        private JSONObject uLe;
        private float ys;

        public ZAy HFI(int i7) {
            this.cMH = i7;
            return this;
        }

        public ZAy JXf(int i7) {
            this.QgL = i7;
            return this;
        }

        public ZAy ZAy(int i7) {
            this.NJ = i7;
            return this;
        }

        public ZAy ed(int i7) {
            this.bzE = i7;
            return this;
        }

        public ZAy pc(float f5) {
            this.qQ = f5;
            return this;
        }

        public ZAy qQ(int i7) {
            this.par = i7;
            return this;
        }

        public ZAy ys(int i7) {
            this.JEb = i7;
            return this;
        }

        public ZAy JXf(float f5) {
            this.HFI = f5;
            return this;
        }

        public ZAy ZAy(JSONObject jSONObject) {
            this.GEA = jSONObject;
            return this;
        }

        public ZAy ed(long j) {
            this.JXf = j;
            return this;
        }

        public ZAy pc(int i7) {
            this.CjQ = i7;
            return this;
        }

        public ZAy ZAy(boolean z3) {
            this.blP = z3;
            return this;
        }

        public ZAy ed(float f5) {
            this.ys = f5;
            return this;
        }

        public ZAy ZAy(long j) {
            this.ed = j;
            return this;
        }

        public ZAy ed(JSONObject jSONObject) {
            this.uLe = jSONObject;
            return this;
        }

        public ZAy ZAy(float f5) {
            this.f18537pc = f5;
            return this;
        }

        public ZAy ed(boolean z3) {
            this.YF = z3;
            return this;
        }

        public ZAy ZAy(String str) {
            this.TH = str;
            return this;
        }

        public ZAy ZAy(SparseArray<JXf.ZAy> sparseArray) {
            this.ZAy = sparseArray;
            return this;
        }

        public NJ ZAy() {
            return new NJ(this);
        }
    }

    private NJ(ZAy zAy) {
        this.YF = false;
        this.ZAy = zAy.qQ;
        this.ed = zAy.HFI;
        this.JXf = zAy.ys;
        this.f18536pc = zAy.f18537pc;
        this.ys = zAy.JXf;
        this.HFI = zAy.ed;
        this.qQ = zAy.CjQ;
        this.CjQ = zAy.JEb;
        this.JEb = zAy.cMH;
        this.cMH = zAy.par;
        this.par = zAy.TH;
        this.bzE = zAy.ZAy;
        this.GEA = zAy.blP;
        this.QgL = zAy.bzE;
        this.TH = zAy.GEA;
        this.NJ = zAy.NJ;
        this.uLe = zAy.uLe;
        this.YF = zAy.YF;
        this.blP = zAy.QgL;
    }
}
