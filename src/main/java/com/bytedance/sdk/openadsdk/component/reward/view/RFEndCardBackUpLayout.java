package com.bytedance.sdk.openadsdk.component.reward.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.hjQ;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.widget.NJ;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.uLe;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class RFEndCardBackUpLayout extends com.bytedance.sdk.openadsdk.core.ys.JXf {
    private static final String TAG = "TTAD.RFEndCardBackUpL";
    private com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy adContext;
    private PAGLogoView adLogo;
    private uLe ivIcon;
    private boolean mInit;
    private NJ rbScore;
    private int shownAdCount;
    private com.bytedance.sdk.openadsdk.core.ys.CjQ tvDesc;
    private com.bytedance.sdk.openadsdk.core.ys.CjQ tvDownload;
    private TextView tvTitle;

    public static final class ZAy extends Drawable {
        private final int JXf;
        Path ZAy = new Path();
        private final Drawable ed;

        public ZAy(Context context) {
            this.ed = hjQ.JXf(context, "tt_ad_bg_header_gradient");
            this.JXf = DZJ.ed(context, 8.0f);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            canvas.clipPath(this.ZAy);
            canvas.drawColor(-1);
            this.ed.draw(canvas);
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i7) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setBounds(int i7, int i9, int i10, int i11) {
            super.setBounds(i7, i9, i10, i11);
            float f5 = i10;
            this.ed.setBounds(i7, i9, i10, (int) (((1.0f * f5) / this.ed.getIntrinsicWidth()) * this.ed.getIntrinsicHeight()));
            this.ZAy.reset();
            Path path = this.ZAy;
            RectF rectF = new RectF(0.0f, 0.0f, f5, i11);
            int i12 = this.JXf;
            path.addRoundRect(rectF, i12, i12, Path.Direction.CCW);
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
        }
    }

    public RFEndCardBackUpLayout(Context context) {
        super(context);
        setVisibility(8);
        setId(com.bytedance.sdk.openadsdk.utils.NJ.MG);
    }

    private void bindDescData(com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ, com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        if (cjQ == null) {
            return;
        }
        String strUw = hjq.Uw();
        if (TextUtils.isEmpty(strUw)) {
            return;
        }
        cjQ.setText(strUw);
    }

    private void bindIconData(com.bytedance.sdk.openadsdk.core.ys.pc pcVar, com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        if (pcVar == null || hjq.DX() == null || TextUtils.isEmpty(hjq.DX().ZAy())) {
            return;
        }
        com.bytedance.sdk.openadsdk.YF.ed.ed().ZAy(hjq.DX(), pcVar, hjq);
    }

    private void bindTitleData(TextView textView, com.bytedance.sdk.openadsdk.core.model.hjQ hjq, String str) {
        if (textView != null) {
            if (hjq.VR() == null || TextUtils.isEmpty(hjq.VR().ed())) {
                textView.setText(str);
            } else {
                textView.setText(hjq.VR().ed());
            }
        }
    }

    private void initData(com.bytedance.sdk.openadsdk.core.model.hjQ hjq, com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ) {
        setDownloadButtonData(cjQ, hjq, -1);
        bindIconData(this.ivIcon, hjq);
        NJ nj = this.rbScore;
        if (nj != null) {
            DZJ.ZAy((TextView) null, nj, hjq);
            if (hjq.VR() != null) {
                this.rbScore.setVisibility(0);
            }
        }
        if (this.tvTitle != null) {
            if (hjq.VR() != null && !TextUtils.isEmpty(hjq.VR().ed())) {
                this.tvTitle.setText(hjq.VR().ed());
            } else if (TextUtils.isEmpty(hjq.gK())) {
                this.tvTitle.setVisibility(8);
            } else {
                this.tvTitle.setText(hjq.gK());
            }
        }
        if (this.tvDesc != null) {
            String strBVN = hjq.BVN();
            if (TextUtils.isEmpty(strBVN)) {
                this.tvDesc.setVisibility(8);
            } else {
                this.tvDesc.setText(strBVN);
            }
        }
        this.adLogo.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.ZAy(RFEndCardBackUpLayout.this.adContext.DZJ, RFEndCardBackUpLayout.this.adContext.ed, RFEndCardBackUpLayout.this.adContext.ys);
                } catch (Throwable unused) {
                }
            }
        });
    }

    private void initOneSlotMultipleAdsLayout() {
        Context context = getContext();
        setBackgroundColor(Color.parseColor("#C2FFFFFF"));
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        ysVar.setOrientation(1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(DZJ.ed(context, 16.0f), 0, DZJ.ed(context, 16.0f), 0);
        layoutParams.gravity = 17;
        addView(ysVar, layoutParams);
        if (this.adContext.Al == 2) {
            com.bytedance.sdk.openadsdk.core.ys.ys ysVar2 = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
            ysVar2.setOrientation(0);
            ysVar.addView(ysVar2, new FrameLayout.LayoutParams(-1, -2));
            initOneSlotMultipleAdsLayoutLandscape(ysVar2, this.shownAdCount);
        } else if (this.shownAdCount == 2) {
            initOneSlotMultipleAdsLayoutForTwoAdVertical(ysVar);
        } else {
            initOneSlotMultipleAdsLayoutForThreeAdVertical(ysVar);
        }
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.adContext;
        View viewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(zAy.DZJ, zAy.ed);
        viewCreatePAGLogoViewByMaterial.setId(520093757);
        ysVar.addView(viewCreatePAGLogoViewByMaterial);
        viewCreatePAGLogoViewByMaterial.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TTWebsiteActivity.ZAy(RFEndCardBackUpLayout.this.adContext.DZJ, RFEndCardBackUpLayout.this.adContext.ed, RFEndCardBackUpLayout.this.adContext.ys);
            }
        });
    }

    private void initOneSlotMultipleAdsLayoutForThreeAdVertical(com.bytedance.sdk.openadsdk.core.ys.ys ysVar) {
        com.bytedance.sdk.openadsdk.core.model.hjQ hjq = this.adContext.ed;
        if (hjq != null) {
            List<com.bytedance.sdk.openadsdk.core.model.hjQ> listPc = hjq.JXf().pc();
            for (int i7 = 0; i7 < listPc.size() && i7 < 3; i7++) {
                initSingleCardInThreeCardStyle(ysVar, listPc.get(i7), i7);
            }
        }
    }

    private void initOneSlotMultipleAdsLayoutForTwoAdVertical(com.bytedance.sdk.openadsdk.core.ys.ys ysVar) {
        com.bytedance.sdk.openadsdk.core.model.hjQ hjq = this.adContext.ed;
        if (hjq != null) {
            List<com.bytedance.sdk.openadsdk.core.model.hjQ> listPc = hjq.JXf().pc();
            for (int i7 = 0; i7 < listPc.size() && i7 < 2; i7++) {
                initSingleCardInTwoCardStyle(ysVar, listPc.get(i7), i7);
            }
        }
    }

    private void initOneSlotMultipleAdsLayoutLandscape(com.bytedance.sdk.openadsdk.core.ys.ys ysVar, int i7) {
        com.bytedance.sdk.openadsdk.core.model.hjQ hjq = this.adContext.ed;
        if (hjq != null) {
            List<com.bytedance.sdk.openadsdk.core.model.hjQ> listPc = hjq.JXf().pc();
            for (int i9 = 0; i9 < listPc.size() && i9 < i7 && i9 < 3; i9++) {
                initSingleCardInTwoCardStyleLandscape(ysVar, listPc.get(i9), i9, i7);
            }
        }
    }

    private void initSingleCardInThreeCardStyle(com.bytedance.sdk.openadsdk.core.ys.ys ysVar, com.bytedance.sdk.openadsdk.core.model.hjQ hjq, int i7) {
        Context context = getContext();
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar2 = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        ysVar2.setOrientation(1);
        ysVar2.setGravity(1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, i7 > 0 ? DZJ.ed(context, 12.0f) : 0, 0, 0);
        ysVar2.setBackground(new ZAy(context));
        ysVar.addView(ysVar2, layoutParams);
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar3 = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        ysVar3.setOrientation(0);
        ysVar3.setGravity(16);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = DZJ.ed(context, 20.0f);
        layoutParams2.leftMargin = DZJ.ed(context, 17.0f);
        layoutParams2.rightMargin = DZJ.ed(context, 30.0f);
        ysVar2.addView(ysVar3, layoutParams2);
        uLe ule = new uLe(context);
        ysVar3.addView(ule, new FrameLayout.LayoutParams(DZJ.ed(context, 70.0f), DZJ.ed(context, 63.0f)));
        bindIconData(ule, hjq);
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar4 = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        ysVar4.setOrientation(1);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.leftMargin = DZJ.ed(context, 7.0f);
        ysVar3.addView(ysVar4, layoutParams3);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        cjQ.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        cjQ.setEllipsize(truncateAt);
        cjQ.setTextSize(18.0f);
        cjQ.setTextColor(Color.parseColor("#161823"));
        cjQ.setGravity(8388611);
        cjQ.setTypeface(null, 1);
        ysVar4.addView(cjQ, new FrameLayout.LayoutParams(-1, -2));
        bindTitleData(cjQ, hjq, hjq.gK());
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ2 = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        cjQ2.setSingleLine(true);
        cjQ2.setEllipsize(truncateAt);
        cjQ2.setTextSize(16.0f);
        cjQ2.setTextColor(Color.parseColor("#80161823"));
        ysVar4.addView(cjQ2, new FrameLayout.LayoutParams(-1, -2));
        bindDescData(cjQ2, hjq);
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar5 = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        ysVar5.setOrientation(0);
        ysVar5.setGravity(16);
        ysVar4.addView(ysVar5, new FrameLayout.LayoutParams(-2, -2));
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ3 = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        cjQ3.setTextSize(16.0f);
        cjQ3.setTextColor(Color.parseColor("#80161823"));
        ysVar5.addView(cjQ3, new ViewGroup.LayoutParams(-2, -2));
        NJ nj = new NJ(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.leftMargin = DZJ.ed(context, 8.0f);
        ysVar5.addView(nj, layoutParams4);
        DZJ.ZAy(cjQ3, nj, hjq, 18);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ4 = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        cjQ4.setGravity(17);
        cjQ4.setId(520093707);
        cjQ4.setText(hjQ.ZAy(context, "tt_video_download_apk"));
        cjQ4.setTextColor(-1);
        cjQ4.setTextSize(2, 16.0f);
        cjQ4.setBackground(com.bytedance.sdk.openadsdk.utils.par.ZAy(context, "tt_reward_full_video_backup_btn_bg"));
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-1, DZJ.ed(context, 36.0f));
        layoutParams5.setMargins(DZJ.ed(context, 20.0f), DZJ.ed(context, 22.0f), DZJ.ed(context, 20.0f), DZJ.ed(context, 20.0f));
        ysVar2.addView(cjQ4, layoutParams5);
        setDownloadButtonData(cjQ4, hjq, i7);
    }

    private void initSingleCardInTwoCardStyle(com.bytedance.sdk.openadsdk.core.ys.ys ysVar, com.bytedance.sdk.openadsdk.core.model.hjQ hjq, int i7) {
        Context context = getContext();
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar2 = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        ysVar2.setOrientation(1);
        ysVar2.setGravity(1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, i7 > 0 ? DZJ.ed(context, 12.0f) : 0, 0, 0);
        ysVar2.setBackground(new ZAy(context));
        ysVar.addView(ysVar2, layoutParams);
        uLe ule = new uLe(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(DZJ.ed(context, 70.0f), DZJ.ed(context, 63.0f));
        layoutParams2.setMargins(0, DZJ.ed(context, 24.0f), 0, DZJ.ed(context, 12.0f));
        ysVar2.addView(ule, layoutParams2);
        bindIconData(ule, hjq);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        cjQ.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        cjQ.setEllipsize(truncateAt);
        cjQ.setTextSize(18.0f);
        cjQ.setTextColor(Color.parseColor("#161823"));
        cjQ.setGravity(17);
        cjQ.setTypeface(null, 1);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams3.setMargins(DZJ.ed(context, 56.0f), 0, DZJ.ed(context, 56.0f), 0);
        ysVar2.addView(cjQ, layoutParams3);
        bindTitleData(cjQ, hjq, hjq.gK());
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ2 = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        cjQ2.setSingleLine(true);
        cjQ2.setEllipsize(truncateAt);
        cjQ2.setTextSize(16.0f);
        cjQ2.setTextColor(Color.parseColor("#80161823"));
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams4.setMargins(DZJ.ed(context, 56.0f), DZJ.ed(context, 4.0f), DZJ.ed(context, 56.0f), 0);
        ysVar2.addView(cjQ2, layoutParams4);
        bindDescData(cjQ2, hjq);
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar3 = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        ysVar3.setOrientation(0);
        ysVar3.setGravity(16);
        ysVar2.addView(ysVar3, new FrameLayout.LayoutParams(-2, -2));
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ3 = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        cjQ3.setTextSize(16.0f);
        cjQ3.setTextColor(Color.parseColor("#80161823"));
        ysVar3.addView(cjQ3, new ViewGroup.LayoutParams(-2, -2));
        NJ nj = new NJ(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.leftMargin = DZJ.ed(context, 8.0f);
        ysVar3.addView(nj, layoutParams5);
        DZJ.ZAy(cjQ3, nj, hjq, 18);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ4 = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        cjQ4.setGravity(17);
        cjQ4.setId(520093707);
        cjQ4.setText(hjQ.ZAy(context, "tt_video_download_apk"));
        cjQ4.setTextColor(-1);
        cjQ4.setTextSize(2, 16.0f);
        cjQ4.setBackground(com.bytedance.sdk.openadsdk.utils.par.ZAy(context, "tt_reward_full_video_backup_btn_bg"));
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-1, DZJ.ed(context, 36.0f));
        layoutParams6.setMargins(DZJ.ed(context, 20.0f), DZJ.ed(context, 36.0f), DZJ.ed(context, 20.0f), DZJ.ed(context, 20.0f));
        ysVar2.addView(cjQ4, layoutParams6);
        setDownloadButtonData(cjQ4, hjq, i7);
    }

    private void initSingleCardInTwoCardStyleLandscape(com.bytedance.sdk.openadsdk.core.ys.ys ysVar, com.bytedance.sdk.openadsdk.core.model.hjQ hjq, int i7, int i9) {
        Context context = getContext();
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar2 = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        ysVar2.setOrientation(1);
        ysVar2.setGravity(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.weight = 1.0f;
        if (i7 > 0) {
            layoutParams.setMargins(DZJ.ed(context, 12.0f), 0, 0, 0);
        }
        ysVar2.setBackground(new ZAy(context));
        ysVar.addView(ysVar2, layoutParams);
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar3 = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        ysVar3.setOrientation(0);
        ysVar3.setGravity(48);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = DZJ.ed(context, 20.0f);
        layoutParams2.leftMargin = DZJ.ed(context, 17.0f);
        layoutParams2.rightMargin = DZJ.ed(context, 30.0f);
        ysVar2.addView(ysVar3, layoutParams2);
        uLe ule = new uLe(context);
        ysVar3.addView(ule, new FrameLayout.LayoutParams(DZJ.ed(context, 44.0f), DZJ.ed(context, 44.0f)));
        bindIconData(ule, hjq);
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar4 = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        ysVar4.setOrientation(1);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.leftMargin = DZJ.ed(context, 7.0f);
        ysVar3.addView(ysVar4, layoutParams3);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        cjQ.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        cjQ.setEllipsize(truncateAt);
        cjQ.setTextSize(18.0f);
        cjQ.setTextColor(Color.parseColor("#161823"));
        cjQ.setGravity(8388611);
        cjQ.setTypeface(null, 1);
        ysVar4.addView(cjQ, new FrameLayout.LayoutParams(-1, -2));
        bindTitleData(cjQ, hjq, hjq.gK());
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar5 = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        ysVar5.setOrientation(0);
        ysVar5.setGravity(16);
        ysVar4.addView(ysVar5, new FrameLayout.LayoutParams(-2, -2));
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ2 = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        cjQ2.setTextSize(16.0f);
        cjQ2.setTextColor(Color.parseColor("#80161823"));
        ysVar5.addView(cjQ2, new ViewGroup.LayoutParams(-2, -2));
        NJ nj = new NJ(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.leftMargin = DZJ.ed(context, 8.0f);
        ysVar5.addView(nj, layoutParams4);
        DZJ.ZAy(cjQ2, nj, hjq, 18);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ3 = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        if (i9 == 2) {
            cjQ3.setSingleLine(true);
        } else {
            cjQ3.setLines(2);
        }
        cjQ3.setEllipsize(truncateAt);
        cjQ3.setTextSize(16.0f);
        cjQ3.setTextColor(Color.parseColor("#80161823"));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        int i10 = layoutParams2.leftMargin;
        layoutParams5.rightMargin = i10;
        layoutParams5.leftMargin = i10;
        layoutParams5.topMargin = DZJ.ed(context, 12.0f);
        ysVar2.addView(cjQ3, layoutParams5);
        bindDescData(cjQ3, hjq);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ4 = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        cjQ4.setGravity(17);
        cjQ4.setId(520093707);
        cjQ4.setText(hjQ.ZAy(context, "tt_video_download_apk"));
        cjQ4.setTextColor(-1);
        cjQ4.setTextSize(2, 16.0f);
        cjQ4.setBackground(com.bytedance.sdk.openadsdk.utils.par.ZAy(context, "tt_reward_full_video_backup_btn_bg"));
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-1, DZJ.ed(context, 36.0f));
        layoutParams6.setMargins(DZJ.ed(context, 20.0f), DZJ.ed(context, 22.0f), DZJ.ed(context, 20.0f), DZJ.ed(context, 20.0f));
        ysVar2.addView(cjQ4, layoutParams6);
        setDownloadButtonData(cjQ4, hjq, i7);
    }

    private void initViews() {
        com.bytedance.sdk.openadsdk.activity.CjQ cjQ;
        if (this.mInit) {
            return;
        }
        this.mInit = true;
        if (this.adContext.ed.pOH() && (cjQ = this.adContext.Yh) != null && cjQ.OB() && this.shownAdCount > 1) {
            initOneSlotMultipleAdsLayout();
            return;
        }
        com.bytedance.sdk.openadsdk.core.model.hjQ hjq = this.adContext.ed;
        if (hjq.EuA()) {
            initViewsForVast();
        } else {
            initViewsDefault();
            initData(hjq, this.tvDownload);
        }
    }

    private void initViewsDefault() {
        Context context = getContext();
        boolean z3 = this.adContext.ed.lAz() == 1;
        setBackgroundColor(-16777216);
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        ysVar.setGravity(1);
        ysVar.setOrientation(1);
        FrameLayout.LayoutParams layoutParams = z3 ? new FrameLayout.LayoutParams(-1, -2) : new FrameLayout.LayoutParams(DZJ.ed(context, 327.0f), -2);
        layoutParams.gravity = 17;
        int iEd = DZJ.ed(context, 24.0f);
        layoutParams.rightMargin = iEd;
        layoutParams.leftMargin = iEd;
        addView(ysVar, layoutParams);
        uLe ule = new uLe(context);
        this.ivIcon = ule;
        ule.setBackgroundColor(0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(DZJ.ed(context, 80.0f), DZJ.ed(context, 80.0f));
        layoutParams2.bottomMargin = DZJ.ed(context, 12.0f);
        ysVar.addView(this.ivIcon, layoutParams2);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        this.tvTitle = cjQ;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        cjQ.setEllipsize(truncateAt);
        this.tvTitle.setGravity(17);
        this.tvTitle.setMaxLines(2);
        this.tvTitle.setMaxWidth(DZJ.ed(context, 180.0f));
        this.tvTitle.setTextColor(-1);
        this.tvTitle.setTextSize(2, 24.0f);
        ysVar.addView(this.tvTitle, new LinearLayout.LayoutParams(-1, -2));
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ2 = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        this.tvDesc = cjQ2;
        cjQ2.setEllipsize(truncateAt);
        this.tvDesc.setGravity(17);
        this.tvDesc.setMaxLines(2);
        this.tvDesc.setTextColor(Color.parseColor("#BFFFFFFF"));
        this.tvDesc.setTextSize(2, 16.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = DZJ.ed(context, 8.0f);
        ysVar.addView(this.tvDesc, layoutParams3);
        this.rbScore = new NJ(context, true);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, DZJ.ed(context, 16.0f));
        layoutParams4.topMargin = DZJ.ed(context, 12.0f);
        this.rbScore.setVisibility(8);
        ysVar.addView(this.rbScore, layoutParams4);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ3 = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        this.tvDownload = cjQ3;
        cjQ3.setId(520093707);
        this.tvDownload.setGravity(17);
        this.tvDownload.setText(hjQ.ZAy(context, "tt_video_download_apk"));
        this.tvDownload.setTextColor(-1);
        this.tvDownload.setTextSize(2, 16.0f);
        this.tvDownload.setBackground(com.bytedance.sdk.openadsdk.utils.par.ZAy(context, "tt_reward_full_video_backup_btn_bg"));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, DZJ.ed(context, 44.0f));
        layoutParams5.topMargin = DZJ.ed(context, 54.0f);
        ysVar.addView(this.tvDownload, layoutParams5);
        this.adLogo = PAGLogoView.createPAGLogoViewByMaterial(context, this.adContext.ed);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-2, DZJ.ed(context, 14.0f));
        layoutParams6.gravity = 8388691;
        layoutParams6.leftMargin = DZJ.ed(context, 18.0f);
        if (z3) {
            layoutParams6.bottomMargin = DZJ.ed(context, 61.0f);
        } else {
            layoutParams6.bottomMargin = DZJ.ed(context, 24.0f);
        }
        addView(this.adLogo, layoutParams6);
    }

    private void initViewsForVast() {
        Context context = getContext();
        setBackgroundColor(-16777216);
        com.bytedance.sdk.openadsdk.core.ys.pc pcVar = new com.bytedance.sdk.openadsdk.core.ys.pc(context);
        pcVar.setId(com.bytedance.sdk.openadsdk.utils.NJ.CjQ);
        pcVar.setVisibility(8);
        addView(pcVar, new FrameLayout.LayoutParams(-1, -1));
        View hfi = new com.bytedance.sdk.component.JEb.HFI(context, true);
        hfi.setVisibility(8);
        hfi.setId(com.bytedance.sdk.openadsdk.utils.NJ.JEb);
        addView(hfi, new FrameLayout.LayoutParams(-1, -1));
    }

    private void setDownloadButtonData(com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ, com.bytedance.sdk.openadsdk.core.model.hjQ hjq, int i7) {
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.adContext;
        com.bytedance.sdk.openadsdk.core.ed.ys ysVarZAy = zAy.Ztl.ZAy(zAy, hjq);
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy2 = this.adContext;
        ysVarZAy.ZAy(com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.qQ.ZAy(zAy2.DZJ, zAy2.ys));
        if (i7 != -1) {
            HashMap map = new HashMap();
            int i9 = i7 + 1;
            map.put("ad_show_order", Integer.valueOf(i9));
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ad_show_order", i9);
                map.put("pag_json_data", jSONObject.toString());
            } catch (Throwable unused) {
            }
            ysVarZAy.ZAy(map);
        }
        cjQ.setOnClickListener(ysVarZAy);
        cjQ.setOnTouchListener(ysVarZAy);
        CharSequence charSequenceSl = hjq.sl();
        if (TextUtils.isEmpty(charSequenceSl)) {
            return;
        }
        cjQ.setText(charSequenceSl);
    }

    public void init(com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy) {
        this.adContext = zAy;
        if (zAy.ed.EuA()) {
            initViews();
        }
    }

    public void setShownAdCount(int i7) {
        this.shownAdCount = i7;
    }

    @Override // android.view.View
    public void setVisibility(int i7) {
        super.setVisibility(i7);
        if (i7 == 0) {
            initViews();
        }
    }
}
