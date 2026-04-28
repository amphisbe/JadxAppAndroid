package com.bytedance.adsdk.ed;

import android.graphics.Bitmap;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public class cMH {
    private final String CjQ;
    private final String HFI;
    private final int[][] JEb;
    private final String JXf;
    private final int ZAy;
    private final JSONArray cMH;
    private final int ed;
    private Bitmap par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final String f17188pc;
    private final List<ZAy> qQ;
    private final String ys;

    public static class ZAy {
        public int HFI;
        public String JXf;
        public int ZAy;
        public int ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        public String f17189pc;
        public String qQ;
        public int ys;
    }

    public cMH(int i7, int i9, String str, String str2, String str3, String str4, List<ZAy> list, String str5, int[][] iArr, JSONArray jSONArray) {
        this.ZAy = i7;
        this.ed = i9;
        this.JXf = str;
        this.f17188pc = str2;
        this.ys = str3;
        this.HFI = str4;
        this.qQ = list;
        this.CjQ = str5;
        this.JEb = iArr;
        this.cMH = jSONArray;
    }

    public String CjQ() {
        return this.JXf;
    }

    public int[][] HFI() {
        return this.JEb;
    }

    public String JEb() {
        return this.f17188pc;
    }

    public List<ZAy> JXf() {
        return this.qQ;
    }

    public int ZAy() {
        return this.ZAy;
    }

    public String cMH() {
        return this.ys;
    }

    public int ed() {
        return this.ed;
    }

    public Bitmap par() {
        return this.par;
    }

    public String pc() {
        return this.HFI;
    }

    public JSONArray qQ() {
        return this.cMH;
    }

    public String ys() {
        return this.CjQ;
    }

    public void ZAy(Bitmap bitmap) {
        this.par = bitmap;
    }
}
