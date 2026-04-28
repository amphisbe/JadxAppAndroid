package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import R1.j;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.gms.internal.consent_sdk.a;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class par extends HFI {
    private String ZAy;

    public static class ZAy implements com.bytedance.sdk.component.ys.CjQ {
        private final WeakReference<Context> ZAy;

        public ZAy(Context context) {
            this.ZAy = new WeakReference<>(context);
        }

        @Override // com.bytedance.sdk.component.ys.CjQ
        public Bitmap ZAy(Bitmap bitmap) {
            Context context = this.ZAy.get();
            if (context != null) {
                return com.bytedance.sdk.component.adexpress.pc.ZAy.ZAy(context, bitmap, 25);
            }
            return null;
        }
    }

    public static class ed implements com.bytedance.sdk.component.ys.NJ {
        private WeakReference<View> ZAy;
        private Resources ed;

        public ed(View view, Resources resources) {
            this.ZAy = new WeakReference<>(view);
            this.ed = resources;
        }

        @Override // com.bytedance.sdk.component.ys.NJ
        public void ZAy(int i7, String str, Throwable th) {
        }

        @Override // com.bytedance.sdk.component.ys.NJ
        public void ZAy(com.bytedance.sdk.component.ys.par parVar) {
            Object objEd;
            View view = this.ZAy.get();
            if (view == null || (objEd = parVar.ed()) == null || parVar.JXf() == null) {
                return;
            }
            if (objEd instanceof Bitmap) {
                view.setBackground(new BitmapDrawable(this.ed, (Bitmap) objEd));
            } else if (objEd instanceof Drawable) {
                if (Build.VERSION.SDK_INT >= 28 && j.x(objEd)) {
                    j.h(objEd).start();
                }
                view.setBackground((Drawable) objEd);
            }
        }
    }

    public par(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ) {
        super(context, dynamicRootView, cjQ);
        if (!TextUtils.isEmpty(this.QgL.th()) && cjQ.blP()) {
            com.bytedance.sdk.component.adexpress.HFI.cMH cmh = new com.bytedance.sdk.component.adexpress.HFI.cMH(context);
            cmh.setAnimationsLoop(this.QgL.ju());
            cmh.setImageLottieTosPath(this.QgL.th());
            cmh.setLottieAppNameMaxLength(this.QgL.Gse());
            cmh.setLottieAdTitleMaxLength(this.QgL.aM());
            cmh.setLottieAdDescMaxLength(this.QgL.jPh());
            cmh.setData(cjQ.VN());
            this.GEA = cmh;
        } else if (this.QgL.GEA() > 0.0f) {
            com.bytedance.sdk.component.adexpress.HFI.zJF zjf = new com.bytedance.sdk.component.adexpress.HFI.zJF(context);
            this.GEA = zjf;
            zjf.setXRound((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(context, this.QgL.GEA()));
            ((com.bytedance.sdk.component.adexpress.HFI.zJF) this.GEA).setYRound((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(context, this.QgL.GEA()));
        } else if (!CjQ() && "arrowButton".equals(cjQ.cMH().ed())) {
            com.bytedance.sdk.component.adexpress.dynamic.animation.view.ed edVar = new com.bytedance.sdk.component.adexpress.dynamic.animation.view.ed(context);
            edVar.setBrickNativeValue(this.QgL);
            this.GEA = edVar;
        } else if (com.bytedance.sdk.component.adexpress.pc.JEb.ed(this.QgL.par())) {
            this.GEA = new com.bytedance.sdk.component.adexpress.HFI.TH(context);
        } else {
            this.GEA = new ImageView(context);
        }
        this.ZAy = getImageKey();
        this.GEA.setTag(Integer.valueOf(getClickArea()));
        if ("arrowButton".equals(cjQ.cMH().ed())) {
            if (this.QgL.ed() > 0 || this.QgL.ZAy() > 0) {
                int iMin = Math.min(this.qQ, this.CjQ);
                this.qQ = iMin;
                this.CjQ = Math.min(iMin, this.CjQ);
                this.JEb = (int) (com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(context, (this.QgL.ZAy() / 2) + this.QgL.ed() + 0.5f) + this.JEb);
            } else {
                int iMax = Math.max(this.qQ, this.CjQ);
                this.qQ = iMax;
                this.CjQ = Math.max(iMax, this.CjQ);
            }
            this.QgL.ZAy(this.qQ / 2);
        }
        addView(this.GEA, new FrameLayout.LayoutParams(this.qQ, this.CjQ));
    }

    private boolean ZAy() {
        String strQgL = this.QgL.QgL();
        if (this.QgL.VN()) {
            return true;
        }
        if (TextUtils.isEmpty(strQgL)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(strQgL);
            return Math.abs((((float) this.qQ) / (((float) this.CjQ) * 1.0f)) - (((float) jSONObject.optInt("width")) / (((float) jSONObject.optInt("height")) * 1.0f))) > 0.01f;
        } catch (JSONException unused) {
            return false;
        }
    }

    private String getImageKey() {
        Map<String, String> mapPar = this.bzE.getRenderRequest().par();
        if (mapPar == null || mapPar.size() <= 0) {
            return null;
        }
        return mapPar.get(this.QgL.par());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.HFI, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.uBq
    public boolean JEb() {
        int iNJ;
        super.JEb();
        if (!TextUtils.isEmpty(this.QgL.th())) {
            ((ImageView) this.GEA).setScaleType(ImageView.ScaleType.CENTER_CROP);
            return true;
        }
        int iGEA = 0;
        if ("arrowButton".equals(this.TH.cMH().ed())) {
            ((ImageView) this.GEA).setImageResource(com.bytedance.sdk.component.utils.hjQ.pc(this.par, "tt_white_righterbackicon_titlebar"));
            if (((ImageView) this.GEA).getDrawable() != null) {
                ((ImageView) this.GEA).getDrawable().setAutoMirrored(true);
            }
            this.GEA.setPadding(0, 0, 0, 0);
            ((ImageView) this.GEA).setScaleType(ImageView.ScaleType.FIT_XY);
            return true;
        }
        this.GEA.setBackgroundColor(this.QgL.Ztl());
        String strJXf = this.TH.cMH().JXf();
        if ("user".equals(strJXf)) {
            ((ImageView) this.GEA).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            ((ImageView) this.GEA).setColorFilter(this.QgL.qQ());
            ((ImageView) this.GEA).setImageDrawable(com.bytedance.sdk.component.utils.hjQ.JXf(getContext(), "tt_user"));
            ImageView imageView = (ImageView) this.GEA;
            int i7 = this.qQ;
            imageView.setPadding(i7 / 10, this.CjQ / 5, i7 / 10, 0);
        } else if (strJXf != null && strJXf.startsWith("@")) {
            try {
                ((ImageView) this.GEA).setImageResource(Integer.parseInt(strJXf.substring(1)));
            } catch (Exception unused) {
            }
        }
        com.bytedance.sdk.component.ys.GEA geaYs = com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().ys();
        String strPar = this.QgL.par();
        if (!TextUtils.isEmpty(strPar) && !strPar.startsWith("http:") && !strPar.startsWith("https:")) {
            DynamicRootView dynamicRootView = this.bzE;
            strPar = com.bytedance.sdk.component.adexpress.dynamic.ys.JEb.ed(strPar, (dynamicRootView == null || dynamicRootView.getRenderRequest() == null) ? null : this.bzE.getRenderRequest().ycf());
        }
        com.bytedance.sdk.component.adexpress.ZAy.ZAy.JXf JXf = com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().JXf();
        if (JXf != null) {
            iGEA = JXf.GEA();
            iNJ = JXf.NJ();
        } else {
            iNJ = 0;
        }
        com.bytedance.sdk.component.ys.cMH cmhYs = geaYs.ZAy(strPar).ZAy(this.ZAy).ZAy(this.qQ).ed(this.CjQ).pc(iGEA).ys(iNJ);
        String strBzE = this.bzE.getRenderRequest().bzE();
        if (!TextUtils.isEmpty(strBzE)) {
            cmhYs.ed(strBzE);
        }
        if (ZAy()) {
            ((ImageView) this.GEA).setScaleType(ImageView.ScaleType.FIT_CENTER);
            cmhYs.ZAy(Bitmap.Config.ARGB_4444).JXf(2).ZAy(new ZAy(this.par)).ZAy(new ed(this.GEA, getResources()));
        } else {
            if (com.bytedance.sdk.component.adexpress.pc.ed()) {
                cmhYs.JXf(1).ZAy((ImageView) this.GEA);
            }
            ((ImageView) this.GEA).setScaleType(ImageView.ScaleType.FIT_XY);
        }
        if ((this.GEA instanceof ImageView) && "cover".equals(getImageObjectFit())) {
            ((ImageView) this.GEA).setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.HFI, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = ((ImageView) this.GEA).getDrawable();
        if (Build.VERSION.SDK_INT < 28 || !a.s(drawable)) {
            return;
        }
        a.g(drawable).start();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.HFI, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = ((ImageView) this.GEA).getDrawable();
        if (Build.VERSION.SDK_INT < 28 || !a.s(drawable)) {
            return;
        }
        a.g(drawable).stop();
    }
}
