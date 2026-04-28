package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.TextUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.applovin.impl.N;
import com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class ys extends FrameLayout implements IAnimation, SEt, uBq {
    protected int CjQ;
    protected View GEA;
    protected float HFI;
    protected int JEb;
    protected float JXf;
    protected boolean NJ;
    protected com.bytedance.sdk.component.adexpress.dynamic.pc.qQ QgL;
    protected com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ TH;
    private float VN;
    com.bytedance.sdk.component.adexpress.dynamic.animation.view.JXf YF;
    private float ZAy;
    private float blP;
    protected DynamicRootView bzE;
    protected int cMH;
    private float ed;
    private com.bytedance.sdk.component.utils.ycf nZD;
    protected Context par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    protected float f18210pc;
    protected int qQ;
    protected com.bytedance.sdk.component.adexpress.dynamic.animation.ZAy.ed uLe;
    protected float ys;
    private static final View.OnTouchListener lw = new View.OnTouchListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys.2
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    };
    private static final View.OnClickListener hjQ = new View.OnClickListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys.3
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    };

    public ys(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ) {
        super(context);
        this.par = context;
        this.bzE = dynamicRootView;
        this.TH = cjQ;
        this.JXf = cjQ.HFI();
        this.f18210pc = cjQ.qQ();
        this.ys = cjQ.CjQ();
        this.HFI = cjQ.JEb();
        this.JEb = (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.par, this.JXf);
        this.cMH = (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.par, this.f18210pc);
        this.qQ = (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.par, this.ys);
        this.CjQ = (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.par, this.HFI);
        com.bytedance.sdk.component.adexpress.dynamic.pc.qQ qQVar = new com.bytedance.sdk.component.adexpress.dynamic.pc.qQ(cjQ.cMH());
        this.QgL = qQVar;
        if (qQVar.YF() > 0) {
            this.qQ = (this.QgL.YF() * 2) + this.qQ;
            this.CjQ = (this.QgL.YF() * 2) + this.CjQ;
            this.JEb -= this.QgL.YF();
            this.cMH -= this.QgL.YF();
            List<com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ> listPar = cjQ.par();
            if (listPar != null) {
                for (com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ2 : listPar) {
                    cjQ2.JXf(cjQ2.HFI() + com.bytedance.sdk.component.adexpress.pc.qQ.ed(this.par, this.QgL.YF()));
                    cjQ2.pc(cjQ2.qQ() + com.bytedance.sdk.component.adexpress.pc.qQ.ed(this.par, this.QgL.YF()));
                    cjQ2.ZAy(com.bytedance.sdk.component.adexpress.pc.qQ.ed(this.par, this.QgL.YF()));
                    cjQ2.ed(com.bytedance.sdk.component.adexpress.pc.qQ.ed(this.par, this.QgL.YF()));
                }
            }
        }
        this.NJ = this.QgL.bzE() > 0.0d;
        this.YF = new com.bytedance.sdk.component.adexpress.dynamic.animation.view.JXf();
    }

    public boolean CjQ() {
        com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ = this.TH;
        return cjQ == null || cjQ.cMH() == null || this.TH.cMH().ys() == null || this.TH.cMH().ys().tnr() == null;
    }

    public void HFI() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.qQ, this.CjQ);
        layoutParams.topMargin = this.cMH;
        int i7 = this.JEb;
        layoutParams.leftMargin = i7;
        layoutParams.setMarginStart(i7);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    public boolean JXf() {
        JEb();
        HFI();
        pc();
        return true;
    }

    public void ZAy(int i7) {
        com.bytedance.sdk.component.adexpress.dynamic.pc.qQ qQVar = this.QgL;
        if (qQVar != null && qQVar.ZAy(i7)) {
            JEb();
            int childCount = getChildCount();
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt = getChildAt(i9);
                if (childAt != null && (getChildAt(i9) instanceof ys)) {
                    ((ys) childAt).ZAy(i7);
                }
            }
        }
    }

    public void ed(View view) {
        com.bytedance.sdk.component.adexpress.dynamic.pc.HFI hfiYs;
        com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ = this.TH;
        if (cjQ == null || (hfiYs = cjQ.cMH().ys()) == null) {
            return;
        }
        view.setTag(2097610716, Boolean.valueOf(hfiYs.Wml()));
    }

    public Drawable getBackgroundDrawable() {
        return ZAy(false, "");
    }

    public boolean getBeginInvisibleAndShow() {
        return this.NJ;
    }

    public int getClickArea() {
        return this.QgL.uH();
    }

    public GradientDrawable getDrawable() {
        return new GradientDrawable();
    }

    public com.bytedance.sdk.component.adexpress.dynamic.HFI.ZAy getDynamicClickListener() {
        return this.bzE.getDynamicClickListener();
    }

    public int getDynamicHeight() {
        return this.CjQ;
    }

    public com.bytedance.sdk.component.adexpress.dynamic.pc.HFI getDynamicLayoutBrickValue() {
        com.bytedance.sdk.component.adexpress.dynamic.pc.ys ysVarCMH;
        com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ = this.TH;
        if (cjQ == null || (ysVarCMH = cjQ.cMH()) == null) {
            return null;
        }
        return ysVarCMH.ys();
    }

    public int getDynamicWidth() {
        return this.qQ;
    }

    public String getImageObjectFit() {
        return this.QgL.iXK();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getMarqueeValue() {
        return this.blP;
    }

    public Drawable getMutilBackgroundDrawable() {
        try {
            return new LayerDrawable(ZAy(ed(this.QgL.Dvk().replaceAll("/\\*.*\\*/", ""))));
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getRippleValue() {
        return this.ZAy;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getShineValue() {
        return this.ed;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getStretchValue() {
        return this.VN;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        qQ();
        ZAy();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ed();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.YF.ZAy(canvas, this, this);
    }

    @Override // android.view.View
    public void onSizeChanged(int i7, int i9, int i10, int i11) {
        super.onSizeChanged(i7, i9, i10, i11);
        com.bytedance.sdk.component.adexpress.dynamic.animation.view.JXf jXf = this.YF;
        View view = this.GEA;
        if (view == null) {
            view = this;
        }
        jXf.ZAy(view, i7, i9);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z3) {
    }

    public boolean pc() {
        View.OnTouchListener onTouchListener;
        View.OnClickListener onClickListener;
        View view = this.GEA;
        View view2 = view;
        if (view == null) {
            view2 = this;
        }
        if (ys()) {
            onTouchListener = (View.OnTouchListener) getDynamicClickListener();
            onClickListener = (View.OnClickListener) getDynamicClickListener();
        } else {
            onTouchListener = lw;
            onClickListener = hjQ;
        }
        if (onTouchListener != null && onClickListener != null) {
            view2.setOnTouchListener(onTouchListener);
            view2.setOnClickListener(onClickListener);
            int iZAy = com.bytedance.sdk.component.adexpress.dynamic.ed.ZAy.ZAy(this.QgL);
            if (iZAy == 2 || iZAy == 3) {
                view2.setOnClickListener(hjQ);
            } else {
                view2.setOnClickListener(onClickListener);
            }
        }
        ZAy(view2);
        ed(view2);
        return true;
    }

    public void qQ() {
        if (CjQ()) {
            return;
        }
        View view = this.GEA;
        if (view == null) {
            view = this;
        }
        this.uLe = new com.bytedance.sdk.component.adexpress.dynamic.animation.ZAy.ed(view, this.TH.cMH().ys().tnr());
        post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.component.adexpress.dynamic.animation.ZAy.ed edVar = ys.this.uLe;
                if (edVar != null) {
                    edVar.ZAy();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setMarqueeValue(float f5) {
        this.blP = f5;
        postInvalidate();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setRippleValue(float f5) {
        this.ZAy = f5;
        postInvalidate();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setShineValue(float f5) {
        this.ed = f5;
        postInvalidate();
    }

    public void setShouldInvisible(boolean z3) {
        this.NJ = z3;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setStretchValue(float f5) {
        this.VN = f5;
        this.YF.ZAy(this, f5);
    }

    public boolean ys() {
        com.bytedance.sdk.component.adexpress.dynamic.pc.qQ qQVar = this.QgL;
        return (qQVar == null || qQVar.uH() == 0) ? false : true;
    }

    private List<String> ed(String str) {
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        boolean z3 = false;
        int i9 = 0;
        for (int i10 = 0; i10 < str.length(); i10++) {
            if (str.charAt(i10) == '(') {
                i7++;
                z3 = true;
            } else if (str.charAt(i10) == ')' && i7 - 1 == 0 && z3) {
                int i11 = i10 + 1;
                arrayList.add(str.substring(i9, i11));
                i9 = i11;
                z3 = false;
            }
        }
        return arrayList;
    }

    public void ZAy(View view) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", this.TH.CjQ());
            jSONObject.put("height", this.TH.JEb());
            if (com.bytedance.sdk.component.adexpress.pc.ed()) {
                view.setTag(com.bytedance.sdk.component.adexpress.dynamic.ZAy.VN, this.QgL.OB());
                view.setTag(com.bytedance.sdk.component.adexpress.dynamic.ZAy.nZD, this.TH.cMH().ed());
                view.setTag(com.bytedance.sdk.component.adexpress.dynamic.ZAy.lw, this.TH.JXf());
                view.setTag(com.bytedance.sdk.component.adexpress.dynamic.ZAy.hjQ, jSONObject.toString());
                return;
            }
            view.setTag(2097610717, this.QgL.OB());
            view.setTag(2097610715, this.TH.cMH().ed());
            view.setTag(2097610714, this.TH.JXf());
            view.setTag(2097610713, jSONObject.toString());
            int iZAy = com.bytedance.sdk.component.adexpress.dynamic.ed.ZAy.ZAy(this.QgL);
            if (iZAy == 1) {
                view.setTag(2097610707, new Pair(this.QgL.zJF(), Long.valueOf(this.QgL.Vgq())));
                view.setTag(2097610708, Integer.valueOf(iZAy));
            }
        } catch (JSONException unused) {
        }
    }

    public void ed() {
        com.bytedance.sdk.component.adexpress.dynamic.animation.ZAy.ed edVar = this.uLe;
        if (edVar != null) {
            edVar.ed();
        }
    }

    public Drawable ZAy(boolean z3, String str) {
        String[] strArrSplit;
        int[] iArr;
        int iZtl;
        if (!TextUtils.isEmpty(this.QgL.Dvk())) {
            try {
                String strDvk = this.QgL.Dvk();
                String strSubstring = strDvk.substring(strDvk.indexOf("(") + 1, strDvk.length() - 1);
                if (strSubstring.contains("rgba") && strSubstring.contains("%")) {
                    strArrSplit = new String[]{strSubstring.substring(0, strSubstring.indexOf(",")).trim(), strSubstring.substring(strSubstring.indexOf(",") + 1, strSubstring.indexOf("%") + 1).trim(), strSubstring.substring(strSubstring.indexOf("%") + 2).trim()};
                    iArr = new int[]{com.bytedance.sdk.component.adexpress.dynamic.pc.qQ.ZAy(strArrSplit[1]), com.bytedance.sdk.component.adexpress.dynamic.pc.qQ.ZAy(strArrSplit[2])};
                } else {
                    strArrSplit = strSubstring.split(", ");
                    iArr = new int[]{com.bytedance.sdk.component.adexpress.dynamic.pc.qQ.ZAy(strArrSplit[1].substring(0, 7)), com.bytedance.sdk.component.adexpress.dynamic.pc.qQ.ZAy(strArrSplit[2].substring(0, 7))};
                }
                try {
                    double d9 = Double.parseDouble(strSubstring.substring(strSubstring.indexOf("linear-gradient(") + 1, strSubstring.indexOf("deg")));
                    if (d9 > 225.0d && d9 < 315.0d) {
                        int i7 = iArr[1];
                        iArr[1] = iArr[0];
                        iArr[0] = i7;
                    }
                } catch (Exception unused) {
                }
                GradientDrawable gradientDrawableZAy = ZAy(ZAy(strArrSplit[0]), iArr);
                gradientDrawableZAy.setShape(0);
                gradientDrawableZAy.setCornerRadius(com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.par, this.QgL.GEA()));
                return gradientDrawableZAy;
            } catch (Exception unused2) {
                Drawable mutilBackgroundDrawable = getMutilBackgroundDrawable();
                if (mutilBackgroundDrawable != null) {
                    return mutilBackgroundDrawable;
                }
            }
        }
        GradientDrawable drawable = getDrawable();
        drawable.setShape(0);
        float fZAy = com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.par, this.QgL.GEA());
        drawable.setCornerRadius(fZAy);
        if (fZAy < 1.0f) {
            float fZAy2 = com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.par, this.QgL.RMZ());
            float fZAy3 = com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.par, this.QgL.gp());
            float fZAy4 = com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.par, this.QgL.ms());
            float fZAy5 = com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.par, this.QgL.uBq());
            float[] fArr = new float[8];
            if (fZAy2 > 0.0f) {
                fArr[0] = fZAy2;
                fArr[1] = fZAy2;
            }
            if (fZAy3 > 0.0f) {
                fArr[2] = fZAy3;
                fArr[3] = fZAy3;
            }
            if (fZAy4 > 0.0f) {
                fArr[4] = fZAy4;
                fArr[5] = fZAy4;
            }
            if (fZAy5 > 0.0f) {
                fArr[6] = fZAy5;
                fArr[7] = fZAy5;
            }
            drawable.setCornerRadii(fArr);
        }
        if (z3) {
            iZtl = Color.parseColor(str);
        } else {
            iZtl = this.QgL.Ztl();
        }
        drawable.setColor(iZtl);
        if (this.QgL.uLe() > 0.0f) {
            drawable.setStroke((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.par, this.QgL.uLe()), this.QgL.NJ());
        } else if (this.QgL.YF() > 0) {
            drawable.setStroke(this.QgL.YF(), this.QgL.NJ());
            drawable.setAlpha(50);
            if (N.z(this.TH, "video-vd")) {
                setLayerType(1, null);
                return new blP((int) fZAy, this.QgL.YF());
            }
        }
        return drawable;
    }

    public ed ZAy(Bitmap bitmap) {
        return new ZAy(bitmap, null);
    }

    private Drawable[] ZAy(List<String> list) {
        Drawable[] drawableArr = new Drawable[list.size()];
        for (int i7 = 0; i7 < list.size(); i7++) {
            String str = list.get(i7);
            if (str.contains("linear-gradient")) {
                String[] strArrSplit = str.substring(str.indexOf("(") + 1, str.length() - 1).split(", ");
                int length = strArrSplit.length - 1;
                int[] iArr = new int[length];
                int i9 = 0;
                while (i9 < length) {
                    int i10 = i9 + 1;
                    iArr[i9] = com.bytedance.sdk.component.adexpress.dynamic.pc.qQ.ZAy(strArrSplit[i10].substring(0, 7));
                    i9 = i10;
                }
                GradientDrawable gradientDrawableZAy = ZAy(ZAy(strArrSplit[0]), iArr);
                gradientDrawableZAy.setShape(0);
                gradientDrawableZAy.setCornerRadius(com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.par, this.QgL.GEA()));
                drawableArr[(list.size() - 1) - i7] = gradientDrawableZAy;
            }
        }
        return drawableArr;
    }

    public GradientDrawable ZAy(GradientDrawable.Orientation orientation, int[] iArr) {
        if (iArr != null && iArr.length != 0) {
            if (iArr.length == 1) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(iArr[0]);
                return gradientDrawable;
            }
            return new GradientDrawable(orientation, iArr);
        }
        return new GradientDrawable();
    }

    public GradientDrawable.Orientation ZAy(String str) {
        try {
            int i7 = (int) Float.parseFloat(str.substring(0, str.length() - 3));
            if (i7 <= 90) {
                return GradientDrawable.Orientation.LEFT_RIGHT;
            }
            if (i7 <= 180) {
                return GradientDrawable.Orientation.TOP_BOTTOM;
            }
            if (i7 <= 270) {
                return GradientDrawable.Orientation.RIGHT_LEFT;
            }
            return GradientDrawable.Orientation.BOTTOM_TOP;
        } catch (Exception unused) {
            return GradientDrawable.Orientation.LEFT_RIGHT;
        }
    }

    private void ZAy() {
        if (isShown()) {
            int iZAy = com.bytedance.sdk.component.adexpress.dynamic.ed.ZAy.ZAy(this.QgL);
            if (iZAy == 2) {
                if (this.nZD == null) {
                    this.nZD = new com.bytedance.sdk.component.utils.ycf(getContext().getApplicationContext(), 1);
                }
                new Object() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys.4
                };
                com.bytedance.sdk.component.adexpress.ed.TH renderRequest = this.bzE.getRenderRequest();
                if (renderRequest != null) {
                    renderRequest.GEA();
                    renderRequest.nZD();
                    renderRequest.blP();
                    return;
                }
                return;
            }
            if (iZAy == 3) {
                if (this.nZD == null) {
                    this.nZD = new com.bytedance.sdk.component.utils.ycf(getContext().getApplicationContext(), 2);
                }
                new Object() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys.5
                };
                com.bytedance.sdk.component.adexpress.ed.TH renderRequest2 = this.bzE.getRenderRequest();
                if (renderRequest2 != null) {
                    renderRequest2.uLe();
                    renderRequest2.lw();
                    renderRequest2.YF();
                    renderRequest2.VN();
                }
            }
        }
    }
}
