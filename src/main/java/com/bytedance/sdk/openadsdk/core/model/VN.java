package com.bytedance.sdk.openadsdk.core.model;

import R1.j;
import android.R;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.http.SslError;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity;
import com.bytedance.sdk.openadsdk.core.Dvk;
import com.bytedance.sdk.openadsdk.pc.JXf;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public class VN implements Handler.Callback {
    private int Al;
    private com.bytedance.sdk.openadsdk.core.widget.ZAy.ys Bc;
    FrameLayout CjQ;
    private boolean DZJ;
    private int Dh;
    private int Dvk;
    private Handler GEA;
    RelativeLayout HFI;
    ObjectAnimator JEb;
    TextView JXf;

    /* JADX INFO: renamed from: Ka, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.core.ys.CjQ f18541Ka;
    private View NJ;
    private com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.HFI OB;
    JXf.ZAy QgL;
    private final View SEt;
    com.bytedance.sdk.openadsdk.core.ed.ZAy TH;
    private com.bytedance.sdk.openadsdk.core.widget.uLe VN;
    private View Vgq;
    private String XC;
    private TextView YF;
    ImageView ZAy;
    private FrameLayout Zei;
    private View Ztl;
    private ILoader Zv;
    private boolean bE;
    private com.bytedance.sdk.openadsdk.core.CjQ.VN bkN;
    private TextView blP;
    com.bytedance.sdk.openadsdk.core.ed.ed bzE;
    ValueAnimator cMH;
    FrameLayout ed;
    private final Activity gp;
    private com.bytedance.sdk.component.JEb.HFI hjQ;
    private com.bytedance.sdk.openadsdk.common.pc iXK;
    private ValueAnimator ju;
    private long lU;
    private com.bytedance.sdk.openadsdk.core.ms lw;
    private String ms;
    private AtomicBoolean mtK;
    private LinearLayout.LayoutParams nEt;
    private TextView nZD;
    private com.bytedance.sdk.openadsdk.pc.QgL pOH;
    ObjectAnimator par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    FrameLayout f18542pc;
    final hjQ qQ;
    private com.bytedance.sdk.openadsdk.core.ys.pc qld;
    private ed th;
    private final com.bytedance.sdk.openadsdk.core.QgL.pc.ed uBq;
    private ImageView uH;
    private View uLe;
    private FrameLayout ycf;
    View ys;
    private com.bytedance.sdk.openadsdk.core.widget.uLe zEM;
    private com.bytedance.sdk.openadsdk.common.QgL zJF;
    private final AtomicBoolean RMZ = new AtomicBoolean(false);
    private final AtomicBoolean NK = new AtomicBoolean(false);
    private volatile int yZ = 0;
    private volatile int RW = 0;
    private volatile int uk = 0;
    private float gon = -1.0f;
    private final AtomicBoolean cA = new AtomicBoolean(false);
    private long Re = -1;
    private final AtomicBoolean jPh = new AtomicBoolean(false);

    public static class ZAy implements com.bytedance.sdk.component.ys.CjQ {
        @Override // com.bytedance.sdk.component.ys.CjQ
        public Bitmap ZAy(Bitmap bitmap) {
            return com.bytedance.sdk.component.adexpress.pc.ZAy.ZAy(com.bytedance.sdk.openadsdk.core.uLe.ZAy(), bitmap, 25);
        }
    }

    public static class ed implements com.bytedance.sdk.openadsdk.pc.par {
        private final String JXf;
        private final int ZAy;
        private final hjQ ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private final WeakReference<VN> f18544pc;

        public ed(int i7, hjQ hjq, String str, VN vn) {
            this.ZAy = i7;
            this.ed = hjq;
            this.JXf = str;
            this.f18544pc = new WeakReference<>(vn);
        }

        @Override // com.bytedance.sdk.openadsdk.pc.par
        public void ZAy(int i7) {
            VN vn = this.f18544pc.get();
            if (vn != null) {
                JXf.ZAy.ZAy(this.ZAy, vn.uk, vn.RW, vn.yZ - vn.RW, this.ed, this.JXf, i7);
            }
        }
    }

    public VN(Activity activity, final hjQ hjq, String str, FrameLayout frameLayout, com.bytedance.sdk.openadsdk.core.QgL.pc.ed edVar, View view) {
        this.gp = activity;
        this.qQ = hjq;
        this.ms = str;
        this.uBq = edVar;
        this.SEt = view;
        this.Dvk = pOH.ZAy(str);
        if (hjq != null) {
            this.XC = hjq.HhT();
        }
        if (!TextUtils.isEmpty(this.XC)) {
            this.Zv = com.bytedance.sdk.openadsdk.qQ.ed.ZAy().ed();
            int iZAy = com.bytedance.sdk.openadsdk.qQ.ed.ZAy().ZAy(this.Zv, this.XC);
            this.Dh = iZAy;
            this.Al = iZAy > 0 ? 2 : 0;
        }
        boolean zPc = pc(hjq);
        boolean zYs = ys(hjq);
        boolean zEd = ed(hjq);
        if (zEd) {
            this.ms = "landingpage_split_screen";
        } else if (zPc) {
            this.ms = "landingpage_direct";
        } else if (zYs) {
            this.ms = "aggregate_page";
        } else if (JXf(hjq)) {
            this.ms = "landingpage_split_ceiling";
        }
        this.TH = new com.bytedance.sdk.openadsdk.core.ed.ZAy(com.bytedance.sdk.openadsdk.core.uLe.ZAy(), hjq, this.ms, pOH.ZAy(str));
        HashMap map = new HashMap();
        map.put("click_scence", 1);
        this.TH.ZAy(map);
        View viewFindViewById = activity.findViewById(R.id.content);
        this.TH.ZAy(viewFindViewById);
        com.bytedance.sdk.openadsdk.core.ed.ed edVar2 = new com.bytedance.sdk.openadsdk.core.ed.ed(activity, hjq, this.ms, pOH.ZAy(str), true) { // from class: com.bytedance.sdk.openadsdk.core.model.VN.1
            @Override // com.bytedance.sdk.openadsdk.core.ed.ed
            public boolean ZAy(QgL qgL, Map<String, Object> map2) {
                if (VN.CjQ(hjq) && VN.this.Bc != null) {
                    VN.this.Bc.ZAy(qgL);
                    VN.this.Bc.ZAy(map2);
                    if (VN.qQ(VN.this.qQ) || VN.this.bE) {
                        return true;
                    }
                }
                return super.ZAy(qgL, map2);
            }
        };
        this.bzE = edVar2;
        edVar2.ZAy(map);
        this.bzE.ZAy(viewFindViewById);
        this.CjQ = frameLayout;
        if (zEd || zPc || zYs) {
            try {
                this.GEA = new Handler(Looper.getMainLooper(), this);
            } catch (Exception e2) {
                Log.e("LandingPageModel", "LandingPageModel: ", e2);
                return;
            }
        }
        if (zPc || zYs) {
            Handler handler = this.GEA;
            handler.sendMessage(handler.obtainMessage(100, 0, 0));
        }
    }

    public static /* synthetic */ int GEA(VN vn) {
        int i7 = vn.uk;
        vn.uk = i7 + 1;
        return i7;
    }

    public static /* synthetic */ int QgL(VN vn) {
        int i7 = vn.yZ;
        vn.yZ = i7 + 1;
        return i7;
    }

    public static /* synthetic */ int bzE(VN vn) {
        int i7 = vn.RW;
        vn.RW = i7 + 1;
        return i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ed(int i7) {
        return i7 == 1 || i7 == 2 || i7 == 4 || i7 == 5;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        hjQ hjq;
        hjQ hjq2;
        int i7 = message.what;
        if (i7 == 100) {
            int i9 = message.arg1;
            long jPc = (!pc(this.qQ) || (hjq2 = this.qQ) == null || hjq2.blP() == null) ? (!ys(this.qQ) || (hjq = this.qQ) == null || hjq.blP() == null) ? 20L : this.qQ.blP().pc() : this.qQ.blP().ed();
            JXf.ZAy zAy = this.QgL;
            if (zAy != null) {
                zAy.ZAy(((long) i9) * 1000, jPc * 1000);
            }
            long j = i9;
            if (j >= jPc) {
                JXf.ZAy zAy2 = this.QgL;
                if (zAy2 != null) {
                    zAy2.ZAy(jPc * 1000, 100);
                }
            } else if (j < jPc && this.GEA != null) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 100;
                messageObtain.arg1 = i9 + 1;
                this.GEA.sendMessageDelayed(messageObtain, 1000L);
            }
        } else if (i7 == 101) {
            cMH();
        }
        return true;
    }

    public static boolean CjQ(hjQ hjq) {
        if (hjq != null) {
            return hjq.iXK() == 19 || hjq.iXK() == 20;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void GEA() {
        LinearLayout.LayoutParams layoutParams;
        if (this.RMZ.get()) {
            return;
        }
        NJ();
        this.NK.set(true);
        this.uBq.par();
        com.bytedance.sdk.openadsdk.common.QgL qgL = this.zJF;
        if (qgL != null) {
            qgL.ed();
        }
        if (ys(this.qQ)) {
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(System.currentTimeMillis(), this.qQ, this.ms, "show_agg_backup");
            View view = this.uLe;
            if (view != null) {
                view.setVisibility(0);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.uLe.getLayoutParams();
                layoutParams2.addRule(13);
                layoutParams2.addRule(10, 0);
                this.uLe.setLayoutParams(layoutParams2);
                RelativeLayout relativeLayout = this.HFI;
                if (relativeLayout != null) {
                    relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.model.VN.2
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view2) {
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        this.NJ.setVisibility(0);
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.NJ.getLayoutParams();
        layoutParams3.addRule(13);
        layoutParams3.addRule(10, 0);
        this.NJ.setLayoutParams(layoutParams3);
        if (this.qQ.DX() != null && !TextUtils.isEmpty(this.qQ.DX().ZAy())) {
            com.bytedance.sdk.openadsdk.YF.ed.ed().ZAy(this.qQ.DX().ZAy(), this.qQ.DX().ed(), this.qQ.DX().JXf(), this.VN, this.qQ);
        }
        this.YF.setText(this.qQ.gK());
        this.blP.setText(this.qQ.Uw());
        if (this.nZD != null) {
            ed();
            this.nZD.setClickable(true);
            this.nZD.setOnClickListener(this.TH);
            this.nZD.setOnTouchListener(this.TH);
        }
        if (!JXf(this.qQ) || (layoutParams = this.nEt) == null) {
            return;
        }
        if (layoutParams.weight < 30.0f) {
            JXf(8);
        } else {
            JXf(0);
        }
    }

    public static boolean HFI(hjQ hjq) {
        return pc(hjq) && !JEb(hjq);
    }

    public static boolean JEb(hjQ hjq) {
        return hjq != null && hjq.iXK() == 19;
    }

    private void NJ() {
        if ((pc(this.qQ) || ys(this.qQ)) && (this.gp instanceof com.bytedance.sdk.openadsdk.core.QgL.pc.ed)) {
            this.uBq.NJ();
            this.uBq.uLe();
        }
    }

    private void QgL() {
        com.bytedance.sdk.openadsdk.core.ms msVar = new com.bytedance.sdk.openadsdk.core.ms(this.gp);
        this.lw = msVar;
        msVar.ZAy(this.uBq);
        this.lw.ed(this.hjQ).ZAy(com.bytedance.sdk.openadsdk.core.CjQ.ZAy.ed.ZAy(this.qQ)).JXf(this.qQ.dsM()).pc(this.qQ.ae()).ZAy(this.qQ).ed(ys(this.qQ) ? this.Dvk : -1).ZAy(this.qQ.ocr()).ed(this.ms).ys(this.qQ.yt()).ZAy(this.hjQ).ZAy(new com.bytedance.sdk.openadsdk.core.widget.ys() { // from class: com.bytedance.sdk.openadsdk.core.model.VN.17
            @Override // com.bytedance.sdk.openadsdk.core.widget.ys
            public void ZAy() {
                if (VN.ys(VN.this.qQ) && (VN.this.gp instanceof com.bytedance.sdk.openadsdk.core.QgL.pc.ed)) {
                    ((com.bytedance.sdk.openadsdk.core.QgL.pc.ed) VN.this.gp).e_();
                } else if (VN.this.Bc != null) {
                    VN.this.Bc.JXf();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void TH() {
        if (this.RMZ.get() || this.NK.get()) {
            return;
        }
        this.RMZ.set(true);
        long jElapsedRealtime = this.Re == -1 ? 0L : SystemClock.elapsedRealtime() - this.Re;
        if (JXf(this.qQ)) {
            com.bytedance.sdk.openadsdk.pc.JXf.JXf(this.qQ, this.ms, jElapsedRealtime);
        }
        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(this.qQ, this.ms, System.currentTimeMillis() - this.lU, true);
        bzE();
    }

    private void VN() {
        com.bytedance.sdk.component.JEb.HFI hfi = this.hjQ;
        if (hfi == null || hfi.getWebView() == null) {
            return;
        }
        this.yZ = this.hjQ.ZAy;
        this.RW = this.hjQ.ed;
        this.uk = this.hjQ.JXf;
        if (this.hjQ.ed()) {
            this.uBq.NJ();
            this.lU = System.currentTimeMillis();
        }
        if (this.hjQ.pc()) {
            TH();
        }
        if (this.hjQ.JXf()) {
            TH();
            int iZAy = pOH.ZAy(this.hjQ.getWebView());
            ed edVar = this.th;
            if (edVar != null) {
                edVar.ZAy(iZAy != 1 ? 0 : 1);
            }
        }
    }

    private void YF() {
        if (pc()) {
            this.Vgq.setVisibility(0);
            ObjectAnimator duration = ObjectAnimator.ofFloat(this.uH, "translationY", 16.0f, 0.0f).setDuration(500L);
            this.JEb = duration;
            duration.setRepeatMode(2);
            this.JEb.setRepeatCount(-1);
            this.JEb.start();
            this.Vgq.setClickable(true);
            this.Vgq.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.model.VN.5
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (!VN.this.bE) {
                        VN.this.bzE.onTouch(view, motionEvent);
                    }
                    if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1) {
                        return false;
                    }
                    VN.this.cMH = ObjectAnimator.ofFloat(this, "timeSlide", 0.0f, 1.0f);
                    VN.this.cMH.setDuration(200L);
                    VN.this.cMH.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.model.VN.5.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) VN.this.ycf.getLayoutParams();
                            layoutParams.weight = (float) (((double) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 2.07f)) + 0.25d);
                            VN.this.ZAy((float) (0.800000011920929d - (((double) ((Float) valueAnimator.getAnimatedValue()).floatValue()) * 0.5d)));
                            VN.this.ycf.setLayoutParams(layoutParams);
                        }
                    });
                    if (VN.this.bzE.qQ()) {
                        VN.this.Vgq.performClick();
                        VN.this.bE = true;
                    }
                    VN.this.cMH.start();
                    VN.this.Vgq.setVisibility(8);
                    return true;
                }
            });
            this.Vgq.setOnClickListener(this.bzE);
        }
        if (!blP()) {
            this.CjQ.setVisibility(8);
            this.ed.setVisibility(0);
            this.ZAy.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.ZAy.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.model.VN.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    VN vn = VN.this;
                    com.bytedance.sdk.openadsdk.pc.JXf.ed(vn.qQ, vn.ms);
                }
            });
            hjQ hjq = this.qQ;
            if (hjq != null && hjq.sSc() != null && this.qQ.sSc().size() > 0 && this.qQ.sSc().get(0) != null && !TextUtils.isEmpty(this.qQ.sSc().get(0).ZAy())) {
                com.bytedance.sdk.openadsdk.YF.ed.ed().ZAy(this.qQ.sSc().get(0), this.ZAy, this.qQ, new com.bytedance.sdk.component.ys.NJ() { // from class: com.bytedance.sdk.openadsdk.core.model.VN.7
                    @Override // com.bytedance.sdk.component.ys.NJ
                    public void ZAy(com.bytedance.sdk.component.ys.par parVar) {
                        if (VN.this.GEA != null) {
                            VN.this.GEA.removeMessages(101);
                        }
                    }

                    @Override // com.bytedance.sdk.component.ys.NJ
                    public void ZAy(int i7, String str, Throwable th) {
                        if (VN.this.GEA != null) {
                            VN.this.GEA.removeMessages(101);
                        }
                        VN.this.cMH();
                    }
                });
            }
        }
        try {
            String strZAy = this.qQ.sSc().get(0).ZAy();
            com.bytedance.sdk.openadsdk.JEb.pc.ZAy().ZAy(strZAy).ZAy(this.qQ.sSc().get(0).ed()).ed(this.qQ.sSc().get(0).JXf()).ys(DZJ.ys(com.bytedance.sdk.openadsdk.core.uLe.ZAy())).pc(DZJ.JXf(com.bytedance.sdk.openadsdk.core.uLe.ZAy())).JXf(1).ZAy(new ZAy()).ZAy(new com.bytedance.sdk.openadsdk.JEb.ed(this.qQ, strZAy, new com.bytedance.sdk.component.ys.NJ() { // from class: com.bytedance.sdk.openadsdk.core.model.VN.8
                @Override // com.bytedance.sdk.component.ys.NJ
                public void ZAy(int i7, String str, Throwable th) {
                }

                @Override // com.bytedance.sdk.component.ys.NJ
                public void ZAy(com.bytedance.sdk.component.ys.par parVar) {
                    Drawable bitmapDrawable;
                    try {
                        Object objEd = parVar.ed();
                        if (objEd != null && parVar.JXf() != null) {
                            if (objEd instanceof Bitmap) {
                                bitmapDrawable = new BitmapDrawable(com.bytedance.sdk.openadsdk.core.uLe.ZAy().getResources(), (Bitmap) objEd);
                            } else if (objEd instanceof Drawable) {
                                if (Build.VERSION.SDK_INT >= 28 && j.x(objEd)) {
                                    j.h(objEd).start();
                                }
                                bitmapDrawable = (Drawable) objEd;
                            } else {
                                bitmapDrawable = null;
                            }
                            if (!VN.this.blP()) {
                                VN.this.ed.setBackground(bitmapDrawable);
                                return;
                            }
                            VN.this.f18542pc.setBackground(bitmapDrawable);
                            View viewGEA = VN.this.uBq.GEA();
                            if (viewGEA == null || !(viewGEA.getParent() instanceof View)) {
                                return;
                            }
                            ((View) viewGEA.getParent()).setBackground(bitmapDrawable);
                        }
                    } catch (Exception unused) {
                    }
                }
            }));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean blP() {
        return hjQ.ys(this.qQ);
    }

    private void bzE() {
        this.HFI.setVisibility(8);
        if (pc(this.qQ) || ys(this.qQ) || !pc() || JXf(this.qQ)) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "timeVisible", 0.0f, 1.0f);
        this.par = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(100L);
        this.par.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.model.VN.18
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) VN.this.ycf.getLayoutParams();
                layoutParams.weight = (float) (((double) ((Float) valueAnimator.getAnimatedValue()).floatValue()) * 0.25d);
                VN.this.ZAy((float) (1.0d - (((double) ((Float) valueAnimator.getAnimatedValue()).floatValue()) * 0.2d)));
                VN.this.ycf.setLayoutParams(layoutParams);
            }
        });
        this.par.start();
    }

    public static boolean cMH(hjQ hjq) {
        return (hjq == null || !com.bytedance.sdk.openadsdk.core.uLe.pc().blP() || !hjq.RUe() || ed(hjq) || pc(hjq) || ys(hjq)) ? false : true;
    }

    private void par() {
        com.bytedance.sdk.component.JEb.HFI hfi = this.hjQ;
        if (hfi != null && hfi.getWebView() != null) {
            com.bytedance.sdk.openadsdk.core.widget.ZAy.JXf.ZAy(com.bytedance.sdk.openadsdk.core.uLe.ZAy()).ZAy(false).ed(false).ZAy(this.hjQ.getWebView());
            com.bytedance.sdk.component.JEb.HFI hfi2 = this.hjQ;
            if (hfi2 != null && hfi2.getWebView() != null) {
                this.th = new ed(this.Dh, this.qQ, this.ms, this);
                if (this.hjQ.l_() && (this.hjQ.getWebViewClient() instanceof com.bytedance.sdk.openadsdk.core.widget.ZAy.ys)) {
                    com.bytedance.sdk.openadsdk.pc.QgL qgLEd = ((com.bytedance.sdk.openadsdk.core.widget.ZAy.ys) this.hjQ.getWebViewClient()).ed();
                    this.pOH = qgLEd;
                    if (qgLEd != null) {
                        qgLEd.ZAy(this.th);
                        this.pOH.ed(true);
                    }
                } else {
                    this.pOH = new com.bytedance.sdk.openadsdk.pc.QgL(this.qQ, this.hjQ.getWebView(), this.th, this.Al).ed(true);
                }
                this.pOH.ZAy(this.ms);
                com.bytedance.sdk.openadsdk.common.pc pcVarZAy = pOH.ZAy(this.qQ, this.hjQ, this.gp, this.ms);
                this.iXK = pcVarZAy;
                if (pcVarZAy != null) {
                    pcVarZAy.ZAy(this.ms);
                }
                pOH.ZAy(this.qQ, this.hjQ);
            }
            QgL();
            if (this.hjQ.l_()) {
                VN();
            }
            this.hjQ.setLandingPage(true);
            this.hjQ.setTag(this.ms);
            this.hjQ.setMaterialMeta(this.qQ.mqH());
            com.bytedance.sdk.openadsdk.core.widget.ZAy.ys ysVar = new com.bytedance.sdk.openadsdk.core.widget.ZAy.ys(com.bytedance.sdk.openadsdk.core.uLe.ZAy(), this.lw, this.qQ.dsM(), this.iXK, this.pOH, true) { // from class: com.bytedance.sdk.openadsdk.core.model.VN.12
                @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str) {
                    super.onPageFinished(webView, str);
                    VN.this.TH();
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
                public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                    super.onPageStarted(webView, str, bitmap);
                    VN.this.uBq.NJ();
                    VN.this.lU = System.currentTimeMillis();
                    if (!VN.ed(VN.this.qQ) || VN.this.GEA == null || hjQ.ys(VN.this.qQ)) {
                        return;
                    }
                    VN.this.GEA.sendEmptyMessageDelayed(101, 2000L);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
                public void onReceivedError(WebView webView, int i7, String str, String str2) {
                    super.onReceivedError(webView, i7, str, str2);
                    String strPc = com.bytedance.sdk.openadsdk.core.widget.ZAy.ys.pc(str2);
                    boolean z3 = false;
                    if (this.qQ != null) {
                        this.qQ.ZAy(webView, i7, str, str2, com.bytedance.sdk.openadsdk.core.widget.ZAy.ys.pc(str2), (webView == null || str2 == null || !str2.equals(webView.getUrl())) ? false : true);
                    }
                    boolean z7 = strPc != null && strPc.startsWith("image");
                    if (strPc != null && strPc.startsWith(TTVideoEngineInterface.FORMAT_TYPE_MP4)) {
                        z3 = true;
                    }
                    if (z7 || z3 || VN.this.RMZ.get()) {
                        return;
                    }
                    VN.this.GEA();
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
                public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                    if (sslErrorHandler != null) {
                        VN.this.GEA();
                    }
                    super.onReceivedSslError(webView, sslErrorHandler, sslError);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                    try {
                        if (TextUtils.isEmpty(VN.this.XC)) {
                            return super.shouldInterceptRequest(webView, str);
                        }
                        VN.QgL(VN.this);
                        WebResourceResponseModel webResourceResponseModelZAy = com.bytedance.sdk.openadsdk.qQ.ed.ZAy().ZAy(VN.this.Zv, VN.this.XC, str);
                        if (webResourceResponseModelZAy != null && webResourceResponseModelZAy.getWebResourceResponse() != null) {
                            VN.bzE(VN.this);
                            return webResourceResponseModelZAy.getWebResourceResponse();
                        }
                        if (webResourceResponseModelZAy != null && webResourceResponseModelZAy.getMsg() == 2) {
                            VN.GEA(VN.this);
                        }
                        return super.shouldInterceptRequest(webView, str);
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.VN.ZAy("LandingPageModel", "shouldInterceptRequest url error", th);
                        return super.shouldInterceptRequest(webView, str);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                    if (!VN.JXf(VN.this.qQ) || pOH.ZAy(webView) != 1) {
                        return super.shouldOverrideUrlLoading(webView, str);
                    }
                    Intent intent = new Intent(VN.this.gp, (Class<?>) TTCeilingLandingPageActivity.class);
                    VN.this.qQ.ys(str);
                    intent.putExtra("meta_index", com.bytedance.sdk.openadsdk.core.uH.ZAy().ZAy(VN.this.qQ));
                    com.bytedance.sdk.component.utils.ed.ZAy(this.ys, intent, null);
                    return true;
                }
            };
            this.Bc = ysVar;
            this.hjQ.setWebViewClient(ysVar);
            this.Bc.ZAy(this.qQ);
            this.Bc.ZAy(this.ms);
            this.Bc.ZAy(this.uBq);
            this.hjQ.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.ZAy.pc(this.lw, this.pOH, this.iXK) { // from class: com.bytedance.sdk.openadsdk.core.model.VN.13
                @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.pc, android.webkit.WebChromeClient
                public void onProgressChanged(WebView webView, int i7) {
                    super.onProgressChanged(webView, i7);
                    if (VN.this.gp != null && !VN.this.gp.isFinishing() && i7 == 100) {
                        VN.this.TH();
                    }
                    if (VN.this.zJF != null) {
                        VN.this.zJF.ZAy(i7);
                    }
                }
            });
            if (this.OB == null) {
                this.OB = com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.qQ.ZAy(com.bytedance.sdk.openadsdk.core.uLe.ZAy(), this.ms);
            }
            this.hjQ.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.core.model.VN.14
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                    if (VN.this.OB != null) {
                        VN.this.OB.JXf(VN.this.qQ);
                    }
                }
            });
            com.bytedance.sdk.component.JEb.HFI hfi3 = this.hjQ;
            hfi3.setUserAgentString(com.bytedance.sdk.openadsdk.utils.blP.ZAy(hfi3.getWebView(), 7502));
            this.hjQ.setMixedContentMode(0);
            this.hjQ.getWebView().setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.model.VN.15
                @Override // android.view.View.OnScrollChangeListener
                public void onScrollChange(View view, int i7, int i9, int i10, int i11) {
                    if (VN.this.pOH != null) {
                        VN.this.pOH.ed(i9);
                    }
                }
            });
            this.hjQ.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.model.VN.16
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (VN.this.JEb()) {
                        int action = motionEvent.getAction();
                        if (action == 0) {
                            VN.this.gon = motionEvent.getY();
                        } else if (action == 1) {
                            if (DZJ.ZAy(VN.this.gon, motionEvent.getY(), VN.this.gp)) {
                                VN.this.ZAy(5);
                            }
                        } else if (action == 2) {
                            motionEvent.setAction(3);
                        }
                    }
                    if ((!VN.this.bE || VN.CjQ(VN.this.qQ)) && !VN.ys(VN.this.qQ)) {
                        VN.this.bzE.onTouch(view, motionEvent);
                    }
                    if ((!VN.this.bE || VN.CjQ(VN.this.qQ)) && !VN.ys(VN.this.qQ) && motionEvent.getAction() == 1 && VN.this.bzE.qQ()) {
                        VN.this.hjQ.getWebView().performClick();
                        VN.this.bE = true;
                    }
                    if (VN.this.pOH != null) {
                        VN.this.pOH.ZAy(motionEvent);
                    }
                    if (VN.this.iXK == null) {
                        return false;
                    }
                    VN.this.iXK.ZAy(motionEvent);
                    return false;
                }
            });
            this.hjQ.getWebView().setOnClickListener(this.bzE);
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(this.qQ, this.ms, this.Al);
            if (!this.hjQ.l_()) {
                com.bytedance.sdk.openadsdk.utils.nZD.ZAy(this.hjQ, this.qQ.qOE());
            }
            this.DZJ = true;
        }
        com.bytedance.sdk.component.JEb.HFI hfi4 = this.hjQ;
        if (hfi4 == null || this.zJF == null || hfi4.JXf()) {
            return;
        }
        this.zJF.ZAy();
    }

    public static boolean qQ(hjQ hjq) {
        return (hjq == null || hjq.SZ() == 1 || !CjQ(hjq)) ? false : true;
    }

    private void uLe() {
        com.bytedance.sdk.openadsdk.common.par loadingStyle;
        com.bytedance.sdk.openadsdk.common.QgL qgL = this.zJF;
        if (qgL != null && (loadingStyle = qgL.getLoadingStyle()) != null) {
            this.zEM = loadingStyle.ed();
            this.f18541Ka = loadingStyle.JXf();
        }
        com.bytedance.sdk.openadsdk.core.ys.pc pcVar = this.qld;
        if (pcVar != null) {
            pcVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.model.VN.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (VN.this.qld.getTag() != null) {
                        if (VN.this.qld.getTag().equals(1)) {
                            VN.this.ZAy(3);
                        } else if (VN.this.qld.getTag().equals(2)) {
                            VN.this.ZAy(4);
                        }
                    }
                }
            });
        }
    }

    public static boolean ys(hjQ hjq) {
        return hjq != null && hjq.iXK() == 33;
    }

    public void JXf() {
        if (blP()) {
            try {
                String strCMH = this.qQ.JA().cMH();
                com.bytedance.sdk.openadsdk.JEb.pc.ZAy().ZAy(strCMH).ZAy(this.qQ.JA().JXf()).ed(this.qQ.JA().ed()).ys(DZJ.ys(com.bytedance.sdk.openadsdk.core.uLe.ZAy())).pc(DZJ.JXf(com.bytedance.sdk.openadsdk.core.uLe.ZAy())).JXf(2).ZAy(new ZAy()).ZAy(new com.bytedance.sdk.openadsdk.JEb.ed(this.qQ, strCMH, new com.bytedance.sdk.component.ys.NJ() { // from class: com.bytedance.sdk.openadsdk.core.model.VN.4
                    @Override // com.bytedance.sdk.component.ys.NJ
                    public void ZAy(int i7, String str, Throwable th) {
                    }

                    @Override // com.bytedance.sdk.component.ys.NJ
                    public void ZAy(com.bytedance.sdk.component.ys.par parVar) {
                        try {
                            Object objEd = parVar.ed();
                            if (objEd != null && parVar.JXf() != null) {
                                BitmapDrawable bitmapDrawable = objEd instanceof Bitmap ? new BitmapDrawable(com.bytedance.sdk.openadsdk.core.uLe.ZAy().getResources(), (Bitmap) objEd) : null;
                                View viewGEA = VN.this.uBq.GEA();
                                if (bitmapDrawable == null || viewGEA == null || !(viewGEA.getParent() instanceof View)) {
                                    return;
                                }
                                ((View) viewGEA.getParent()).setBackground(bitmapDrawable);
                            }
                        } catch (Throwable th) {
                            com.bytedance.sdk.component.utils.VN.JXf("LandingPageModel", th.getMessage());
                        }
                    }
                }));
            } catch (Exception unused) {
            }
        }
    }

    public boolean pc() {
        return this.qQ.GZ() == 15 || this.qQ.GZ() == 16;
    }

    public void HFI() {
        com.bytedance.sdk.component.JEb.HFI hfi;
        com.bytedance.sdk.openadsdk.pc.QgL qgL = this.pOH;
        if (qgL != null && (hfi = this.hjQ) != null) {
            qgL.ZAy(hfi);
        }
        Handler handler = this.GEA;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        ValueAnimator valueAnimator = this.ju;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.ju.cancel();
        }
        ValueAnimator valueAnimator2 = this.cMH;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllUpdateListeners();
            this.cMH.cancel();
        }
        ObjectAnimator objectAnimator = this.par;
        if (objectAnimator != null) {
            objectAnimator.removeAllUpdateListeners();
            this.par.cancel();
        }
        com.bytedance.sdk.openadsdk.common.QgL qgL2 = this.zJF;
        if (qgL2 != null) {
            qgL2.ed();
        }
        ObjectAnimator objectAnimator2 = this.JEb;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        com.bytedance.sdk.component.JEb.HFI hfi2 = this.hjQ;
        if (hfi2 != null) {
            Dvk.ZAy(hfi2.getWebView());
        }
        this.hjQ = null;
        com.bytedance.sdk.openadsdk.core.ms msVar = this.lw;
        if (msVar != null) {
            msVar.QgL();
        }
        com.bytedance.sdk.openadsdk.pc.QgL qgL3 = this.pOH;
        if (qgL3 != null) {
            qgL3.pc(true);
        }
        if (!TextUtils.isEmpty(this.XC) && this.DZJ) {
            JXf.ZAy.ZAy(this.RW, this.yZ, this.qQ);
        }
        com.bytedance.sdk.openadsdk.qQ.ed.ZAy().ZAy(this.Zv);
    }

    public boolean JEb() {
        AtomicBoolean atomicBoolean;
        return (!JXf(this.qQ) || (atomicBoolean = this.mtK) == null || atomicBoolean.get()) ? false : true;
    }

    public void ys() {
        FrameLayout frameLayout = this.ycf;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
            View view = this.Ztl;
            if (view != null) {
                view.setVisibility(0);
            }
        }
    }

    public static boolean pc(hjQ hjq) {
        if (hjq == null) {
            return false;
        }
        if (JEb(hjq)) {
            return true;
        }
        return hjq.Ds() == 3 && hjq.iXK() == 5 && !Ztl.ed(hjq) && (hjq.zy() == 0.0f || hjq.zy() == 100.0f);
    }

    public void CjQ() {
        com.bytedance.sdk.openadsdk.pc.QgL qgL = this.pOH;
        if (qgL != null) {
            qgL.CjQ();
        }
    }

    public void cMH() {
        if ("landingpage_split_screen".equals(this.ms) && com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("default_split_style", false) && this.jPh.compareAndSet(false, true)) {
            com.bytedance.sdk.openadsdk.utils.Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.model.VN.10
                @Override // java.lang.Runnable
                public void run() {
                    VN.this.ju = ValueAnimator.ofFloat(1.0f, 0.0f);
                    VN.this.ju.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.model.VN.10.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            if (VN.this.Ztl != null) {
                                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) VN.this.Ztl.getLayoutParams();
                                layoutParams.weight = fFloatValue;
                                VN.this.Ztl.setLayoutParams(layoutParams);
                            }
                        }
                    });
                    VN.this.ju.setDuration(500L);
                    VN.this.ju.start();
                    if (VN.this.Vgq != null) {
                        VN.this.Vgq.setVisibility(8);
                    }
                }
            });
        }
    }

    public void ed() {
        hjQ hjq = this.qQ;
        if (hjq == null || TextUtils.isEmpty(hjq.sl())) {
            return;
        }
        this.nZD.setText(this.qQ.sl());
    }

    public void qQ() {
        com.bytedance.sdk.openadsdk.core.ms msVar = this.lw;
        if (msVar != null) {
            msVar.par();
        }
        com.bytedance.sdk.openadsdk.pc.QgL qgL = this.pOH;
        if (qgL != null) {
            qgL.qQ();
        }
    }

    public static boolean ed(hjQ hjq) {
        return hjq != null && hjq.Ds() == 3 && hjq.iXK() == 6 && !Ztl.ed(hjq) && hjq.lAz() == 1 && (hjq.zy() == 0.0f || hjq.zy() == 100.0f);
    }

    public void ZAy(JXf.ZAy zAy) {
        this.QgL = zAy;
    }

    public void ZAy() {
        long jZAy;
        View view;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.bytedance.sdk.component.JEb.HFI hfi = (com.bytedance.sdk.component.JEb.HFI) this.SEt.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.nZD);
        this.hjQ = hfi;
        if (hfi != null && !hjQ.ZAy(this.qQ)) {
            if (!this.hjQ.l_()) {
                this.hjQ.ys();
            }
        } else {
            DZJ.ZAy((View) this.hjQ, 8);
        }
        this.ycf = (FrameLayout) this.SEt.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.VN);
        this.zJF = (com.bytedance.sdk.openadsdk.common.QgL) this.SEt.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.zJF);
        this.Vgq = this.SEt.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.lw);
        this.uH = (ImageView) this.SEt.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.hjQ);
        this.Ztl = this.SEt.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.uBq);
        this.ed = (FrameLayout) this.SEt.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.YF);
        this.ZAy = (ImageView) this.SEt.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.blP);
        this.HFI = (RelativeLayout) this.SEt.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.ycf);
        this.JXf = (TextView) this.SEt.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.Qy);
        this.f18542pc = (FrameLayout) this.SEt.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.cMH);
        View viewFindViewById = this.SEt.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.Vgq);
        this.NJ = viewFindViewById;
        if (viewFindViewById == null) {
            this.NJ = this.SEt.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.Dvk);
        }
        this.uLe = this.gp.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.uH);
        this.YF = (TextView) this.SEt.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.lU);
        this.blP = (TextView) this.SEt.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.RMZ);
        this.VN = (com.bytedance.sdk.openadsdk.core.widget.uLe) this.SEt.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.Ztl);
        this.nZD = (TextView) this.SEt.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.gp);
        if (this.JXf != null && this.qQ.blP() != null) {
            this.JXf.setText(this.qQ.blP().ys());
        }
        this.ys = this.SEt.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.ms);
        this.qld = (com.bytedance.sdk.openadsdk.core.ys.pc) this.SEt.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.nk);
        if ((pc(this.qQ) || ed(this.qQ) || ys(this.qQ) || JXf(this.qQ)) && this.qQ.blP() != null) {
            View view2 = this.ys;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            if (ys(this.qQ)) {
                jZAy = this.qQ.blP().JXf();
            } else {
                jZAy = this.qQ.blP().ZAy();
            }
            com.bytedance.sdk.openadsdk.core.bzE.JXf().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.model.VN.11
                @Override // java.lang.Runnable
                public void run() {
                    if (VN.this.RMZ.get()) {
                        return;
                    }
                    VN vn = VN.this;
                    com.bytedance.sdk.openadsdk.pc.JXf.ZAy(vn.qQ, vn.ms, System.currentTimeMillis() - VN.this.lU, false);
                    VN.this.GEA();
                }
            }, jZAy * 1000);
        }
        par();
        if (ed(this.qQ)) {
            YF();
            if (!pc()) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.ycf.getLayoutParams();
                layoutParams.weight = 2.33f;
                this.ycf.setLayoutParams(layoutParams);
            }
        }
        if ((pc(this.qQ) || ys(this.qQ)) && (view = this.Ztl) != null) {
            view.setVisibility(8);
        }
        com.bytedance.sdk.openadsdk.common.QgL qgL = this.zJF;
        if (qgL != null) {
            qgL.ZAy(this.qQ);
        }
        if (JXf(this.qQ)) {
            uLe();
        }
        JXf.ZAy.ZAy(SystemClock.elapsedRealtime() - jElapsedRealtime, this.qQ, this.ms, this.Zv, this.XC);
    }

    public static boolean JXf(hjQ hjq) {
        return hjq != null && hjq.Ds() == 3 && hjq.qld() == 38 && hjq.lAz() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void JXf(int i7) {
        DZJ.ZAy((View) this.zEM, i7);
        DZJ.ZAy((View) this.f18541Ka, i7);
        if (this.NK.get()) {
            DZJ.ZAy((View) this.YF, i7);
            DZJ.ZAy((View) this.blP, i7);
            DZJ.ZAy((View) this.VN, i7);
            DZJ.ZAy((View) this.nZD, 0);
        }
    }

    public static boolean ZAy(hjQ hjq) {
        if (hjq == null || JEb(hjq)) {
            return false;
        }
        return pc(hjq) || ed(hjq) || ys(hjq);
    }

    public void ZAy(float f5) {
        try {
            this.uBq.bzE();
        } catch (Throwable unused) {
        }
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.CjQ.VN vn, FrameLayout frameLayout) {
        this.bkN = vn;
        this.Zei = frameLayout;
    }

    public void ZAy(int i7) {
        com.bytedance.sdk.openadsdk.core.CjQ.VN vn = this.bkN;
        if (vn != null) {
            vn.ys(i7);
        }
    }

    public void ZAy(final int i7, com.bytedance.sdk.component.adexpress.ed.bzE bze) {
        float f5;
        int iHFI;
        if (i7 == 3 || ed(i7)) {
            if (this.Zei == null || bze == null) {
                return;
            }
            AtomicBoolean atomicBoolean = this.mtK;
            if (atomicBoolean != null) {
                if (i7 == 1) {
                    return;
                }
                if (i7 == 5 && atomicBoolean.get()) {
                    return;
                }
            }
            final LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.Ztl.getLayoutParams();
            this.nEt = (LinearLayout.LayoutParams) this.ycf.getLayoutParams();
            final float f10 = layoutParams.weight;
            blP blpNZD = this.qQ.nZD();
            if (ed(i7)) {
                if (blpNZD != null) {
                    iHFI = blpNZD.ys();
                    f5 = iHFI;
                } else {
                    f5 = 30.0f;
                }
            } else if (blpNZD != null) {
                iHFI = blpNZD.HFI();
                f5 = iHFI;
            } else {
                f5 = 70.0f;
            }
            final float f11 = f5;
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.Zei.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
            }
            final FrameLayout.LayoutParams layoutParams3 = layoutParams2;
            final int i9 = layoutParams3.height;
            final int i10 = layoutParams3.width;
            final int i11 = layoutParams3.leftMargin;
            final int i12 = layoutParams3.topMargin;
            final int iEd = DZJ.ed(this.gp, (float) bze.qQ());
            final int iEd2 = DZJ.ed(this.gp, (float) bze.CjQ());
            final int iEd3 = DZJ.ed(this.gp, (float) bze.ys());
            final int iEd4 = DZJ.ed(this.gp, (float) bze.HFI());
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.cMH = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(500L);
            this.cMH.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.model.VN.9
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    LinearLayout.LayoutParams layoutParams4 = layoutParams;
                    float f12 = f10;
                    layoutParams4.weight = AbstractC3879d.e(f11, f12, fFloatValue, f12);
                    VN.this.nEt.weight = 100.0f - layoutParams.weight;
                    if (VN.this.Ztl != null) {
                        VN.this.Ztl.setLayoutParams(layoutParams);
                    }
                    if (VN.this.ycf != null) {
                        VN.this.ycf.setLayoutParams(VN.this.nEt);
                    }
                    if (VN.this.nEt.weight < 30.0f) {
                        VN.this.JXf(8);
                    } else {
                        VN.this.JXf(0);
                    }
                    FrameLayout.LayoutParams layoutParams5 = layoutParams3;
                    layoutParams5.width = i10 + ((int) ((iEd - r2) * fFloatValue));
                    layoutParams5.height = i9 + ((int) ((iEd2 - r2) * fFloatValue));
                    layoutParams5.leftMargin = i11 + ((int) ((iEd3 - r2) * fFloatValue));
                    layoutParams5.topMargin = i12 + ((int) ((iEd4 - r2) * fFloatValue));
                    if (VN.this.Zei != null) {
                        VN.this.Zei.setLayoutParams(layoutParams3);
                    }
                    VN.this.ZAy(0.0f);
                    if (fFloatValue == 1.0f) {
                        if (VN.this.qld != null) {
                            DZJ.ZAy((View) VN.this.qld, 0);
                            if (VN.this.ed(i7)) {
                                VN.this.qld.setImageDrawable(com.bytedance.sdk.component.utils.hjQ.JXf(VN.this.gp, "tt_ad_zoom_down"));
                                VN.this.qld.setTag(1);
                            } else {
                                VN.this.qld.setImageDrawable(com.bytedance.sdk.component.utils.hjQ.JXf(VN.this.gp, "tt_ad_zoom_up"));
                                VN.this.qld.setTag(2);
                            }
                        }
                        if (VN.this.mtK == null) {
                            VN.this.mtK = new AtomicBoolean();
                        }
                        VN.this.mtK.set(VN.this.ed(i7));
                    }
                }
            });
            com.bytedance.sdk.openadsdk.pc.JXf.pc(this.qQ, this.ms, i7);
            this.cMH.start();
            if (this.cA.compareAndSet(false, true)) {
                this.Re = SystemClock.elapsedRealtime();
            }
            com.bytedance.sdk.openadsdk.pc.QgL qgL = this.pOH;
            if (qgL != null) {
                qgL.ZAy(true, SystemClock.elapsedRealtime());
            }
            DZJ.ZAy((View) this.qld, 8);
        }
    }
}
