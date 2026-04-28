package com.bytedance.adsdk.ugeno.HFI.ZAy;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.bytedance.adsdk.ugeno.HFI.pc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class ZAy extends LinearLayout {
    private boolean CjQ;
    private int HFI;
    private int JEb;
    protected int JXf;
    private String QgL;
    protected Context ZAy;
    private float cMH;
    protected int ed;
    private float par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private List<View> f17206pc;
    private int qQ;
    private int ys;

    public ZAy(Context context) {
        super(context);
        this.ys = -65536;
        this.HFI = -16776961;
        this.qQ = 5;
        this.ed = 40;
        this.JXf = 20;
        this.QgL = "row";
        this.ZAy = context;
        this.f17206pc = new ArrayList();
        setOrientation(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pc() {
        FrameLayout frameLayout = (FrameLayout) getParent();
        if (frameLayout == null) {
            return;
        }
        float width = frameLayout.getWidth();
        float height = frameLayout.getHeight();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        float width2 = getWidth();
        layoutParams.topMargin = (int) (((int) ((height * r5) / 100.0f)) - ((getHeight() * this.par) / 100.0f));
        layoutParams.leftMargin = (int) (((int) ((width * r0) / 100.0f)) - ((width2 * this.cMH) / 100.0f));
        setLayoutParams(layoutParams);
    }

    public void JXf() {
        this.f17206pc.clear();
        removeAllViews();
    }

    public abstract Drawable ed(int i7);

    public void ed() {
        View view = new View(getContext());
        view.setClickable(false);
        if (this instanceof ed) {
            this.JXf = this.ed;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.ed, this.JXf);
        if (getOrientation() == 1) {
            int i7 = this.qQ;
            layoutParams.topMargin = i7;
            layoutParams.bottomMargin = i7;
        } else {
            int i9 = this.qQ;
            layoutParams.leftMargin = i9;
            layoutParams.rightMargin = i9;
        }
        addView(view, layoutParams);
        view.setBackground(ed(this.HFI));
        this.f17206pc.add(view);
    }

    public int getSize() {
        return this.f17206pc.size();
    }

    public void setIndicatorDirection(String str) {
        this.QgL = str;
        if (TextUtils.equals(str, "column")) {
            setOrientation(1);
        } else {
            setOrientation(0);
        }
    }

    public void setIndicatorHeight(int i7) {
        this.JXf = i7;
    }

    public void setIndicatorWidth(int i7) {
        this.ed = i7;
    }

    public void setIndicatorX(float f5) {
        this.cMH = f5;
    }

    public void setIndicatorY(float f5) {
        this.par = f5;
    }

    public void setLoop(boolean z3) {
        this.CjQ = z3;
    }

    public void setSelectedColor(int i7) {
        this.ys = i7;
    }

    public void setUnSelectedColor(int i7) {
        this.HFI = i7;
    }

    public void ZAy(int i7, int i9) {
        Iterator<View> it = this.f17206pc.iterator();
        while (it.hasNext()) {
            it.next().setBackground(ed(this.HFI));
        }
        if (i7 < 0 || i7 >= this.f17206pc.size()) {
            i7 = 0;
        }
        if (this.f17206pc.size() > 0) {
            this.f17206pc.get(i7).setBackground(ed(this.ys));
            this.JEb = i9;
        }
    }

    public void ZAy() {
        post(new Runnable() { // from class: com.bytedance.adsdk.ugeno.HFI.ZAy.ZAy.1
            @Override // java.lang.Runnable
            public void run() {
                ZAy.this.pc();
            }
        });
    }

    public void ZAy(int i7) {
        if (this instanceof ed) {
            this.JXf = this.ed;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.ed, this.JXf);
        if (getOrientation() == 1) {
            int i9 = this.qQ;
            layoutParams.topMargin = i9;
            layoutParams.bottomMargin = i9;
        } else {
            int i10 = this.qQ;
            layoutParams.leftMargin = i10;
            layoutParams.rightMargin = i10;
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(this.ed, this.JXf);
        if (getOrientation() == 1) {
            int i11 = this.qQ;
            layoutParams2.topMargin = i11;
            layoutParams2.bottomMargin = i11;
        } else {
            int i12 = this.qQ;
            layoutParams2.leftMargin = i12;
            layoutParams2.rightMargin = i12;
        }
        int iZAy = pc.ZAy(this.CjQ, this.JEb, this.f17206pc.size());
        int iZAy2 = pc.ZAy(this.CjQ, i7, this.f17206pc.size());
        if (this.f17206pc.size() == 0) {
            iZAy2 = 0;
        }
        if (!this.f17206pc.isEmpty() && pc.ZAy(iZAy, this.f17206pc) && pc.ZAy(iZAy2, this.f17206pc)) {
            this.f17206pc.get(iZAy).setBackground(ed(this.HFI));
            this.f17206pc.get(iZAy).setLayoutParams(layoutParams2);
            this.f17206pc.get(iZAy2).setBackground(ed(this.ys));
            this.f17206pc.get(iZAy2).setLayoutParams(layoutParams);
            this.JEb = i7;
        }
    }
}
