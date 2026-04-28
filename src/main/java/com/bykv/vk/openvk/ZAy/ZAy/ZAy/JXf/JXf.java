package com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf;

import android.text.TextUtils;
import java.io.Serializable;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class JXf implements Serializable {
    private String CjQ;
    private int GEA;
    private ed HFI;
    private boolean JEb;
    public int JXf;
    private String NJ;
    private String TH;
    private int VN;
    private int Vgq;
    private boolean YF;
    private boolean blP;
    private int bzE;
    public String ed;
    private int nZD;
    private ed qQ;
    private long uLe;
    private int cMH = 204800;
    private int par = 0;
    private int QgL = 0;
    protected float ZAy = -1.0f;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    public final HashMap<String, Object> f16639pc = new HashMap<>();
    private int lw = 10000;
    private int hjQ = 10000;
    private int ycf = 10000;
    private int zJF = 0;
    public int ys = 1;
    private JSONObject uH = new JSONObject();

    public JXf(String str, ed edVar, ed edVar2, int i7, int i9) {
        this.VN = 0;
        this.nZD = 0;
        this.CjQ = str;
        this.HFI = edVar;
        this.qQ = edVar2;
        this.VN = i7;
        this.nZD = i9;
    }

    public int CjQ() {
        return this.bzE;
    }

    public float GEA() {
        float f5 = this.ZAy;
        if (f5 != -1.0f) {
            return f5;
        }
        if (bzE()) {
            return this.qQ.CjQ();
        }
        ed edVar = this.HFI;
        if (edVar != null) {
            return edVar.CjQ();
        }
        return -1.0f;
    }

    public int HFI() {
        if (bzE()) {
            return this.qQ.GEA();
        }
        ed edVar = this.HFI;
        if (edVar != null) {
            return edVar.GEA();
        }
        return 0;
    }

    public int JEb() {
        return this.GEA;
    }

    public JSONObject JXf() {
        return this.uH;
    }

    public String NJ() {
        if (bzE()) {
            return this.qQ.par();
        }
        ed edVar = this.HFI;
        if (edVar != null) {
            return edVar.par();
        }
        return null;
    }

    public long QgL() {
        if (bzE()) {
            return this.qQ.ys();
        }
        ed edVar = this.HFI;
        if (edVar != null) {
            return edVar.ys();
        }
        return 0L;
    }

    public boolean TH() {
        if (bzE()) {
            return this.qQ.nZD();
        }
        ed edVar = this.HFI;
        if (edVar != null) {
            return edVar.nZD();
        }
        return true;
    }

    public int VN() {
        return this.hjQ;
    }

    public int YF() {
        return this.VN;
    }

    public void ZAy(int i7) {
        this.Vgq = i7;
    }

    public int blP() {
        return this.lw;
    }

    public boolean bzE() {
        ed edVar;
        return this.nZD == 1 && (edVar = this.qQ) != null && !TextUtils.isEmpty(edVar.par()) && (com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.HFI() == 2 || this.VN == 1);
    }

    public long cMH() {
        return this.uLe;
    }

    public boolean ed() {
        return this.Vgq == 2;
    }

    public ed hjQ() {
        return this.HFI;
    }

    public int lw() {
        return this.zJF;
    }

    public int nZD() {
        return this.ycf;
    }

    public boolean par() {
        return this.YF;
    }

    public int pc() {
        return this.uH.optInt("pitaya_cache_size", 0);
    }

    public boolean qQ() {
        return this.blP;
    }

    public String uLe() {
        if (bzE()) {
            return this.qQ.bzE();
        }
        ed edVar = this.HFI;
        if (edVar != null) {
            return edVar.bzE();
        }
        return null;
    }

    public ed ycf() {
        return this.qQ;
    }

    public String ys() {
        return this.CjQ;
    }

    public boolean zJF() {
        return this.JEb;
    }

    public void CjQ(int i7) {
        this.zJF = i7;
    }

    public void JXf(int i7) {
        this.GEA = i7;
    }

    public boolean ZAy() {
        int i7 = this.Vgq;
        return i7 == 1 || i7 == 2;
    }

    public void ed(String str) {
        this.TH = str;
    }

    public void pc(String str) {
        this.ed = str;
    }

    public void qQ(int i7) {
        this.ycf = i7;
    }

    public synchronized Object ys(String str) {
        return this.f16639pc.get(str);
    }

    public void JXf(String str) {
        this.NJ = str;
    }

    public void ZAy(String str) {
        this.CjQ = str;
    }

    public void ed(int i7) {
        this.bzE = i7;
    }

    public void pc(int i7) {
        this.JXf = i7;
    }

    public void ys(int i7) {
        this.lw = i7;
    }

    public void ZAy(long j) {
        this.uLe = j;
    }

    public void ed(boolean z3) {
        this.JEb = z3;
    }

    public void HFI(int i7) {
        this.hjQ = i7;
    }

    public void ZAy(boolean z3) {
        this.YF = z3;
    }

    public synchronized void ZAy(String str, Object obj) {
        this.f16639pc.put(str, obj);
    }
}
