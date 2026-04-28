package com.bytedance.sdk.component.ys.pc.JXf.ZAy;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class ed implements com.bytedance.sdk.component.ys.ed, Cloneable {
    private static volatile com.bytedance.sdk.component.ys.ed JEb;
    private File CjQ;
    private boolean HFI;
    private int JXf;
    private long ZAy;
    private int ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private int f18279pc;
    private boolean qQ;
    private boolean ys;

    public ed(int i7, int i9, int i10, long j, File file) {
        this(i7, i9, i10, j, i9 != 0, j != 0, file);
    }

    public static com.bytedance.sdk.component.ys.ed cMH() {
        return JEb;
    }

    @Override // com.bytedance.sdk.component.ys.ed
    public File CjQ() {
        return this.CjQ;
    }

    @Override // com.bytedance.sdk.component.ys.ed
    public boolean HFI() {
        return this.qQ;
    }

    @Override // com.bytedance.sdk.component.ys.ed
    public boolean JEb() {
        return true;
    }

    @Override // com.bytedance.sdk.component.ys.ed
    public int JXf() {
        return this.JXf;
    }

    @Override // com.bytedance.sdk.component.ys.ed
    public long ZAy() {
        return this.ZAy;
    }

    @Override // com.bytedance.sdk.component.ys.ed
    public int ed() {
        return this.ed;
    }

    @Override // com.bytedance.sdk.component.ys.ed
    public int pc() {
        return this.f18279pc;
    }

    @Override // com.bytedance.sdk.component.ys.ed
    public boolean qQ() {
        return this.HFI;
    }

    @Override // com.bytedance.sdk.component.ys.ed
    public boolean ys() {
        return this.ys;
    }

    public ed(int i7, int i9, int i10, long j, boolean z3, boolean z7, File file) {
        this.ZAy = j;
        this.ed = i7;
        this.JXf = i9;
        this.f18279pc = i10;
        this.ys = z3;
        this.HFI = z7;
        this.CjQ = file;
        this.qQ = i10 != 0;
    }

    public static void ZAy(Context context, com.bytedance.sdk.component.ys.ed edVar) {
        if (edVar != null) {
            JEb = edVar;
        } else {
            JEb = ZAy(new File(context.getCacheDir(), "image"));
        }
    }

    public static com.bytedance.sdk.component.ys.ed ZAy(File file) {
        long jZAy;
        int iJXf;
        int iPc;
        file.mkdirs();
        if (JEb == null) {
            iJXf = 10;
            iPc = 14;
            jZAy = 20;
        } else {
            jZAy = JEb.ZAy();
            iJXf = JEb.JXf();
            iPc = JEb.pc();
        }
        return new ed(0, iJXf, iPc, jZAy, file);
    }
}
