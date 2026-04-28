package com.bytedance.adsdk.ugeno.HFI;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.Scroller;
import com.bytedance.adsdk.ugeno.CjQ.JXf;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class ZAy<T> extends FrameLayout implements JXf.pc {
    private static final Interpolator uH = new Interpolator() { // from class: com.bytedance.adsdk.ugeno.HFI.ZAy.1
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f5) {
            float f10 = f5 - 1.0f;
            return (f10 * f10 * f10 * f10 * f10) + 1.0f;
        }
    };
    private int CjQ;
    private boolean GEA;
    private int HFI;
    private int JEb;
    protected Context JXf;
    private boolean NJ;
    private boolean QgL;
    private boolean TH;
    private int VN;
    private Scroller Vgq;
    private int YF;
    protected List<T> ZAy;
    private final Runnable Ztl;
    private int blP;
    private boolean bzE;
    private String cMH;
    protected com.bytedance.adsdk.ugeno.CjQ.JXf ed;
    private com.bytedance.adsdk.ugeno.HFI.ZAy.ZAy hjQ;
    private final Runnable lU;
    private FrameLayout lw;
    private int nZD;
    private float par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private int f17205pc;
    private int qQ;
    private boolean uLe;
    private C0054ZAy ycf;
    private int ys;
    private com.bytedance.adsdk.ugeno.HFI.JXf zJF;

    public class JXf extends com.bytedance.adsdk.ugeno.CjQ.JXf {
        public JXf(Context context) {
            super(context);
        }

        private MotionEvent ZAy(MotionEvent motionEvent) {
            float width = getWidth();
            float height = getHeight();
            motionEvent.setLocation((motionEvent.getY() / height) * width, (motionEvent.getX() / width) * height);
            return motionEvent;
        }

        @Override // com.bytedance.adsdk.ugeno.CjQ.JXf, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (!ZAy.this.GEA) {
                return false;
            }
            try {
                if (ZAy.this.nZD != 1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(ZAy(motionEvent));
                ZAy(motionEvent);
                return zOnInterceptTouchEvent;
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }

        @Override // com.bytedance.adsdk.ugeno.CjQ.JXf, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            if (!ZAy.this.GEA) {
                return false;
            }
            try {
                return ZAy.this.nZD == 1 ? super.onTouchEvent(ZAy(motionEvent)) : super.onTouchEvent(motionEvent);
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.HFI.ZAy$ZAy, reason: collision with other inner class name */
    public class C0054ZAy extends com.bytedance.adsdk.ugeno.CjQ.ed {
        public C0054ZAy() {
        }

        @Override // com.bytedance.adsdk.ugeno.CjQ.ed
        public int ZAy(Object obj) {
            return -2;
        }

        @Override // com.bytedance.adsdk.ugeno.CjQ.ed
        public boolean ZAy(View view, Object obj) {
            return view == obj;
        }

        @Override // com.bytedance.adsdk.ugeno.CjQ.ed
        public int ZAy() {
            if (ZAy.this.bzE) {
                return 1024;
            }
            return ZAy.this.ZAy.size();
        }

        @Override // com.bytedance.adsdk.ugeno.CjQ.ed
        public Object ZAy(ViewGroup viewGroup, int i7) {
            View viewZAy = ZAy.this.ZAy(i7, pc.ZAy(ZAy.this.bzE, i7, ZAy.this.ZAy.size()));
            viewGroup.addView(viewZAy);
            return viewZAy;
        }

        @Override // com.bytedance.adsdk.ugeno.CjQ.ed
        public void ZAy(ViewGroup viewGroup, int i7, Object obj) {
            viewGroup.removeView((View) obj);
        }

        @Override // com.bytedance.adsdk.ugeno.CjQ.ed
        public float ZAy(int i7) {
            if (ZAy.this.par <= 0.0f) {
                return 1.0f;
            }
            return 1.0f / ZAy.this.par;
        }
    }

    public class ed extends Scroller {
        public ed(Context context, Interpolator interpolator) {
            super(context, interpolator);
        }

        @Override // android.widget.Scroller
        public void startScroll(int i7, int i9, int i10, int i11, int i12) {
            super.startScroll(i7, i9, i10, i11, ZAy.this.HFI);
        }

        @Override // android.widget.Scroller
        public void startScroll(int i7, int i9, int i10, int i11) {
            super.startScroll(i7, i9, i10, i11, ZAy.this.HFI);
        }
    }

    public ZAy(Context context) {
        super(context);
        this.ZAy = new CopyOnWriteArrayList();
        this.f17205pc = 2000;
        this.ys = 500;
        this.HFI = 500;
        this.qQ = 0;
        this.CjQ = -1;
        this.JEb = -1;
        this.cMH = "normal";
        this.par = 1.0f;
        this.QgL = true;
        this.TH = true;
        this.bzE = true;
        this.GEA = true;
        this.YF = 0;
        this.blP = 0;
        this.VN = 0;
        this.nZD = 0;
        this.Ztl = new Runnable() { // from class: com.bytedance.adsdk.ugeno.HFI.ZAy.2
            @Override // java.lang.Runnable
            public void run() {
                int currentItem = ZAy.this.ed.getCurrentItem() + 1;
                if (ZAy.this.bzE) {
                    if (currentItem >= 1024) {
                        ZAy.this.ed.ZAy(512, false);
                        return;
                    } else {
                        ZAy.this.ed.ZAy(currentItem, true);
                        return;
                    }
                }
                com.bytedance.adsdk.ugeno.CjQ.ed adapter = ZAy.this.ed.getAdapter();
                if (adapter != null) {
                    if (currentItem >= adapter.ZAy()) {
                        ZAy.this.ed.ZAy(0, false);
                    } else {
                        ZAy.this.ed.ZAy(currentItem, true);
                    }
                }
            }
        };
        this.lU = new Runnable() { // from class: com.bytedance.adsdk.ugeno.HFI.ZAy.3
            @Override // java.lang.Runnable
            public void run() {
                if (ZAy.this.TH) {
                    int currentItem = ZAy.this.ed.getCurrentItem() + 1;
                    if (ZAy.this.bzE) {
                        if (currentItem >= 1024) {
                            ZAy.this.ed.ZAy(512, false);
                        } else {
                            ZAy.this.ed.ZAy(currentItem, true);
                        }
                        ZAy zAy = ZAy.this;
                        zAy.postDelayed(zAy.lU, ZAy.this.f17205pc);
                        return;
                    }
                    com.bytedance.adsdk.ugeno.CjQ.ed adapter = ZAy.this.ed.getAdapter();
                    if (adapter != null) {
                        if (currentItem >= adapter.ZAy()) {
                            ZAy.this.ed.ZAy(0, false);
                            ZAy zAy2 = ZAy.this;
                            zAy2.postDelayed(zAy2.lU, ZAy.this.f17205pc);
                        } else {
                            ZAy.this.ed.ZAy(currentItem, true);
                            ZAy zAy3 = ZAy.this;
                            zAy3.postDelayed(zAy3.lU, ZAy.this.f17205pc);
                        }
                    }
                }
            }
        };
        this.JXf = context;
        this.lw = new FrameLayout(context);
        this.ed = ZAy();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        this.lw.addView(this.ed, layoutParams);
        addView(this.lw);
    }

    public ZAy JEb(int i7) {
        this.JEb = i7;
        ZAy(this.cMH, this.qQ, this.CjQ, i7, true);
        return this;
    }

    @Override // com.bytedance.adsdk.ugeno.CjQ.JXf.pc
    public void QgL(int i7) {
        if (i7 == 1 && this.NJ) {
            HFI();
        }
        com.bytedance.adsdk.ugeno.HFI.JXf jXf = this.zJF;
        if (jXf != null) {
            jXf.ZAy(this.bzE, i7);
        }
    }

    public void TH(int i7) {
        ZAy(this.cMH, this.qQ, this.CjQ, this.JEb, true);
        if (this.ycf == null) {
            this.ycf = new C0054ZAy();
            this.ed.ZAy((JXf.pc) this);
            this.ed.setAdapter(this.ycf);
        }
        if (this.bzE) {
            if (i7 >= 1024) {
                this.ed.ZAy(512, false);
                return;
            } else {
                this.ed.ZAy(i7, true);
                return;
            }
        }
        if (i7 < 0 || i7 >= this.ZAy.size()) {
            return;
        }
        this.ed.ZAy(i7, true);
    }

    public abstract View cMH(int i7);

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.TH) {
            int action = motionEvent.getAction();
            if (action == 1 || action == 3 || action == 4) {
                if (!this.NJ) {
                    ys();
                }
            } else if (action == 0) {
                HFI();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public com.bytedance.adsdk.ugeno.CjQ.ed getAdapter() {
        return this.ed.getAdapter();
    }

    public int getCurrentItem() {
        return this.ed.getCurrentItem();
    }

    public com.bytedance.adsdk.ugeno.CjQ.JXf getViewPager() {
        return this.ed;
    }

    @Override // com.bytedance.adsdk.ugeno.CjQ.JXf.pc
    public void par(int i7) {
        if (this.zJF != null) {
            int iZAy = pc.ZAy(this.bzE, i7, this.ZAy.size());
            this.zJF.ZAy(this.bzE, iZAy, i7, iZAy == 0, iZAy == this.ZAy.size() - 1);
        }
        if (this.QgL) {
            this.hjQ.ZAy(i7);
        }
    }

    public void setOnPageChangeListener(com.bytedance.adsdk.ugeno.HFI.JXf jXf) {
        this.zJF = jXf;
    }

    public void setTwoItems(boolean z3) {
        this.uLe = z3;
    }

    public ZAy<T> CjQ(int i7) {
        this.CjQ = i7;
        ZAy(this.cMH, this.qQ, i7, this.JEb, true);
        return this;
    }

    public ZAy HFI(int i7) {
        this.hjQ.setUnSelectedColor(i7);
        return this;
    }

    public ZAy JXf(float f5) {
        this.hjQ.setIndicatorX(f5);
        return this;
    }

    public com.bytedance.adsdk.ugeno.CjQ.JXf ZAy() {
        return new JXf(getContext());
    }

    public ZAy ed(float f5) {
        this.hjQ.setIndicatorHeight((int) f5);
        return this;
    }

    public ZAy pc(float f5) {
        this.hjQ.setIndicatorY(f5);
        return this;
    }

    public ZAy qQ(int i7) {
        this.qQ = i7;
        ZAy(this.cMH, i7, this.CjQ, this.JEb, true);
        return this;
    }

    public ZAy ys(int i7) {
        this.hjQ.setSelectedColor(i7);
        return this;
    }

    public void HFI() {
        removeCallbacks(this.lU);
    }

    public ZAy JXf(int i7) {
        this.HFI = i7;
        if (this.Vgq == null) {
            this.Vgq = new ed(this.JXf, uH);
        }
        this.ed.setScroller(this.Vgq);
        return this;
    }

    public ZAy ZAy(String str) {
        if (TextUtils.equals(str, "rectangle")) {
            this.hjQ = new com.bytedance.adsdk.ugeno.HFI.ZAy.JXf(this.JXf);
        } else {
            this.hjQ = new com.bytedance.adsdk.ugeno.HFI.ZAy.ed(this.JXf);
        }
        addView(this.hjQ, new FrameLayout.LayoutParams(-2, -2));
        return this;
    }

    public ZAy ed() {
        this.hjQ.ZAy();
        return this;
    }

    public ZAy pc(int i7) {
        this.f17205pc = i7;
        ys();
        return this;
    }

    public ZAy ys(float f5) {
        this.par = f5;
        return this;
    }

    private boolean qQ() {
        return this.ZAy.size() <= 2 && this.bzE;
    }

    public ZAy ed(String str) {
        this.hjQ.setIndicatorDirection(str);
        return this;
    }

    public ZAy ys(boolean z3) {
        this.NJ = z3;
        return this;
    }

    public ZAy ed(int i7) {
        this.ys = i7;
        return this;
    }

    public ZAy pc(boolean z3) {
        this.hjQ.setLoop(z3);
        if (this.bzE != z3) {
            int iZAy = pc.ZAy(z3, this.ed.getCurrentItem(), this.ZAy.size());
            this.bzE = z3;
            C0054ZAy c0054ZAy = this.ycf;
            if (c0054ZAy != null) {
                c0054ZAy.JXf();
                this.ed.setCurrentItem(iZAy);
            }
        }
        return this;
    }

    public void ys() {
        removeCallbacks(this.lU);
        postDelayed(this.lU, this.f17205pc);
    }

    public ZAy ed(boolean z3) {
        this.GEA = z3;
        return this;
    }

    public ZAy JXf(boolean z3) {
        this.QgL = z3;
        return this;
    }

    public ZAy ZAy(float f5) {
        this.hjQ.setIndicatorWidth((int) f5);
        return this;
    }

    public ZAy JXf(String str) {
        this.cMH = str;
        ZAy(str, this.qQ, this.CjQ, this.JEb, true);
        return this;
    }

    public ZAy ZAy(int i7) {
        this.nZD = i7;
        return this;
    }

    public ZAy ZAy(boolean z3) {
        this.TH = z3;
        ys();
        return this;
    }

    public void JXf() {
        int i7;
        ZAy(this.cMH, this.qQ, this.CjQ, this.JEb, true);
        if (this.ycf == null) {
            this.ycf = new C0054ZAy();
            this.ed.ZAy((JXf.pc) this);
            this.ed.setAdapter(this.ycf);
        }
        int i9 = this.YF;
        if (i9 < 0 || i9 >= this.ZAy.size()) {
            this.YF = 0;
        }
        if (this.bzE) {
            i7 = this.YF + 512;
        } else {
            i7 = this.YF;
        }
        this.ed.ZAy(i7, true);
        if (!this.bzE) {
            par(i7);
        }
        if (this.TH) {
            ys();
        }
    }

    public void ZAy(String str, int i7, int i9, int i10, boolean z3) {
        C0054ZAy c0054ZAy = this.ycf;
        if (c0054ZAy != null) {
            c0054ZAy.JXf();
        }
        this.ed.setPageMargin(i7);
        if (i9 > 0 || i10 > 0) {
            if (this.nZD == 1) {
                this.ed.setPadding(0, i9 + i7, 0, i10 + i7);
            } else {
                this.ed.setPadding(i9 + i7, 0, i10 + i7, 0);
            }
            this.lw.setClipChildren(false);
            this.ed.setClipChildren(false);
            this.ed.setClipToPadding(false);
        }
        if (this.nZD == 1) {
            com.bytedance.adsdk.ugeno.HFI.ed.pc pcVar = new com.bytedance.adsdk.ugeno.HFI.ed.pc();
            pcVar.ZAy(str);
            this.ed.ZAy(true, (JXf.ys) pcVar);
            this.ed.setOverScrollMode(2);
        } else if (TextUtils.equals(str, "linear")) {
            this.ed.ZAy(false, (JXf.ys) new com.bytedance.adsdk.ugeno.HFI.ed.JXf());
        } else if (TextUtils.equals(str, "cube")) {
            this.ed.ZAy(false, (JXf.ys) new com.bytedance.adsdk.ugeno.HFI.ed.ZAy());
        } else if (TextUtils.equals(str, "fade")) {
            this.ed.ZAy(false, (JXf.ys) new com.bytedance.adsdk.ugeno.HFI.ed.ed());
        } else {
            this.ed.ZAy(false, (JXf.ys) null);
        }
        this.ed.setOffscreenPageLimit((int) this.par);
    }

    public void pc() {
        HFI();
        if (this.ycf != null) {
            this.ed.ed((JXf.pc) this);
            this.ed.setAdapter(null);
            this.ycf = null;
            this.ed.removeAllViews();
            this.ZAy.clear();
            this.hjQ.JXf();
        }
    }

    public View ZAy(int i7, int i9) {
        if (this.ZAy.size() == 0) {
            return new View(getContext());
        }
        View viewCMH = cMH(i9);
        FrameLayout frameLayout = new FrameLayout(getContext());
        if (viewCMH instanceof ViewGroup) {
            frameLayout.setClipChildren(true);
        }
        if (qQ()) {
            viewCMH.setTag("two_items_tag");
        }
        if (viewCMH.getParent() instanceof ViewGroup) {
            ((ViewGroup) viewCMH.getParent()).removeView(viewCMH);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        frameLayout.addView(viewCMH, layoutParams);
        frameLayout.addView(new View(getContext()), new FrameLayout.LayoutParams(-1, -1));
        if (qQ()) {
            frameLayout.setTag(Integer.valueOf(i7));
        }
        return frameLayout;
    }

    public ZAy<T> ZAy(T t10) {
        if (t10 != null) {
            this.ZAy.add(t10);
            if (this.QgL) {
                this.hjQ.ed();
            }
        }
        C0054ZAy c0054ZAy = this.ycf;
        if (c0054ZAy != null) {
            c0054ZAy.JXf();
            this.hjQ.ZAy(this.YF, this.ed.getCurrentItem());
        }
        return this;
    }

    @Override // com.bytedance.adsdk.ugeno.CjQ.JXf.pc
    public void ZAy(int i7, float f5, int i9) {
        com.bytedance.adsdk.ugeno.HFI.JXf jXf = this.zJF;
        if (jXf != null) {
            boolean z3 = this.bzE;
            jXf.ZAy(z3, pc.ZAy(z3, i7, this.ZAy.size()), f5, i9);
        }
        if (qQ()) {
            ZAy(i7, findViewWithTag(Integer.valueOf(i7)));
            if (f5 > 0.0f) {
                int i10 = i7 + 1;
                ZAy(i10, findViewWithTag(Integer.valueOf(i10)));
            }
        }
    }

    private void ZAy(int i7, View view) {
        View viewFindViewWithTag;
        if ((view instanceof ViewGroup) && (viewFindViewWithTag = view.findViewWithTag("two_items_tag")) == null) {
            T t10 = this.ZAy.get(pc.ZAy(true, i7, this.ZAy.size()));
            if (t10 == null) {
                return;
            }
            if (t10 instanceof com.bytedance.adsdk.ugeno.ed.JXf) {
                viewFindViewWithTag = ((com.bytedance.adsdk.ugeno.ed.JXf) t10).par();
            } else if (t10 instanceof View) {
                viewFindViewWithTag = (View) t10;
            }
            if (viewFindViewWithTag == null) {
                return;
            }
            if (viewFindViewWithTag.getParent() instanceof ViewGroup) {
                ((ViewGroup) viewFindViewWithTag.getParent()).removeView(viewFindViewWithTag);
            }
            ((ViewGroup) view).addView(viewFindViewWithTag);
        }
    }
}
