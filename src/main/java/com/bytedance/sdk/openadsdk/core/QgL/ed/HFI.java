package com.bytedance.sdk.openadsdk.core.QgL.ed;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf;
import com.bytedance.sdk.component.utils.YF;
import com.bytedance.sdk.component.utils.uH;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.CjQ.ycf;
import com.bytedance.sdk.openadsdk.core.JEb;
import com.bytedance.sdk.openadsdk.core.QgL.ed.JXf;
import com.bytedance.sdk.openadsdk.core.bzE;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uBq;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.pc.qQ;
import com.bytedance.sdk.openadsdk.pc.ys.ed.GEA;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class HFI extends com.bytedance.sdk.openadsdk.core.ys.JXf implements JXf.ZAy, uH.ZAy, JXf.ZAy {
    private final AtomicBoolean Bc;
    protected ImageView CjQ;
    private ViewTreeObserver.OnGlobalLayoutListener DZJ;
    private final String Dvk;
    protected boolean GEA;
    public qQ HFI;
    protected ImageView JEb;
    protected FrameLayout JXf;
    public ed NJ;
    private final AtomicBoolean NK;
    private View OB;
    protected String QgL;
    private final boolean RMZ;
    private boolean SEt;
    protected int TH;
    private boolean VN;
    private boolean Vgq;
    private final ViewTreeObserver.OnScrollChangedListener XC;
    private ViewGroup YF;
    protected final hjQ ZAy;
    private boolean Ztl;
    private final Runnable bE;
    private boolean blP;
    boolean bzE;
    protected ImageView cMH;
    protected JXf ed;
    private final Handler gp;
    private long lU;
    private boolean ms;
    private String nZD;
    private JXf.InterfaceC0045JXf pOH;
    protected boolean par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    protected boolean f18495pc;
    protected RelativeLayout qQ;
    private long uBq;
    private boolean uH;
    private final Context uLe;
    private String ycf;
    public boolean ys;
    private boolean zJF;
    private static final Integer lw = 0;
    private static final Integer hjQ = 1;

    public interface ZAy {
        void ZAy(View view, int i7);
    }

    public interface ed {
        void ZAy(boolean z3, long j, long j9, long j10, boolean z7);
    }

    public HFI(Context context, hjQ hjq, boolean z3, qQ qQVar) {
        this(context, hjq, z3, "embeded_ad", false, false, qQVar);
    }

    private boolean RMZ() {
        return 2 == uLe.pc().ed(this.ZAy.mwh());
    }

    private void VN() {
        JXf jXf = this.ed;
        if (jXf == null) {
            return;
        }
        jXf.pc(this.blP);
        this.ed.ZAy((JXf.ZAy) this);
        this.ed.ZAy((JXf.ZAy) this);
    }

    private boolean Vgq() {
        if (ms() || !zJF()) {
            return false;
        }
        return com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ZAy("sp_multi_native_video_data", "key_video_is_from_detail_page", false) || com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ZAy("sp_multi_native_video_data", "key_video_isfromvideodetailpage", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YF() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Handler handler = this.gp;
        if (handler == null || jElapsedRealtime - this.uBq <= 500) {
            return;
        }
        this.uBq = jElapsedRealtime;
        handler.sendEmptyMessageDelayed(1, 500L);
    }

    private void Ztl() {
        this.gp.removeMessages(1);
        bzE.JXf().removeCallbacks(this.bE);
    }

    private void blP() {
        this.ed = new JXf(this.uLe, this.JXf, this.ZAy, this.QgL, !ms(), this.Vgq, this.uH, this.HFI);
        VN();
        if (this.DZJ == null) {
            this.DZJ = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.core.QgL.ed.HFI.3
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    HFI hfi;
                    JXf jXf;
                    if (HFI.this.YF == null || HFI.this.YF.getViewTreeObserver() == null || (jXf = (hfi = HFI.this).ed) == null) {
                        return;
                    }
                    jXf.ZAy(hfi.YF.getWidth(), HFI.this.YF.getHeight());
                    HFI.this.YF.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    HFI.this.DZJ = null;
                }
            };
            this.YF.getViewTreeObserver().addOnGlobalLayoutListener(this.DZJ);
        }
    }

    private boolean gp() {
        return 5 == uLe.pc().ed(this.ZAy.mwh());
    }

    private void hjQ() {
        if (!this.NK.get()) {
            this.NK.set(true);
            JXf jXf = this.ed;
            if (jXf != null) {
                jXf.ZAy(true, 3);
            }
        }
        this.Bc.set(false);
    }

    private void lU() {
        if (this.ed == null || ms()) {
            return;
        }
        if ((!zJF() || com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ZAy("sp_multi_native_video_data", "key_video_is_update_flag", false)) && zJF()) {
            long jJEb = this.ed.JEb();
            long jQQ = this.ed.qQ() + jJEb;
            boolean zZAy = com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ZAy("sp_multi_native_video_data", "key_native_video_complete", false);
            long jZAy = com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ZAy("sp_multi_native_video_data", "key_video_current_play_position", 0L);
            long jZAy2 = com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ZAy("sp_multi_native_video_data", "key_video_total_play_duration", jQQ);
            long jZAy3 = com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ZAy("sp_multi_native_video_data", "key_video_duration", jJEb);
            com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ZAy("sp_multi_native_video_data", "key_video_is_update_flag", Boolean.FALSE);
            this.ed.ed(zZAy);
            this.ed.ed(jZAy);
            this.ed.JXf(jZAy2);
            this.ed.pc(jZAy3);
        }
    }

    private void lw() {
        this.NJ = null;
        if (this.ed != null && !ms()) {
            this.ed.Dvk();
        }
        par();
        ZAy(false);
        hjQ();
    }

    private boolean ms() {
        return this.VN;
    }

    private void nZD() {
        JXf jXf = this.ed;
        if (jXf == null) {
            blP();
        } else if (jXf != null && !ms()) {
            this.ed.NJ();
        }
        if (this.ed == null || !this.NK.get()) {
            return;
        }
        this.NK.set(false);
        ed();
        if (!CjQ()) {
            if (this.ed.TH()) {
                this.ed.TH();
                ed(true);
                return;
            } else {
                qQ();
                DZJ.ZAy((View) this.qQ, 0);
                return;
            }
        }
        DZJ.ZAy((View) this.qQ, 8);
        ImageView imageView = this.JEb;
        if (imageView != null) {
            DZJ.ZAy((View) imageView, 8);
        }
        hjQ hjq = this.ZAy;
        if (hjq == null || hjq.JA() == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.QgL.ZAy.ed edVarZAy = hjQ.ZAy(CacheDirFactory.getICacheDir(this.ZAy.DI()).JXf(), this.ZAy);
        edVarZAy.ed(this.ZAy.dsM());
        edVarZAy.ed(this.YF.getWidth());
        edVarZAy.JXf(this.YF.getHeight());
        edVarZAy.JXf(this.ZAy.ae());
        edVarZAy.ZAy(0L);
        edVarZAy.ZAy(JEb());
        ZAy(edVarZAy);
        this.ed.ZAy(edVarZAy);
        this.ed.ed(false);
    }

    private void pc() {
        ZAy(0L, 0);
        this.pOH = null;
    }

    private void uBq() {
        DZJ.ys(this.JEb);
        DZJ.ys(this.qQ);
    }

    private void uH() {
        if (ms() || !zJF()) {
            return;
        }
        Boolean bool = Boolean.FALSE;
        com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ZAy("sp_multi_native_video_data", "key_video_isfromvideodetailpage", bool);
        com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ZAy("sp_multi_native_video_data", "key_video_is_from_detail_page", bool);
    }

    private void ycf() {
        this.ms = QgL();
        Dvk.ZAy(this.bE);
    }

    private void ys() {
        addView(ZAy(this.uLe));
        blP();
        addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.QgL.ed.HFI.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                HFI.this.YF();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                HFI.this.YF();
            }
        });
    }

    private boolean zJF() {
        hjQ hjq = this.ZAy;
        if (hjq == null) {
            return false;
        }
        return hjq.cjO();
    }

    public boolean CjQ() {
        return this.blP;
    }

    public void GEA() {
        if (YF.JXf(uLe.ZAy()) != 0 && QgL()) {
            if (this.ed.par() != null) {
                if (this.ed.par().qQ()) {
                    ZAy(true, hjQ.intValue());
                    ed();
                    Handler handler = this.gp;
                    if (handler != null) {
                        handler.sendEmptyMessageDelayed(1, 500L);
                        return;
                    }
                    return;
                }
                if (this.ed.par().ed() && !this.GEA) {
                    cMH();
                    if (this.ed != null) {
                        this.ed.pOH();
                        return;
                    }
                    return;
                }
            }
            if (CjQ() || this.Bc.get()) {
                return;
            }
            this.Bc.set(true);
            uBq();
            hjQ hjq = this.ZAy;
            if (hjq != null && hjq.JA() != null) {
                uBq();
                this.ZAy.JA();
                com.bytedance.sdk.openadsdk.core.QgL.ZAy.ed edVarZAy = hjQ.ZAy(CacheDirFactory.getICacheDir(this.ZAy.DI()).JXf(), this.ZAy);
                edVarZAy.ed(this.ZAy.dsM());
                edVarZAy.ed(this.YF.getWidth());
                edVarZAy.JXf(this.YF.getHeight());
                edVarZAy.JXf(this.ZAy.ae());
                edVarZAy.ZAy(this.lU);
                edVarZAy.ZAy(JEb());
                edVarZAy.ZAy(CacheDirFactory.getICacheDir(this.ZAy.DI()).JXf());
                ZAy(edVarZAy);
                this.ed.ZAy(edVarZAy);
            }
            Handler handler2 = this.gp;
            if (handler2 != null) {
                handler2.sendEmptyMessageDelayed(1, 500L);
            }
            ZAy(false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.JXf.ZAy
    public void HFI() {
        JXf.InterfaceC0045JXf interfaceC0045JXf = this.pOH;
        if (interfaceC0045JXf != null) {
            interfaceC0045JXf.g_();
        }
    }

    public boolean JEb() {
        return this.f18495pc;
    }

    public void NJ() {
        com.bytedance.sdk.openadsdk.core.model.pc pcVarAM;
        com.bytedance.sdk.openadsdk.core.par.pc pcVarZAy;
        hjQ hjq = this.ZAy;
        if (hjq == null || (pcVarAM = hjq.AM()) == null || (pcVarZAy = pcVarAM.ZAy()) == null) {
            return;
        }
        pcVarZAy.ys(this.lU);
    }

    public boolean QgL() {
        return uBq.ZAy(this, 50, ycf.ed(this.QgL) ? 1 : 5, false);
    }

    public boolean TH() {
        boolean z3 = false;
        if (YF.JXf(uLe.ZAy()) == 0) {
            return false;
        }
        if (this.ed.par() != null && this.ed.par().HFI()) {
            ZAy(false, lw.intValue());
            Handler handler = this.gp;
            z3 = true;
            if (handler != null) {
                handler.removeMessages(1);
            }
        }
        return z3;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.ZAy
    public void ZAy() {
    }

    public void bzE() {
        if (getNativeVideoController() == null || getNativeVideoController() == null) {
            return;
        }
        JXf nativeVideoController = getNativeVideoController();
        nativeVideoController.ZAy(nativeVideoController.QgL(), this);
    }

    public void cMH() {
        JXf jXf = this.ed;
        if (jXf != null) {
            ys ysVarNZD = jXf.QgL();
            if (ysVarNZD != null) {
                ysVarNZD.ZAy();
            }
            uBq();
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.ZAy
    public void ed(long j, int i7) {
    }

    public double getCurrentPlayTime() {
        if (this.ed != null) {
            return (r0.HFI() * 1.0d) / 1000.0d;
        }
        return 0.0d;
    }

    public JXf getNativeVideoController() {
        return this.ed;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        nZD();
        if (this.GEA) {
            getViewTreeObserver().addOnScrollChangedListener(this.XC);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lw();
        if (this.GEA) {
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnScrollChangedListener(this.XC);
            }
            ViewGroup viewGroup = this.YF;
            if (viewGroup == null || this.DZJ == null) {
                return;
            }
            ViewTreeObserver viewTreeObserver2 = viewGroup.getViewTreeObserver();
            if (viewTreeObserver2.isAlive()) {
                viewTreeObserver2.removeOnGlobalLayoutListener(this.DZJ);
                this.DZJ = null;
            }
        }
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        nZD();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ed edVar;
        JXf jXf;
        if (!this.VN && (edVar = this.NJ) != null && (jXf = this.ed) != null) {
            edVar.ZAy(jXf.TH(), this.ed.JEb(), this.ed.uBq(), this.ed.HFI(), this.blP);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        lw();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z3) {
        JXf jXf;
        JXf jXf2;
        JXf jXf3;
        JXf jXf4;
        if ("open_ad".equals(this.QgL)) {
            Ztl();
            return;
        }
        this.zJF = z3;
        super.onWindowFocusChanged(z3);
        com.bytedance.sdk.openadsdk.ycf.ZAy.JXf.ZAy(this.ZAy, z3);
        lU();
        if (this.GEA) {
            if (Vgq() && (jXf4 = this.ed) != null && jXf4.TH()) {
                uH();
                DZJ.ZAy((View) this.qQ, 8);
                ed(true);
                pc();
                return;
            }
            ed();
            if (!ms() && CjQ() && (jXf2 = this.ed) != null && !jXf2.hjQ()) {
                if (this.gp != null) {
                    if (z3 && (jXf3 = this.ed) != null && !jXf3.TH()) {
                        this.gp.obtainMessage(1).sendToTarget();
                        return;
                    } else {
                        Ztl();
                        ZAy(false, lw.intValue());
                        return;
                    }
                }
                return;
            }
            if (CjQ()) {
                return;
            }
            if (!z3 && (jXf = this.ed) != null && jXf.par() != null && this.ed.par().HFI()) {
                Ztl();
                ZAy(false, lw.intValue());
            } else if (z3) {
                this.gp.obtainMessage(1).sendToTarget();
            }
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i7) {
        JXf jXf;
        hjQ hjq;
        JXf jXf2;
        JXf jXf3;
        super.onWindowVisibilityChanged(i7);
        lU();
        if (Vgq() && (jXf3 = this.ed) != null && jXf3.TH()) {
            uH();
            DZJ.ZAy((View) this.qQ, 8);
            ed(true);
            pc();
            return;
        }
        ed();
        if (ms() || !CjQ() || (jXf = this.ed) == null || jXf.hjQ() || (hjq = this.ZAy) == null) {
            return;
        }
        if (this.Ztl && hjq.JA() != null) {
            this.ZAy.JA();
            com.bytedance.sdk.openadsdk.core.QgL.ZAy.ed edVarZAy = hjQ.ZAy(CacheDirFactory.getICacheDir(this.ZAy.DI()).JXf(), this.ZAy);
            edVarZAy.ed(this.ZAy.dsM());
            edVarZAy.ed(this.YF.getWidth());
            edVarZAy.JXf(this.YF.getHeight());
            edVarZAy.JXf(this.ZAy.ae());
            edVarZAy.ZAy(this.lU);
            edVarZAy.ZAy(JEb());
            ZAy(edVarZAy);
            this.ed.ZAy(edVarZAy);
            this.Ztl = false;
            DZJ.ZAy((View) this.qQ, 8);
        }
        if (i7 != 0 || !this.GEA || this.gp == null || (jXf2 = this.ed) == null || jXf2.TH()) {
            return;
        }
        this.gp.obtainMessage(1).sendToTarget();
    }

    public void par() {
        ys ysVarNZD;
        JXf jXf = this.ed;
        if (jXf == null || (ysVarNZD = jXf.QgL()) == null) {
            return;
        }
        ysVarNZD.ZAy();
        View viewJXf = ysVarNZD.JXf();
        if (viewJXf != null) {
            viewJXf.setVisibility(8);
            if (viewJXf.getParent() != null) {
                ((ViewGroup) viewJXf.getParent()).removeView(viewJXf);
            }
        }
    }

    public void qQ() {
        View view;
        if (this.uLe == null || (view = this.OB) == null || view.getParent() == null || this.ZAy == null || this.qQ != null) {
            return;
        }
        ViewParent parent = this.OB.getParent();
        RelativeLayout relativeLayoutEd = ed(this.uLe);
        if (parent != null && (parent instanceof ViewGroup)) {
            ZAy(relativeLayoutEd, (ViewGroup) parent, this.OB);
        }
        this.qQ = relativeLayoutEd;
        if (this.par) {
            DZJ.ZAy((View) this.cMH, 0);
        }
        if (this.ZAy.JA() != null && this.ZAy.JA().cMH() != null) {
            com.bytedance.sdk.openadsdk.YF.ed.ed().ZAy(this.ZAy.JA().cMH(), this.ZAy.JA().JXf(), this.ZAy.JA().ed(), this.CjQ, this.ZAy);
        }
        ImageView imageView = this.cMH;
        if (imageView != null) {
            imageView.setClickable(true);
            this.cMH.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.QgL.ed.HFI.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    HFI.this.JXf();
                }
            });
        }
    }

    public void setAdCreativeClickListener(ZAy zAy) {
        JXf jXf = this.ed;
        if (jXf != null) {
            jXf.ZAy(zAy);
        }
    }

    public void setControllerStatusCallBack(ed edVar) {
        this.NJ = edVar;
    }

    public void setIsAutoPlay(boolean z3) {
        if (this.SEt) {
            return;
        }
        int iEd = uLe.pc().ed(this.ZAy.mwh());
        if (z3 && iEd != 4 && (!YF.ys(this.uLe) ? !(!YF.HFI(this.uLe) ? YF.pc(this.uLe) : RMZ() || gp()) : !RMZ())) {
            z3 = false;
        }
        this.blP = z3;
        JXf jXf = this.ed;
        if (jXf != null) {
            jXf.pc(z3);
        }
        if (this.blP) {
            DZJ.ZAy((View) this.qQ, 8);
        } else {
            qQ();
            RelativeLayout relativeLayout = this.qQ;
            if (relativeLayout != null) {
                DZJ.ZAy((View) relativeLayout, 0);
                hjQ hjq = this.ZAy;
                if (hjq != null && hjq.JA() != null) {
                    com.bytedance.sdk.openadsdk.YF.ed.ed().ZAy(this.ZAy.JA().cMH(), this.ZAy.JA().JXf(), this.ZAy.JA().ed(), this.CjQ, this.ZAy);
                }
            }
        }
        this.SEt = true;
    }

    public void setNeedNativeVideoPlayBtnVisible(boolean z3) {
        this.par = z3;
    }

    public void setNeedSelfManagerVideo(boolean z3) {
        this.GEA = z3;
    }

    public void setVideoAdClickListenerTTNativeAd(PAGNativeAd pAGNativeAd) {
        JXf jXf = this.ed;
        if (jXf != null) {
            jXf.ZAy(pAGNativeAd);
        }
    }

    public void setVideoAdInteractionListener(JXf.InterfaceC0045JXf interfaceC0045JXf) {
        this.pOH = interfaceC0045JXf;
    }

    public void setVideoAdLoadListener(JXf.pc pcVar) {
        JXf jXf = this.ed;
        if (jXf != null) {
            jXf.ZAy(pcVar);
        }
    }

    public void setVideoCacheUrl(String str) {
        this.nZD = str;
    }

    public void setVideoPlayCallback(com.bytedance.sdk.openadsdk.core.QgL.ed.ed edVar) {
        JXf jXf = this.ed;
        if (jXf != null) {
            jXf.ZAy(edVar);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i7) {
        super.setVisibility(i7);
        if (i7 == 4 || i7 == 8) {
            hjQ();
        }
    }

    public HFI(Context context, hjQ hjq, String str, boolean z3, boolean z7, qQ qQVar) {
        this(context, hjq, false, str, z3, z7, qQVar);
    }

    public void JXf() {
        if (TH()) {
            return;
        }
        GEA();
    }

    public HFI(Context context, hjQ hjq, qQ qQVar) {
        this(context, hjq, false, qQVar);
    }

    public void ed() {
        hjQ hjq = this.ZAy;
        if (hjq == null) {
            return;
        }
        int iMwh = hjq.mwh();
        int iEd = uLe.pc().ed(iMwh);
        int iJXf = YF.JXf(uLe.ZAy());
        if (iEd == 1) {
            this.blP = pOH.pc(iJXf);
        } else if (iEd == 2) {
            this.blP = pOH.ys(iJXf) || pOH.pc(iJXf) || pOH.HFI(iJXf);
        } else if (iEd == 3) {
            this.blP = false;
        } else if (iEd == 4) {
            this.bzE = true;
        } else if (iEd == 5) {
            this.blP = pOH.pc(iJXf) || pOH.HFI(iJXf);
        }
        if (!this.VN) {
            if (!this.ys || !ycf.ed(this.QgL)) {
                this.f18495pc = uLe.pc().ed(String.valueOf(iMwh));
            }
        } else {
            this.f18495pc = false;
        }
        if ("open_ad".equals(this.QgL)) {
            this.blP = true;
            this.f18495pc = true;
        }
        if (ycf.ed(this.QgL)) {
            this.f18495pc = true;
        }
        JXf jXf = this.ed;
        if (jXf != null) {
            jXf.pc(this.blP);
        }
        this.ys = true;
    }

    public HFI(Context context, hjQ hjq, boolean z3, String str, boolean z7, boolean z10, qQ qQVar) {
        super(context);
        this.blP = true;
        this.f18495pc = true;
        this.VN = false;
        this.ys = false;
        this.zJF = true;
        this.Vgq = false;
        this.uH = true;
        this.par = true;
        this.QgL = "embeded_ad";
        this.TH = 50;
        this.Ztl = true;
        this.RMZ = false;
        this.gp = new uH(bzE.ed().getLooper(), this);
        this.SEt = false;
        this.Dvk = Build.MODEL;
        this.bzE = false;
        this.GEA = true;
        this.NK = new AtomicBoolean(false);
        this.bE = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.QgL.ed.HFI.4
            @Override // java.lang.Runnable
            public void run() {
                HFI hfi = HFI.this;
                hfi.ZAy(hfi.ms, HFI.lw.intValue());
            }
        };
        this.Bc = new AtomicBoolean(false);
        this.XC = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.core.QgL.ed.HFI.6
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                HFI.this.YF();
            }
        };
        try {
            if (hjq.Hyx()) {
                this.ycf = CacheDirFactory.getICacheDir(0).ed();
            }
        } catch (Throwable unused) {
        }
        if (qQVar != null) {
            this.HFI = qQVar;
        }
        this.QgL = str;
        this.uLe = context;
        this.ZAy = hjq;
        this.VN = z3;
        setContentDescription("NativeVideoTsView");
        this.Vgq = z7;
        this.uH = z10;
        ed();
        ys();
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.ZAy
    public void ZAy(long j, int i7) {
        JXf.InterfaceC0045JXf interfaceC0045JXf = this.pOH;
        if (interfaceC0045JXf != null) {
            interfaceC0045JXf.j_();
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.ZAy
    public void ZAy(long j, long j9) {
        JXf.InterfaceC0045JXf interfaceC0045JXf = this.pOH;
        if (interfaceC0045JXf != null) {
            interfaceC0045JXf.ZAy(j, j9);
        }
    }

    private View ZAy(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        new FrameLayout.LayoutParams(-1, -1).gravity = 17;
        frameLayout.setVisibility(8);
        this.YF = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        frameLayout2.setLayoutParams(layoutParams);
        frameLayout.addView(frameLayout2);
        this.JXf = frameLayout2;
        View view = new View(context);
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(view);
        this.OB = view;
        return frameLayout;
    }

    private RelativeLayout ed(Context context) {
        com.bytedance.sdk.openadsdk.core.ys.qQ qQVar = new com.bytedance.sdk.openadsdk.core.ys.qQ(context);
        qQVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        qQVar.setVisibility(8);
        com.bytedance.sdk.openadsdk.core.ys.pc pcVar = new com.bytedance.sdk.openadsdk.core.ys.pc(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        pcVar.setLayoutParams(layoutParams);
        pcVar.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.CjQ = pcVar;
        com.bytedance.sdk.openadsdk.core.ys.pc pcVar2 = new com.bytedance.sdk.openadsdk.core.ys.pc(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13);
        pcVar2.setLayoutParams(layoutParams2);
        pcVar2.setVisibility(8);
        pcVar2.setBackground(com.bytedance.sdk.component.utils.hjQ.JXf(context, "tt_new_play_video"));
        this.cMH = pcVar2;
        qQVar.addView(pcVar);
        qQVar.addView(pcVar2);
        return qQVar;
    }

    private void ZAy(View view, ViewGroup viewGroup, View view2) {
        int iIndexOfChild = viewGroup.indexOfChild(view2);
        viewGroup.removeViewInLayout(view2);
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(view, iIndexOfChild, layoutParams);
        } else {
            viewGroup.addView(view, iIndexOfChild);
        }
    }

    public boolean ZAy(long j, boolean z3, boolean z7) {
        boolean zZAy = false;
        this.YF.setVisibility(0);
        this.lU = j;
        if (!ms()) {
            return true;
        }
        this.ed.ZAy(false);
        hjQ hjq = this.ZAy;
        if (hjq != null && hjq.JA() != null) {
            com.bytedance.sdk.openadsdk.core.QgL.ZAy.ed edVarZAy = hjQ.ZAy(CacheDirFactory.getICacheDir(this.ZAy.DI()).JXf(), this.ZAy);
            edVarZAy.ed(this.ZAy.dsM());
            edVarZAy.ed(this.YF.getWidth());
            edVarZAy.JXf(this.YF.getHeight());
            edVarZAy.JXf(this.ZAy.ae());
            edVarZAy.ZAy(j);
            edVarZAy.ZAy(JEb());
            ZAy(edVarZAy);
            if (z7) {
                this.ed.ed(edVarZAy);
                return true;
            }
            zZAy = this.ed.ZAy(edVarZAy);
        }
        if (((j > 0 && !z3 && !z7) || (j > 0 && z3)) && this.ed != null) {
            GEA.ZAy zAy = new GEA.ZAy();
            zAy.ed(this.ed.HFI());
            zAy.pc(this.ed.JEb());
            zAy.JXf(this.ed.qQ());
            com.bytedance.sdk.openadsdk.pc.ys.ZAy.ZAy.ed(this.ed.QgL(), zAy);
        }
        return zZAy;
    }

    public void ed(boolean z3) {
        JXf jXf = this.ed;
        if (jXf != null) {
            jXf.ed(z3);
            ys ysVarNZD = this.ed.QgL();
            if (ysVarNZD != null) {
                ysVarNZD.ed();
                View viewJXf = ysVarNZD.JXf();
                if (viewJXf != null) {
                    if (viewJXf.getParent() != null) {
                        ((ViewGroup) viewJXf.getParent()).removeView(viewJXf);
                    }
                    viewJXf.setVisibility(0);
                    addView(viewJXf);
                    ysVarNZD.ZAy(this.ZAy, new WeakReference<>(this.uLe), false);
                }
            }
        }
    }

    @Override // com.bytedance.sdk.component.utils.uH.ZAy
    public void ZAy(Message message) {
        if (message.what == 1) {
            ycf();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(boolean z3, int i7) {
        if (this.ZAy == null || this.ed == null) {
            return;
        }
        boolean zVgq = Vgq();
        uH();
        if (zVgq && this.ed.TH()) {
            this.ed.TH();
            ed(true);
            pc();
            return;
        }
        if (z3 && this.zJF && !this.ed.TH() && !this.ed.hjQ()) {
            if (this.ed.par() != null && this.ed.par().qQ()) {
                if (this.blP || i7 == 1) {
                    JXf jXf = this.ed;
                    if (jXf != null) {
                        ZAy(jXf.ycf(), "changeVideoStatus");
                    }
                    if ("ALP-AL00".equals(this.Dvk)) {
                        this.ed.JXf();
                    } else {
                        if (!JEb.ed().GEA()) {
                            zVgq = true;
                        }
                        this.ed.qQ(zVgq);
                    }
                    ZAy(false);
                    JXf.InterfaceC0045JXf interfaceC0045JXf = this.pOH;
                    if (interfaceC0045JXf != null) {
                        interfaceC0045JXf.i_();
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.blP && this.ed.par() == null) {
                if (!this.NK.get()) {
                    this.NK.set(true);
                }
                this.Bc.set(false);
                nZD();
                return;
            }
            return;
        }
        if (this.ed.par() == null || !this.ed.par().HFI()) {
            return;
        }
        this.ed.ed();
        ZAy(true);
        JXf.InterfaceC0045JXf interfaceC0045JXf2 = this.pOH;
        if (interfaceC0045JXf2 != null) {
            interfaceC0045JXf2.h_();
        }
    }

    public void ZAy(boolean z3, String str) {
        if (ycf.ed(this.QgL)) {
            z3 = true;
        }
        this.f18495pc = z3;
        JXf jXf = this.ed;
        if (jXf != null) {
            jXf.ZAy(z3, str);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.JXf.ZAy
    public void ZAy(int i7) {
        ed();
    }

    public void ZAy(boolean z3) {
        if (this.JEb == null) {
            this.JEb = new ImageView(getContext());
            if (JEb.ed().NJ() != null) {
                this.JEb.setImageBitmap(JEb.ed().NJ());
            } else {
                this.JEb.setImageResource(com.bytedance.sdk.component.utils.hjQ.pc(uLe.ZAy(), "tt_new_play_video"));
            }
            this.JEb.setScaleType(ImageView.ScaleType.FIT_XY);
            int iEd = DZJ.ed(getContext(), this.TH);
            int iEd2 = DZJ.ed(getContext(), 10.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iEd, iEd);
            layoutParams.gravity = 17;
            layoutParams.rightMargin = iEd2;
            layoutParams.bottomMargin = iEd2;
            this.YF.addView(this.JEb, layoutParams);
            this.JEb.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.QgL.ed.HFI.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    HFI.this.GEA();
                }
            });
        }
        if (z3) {
            this.JEb.setVisibility(0);
        } else {
            this.JEb.setVisibility(8);
        }
    }

    public com.bytedance.sdk.openadsdk.core.par.HFI ZAy(List<Pair<View, FriendlyObstructionPurpose>> list) {
        if (this.ed != null) {
            return this.ed.ZAy(this, list);
        }
        return null;
    }

    private void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf) {
        try {
            if (this.ZAy.Hyx()) {
                jXf.ZAy(this.ycf);
            }
        } catch (Throwable unused) {
        }
    }
}
