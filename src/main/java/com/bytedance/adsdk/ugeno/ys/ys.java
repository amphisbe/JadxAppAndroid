package com.bytedance.adsdk.ugeno.ys;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.qQ.qQ;
import com.bytedance.adsdk.ugeno.ys.pc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ys extends ViewGroup implements com.bytedance.adsdk.ugeno.ys.ZAy {
    private Drawable CjQ;
    private pc GEA;
    private int HFI;
    private int JEb;
    private int JXf;
    private List<JXf> NJ;
    private int QgL;
    private int[] TH;
    private pc.ZAy YF;
    private int ZAy;
    private SparseIntArray bzE;
    private int cMH;
    private int ed;
    private int par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private int f17256pc;
    private Drawable qQ;
    private com.bytedance.adsdk.ugeno.pc uLe;
    private int ys;

    public static class ZAy extends ViewGroup.MarginLayoutParams implements ed {
        public static final Parcelable.Creator<ZAy> CREATOR = new Parcelable.Creator<ZAy>() { // from class: com.bytedance.adsdk.ugeno.ys.ys.ZAy.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
            public ZAy createFromParcel(Parcel parcel) {
                return new ZAy(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
            public ZAy[] newArray(int i7) {
                return new ZAy[i7];
            }
        };
        private int CjQ;
        private int HFI;
        private int JEb;
        private float JXf;
        private int ZAy;
        private boolean cMH;
        private float ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private int f17257pc;
        private int qQ;
        private float ys;

        public ZAy(ZAy zAy) {
            super((ViewGroup.MarginLayoutParams) zAy);
            this.ZAy = 1;
            this.ed = 0.0f;
            this.JXf = 0.0f;
            this.f17257pc = -1;
            this.ys = -1.0f;
            this.HFI = -1;
            this.qQ = -1;
            this.CjQ = 16777215;
            this.JEb = 16777215;
            this.ZAy = zAy.ZAy;
            this.ed = zAy.ed;
            this.JXf = zAy.JXf;
            this.f17257pc = zAy.f17257pc;
            this.ys = zAy.ys;
            this.HFI = zAy.HFI;
            this.qQ = zAy.qQ;
            this.CjQ = zAy.CjQ;
            this.JEb = zAy.JEb;
            this.cMH = zAy.cMH;
        }

        @Override // com.bytedance.adsdk.ugeno.ys.ed
        public int CjQ() {
            return this.qQ;
        }

        @Override // com.bytedance.adsdk.ugeno.ys.ed
        public int GEA() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.bytedance.adsdk.ugeno.ys.ed
        public int HFI() {
            return this.f17257pc;
        }

        @Override // com.bytedance.adsdk.ugeno.ys.ed
        public int JEb() {
            return this.CjQ;
        }

        @Override // com.bytedance.adsdk.ugeno.ys.ed
        public int JXf() {
            return this.ZAy;
        }

        @Override // com.bytedance.adsdk.ugeno.ys.ed
        public int NJ() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.bytedance.adsdk.ugeno.ys.ed
        public float QgL() {
            return this.ys;
        }

        @Override // com.bytedance.adsdk.ugeno.ys.ed
        public int TH() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.bytedance.adsdk.ugeno.ys.ed
        public int ZAy() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.bytedance.adsdk.ugeno.ys.ed
        public int bzE() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.bytedance.adsdk.ugeno.ys.ed
        public int cMH() {
            return this.JEb;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.bytedance.adsdk.ugeno.ys.ed
        public int ed() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.bytedance.adsdk.ugeno.ys.ed
        public boolean par() {
            return this.cMH;
        }

        @Override // com.bytedance.adsdk.ugeno.ys.ed
        public float pc() {
            return this.ed;
        }

        @Override // com.bytedance.adsdk.ugeno.ys.ed
        public int qQ() {
            return this.HFI;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i7) {
            parcel.writeInt(this.ZAy);
            parcel.writeFloat(this.ed);
            parcel.writeFloat(this.JXf);
            parcel.writeInt(this.f17257pc);
            parcel.writeFloat(this.ys);
            parcel.writeInt(this.HFI);
            parcel.writeInt(this.qQ);
            parcel.writeInt(this.CjQ);
            parcel.writeInt(this.JEb);
            parcel.writeByte(this.cMH ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        @Override // com.bytedance.adsdk.ugeno.ys.ed
        public float ys() {
            return this.JXf;
        }

        public void JXf(int i7) {
            this.ZAy = i7;
        }

        public void ZAy(float f5) {
            this.ed = f5;
        }

        public void ed(float f5) {
            this.JXf = f5;
        }

        public void pc(int i7) {
            this.f17257pc = i7;
        }

        public void JXf(float f5) {
            this.ys = f5;
        }

        @Override // com.bytedance.adsdk.ugeno.ys.ed
        public void ZAy(int i7) {
            this.HFI = i7;
        }

        @Override // com.bytedance.adsdk.ugeno.ys.ed
        public void ed(int i7) {
            this.qQ = i7;
        }

        public ZAy(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.ZAy = 1;
            this.ed = 0.0f;
            this.JXf = 0.0f;
            this.f17257pc = -1;
            this.ys = -1.0f;
            this.HFI = -1;
            this.qQ = -1;
            this.CjQ = 16777215;
            this.JEb = 16777215;
        }

        public ZAy(int i7, int i9) {
            super(new ViewGroup.LayoutParams(i7, i9));
            this.ZAy = 1;
            this.ed = 0.0f;
            this.JXf = 0.0f;
            this.f17257pc = -1;
            this.ys = -1.0f;
            this.HFI = -1;
            this.qQ = -1;
            this.CjQ = 16777215;
            this.JEb = 16777215;
        }

        public ZAy(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.ZAy = 1;
            this.ed = 0.0f;
            this.JXf = 0.0f;
            this.f17257pc = -1;
            this.ys = -1.0f;
            this.HFI = -1;
            this.qQ = -1;
            this.CjQ = 16777215;
            this.JEb = 16777215;
        }

        public ZAy(Parcel parcel) {
            super(0, 0);
            this.ZAy = 1;
            this.ed = 0.0f;
            this.JXf = 0.0f;
            this.f17257pc = -1;
            this.ys = -1.0f;
            this.HFI = -1;
            this.qQ = -1;
            this.CjQ = 16777215;
            this.JEb = 16777215;
            this.ZAy = parcel.readInt();
            this.ed = parcel.readFloat();
            this.JXf = parcel.readFloat();
            this.f17257pc = parcel.readInt();
            this.ys = parcel.readFloat();
            this.HFI = parcel.readInt();
            this.qQ = parcel.readInt();
            this.CjQ = parcel.readInt();
            this.JEb = parcel.readInt();
            this.cMH = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }

    public ys(Context context) {
        super(context, null);
        this.HFI = -1;
        this.GEA = new pc(this);
        this.NJ = new ArrayList();
        this.YF = new pc.ZAy();
    }

    private boolean HFI(int i7) {
        if (i7 >= 0 && i7 < this.NJ.size()) {
            for (int i9 = i7 + 1; i9 < this.NJ.size(); i9++) {
                if (this.NJ.get(i9).ed() > 0) {
                    return false;
                }
            }
            if (ZAy()) {
                return (this.JEb & 4) != 0;
            }
            if ((this.cMH & 4) != 0) {
                return true;
            }
        }
        return false;
    }

    private boolean pc(int i7, int i9) {
        return ys(i7, i9) ? ZAy() ? (this.cMH & 1) != 0 : (this.JEb & 1) != 0 : ZAy() ? (this.cMH & 2) != 0 : (this.JEb & 2) != 0;
    }

    private boolean ys(int i7, int i9) {
        for (int i10 = 1; i10 <= i9; i10++) {
            View viewJXf = JXf(i7 - i10);
            if (viewJXf != null && viewJXf.getVisibility() != 8) {
                return false;
            }
        }
        return true;
    }

    public View JXf(int i7) {
        if (i7 < 0) {
            return null;
        }
        int[] iArr = this.TH;
        if (i7 >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[i7]);
    }

    @Override // com.bytedance.adsdk.ugeno.ys.ZAy
    public int ZAy(View view) {
        return 0;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i7, ViewGroup.LayoutParams layoutParams) {
        if (this.bzE == null) {
            this.bzE = new SparseIntArray(getChildCount());
        }
        this.TH = this.GEA.ZAy(view, i7, layoutParams, this.bzE);
        super.addView(view, i7, layoutParams);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ZAy;
    }

    @Override // com.bytedance.adsdk.ugeno.ys.ZAy
    public View ed(int i7) {
        return JXf(i7);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ZAy ? new ZAy((ZAy) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new ZAy((ViewGroup.MarginLayoutParams) layoutParams) : new ZAy(layoutParams);
    }

    @Override // com.bytedance.adsdk.ugeno.ys.ZAy
    public int getAlignContent() {
        return this.ys;
    }

    @Override // com.bytedance.adsdk.ugeno.ys.ZAy
    public int getAlignItems() {
        return this.f17256pc;
    }

    public Drawable getDividerDrawableHorizontal() {
        return this.qQ;
    }

    public Drawable getDividerDrawableVertical() {
        return this.CjQ;
    }

    @Override // com.bytedance.adsdk.ugeno.ys.ZAy
    public int getFlexDirection() {
        return this.ZAy;
    }

    @Override // com.bytedance.adsdk.ugeno.ys.ZAy
    public int getFlexItemCount() {
        return getChildCount();
    }

    public List<JXf> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.NJ.size());
        for (JXf jXf : this.NJ) {
            if (jXf.ed() != 0) {
                arrayList.add(jXf);
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.adsdk.ugeno.ys.ZAy
    public List<JXf> getFlexLinesInternal() {
        return this.NJ;
    }

    @Override // com.bytedance.adsdk.ugeno.ys.ZAy
    public int getFlexWrap() {
        return this.ed;
    }

    public int getJustifyContent() {
        return this.JXf;
    }

    @Override // com.bytedance.adsdk.ugeno.ys.ZAy
    public int getLargestMainSize() {
        Iterator<JXf> it = this.NJ.iterator();
        int iMax = Integer.MIN_VALUE;
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().ys);
        }
        return iMax;
    }

    @Override // com.bytedance.adsdk.ugeno.ys.ZAy
    public int getMaxLine() {
        return this.HFI;
    }

    public int getShowDividerHorizontal() {
        return this.JEb;
    }

    public int getShowDividerVertical() {
        return this.cMH;
    }

    @Override // com.bytedance.adsdk.ugeno.ys.ZAy
    public int getSumOfCrossSize() {
        int size = this.NJ.size();
        int i7 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            JXf jXf = this.NJ.get(i9);
            if (pc(i9)) {
                i7 += ZAy() ? this.par : this.QgL;
            }
            if (HFI(i9)) {
                i7 += ZAy() ? this.par : this.QgL;
            }
            i7 += jXf.qQ;
        }
        return i7;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.adsdk.ugeno.pc pcVar = this.uLe;
        if (pcVar != null) {
            pcVar.qQ();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.bytedance.adsdk.ugeno.pc pcVar = this.uLe;
        if (pcVar != null) {
            pcVar.CjQ();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.CjQ == null && this.qQ == null) {
            return;
        }
        if (this.JEb == 0 && this.cMH == 0) {
            return;
        }
        int iZAy = qQ.ZAy(this);
        int i7 = this.ZAy;
        if (i7 == 0) {
            ZAy(canvas, iZAy == 1, this.ed == 2);
            return;
        }
        if (i7 == 1) {
            ZAy(canvas, iZAy != 1, this.ed == 2);
            return;
        }
        if (i7 == 2) {
            boolean z3 = iZAy == 1;
            if (this.ed == 2) {
                z3 = !z3;
            }
            ed(canvas, z3, false);
            return;
        }
        if (i7 != 3) {
            return;
        }
        boolean z7 = iZAy == 1;
        if (this.ed == 2) {
            z7 = !z7;
        }
        ed(canvas, z7, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        boolean z7;
        com.bytedance.adsdk.ugeno.pc pcVar = this.uLe;
        if (pcVar != null) {
            pcVar.HFI();
        }
        int iZAy = qQ.ZAy(this);
        int i12 = this.ZAy;
        if (i12 == 0) {
            ZAy(iZAy == 1, i7, i9, i10, i11);
        } else if (i12 == 1) {
            ZAy(iZAy != 1, i7, i9, i10, i11);
        } else if (i12 == 2) {
            z7 = iZAy == 1;
            ZAy(this.ed == 2 ? !z7 : z7, false, i7, i9, i10, i11);
        } else {
            if (i12 != 3) {
                throw new IllegalStateException("Invalid flex direction is set: " + this.ZAy);
            }
            z7 = iZAy == 1;
            ZAy(this.ed == 2 ? !z7 : z7, true, i7, i9, i10, i11);
        }
        com.bytedance.adsdk.ugeno.pc pcVar2 = this.uLe;
        if (pcVar2 != null) {
            pcVar2.ZAy(i7, i9, i10, i11);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i7, int i9) {
        com.bytedance.adsdk.ugeno.pc pcVar = this.uLe;
        if (pcVar != null) {
            int[] iArrZAy = pcVar.ZAy(i7, i9);
            ZAy(iArrZAy[0], iArrZAy[1]);
        } else {
            ZAy(i7, i9);
        }
        com.bytedance.adsdk.ugeno.pc pcVar2 = this.uLe;
        if (pcVar2 != null) {
            pcVar2.ys();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i7, int i9, int i10, int i11) {
        super.onSizeChanged(i7, i9, i10, i11);
        com.bytedance.adsdk.ugeno.pc pcVar = this.uLe;
        if (pcVar != null) {
            pcVar.ed(i7, i9, i10, i11);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z3) {
        super.onWindowFocusChanged(z3);
    }

    public void setAlignContent(int i7) {
        if (this.ys != i7) {
            this.ys = i7;
            requestLayout();
        }
    }

    public void setAlignItems(int i7) {
        if (this.f17256pc != i7) {
            this.f17256pc = i7;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(Drawable drawable) {
        if (drawable == this.qQ) {
            return;
        }
        this.qQ = drawable;
        if (drawable != null) {
            this.par = drawable.getIntrinsicHeight();
        } else {
            this.par = 0;
        }
        ed();
        requestLayout();
    }

    public void setDividerDrawableVertical(Drawable drawable) {
        if (drawable == this.CjQ) {
            return;
        }
        this.CjQ = drawable;
        if (drawable != null) {
            this.QgL = drawable.getIntrinsicWidth();
        } else {
            this.QgL = 0;
        }
        ed();
        requestLayout();
    }

    public void setFlexDirection(int i7) {
        if (this.ZAy != i7) {
            this.ZAy = i7;
            requestLayout();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.ys.ZAy
    public void setFlexLines(List<JXf> list) {
        this.NJ = list;
    }

    public void setFlexWrap(int i7) {
        if (this.ed != i7) {
            this.ed = i7;
            requestLayout();
        }
    }

    public void setJustifyContent(int i7) {
        if (this.JXf != i7) {
            this.JXf = i7;
            requestLayout();
        }
    }

    public void setMaxLine(int i7) {
        if (this.HFI != i7) {
            this.HFI = i7;
            requestLayout();
        }
    }

    public void setShowDivider(int i7) {
        setShowDividerVertical(i7);
        setShowDividerHorizontal(i7);
    }

    public void setShowDividerHorizontal(int i7) {
        if (i7 != this.JEb) {
            this.JEb = i7;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i7) {
        if (i7 != this.cMH) {
            this.cMH = i7;
            requestLayout();
        }
    }

    private void ZAy(int i7, int i9) {
        if (this.bzE == null) {
            this.bzE = new SparseIntArray(getChildCount());
        }
        if (this.GEA.ed(this.bzE)) {
            this.TH = this.GEA.ZAy(this.bzE);
        }
        int i10 = this.ZAy;
        if (i10 == 0 || i10 == 1) {
            ed(i7, i9);
        } else if (i10 == 2 || i10 == 3) {
            JXf(i7, i9);
        } else {
            throw new IllegalStateException("Invalid value for the flex direction is set: " + this.ZAy);
        }
    }

    private void ed(int i7, int i9) {
        this.NJ.clear();
        this.YF.ZAy();
        this.GEA.ZAy(this.YF, i7, i9);
        this.NJ = this.YF.ZAy;
        this.GEA.ZAy(i7, i9);
        if (this.f17256pc == 3) {
            for (JXf jXf : this.NJ) {
                int iMax = Integer.MIN_VALUE;
                for (int i10 = 0; i10 < jXf.CjQ; i10++) {
                    View viewJXf = JXf(jXf.GEA + i10);
                    if (viewJXf != null && viewJXf.getVisibility() != 8) {
                        ZAy zAy = (ZAy) viewJXf.getLayoutParams();
                        iMax = this.ed != 2 ? Math.max(iMax, viewJXf.getMeasuredHeight() + Math.max(jXf.QgL - viewJXf.getBaseline(), ((ViewGroup.MarginLayoutParams) zAy).topMargin) + ((ViewGroup.MarginLayoutParams) zAy).bottomMargin) : Math.max(iMax, viewJXf.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) zAy).topMargin + Math.max(viewJXf.getBaseline() + (jXf.QgL - viewJXf.getMeasuredHeight()), ((ViewGroup.MarginLayoutParams) zAy).bottomMargin));
                    }
                }
                jXf.qQ = iMax;
            }
        }
        this.GEA.ed(i7, i9, getPaddingBottom() + getPaddingTop());
        this.GEA.ZAy();
        ZAy(this.ZAy, i7, i9, this.YF.ed);
    }

    private void JXf(int i7, int i9) {
        this.NJ.clear();
        this.YF.ZAy();
        this.GEA.ed(this.YF, i7, i9);
        this.NJ = this.YF.ZAy;
        this.GEA.ZAy(i7, i9);
        this.GEA.ed(i7, i9, getPaddingRight() + getPaddingLeft());
        this.GEA.ZAy();
        ZAy(this.ZAy, i7, i9, this.YF.ed);
    }

    private boolean ys(int i7) {
        for (int i9 = 0; i9 < i7; i9++) {
            if (this.NJ.get(i9).ed() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean pc(int i7) {
        if (i7 >= 0 && i7 < this.NJ.size()) {
            if (ys(i7)) {
                return ZAy() ? (this.JEb & 1) != 0 : (this.cMH & 1) != 0;
            }
            if (ZAy()) {
                return (this.JEb & 2) != 0;
            }
            if ((this.cMH & 2) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.adsdk.ugeno.ys.ZAy
    public View ZAy(int i7) {
        return getChildAt(i7);
    }

    private void ZAy(int i7, int i9, int i10, int i11) {
        int paddingBottom;
        int largestMainSize;
        int iResolveSizeAndState;
        int iResolveSizeAndState2;
        int mode = View.MeasureSpec.getMode(i9);
        int size = View.MeasureSpec.getSize(i9);
        int mode2 = View.MeasureSpec.getMode(i10);
        int size2 = View.MeasureSpec.getSize(i10);
        if (i7 == 0 || i7 == 1) {
            paddingBottom = getPaddingBottom() + getPaddingTop() + getSumOfCrossSize();
            largestMainSize = getLargestMainSize();
        } else {
            if (i7 != 2 && i7 != 3) {
                throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(i7)));
            }
            paddingBottom = getLargestMainSize();
            largestMainSize = getPaddingRight() + getPaddingLeft() + getSumOfCrossSize();
        }
        if (mode == Integer.MIN_VALUE) {
            if (size < largestMainSize) {
                i11 = View.combineMeasuredStates(i11, 16777216);
            } else {
                size = largestMainSize;
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i9, i11);
        } else if (mode == 0) {
            iResolveSizeAndState = View.resolveSizeAndState(largestMainSize, i9, i11);
        } else if (mode == 1073741824) {
            if (size < largestMainSize) {
                i11 = View.combineMeasuredStates(i11, 16777216);
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i9, i11);
        } else {
            throw new IllegalStateException("Unknown width mode is set: ".concat(String.valueOf(mode)));
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (size2 < paddingBottom) {
                i11 = View.combineMeasuredStates(i11, 256);
            } else {
                size2 = paddingBottom;
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i10, i11);
        } else if (mode2 == 0) {
            iResolveSizeAndState2 = View.resolveSizeAndState(paddingBottom, i10, i11);
        } else if (mode2 == 1073741824) {
            if (size2 < paddingBottom) {
                i11 = View.combineMeasuredStates(i11, 256);
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i10, i11);
        } else {
            throw new IllegalStateException("Unknown height mode is set: ".concat(String.valueOf(mode2)));
        }
        setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
    }

    private void ed(Canvas canvas, boolean z3, boolean z7) {
        int i7;
        int i9;
        int bottom;
        int top;
        int paddingTop = getPaddingTop();
        int iMax = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.NJ.size();
        for (int i10 = 0; i10 < size; i10++) {
            JXf jXf = this.NJ.get(i10);
            for (int i11 = 0; i11 < jXf.CjQ; i11++) {
                int i12 = jXf.GEA + i11;
                View viewJXf = JXf(i12);
                if (viewJXf != null && viewJXf.getVisibility() != 8) {
                    ZAy zAy = (ZAy) viewJXf.getLayoutParams();
                    if (pc(i12, i11)) {
                        if (z7) {
                            top = viewJXf.getBottom() + ((ViewGroup.MarginLayoutParams) zAy).bottomMargin;
                        } else {
                            top = (viewJXf.getTop() - ((ViewGroup.MarginLayoutParams) zAy).topMargin) - this.par;
                        }
                        ed(canvas, jXf.ZAy, top, jXf.qQ);
                    }
                    if (i11 == jXf.CjQ - 1 && (this.JEb & 4) > 0) {
                        if (z7) {
                            bottom = (viewJXf.getTop() - ((ViewGroup.MarginLayoutParams) zAy).topMargin) - this.par;
                        } else {
                            bottom = viewJXf.getBottom() + ((ViewGroup.MarginLayoutParams) zAy).bottomMargin;
                        }
                        ed(canvas, jXf.ZAy, bottom, jXf.qQ);
                    }
                }
            }
            if (pc(i10)) {
                if (z3) {
                    i9 = jXf.JXf;
                } else {
                    i9 = jXf.ZAy - this.QgL;
                }
                ZAy(canvas, i9, paddingTop, iMax);
            }
            if (HFI(i10) && (this.cMH & 4) > 0) {
                if (z3) {
                    i7 = jXf.ZAy - this.QgL;
                } else {
                    i7 = jXf.JXf;
                }
                ZAy(canvas, i7, paddingTop, iMax);
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.ys.ZAy
    public boolean ZAy() {
        int i7 = this.ZAy;
        return i7 == 0 || i7 == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ZAy(boolean r29, int r30, int r31, int r32, int r33) {
        /*
            Method dump skipped, instruction units count: 556
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.ys.ys.ZAy(boolean, int, int, int, int):void");
    }

    private void ed(Canvas canvas, int i7, int i9, int i10) {
        Drawable drawable = this.qQ;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i7, i9, i10 + i7, this.par + i9);
        this.qQ.draw(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.ys.ZAy
    public int ed(int i7, int i9, int i10) {
        return ViewGroup.getChildMeasureSpec(i7, i9, i10);
    }

    private void ed() {
        if (this.qQ == null && this.CjQ == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ZAy(boolean r30, boolean r31, int r32, int r33, int r34, int r35) {
        /*
            Method dump skipped, instruction units count: 538
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.ys.ys.ZAy(boolean, boolean, int, int, int, int):void");
    }

    private void ZAy(Canvas canvas, boolean z3, boolean z7) {
        int i7;
        int i9;
        int right;
        int left;
        int paddingLeft = getPaddingLeft();
        int iMax = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.NJ.size();
        for (int i10 = 0; i10 < size; i10++) {
            JXf jXf = this.NJ.get(i10);
            for (int i11 = 0; i11 < jXf.CjQ; i11++) {
                int i12 = jXf.GEA + i11;
                View viewJXf = JXf(i12);
                if (viewJXf != null && viewJXf.getVisibility() != 8) {
                    ZAy zAy = (ZAy) viewJXf.getLayoutParams();
                    if (pc(i12, i11)) {
                        if (z3) {
                            left = viewJXf.getRight() + ((ViewGroup.MarginLayoutParams) zAy).rightMargin;
                        } else {
                            left = (viewJXf.getLeft() - ((ViewGroup.MarginLayoutParams) zAy).leftMargin) - this.QgL;
                        }
                        ZAy(canvas, left, jXf.ed, jXf.qQ);
                    }
                    if (i11 == jXf.CjQ - 1 && (this.cMH & 4) > 0) {
                        if (z3) {
                            right = (viewJXf.getLeft() - ((ViewGroup.MarginLayoutParams) zAy).leftMargin) - this.QgL;
                        } else {
                            right = viewJXf.getRight() + ((ViewGroup.MarginLayoutParams) zAy).rightMargin;
                        }
                        ZAy(canvas, right, jXf.ed, jXf.qQ);
                    }
                }
            }
            if (pc(i10)) {
                if (z7) {
                    i9 = jXf.f17254pc;
                } else {
                    i9 = jXf.ed - this.par;
                }
                ed(canvas, paddingLeft, i9, iMax);
            }
            if (HFI(i10) && (this.JEb & 4) > 0) {
                if (z7) {
                    i7 = jXf.ed - this.par;
                } else {
                    i7 = jXf.f17254pc;
                }
                ed(canvas, paddingLeft, i7, iMax);
            }
        }
    }

    private void ZAy(Canvas canvas, int i7, int i9, int i10) {
        Drawable drawable = this.CjQ;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i7, i9, this.QgL + i7, i10 + i9);
        this.CjQ.draw(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.ys.ZAy
    public int ZAy(View view, int i7, int i9) {
        int i10;
        int i11;
        if (ZAy()) {
            i10 = pc(i7, i9) ? this.QgL : 0;
            if ((this.cMH & 4) <= 0) {
                return i10;
            }
            i11 = this.QgL;
        } else {
            i10 = pc(i7, i9) ? this.par : 0;
            if ((this.JEb & 4) <= 0) {
                return i10;
            }
            i11 = this.par;
        }
        return i10 + i11;
    }

    @Override // com.bytedance.adsdk.ugeno.ys.ZAy
    public void ZAy(JXf jXf) {
        if (ZAy()) {
            if ((this.cMH & 4) > 0) {
                int i7 = jXf.ys;
                int i9 = this.QgL;
                jXf.ys = i7 + i9;
                jXf.HFI += i9;
                return;
            }
            return;
        }
        if ((this.JEb & 4) > 0) {
            int i10 = jXf.ys;
            int i11 = this.par;
            jXf.ys = i10 + i11;
            jXf.HFI += i11;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.ys.ZAy
    public int ZAy(int i7, int i9, int i10) {
        return ViewGroup.getChildMeasureSpec(i7, i9, i10);
    }

    @Override // com.bytedance.adsdk.ugeno.ys.ZAy
    public void ZAy(View view, int i7, int i9, JXf jXf) {
        if (pc(i7, i9)) {
            if (ZAy()) {
                int i10 = jXf.ys;
                int i11 = this.QgL;
                jXf.ys = i10 + i11;
                jXf.HFI += i11;
                return;
            }
            int i12 = jXf.ys;
            int i13 = this.par;
            jXf.ys = i12 + i13;
            jXf.HFI += i13;
        }
    }

    public void ZAy(com.bytedance.adsdk.ugeno.ed.JXf jXf) {
        this.uLe = jXf;
    }
}
