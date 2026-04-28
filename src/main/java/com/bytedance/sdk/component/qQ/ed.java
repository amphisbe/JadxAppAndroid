package com.bytedance.sdk.component.qQ;

import com.bytedance.sdk.component.ed.ZAy.cMH;
import java.io.File;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    final long HFI;
    private final boolean JEb;
    final Map<String, String> JXf;
    final int ZAy;
    final String ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    final String f18253pc;
    cMH qQ;
    final long ys;
    private File CjQ = null;
    private byte[] cMH = null;

    public ed(boolean z3, int i7, String str, Map<String, String> map, String str2, long j, long j9) {
        this.JEb = z3;
        this.ZAy = i7;
        this.ed = str;
        this.JXf = map;
        this.f18253pc = str2;
        this.ys = j;
        this.HFI = j9;
    }

    public boolean HFI() {
        return this.JEb;
    }

    public Map<String, String> JXf() {
        return this.JXf;
    }

    public int ZAy() {
        return this.ZAy;
    }

    public String ed() {
        return this.ed;
    }

    public String pc() {
        return this.f18253pc;
    }

    public cMH qQ() {
        return this.qQ;
    }

    public File ys() {
        return this.CjQ;
    }

    public void ZAy(File file) {
        this.CjQ = file;
    }

    public void ZAy(byte[] bArr) {
        this.cMH = bArr;
    }

    public void ZAy(cMH cmh) {
        this.qQ = cmh;
    }
}
