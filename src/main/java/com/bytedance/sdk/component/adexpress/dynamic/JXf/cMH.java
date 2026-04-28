package com.bytedance.sdk.component.adexpress.dynamic.JXf;

import android.content.Context;
import android.text.TextUtils;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public class cMH {
    public static qQ ZAy(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys ysVar, com.bytedance.sdk.component.adexpress.dynamic.pc.qQ qQVar, com.bytedance.sdk.component.adexpress.dynamic.pc.cMH cmh, com.bytedance.sdk.component.adexpress.ed.TH th) {
        String strBE;
        String strYcf;
        qQ blp;
        if (context == null || ysVar == null || qQVar == null) {
            return null;
        }
        strBE = qQVar.bE();
        strYcf = th.ycf();
        strBE.getClass();
        switch (strBE) {
            case "0":
                return new ys(context, ysVar, qQVar);
            case "1":
                return new JXf(context, ysVar, qQVar);
            case "2":
                return new ed(context, ysVar, qQVar);
            case "5":
                return qQVar.XC() == 1 ? new uLe(context, ysVar, qQVar, qQVar.mtK()) : new NJ(context, ysVar, qQVar);
            case "6":
            case "11":
                return new bzE(context, ysVar, qQVar);
            case "7":
            case "14":
                return new QgL(context, ysVar, qQVar);
            case "8":
                return new TH(context, ysVar, qQVar);
            case "9":
            case "16":
                return new GEA(context, ysVar, qQVar, strBE, cmh.ZAy(), cmh.ed(), cmh.pc(), cmh.qQ());
            case "10":
                return new pc(context, ysVar, qQVar);
            case "12":
                return new NJ(context, ysVar, qQVar);
            case "13":
                return new uLe(context, ysVar, qQVar);
            case "17":
            case "18":
                blp = new blP(context, ysVar, qQVar, strBE, cmh);
                break;
            case "20":
                if (!com.bytedance.sdk.component.adexpress.pc.ed()) {
                    blp = new par(context, ysVar, qQVar, TextUtils.isEmpty(strYcf) ? null : AbstractC3879d.m(strYcf, "brush_mask.json"), "20");
                    break;
                } else {
                    blp = new par(context, ysVar, qQVar, AbstractC3879d.m(strYcf, "static/lotties/glass-swipe/glass-swipe.json"), "20");
                    break;
                }
                break;
            case "22":
                if (!com.bytedance.sdk.component.adexpress.pc.ed()) {
                    return new YF(context, ysVar, qQVar);
                }
                blp = new par(context, ysVar, qQVar, AbstractC3879d.m(strYcf, "static/lotties/202327swiper-up-star/index.json"), "22");
                break;
                break;
            case "23":
                if (!com.bytedance.sdk.component.adexpress.pc.ed()) {
                    return null;
                }
                blp = new par(context, ysVar, qQVar, AbstractC3879d.m(strYcf, "static/lotties/202327swiper-up-star/click.json"), "23");
                break;
                break;
            case "24":
                if (!com.bytedance.sdk.component.adexpress.pc.ed()) {
                    blp = new par(context, ysVar, qQVar, TextUtils.isEmpty(strYcf) ? null : AbstractC3879d.m(strYcf, "swiper_up_star.json"), "24");
                    break;
                } else {
                    return new ZAy(context, ysVar, qQVar);
                }
                break;
            case "25":
                if (!com.bytedance.sdk.component.adexpress.pc.ed()) {
                    return null;
                }
                blp = new par(context, ysVar, qQVar, AbstractC3879d.m(strYcf, "static/lotties/gesture-slide.json"), "25");
                break;
                break;
            case "29":
                return new HFI(context, ysVar, qQVar, cmh.ZAy(), cmh.ed(), cmh.pc(), cmh.qQ());
            default:
                return null;
        }
        return blp;
    }
}
