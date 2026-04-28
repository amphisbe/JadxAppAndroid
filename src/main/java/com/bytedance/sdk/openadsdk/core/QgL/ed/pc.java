package com.bytedance.sdk.openadsdk.core.QgL.ed;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.os.Message;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.uH;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.core.widget.YF;
import com.bytedance.sdk.openadsdk.core.widget.blP;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.NJ;
import com.bytedance.sdk.openadsdk.utils.par;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class pc extends ys {
    private TextView Al;
    private ImageView Bc;
    private TextView DZJ;
    private TextView Dh;
    private TextView Dvk;
    private final int Gse;

    /* JADX INFO: renamed from: Ka, reason: collision with root package name */
    private int f18496Ka;
    private final Rect MG;
    private TextView NK;
    private ImageView OB;
    private final Rect RUe;
    private View RW;
    private ColorStateList Re;
    private final View.OnTouchListener TGa;
    private View XC;
    private final YF Yh;
    private boolean Zei;
    private ImageView Zv;
    private final int aM;
    private TextView bE;
    private final Rect bhT;
    private boolean bkN;
    private final Rect cA;
    private ColorStateList gMv;
    private int gon;
    private ImageView iXK;
    private float igG;
    private int jPh;
    private final Rect ju;
    private int mtK;
    private int nEt;
    private float pNG;
    private View pOH;
    private float pf;
    private final uH qld;
    private ColorStateList qzz;
    private float tbb;
    private float th;
    private SeekBar uk;
    private TextView yZ;
    private int zEM;

    public pc(Context context, ViewGroup viewGroup, boolean z3, int i7, hjQ hjq, com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf, boolean z7) {
        super(context, viewGroup, z3, i7, hjq, jXf, z7);
        this.qld = new uH(this);
        this.bkN = false;
        this.Zei = false;
        this.gon = 0;
        this.mtK = 0;
        this.zEM = 0;
        this.f18496Ka = 0;
        this.nEt = 0;
        this.cA = new Rect();
        this.ju = new Rect();
        this.jPh = 0;
        this.TGa = new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.QgL.ed.pc.7
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 2) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                } else if (actionMasked == 3) {
                    view.getParent().requestDisallowInterceptTouchEvent(false);
                }
                return false;
            }
        };
        this.MG = new Rect();
        this.bhT = new Rect();
        this.RUe = new Rect();
        this.Vgq = uLe.ZAy().getApplicationContext();
        pc(z7);
        this.JXf = viewGroup;
        this.nZD = z3;
        YF yf = new YF(this);
        this.Yh = yf;
        yf.ZAy(this.nZD);
        DisplayMetrics displayMetrics = this.Vgq.getResources().getDisplayMetrics();
        this.aM = displayMetrics.widthPixels;
        this.Gse = displayMetrics.heightPixels;
        this.ycf = i7;
        this.gp = jXf;
        this.zJF = hjq;
        pc(8);
        ZAy(context, this.JXf);
        pc();
        QgL();
    }

    private void Vgq() {
        TextView textView = this.Al;
        if (textView != null) {
            textView.setTextSize(0, this.igG);
            ColorStateList colorStateList = this.qzz;
            if (colorStateList != null) {
                this.Al.setTextColor(colorStateList);
            }
            this.Al.setAlpha(this.pNG);
            this.Al.setShadowLayer(DZJ.ed(this.Vgq, 1.0f), 0.0f, 0.0f, com.bytedance.sdk.component.utils.hjQ.qQ(this.Vgq, "tt_72000000"));
            TextView textView2 = this.Al;
            Rect rect = this.MG;
            DZJ.ZAy(textView2, rect.left, rect.top, rect.right, rect.bottom);
        }
        TextView textView3 = this.Dh;
        if (textView3 != null) {
            textView3.setTextSize(0, this.pf);
            ColorStateList colorStateList2 = this.gMv;
            if (colorStateList2 != null) {
                this.Dh.setTextColor(colorStateList2);
            }
            this.Dh.setAlpha(this.tbb);
            this.Dh.setShadowLayer(DZJ.ed(this.Vgq, 1.0f), 0.0f, 0.0f, com.bytedance.sdk.component.utils.hjQ.qQ(this.Vgq, "tt_72000000"));
            TextView textView4 = this.Dh;
            Rect rect2 = this.bhT;
            DZJ.ZAy(textView4, rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
        ImageView imageView = this.iXK;
        if (imageView != null) {
            Rect rect3 = this.RUe;
            DZJ.ZAy(imageView, rect3.left, rect3.top, rect3.right, rect3.bottom);
        }
        ImageView imageView2 = this.iXK;
        if (imageView2 != null) {
            imageView2.setImageDrawable(com.bytedance.sdk.component.utils.hjQ.JXf(this.Vgq, "tt_enlarge_video"));
        }
        TextView textView5 = this.NK;
        if (textView5 != null) {
            ColorStateList colorStateList3 = this.Re;
            if (colorStateList3 != null) {
                textView5.setTextColor(colorStateList3);
            }
            this.NK.setAlpha(this.th);
            TextView textView6 = this.NK;
            Rect rect4 = this.bhT;
            DZJ.ZAy(textView6, rect4.left, rect4.top, rect4.right, rect4.bottom);
        }
        View view = this.pOH;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = this.jPh;
            this.pOH.setLayoutParams(layoutParams);
            this.pOH.setBackground(par.ZAy(this.Vgq, "tt_video_black_desc_gradient"));
        }
        ed(false, true);
    }

    private void zJF() {
        DisplayMetrics displayMetrics = this.Vgq.getResources().getDisplayMetrics();
        TextView textView = this.Al;
        if (textView != null) {
            this.igG = textView.getTextSize();
            this.Al.setTextSize(2, 14.0f);
            ColorStateList textColors = this.Al.getTextColors();
            this.qzz = textColors;
            if (textColors != null) {
                this.Al.setTextColor(-1);
            }
            this.pNG = this.Al.getAlpha();
            this.Al.setAlpha(0.85f);
            this.Al.setShadowLayer(0.0f, DZJ.ed(this.Vgq, 0.5f), DZJ.ed(this.Vgq, 0.5f), com.bytedance.sdk.component.utils.hjQ.qQ(this.Vgq, "tt_b2000000"));
            ViewGroup.LayoutParams layoutParams = this.Al.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                this.MG.set(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                DZJ.ZAy(this.Al, (int) TypedValue.applyDimension(1, 16.0f, displayMetrics), this.MG.top, (int) TypedValue.applyDimension(1, 14.0f, displayMetrics), this.MG.bottom);
            }
        }
        TextView textView2 = this.Dh;
        if (textView2 != null) {
            this.pf = textView2.getTextSize();
            this.Dh.setTextSize(2, 14.0f);
            ColorStateList textColors2 = this.Dh.getTextColors();
            this.gMv = textColors2;
            if (textColors2 != null) {
                this.Dh.setTextColor(-1);
            }
            this.tbb = this.Dh.getAlpha();
            this.Dh.setAlpha(0.85f);
            this.Dh.setShadowLayer(0.0f, DZJ.ed(this.Vgq, 0.5f), DZJ.ed(this.Vgq, 0.5f), com.bytedance.sdk.component.utils.hjQ.qQ(this.Vgq, "tt_b2000000"));
            ViewGroup.LayoutParams layoutParams2 = this.Dh.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                this.bhT.set(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
                TextView textView3 = this.Dh;
                int iApplyDimension = (int) TypedValue.applyDimension(1, 14.0f, displayMetrics);
                Rect rect = this.bhT;
                DZJ.ZAy(textView3, iApplyDimension, rect.top, rect.right, rect.bottom);
            }
        }
        ImageView imageView = this.iXK;
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
            if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                this.RUe.set(marginLayoutParams3.leftMargin, marginLayoutParams3.topMargin, marginLayoutParams3.rightMargin, marginLayoutParams3.bottomMargin);
                ImageView imageView2 = this.iXK;
                Rect rect2 = this.RUe;
                DZJ.ZAy(imageView2, rect2.left, rect2.top, (int) TypedValue.applyDimension(1, 16.0f, displayMetrics), this.RUe.bottom);
            }
        }
        ImageView imageView3 = this.iXK;
        if (imageView3 != null) {
            imageView3.setImageDrawable(com.bytedance.sdk.component.utils.hjQ.JXf(this.Vgq, "tt_shrink_fullscreen"));
        }
        TextView textView4 = this.NK;
        if (textView4 != null) {
            ColorStateList textColors3 = textView4.getTextColors();
            this.Re = textColors3;
            if (textColors3 != null) {
                this.NK.setTextColor(-1);
            }
            this.th = this.NK.getAlpha();
            this.NK.setAlpha(0.85f);
            ViewGroup.LayoutParams layoutParams4 = this.NK.getLayoutParams();
            if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
                this.ju.set(marginLayoutParams4.leftMargin, marginLayoutParams4.topMargin, marginLayoutParams4.rightMargin, marginLayoutParams4.bottomMargin);
                TextView textView5 = this.NK;
                int iApplyDimension2 = (int) TypedValue.applyDimension(1, 1.0f, displayMetrics);
                Rect rect3 = this.bhT;
                DZJ.ZAy(textView5, iApplyDimension2, rect3.top, rect3.right, rect3.bottom);
            }
        }
        View view = this.pOH;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams5 = view.getLayoutParams();
            this.jPh = layoutParams5.height;
            layoutParams5.height = (int) TypedValue.applyDimension(1, 49.0f, displayMetrics);
            this.pOH.setLayoutParams(layoutParams5);
            this.pOH.setBackgroundResource(com.bytedance.sdk.component.utils.hjQ.pc(this.Vgq, "tt_shadow_fullscreen_top"));
        }
        ed(false, true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.ys
    public void CjQ() {
        DZJ.ys(this.HFI);
        DZJ.ys(this.XC);
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.ys
    public void HFI() {
        this.qld.removeMessages(1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.ys
    public void JEb() {
        this.uk.setProgress(0);
        this.uk.setSecondaryProgress(0);
        this.Dh.setText(com.bytedance.sdk.component.utils.hjQ.ZAy(this.Vgq, "tt_00_00"));
        this.Al.setText(com.bytedance.sdk.component.utils.hjQ.ZAy(this.Vgq, "tt_00_00"));
        pc(8);
        if (ycf()) {
            this.f18497pc.setVisibility(8);
        }
        ImageView imageView = this.CjQ;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        pc(8);
        DZJ.ZAy(this.RW, 8);
        DZJ.ZAy(this.cMH, 8);
        DZJ.ZAy((View) this.par, 8);
        DZJ.ZAy(this.QgL, 8);
        DZJ.ZAy((View) this.TH, 8);
        DZJ.ZAy((View) this.bzE, 8);
        DZJ.ZAy((View) this.GEA, 8);
        blP blp = this.uH;
        if (blp != null) {
            blp.ZAy(true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.ys
    public void JXf(boolean z3) {
        TextView textView = this.DZJ;
        if (textView != null) {
            DZJ.ZAy((View) textView, (!this.nZD && z3) ? 0 : 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.ys, com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ed
    public /* bridge */ /* synthetic */ void ZAy(Object obj, WeakReference weakReference, boolean z3) {
        ZAy((hjQ) obj, (WeakReference<Context>) weakReference, z3);
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.ys, com.bytedance.sdk.openadsdk.core.widget.blP.ed
    public boolean cMH() {
        return this.bkN;
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.ys
    public void ed(boolean z3) {
        int i7 = cMH() ? this.Gse : this.uLe;
        int iEd = cMH() ? this.aM : this.YF;
        if (this.VN <= 0 || this.blP <= 0 || i7 <= 0) {
            return;
        }
        if (!nZD() && !cMH() && (this.ycf & 8) != 8) {
            iEd = DZJ.ed(this.Vgq, 228.0f);
        }
        int i9 = this.blP;
        int i10 = this.VN;
        int i11 = (int) (i10 * ((i7 * 1.0f) / i9));
        if (i11 > iEd) {
            i7 = (int) (i9 * ((iEd * 1.0f) / i10));
        } else {
            iEd = i11;
        }
        if (!z3 && !cMH()) {
            i7 = this.uLe;
            iEd = this.YF;
        }
        this.f18497pc.ZAy(i7, iEd);
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.ys, com.bytedance.sdk.openadsdk.core.widget.blP.ed
    public void par() {
        ZAy(true, false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.ys
    public void pc() {
        super.pc();
        this.Yh.ZAy(this.JXf);
        DZJ.ZAy((View) this.OB, (this.nZD || (this.ycf & 1) == 1) ? 8 : 0);
        this.OB.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.QgL.ed.pc.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (pc.this.NJ()) {
                    pc pcVar = pc.this;
                    pcVar.Ztl.JXf(pcVar, view);
                }
            }
        });
        DZJ.ZAy((View) this.Dvk, (!this.nZD || (this.ycf & 2) == 2) ? 0 : 8);
        this.Dvk.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.QgL.ed.pc.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (pc.this.NJ()) {
                    pc pcVar = pc.this;
                    pcVar.Ztl.pc(pcVar, view);
                }
            }
        });
        this.Bc.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.QgL.ed.pc.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (pc.this.NJ()) {
                    pc pcVar = pc.this;
                    pcVar.Ztl.ys(pcVar, view);
                }
            }
        });
        this.Zv.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.QgL.ed.pc.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                pc.this.ed(false, true);
                pc.this.CjQ();
                pc.this.qQ();
                pc.this.NJ();
            }
        });
        this.iXK.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.QgL.ed.pc.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (pc.this.NJ()) {
                    pc pcVar = pc.this;
                    pcVar.Ztl.ed(pcVar, view);
                }
            }
        });
        this.uk.setThumbOffset(0);
        this.uk.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.QgL.ed.pc.6
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i7, boolean z3) {
                if (pc.this.NJ()) {
                    pc pcVar = pc.this;
                    pcVar.Ztl.ZAy(pcVar, i7, z3);
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
                if (!pc.this.bkN && pc.this.Vgq != null) {
                    seekBar.setThumb(par.ZAy(uLe.ZAy(), "tt_seek_thumb_press"));
                }
                if (pc.this.NJ()) {
                    seekBar.setThumbOffset(0);
                    pc pcVar = pc.this;
                    pcVar.Ztl.ed(pcVar, seekBar.getProgress());
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                if (!pc.this.bkN && pc.this.Vgq != null) {
                    seekBar.setThumb(par.ZAy(uLe.ZAy(), "tt_seek_thumb_normal"));
                }
                if (pc.this.NJ()) {
                    seekBar.setThumbOffset(0);
                    pc pcVar = pc.this;
                    pcVar.Ztl.ZAy(pcVar, seekBar.getProgress());
                }
            }
        });
        this.uk.setOnTouchListener(this.TGa);
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.ys
    public void qQ() {
        hjQ hjq;
        DZJ.HFI(this.HFI);
        DZJ.HFI(this.qQ);
        DZJ.ys(this.XC);
        if (this.CjQ != null && (hjq = this.zJF) != null && hjq.JA() != null && this.zJF.JA().cMH() != null) {
            DZJ.HFI(this.CjQ);
            com.bytedance.sdk.openadsdk.YF.ed.ed().ZAy(this.zJF.JA().cMH(), this.zJF.JA().JXf(), this.zJF.JA().ed(), this.CjQ, this.zJF);
        }
        if (this.ys.getVisibility() == 0) {
            DZJ.ZAy((View) this.ys, 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.ys
    public void ys() {
        this.qld.removeMessages(1);
        this.qld.sendMessageDelayed(this.qld.obtainMessage(1), 2000L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.ys
    public void ZAy(Context context, View view) {
        super.ZAy(context, view);
        this.Dvk = (TextView) view.findViewById(NJ.VR);
        this.OB = (ImageView) view.findViewById(NJ.sSc);
        this.pOH = view.findViewById(NJ.CyS);
        this.Bc = (ImageView) view.findViewById(NJ.aB);
        this.DZJ = (TextView) view.findViewById(NJ.as);
        this.NK = (TextView) view.findViewById(NJ.OQ);
        this.bE = (TextView) view.findViewById(NJ.Uw);
        this.XC = view.findViewById(NJ.DX);
        this.Zv = (ImageView) view.findViewById(NJ.Wml);
        TextView textView = (TextView) view.findViewById(NJ.qOE);
        this.yZ = textView;
        textView.setText(com.bytedance.sdk.component.utils.hjQ.ZAy(context, "tt_video_retry_des_txt"));
        this.uk = (SeekBar) view.findViewById(NJ.dsM);
        this.Dh = (TextView) view.findViewById(NJ.Pq);
        this.Al = (TextView) view.findViewById(NJ.MQh);
        this.RW = view.findViewById(NJ.sl);
        this.iXK = (ImageView) view.findViewById(NJ.INq);
        this.JEb = view.findViewById(NJ.Zj);
    }

    private void ys(boolean z3) {
        if (z3) {
            zJF();
        } else {
            Vgq();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.ys
    public void ed(ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        if (viewGroup == null || (viewGroup2 = this.JXf) == null || !(viewGroup2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        this.bkN = false;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.JXf.getLayoutParams();
        marginLayoutParams.width = this.zEM;
        marginLayoutParams.height = this.f18496Ka;
        marginLayoutParams.leftMargin = this.mtK;
        marginLayoutParams.topMargin = this.gon;
        this.JXf.setLayoutParams(marginLayoutParams);
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.addRule(3, this.nEt);
            viewGroup.setLayoutParams(layoutParams2);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            Rect rect = this.cA;
            DZJ.ZAy(viewGroup, rect.left, rect.top, rect.right, rect.bottom);
        }
        ed(true);
        this.iXK.setImageDrawable(com.bytedance.sdk.component.utils.hjQ.JXf(this.Vgq, "tt_enlarge_video"));
        this.uk.setThumb(par.ZAy(this.Vgq, "tt_seek_thumb_normal"));
        this.uk.setThumbOffset(0);
        com.bykv.vk.openvk.ZAy.ZAy.ed.pc.ZAy.ZAy((View) this.JXf, true);
        ys(this.bkN);
        DZJ.ZAy(this.pOH, 8);
        if ((this.ycf & 2) == 2) {
            DZJ.ZAy((View) this.Dvk, 0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.ys
    public void ZAy(String str) {
        TextView textView = this.DZJ;
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = this.NK;
        if (textView2 != null) {
            textView2.setText(str);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.ys
    public void ZAy(int i7) {
        View view = this.RW;
        if (view == null || view.getVisibility() != 0) {
            this.uk.setProgress(i7);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.ys
    public void ZAy(long j, long j9) {
        this.Dh.setText(com.bykv.vk.openvk.ZAy.ZAy.ed.pc.ZAy.ZAy(j9));
        this.Al.setText(com.bykv.vk.openvk.ZAy.ZAy.ed.pc.ZAy.ZAy(j));
        this.uk.setProgress(com.bykv.vk.openvk.ZAy.ZAy.ed.pc.ZAy.ZAy(j, j9));
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.ys, com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ed
    public void ZAy() {
        ZAy(false, this.nZD);
        blP();
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.ys
    public void ZAy(long j) {
        this.Al.setText(com.bykv.vk.openvk.ZAy.ZAy.ed.pc.ZAy.ZAy(j));
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.ys
    public void ZAy(hjQ hjq, WeakReference<Context> weakReference, boolean z3) {
        String strUw;
        String strZAy;
        hjQ hjq2;
        if (hjq == null) {
            return;
        }
        ZAy(this.JXf, uLe.ZAy());
        ZAy(false, this.nZD);
        DZJ.ZAy(this.cMH, 0);
        DZJ.ZAy((View) this.par, 0);
        DZJ.ZAy(this.QgL, 0);
        if (this.par != null && (hjq2 = this.zJF) != null && hjq2.JA() != null && this.zJF.JA().cMH() != null) {
            com.bytedance.sdk.openadsdk.YF.ed.ed().ZAy(this.zJF.JA().cMH(), this.zJF.JA().JXf(), this.zJF.JA().ed(), this.par, this.zJF);
        }
        if (!TextUtils.isEmpty(hjq.gK())) {
            strUw = hjq.gK();
        } else if (!TextUtils.isEmpty(hjq.BVN())) {
            strUw = hjq.BVN();
        } else if (!TextUtils.isEmpty(hjq.Uw())) {
            strUw = hjq.Uw();
        } else {
            strUw = "";
        }
        hjQ hjq3 = this.zJF;
        if (hjq3 != null && hjq3.DX() != null && this.zJF.DX().ZAy() != null) {
            DZJ.ZAy((View) this.TH, 0);
            DZJ.ZAy((View) this.bzE, 4);
            if (this.TH != null) {
                com.bytedance.sdk.openadsdk.YF.ed.ed().ZAy(this.zJF.DX(), this.TH, hjq);
                this.TH.setOnClickListener(this.ms);
                this.TH.setOnTouchListener(this.ms);
            }
        } else if (!TextUtils.isEmpty(strUw)) {
            DZJ.ZAy((View) this.TH, 4);
            DZJ.ZAy((View) this.bzE, 0);
            TextView textView = this.bzE;
            if (textView != null) {
                textView.setText(strUw.substring(0, 1));
                this.bzE.setOnClickListener(this.ms);
                this.bzE.setOnTouchListener(this.ms);
            }
        }
        if (this.GEA != null && !TextUtils.isEmpty(strUw)) {
            this.GEA.setText(strUw);
        }
        DZJ.ZAy((View) this.GEA, 0);
        DZJ.ZAy((View) this.NJ, 0);
        int iDs = hjq.Ds();
        if (iDs == 4) {
            strZAy = com.bytedance.sdk.component.utils.hjQ.ZAy(this.Vgq, "tt_video_download_apk");
        } else if (iDs != 5) {
            strZAy = com.bytedance.sdk.component.utils.hjQ.ZAy(this.Vgq, "tt_video_mobile_go_detail");
        } else {
            strZAy = com.bytedance.sdk.component.utils.hjQ.ZAy(this.Vgq, "tt_video_dial_phone");
        }
        TextView textView2 = this.NJ;
        if (textView2 != null) {
            textView2.setText(strZAy);
            this.NJ.setOnClickListener(this.ms);
            this.NJ.setOnTouchListener(this.ms);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.ys
    public boolean ed(int i7) {
        SeekBar seekBar = this.uk;
        return seekBar != null && i7 > seekBar.getSecondaryProgress();
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.ys
    public void ZAy(ViewGroup viewGroup) {
        if (viewGroup != null && (this.JXf.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            this.bkN = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.JXf.getLayoutParams();
            this.mtK = marginLayoutParams.leftMargin;
            this.gon = marginLayoutParams.topMargin;
            this.zEM = marginLayoutParams.width;
            this.f18496Ka = marginLayoutParams.height;
            marginLayoutParams.width = -1;
            marginLayoutParams.height = -1;
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.leftMargin = 0;
            this.JXf.setLayoutParams(marginLayoutParams);
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                int[] rules = layoutParams2.getRules();
                this.nEt = rules.length > 0 ? rules[3] : 0;
                layoutParams2.addRule(3, 0);
                viewGroup.setLayoutParams(layoutParams2);
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
                this.cA.set(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
                DZJ.ZAy(viewGroup, 0, 0, 0, 0);
            }
            ed(true);
            this.iXK.setImageDrawable(com.bytedance.sdk.component.utils.hjQ.JXf(this.Vgq, "tt_shrink_video"));
            this.uk.setThumb(par.ZAy(this.Vgq, "tt_seek_thumb_fullscreen_selector"));
            this.uk.setThumbOffset(0);
            com.bykv.vk.openvk.ZAy.ZAy.ed.pc.ZAy.ZAy((View) this.JXf, false);
            ys(this.bkN);
            DZJ.ZAy(this.pOH, 8);
            if (!this.nZD) {
                DZJ.ZAy((View) this.OB, 8);
                DZJ.ZAy((View) this.Dvk, 8);
            } else if ((this.ycf & 1) == 1) {
                DZJ.ZAy((View) this.OB, 8);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.ys, com.bytedance.sdk.component.utils.uH.ZAy
    public void ZAy(Message message) {
        if (message.what != 1) {
            return;
        }
        par();
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.ys
    public void ZAy(boolean z3, boolean z7, boolean z10) {
        DZJ.ZAy(this.RW, 0);
        if (this.bkN) {
            DZJ.ZAy(this.pOH, 0);
            DZJ.ZAy((View) this.NK, 0);
        } else if (z10) {
            DZJ.ZAy(this.pOH, 8);
        }
        DZJ.ZAy((View) this.ys, (!z3 || this.HFI.getVisibility() == 0) ? 8 : 0);
        if (!this.nZD && !this.bkN) {
            if ((this.ycf & 1) != 1 && !z10) {
                DZJ.ZAy((View) this.OB, 0);
            }
            DZJ.ZAy((View) this.Dvk, z10 ? 8 : 0);
        }
        DZJ.ZAy((View) this.Dh, 0);
        DZJ.ZAy((View) this.Al, 0);
        DZJ.ZAy((View) this.uk, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.ys
    public void ZAy(boolean z3, boolean z7) {
        DZJ.ZAy(this.RW, 8);
        DZJ.ZAy(this.pOH, 8);
        DZJ.ZAy((View) this.ys, 8);
        if (!this.nZD && !this.bkN) {
            DZJ.ZAy((View) this.OB, 8);
            if ((this.ycf & 2) != 2) {
                DZJ.ZAy((View) this.Dvk, 8);
            }
        } else if ((this.ycf & 1) == 1) {
            DZJ.ZAy((View) this.OB, 8);
        }
        if (z7) {
            DZJ.ZAy((View) this.OB, 8);
            DZJ.ZAy((View) this.Dvk, 8);
        }
        JXf(false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.ys, com.bytedance.sdk.openadsdk.core.widget.YF.ZAy
    public void ZAy(View view, boolean z3) {
        if (cMH()) {
            String str = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date());
            hjQ hjq = this.zJF;
            if (hjq != null && !TextUtils.isEmpty(hjq.BVN())) {
                ZAy(this.zJF.BVN());
            }
            this.bE.setText(str);
        } else {
            ZAy("");
            this.bE.setText("");
        }
        if (this.lU) {
            return;
        }
        JXf(this.nZD && !this.bkN);
        if (NJ()) {
            this.Ztl.ZAy(this, view, true, this.HFI.getVisibility() != 0);
        }
    }
}
