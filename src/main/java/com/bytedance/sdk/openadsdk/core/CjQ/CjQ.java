package com.bytedance.sdk.openadsdk.core.CjQ;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.ed.JXf;
import com.bytedance.sdk.openadsdk.core.model.QgL;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CjQ extends com.bytedance.sdk.openadsdk.core.ed.ZAy {
    public CjQ(Context context, com.bytedance.sdk.openadsdk.core.model.hjQ hjq, String str, int i7) {
        super(context, hjq, str, i7);
    }

    @Override // com.bytedance.sdk.openadsdk.core.ed.ed
    public com.bytedance.sdk.openadsdk.core.model.QgL ZAy(float f5, float f10, float f11, float f12, SparseArray<JXf.ZAy> sparseArray, long j, long j9, View view, View view2, String str, float f13, int i7, float f14, int i9, JSONObject jSONObject, JSONObject jSONObject2) {
        float fEd;
        float fEd2;
        float fEd3;
        float fEd4;
        int i10;
        int i11;
        int i12;
        long j10;
        long j11;
        char c5;
        int iEd;
        int iEd2;
        int[] iArrZAy = DZJ.ZAy(view);
        int i13 = 0;
        if (iArrZAy == null || iArrZAy.length != 2) {
            fEd = f5;
            fEd2 = f10;
            fEd3 = f11;
            fEd4 = f12;
            i10 = 0;
            i11 = 0;
        } else {
            i10 = iArrZAy[0];
            i11 = iArrZAy[1];
            if (this.VN == 0) {
                fEd4 = (DZJ.ed(this.f18528pc, f12) + i11) - 0.5f;
                fEd3 = (DZJ.ed(this.f18528pc, f11) + i10) - 0.5f;
                fEd = (DZJ.ed(this.f18528pc, f5) + i10) - 0.5f;
                fEd2 = (DZJ.ed(this.f18528pc, f10) + i11) - 0.5f;
            } else {
                fEd = f5;
                fEd2 = f10;
                fEd3 = f11;
                fEd4 = f12;
            }
        }
        int[] iArrZAy2 = new int[2];
        int[] iArrJXf = new int[2];
        com.bytedance.sdk.openadsdk.core.model.NJ nj = this.ys;
        if (nj != null) {
            j10 = nj.ys;
            j11 = nj.HFI;
            if (this.VN == 0) {
                iArrZAy2[0] = DZJ.ed(this.f18528pc, nj.qQ) + i10;
                iArrZAy2[1] = DZJ.ed(this.f18528pc, this.ys.CjQ) + i11;
                iEd = DZJ.ed(this.f18528pc, this.ys.JEb);
                iEd2 = DZJ.ed(this.f18528pc, this.ys.cMH);
                c5 = 0;
                i12 = 1;
            } else {
                c5 = 0;
                iArrZAy2[0] = nj.qQ;
                i12 = 1;
                iArrZAy2[1] = nj.CjQ;
                iEd = nj.JEb;
                iEd2 = nj.cMH;
            }
            iArrJXf[c5] = iEd;
            iArrJXf[i12] = iEd2;
            if (iEd == 0 && iEd2 == 0 && view2 != null) {
                iArrZAy2 = DZJ.ZAy(view2);
                iArrJXf = DZJ.JXf(view2);
            }
            i13 = 0;
        } else {
            i12 = 1;
            j10 = j;
            j11 = j9;
        }
        this.VN = i13;
        return new QgL.ZAy().HFI(fEd).ys(fEd2).pc(fEd3).JXf(fEd4).ed(j10).ZAy(j11).ed(iArrZAy).ZAy(iArrZAy2).JXf(DZJ.JXf(view)).pc(iArrJXf).pc(this.uH).ys(this.Ztl).HFI(this.lU).ed(com.bytedance.sdk.openadsdk.core.JEb.ed().ZAy() ? i12 : 2).ZAy(sparseArray).ZAy(str).ZAy(f13).JXf(i7).ed(f14).ZAy(i9).ZAy(jSONObject).ed(jSONObject2).ZAy();
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.model.NJ nj) {
        this.ys = nj;
    }
}
