package com.bytedance.sdk.component.HFI.ZAy.HFI;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class pc {
    private String CjQ;
    private final String HFI;
    private final boolean JXf;
    private final String ZAy;
    private final String ed;
    private boolean par;
    private String qQ;
    private final int ys;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private int f18123pc = -1;
    private int JEb = 0;
    private String cMH = null;

    public pc(String str, String str2, boolean z3, int i7, String str3) {
        this.ZAy = str;
        this.ed = str2;
        this.JXf = z3;
        this.ys = i7;
        this.HFI = str3;
    }

    public int CjQ() {
        return this.JEb;
    }

    public String HFI() {
        return this.HFI;
    }

    public String JEb() {
        return this.CjQ;
    }

    public boolean JXf() {
        return this.JXf;
    }

    public String ZAy() {
        return this.ZAy;
    }

    public boolean cMH() {
        return this.par;
    }

    public String ed() {
        return this.ed;
    }

    public boolean par() {
        return this.f18123pc == -1;
    }

    public int pc() {
        return this.f18123pc;
    }

    public String qQ() {
        return this.qQ;
    }

    public int ys() {
        return this.ys;
    }

    public void JXf(String str) {
        this.cMH = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.isEmpty(this.CjQ)) {
            this.CjQ = String.valueOf(this.cMH);
            return;
        }
        this.CjQ += "," + this.cMH;
    }

    public void ZAy(int i7) {
        this.f18123pc = i7;
    }

    public void ed(int i7) {
        this.JEb = i7;
        if (i7 == 0) {
            return;
        }
        if (TextUtils.isEmpty(this.qQ)) {
            this.qQ = String.valueOf(this.JEb);
            return;
        }
        this.qQ += "," + this.JEb;
    }

    public void ZAy(String str) {
        this.qQ = str;
    }

    public void ZAy(boolean z3) {
        this.par = z3;
    }

    public Runnable ZAy(String str, Map<String, String> map) {
        return ZAy.ZAy().ZAy(this, str, map);
    }

    public void ed(String str) {
        this.CjQ = str;
    }
}
