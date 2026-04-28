package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.internal.consent_sdk.a;
import com.kuaishou.security.kste.logic.util.RomUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class HFI extends ys {
    private static String VN = "";
    private Runnable ZAy;
    protected com.bytedance.sdk.component.adexpress.dynamic.JXf.JEb blP;
    private Runnable ed;
    private volatile boolean nZD;

    public static class JXf implements com.bytedance.sdk.component.ys.CjQ {
        private final WeakReference<Context> ZAy;
        private final int ed;

        public JXf(Context context, int i7) {
            this.ZAy = new WeakReference<>(context);
            this.ed = i7;
        }

        @Override // com.bytedance.sdk.component.ys.CjQ
        public Bitmap ZAy(Bitmap bitmap) {
            Context context = this.ZAy.get();
            if (context != null) {
                return com.bytedance.sdk.component.adexpress.pc.ZAy.ZAy(context, bitmap, this.ed);
            }
            return null;
        }
    }

    public static class ZAy implements com.bytedance.sdk.component.ys.NJ {
        private final com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ JXf;
        private final WeakReference<View> ZAy;
        private final WeakReference<DynamicRootView> ed;

        public ZAy(View view, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ) {
            this.ZAy = new WeakReference<>(view);
            this.ed = new WeakReference<>(dynamicRootView);
            this.JXf = cjQ;
        }

        @Override // com.bytedance.sdk.component.ys.NJ
        public void ZAy(int i7, String str, Throwable th) {
        }

        @Override // com.bytedance.sdk.component.ys.NJ
        public void ZAy(com.bytedance.sdk.component.ys.par parVar) {
            Drawable bitmapDrawable;
            View view = this.ZAy.get();
            Object objEd = parVar.ed();
            if (objEd instanceof Bitmap) {
                bitmapDrawable = new BitmapDrawable((Bitmap) objEd);
            } else if (objEd instanceof Drawable) {
                if (Build.VERSION.SDK_INT >= 28) {
                    Drawable drawable = (Drawable) objEd;
                    if (a.s(drawable)) {
                        a.g(drawable).start();
                    }
                }
                bitmapDrawable = (Drawable) objEd;
            } else {
                bitmapDrawable = null;
            }
            if (!com.bytedance.sdk.component.adexpress.pc.ed()) {
                DynamicRootView dynamicRootView = this.ed.get();
                if (dynamicRootView == null) {
                    return;
                }
                if ("open_ad".equals(dynamicRootView.getRenderRequest().pc()) || "splash_ad".equals(dynamicRootView.getRenderRequest().pc())) {
                    view.setBackground(bitmapDrawable);
                    return;
                } else {
                    view.setBackground(bitmapDrawable);
                    return;
                }
            }
            if (view == null) {
                return;
            }
            view.setBackground(bitmapDrawable);
            com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ = this.JXf;
            if (cjQ == null || cjQ.cMH() == null || 6 != this.JXf.cMH().ZAy() || view.getBackground() == null) {
                return;
            }
            view.getBackground().setAutoMirrored(true);
        }
    }

    public static class ed implements com.bytedance.sdk.component.ys.NJ {
        private final WeakReference<View> ZAy;
        private final WeakReference<ys> ed;

        public ed(View view, ys ysVar) {
            this.ZAy = new WeakReference<>(view);
            this.ed = new WeakReference<>(ysVar);
        }

        @Override // com.bytedance.sdk.component.ys.NJ
        public void ZAy(int i7, String str, Throwable th) {
        }

        @Override // com.bytedance.sdk.component.ys.NJ
        public void ZAy(com.bytedance.sdk.component.ys.par parVar) {
            Object objEd;
            ys ysVar;
            View view = this.ZAy.get();
            if (view == null || (objEd = parVar.ed()) == null || parVar.JXf() == null || (ysVar = this.ed.get()) == null || !(objEd instanceof Bitmap)) {
                return;
            }
            view.setBackground(ysVar.ZAy((Bitmap) objEd));
        }
    }

    public HFI(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ) {
        super(context, dynamicRootView, cjQ);
        this.nZD = true;
        setTag(Integer.valueOf(getClickArea()));
        String strEd = cjQ.cMH().ed();
        if ("logo-union".equals(strEd)) {
            dynamicRootView.setLogoUnionHeight(this.CjQ - ((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(context, this.QgL.ZAy() + this.QgL.ed())));
        } else if ("scoreCountWithIcon".equals(strEd)) {
            dynamicRootView.setScoreCountWithIcon(this.CjQ - ((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(context, this.QgL.ZAy() + this.QgL.ed())));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Drawable JXf(String str) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            ArrayList arrayList = new ArrayList();
            String string = "";
            for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                if (jSONArray.getString(i7).startsWith("#")) {
                    arrayList.add(jSONArray.getString(i7));
                } else if (jSONArray.getString(i7).endsWith("deg")) {
                    string = jSONArray.getString(i7);
                }
            }
            if (arrayList.size() <= 0) {
                return null;
            }
            int[] iArr = new int[arrayList.size()];
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                iArr[i9] = com.bytedance.sdk.component.adexpress.dynamic.pc.qQ.ZAy(((String) arrayList.get(i9)).substring(0, 7));
            }
            GradientDrawable gradientDrawableZAy = ZAy(ZAy(string), iArr);
            gradientDrawableZAy.setShape(0);
            gradientDrawableZAy.setCornerRadius(com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.par, this.QgL.GEA()));
            return gradientDrawableZAy;
        } catch (Throwable unused) {
            return null;
        }
    }

    private String ed(String str) {
        try {
            Map<String, String> mapPar = this.bzE.getRenderRequest().par();
            if (mapPar != null && mapPar.size() > 0) {
                return mapPar.get(str);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private static String getBuildModel() {
        try {
            VN = com.bytedance.sdk.component.utils.zJF.ZAy();
        } catch (Throwable unused) {
            VN = Build.MODEL;
        }
        if (TextUtils.isEmpty(VN)) {
            VN = Build.MODEL;
        }
        return VN;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.uBq
    public boolean JEb() {
        int iGEA;
        int iNJ;
        Drawable backgroundDrawable;
        DynamicRootView dynamicRootView;
        JSONObject jSONObjectOptJSONObject;
        final View view = this.GEA;
        if (view == null) {
            view = this;
        }
        setContentDescription(this.TH.ZAy(this.QgL.uH()));
        String strTGa = this.QgL.TGa();
        String strYcf = null;
        String strZAy = (TextUtils.isEmpty(strTGa) || (dynamicRootView = this.bzE) == null || dynamicRootView.getRenderRequest() == null || this.bzE.getRenderRequest().JXf() == null || (jSONObjectOptJSONObject = this.bzE.getRenderRequest().JXf().optJSONObject("creative")) == null) ? null : ZAy(jSONObjectOptJSONObject.opt(strTGa));
        if (TextUtils.isEmpty(strZAy)) {
            strZAy = this.QgL.nZD();
        }
        com.bytedance.sdk.component.adexpress.ZAy.ZAy.JXf JXf2 = com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().JXf();
        if (JXf2 != null) {
            iGEA = JXf2.GEA();
            iNJ = JXf2.NJ();
        } else {
            iGEA = 0;
            iNJ = 0;
        }
        if (this.QgL.VN()) {
            int iBlP = this.QgL.blP();
            String str = this.QgL.ed;
            com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().ys().ZAy(str).ZAy(this.qQ).ed(this.CjQ).pc(iGEA).ys(iNJ).ZAy(ed(str)).JXf(2).ZAy(new JXf(this.par, iBlP)).ZAy(new ed(view, this));
        } else if (!TextUtils.isEmpty(strZAy)) {
            if (!strZAy.startsWith("http:") && !strZAy.startsWith("https:")) {
                DynamicRootView dynamicRootView2 = this.bzE;
                if (dynamicRootView2 != null && dynamicRootView2.getRenderRequest() != null) {
                    strYcf = this.bzE.getRenderRequest().ycf();
                }
                strZAy = com.bytedance.sdk.component.adexpress.dynamic.ys.JEb.ed(strZAy, strYcf);
            }
            com.bytedance.sdk.component.ys.cMH cmhJXf = com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().ys().ZAy(strZAy).ZAy(this.qQ).ed(this.CjQ).pc(iGEA).ys(iNJ).ZAy(ed(strZAy)).JXf(1);
            ZAy(cmhJXf);
            cmhJXf.ZAy(new ZAy(view, this.bzE, this.TH));
        }
        if (getBackground() == null && (backgroundDrawable = getBackgroundDrawable()) != null) {
            view.setBackground(backgroundDrawable);
        }
        if (this.QgL.lU() > 0.0d) {
            postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.HFI.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (HFI.this.QgL.SEt() > 0) {
                            HFI hfi = HFI.this;
                            Drawable drawableJXf = hfi.JXf(hfi.bzE.getBgMaterialCenterCalcColor().get(Integer.valueOf(HFI.this.QgL.SEt())));
                            if (drawableJXf == null) {
                                HFI hfi2 = HFI.this;
                                drawableJXf = hfi2.ZAy(true, hfi2.bzE.getBgMaterialCenterCalcColor().get(Integer.valueOf(HFI.this.QgL.SEt())));
                            }
                            if (drawableJXf != null) {
                                view.setBackground(drawableJXf);
                                return;
                            }
                            View view2 = view;
                            HFI hfi3 = HFI.this;
                            view2.setBackground(hfi3.ZAy(true, hfi3.bzE.getBgColor()));
                        }
                    } catch (Exception unused) {
                    }
                }
            }, (long) (this.QgL.lU() * 1000.0d));
        }
        View view2 = this.GEA;
        if (view2 != null) {
            view2.setPadding((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.par, this.QgL.JXf()), (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.par, this.QgL.ed()), (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.par, this.QgL.pc()), (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.par, this.QgL.ZAy()));
        }
        if (this.NJ || this.QgL.bzE() > 0.0d) {
            setShouldInvisible(true);
            view.setVisibility(4);
            setVisibility(4);
        }
        return true;
    }

    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(this.qQ, this.CjQ);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        View view = this.GEA;
        View view2 = view;
        if (view == null) {
            view2 = this;
        }
        double dVN = this.TH.cMH().ys().VN();
        if (dVN < 90.0d && dVN > 0.0d) {
            com.bytedance.sdk.component.utils.JEb.ed().postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.HFI.2
                @Override // java.lang.Runnable
                public void run() {
                    HFI.this.setVisibility(8);
                }
            }, (long) (dVN * 1000.0d));
        }
        ZAy(this.TH.cMH().ys().blP(), view2);
        if (!TextUtils.isEmpty(this.QgL.bE())) {
            ZAy();
        }
        super.onAttachedToWindow();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            removeCallbacks(this.ZAy);
            removeCallbacks(this.ed);
        } catch (Exception unused) {
        }
    }

    private String ZAy(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof JSONArray) {
            return ZAy(((JSONArray) obj).opt(0));
        }
        if (obj instanceof JSONObject) {
            return ZAy((Object) ((JSONObject) obj).optString("url"));
        }
        return null;
    }

    private static void ZAy(com.bytedance.sdk.component.ys.cMH cmh) {
        if (RomUtils.ROM_SMARTISAN.equals(Build.BRAND) && "SM901".equals(getBuildModel())) {
            cmh.ZAy(Bitmap.Config.ARGB_8888);
        }
    }

    private void ZAy(double d9, final View view) {
        if (d9 > 0.0d) {
            com.bytedance.sdk.component.utils.JEb.ed().postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.HFI.3
                @Override // java.lang.Runnable
                public void run() {
                    if (HFI.this.TH.cMH().ys().tnr() != null) {
                        return;
                    }
                    view.setVisibility(0);
                    HFI.this.setVisibility(0);
                }
            }, (long) (d9 * 1000.0d));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(ViewGroup viewGroup) {
        if (viewGroup == null || viewGroup.getChildCount() <= 0) {
            return;
        }
        for (int i7 = 0; i7 < viewGroup.getChildCount(); i7++) {
            if (viewGroup.getChildAt(i7) instanceof com.bytedance.sdk.component.adexpress.dynamic.JXf.JEb) {
                viewGroup.removeViewAt(i7);
            }
        }
    }

    private void ZAy() {
        if (this.nZD) {
            int iRW = this.QgL.RW();
            int iUk = this.QgL.uk();
            Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.HFI.4
                @Override // java.lang.Runnable
                public void run() {
                    DynamicRootView dynamicRootView = HFI.this.bzE;
                    if (dynamicRootView == null || dynamicRootView.getRenderRequest() == null) {
                        HFI hfi = HFI.this;
                        HFI hfi2 = HFI.this;
                        hfi.blP = new com.bytedance.sdk.component.adexpress.dynamic.JXf.JEb(hfi2.par, hfi2, hfi2.QgL);
                    } else {
                        com.bytedance.sdk.component.adexpress.ed.TH renderRequest = HFI.this.bzE.getRenderRequest();
                        com.bytedance.sdk.component.adexpress.dynamic.pc.cMH cmh = new com.bytedance.sdk.component.adexpress.dynamic.pc.cMH();
                        cmh.ZAy(renderRequest.GEA());
                        cmh.ed(renderRequest.NJ());
                        cmh.JXf(renderRequest.uLe());
                        cmh.ZAy(renderRequest.YF());
                        cmh.ed(renderRequest.blP());
                        cmh.JXf(renderRequest.VN());
                        cmh.pc(renderRequest.nZD());
                        cmh.ys(renderRequest.lw());
                        HFI hfi3 = HFI.this;
                        HFI hfi4 = HFI.this;
                        hfi3.blP = new com.bytedance.sdk.component.adexpress.dynamic.JXf.JEb(hfi4.par, hfi4, hfi4.QgL, cmh, renderRequest);
                    }
                    HFI hfi5 = HFI.this;
                    hfi5.ed(hfi5.blP);
                    if (HFI.this.getParent() instanceof ViewGroup) {
                        ((ViewGroup) HFI.this.getParent()).setClipChildren(false);
                    }
                    HFI.this.setClipChildren(false);
                    HFI.this.blP.setTag(2);
                    HFI hfi6 = HFI.this;
                    hfi6.ZAy((ViewGroup) hfi6);
                    HFI hfi7 = HFI.this;
                    hfi7.addView(hfi7.blP, new FrameLayout.LayoutParams(-1, -1));
                    HFI.this.blP.JXf();
                }
            };
            this.ZAy = runnable;
            postDelayed(runnable, ((long) iRW) * 1000);
            if (this.QgL.Dh() || iUk >= Integer.MAX_VALUE || iRW >= iUk) {
                return;
            }
            Runnable runnable2 = new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.HFI.5
                @Override // java.lang.Runnable
                public void run() {
                    HFI hfi = HFI.this;
                    if (hfi.blP != null) {
                        hfi.nZD = false;
                        HFI.this.blP.pc();
                        HFI.this.blP.setVisibility(4);
                        HFI hfi2 = HFI.this;
                        hfi2.removeView(hfi2.blP);
                    }
                }
            };
            this.ed = runnable2;
            postDelayed(runnable2, ((long) iUk) * 1000);
        }
    }
}
