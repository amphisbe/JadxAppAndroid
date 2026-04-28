package com.bytedance.adsdk.ed.JXf.ed;

import java.util.Arrays;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public class pc {
    private final float[] ZAy;
    private final int[] ed;

    public pc(float[] fArr, int[] iArr) {
        this.ZAy = fArr;
        this.ed = iArr;
    }

    public int JXf() {
        return this.ed.length;
    }

    public float[] ZAy() {
        return this.ZAy;
    }

    public int[] ed() {
        return this.ed;
    }

    public void ZAy(pc pcVar, pc pcVar2, float f5) {
        if (pcVar.ed.length != pcVar2.ed.length) {
            StringBuilder sb2 = new StringBuilder("Cannot interpolate between gradients. Lengths vary (");
            sb2.append(pcVar.ed.length);
            sb2.append(" vs ");
            throw new IllegalArgumentException(AbstractC3879d.p(sb2, pcVar2.ed.length, ")"));
        }
        for (int i7 = 0; i7 < pcVar.ed.length; i7++) {
            this.ZAy[i7] = com.bytedance.adsdk.ed.HFI.ys.ZAy(pcVar.ZAy[i7], pcVar2.ZAy[i7], f5);
            this.ed[i7] = com.bytedance.adsdk.ed.HFI.ed.ZAy(f5, pcVar.ed[i7], pcVar2.ed[i7]);
        }
    }

    public pc ZAy(float[] fArr) {
        int[] iArr = new int[fArr.length];
        for (int i7 = 0; i7 < fArr.length; i7++) {
            iArr[i7] = ZAy(fArr[i7]);
        }
        return new pc(fArr, iArr);
    }

    private int ZAy(float f5) {
        int iBinarySearch = Arrays.binarySearch(this.ZAy, f5);
        if (iBinarySearch >= 0) {
            return this.ed[iBinarySearch];
        }
        int i7 = -(iBinarySearch + 1);
        if (i7 == 0) {
            return this.ed[0];
        }
        int[] iArr = this.ed;
        if (i7 == iArr.length - 1) {
            return iArr[iArr.length - 1];
        }
        float[] fArr = this.ZAy;
        int i9 = i7 - 1;
        float f10 = fArr[i9];
        return com.bytedance.adsdk.ed.HFI.ed.ZAy((f5 - f10) / (fArr[i7] - f10), iArr[i9], iArr[i7]);
    }
}
