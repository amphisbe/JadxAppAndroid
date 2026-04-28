package com.bytedance.sdk.openadsdk.component.reward.view;

import R1.j;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.widget.NJ;
import com.bytedance.sdk.openadsdk.core.widget.uLe;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import java.lang.ref.WeakReference;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ys extends com.bytedance.sdk.openadsdk.core.ys.ys {
    private com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy CjQ;
    private TextView HFI;
    private TextView JXf;
    private NJ ZAy;
    private TextView ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private uLe f18450pc;
    private boolean qQ;
    private TextView ys;

    public static class ZAy implements com.bytedance.sdk.component.ys.NJ {
        private final String JXf;
        private final hjQ ZAy;
        private final String ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private final WeakReference<ImageView> f18451pc;

        public ZAy(ImageView imageView, hjQ hjq, String str, String str2) {
            this.f18451pc = new WeakReference<>(imageView);
            this.ZAy = hjq;
            this.ed = str;
            this.JXf = str2;
        }

        @Override // com.bytedance.sdk.component.ys.NJ
        public void ZAy(com.bytedance.sdk.component.ys.par parVar) {
            Object objEd = parVar.ed();
            if (objEd != null) {
                ImageView imageView = this.f18451pc.get();
                if (objEd instanceof Bitmap) {
                    if (imageView != null) {
                        imageView.setImageBitmap((Bitmap) objEd);
                    }
                } else if (objEd instanceof Drawable) {
                    if (Build.VERSION.SDK_INT >= 28 && j.x(objEd)) {
                        j.h(objEd).start();
                    }
                    if (imageView != null) {
                        imageView.setImageDrawable((Drawable) objEd);
                    }
                }
                com.bytedance.sdk.openadsdk.pc.JXf.ed(this.ZAy, this.JXf, "load_vast_icon_success", (JSONObject) null);
            }
        }

        @Override // com.bytedance.sdk.component.ys.NJ
        public void ZAy(int i7, String str, Throwable th) {
            ZAy(i7, str, this.ed);
        }

        private void ZAy(final int i7, final String str, final String str2) {
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(new com.bytedance.sdk.component.CjQ.CjQ("load_vast_icon_fail") { // from class: com.bytedance.sdk.openadsdk.component.reward.view.ys.ZAy.1
                @Override // java.lang.Runnable
                public void run() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i7);
                        jSONObject.put("description", i7 + ":" + str);
                        jSONObject.put("url", str2);
                    } catch (Throwable unused) {
                    }
                    com.bytedance.sdk.openadsdk.pc.JXf.ed(ZAy.this.ZAy, ZAy.this.JXf, "load_vast_icon_fail", jSONObject);
                }
            });
        }
    }

    public ys(Context context) {
        super(context);
        setOrientation(1);
        setVisibility(8);
        setBackgroundColor(-1);
    }

    private void HFI() {
        Context context = getContext();
        setPadding(DZJ.ed(context, 16.0f), DZJ.ed(context, 16.0f), DZJ.ed(context, 16.0f), DZJ.ed(context, 24.0f));
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        ysVar.setOrientation(0);
        ysVar.setGravity(16);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = DZJ.ed(context, 12.0f);
        addView(ysVar, layoutParams);
        uLe ule = new uLe(context);
        this.f18450pc = ule;
        ule.setBackgroundColor(0);
        this.f18450pc.setId(com.bytedance.sdk.openadsdk.utils.NJ.ed);
        ysVar.addView(this.f18450pc, new LinearLayout.LayoutParams(DZJ.ed(context, 48.0f), DZJ.ed(context, 48.0f)));
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar2 = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        ysVar2.setOrientation(1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.leftMargin = DZJ.ed(context, 12.0f);
        ysVar.addView(ysVar2, layoutParams2);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        this.ys = cjQ;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        cjQ.setEllipsize(truncateAt);
        this.ys.setGravity(16);
        this.ys.setSingleLine(true);
        this.ys.setTextSize(2, 17.0f);
        this.ys.setId(com.bytedance.sdk.openadsdk.utils.NJ.JXf);
        this.ys.setTextColor(-16777216);
        ysVar2.addView(this.ys, new LinearLayout.LayoutParams(-1, -2));
        NJ nj = new NJ(context);
        this.ZAy = nj;
        nj.setId(com.bytedance.sdk.openadsdk.utils.NJ.ys);
        ysVar2.addView(this.ZAy, new LinearLayout.LayoutParams(-2, DZJ.ed(context, 14.0f)));
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ2 = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        this.ed = cjQ2;
        cjQ2.setGravity(17);
        this.ed.setEllipsize(truncateAt);
        this.ed.setSingleLine(true);
        this.ed.setTextColor(-1);
        this.ed.setTextSize(2, 16.0f);
        this.ed.setId(520093705);
        this.ed.setBackground(ZAy(context));
        this.ed.setText(this.CjQ.ed.sl());
        addView(this.ed, new LinearLayout.LayoutParams(-1, DZJ.ed(context, 36.0f)));
    }

    private String getCnOrEnBtnText() {
        return this.CjQ.ed.Ds() != 4 ? "View" : "Install";
    }

    private void pc() {
        this.qQ = true;
        hjQ hjq = this.CjQ.ed;
        int iIXK = hjq.iXK();
        if ((iIXK == 43 || iIXK == 44) && Ztl.ed(hjq)) {
            JXf();
        } else if (this.CjQ.Al == 1) {
            HFI();
        } else {
            ys();
        }
        if (this.ed == null) {
            this.ed = (TextView) this.CjQ.pOH.findViewById(520093705);
        }
        TextView textView = this.ed;
        if (textView != null) {
            textView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.ys.1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i7, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
                    int width = ((ViewGroup) ys.this.ed.getParent()).getWidth();
                    if (width > 0) {
                        ys.this.ed.setMaxWidth((int) (width * 0.45f));
                    }
                }
            });
            if (!hjq.EuA()) {
                this.ed.setText(hjq.TGa() == 3 ? getButtonTextForNewStyleBar() : hjq.sl());
            } else if (hjq.RaE() != null && TextUtils.isEmpty(hjq.RaE().HFI())) {
                DZJ.ZAy((View) this.ed, 8);
            }
        }
        if (this.f18450pc != null && hjq.DX() != null && !TextUtils.isEmpty(hjq.DX().ZAy())) {
            String strZAy = hjq.DX().ZAy();
            if (hjq.EuA()) {
                com.bytedance.sdk.openadsdk.JEb.pc.ZAy(hjq.DX()).JXf(1).ZAy(new com.bytedance.sdk.openadsdk.JEb.ed(hjq, hjq.DX().ZAy(), new ZAy(this.f18450pc, hjq, strZAy, this.CjQ.ys)));
                if (hjq.RaE() != null && hjq.RaE().ed() != null) {
                    hjq.RaE().ed().ed(0L);
                }
            } else {
                com.bytedance.sdk.openadsdk.YF.ed.ed().ZAy(hjq.DX(), this.f18450pc, hjq);
            }
        }
        TextView textView2 = this.ys;
        if (textView2 != null) {
            textView2.setText(hjq.BVN());
        }
        TextView textView3 = this.HFI;
        if (textView3 != null) {
            textView3.setText(ZAy(hjq));
        }
        if (this.JXf != null) {
            String strZJF = Ztl.zJF(this.CjQ.ed);
            if (TextUtils.isEmpty(strZJF)) {
                strZJF = "Play now";
            }
            this.JXf.setText(strZJF);
            this.JXf.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.ys.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (ys.this.CjQ != null) {
                        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy(ys.this.CjQ);
                    }
                }
            });
        }
        NJ nj = this.ZAy;
        if (nj != null) {
            DZJ.ZAy((TextView) null, nj, hjq);
        }
        if (this.CjQ.Al == 2 && hjq.TGa() == 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.ed.getLayoutParams();
            layoutParams.height = DZJ.ed(this.CjQ.bE, 55.0f);
            layoutParams.topMargin = DZJ.ed(this.CjQ.bE, 20.0f);
            this.ed.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) getLayoutParams();
            layoutParams2.bottomMargin = DZJ.ed(this.CjQ.bE, 12.0f);
            setLayoutParams(layoutParams2);
        }
        ed();
    }

    private void ys() {
        setOrientation(0);
        setGravity(16);
        Context context = getContext();
        setPadding(DZJ.ed(context, 16.0f), DZJ.ed(context, 12.0f), DZJ.ed(context, 16.0f), DZJ.ed(context, 12.0f));
        uLe ule = new uLe(context);
        this.f18450pc = ule;
        ule.setBackgroundColor(0);
        this.f18450pc.setId(com.bytedance.sdk.openadsdk.utils.NJ.ed);
        addView(this.f18450pc, new LinearLayout.LayoutParams(DZJ.ed(context, 48.0f), DZJ.ed(context, 48.0f)));
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        ysVar.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.leftMargin = DZJ.ed(context, 12.0f);
        layoutParams.weight = 1.0f;
        addView(ysVar, layoutParams);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        this.ys = cjQ;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        cjQ.setEllipsize(truncateAt);
        this.ys.setGravity(16);
        this.ys.setSingleLine(true);
        this.ys.setTextSize(2, 17.0f);
        this.ys.setId(com.bytedance.sdk.openadsdk.utils.NJ.JXf);
        this.ys.setTextColor(-16777216);
        ysVar.addView(this.ys, new LinearLayout.LayoutParams(-1, -2));
        NJ nj = new NJ(context);
        this.ZAy = nj;
        nj.setId(com.bytedance.sdk.openadsdk.utils.NJ.ys);
        ysVar.addView(this.ZAy, new LinearLayout.LayoutParams(-2, DZJ.ed(context, 14.0f)));
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ2 = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        this.ed = cjQ2;
        cjQ2.setGravity(17);
        this.ed.setEllipsize(truncateAt);
        this.ed.setSingleLine(true);
        this.ed.setTextColor(-1);
        this.ed.setTextSize(2, 16.0f);
        this.ed.setId(520093705);
        this.ed.setBackground(ZAy(context));
        this.ed.setText(this.CjQ.ed.sl());
        addView(this.ed, new LinearLayout.LayoutParams(DZJ.ed(context, 164.0f), DZJ.ed(context, 36.0f)));
    }

    public void JXf() {
        Context context = getContext();
        int iEd = DZJ.ed(context, 12.0f);
        setPadding(iEd, iEd, iEd, iEd);
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        ysVar.setOrientation(0);
        ysVar.setGravity(16);
        addView(ysVar, layoutParams);
        uLe ule = new uLe(context);
        this.f18450pc = ule;
        ule.setBackgroundColor(0);
        this.f18450pc.setId(com.bytedance.sdk.openadsdk.utils.NJ.ed);
        ysVar.addView(this.f18450pc, new LinearLayout.LayoutParams(DZJ.ed(context, 54.0f), DZJ.ed(context, 54.0f)));
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar2 = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        ysVar2.setOrientation(1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.leftMargin = DZJ.ed(context, 12.0f);
        ysVar.addView(ysVar2, layoutParams2);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        this.ys = cjQ;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        cjQ.setEllipsize(truncateAt);
        this.ys.setGravity(16);
        this.ys.setSingleLine(true);
        this.ys.setTextSize(2, 17.0f);
        this.ys.setId(com.bytedance.sdk.openadsdk.utils.NJ.JXf);
        this.ys.setTextColor(-16777216);
        ysVar2.addView(this.ys, new LinearLayout.LayoutParams(-1, -2));
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ2 = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        this.HFI = cjQ2;
        cjQ2.setTextColor(-16777216);
        this.HFI.setTextSize(2, 13.0f);
        this.HFI.setMaxLines(2);
        this.HFI.setAlpha(0.8f);
        this.HFI.setEllipsize(truncateAt);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = DZJ.ed(context, 4.0f);
        ysVar2.addView(this.HFI, layoutParams3);
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar3 = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.topMargin = DZJ.ed(context, 12.0f);
        ysVar3.setOrientation(0);
        addView(ysVar3, layoutParams4);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ3 = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        this.JXf = cjQ3;
        cjQ3.setGravity(17);
        this.JXf.setEllipsize(truncateAt);
        this.JXf.setSingleLine(true);
        this.JXf.setTextColor(-16777216);
        this.JXf.setTextSize(2, 16.0f);
        this.JXf.setBackground(ed(context));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, DZJ.ed(context, 36.0f), 1.0f);
        layoutParams5.rightMargin = DZJ.ed(context, 3.0f);
        ysVar3.addView(this.JXf, layoutParams5);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ4 = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        this.ed = cjQ4;
        cjQ4.setGravity(17);
        this.ed.setEllipsize(truncateAt);
        this.ed.setSingleLine(true);
        this.ed.setTextColor(-1);
        this.ed.setTextSize(2, 16.0f);
        this.ed.setId(520093705);
        this.ed.setBackground(JXf(context));
        this.ed.setText(this.CjQ.ed.sl());
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(0, DZJ.ed(context, 36.0f), 1.0f);
        layoutParams6.leftMargin = DZJ.ed(context, 3.0f);
        ysVar3.addView(this.ed, layoutParams6);
    }

    public String getButtonTextForNewStyleBar() {
        boolean zEquals;
        String strSl;
        String strJXf = pOH.JXf(this.CjQ.bE);
        if (strJXf == null) {
            strJXf = "";
        }
        try {
            zEquals = strJXf.equals(Locale.ENGLISH.getLanguage());
        } catch (Throwable unused) {
            zEquals = false;
        }
        if (TextUtils.isEmpty(this.CjQ.ed.sl())) {
            strSl = this.CjQ.ed.Ds() != 4 ? "View" : "Install";
        } else {
            strSl = this.CjQ.ed.sl();
            if (strSl == null || !pOH.HFI(strSl) || strSl.length() <= 2) {
                if (strSl != null && !pOH.HFI(strSl) && strSl.length() > 7 && zEquals) {
                    strSl = getCnOrEnBtnText();
                }
            } else if (zEquals) {
                strSl = getCnOrEnBtnText();
            }
        }
        if (zEquals && !pOH.HFI(strSl)) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.ed.getLayoutParams();
            layoutParams.bottomMargin = DZJ.ed(this.CjQ.bE, 4.0f);
            this.ed.setLayoutParams(layoutParams);
        }
        return strSl;
    }

    @Override // android.view.View
    public void setVisibility(int i7) {
        super.setVisibility(i7);
        if (i7 != 0 || this.qQ) {
            return;
        }
        pc();
    }

    private String ZAy(hjQ hjq) {
        return !TextUtils.isEmpty(hjq.BVN()) ? hjq.BVN() : !TextUtils.isEmpty(hjq.Uw()) ? hjq.Uw() : "";
    }

    public void ed() {
        com.bytedance.sdk.openadsdk.core.ed.ys ysVarYs = this.CjQ.Ztl.ys();
        final com.bytedance.sdk.openadsdk.core.ed.ed edVarPc = this.CjQ.Ztl.pc();
        final hjQ hjq = this.CjQ.ed;
        if (hjq.igG() == null) {
            return;
        }
        if (hjq.TGa() != 5 && this.ed != null) {
            if (hjq.igG().ys) {
                this.ed.setOnClickListener(ysVarYs);
                this.ed.setOnTouchListener(ysVarYs);
            } else {
                this.ed.setOnClickListener(edVarPc);
            }
        }
        if (hjq.TGa() == 1) {
            if (!hjq.igG().ZAy) {
                DZJ.ZAy((View) this, (View.OnClickListener) edVarPc, "TTBaseVideoActivity#mRlDownloadBar");
                this.ys.setOnClickListener(edVarPc);
                this.ZAy.setOnClickListener(edVarPc);
                this.f18450pc.setOnClickListener(edVarPc);
                return;
            }
            DZJ.ZAy((View) this, (View.OnClickListener) ysVarYs, "TTBaseVideoActivity#mRlDownloadBar");
            DZJ.ZAy((View) this, (View.OnTouchListener) ysVarYs, "TTBaseVideoActivity#mRlDownloadBar");
            this.ys.setOnClickListener(ysVarYs);
            this.ys.setOnTouchListener(ysVarYs);
            this.ZAy.setOnClickListener(ysVarYs);
            this.ZAy.setOnTouchListener(ysVarYs);
            this.f18450pc.setOnClickListener(ysVarYs);
            this.f18450pc.setOnTouchListener(ysVarYs);
            return;
        }
        if (hjq.TGa() != 5) {
            if (!hjq.igG().JXf) {
                DZJ.ZAy((View) this, (View.OnClickListener) edVarPc, "TTBaseVideoActivity#mRlDownloadBar");
                return;
            } else {
                DZJ.ZAy((View) this, (View.OnClickListener) ysVarYs, "TTBaseVideoActivity#mRlDownloadBar");
                DZJ.ZAy((View) this, (View.OnTouchListener) ysVarYs, "TTBaseVideoActivity#mRlDownloadBar");
                return;
            }
        }
        String str = "VAST_ICON";
        if (!hjq.igG().ys) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.ys.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    View.OnClickListener onClickListener2 = edVarPc;
                    if (onClickListener2 != null) {
                        onClickListener2.onClick(view);
                    }
                    if (view == null || !"VAST_ICON".equals(view.getTag(570425345))) {
                        if (hjq.RaE() != null) {
                            hjq.RaE().ZAy().qQ(ys.this.CjQ.hjQ.QgL());
                        }
                    } else {
                        if (hjq.RaE() == null || hjq.RaE().ed() == null) {
                            return;
                        }
                        hjq.RaE().ed().ZAy(ys.this.CjQ.hjQ.QgL());
                    }
                }
            };
            TextView textView = this.ed;
            if (textView != null) {
                textView.setOnClickListener(onClickListener);
            }
            TextView textView2 = this.ys;
            if (textView2 != null && !TextUtils.isEmpty(textView2.getText())) {
                this.ys.setOnClickListener(onClickListener);
            }
            uLe ule = this.f18450pc;
            if (ule != null) {
                ule.setTag(570425345, "VAST_ICON");
                this.f18450pc.setOnClickListener(edVarPc);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.core.ed.qQ qQVar = new com.bytedance.sdk.openadsdk.core.ed.qQ("VAST_ACTION_BUTTON", hjq.RaE(), ysVarYs) { // from class: com.bytedance.sdk.openadsdk.component.reward.view.ys.3
        };
        com.bytedance.sdk.openadsdk.core.ed.qQ qQVar2 = new com.bytedance.sdk.openadsdk.core.ed.qQ(str, hjq.RaE(), ysVarYs) { // from class: com.bytedance.sdk.openadsdk.component.reward.view.ys.4
        };
        TextView textView3 = this.ed;
        if (textView3 != null) {
            textView3.setOnClickListener(qQVar);
            this.ed.setOnTouchListener(qQVar);
        }
        uLe ule2 = this.f18450pc;
        if (ule2 != null) {
            ule2.setOnClickListener(qQVar2);
            this.f18450pc.setOnTouchListener(qQVar2);
        }
        TextView textView4 = this.ys;
        if (textView4 == null || TextUtils.isEmpty(textView4.getText())) {
            return;
        }
        this.ys.setOnClickListener(qQVar);
        this.ys.setOnTouchListener(qQVar);
    }

    public void ZAy() {
        Keyframe keyframeOfFloat = Keyframe.ofFloat(0.0f, 0.0f);
        Keyframe keyframeOfFloat2 = Keyframe.ofFloat(0.65f, 1.0f);
        Keyframe keyframeOfFloat3 = Keyframe.ofFloat(0.765f, 0.9f);
        Keyframe keyframeOfFloat4 = Keyframe.ofFloat(0.88f, 1.0f);
        Keyframe keyframeOfFloat5 = Keyframe.ofFloat(0.95f, 0.95f);
        Keyframe keyframeOfFloat6 = Keyframe.ofFloat(1.0f, 1.0f);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this, PropertyValuesHolder.ofKeyframe("scaleX", keyframeOfFloat, keyframeOfFloat2, keyframeOfFloat3, keyframeOfFloat4, keyframeOfFloat5, keyframeOfFloat6), PropertyValuesHolder.ofKeyframe("scaleY", keyframeOfFloat, keyframeOfFloat2, keyframeOfFloat3, keyframeOfFloat4, keyframeOfFloat5, keyframeOfFloat6));
        objectAnimatorOfPropertyValuesHolder.setDuration(1000L);
        objectAnimatorOfPropertyValuesHolder.start();
    }

    public void ZAy(com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy) {
        this.CjQ = zAy;
        if (zAy.ed.TGa() == 1) {
            pc();
        }
    }

    private static Drawable ZAy(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#1A73E8"));
        gradientDrawable.setCornerRadius(DZJ.ed(context, 18.0f));
        return gradientDrawable;
    }

    private static Drawable ed(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#000000"));
        gradientDrawable.setAlpha(30);
        gradientDrawable.setCornerRadius(DZJ.ed(context, 8.0f));
        return gradientDrawable;
    }

    private static Drawable JXf(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#FE2C55"));
        gradientDrawable.setCornerRadius(DZJ.ed(context, 8.0f));
        return gradientDrawable;
    }
}
