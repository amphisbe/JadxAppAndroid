package com.bytedance.sdk.openadsdk.core.JXf;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.hjQ;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.CjQ.VN;
import com.bytedance.sdk.openadsdk.core.CjQ.YF;
import com.bytedance.sdk.openadsdk.core.CjQ.blP;
import com.bytedance.sdk.openadsdk.core.QgL.ed.HFI;
import com.bytedance.sdk.openadsdk.core.widget.NJ;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.QgL;
import com.bytedance.sdk.openadsdk.core.widget.TH;
import com.bytedance.sdk.openadsdk.core.widget.uLe;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.par;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ed extends com.bytedance.sdk.openadsdk.core.CjQ.ZAy {
    public static YF[] ZAy = {new YF(1, 6.4f, 320, 50), new YF(4, 1.2f, 300, 250)};
    private String GEA;
    private PAGBannerAdWrapperListener NJ;
    private ZAy TH;
    private VN bzE;

    public ed(Context context) {
        super(context);
        this.ed = context;
    }

    public void setAdInteractionListener(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        this.NJ = pAGBannerAdWrapperListener;
    }

    public void setClosedListenerKey(String str) {
        this.GEA = str;
    }

    private ZAy CjQ() {
        int iEd = DZJ.ed(this.ed, 8.0f);
        int iEd2 = DZJ.ed(this.ed, 21.0f);
        RelativeLayout relativeLayout = new RelativeLayout(this.ed);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        relativeLayout.setPadding(iEd, iEd, iEd, iEd2);
        relativeLayout.setLayoutParams(layoutParams);
        addView(relativeLayout);
        LinearLayout linearLayout = new LinearLayout(this.ed);
        linearLayout.setId(520093737);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(12);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(layoutParams2);
        relativeLayout.addView(linearLayout);
        uLe ule = new uLe(this.ed);
        ule.setId(520093738);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(DZJ.ed(this.ed, 52.0f), DZJ.ed(this.ed, 52.0f));
        ule.setScaleType(ImageView.ScaleType.FIT_XY);
        ule.setLayoutParams(layoutParams3);
        linearLayout.addView(ule);
        LinearLayout linearLayout2 = new LinearLayout(this.ed);
        linearLayout2.setOrientation(1);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2);
        layoutParams4.weight = 1.0f;
        layoutParams4.leftMargin = iEd;
        layoutParams4.rightMargin = iEd;
        layoutParams4.setMarginStart(iEd);
        layoutParams4.setMarginEnd(iEd);
        linearLayout.addView(linearLayout2, layoutParams4);
        TextView textView = new TextView(this.ed);
        textView.setId(520093730);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setMaxLines(1);
        textView.setTextColor(Color.parseColor("#FF3E3E3E"));
        textView.setTextSize(16.0f);
        textView.setLayoutParams(layoutParams5);
        linearLayout2.addView(textView);
        NJ nj = new NJ(this.ed);
        nj.setId(520093735);
        linearLayout2.addView(nj, new LinearLayout.LayoutParams(-2, -2));
        TextView textView2 = new TextView(this.ed);
        textView2.setId(520093703);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(DZJ.ed(this.ed, 76.0f), DZJ.ed(this.ed, 36.0f));
        textView2.setBackground(par.ZAy(this.ed, 18));
        textView2.setEllipsize(truncateAt);
        textView2.setMaxLines(1);
        textView2.setGravity(17);
        textView2.setText(hjQ.ZAy(this.ed, "tt_video_download_apk"));
        textView2.setTextColor(-1);
        textView2.setTextSize(14.0f);
        textView2.setLayoutParams(layoutParams6);
        linearLayout.addView(textView2);
        FrameLayout frameLayout = new FrameLayout(this.ed);
        frameLayout.setLayoutDirection(3);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams7.addRule(2, linearLayout.getId());
        layoutParams7.bottomMargin = iEd2;
        frameLayout.setLayoutParams(layoutParams7);
        relativeLayout.addView(frameLayout);
        TH th = new TH(this.ed);
        th.setId(520093736);
        th.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams layoutParams8 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams8.gravity = 17;
        frameLayout.addView(th, layoutParams8);
        View viewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(this.ed, this.JXf);
        viewCreatePAGLogoViewByMaterial.setId(520093739);
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams9.addRule(10);
        layoutParams9.addRule(9);
        layoutParams9.setMargins(iEd, iEd, 0, 0);
        viewCreatePAGLogoViewByMaterial.setLayoutParams(layoutParams9);
        relativeLayout.addView(viewCreatePAGLogoViewByMaterial);
        return new ZAy(ule, viewCreatePAGLogoViewByMaterial, textView2, textView, th, nj, frameLayout);
    }

    private ZAy HFI() {
        int iEd = DZJ.ed(this.ed, 8.0f);
        TH th = new TH(this.ed);
        th.setId(520093736);
        th.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(th, layoutParams);
        View viewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(this.ed, this.JXf);
        viewCreatePAGLogoViewByMaterial.setId(520093739);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(iEd, iEd, 0, 0);
        layoutParams2.gravity = 8388659;
        viewCreatePAGLogoViewByMaterial.setLayoutParams(layoutParams2);
        addView(viewCreatePAGLogoViewByMaterial);
        return new ZAy(viewCreatePAGLogoViewByMaterial, th);
    }

    private ZAy JEb() {
        int iEd = DZJ.ed(this.ed, 8.0f);
        int iEd2 = DZJ.ed(this.ed, 21.0f);
        RelativeLayout relativeLayout = new RelativeLayout(this.ed);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        relativeLayout.setPadding(iEd, iEd, iEd, iEd2);
        relativeLayout.setLayoutParams(layoutParams);
        addView(relativeLayout);
        LinearLayout linearLayout = new LinearLayout(this.ed);
        linearLayout.setId(520093737);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(12);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(layoutParams2);
        relativeLayout.addView(linearLayout);
        uLe ule = new uLe(this.ed);
        ule.setId(520093738);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(DZJ.ed(this.ed, 52.0f), DZJ.ed(this.ed, 52.0f));
        ule.setScaleType(ImageView.ScaleType.FIT_XY);
        ule.setLayoutParams(layoutParams3);
        linearLayout.addView(ule);
        LinearLayout linearLayout2 = new LinearLayout(this.ed);
        linearLayout2.setOrientation(1);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2);
        layoutParams4.weight = 1.0f;
        layoutParams4.leftMargin = iEd;
        layoutParams4.rightMargin = iEd;
        layoutParams4.setMarginStart(iEd);
        layoutParams4.setMarginEnd(iEd);
        linearLayout.addView(linearLayout2, layoutParams4);
        TextView textView = new TextView(this.ed);
        textView.setId(520093730);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setMaxLines(1);
        textView.setTextColor(Color.parseColor("#FF3E3E3E"));
        textView.setTextSize(16.0f);
        textView.setLayoutParams(layoutParams5);
        linearLayout2.addView(textView);
        NJ nj = new NJ(this.ed);
        nj.setId(520093735);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.topMargin = DZJ.ed(this.ed, 4.0f);
        linearLayout2.addView(nj, layoutParams6);
        TextView textView2 = new TextView(this.ed);
        textView2.setId(520093703);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(DZJ.ed(this.ed, 76.0f), DZJ.ed(this.ed, 36.0f));
        textView2.setBackground(par.ZAy(this.ed, 18));
        textView2.setEllipsize(truncateAt);
        textView2.setMaxLines(1);
        textView2.setGravity(17);
        textView2.setText(hjQ.ZAy(this.ed, "tt_video_download_apk"));
        textView2.setTextColor(-1);
        textView2.setTextSize(14.0f);
        textView2.setLayoutParams(layoutParams7);
        linearLayout.addView(textView2);
        FrameLayout frameLayout = new FrameLayout(this.ed);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams8.addRule(2, linearLayout.getId());
        layoutParams8.bottomMargin = iEd2;
        frameLayout.setLayoutParams(layoutParams8);
        relativeLayout.addView(frameLayout);
        QgL qgL = new QgL(this.ed);
        qgL.setId(520093736);
        FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams9.gravity = 17;
        qgL.setLayoutParams(layoutParams9);
        frameLayout.addView(qgL);
        View viewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(this.ed, this.JXf);
        viewCreatePAGLogoViewByMaterial.setId(520093739);
        RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams10.addRule(10);
        layoutParams10.addRule(9);
        layoutParams10.setMargins(iEd, iEd, 0, 0);
        viewCreatePAGLogoViewByMaterial.setLayoutParams(layoutParams10);
        relativeLayout.addView(viewCreatePAGLogoViewByMaterial);
        return new ZAy(ule, viewCreatePAGLogoViewByMaterial, textView2, textView, qgL, nj, frameLayout);
    }

    private void JXf() {
        DZJ.ed(this.ed, 50.0f);
        ZAy zAyQQ = qQ();
        this.TH = zAyQQ;
        ImageView imageView = zAyQQ.JXf;
        TextView textView = zAyQQ.ed;
        NJ nj = zAyQQ.f18485pc;
        TextView textView2 = zAyQQ.qQ;
        View view = zAyQQ.HFI;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.JXf.ed.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    TTWebsiteActivity.ZAy(((com.bytedance.sdk.openadsdk.core.CjQ.ZAy) ed.this).ed, ((com.bytedance.sdk.openadsdk.core.CjQ.ZAy) ed.this).JXf, ((com.bytedance.sdk.openadsdk.core.CjQ.ZAy) ed.this).HFI);
                }
            });
        }
        if (this.JXf.DX() != null && !TextUtils.isEmpty(this.JXf.DX().ZAy())) {
            com.bytedance.sdk.openadsdk.YF.ed.ed().ZAy(this.JXf.DX().ZAy(), this.JXf.DX().ed(), this.JXf.DX().JXf(), imageView, this.JXf);
        }
        textView.setText(this.JXf.BVN());
        if (TextUtils.isEmpty(this.JXf.sl())) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(this.JXf.sl());
        }
        DZJ.ZAy((TextView) null, nj, this.JXf);
        ZAy((View) imageView, true);
        imageView.setTag(520093762, Boolean.TRUE);
        ZAy((View) this, true);
        ZAy((View) textView2, true);
    }

    private void ed() {
        YF yfZAy = ZAy(this.bzE.getExpectExpressWidth(), this.bzE.getExpectExpressHeight());
        if (this.bzE.getExpectExpressWidth() <= 0 || this.bzE.getExpectExpressHeight() <= 0) {
            int iJXf = DZJ.JXf(this.ed);
            this.qQ = iJXf;
            this.CjQ = Float.valueOf(iJXf / yfZAy.ed).intValue();
        } else {
            this.qQ = DZJ.ed(this.ed, this.bzE.getExpectExpressWidth());
            this.CjQ = DZJ.ed(this.ed, this.bzE.getExpectExpressHeight());
        }
        int i7 = this.qQ;
        if (i7 > 0 && i7 > DZJ.JXf(this.ed)) {
            this.qQ = DZJ.JXf(this.ed);
            this.CjQ = Float.valueOf(this.CjQ * (DZJ.JXf(this.ed) / this.qQ)).intValue();
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(this.qQ, this.CjQ);
        }
        layoutParams.width = this.qQ;
        layoutParams.height = this.CjQ;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        }
        setLayoutParams(layoutParams);
        com.bytedance.sdk.openadsdk.core.model.hjQ hjq = this.JXf;
        if (hjq != null) {
            int iGZ = hjq.GZ();
            if (iGZ == 1010 || iGZ == 1011 || iGZ == 1012) {
                pc();
            } else {
                ZAy(yfZAy);
            }
        }
    }

    private void pc() {
        ZAy zAyHFI = HFI();
        this.TH = zAyHFI;
        View view = zAyHFI.HFI;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.JXf.ed.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    TTWebsiteActivity.ZAy(((com.bytedance.sdk.openadsdk.core.CjQ.ZAy) ed.this).ed, ((com.bytedance.sdk.openadsdk.core.CjQ.ZAy) ed.this).JXf, ((com.bytedance.sdk.openadsdk.core.CjQ.ZAy) ed.this).HFI);
                }
            });
        }
        TH th = this.TH.ZAy;
        if (th != null) {
            List<com.bytedance.sdk.openadsdk.core.model.YF> listSSc = this.JXf.sSc();
            if (listSSc != null && !listSSc.isEmpty()) {
                com.bytedance.sdk.openadsdk.YF.ed.ed().ZAy(listSSc.get(0), th, this.JXf);
            }
            ZAy((View) th, true);
            th.setTag(520093762, Boolean.TRUE);
        }
    }

    private ZAy qQ() {
        int iEd = DZJ.ed(this.ed, 38.0f);
        int iEd2 = (int) (((double) DZJ.ed(this.ed, 25.0f)) / 5.0d);
        int iEd3 = DZJ.ed(this.ed, 10.0f);
        int iEd4 = DZJ.ed(this.ed, 2.0f);
        int iEd5 = DZJ.ed(this.ed, 6.0f);
        int iEd6 = DZJ.ed(this.ed, 8.0f);
        RelativeLayout relativeLayout = new RelativeLayout(this.ed);
        addView(relativeLayout, -1, -1);
        uLe ule = new uLe(this.ed);
        ule.setId(520093738);
        TextView textView = new TextView(this.ed);
        textView.setId(520093730);
        NJ nj = new NJ(this.ed);
        nj.setId(520093735);
        View viewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(this.ed, this.JXf);
        viewCreatePAGLogoViewByMaterial.setId(520093739);
        TextView textView2 = new TextView(this.ed);
        textView2.setId(520093703);
        ZAy zAy = new ZAy(ule, textView, nj, viewCreatePAGLogoViewByMaterial, textView2);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iEd, iEd);
        layoutParams.addRule(15);
        layoutParams.addRule(9);
        layoutParams.addRule(20);
        layoutParams.setMarginStart(iEd5);
        layoutParams.setMargins(iEd5, 0, 0, 0);
        ule.setLayoutParams(layoutParams);
        ule.setBackgroundColor(-1);
        ule.setScaleType(ImageView.ScaleType.FIT_XY);
        relativeLayout.addView(ule);
        LinearLayout linearLayout = new LinearLayout(this.ed);
        linearLayout.setOrientation(1);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(15);
        layoutParams2.addRule(16, textView2.getId());
        layoutParams2.addRule(17, ule.getId());
        layoutParams2.setMarginStart(iEd6);
        layoutParams2.setMarginEnd(iEd6);
        layoutParams2.addRule(0, textView2.getId());
        layoutParams2.addRule(1, ule.getId());
        layoutParams2.setMargins(iEd6, 0, iEd6, 0);
        relativeLayout.addView(linearLayout, layoutParams2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        textView.setTextDirection(5);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity(80);
        textView.setMaxLines(1);
        textView.setTextColor(Color.parseColor("#FF333333"));
        textView.setTextSize(12.0f);
        textView.setLayoutParams(layoutParams3);
        linearLayout.addView(textView);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.topMargin = iEd4;
        nj.setLayoutParams(layoutParams4);
        linearLayout.addView(nj);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams5.addRule(20);
        layoutParams5.addRule(9);
        layoutParams5.addRule(12);
        viewCreatePAGLogoViewByMaterial.setLayoutParams(layoutParams5);
        relativeLayout.addView(viewCreatePAGLogoViewByMaterial);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(11);
        layoutParams6.addRule(15);
        layoutParams6.setMarginEnd(iEd5);
        layoutParams6.addRule(21);
        layoutParams6.rightMargin = iEd5;
        textView2.setBackground(par.ZAy(this.ed, 12));
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setMaxLines(1);
        textView2.setPadding(iEd3, iEd2, iEd3, iEd2);
        textView2.setText(hjQ.ZAy(this.ed, "tt_video_download_apk"));
        textView2.setTextColor(Color.parseColor("#f0f0f0"));
        textView2.setTextSize(10.0f);
        textView2.setLayoutParams(layoutParams6);
        relativeLayout.addView(textView2);
        return zAy;
    }

    private void ys() {
        TextView textView;
        com.bytedance.sdk.openadsdk.core.model.hjQ hjq = this.JXf;
        if (hjq != null) {
            int iGZ = hjq.GZ();
            if (this.JXf.JA() == null) {
                ZAy zAyCjQ = CjQ();
                this.TH = zAyCjQ;
                TH th = zAyCjQ.ZAy;
                ImageView imageView = zAyCjQ.JXf;
                TextView textView2 = zAyCjQ.ed;
                TextView textView3 = zAyCjQ.qQ;
                View view = zAyCjQ.HFI;
                if (view != null) {
                    view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.JXf.ed.3
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view2) {
                            TTWebsiteActivity.ZAy(((com.bytedance.sdk.openadsdk.core.CjQ.ZAy) ed.this).ed, ((com.bytedance.sdk.openadsdk.core.CjQ.ZAy) ed.this).JXf, ((com.bytedance.sdk.openadsdk.core.CjQ.ZAy) ed.this).HFI);
                        }
                    });
                }
                ViewGroup.LayoutParams layoutParams = th.getLayoutParams();
                if (this.qQ - (DZJ.ed(this.ed, 8.0f) * 2) >= ((this.CjQ - DZJ.ed(this.ed, 8.0f)) - (DZJ.ed(this.ed, 21.0f) * 2)) - DZJ.ed(this.ed, 52.0f)) {
                    layoutParams.width = -2;
                    layoutParams.height = -1;
                } else {
                    layoutParams.width = -1;
                    layoutParams.height = -2;
                }
                th.setLayoutParams(layoutParams);
                if (iGZ == 33) {
                    th.setRatio(1.0f);
                } else {
                    th.setRatio(1.91f);
                }
                List<com.bytedance.sdk.openadsdk.core.model.YF> listSSc = this.JXf.sSc();
                if (listSSc != null && !listSSc.isEmpty()) {
                    com.bytedance.sdk.openadsdk.YF.ed.ed().ZAy(listSSc.get(0), th, this.JXf);
                    com.bytedance.sdk.openadsdk.YF.ed.ed().ZAy(listSSc.get(0).ZAy(), this.TH.ys);
                }
                if (this.JXf.DX() == null || TextUtils.isEmpty(this.JXf.DX().ZAy())) {
                    textView = textView2;
                } else {
                    textView = textView2;
                    com.bytedance.sdk.openadsdk.YF.ed.ed().ZAy(this.JXf.DX().ZAy(), this.JXf.DX().ed(), this.JXf.DX().JXf(), imageView, this.JXf);
                }
                textView.setText(this.JXf.BVN());
                if (TextUtils.isEmpty(this.JXf.sl())) {
                    textView3.setVisibility(8);
                } else {
                    textView3.setText(this.JXf.sl());
                }
                DZJ.ZAy((TextView) null, this.TH.f18485pc, this.JXf);
                ZAy((View) th, true);
                th.setTag(520093762, Boolean.TRUE);
                ZAy((View) this, true);
                ZAy((View) textView3, true);
                return;
            }
            ZAy zAyJEb = JEb();
            this.TH = zAyJEb;
            TextView textView4 = zAyJEb.ed;
            TextView textView5 = zAyJEb.qQ;
            QgL qgL = zAyJEb.CjQ;
            com.bytedance.sdk.openadsdk.YF.ed.ed().ZAy(this.JXf.JA().cMH(), this.TH.ys);
            View view2 = this.TH.HFI;
            if (view2 != null) {
                view2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.JXf.ed.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view3) {
                        TTWebsiteActivity.ZAy(((com.bytedance.sdk.openadsdk.core.CjQ.ZAy) ed.this).ed, ((com.bytedance.sdk.openadsdk.core.CjQ.ZAy) ed.this).JXf, ((com.bytedance.sdk.openadsdk.core.CjQ.ZAy) ed.this).HFI);
                    }
                });
            }
            ViewGroup.LayoutParams layoutParams2 = qgL.getLayoutParams();
            if (iGZ == 15) {
                layoutParams2.width = -2;
                layoutParams2.height = -1;
                qgL.setLayoutParams(layoutParams2);
                qgL.setRatio(0.5625f);
            } else if (iGZ == 5) {
                layoutParams2.width = -1;
                layoutParams2.height = -2;
                qgL.setLayoutParams(layoutParams2);
                qgL.setRatio(1.7777778f);
            } else {
                if (this.qQ - (DZJ.ed(this.ed, 8.0f) * 2) >= ((this.CjQ - DZJ.ed(this.ed, 8.0f)) - (DZJ.ed(this.ed, 21.0f) * 2)) - DZJ.ed(this.ed, 52.0f)) {
                    layoutParams2.width = -2;
                    layoutParams2.height = -1;
                } else {
                    layoutParams2.width = -1;
                    layoutParams2.height = -2;
                }
                qgL.setLayoutParams(layoutParams2);
                qgL.setRatio(1.0f);
            }
            qgL.removeAllViews();
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
            com.bytedance.sdk.openadsdk.core.QgL.ed.HFI videoView = getVideoView();
            if (videoView != null) {
                if (this.bzE instanceof blP) {
                    videoView.setNeedSelfManagerVideo(!((blP) r7).TH());
                    ((blP) this.bzE).setBackupVideoView(videoView);
                    videoView.setVideoAdInteractionListener((blP) this.bzE);
                }
                qgL.addView(videoView, layoutParams3);
                videoView.setAdCreativeClickListener(new HFI.ZAy() { // from class: com.bytedance.sdk.openadsdk.core.JXf.ed.5
                    @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.HFI.ZAy
                    public void ZAy(View view3, int i7) {
                        if (ed.this.NJ != null) {
                            ed.this.NJ.onAdClicked();
                        }
                    }
                });
                com.bytedance.sdk.openadsdk.core.CjQ.CjQ clickCreativeListener = this.bzE.getClickCreativeListener();
                if (clickCreativeListener != null) {
                    clickCreativeListener.ZAy(videoView.getNativeVideoController());
                }
            }
            if (this.JXf.DX() != null && !TextUtils.isEmpty(this.JXf.DX().ZAy())) {
                com.bytedance.sdk.openadsdk.YF.ed.ed().ZAy(this.JXf.DX().ZAy(), this.JXf.DX().ed(), this.JXf.DX().JXf(), this.TH.JXf, this.JXf);
            }
            textView4.setText(this.JXf.BVN());
            DZJ.ZAy((TextView) null, this.TH.f18485pc, this.JXf);
            if (TextUtils.isEmpty(this.JXf.sl())) {
                textView5.setVisibility(8);
            } else {
                textView5.setText(this.JXf.sl());
            }
            ZAy((View) videoView, true);
            if (videoView != null) {
                videoView.setTag(520093762, Boolean.TRUE);
            }
            ZAy((View) this, true);
            ZAy((View) textView5, true);
            ZAy(qgL);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.ZAy
    public void ZAy(View view, int i7, com.bytedance.sdk.openadsdk.core.model.NJ nj) {
        VN vn = this.bzE;
        if (vn != null) {
            vn.ZAy(view, i7, nj);
        }
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ hjq, VN vn, com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.HFI hfi) {
        setBackgroundColor(-1);
        this.JXf = hjq;
        this.bzE = vn;
        this.HFI = "banner_ad";
        vn.addView(this, new ViewGroup.LayoutParams(-2, -2));
        ed();
    }

    public static class ZAy {
        private QgL CjQ;
        View HFI;
        ImageView JXf;
        public TH ZAy;
        public TextView ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        NJ f18485pc;
        TextView qQ;
        FrameLayout ys;

        public ZAy(ImageView imageView, TextView textView, NJ nj, View view, TextView textView2) {
            this.JXf = imageView;
            this.ed = textView;
            this.f18485pc = nj;
            this.HFI = view;
            this.qQ = textView2;
        }

        public ZAy(ImageView imageView, View view, TextView textView, TextView textView2, TH th, NJ nj, FrameLayout frameLayout) {
            this.JXf = imageView;
            this.HFI = view;
            this.qQ = textView;
            this.ed = textView2;
            this.ZAy = th;
            this.f18485pc = nj;
            this.ys = frameLayout;
        }

        public ZAy(ImageView imageView, View view, TextView textView, TextView textView2, QgL qgL, NJ nj, FrameLayout frameLayout) {
            this.JXf = imageView;
            this.HFI = view;
            this.qQ = textView;
            this.ed = textView2;
            this.CjQ = qgL;
            this.f18485pc = nj;
            this.ys = frameLayout;
        }

        public ZAy(View view, TH th) {
            this.HFI = view;
            this.ZAy = th;
        }
    }

    private void ZAy(YF yf) {
        if (yf.ZAy == 1) {
            JXf();
        } else {
            ys();
        }
    }

    public static YF ZAy(int i7, int i9) {
        try {
            return ((double) i9) >= Math.floor((((double) i7) * 450.0d) / 600.0d) ? ZAy[1] : ZAy[0];
        } catch (Throwable unused) {
            return ZAy[0];
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.ZAy
    public void ZAy() {
        TTDislikeDialogAbstract tTDislikeDialogAbstract = this.ys;
        if (tTDislikeDialogAbstract != null) {
            tTDislikeDialogAbstract.show();
            return;
        }
        com.bytedance.sdk.openadsdk.JXf.JXf jXf = this.f18470pc;
        if (jXf != null) {
            jXf.ZAy();
        } else {
            TTDelegateActivity.ZAy(this.JXf, this.GEA);
        }
    }
}
