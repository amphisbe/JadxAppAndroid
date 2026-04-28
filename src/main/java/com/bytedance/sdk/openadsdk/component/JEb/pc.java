package com.bytedance.sdk.openadsdk.component.JEb;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.widget.NJ;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.uLe;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.par;

/* JADX INFO: loaded from: classes.dex */
public class pc extends JXf {
    private final com.bytedance.sdk.openadsdk.core.ys.CjQ GEA;
    private final com.bytedance.sdk.openadsdk.core.ys.pc NJ;
    private final com.bytedance.sdk.openadsdk.core.ys.JXf TH;
    private final NJ bzE;
    private final com.bytedance.sdk.openadsdk.core.ys.ys uLe;

    public static final class ZAy extends Drawable {

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private final boolean f18406pc;
        private static final int ys = Color.parseColor("#b0000000");
        private static final int HFI = Color.parseColor("#40000000");
        private final RectF ZAy = new RectF();
        private final Paint ed = new Paint();
        private final Path JXf = new Path();

        public ZAy(Context context) {
            this.f18406pc = com.bytedance.sdk.component.adexpress.pc.ed.ZAy(context);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            canvas.drawPath(this.JXf, this.ed);
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        public void onBoundsChange(Rect rect) {
            float[] fArr;
            super.onBoundsChange(rect);
            this.ZAy.set(rect);
            this.JXf.reset();
            int iHeight = rect.height() / 2;
            Path path = this.JXf;
            RectF rectF = this.ZAy;
            if (this.f18406pc) {
                float f5 = iHeight;
                fArr = new float[]{f5, f5, 0.0f, 0.0f, 0.0f, 0.0f, f5, f5};
            } else {
                float f10 = iHeight;
                fArr = new float[]{0.0f, 0.0f, f10, f10, f10, f10, 0.0f, 0.0f};
            }
            path.addRoundRect(rectF, fArr, Path.Direction.CW);
            float f11 = rect.right;
            boolean z3 = this.f18406pc;
            this.ed.setShader(new LinearGradient(0.0f, 0.0f, f11, 0.0f, new int[]{z3 ? HFI : ys, z3 ? ys : HFI}, (float[]) null, Shader.TileMode.CLAMP));
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i7) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
        }
    }

    public pc(Context context, hjQ hjq) {
        super(context);
        setId(520093753);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        setBackgroundColor(0);
        int iEd = DZJ.ed(context, 8.0f);
        int iEd2 = DZJ.ed(context, 9.0f);
        int iEd3 = DZJ.ed(context, 10.0f);
        int iEd4 = DZJ.ed(context, 40.0f);
        com.bytedance.sdk.openadsdk.core.widget.JXf jXf = new com.bytedance.sdk.openadsdk.core.widget.JXf(context);
        this.QgL = jXf;
        jXf.setPadding(iEd2, 0, iEd2, 0);
        this.QgL.setScaleType(ImageView.ScaleType.FIT_CENTER);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(DZJ.ed(context, 32.0f), DZJ.ed(context, 14.0f));
        layoutParams.addRule(12);
        layoutParams.addRule(11);
        layoutParams.setMargins(0, 0, iEd3, iEd3);
        this.QgL.setLayoutParams(layoutParams);
        com.bytedance.sdk.openadsdk.core.ys.JXf jXf2 = new com.bytedance.sdk.openadsdk.core.ys.JXf(context);
        this.TH = jXf2;
        jXf2.setBackgroundColor(-1);
        jXf2.setId(520093758);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, DZJ.ed(context, 107.0f));
        layoutParams2.addRule(12);
        jXf2.setLayoutParams(layoutParams2);
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        ysVar.setOrientation(0);
        ysVar.setGravity(16);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 17;
        ysVar.setLayoutParams(layoutParams3);
        jXf2.addView(ysVar);
        uLe ule = new uLe(context);
        this.HFI = ule;
        ule.setId(520093759);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(iEd4, iEd4);
        layoutParams4.rightMargin = iEd;
        layoutParams4.setMarginEnd(iEd);
        this.HFI.setLayoutParams(layoutParams4);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        this.qQ = cjQ;
        cjQ.setId(520093761);
        this.qQ.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ2 = this.qQ;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        cjQ2.setEllipsize(truncateAt);
        this.qQ.setMaxLines(2);
        this.qQ.setTextColor(Color.parseColor("#161823"));
        this.qQ.setTextSize(30.0f);
        ysVar.addView(this.HFI);
        ysVar.addView(this.qQ);
        com.bytedance.sdk.openadsdk.core.ys.JXf jXf3 = new com.bytedance.sdk.openadsdk.core.ys.JXf(context);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams5.addRule(2, jXf2.getId());
        layoutParams5.addRule(10);
        jXf3.setLayoutParams(layoutParams5);
        com.bytedance.sdk.openadsdk.core.ys.pc pcVar = new com.bytedance.sdk.openadsdk.core.ys.pc(context);
        this.ZAy = pcVar;
        pcVar.setId(520093754);
        this.ZAy.setScaleType(ImageView.ScaleType.CENTER_CROP);
        jXf3.addView(this.ZAy, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.ys.JXf jXf4 = new com.bytedance.sdk.openadsdk.core.ys.JXf(context);
        this.ed = jXf4;
        jXf4.setId(520093755);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams6.gravity = 17;
        jXf3.addView(this.ed, layoutParams6);
        com.bytedance.sdk.openadsdk.core.ys.pc pcVar2 = new com.bytedance.sdk.openadsdk.core.ys.pc(context);
        this.JXf = pcVar2;
        pcVar2.setId(520093756);
        jXf3.addView(this.JXf, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ3 = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        this.ys = cjQ3;
        cjQ3.setId(520093717);
        this.ys.setBackground(par.ZAy(context, Color.parseColor("#b3000000"), 24));
        this.ys.setEllipsize(truncateAt);
        this.ys.setGravity(17);
        this.ys.setSingleLine(true);
        this.ys.setText(com.bytedance.sdk.component.utils.hjQ.ZAy(context, "tt_video_download_apk"));
        this.ys.setTextColor(-1);
        this.ys.setTextSize(1, 16.0f);
        this.ys.setTag("open_ad_click_button_tag");
        FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(DZJ.ed(context, 236.0f), DZJ.ed(context, 48.0f));
        layoutParams7.gravity = 81;
        layoutParams7.bottomMargin = DZJ.ed(context, 32.0f);
        jXf3.addView(this.ys, layoutParams7);
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar2 = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        this.uLe = ysVar2;
        ysVar2.setOrientation(0);
        ysVar2.setGravity(16);
        ysVar2.setBackground(new ZAy(context));
        ysVar2.setPadding(DZJ.ed(context, 16.0f), DZJ.ed(context, 8.0f), DZJ.ed(context, 16.0f), DZJ.ed(context, 8.0f));
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams8.addRule(10);
        layoutParams8.topMargin = DZJ.ed(context, 90.0f);
        ysVar2.setLayoutParams(layoutParams8);
        uLe ule2 = new uLe(context);
        this.NJ = ule2;
        ysVar2.addView(ule2, new LinearLayout.LayoutParams(DZJ.ed(context, 36.0f), DZJ.ed(context, 36.0f)));
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar3 = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        ysVar3.setOrientation(1);
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams9.leftMargin = DZJ.ed(context, 8.0f);
        ysVar2.addView(ysVar3, layoutParams9);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ4 = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        this.GEA = cjQ4;
        cjQ4.setTextColor(-1);
        ysVar3.addView(cjQ4, new LinearLayout.LayoutParams(-2, -2));
        NJ nj = new NJ(context, true);
        this.bzE = nj;
        ysVar3.addView(nj, new LinearLayout.LayoutParams(-2, -2));
        PAGLogoView pAGLogoViewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(context, hjq);
        this.f18404pc = pAGLogoViewCreatePAGLogoViewByMaterial;
        pAGLogoViewCreatePAGLogoViewByMaterial.setId(520093757);
        FrameLayout.LayoutParams layoutParams10 = new FrameLayout.LayoutParams(-2, DZJ.ed(context, 14.0f));
        layoutParams10.gravity = 83;
        jXf3.addView(this.f18404pc, layoutParams10);
        addView(jXf3);
        addView(this.QgL);
        addView(jXf2);
        addView(this.CjQ);
        addView(ysVar2);
    }

    @Override // com.bytedance.sdk.openadsdk.component.JEb.JXf
    public com.bytedance.sdk.openadsdk.core.ys.pc getAdIconView() {
        return this.NJ;
    }

    @Override // com.bytedance.sdk.openadsdk.component.JEb.JXf
    public com.bytedance.sdk.openadsdk.core.ys.CjQ getAdTitleTextView() {
        return this.GEA;
    }

    @Override // com.bytedance.sdk.openadsdk.component.JEb.JXf
    public com.bytedance.sdk.openadsdk.core.ys.ys getOverlayLayout() {
        return this.uLe;
    }

    @Override // com.bytedance.sdk.openadsdk.component.JEb.JXf
    public NJ getScoreBar() {
        return this.bzE;
    }

    @Override // com.bytedance.sdk.openadsdk.component.JEb.JXf
    public View getUserInfo() {
        return this.TH;
    }
}
