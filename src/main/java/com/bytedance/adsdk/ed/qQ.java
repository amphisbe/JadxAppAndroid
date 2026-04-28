package com.bytedance.adsdk.ed;

import android.graphics.Rect;
import android.util.LongSparseArray;
import android.util.SparseArray;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public class qQ {
    private LongSparseArray<com.bytedance.adsdk.ed.JXf.JXf.ys> CjQ;
    private List<com.bytedance.adsdk.ed.JXf.HFI> HFI;
    private List<com.bytedance.adsdk.ed.JXf.JXf.ys> JEb;
    private Map<String, List<com.bytedance.adsdk.ed.JXf.JXf.ys>> JXf;
    private JXf NJ;
    private float QgL;
    private float TH;
    private ZAy YF;
    private ed blP;
    private boolean bzE;
    private Rect cMH;
    private float par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private Map<String, cMH> f17193pc;
    private SparseArray<com.bytedance.adsdk.ed.JXf.pc> qQ;
    private Map<String, com.bytedance.adsdk.ed.JXf.JXf> ys;
    private final YF ZAy = new YF();
    private final HashSet<String> ed = new HashSet<>();
    private int GEA = 0;
    private String uLe = "";

    public static class JXf {
        public String HFI;
        public String JXf;
        public int ZAy;
        public String ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        public String f17194pc;
        public JSONArray qQ;
        public int[] ys;
    }

    public static class ZAy {
        public String HFI;
        public Map<String, Object> JXf;
        public int ZAy;
        public Map<String, Object> ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        public int f17195pc;
        public JSONArray qQ;
        public int ys;
    }

    public static class ed {
        public JSONArray JXf;
        public String ZAy;
        public int[][] ed;
    }

    public JXf CjQ() {
        return this.NJ;
    }

    public Map<String, com.bytedance.adsdk.ed.JXf.JXf> GEA() {
        return this.ys;
    }

    public float HFI() {
        return this.par;
    }

    public String JEb() {
        return this.uLe;
    }

    public YF JXf() {
        return this.ZAy;
    }

    public Map<String, cMH> NJ() {
        return this.f17193pc;
    }

    public float QgL() {
        return this.TH;
    }

    public List<com.bytedance.adsdk.ed.JXf.JXf.ys> TH() {
        return this.JEb;
    }

    public void ZAy(Rect rect, float f5, float f10, float f11, List<com.bytedance.adsdk.ed.JXf.JXf.ys> list, LongSparseArray<com.bytedance.adsdk.ed.JXf.JXf.ys> longSparseArray, Map<String, List<com.bytedance.adsdk.ed.JXf.JXf.ys>> map, Map<String, cMH> map2, SparseArray<com.bytedance.adsdk.ed.JXf.pc> sparseArray, Map<String, com.bytedance.adsdk.ed.JXf.JXf> map3, List<com.bytedance.adsdk.ed.JXf.HFI> list2, JXf jXf, String str, ZAy zAy, ed edVar) {
        this.cMH = rect;
        this.par = f5;
        this.QgL = f10;
        this.TH = f11;
        this.JEb = list;
        this.CjQ = longSparseArray;
        this.JXf = map;
        this.f17193pc = map2;
        this.qQ = sparseArray;
        this.ys = map3;
        this.HFI = list2;
        this.NJ = jXf;
        this.uLe = str;
        this.YF = zAy;
        this.blP = edVar;
    }

    public SparseArray<com.bytedance.adsdk.ed.JXf.pc> bzE() {
        return this.qQ;
    }

    public ed cMH() {
        return this.blP;
    }

    public int ed() {
        return this.GEA;
    }

    public ZAy par() {
        return this.YF;
    }

    public Rect pc() {
        return this.cMH;
    }

    public float qQ() {
        return this.QgL;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("LottieComposition:\n");
        Iterator<com.bytedance.adsdk.ed.JXf.JXf.ys> it = this.JEb.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().ZAy("\t"));
        }
        return sb2.toString();
    }

    public float uLe() {
        return this.QgL - this.par;
    }

    public float ys() {
        return (long) ((uLe() / this.TH) * 1000.0f);
    }

    public com.bytedance.adsdk.ed.JXf.HFI JXf(String str) {
        int size = this.HFI.size();
        for (int i7 = 0; i7 < size; i7++) {
            com.bytedance.adsdk.ed.JXf.HFI hfi = this.HFI.get(i7);
            if (hfi.ZAy(str)) {
                return hfi;
            }
        }
        return null;
    }

    public void ed(boolean z3) {
        this.ZAy.ZAy(z3);
    }

    public List<com.bytedance.adsdk.ed.JXf.JXf.ys> ed(String str) {
        return this.JXf.get(str);
    }

    public void ZAy(String str) {
        this.ed.add(str);
    }

    public void ZAy(boolean z3) {
        this.bzE = z3;
    }

    public void ZAy(int i7) {
        this.GEA += i7;
    }

    public boolean ZAy() {
        return this.bzE;
    }

    public com.bytedance.adsdk.ed.JXf.JXf.ys ZAy(long j) {
        return this.CjQ.get(j);
    }

    public float ZAy(float f5) {
        return com.bytedance.adsdk.ed.HFI.ys.ZAy(this.par, this.QgL, f5);
    }
}
