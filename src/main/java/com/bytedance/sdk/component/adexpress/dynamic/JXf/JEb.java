package com.bytedance.sdk.component.adexpress.dynamic.JXf;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.HFI.Vgq;
import com.kuaishou.security.kste.logic.util.PerfUtils;

/* JADX INFO: loaded from: classes.dex */
public class JEb extends FrameLayout implements CjQ {
    private View.OnTouchListener CjQ;
    private String HFI;
    private int JEb;
    private com.bytedance.sdk.component.adexpress.dynamic.pc.qQ JXf;
    private com.bytedance.sdk.component.adexpress.ed.TH QgL;
    private Context ZAy;
    private boolean cMH;
    private com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys ed;
    private com.bytedance.sdk.component.adexpress.dynamic.pc.cMH par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private View f18189pc;
    private com.bytedance.sdk.component.adexpress.HFI.YF qQ;
    private qQ ys;

    public JEb(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys ysVar, com.bytedance.sdk.component.adexpress.dynamic.pc.qQ qQVar) {
        super(context);
        this.ZAy = context;
        this.ed = ysVar;
        this.JXf = qQVar;
        qQ();
    }

    private boolean CjQ() {
        return (this.JXf.bkN() || TextUtils.equals(PerfUtils.EXCEPTION_DESC_ID, this.HFI) || TextUtils.equals("16", this.HFI) || TextUtils.equals("17", this.HFI) || TextUtils.equals("18", this.HFI) || TextUtils.equals("20", this.HFI) || TextUtils.equals("29", this.HFI) || TextUtils.equals("10", this.HFI)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void JEb() {
        if (this.CjQ != null) {
            setOnClickListener((View.OnClickListener) this.ed.getDynamicClickListener());
            performClick();
            if (this.JXf.Yh()) {
                return;
            }
            setVisibility(8);
        }
    }

    private void qQ() {
        setBackgroundColor(0);
        setClipChildren(false);
        setClipToPadding(false);
        this.HFI = this.JXf.bE();
        this.JEb = this.JXf.Zv();
        this.cMH = this.JXf.bkN();
        qQ qQVarZAy = cMH.ZAy(this.ZAy, this.ed, this.JXf, this.par, this.QgL);
        this.ys = qQVarZAy;
        if (qQVarZAy != null) {
            this.f18189pc = qQVarZAy.JXf();
            if (this.JXf.Bc()) {
                setBackgroundColor(Color.parseColor("#50000000"));
            }
            if (TextUtils.equals(this.HFI, "6")) {
                if (!this.JXf.Zei() || TextUtils.isEmpty(this.JXf.gon())) {
                    this.qQ = new com.bytedance.sdk.component.adexpress.HFI.YF(this.ZAy, Color.parseColor("#99000000"));
                } else {
                    this.qQ = new com.bytedance.sdk.component.adexpress.HFI.YF(this.ZAy, com.bytedance.sdk.component.adexpress.dynamic.pc.qQ.ZAy(this.JXf.gon()));
                }
                FrameLayout frameLayout = new FrameLayout(this.ZAy);
                frameLayout.addView(this.qQ, new FrameLayout.LayoutParams(-1, -1));
                frameLayout.setClipChildren(true);
                addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.JXf.JEb.1
                    @Override // java.lang.Runnable
                    public void run() {
                        JEb.this.qQ.ed();
                    }
                });
            }
            if (ZAy(this.HFI) && com.bytedance.sdk.component.adexpress.pc.ed()) {
                int color = Color.parseColor("#99000000");
                if (this.JXf.Zei() && !TextUtils.isEmpty(this.JXf.gon())) {
                    try {
                        color = com.bytedance.sdk.component.adexpress.dynamic.pc.qQ.ZAy(this.JXf.gon());
                    } catch (Exception unused) {
                    }
                }
                View view = new View(this.ZAy);
                view.setBackgroundColor(color);
                addView(view, new FrameLayout.LayoutParams(-1, -1));
            }
            addView(this.ys.JXf());
            ZAy(this.ys.JXf());
            setVisibility(0);
        }
    }

    public void HFI() {
        if (this.f18189pc != null && TextUtils.equals(this.HFI, "2")) {
            View view = this.f18189pc;
            if (view instanceof com.bytedance.sdk.component.adexpress.HFI.JXf) {
                ((com.bytedance.sdk.component.adexpress.HFI.JXf) view).pc();
            }
        }
    }

    public void JXf() {
        qQ qQVar = this.ys;
        if (qQVar != null) {
            qQVar.ZAy();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            qQ qQVar = this.ys;
            if (qQVar != null) {
                qQVar.ed();
            }
        } catch (Exception e2) {
            e2.getMessage();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.CjQ instanceof com.bytedance.sdk.component.adexpress.dynamic.JXf.ZAy.JXf) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void pc() {
        qQ qQVar = this.ys;
        if (qQVar != null) {
            qQVar.ed();
        }
    }

    public void ys() {
        if (this.f18189pc != null && TextUtils.equals(this.HFI, "2")) {
            View view = this.f18189pc;
            if (view instanceof com.bytedance.sdk.component.adexpress.HFI.JXf) {
                ((com.bytedance.sdk.component.adexpress.HFI.JXf) view).JXf();
            }
        }
    }

    private boolean ZAy(String str) {
        return TextUtils.equals(str, "24") || TextUtils.equals(str, "23") || TextUtils.equals(str, "25") || TextUtils.equals(str, "22") || TextUtils.equals(str, "1");
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.JXf.CjQ
    public void ed() {
        if (CjQ()) {
            setOnClickListener((View.OnClickListener) this.ed.getDynamicClickListener());
            performClick();
            if (this.JXf.Yh()) {
                return;
            }
            setVisibility(8);
        }
    }

    public JEb(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys ysVar, com.bytedance.sdk.component.adexpress.dynamic.pc.qQ qQVar, com.bytedance.sdk.component.adexpress.dynamic.pc.cMH cmh, com.bytedance.sdk.component.adexpress.ed.TH th) {
        super(context);
        this.ZAy = context;
        this.ed = ysVar;
        this.JXf = qQVar;
        this.par = cmh;
        this.QgL = th;
        qQ();
    }

    private void ZAy(ViewGroup viewGroup) {
        if (this.f18189pc == null) {
            return;
        }
        String str = this.HFI;
        str.getClass();
        switch (str) {
            case "0":
                this.CjQ = new com.bytedance.sdk.component.adexpress.dynamic.JXf.ZAy.ys(this, this.JEb);
                setBackgroundColor(Color.parseColor("#80000000"));
                break;
            case "1":
            case "6":
                if (!this.JXf.Zei() || TextUtils.isEmpty(this.JXf.gon())) {
                    setBackgroundColor(Color.parseColor("#80000000"));
                }
                this.CjQ = new com.bytedance.sdk.component.adexpress.dynamic.JXf.ZAy.HFI(this);
                break;
            case "2":
            case "7":
                setBackgroundColor(Color.parseColor("#80000000"));
                this.CjQ = new com.bytedance.sdk.component.adexpress.dynamic.JXf.ZAy.ed(this, this);
                break;
            case "5":
                if (this.JXf.Zei() && !TextUtils.isEmpty(this.JXf.gon())) {
                    setBackgroundColor(com.bytedance.sdk.component.adexpress.dynamic.pc.qQ.ZAy(this.JXf.gon()));
                } else {
                    setBackgroundColor(Color.parseColor("#80000000"));
                }
                this.CjQ = new com.bytedance.sdk.component.adexpress.dynamic.JXf.ZAy.JXf(this);
                this.f18189pc.setTag(2);
                break;
            case "8":
            case "11":
                this.ed.setClipChildren(false);
                this.ed.setClipChildren(false);
                ViewGroup viewGroup2 = (ViewGroup) this.ed.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.setClipChildren(false);
                    viewGroup2.setClipToPadding(false);
                }
                this.CjQ = new com.bytedance.sdk.component.adexpress.dynamic.JXf.ZAy.HFI(this);
                break;
            case "9":
            case "17":
                this.f18189pc.setTag(2);
                break;
            case "10":
                this.CjQ = new com.bytedance.sdk.component.adexpress.dynamic.JXf.ZAy.pc(this, this.JEb, this.cMH);
                break;
            case "12":
                this.CjQ = new com.bytedance.sdk.component.adexpress.dynamic.JXf.ZAy.JXf(this);
                this.f18189pc.setTag(2);
                break;
            case "13":
            case "24":
                if (this.HFI.equals("24") && com.bytedance.sdk.component.adexpress.pc.ed()) {
                    this.ed.setClipChildren(false);
                    this.CjQ = new com.bytedance.sdk.component.adexpress.dynamic.JXf.ZAy.HFI(this);
                    break;
                } else {
                    this.CjQ = new com.bytedance.sdk.component.adexpress.dynamic.JXf.ZAy.ys(this, this.JEb);
                    break;
                }
                break;
            case "14":
                this.CjQ = new com.bytedance.sdk.component.adexpress.dynamic.JXf.ZAy.ed(this, this);
                break;
            case "16":
                View view = this.f18189pc;
                if (view != null && (view instanceof com.bytedance.sdk.component.adexpress.HFI.blP) && ((com.bytedance.sdk.component.adexpress.HFI.blP) view).getShakeLayout() != null) {
                    ((com.bytedance.sdk.component.adexpress.HFI.blP) this.f18189pc).getShakeLayout().setTag(2);
                }
                this.f18189pc.setTag(2);
                break;
            case "18":
                View view2 = this.f18189pc;
                if (view2 != null && (view2 instanceof Vgq) && ((Vgq) view2).getWriggleLayout() != null) {
                    ((Vgq) this.f18189pc).getWriggleLayout().setTag(2);
                }
                this.f18189pc.setTag(2);
                break;
            case "20":
                this.CjQ = new com.bytedance.sdk.component.adexpress.dynamic.JXf.ZAy.ZAy(this, this.JEb, viewGroup);
                break;
            case "22":
                if (com.bytedance.sdk.component.adexpress.pc.ed()) {
                    this.CjQ = new com.bytedance.sdk.component.adexpress.dynamic.JXf.ZAy.CjQ(this, this.cMH);
                    break;
                } else {
                    this.CjQ = new com.bytedance.sdk.component.adexpress.dynamic.JXf.ZAy.qQ(this, this.JEb, viewGroup);
                    break;
                }
                break;
            case "23":
                if (com.bytedance.sdk.component.adexpress.pc.ed()) {
                    this.CjQ = new com.bytedance.sdk.component.adexpress.dynamic.JXf.ZAy.HFI(this);
                    break;
                }
                break;
            case "25":
                if (com.bytedance.sdk.component.adexpress.pc.ed()) {
                    this.CjQ = new com.bytedance.sdk.component.adexpress.dynamic.JXf.ZAy.CjQ(this, this.cMH);
                    break;
                }
                break;
            case "29":
                View view3 = this.f18189pc;
                if (view3 != null && (view3 instanceof com.bytedance.sdk.component.adexpress.HFI.HFI) && ((com.bytedance.sdk.component.adexpress.HFI.HFI) view3).getShakeView() != null) {
                    ((com.bytedance.sdk.component.adexpress.HFI.HFI) this.f18189pc).getShakeView().setTag(2);
                }
                this.CjQ = new com.bytedance.sdk.component.adexpress.dynamic.JXf.ZAy.ys(this, this.JEb);
                break;
        }
        View.OnTouchListener onTouchListener = this.CjQ;
        if (onTouchListener != null) {
            setOnTouchListener(onTouchListener);
        }
        if (CjQ()) {
            this.f18189pc.setTag(2);
            setOnClickListener((View.OnClickListener) this.ed.getDynamicClickListener());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.JXf.CjQ
    public void ZAy() {
        if (TextUtils.equals(this.HFI, "6")) {
            com.bytedance.sdk.component.adexpress.HFI.YF yf = this.qQ;
            if (yf != null) {
                yf.JXf();
                postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.JXf.JEb.2
                    @Override // java.lang.Runnable
                    public void run() {
                        JEb.this.JEb();
                    }
                }, 300L);
                return;
            }
            return;
        }
        if (TextUtils.equals(this.HFI, "20")) {
            postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.JXf.JEb.3
                @Override // java.lang.Runnable
                public void run() {
                    JEb.this.JEb();
                }
            }, 400L);
        } else {
            JEb();
        }
    }
}
