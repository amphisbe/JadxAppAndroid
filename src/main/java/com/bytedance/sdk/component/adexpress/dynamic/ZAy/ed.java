package com.bytedance.sdk.component.adexpress.dynamic.ZAy;

import android.content.Context;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.GEA;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.HFI;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.JEb;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.JXf;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.NJ;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QgL;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.RMZ;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.VN;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Vgq;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.YF;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Ztl;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bzE;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cMH;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.gp;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.hjQ;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.lU;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.lw;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ms;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.nZD;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.par;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.qQ;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.uH;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.uLe;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ycf;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.zJF;
import com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ;
import com.bytedance.sdk.component.adexpress.ed.TH;
import com.bytedance.sdk.component.adexpress.pc;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    public static ys ZAy(Context context, DynamicRootView dynamicRootView, CjQ cjQ) {
        TH renderRequest;
        if (context == null || dynamicRootView == null || cjQ == null || cjQ.cMH() == null) {
            return null;
        }
        switch (cjQ.cMH().ZAy()) {
            case -1:
                return new RMZ(context, dynamicRootView, cjQ);
            case 0:
                return new zJF(context, dynamicRootView, cjQ);
            case 1:
                return new par(context, dynamicRootView, cjQ);
            case 2:
                return new qQ(context, dynamicRootView, cjQ);
            case 3:
                return new JEb(context, dynamicRootView, cjQ);
            case 4:
                return new com.bytedance.sdk.component.adexpress.dynamic.dynamicview.TH(context, dynamicRootView, cjQ);
            case 5:
                return new bzE(context, dynamicRootView, cjQ);
            case 6:
            case 9:
            case 17:
                return new HFI(context, dynamicRootView, cjQ);
            case 7:
                return new ms(context, dynamicRootView, cjQ);
            case 8:
                return new YF(context, dynamicRootView, cjQ);
            case 10:
                return new NJ(context, dynamicRootView, cjQ);
            case 11:
                return new ycf(context, dynamicRootView, cjQ);
            case 12:
                return new cMH(context, dynamicRootView, cjQ);
            case 13:
                return new Vgq(context, dynamicRootView, cjQ);
            case 14:
                return new uH(context, dynamicRootView, cjQ);
            case 15:
                return pc.ed() ? new Ztl(context, dynamicRootView, cjQ) : new lU(context, dynamicRootView, cjQ);
            case 16:
                return new par(context, dynamicRootView, cjQ);
            case 18:
                return new hjQ(context, dynamicRootView, cjQ);
            case 19:
                return new lw(context, dynamicRootView, cjQ);
            case 20:
                return new VN(context, dynamicRootView, cjQ);
            case 21:
                return new nZD(context, dynamicRootView, cjQ);
            case 22:
                return new com.bytedance.sdk.component.adexpress.dynamic.dynamicview.CjQ(context, dynamicRootView, cjQ);
            case 23:
                return new uLe(context, dynamicRootView, cjQ);
            case 24:
                return new com.bytedance.sdk.component.adexpress.dynamic.dynamicview.pc(context, dynamicRootView, cjQ);
            case 25:
                return new QgL(context, dynamicRootView, cjQ);
            case 26:
                return "vertical".equals(cjQ.cMH().ys().pNG()) ? new gp(context, dynamicRootView, cjQ) : new JXf(context, dynamicRootView, cjQ);
            case 27:
                return new lU(context, dynamicRootView, cjQ);
            case 28:
                if (!pc.ed() || (renderRequest = dynamicRootView.getRenderRequest()) == null) {
                    return null;
                }
                return new GEA(context, dynamicRootView, cjQ, renderRequest.ycf());
            default:
                return null;
        }
    }
}
