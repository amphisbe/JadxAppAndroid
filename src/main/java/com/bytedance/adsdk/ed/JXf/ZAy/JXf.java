package com.bytedance.adsdk.ed.JXf.ZAy;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class JXf extends bzE<com.bytedance.adsdk.ed.JXf.ed.pc, com.bytedance.adsdk.ed.JXf.ed.pc> {
    public JXf(List<com.bytedance.adsdk.ed.qQ.ZAy<com.bytedance.adsdk.ed.JXf.ed.pc>> list) {
        super(ZAy(list));
    }

    private static List<com.bytedance.adsdk.ed.qQ.ZAy<com.bytedance.adsdk.ed.JXf.ed.pc>> ZAy(List<com.bytedance.adsdk.ed.qQ.ZAy<com.bytedance.adsdk.ed.JXf.ed.pc>> list) {
        for (int i7 = 0; i7 < list.size(); i7++) {
            list.set(i7, ZAy(list.get(i7)));
        }
        return list;
    }

    @Override // com.bytedance.adsdk.ed.JXf.ZAy.bzE, com.bytedance.adsdk.ed.JXf.ZAy.TH
    public /* bridge */ /* synthetic */ List JXf() {
        return super.JXf();
    }

    @Override // com.bytedance.adsdk.ed.JXf.ZAy.bzE, com.bytedance.adsdk.ed.JXf.ZAy.TH
    public /* bridge */ /* synthetic */ boolean ed() {
        return super.ed();
    }

    @Override // com.bytedance.adsdk.ed.JXf.ZAy.bzE
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    private static com.bytedance.adsdk.ed.qQ.ZAy<com.bytedance.adsdk.ed.JXf.ed.pc> ZAy(com.bytedance.adsdk.ed.qQ.ZAy<com.bytedance.adsdk.ed.JXf.ed.pc> zAy) {
        com.bytedance.adsdk.ed.JXf.ed.pc pcVar = zAy.ZAy;
        com.bytedance.adsdk.ed.JXf.ed.pc pcVar2 = zAy.ed;
        if (pcVar == null || pcVar2 == null || pcVar.ZAy().length == pcVar2.ZAy().length) {
            return zAy;
        }
        float[] fArrZAy = ZAy(pcVar.ZAy(), pcVar2.ZAy());
        return zAy.ZAy(pcVar.ZAy(fArrZAy), pcVar2.ZAy(fArrZAy));
    }

    public static float[] ZAy(float[] fArr, float[] fArr2) {
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
        System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
        Arrays.sort(fArr3);
        float f5 = Float.NaN;
        int i7 = 0;
        for (int i9 = 0; i9 < length; i9++) {
            float f10 = fArr3[i9];
            if (f10 != f5) {
                fArr3[i7] = f10;
                i7++;
                f5 = fArr3[i9];
            }
        }
        return Arrays.copyOfRange(fArr3, 0, i7);
    }

    @Override // com.bytedance.adsdk.ed.JXf.ZAy.TH
    public com.bytedance.adsdk.ed.ZAy.ed.ZAy<com.bytedance.adsdk.ed.JXf.ed.pc, com.bytedance.adsdk.ed.JXf.ed.pc> ZAy() {
        return new com.bytedance.adsdk.ed.ZAy.ed.ys(this.ZAy);
    }
}
