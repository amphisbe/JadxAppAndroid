package com.bytedance.adsdk.ugeno.ys;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class JXf {
    int CjQ;
    int GEA;
    int HFI;
    int JEb;
    int NJ;
    int QgL;
    int TH;
    boolean YF;
    float cMH;
    float par;
    int qQ;
    boolean uLe;
    int ys;
    int ZAy = Integer.MAX_VALUE;
    int ed = Integer.MAX_VALUE;
    int JXf = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    int f17254pc = Integer.MIN_VALUE;
    List<Integer> bzE = new ArrayList();

    public int ZAy() {
        return this.qQ;
    }

    public int ed() {
        return this.CjQ - this.JEb;
    }

    public void ZAy(View view, int i7, int i9, int i10, int i11) {
        ed edVar = (ed) view.getLayoutParams();
        this.ZAy = Math.min(this.ZAy, (view.getLeft() - edVar.TH()) - i7);
        this.ed = Math.min(this.ed, (view.getTop() - edVar.bzE()) - i9);
        this.JXf = Math.max(this.JXf, edVar.GEA() + view.getRight() + i10);
        this.f17254pc = Math.max(this.f17254pc, edVar.NJ() + view.getBottom() + i11);
    }
}
