package com.bytedance.adsdk.ed;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.adsdk.ed.qQ;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public class HFI extends ImageView {
    private static final String ZAy = "HFI";
    private static final par<Throwable> ed = new par<Throwable>() { // from class: com.bytedance.adsdk.ed.HFI.1
        @Override // com.bytedance.adsdk.ed.par
        public void ZAy(Throwable th) {
            com.bytedance.adsdk.ed.HFI.HFI.ZAy(th);
        }
    };
    private String CjQ;
    private TH<qQ> GEA;
    private int HFI;
    private int JEb;
    private final par<qQ> JXf;
    private qQ NJ;
    private boolean QgL;
    private ZAy RMZ;
    private final Set<pc> TH;
    private long VN;
    private String Vgq;
    private int YF;
    private final Runnable Ztl;
    private Handler blP;
    private final Set<Object> bzE;
    private boolean cMH;
    private int hjQ;
    private ed lU;
    private int lw;
    private com.bytedance.adsdk.ed.JXf.JXf.JXf nZD;
    private boolean par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final par<Throwable> f17125pc;
    private final JEb qQ;
    private JSONArray uH;
    private final Handler uLe;
    private int ycf;
    private par<Throwable> ys;
    private int zJF;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ed.HFI$5, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] ZAy;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            ZAy = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ZAy[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ZAy[ImageView.ScaleType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                ZAy[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static class JXf extends View.BaseSavedState {
        public static final Parcelable.Creator<JXf> CREATOR = new Parcelable.Creator<JXf>() { // from class: com.bytedance.adsdk.ed.HFI.JXf.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
            public JXf createFromParcel(Parcel parcel) {
                return new JXf(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
            public JXf[] newArray(int i7) {
                return new JXf[i7];
            }
        };
        int HFI;
        float JXf;
        String ZAy;
        int ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        boolean f17127pc;
        int qQ;
        String ys;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeString(this.ZAy);
            parcel.writeFloat(this.JXf);
            parcel.writeInt(this.f17127pc ? 1 : 0);
            parcel.writeString(this.ys);
            parcel.writeInt(this.HFI);
            parcel.writeInt(this.qQ);
        }

        public JXf(Parcelable parcelable) {
            super(parcelable);
        }

        private JXf(Parcel parcel) {
            super(parcel);
            this.ZAy = parcel.readString();
            this.JXf = parcel.readFloat();
            this.f17127pc = parcel.readInt() == 1;
            this.ys = parcel.readString();
            this.HFI = parcel.readInt();
            this.qQ = parcel.readInt();
        }
    }

    public interface ZAy {
    }

    public interface ed {
    }

    public enum pc {
        SET_ANIMATION,
        SET_PROGRESS,
        SET_REPEAT_MODE,
        SET_REPEAT_COUNT,
        SET_IMAGE_ASSETS,
        PLAY_OPTION
    }

    public HFI(Context context) {
        super(context);
        this.JXf = new par<qQ>() { // from class: com.bytedance.adsdk.ed.HFI.6
            @Override // com.bytedance.adsdk.ed.par
            public void ZAy(qQ qQVar) {
                HFI.this.setComposition(qQVar);
            }
        };
        this.f17125pc = new par<Throwable>() { // from class: com.bytedance.adsdk.ed.HFI.7
            @Override // com.bytedance.adsdk.ed.par
            public void ZAy(Throwable th) {
                if (HFI.this.HFI != 0) {
                    HFI hfi = HFI.this;
                    hfi.setImageResource(hfi.HFI);
                }
                (HFI.this.ys == null ? HFI.ed : HFI.this.ys).ZAy(th);
            }
        };
        this.HFI = 0;
        this.qQ = new JEb();
        this.cMH = false;
        this.par = false;
        this.QgL = true;
        this.TH = new HashSet();
        this.bzE = new HashSet();
        this.uLe = new Handler(Looper.getMainLooper());
        this.YF = 0;
        this.VN = 0L;
        this.Ztl = new Runnable() { // from class: com.bytedance.adsdk.ed.HFI.4
            @Override // java.lang.Runnable
            public void run() {
                Log.i("TMe", "--==--- timer callback, timer: " + HFI.this.lw + ", " + HFI.this.hjQ);
                if (HFI.this.lw > HFI.this.hjQ) {
                    HFI.YF(HFI.this);
                    com.bytedance.adsdk.ed.JXf.JXf.JXf jXf = HFI.this.nZD;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(HFI.this.lw);
                    jXf.ZAy(sb2.toString());
                    HFI.this.invalidate();
                    HFI.this.GEA();
                    return;
                }
                if (HFI.this.ycf < 0 || HFI.this.zJF < 0) {
                    Log.i("TMe", "--==--- timer end, frame invalid: " + HFI.this.ycf + "," + HFI.this.zJF);
                } else {
                    Log.i("TMe", "--==--- timer end, play anim, startframe: " + HFI.this.ycf);
                    HFI.this.ZAy();
                    HFI hfi = HFI.this;
                    hfi.setFrame(hfi.ycf);
                    HFI.this.ZAy(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.ed.HFI.4.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            if (HFI.this.getFrame() < HFI.this.zJF - 1 || HFI.this.getFrame() >= HFI.this.zJF + 2) {
                                return;
                            }
                            Log.i("TMe", "--==--- timer end, play anim, endframe: " + HFI.this.zJF);
                            HFI.this.ed(this);
                            HFI.this.HFI();
                        }
                    });
                }
                if ((!TextUtils.isEmpty(HFI.this.Vgq) || (HFI.this.uH != null && HFI.this.uH.length() > 0)) && HFI.this.lU != null) {
                    ed unused = HFI.this.lU;
                    String unused2 = HFI.this.Vgq;
                    JSONArray unused3 = HFI.this.uH;
                }
            }
        };
        CjQ();
    }

    public static /* synthetic */ int YF(HFI hfi) {
        int i7 = hfi.lw;
        hfi.lw = i7 - 1;
        return i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public qQ.ZAy getGlobalConfig() {
        qQ qQVarVgq;
        JEb jEb = this.qQ;
        if (jEb == null || (qQVarVgq = jEb.Vgq()) == null) {
            return null;
        }
        return qQVarVgq.par();
    }

    private qQ.ed getGlobalEvent() {
        qQ qQVarVgq;
        JEb jEb = this.qQ;
        if (jEb == null || (qQVarVgq = jEb.Vgq()) == null) {
            return null;
        }
        return qQVarVgq.cMH();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getPlayDelayedELExpressTimeS() {
        qQ qQVarVgq;
        JEb jEb = this.qQ;
        if (jEb == null || (qQVarVgq = jEb.Vgq()) == null) {
            return null;
        }
        return qQVarVgq.JEb();
    }

    private void setCompositionTask(TH<qQ> th) {
        this.TH.add(pc.SET_ANIMATION);
        uLe();
        TH();
        this.GEA = th.ZAy(this.JXf).JXf(this.f17125pc);
    }

    public static /* synthetic */ int ys(HFI hfi) {
        int i7 = hfi.YF;
        hfi.YF = i7 + 1;
        return i7;
    }

    public boolean getClipToCompositionBounds() {
        return this.qQ.JXf();
    }

    public qQ getComposition() {
        return this.NJ;
    }

    public long getDuration() {
        qQ qQVar = this.NJ;
        if (qQVar != null) {
            return (long) qQVar.ys();
        }
        return 0L;
    }

    public int getFrame() {
        return this.qQ.blP();
    }

    public String getImageAssetsFolder() {
        return this.qQ.pc();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.qQ.ys();
    }

    public float getMaxFrame() {
        return this.qQ.GEA();
    }

    public float getMinFrame() {
        return this.qQ.bzE();
    }

    public YF getPerformanceTracker() {
        return this.qQ.CjQ();
    }

    public float getProgress() {
        return this.qQ.lU();
    }

    public blP getRenderMode() {
        return this.qQ.HFI();
    }

    public int getRepeatCount() {
        return this.qQ.nZD();
    }

    public int getRepeatMode() {
        return this.qQ.VN();
    }

    public float getSpeed() {
        return this.qQ.NJ();
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof JEb) && ((JEb) drawable).HFI() == blP.SOFTWARE) {
            this.qQ.invalidateSelf();
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        JEb jEb = this.qQ;
        if (drawable2 == jEb) {
            super.invalidateDrawable(jEb);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.par) {
            return;
        }
        this.qQ.par();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        NJ();
        Handler handler = this.blP;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        JXf();
        ed();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        int i7;
        if (!(parcelable instanceof JXf)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        JXf jXf = (JXf) parcelable;
        super.onRestoreInstanceState(jXf.getSuperState());
        this.CjQ = jXf.ZAy;
        Set<pc> set = this.TH;
        pc pcVar = pc.SET_ANIMATION;
        if (!set.contains(pcVar) && !TextUtils.isEmpty(this.CjQ)) {
            setAnimation(this.CjQ);
        }
        this.JEb = jXf.ed;
        if (!this.TH.contains(pcVar) && (i7 = this.JEb) != 0) {
            setAnimation(i7);
        }
        if (!this.TH.contains(pc.SET_PROGRESS)) {
            ZAy(jXf.JXf, false);
        }
        if (!this.TH.contains(pc.PLAY_OPTION) && jXf.f17127pc) {
            ZAy();
        }
        if (!this.TH.contains(pc.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(jXf.ys);
        }
        if (!this.TH.contains(pc.SET_REPEAT_MODE)) {
            setRepeatMode(jXf.HFI);
        }
        if (this.TH.contains(pc.SET_REPEAT_COUNT)) {
            return;
        }
        setRepeatCount(jXf.qQ);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        JXf jXf = new JXf(super.onSaveInstanceState());
        jXf.ZAy = this.CjQ;
        jXf.ed = this.JEb;
        jXf.JXf = this.qQ.lU();
        jXf.f17127pc = this.qQ.hjQ();
        jXf.ys = this.qQ.pc();
        jXf.HFI = this.qQ.VN();
        jXf.qQ = this.qQ.nZD();
        return jXf;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int[][] iArr;
        com.bytedance.adsdk.ed.JXf.JXf.ZAy ZAy2 = ZAy(motionEvent);
        if (ZAy2 == null) {
            if (getGlobalConfig() == null || getGlobalConfig().ZAy != 1) {
                return super.onTouchEvent(motionEvent);
            }
            return false;
        }
        String strJEb = ZAy2.JEb();
        if (ZAy2 instanceof com.bytedance.adsdk.ed.JXf.JXf.ed) {
            if (getGlobalConfig() == null || getGlobalConfig().ZAy != 1) {
                return super.onTouchEvent(motionEvent);
            }
            return false;
        }
        if (strJEb != null && strJEb.startsWith("CSJCLOSE")) {
            NJ();
        }
        cMH cmhZAy = ZAy(ZAy2.ys());
        if (cmhZAy != null && motionEvent.getAction() == 1) {
            ZAy(strJEb, cmhZAy.ys(), cmhZAy.qQ());
            int[][] iArrHFI = cmhZAy.HFI();
            if (iArrHFI != null) {
                ZAy(iArrHFI);
            } else if (getGlobalEvent() != null && (iArr = getGlobalEvent().ed) != null) {
                ZAy(iArr);
            }
        }
        if (strJEb == null || !strJEb.startsWith("CSJNTP")) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    public void setAnimation(int i7) {
        this.JEb = i7;
        this.CjQ = null;
        setCompositionTask(ZAy(i7));
    }

    public void setAnimationFromJson(String str) {
        ZAy(str, (String) null);
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.QgL ? CjQ.ZAy(getContext(), str) : CjQ.ZAy(getContext(), str, (String) null));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z3) {
        this.qQ.ys(z3);
    }

    public void setCacheComposition(boolean z3) {
        this.QgL = z3;
    }

    public void setClipToCompositionBounds(boolean z3) {
        this.qQ.ZAy(z3);
    }

    public void setComposition(qQ qQVar) {
        if (ys.ZAy) {
            Log.v(ZAy, "Set Composition \n".concat(String.valueOf(qQVar)));
        }
        this.qQ.setCallback(this);
        this.NJ = qQVar;
        this.cMH = true;
        boolean zZAy = this.qQ.ZAy(qQVar, getContext().getApplicationContext());
        this.cMH = false;
        if (getDrawable() != this.qQ || zZAy) {
            if (!zZAy) {
                YF();
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator<Object> it = this.bzE.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        this.qQ.qQ(str);
    }

    public void setFailureListener(par<Throwable> parVar) {
        this.ys = parVar;
    }

    public void setFallbackResource(int i7) {
        this.HFI = i7;
    }

    public void setFontAssetDelegate(com.bytedance.adsdk.ed.JXf jXf) {
        this.qQ.ZAy(jXf);
    }

    public void setFontMap(Map<String, Typeface> map) {
        this.qQ.ZAy(map);
    }

    public void setFrame(int i7) {
        this.qQ.JXf(i7);
    }

    public void setIgnoreDisabledSystemAnimations(boolean z3) {
        this.qQ.qQ(z3);
    }

    public void setImageAssetDelegate(com.bytedance.adsdk.ed.pc pcVar) {
        this.qQ.ZAy(pcVar);
    }

    public void setImageAssetsFolder(String str) {
        this.qQ.ZAy(str);
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        TH();
        super.setImageBitmap(bitmap);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        TH();
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i7) {
        TH();
        super.setImageResource(i7);
    }

    public void setLottieAnimListener(ZAy zAy) {
        this.RMZ = zAy;
    }

    public void setLottieClicklistener(ed edVar) {
        this.lU = edVar;
    }

    public void setMaintainOriginalImageBounds(boolean z3) {
        this.qQ.ed(z3);
    }

    public void setMaxFrame(int i7) {
        this.qQ.ed(i7);
    }

    public void setMaxProgress(float f5) {
        this.qQ.ed(f5);
    }

    public void setMinAndMaxFrame(String str) {
        this.qQ.pc(str);
    }

    public void setMinFrame(int i7) {
        this.qQ.ZAy(i7);
    }

    public void setMinProgress(float f5) {
        this.qQ.ZAy(f5);
    }

    public void setOutlineMasksAndMattes(boolean z3) {
        this.qQ.pc(z3);
    }

    public void setPerformanceTrackingEnabled(boolean z3) {
        this.qQ.JXf(z3);
    }

    public void setProgress(float f5) {
        ZAy(f5, true);
    }

    public void setRenderMode(blP blp) {
        this.qQ.ZAy(blp);
    }

    public void setRepeatCount(int i7) {
        this.TH.add(pc.SET_REPEAT_COUNT);
        this.qQ.ys(i7);
    }

    public void setRepeatMode(int i7) {
        this.TH.add(pc.SET_REPEAT_MODE);
        this.qQ.pc(i7);
    }

    public void setSafeMode(boolean z3) {
        this.qQ.HFI(z3);
    }

    public void setSpeed(float f5) {
        this.qQ.JXf(f5);
    }

    public void setTextDelegate(VN vn) {
        this.qQ.ZAy(vn);
    }

    public void setUseCompositionFrameRate(boolean z3) {
        this.qQ.CjQ(z3);
    }

    public void setView(View view) {
        this.qQ.ZAy(view);
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        JEb jEb;
        if (!this.cMH && drawable == (jEb = this.qQ) && jEb.lw()) {
            HFI();
        } else if (!this.cMH && (drawable instanceof JEb)) {
            JEb jEb2 = (JEb) drawable;
            if (jEb2.lw()) {
                jEb2.Ztl();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    private void CjQ() {
        setSaveEnabled(false);
        this.QgL = true;
        setFallbackResource(0);
        setImageAssetsFolder("");
        ZAy(0.0f, false);
        ZAy(false, getContext().getApplicationContext());
        setIgnoreDisabledSystemAnimations(false);
        this.qQ.ZAy(Boolean.valueOf(com.bytedance.adsdk.ed.HFI.HFI.ZAy(getContext()) != 0.0f));
        JEb();
        cMH();
        QgL();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void GEA() {
        this.uLe.postDelayed(this.Ztl, 1000L);
    }

    private void JEb() {
        ZAy(new Animator.AnimatorListener() { // from class: com.bytedance.adsdk.ed.HFI.8
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                HFI.this.ed(this);
                HFI.this.bzE();
                HFI.this.par();
            }
        });
    }

    private void JXf(Matrix matrix, float f5, float f10, float f11, float f12) {
        matrix.postTranslate((f5 - f11) / 2.0f, (f10 - f12) / 2.0f);
    }

    private void NJ() {
        this.uLe.removeCallbacksAndMessages(null);
    }

    private void QgL() {
        ZAy(new Animator.AnimatorListener() { // from class: com.bytedance.adsdk.ed.HFI.11
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                VN vnYcf;
                final long jElapsedRealtime = SystemClock.elapsedRealtime() - HFI.this.VN;
                HFI.this.ed(this);
                String playDelayedELExpressTimeS = HFI.this.getPlayDelayedELExpressTimeS();
                if (!TextUtils.isEmpty(playDelayedELExpressTimeS) && (vnYcf = HFI.this.qQ.ycf()) != null) {
                    try {
                        int i7 = Integer.parseInt(vnYcf.ZAy(playDelayedELExpressTimeS)) * 1000;
                        if (HFI.this.VN > 0) {
                            long jElapsedRealtime2 = (HFI.this.VN + ((long) i7)) - SystemClock.elapsedRealtime();
                            Log.i("TMe", "--==-- lottie delayed time: ".concat(String.valueOf(jElapsedRealtime2)));
                            if (jElapsedRealtime2 > 0) {
                                HFI.this.HFI();
                                HFI.this.setVisibility(8);
                                if (HFI.this.blP == null) {
                                    HFI.this.blP = new Handler(Looper.getMainLooper());
                                }
                                HFI.this.blP.removeCallbacksAndMessages(null);
                                HFI.this.blP.postDelayed(new Runnable() { // from class: com.bytedance.adsdk.ed.HFI.11.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        Log.i("TMe", "--==-- lottie real start play");
                                        HFI.this.setVisibility(0);
                                        HFI.this.ZAy();
                                        HFI.this.ZAy(jElapsedRealtime);
                                    }
                                }, jElapsedRealtime2);
                                return;
                            }
                        }
                    } catch (NumberFormatException unused) {
                    }
                }
                HFI.this.ZAy(jElapsedRealtime);
            }
        });
    }

    private void TH() {
        TH<qQ> th = this.GEA;
        if (th != null) {
            th.ed(this.JXf);
            this.GEA.pc(this.f17125pc);
        }
    }

    private void YF() {
        boolean zPc = pc();
        setImageDrawable(null);
        setImageDrawable(this.qQ);
        if (zPc) {
            this.qQ.TH();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bzE() {
        JEb jEb;
        int i7;
        int i9;
        final int i10;
        if (this.NJ == null || (jEb = this.qQ) == null) {
            return;
        }
        VN vnYcf = jEb.ycf();
        qQ.JXf jXfCjQ = this.NJ.CjQ();
        if (jXfCjQ == null || vnYcf == null) {
            return;
        }
        final int i11 = jXfCjQ.ZAy;
        if (i11 < 0) {
            Log.i("TMe", "--==--- timer fail, ke is invalid: ".concat(String.valueOf(i11)));
            return;
        }
        int[] iArr = jXfCjQ.ys;
        final int i12 = -1;
        if (iArr == null || iArr.length < 2) {
            i7 = -1;
            i9 = -1;
        } else {
            i9 = iArr[0];
            i7 = iArr[1];
        }
        String strZAy = vnYcf.ZAy(jXfCjQ.JXf);
        String strZAy2 = vnYcf.ZAy(jXfCjQ.f17194pc);
        try {
            i10 = Integer.parseInt(strZAy);
            try {
                i12 = Integer.parseInt(strZAy2);
            } catch (NumberFormatException unused) {
            }
        } catch (NumberFormatException unused2) {
            i10 = -1;
        }
        Log.i("TMe", "--==--- prepare timer, startS: " + i10 + ", lenS: " + i12);
        if (TextUtils.isEmpty(jXfCjQ.ed)) {
            Log.i("TMe", "--==--- timer fail, id is invalid: " + jXfCjQ.ed);
            return;
        }
        Log.i("TMe", "--==--- timer, id:" + jXfCjQ.ed);
        com.bytedance.adsdk.ed.JXf.JXf.JXf JXf2 = JXf(jXfCjQ.ed);
        if (JXf2 != null) {
            Log.i("TMe", "--==--- timer success");
            this.Vgq = jXfCjQ.HFI;
            this.uH = jXfCjQ.qQ;
            this.nZD = JXf2;
            this.lw = i10;
            this.hjQ = i10 - i12;
            this.ycf = i9;
            this.zJF = i7;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.lw);
            JXf2.ZAy(sb2.toString());
            ZAy(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.ed.HFI.3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    if (HFI.this.getFrame() < i11 - 1 || HFI.this.getFrame() >= i11 + 2) {
                        return;
                    }
                    Log.i("TMe", "--==--- enter timer point, frame: " + HFI.this.getFrame());
                    HFI.this.ed(this);
                    if (i10 < 0 || i12 < 0) {
                        Log.i("TMe", "--==--- enter timer callback, NOT start timer");
                    } else {
                        Log.i("TMe", "--==--- enter timer callback, start timer");
                        HFI.this.GEA();
                    }
                    HFI.this.HFI();
                }
            });
        }
    }

    private void cMH() {
        ZAy(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.ed.HFI.9
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i7;
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (!(animatedValue instanceof Float) || ((Float) animatedValue).floatValue() < 0.98f) {
                    return;
                }
                HFI.ys(HFI.this);
                qQ.ZAy globalConfig = HFI.this.getGlobalConfig();
                if (globalConfig != null && (i7 = globalConfig.f17195pc) > 0 && i7 > HFI.this.YF) {
                    HFI.this.bzE();
                    HFI.this.ZAy();
                    HFI.this.setProgress(0.0f);
                } else {
                    HFI.this.ed(this);
                    if (HFI.this.RMZ != null) {
                        ZAy unused = HFI.this.RMZ;
                    }
                }
            }
        });
    }

    private void ed(RectF rectF, RectF rectF2) {
        float width = getWidth();
        float height = getHeight();
        float fWidth = this.qQ.getBounds().width();
        float fHeight = this.qQ.getBounds().height();
        if (width == 0.0f || height == 0.0f || fWidth == 0.0f || fHeight == 0.0f) {
            return;
        }
        Matrix matrix = new Matrix();
        int i7 = AnonymousClass5.ZAy[getScaleType().ordinal()];
        if (i7 == 1) {
            ZAy(matrix, width, height, fWidth, fHeight);
        } else if (i7 == 2) {
            ed(matrix, width, height, fWidth, fHeight);
        } else if (i7 == 3) {
            JXf(matrix, width, height, fWidth, fHeight);
        } else if (i7 == 4) {
            pc(matrix, width, height, fWidth, fHeight);
        }
        matrix.mapRect(rectF, rectF2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void par() {
        final qQ.ZAy globalConfig = getGlobalConfig();
        if (globalConfig == null || globalConfig.ys <= 0) {
            return;
        }
        if (TextUtils.isEmpty(globalConfig.HFI) && globalConfig.qQ == null) {
            return;
        }
        int maxFrame = globalConfig.ys;
        if (maxFrame > getMaxFrame()) {
            maxFrame = (int) getMaxFrame();
        }
        final float maxFrame2 = maxFrame / getMaxFrame();
        ZAy(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.ed.HFI.10
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (!(animatedValue instanceof Float) || ((Float) animatedValue).floatValue() < maxFrame2) {
                    return;
                }
                HFI.this.ed(this);
                if (HFI.this.lU != null) {
                    ed unused = HFI.this.lU;
                }
            }
        });
    }

    private void pc(Matrix matrix, float f5, float f10, float f11, float f12) {
        if (f11 >= f5 || f12 >= f10) {
            if (f11 / f12 >= f5 / f10) {
                float f13 = f5 / f11;
                matrix.preScale(f13, f13);
                matrix.postTranslate(0.0f, (f10 - (f12 * f13)) / 2.0f);
                return;
            } else {
                float f14 = f10 / f12;
                matrix.preScale(f14, f14);
                matrix.postTranslate((f5 - (f11 * f14)) / 2.0f, 0.0f);
                return;
            }
        }
        if (f11 / f12 >= f5 / f10) {
            float f15 = f5 / f11;
            matrix.preScale(f15, f15);
            matrix.postTranslate(0.0f, (f10 - (f12 * f15)) / 2.0f);
        } else {
            float f16 = f10 / f12;
            matrix.preScale(f16, f16);
            matrix.postTranslate((f5 - (f11 * f16)) / 2.0f, 0.0f);
        }
    }

    private void uLe() {
        this.NJ = null;
        this.qQ.cMH();
    }

    public void HFI() {
        this.par = false;
        this.qQ.Ztl();
    }

    public void setMaxFrame(String str) {
        this.qQ.JXf(str);
    }

    public void setMinFrame(String str) {
        this.qQ.ed(str);
    }

    public void ys() {
        this.TH.add(pc.PLAY_OPTION);
        this.qQ.uH();
    }

    private com.bytedance.adsdk.ed.JXf.JXf.JXf JXf(String str) {
        com.bytedance.adsdk.ed.JXf.JXf.ed edVarEd;
        JEb jEb = this.qQ;
        if (jEb == null || (edVarEd = jEb.ed()) == null) {
            return null;
        }
        return ZAy(edVarEd, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(long j) {
        Map<String, Object> map;
        qQ.ZAy globalConfig = getGlobalConfig();
        if (this.RMZ != null) {
            HashMap map2 = new HashMap();
            map2.put("duration", Long.valueOf(j));
            if (globalConfig == null || (map = globalConfig.ed) == null || map.isEmpty()) {
                return;
            }
            map2.putAll(globalConfig.ed);
        }
    }

    public void setAnimation(String str) {
        this.CjQ = str;
        this.JEb = 0;
        setCompositionTask(ed(str));
    }

    public void JXf() {
        this.qQ.YF();
    }

    private cMH ZAy(String str) {
        JEb jEb;
        qQ qQVarVgq;
        Map<String, cMH> mapNJ;
        if (TextUtils.isEmpty(str) || (jEb = this.qQ) == null || (qQVarVgq = jEb.Vgq()) == null || (mapNJ = qQVarVgq.NJ()) == null) {
            return null;
        }
        return mapNJ.get(str);
    }

    public boolean pc() {
        return this.qQ.lw();
    }

    private void ed(Matrix matrix, float f5, float f10, float f11, float f12) {
        if (f11 < f5 && f12 < f10) {
            matrix.postTranslate((f5 - f11) / 2.0f, (f10 - f12) / 2.0f);
            return;
        }
        if (f11 / f12 >= f5 / f10) {
            float f13 = f5 / f11;
            matrix.preScale(f13, f13);
            matrix.postTranslate(0.0f, (f10 - (f12 * f13)) / 2.0f);
        } else {
            float f14 = f10 / f12;
            matrix.preScale(f14, f14);
            matrix.postTranslate((f5 - (f11 * f14)) / 2.0f, 0.0f);
        }
    }

    private void ZAy(int[][] iArr) {
        if (iArr == null || iArr.length == 0) {
            return;
        }
        try {
            int[] iArr2 = iArr[0];
            int i7 = iArr2[0];
            final int i9 = iArr2[1];
            if (i7 < 0 || i9 < 0) {
                return;
            }
            Log.i("TMe", "--==--- inel enter, play anim, startframe: ".concat(String.valueOf(i7)));
            NJ();
            ZAy();
            setFrame(i7);
            ZAy(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.ed.HFI.12
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    if (HFI.this.getFrame() < i9 - 1 || HFI.this.getFrame() >= i9 + 2) {
                        return;
                    }
                    Log.i("TMe", "--==--- inel enter, play anim end, endframe: " + i9 + ", realFrame: " + HFI.this.getFrame());
                    HFI.this.ed(this);
                    HFI.this.HFI();
                }
            });
        } catch (Throwable unused) {
        }
    }

    private TH<qQ> ed(final String str) {
        if (isInEditMode()) {
            return new TH<>(new Callable<QgL<qQ>>() { // from class: com.bytedance.adsdk.ed.HFI.2
                @Override // java.util.concurrent.Callable
                /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
                public QgL<qQ> call() throws Exception {
                    return HFI.this.QgL ? CjQ.JXf(HFI.this.getContext(), str) : CjQ.JXf(HFI.this.getContext(), str, null);
                }
            }, true);
        }
        return this.QgL ? CjQ.ed(getContext(), str) : CjQ.ed(getContext(), str, (String) null);
    }

    public void ed(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.qQ.ed(animatorUpdateListener);
    }

    private void ZAy(String str, String str2, JSONArray jSONArray) {
        qQ.ed globalEvent = getGlobalEvent();
        if (globalEvent != null && str != null) {
            if (TextUtils.isEmpty(str2) && !str.contains("CSJNO")) {
                str2 = globalEvent.ZAy;
            }
            if ((jSONArray == null || jSONArray.length() <= 0) && !str.contains("CSJLELNO")) {
                jSONArray = globalEvent.JXf;
            }
        }
        if (!TextUtils.isEmpty(str2) || jSONArray == null) {
            return;
        }
        jSONArray.length();
    }

    public void ed() {
        this.qQ.uLe();
    }

    public void ed(Animator.AnimatorListener animatorListener) {
        this.qQ.ed(animatorListener);
    }

    private com.bytedance.adsdk.ed.JXf.JXf.ZAy ZAy(MotionEvent motionEvent) {
        com.bytedance.adsdk.ed.JXf.JXf.ed edVarEd;
        JEb jEb = this.qQ;
        if (jEb == null || (edVarEd = jEb.ed()) == null) {
            return null;
        }
        return ZAy(edVarEd, motionEvent);
    }

    private com.bytedance.adsdk.ed.JXf.JXf.ZAy ZAy(com.bytedance.adsdk.ed.JXf.JXf.ed edVar, MotionEvent motionEvent) {
        com.bytedance.adsdk.ed.JXf.JXf.ZAy ZAy2;
        for (com.bytedance.adsdk.ed.JXf.JXf.ZAy zAy : edVar.QgL()) {
            if (zAy instanceof com.bytedance.adsdk.ed.JXf.JXf.ed) {
                if (zAy.CjQ() && zAy.HFI() > 0.0f) {
                    RectF rectF = new RectF();
                    zAy.ZAy(rectF, zAy.pc(), true);
                    if (rectF.width() >= 3.0f && rectF.height() >= 3.0f && (ZAy2 = ZAy((com.bytedance.adsdk.ed.JXf.JXf.ed) zAy, motionEvent)) != null) {
                        return ZAy2;
                    }
                }
            } else if (zAy.CjQ() && zAy.HFI() > 0.0f) {
                RectF rectF2 = new RectF();
                JEb jEb = this.qQ;
                if (jEb != null && jEb.qQ()) {
                    zAy.ZAy(rectF2, zAy.pc(), true);
                    RectF rectFRMZ = this.qQ.RMZ();
                    if (rectFRMZ != null) {
                        ZAy(rectF2, rectFRMZ);
                    }
                } else {
                    RectF rectF3 = new RectF();
                    zAy.ZAy(rectF3, zAy.pc(), true);
                    ed(rectF2, rectF3);
                }
                if (ZAy(motionEvent, rectF2)) {
                    return zAy;
                }
            }
        }
        return null;
    }

    private boolean ZAy(MotionEvent motionEvent, RectF rectF) {
        if (motionEvent != null && rectF != null) {
            float x3 = motionEvent.getX();
            float y10 = motionEvent.getY();
            if (x3 >= rectF.left && x3 <= rectF.right && y10 >= rectF.top && y10 <= rectF.bottom) {
                return true;
            }
        }
        return false;
    }

    private void ZAy(RectF rectF, RectF rectF2) {
        float width = getWidth();
        float height = getHeight();
        float fWidth = rectF2.width();
        float fHeight = rectF2.height();
        if (width == 0.0f || height == 0.0f || fWidth == 0.0f || fHeight == 0.0f) {
            return;
        }
        Matrix matrix = new Matrix();
        int i7 = AnonymousClass5.ZAy[getScaleType().ordinal()];
        if (i7 == 1) {
            ZAy(matrix, width, height, fWidth, fHeight);
        } else if (i7 == 2) {
            ed(matrix, width, height, fWidth, fHeight);
        } else if (i7 == 3) {
            JXf(matrix, width, height, fWidth, fHeight);
        } else if (i7 == 4) {
            pc(matrix, width, height, fWidth, fHeight);
        }
        matrix.mapRect(rectF);
    }

    private void ZAy(Matrix matrix, float f5, float f10, float f11, float f12) {
        if (f11 / f12 >= f5 / f10) {
            float f13 = f10 / f12;
            matrix.preScale(f13, f13);
            matrix.postTranslate(-(((f11 * f13) - f5) / 2.0f), 0.0f);
        } else {
            float f14 = f5 / f11;
            matrix.preScale(f14, f14);
            matrix.postTranslate(0.0f, -(((f12 * f14) - f10) / 2.0f));
        }
    }

    public void ZAy(boolean z3, Context context) {
        this.qQ.ZAy(z3, context);
    }

    private TH<qQ> ZAy(final int i7) {
        if (isInEditMode()) {
            return new TH<>(new Callable<QgL<qQ>>() { // from class: com.bytedance.adsdk.ed.HFI.13
                @Override // java.util.concurrent.Callable
                /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
                public QgL<qQ> call() throws Exception {
                    return HFI.this.QgL ? CjQ.ed(HFI.this.getContext(), i7) : CjQ.ed(HFI.this.getContext(), i7, (String) null);
                }
            }, true);
        }
        return this.QgL ? CjQ.ZAy(getContext(), i7) : CjQ.ZAy(getContext(), i7, (String) null);
    }

    public void ZAy(String str, String str2) {
        ZAy(new ByteArrayInputStream(str.getBytes()), str2);
    }

    public void ZAy(InputStream inputStream, String str) {
        setCompositionTask(CjQ.ZAy(inputStream, str));
    }

    private com.bytedance.adsdk.ed.JXf.JXf.JXf ZAy(com.bytedance.adsdk.ed.JXf.JXf.ed edVar, String str) {
        for (com.bytedance.adsdk.ed.JXf.JXf.ZAy zAy : edVar.QgL()) {
            if (zAy instanceof com.bytedance.adsdk.ed.JXf.JXf.ed) {
                com.bytedance.adsdk.ed.JXf.JXf.JXf jXfZAy = ZAy((com.bytedance.adsdk.ed.JXf.JXf.ed) zAy, str);
                if (jXfZAy != null) {
                    return jXfZAy;
                }
            } else if (TextUtils.equals(str, zAy.JEb()) && (zAy instanceof com.bytedance.adsdk.ed.JXf.JXf.JXf)) {
                return (com.bytedance.adsdk.ed.JXf.JXf.JXf) zAy;
            }
        }
        return null;
    }

    public void ZAy() {
        if (this.VN == 0) {
            this.VN = SystemClock.elapsedRealtime();
        }
        this.TH.add(pc.PLAY_OPTION);
        this.qQ.par();
    }

    public void ZAy(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.qQ.ZAy(animatorUpdateListener);
    }

    public void ZAy(Animator.AnimatorListener animatorListener) {
        this.qQ.ZAy(animatorListener);
    }

    public void ZAy(boolean z3) {
        this.qQ.ys(z3 ? -1 : 0);
    }

    public Bitmap ZAy(String str, Bitmap bitmap) {
        return this.qQ.ZAy(str, bitmap);
    }

    private void ZAy(float f5, boolean z3) {
        if (z3) {
            this.TH.add(pc.SET_PROGRESS);
        }
        this.qQ.pc(f5);
    }
}
