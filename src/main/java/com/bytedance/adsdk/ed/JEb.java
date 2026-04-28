package com.bytedance.adsdk.ed;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.bytedance.adsdk.ed.ys.lw;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public class JEb extends Drawable implements Animatable, Drawable.Callback {
    private boolean CjQ;
    private Matrix DZJ;
    private RectF Dvk;
    private com.bytedance.adsdk.ed.ed.ZAy GEA;
    private boolean HFI;
    private ed JEb;
    VN JXf;
    private Map<String, Typeface> NJ;
    private View NK;
    private RectF OB;
    private com.bytedance.adsdk.ed.ed.ed QgL;
    private Rect RMZ;
    private Rect SEt;
    private String TH;
    private com.bytedance.adsdk.ed.JXf.JXf.ed VN;
    private boolean Vgq;
    private boolean YF;
    String ZAy;
    private Bitmap Ztl;
    private boolean bE;
    private boolean blP;
    private pc bzE;
    private final ArrayList<ZAy> cMH;
    JXf ed;
    private RectF gp;
    private boolean hjQ;
    private Canvas lU;
    private boolean lw;
    private Paint ms;
    private int nZD;
    private Matrix pOH;
    private final ValueAnimator.AnimatorUpdateListener par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private qQ f17131pc;
    private boolean qQ;
    private Rect uBq;
    private final Matrix uH;
    private boolean uLe;
    private boolean ycf;
    private final com.bytedance.adsdk.ed.HFI.JXf ys;
    private blP zJF;

    public interface ZAy {
        void ZAy(qQ qQVar);
    }

    public enum ed {
        NONE,
        PLAY,
        RESUME
    }

    public JEb() {
        com.bytedance.adsdk.ed.HFI.JXf jXf = new com.bytedance.adsdk.ed.HFI.JXf();
        this.ys = jXf;
        this.HFI = true;
        this.qQ = false;
        this.CjQ = false;
        this.JEb = ed.NONE;
        this.cMH = new ArrayList<>();
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.ed.JEb.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (JEb.this.VN != null) {
                    JEb.this.VN.ZAy(JEb.this.ys.HFI());
                }
            }
        };
        this.par = animatorUpdateListener;
        this.YF = false;
        this.blP = true;
        this.nZD = 255;
        this.zJF = blP.AUTOMATIC;
        this.Vgq = false;
        this.uH = new Matrix();
        this.bE = false;
        jXf.addUpdateListener(animatorUpdateListener);
    }

    private Context Dvk() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    private void OB() {
        if (this.lU != null) {
            return;
        }
        this.lU = new Canvas();
        this.OB = new RectF();
        this.pOH = new Matrix();
        this.DZJ = new Matrix();
        this.RMZ = new Rect();
        this.gp = new RectF();
        this.ms = new com.bytedance.adsdk.ed.ZAy.ZAy();
        this.uBq = new Rect();
        this.SEt = new Rect();
        this.Dvk = new RectF();
    }

    private com.bytedance.adsdk.ed.ed.ZAy SEt() {
        if (getCallback() == null) {
            return null;
        }
        if (this.GEA == null) {
            com.bytedance.adsdk.ed.ed.ZAy zAy = new com.bytedance.adsdk.ed.ed.ZAy(getCallback(), this.ed);
            this.GEA = zAy;
            String str = this.ZAy;
            if (str != null) {
                zAy.ZAy(str);
            }
        }
        return this.GEA;
    }

    private void gp() {
        qQ qQVar = this.f17131pc;
        if (qQVar == null) {
            return;
        }
        this.Vgq = this.zJF.ZAy(Build.VERSION.SDK_INT, qQVar.ZAy(), qQVar.ed());
    }

    private boolean ms() {
        return this.HFI || this.qQ;
    }

    private boolean pOH() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View)) {
            return false;
        }
        ViewParent parent = ((View) callback).getParent();
        return (parent instanceof ViewGroup) && !((ViewGroup) parent).getClipChildren();
    }

    private com.bytedance.adsdk.ed.ed.ed uBq() {
        com.bytedance.adsdk.ed.ed.ed edVar = this.QgL;
        if (edVar != null && !edVar.ZAy(Dvk())) {
            this.QgL = null;
        }
        if (this.QgL == null) {
            this.QgL = new com.bytedance.adsdk.ed.ed.ed(getCallback(), this.TH, this.bzE, this.f17131pc.NJ());
        }
        return this.QgL;
    }

    public YF CjQ() {
        qQ qQVar = this.f17131pc;
        if (qQVar != null) {
            return qQVar.JXf();
        }
        return null;
    }

    public float GEA() {
        return this.ys.NJ();
    }

    public blP HFI() {
        return this.Vgq ? blP.SOFTWARE : blP.HARDWARE;
    }

    public boolean JEb() {
        return this.ycf;
    }

    public boolean JXf() {
        return this.blP;
    }

    public float NJ() {
        return this.ys.cMH();
    }

    public void QgL() {
        this.cMH.clear();
        this.ys.QgL();
        if (isVisible()) {
            return;
        }
        this.JEb = ed.NONE;
    }

    public RectF RMZ() {
        return this.OB;
    }

    public void TH() {
        if (this.VN == null) {
            this.cMH.add(new ZAy() { // from class: com.bytedance.adsdk.ed.JEb.7
                @Override // com.bytedance.adsdk.ed.JEb.ZAy
                public void ZAy(qQ qQVar) {
                    JEb.this.TH();
                }
            });
            return;
        }
        gp();
        if (ms() || nZD() == 0) {
            if (isVisible()) {
                this.ys.bzE();
                this.JEb = ed.NONE;
            } else {
                this.JEb = ed.RESUME;
            }
        }
        if (ms()) {
            return;
        }
        JXf((int) (NJ() < 0.0f ? bzE() : GEA()));
        this.ys.QgL();
        if (isVisible()) {
            return;
        }
        this.JEb = ed.NONE;
    }

    public int VN() {
        return this.ys.getRepeatMode();
    }

    public qQ Vgq() {
        return this.f17131pc;
    }

    public void YF() {
        this.ys.removeAllListeners();
    }

    public void Ztl() {
        this.cMH.clear();
        this.ys.TH();
        if (isVisible()) {
            return;
        }
        this.JEb = ed.NONE;
    }

    public int blP() {
        return (int) this.ys.qQ();
    }

    public float bzE() {
        return this.ys.GEA();
    }

    public void cMH() {
        if (this.ys.isRunning()) {
            this.ys.cancel();
            if (!isVisible()) {
                this.JEb = ed.NONE;
            }
        }
        this.f17131pc = null;
        this.VN = null;
        this.QgL = null;
        this.ys.CjQ();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        ys.ZAy("Drawable#draw");
        try {
            if (this.Vgq) {
                ZAy(canvas, this.VN);
            } else {
                ZAy(canvas);
            }
        } catch (Throwable unused) {
        }
        this.bE = false;
        ys.ed("Drawable#draw");
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.nZD;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        qQ qQVar = this.f17131pc;
        if (qQVar == null) {
            return -1;
        }
        return qQVar.pc().height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        qQ qQVar = this.f17131pc;
        if (qQVar == null) {
            return -1;
        }
        return qQVar.pc().width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public boolean hjQ() {
        if (isVisible()) {
            return this.ys.isRunning();
        }
        ed edVar = this.JEb;
        return edVar == ed.PLAY || edVar == ed.RESUME;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.bE) {
            return;
        }
        this.bE = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return lw();
    }

    public float lU() {
        return this.ys.HFI();
    }

    public boolean lw() {
        com.bytedance.adsdk.ed.HFI.JXf jXf = this.ys;
        if (jXf == null) {
            return false;
        }
        return jXf.isRunning();
    }

    public int nZD() {
        return this.ys.getRepeatCount();
    }

    public void par() {
        if (this.VN == null) {
            this.cMH.add(new ZAy() { // from class: com.bytedance.adsdk.ed.JEb.6
                @Override // com.bytedance.adsdk.ed.JEb.ZAy
                public void ZAy(qQ qQVar) {
                    JEb.this.par();
                }
            });
            return;
        }
        gp();
        if (ms() || nZD() == 0) {
            if (isVisible()) {
                this.ys.par();
                this.JEb = ed.NONE;
            } else {
                this.JEb = ed.PLAY;
            }
        }
        if (ms()) {
            return;
        }
        JXf((int) (NJ() < 0.0f ? bzE() : GEA()));
        this.ys.QgL();
        if (isVisible()) {
            return;
        }
        this.JEb = ed.NONE;
    }

    public String pc() {
        return this.TH;
    }

    public boolean qQ() {
        return this.Vgq;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i7) {
        this.nZD = i7;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z3, boolean z7) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z3, z7);
        if (z3) {
            ed edVar = this.JEb;
            if (edVar == ed.PLAY) {
                par();
            } else if (edVar == ed.RESUME) {
                TH();
            }
        } else if (this.ys.isRunning()) {
            Ztl();
            this.JEb = ed.RESUME;
        } else if (zIsVisible) {
            this.JEb = ed.NONE;
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        par();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        QgL();
    }

    public void uH() {
        this.cMH.clear();
        this.ys.cancel();
        if (isVisible()) {
            return;
        }
        this.JEb = ed.NONE;
    }

    public void uLe() {
        this.ys.removeAllUpdateListeners();
        this.ys.addUpdateListener(this.par);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    public VN ycf() {
        return this.JXf;
    }

    public boolean ys() {
        return this.YF;
    }

    public boolean zJF() {
        return this.NJ == null && this.JXf == null && this.f17131pc.bzE().size() > 0;
    }

    public void HFI(boolean z3) {
        this.CjQ = z3;
    }

    public void JXf(boolean z3) {
        this.lw = z3;
        qQ qQVar = this.f17131pc;
        if (qQVar != null) {
            qQVar.ed(z3);
        }
    }

    public void ZAy(View view) {
        this.NK = view;
    }

    public com.bytedance.adsdk.ed.JXf.JXf.ed ed() {
        return this.VN;
    }

    public void pc(boolean z3) {
        if (this.hjQ == z3) {
            return;
        }
        this.hjQ = z3;
        com.bytedance.adsdk.ed.JXf.JXf.ed edVar = this.VN;
        if (edVar != null) {
            edVar.ZAy(z3);
        }
    }

    public void qQ(boolean z3) {
        this.qQ = z3;
    }

    public void ys(boolean z3) {
        this.ycf = z3;
    }

    public void CjQ(boolean z3) {
        this.ys.JXf(z3);
    }

    public cMH HFI(String str) {
        qQ qQVar = this.f17131pc;
        if (qQVar == null) {
            return null;
        }
        return qQVar.NJ().get(str);
    }

    public View ZAy() {
        return this.NK;
    }

    public void ed(boolean z3) {
        this.YF = z3;
    }

    public void qQ(String str) {
        this.ZAy = str;
        com.bytedance.adsdk.ed.ed.ZAy zAySEt = SEt();
        if (zAySEt != null) {
            zAySEt.ZAy(str);
        }
    }

    public void ys(int i7) {
        this.ys.setRepeatCount(i7);
    }

    public void ZAy(boolean z3, Context context) {
        if (this.uLe == z3) {
            return;
        }
        this.uLe = z3;
        if (this.f17131pc != null) {
            ZAy(context);
        }
    }

    public void ed(final int i7) {
        if (this.f17131pc == null) {
            this.cMH.add(new ZAy() { // from class: com.bytedance.adsdk.ed.JEb.10
                @Override // com.bytedance.adsdk.ed.JEb.ZAy
                public void ZAy(qQ qQVar) {
                    JEb.this.ed(i7);
                }
            });
        } else {
            this.ys.ed(i7 + 0.99f);
        }
    }

    public Bitmap ys(String str) {
        com.bytedance.adsdk.ed.ed.ed edVarUBq = uBq();
        if (edVarUBq != null) {
            return edVarUBq.ZAy(str);
        }
        return null;
    }

    public void JXf(final String str) {
        qQ qQVar = this.f17131pc;
        if (qQVar == null) {
            this.cMH.add(new ZAy() { // from class: com.bytedance.adsdk.ed.JEb.13
                @Override // com.bytedance.adsdk.ed.JEb.ZAy
                public void ZAy(qQ qQVar2) {
                    JEb.this.JXf(str);
                }
            });
            return;
        }
        com.bytedance.adsdk.ed.JXf.HFI hfiJXf = qQVar.JXf(str);
        if (hfiJXf != null) {
            ed((int) (hfiJXf.ZAy + hfiJXf.ed));
            return;
        }
        throw new IllegalArgumentException(AbstractC4549a.g("Cannot find marker with name ", str, "."));
    }

    public void pc(final String str) {
        qQ qQVar = this.f17131pc;
        if (qQVar == null) {
            this.cMH.add(new ZAy() { // from class: com.bytedance.adsdk.ed.JEb.2
                @Override // com.bytedance.adsdk.ed.JEb.ZAy
                public void ZAy(qQ qQVar2) {
                    JEb.this.pc(str);
                }
            });
            return;
        }
        com.bytedance.adsdk.ed.JXf.HFI hfiJXf = qQVar.JXf(str);
        if (hfiJXf != null) {
            int i7 = (int) hfiJXf.ZAy;
            ZAy(i7, ((int) hfiJXf.ed) + i7);
            return;
        }
        throw new IllegalArgumentException(AbstractC4549a.g("Cannot find marker with name ", str, "."));
    }

    public void ed(final float f5) {
        qQ qQVar = this.f17131pc;
        if (qQVar == null) {
            this.cMH.add(new ZAy() { // from class: com.bytedance.adsdk.ed.JEb.11
                @Override // com.bytedance.adsdk.ed.JEb.ZAy
                public void ZAy(qQ qQVar2) {
                    JEb.this.ed(f5);
                }
            });
        } else {
            this.ys.ed(com.bytedance.adsdk.ed.HFI.ys.ZAy(qQVar.HFI(), this.f17131pc.qQ(), f5));
        }
    }

    public void ZAy(boolean z3) {
        if (z3 != this.blP) {
            this.blP = z3;
            com.bytedance.adsdk.ed.JXf.JXf.ed edVar = this.VN;
            if (edVar != null) {
                edVar.ed(z3);
            }
            invalidateSelf();
        }
    }

    public void ed(final String str) {
        qQ qQVar = this.f17131pc;
        if (qQVar == null) {
            this.cMH.add(new ZAy() { // from class: com.bytedance.adsdk.ed.JEb.12
                @Override // com.bytedance.adsdk.ed.JEb.ZAy
                public void ZAy(qQ qQVar2) {
                    JEb.this.ed(str);
                }
            });
            return;
        }
        com.bytedance.adsdk.ed.JXf.HFI hfiJXf = qQVar.JXf(str);
        if (hfiJXf != null) {
            ZAy((int) hfiJXf.ZAy);
            return;
        }
        throw new IllegalArgumentException(AbstractC4549a.g("Cannot find marker with name ", str, "."));
    }

    public void ZAy(String str) {
        this.TH = str;
    }

    public boolean ZAy(qQ qQVar, Context context) {
        if (this.f17131pc == qQVar) {
            return false;
        }
        this.bE = true;
        cMH();
        this.f17131pc = qQVar;
        ZAy(context);
        this.ys.ZAy(qQVar);
        pc(this.ys.getAnimatedFraction());
        Iterator it = new ArrayList(this.cMH).iterator();
        while (it.hasNext()) {
            ZAy zAy = (ZAy) it.next();
            if (zAy != null) {
                zAy.ZAy(qQVar);
            }
            it.remove();
        }
        this.cMH.clear();
        qQVar.ed(this.lw);
        gp();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    public void JXf(float f5) {
        this.ys.JXf(f5);
    }

    public void JXf(final int i7) {
        if (this.f17131pc == null) {
            this.cMH.add(new ZAy() { // from class: com.bytedance.adsdk.ed.JEb.4
                @Override // com.bytedance.adsdk.ed.JEb.ZAy
                public void ZAy(qQ qQVar) {
                    JEb.this.JXf(i7);
                }
            });
        } else {
            this.ys.ZAy(i7);
        }
    }

    public void pc(final float f5) {
        if (this.f17131pc == null) {
            this.cMH.add(new ZAy() { // from class: com.bytedance.adsdk.ed.JEb.5
                @Override // com.bytedance.adsdk.ed.JEb.ZAy
                public void ZAy(qQ qQVar) {
                    JEb.this.pc(f5);
                }
            });
            return;
        }
        ys.ZAy("Drawable#setProgress");
        this.ys.ZAy(this.f17131pc.ZAy(f5));
        ys.ed("Drawable#setProgress");
    }

    public void ed(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.ys.removeUpdateListener(animatorUpdateListener);
    }

    public void ed(Animator.AnimatorListener animatorListener) {
        this.ys.removeListener(animatorListener);
    }

    private void ed(int i7, int i9) {
        Bitmap bitmap = this.Ztl;
        if (bitmap != null && bitmap.getWidth() >= i7 && this.Ztl.getHeight() >= i9) {
            if (this.Ztl.getWidth() > i7 || this.Ztl.getHeight() > i9) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.Ztl, 0, 0, i7, i9);
                this.Ztl = bitmapCreateBitmap;
                this.lU.setBitmap(bitmapCreateBitmap);
                this.bE = true;
                return;
            }
            return;
        }
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(i7, i9, Bitmap.Config.ARGB_8888);
        this.Ztl = bitmapCreateBitmap2;
        this.lU.setBitmap(bitmapCreateBitmap2);
        this.bE = true;
    }

    public void pc(int i7) {
        this.ys.setRepeatMode(i7);
    }

    public void ZAy(blP blp) {
        this.zJF = blp;
        gp();
    }

    private void ZAy(Context context) {
        qQ qQVar = this.f17131pc;
        if (qQVar == null) {
            return;
        }
        com.bytedance.adsdk.ed.JXf.JXf.ed edVar = new com.bytedance.adsdk.ed.JXf.JXf.ed(this, lw.ZAy(qQVar), qQVar.TH(), qQVar, context);
        this.VN = edVar;
        if (this.hjQ) {
            edVar.ZAy(true);
        }
        this.VN.ed(this.blP);
    }

    public void ZAy(final int i7) {
        if (this.f17131pc == null) {
            this.cMH.add(new ZAy() { // from class: com.bytedance.adsdk.ed.JEb.8
                @Override // com.bytedance.adsdk.ed.JEb.ZAy
                public void ZAy(qQ qQVar) {
                    JEb.this.ZAy(i7);
                }
            });
        } else {
            this.ys.ZAy(i7);
        }
    }

    public void ZAy(final float f5) {
        qQ qQVar = this.f17131pc;
        if (qQVar == null) {
            this.cMH.add(new ZAy() { // from class: com.bytedance.adsdk.ed.JEb.9
                @Override // com.bytedance.adsdk.ed.JEb.ZAy
                public void ZAy(qQ qQVar2) {
                    JEb.this.ZAy(f5);
                }
            });
        } else {
            ZAy((int) com.bytedance.adsdk.ed.HFI.ys.ZAy(qQVar.HFI(), this.f17131pc.qQ(), f5));
        }
    }

    public void ZAy(final int i7, final int i9) {
        if (this.f17131pc == null) {
            this.cMH.add(new ZAy() { // from class: com.bytedance.adsdk.ed.JEb.3
                @Override // com.bytedance.adsdk.ed.JEb.ZAy
                public void ZAy(qQ qQVar) {
                    JEb.this.ZAy(i7, i9);
                }
            });
        } else {
            this.ys.ZAy(i7, i9 + 0.99f);
        }
    }

    public void ZAy(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.ys.addUpdateListener(animatorUpdateListener);
    }

    public void ZAy(Animator.AnimatorListener animatorListener) {
        this.ys.addListener(animatorListener);
    }

    public void ZAy(Boolean bool) {
        this.HFI = bool.booleanValue();
    }

    public void ZAy(pc pcVar) {
        this.bzE = pcVar;
        com.bytedance.adsdk.ed.ed.ed edVar = this.QgL;
        if (edVar != null) {
            edVar.ZAy(pcVar);
        }
    }

    public void ZAy(JXf jXf) {
        this.ed = jXf;
        com.bytedance.adsdk.ed.ed.ZAy zAy = this.GEA;
        if (zAy != null) {
            zAy.ZAy(jXf);
        }
    }

    public void ZAy(Map<String, Typeface> map) {
        if (map == this.NJ) {
            return;
        }
        this.NJ = map;
        invalidateSelf();
    }

    public void ZAy(VN vn) {
        this.JXf = vn;
    }

    public Bitmap ZAy(String str, Bitmap bitmap) {
        com.bytedance.adsdk.ed.ed.ed edVarUBq = uBq();
        if (edVarUBq == null) {
            return null;
        }
        Bitmap bitmapZAy = edVarUBq.ZAy(str, bitmap);
        invalidateSelf();
        return bitmapZAy;
    }

    public Typeface ZAy(com.bytedance.adsdk.ed.JXf.JXf jXf) {
        Map<String, Typeface> map = this.NJ;
        if (map != null) {
            String strZAy = jXf.ZAy();
            if (map.containsKey(strZAy)) {
                return map.get(strZAy);
            }
            String strEd = jXf.ed();
            if (map.containsKey(strEd)) {
                return map.get(strEd);
            }
            String str = jXf.ZAy() + "-" + jXf.JXf();
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        com.bytedance.adsdk.ed.ed.ZAy zAySEt = SEt();
        if (zAySEt != null) {
            return zAySEt.ZAy(jXf);
        }
        return null;
    }

    private void ZAy(Canvas canvas) {
        com.bytedance.adsdk.ed.JXf.JXf.ed edVar = this.VN;
        qQ qQVar = this.f17131pc;
        if (edVar == null || qQVar == null) {
            return;
        }
        this.uH.reset();
        if (!getBounds().isEmpty()) {
            this.uH.preScale(r2.width() / qQVar.pc().width(), r2.height() / qQVar.pc().height());
            this.uH.preTranslate(r2.left, r2.top);
        }
        edVar.ZAy(canvas, this.uH, this.nZD);
    }

    private void ZAy(Canvas canvas, com.bytedance.adsdk.ed.JXf.JXf.ed edVar) {
        if (this.f17131pc == null || edVar == null) {
            return;
        }
        OB();
        canvas.getMatrix(this.pOH);
        canvas.getClipBounds(this.RMZ);
        ZAy(this.RMZ, this.gp);
        this.pOH.mapRect(this.gp);
        ZAy(this.gp, this.RMZ);
        if (this.blP) {
            this.OB.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            edVar.ZAy(this.OB, (Matrix) null, false);
        }
        this.pOH.mapRect(this.OB);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        ZAy(this.OB, fWidth, fHeight);
        if (!pOH()) {
            RectF rectF = this.OB;
            Rect rect = this.RMZ;
            rectF.intersect(rect.left, rect.top, rect.right, rect.bottom);
        }
        int iCeil = (int) Math.ceil(this.OB.width());
        int iCeil2 = (int) Math.ceil(this.OB.height());
        if (iCeil == 0 || iCeil2 == 0) {
            return;
        }
        ed(iCeil, iCeil2);
        if (this.bE) {
            this.uH.set(this.pOH);
            this.uH.preScale(fWidth, fHeight);
            Matrix matrix = this.uH;
            RectF rectF2 = this.OB;
            matrix.postTranslate(-rectF2.left, -rectF2.top);
            this.Ztl.eraseColor(0);
            edVar.ZAy(this.lU, this.uH, this.nZD);
            this.pOH.invert(this.DZJ);
            this.DZJ.mapRect(this.Dvk, this.OB);
            ZAy(this.Dvk, this.SEt);
        }
        this.uBq.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.Ztl, this.uBq, this.SEt, this.ms);
    }

    private void ZAy(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    private void ZAy(Rect rect, RectF rectF) {
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
    }

    private void ZAy(RectF rectF, float f5, float f10) {
        rectF.set(rectF.left * f5, rectF.top * f10, rectF.right * f5, rectF.bottom * f10);
    }
}
