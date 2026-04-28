package com.bytedance.sdk.openadsdk.activity;

import android.R;
import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.component.utils.uH;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.common.GEA;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy;
import com.bytedance.sdk.openadsdk.core.Vgq;
import com.bytedance.sdk.openadsdk.core.bzE;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.settings.TH;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.OB;
import com.bytedance.sdk.openadsdk.ycf.ed.ys;
import com.ss.texturerender.TextureRenderKeys;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class TTAppOpenAdActivity extends TTBaseActivity implements uH.ZAy, ZAy.InterfaceC0117ZAy {
    private static com.bytedance.sdk.openadsdk.ZAy.pc.ed JEb;
    private com.bytedance.sdk.openadsdk.pc.qQ NJ;
    private GEA QgL;
    private com.bytedance.sdk.openadsdk.component.JXf RMZ;
    private TTAdDislikeToast TH;
    private int VN;
    private int Vgq;
    private float YF;
    private FrameLayout Ztl;
    private boolean blP;
    private AdSlot gp;
    private IListenerManager hjQ;
    private boolean lU;
    private hjQ lw;
    private String nZD;
    private com.bytedance.sdk.openadsdk.component.HFI.ed par;
    private int uH;
    private float uLe;
    private com.bytedance.sdk.openadsdk.ZAy.pc.ed ycf;
    protected final AtomicBoolean ZAy = new AtomicBoolean(false);
    protected final uH ed = new uH(Looper.getMainLooper(), this);
    final AtomicBoolean JXf = new AtomicBoolean(false);

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    final AtomicBoolean f18346pc = new AtomicBoolean(false);
    private final com.bytedance.sdk.openadsdk.component.CjQ.ZAy cMH = new com.bytedance.sdk.openadsdk.component.CjQ.ZAy();
    protected boolean ys = false;
    private final AtomicBoolean bzE = new AtomicBoolean(false);
    private OB GEA = OB.JXf();
    private final AtomicBoolean zJF = new AtomicBoolean(false);
    long HFI = 0;
    private volatile boolean ms = false;
    int qQ = -1;
    private final com.bytedance.sdk.openadsdk.component.ZAy uBq = new com.bytedance.sdk.openadsdk.component.ZAy() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.1
        @Override // com.bytedance.sdk.openadsdk.component.ZAy
        public void JXf() {
            TTAppOpenAdActivity.this.CjQ();
            TTAppOpenAdActivity.this.GEA.ys();
            TTAppOpenAdActivity.this.VN();
            if (TTAppOpenAdActivity.this.blP) {
                TTAppOpenAdActivity.this.bzE();
            }
            if (TTAppOpenAdActivity.this.RMZ.qQ() == null || TTAppOpenAdActivity.this.RMZ.qQ().ed() == null) {
                return;
            }
            TTAppOpenAdActivity.this.RMZ.qQ().ed().ZAy(TTAppOpenAdActivity.this);
        }

        @Override // com.bytedance.sdk.openadsdk.component.ZAy, com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.ZAy
        public void ZAy() {
            TTAppOpenAdActivity.this.zJF();
            TTAppOpenAdActivity.this.hjQ();
            TTAppOpenAdActivity.this.finish();
        }

        @Override // com.bytedance.sdk.openadsdk.component.ZAy, com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.ZAy
        public void ed(long j, int i7) {
            com.bytedance.sdk.openadsdk.component.CjQ.JXf jXfQQ;
            StringBuilder sb2 = new StringBuilder("onError() called with: totalPlayTime = [");
            sb2.append(j);
            sb2.append("], percent = [");
            sb2.append(i7);
            sb2.append("]");
            if (TTAppOpenAdActivity.this.RMZ != null && (jXfQQ = TTAppOpenAdActivity.this.RMZ.qQ()) != null) {
                TTAppOpenAdActivity.this.zJF();
                jXfQQ.ZAy(true);
            }
            TTAppOpenAdActivity.this.hjQ();
            TTAppOpenAdActivity.this.finish();
        }

        @Override // com.bytedance.sdk.openadsdk.component.ZAy
        public void pc() {
            TTAppOpenAdActivity.this.finish();
        }

        @Override // com.bytedance.sdk.openadsdk.component.ZAy
        public void ys() {
            TTAppOpenAdActivity.this.lw();
        }

        @Override // com.bytedance.sdk.openadsdk.component.ZAy, com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.ZAy
        public void ZAy(long j, long j9) {
            TTAppOpenAdActivity.this.cMH.ed(j);
            TTAppOpenAdActivity tTAppOpenAdActivity = TTAppOpenAdActivity.this;
            if (!tTAppOpenAdActivity.ys && tTAppOpenAdActivity.RMZ != null && TTAppOpenAdActivity.this.RMZ.qQ() != null && TTAppOpenAdActivity.this.RMZ.qQ().ys()) {
                TTAppOpenAdActivity.this.RMZ.qQ().CjQ();
            }
            TTAppOpenAdActivity.this.GEA();
            if (TTAppOpenAdActivity.this.RMZ instanceof com.bytedance.sdk.openadsdk.component.ed) {
                ((com.bytedance.sdk.openadsdk.component.ed) TTAppOpenAdActivity.this.RMZ).ZAy(j, j9);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.component.ZAy, com.bytedance.sdk.openadsdk.component.HFI.ZAy
        public void ed(View view) {
            TTAppOpenAdActivity.this.JXf();
        }

        @Override // com.bytedance.sdk.openadsdk.component.ZAy, com.bytedance.sdk.openadsdk.component.HFI.ZAy
        public void ed() {
            TTAppOpenAdActivity.this.ms = true;
            if (com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("splash_auto_close_switch", 0) == 0) {
                TTAppOpenAdActivity.this.JEb();
                TTAppOpenAdActivity.this.finish();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.component.ZAy, com.bytedance.sdk.openadsdk.component.HFI.ZAy
        public void ZAy(View view) {
            TTAppOpenAdActivity.this.ycf();
        }

        @Override // com.bytedance.sdk.openadsdk.component.ZAy, com.bytedance.sdk.openadsdk.component.HFI.ZAy
        public void ZAy(int i7, boolean z3) {
            if (TTAppOpenAdActivity.this.RMZ != null) {
                TTAppOpenAdActivity.this.RMZ.ZAy(i7, z3);
            }
        }
    };
    private final Runnable SEt = new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.5
        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.openadsdk.core.model.pc pcVarAM;
            com.bytedance.sdk.openadsdk.core.par.pc pcVarZAy;
            if (TTAppOpenAdActivity.this.bzE.get()) {
                return;
            }
            if (TTAppOpenAdActivity.this.lw != null && (pcVarAM = TTAppOpenAdActivity.this.lw.AM()) != null && (pcVarZAy = pcVarAM.ZAy()) != null) {
                pcVarZAy.ZAy(0L);
            }
            TTAppOpenAdActivity.this.NJ = new com.bytedance.sdk.openadsdk.pc.qQ();
            TTAppOpenAdActivity.this.NJ.ZAy(System.currentTimeMillis(), 1.0f);
            TTAppOpenAdActivity.this.GEA.ys();
            if (TTAppOpenAdActivity.this.par != null) {
                TTAppOpenAdActivity.this.par.ed();
            }
            if (TTAppOpenAdActivity.this.RMZ != null) {
                TTAppOpenAdActivity.this.RMZ.ys();
            }
            TTAppOpenAdActivity.this.nZD();
            View viewFindViewById = TTAppOpenAdActivity.this.findViewById(R.id.content);
            JSONObject jSONObject = new JSONObject();
            if (viewFindViewById != null) {
                try {
                    jSONObject.put("width", viewFindViewById.getWidth());
                    jSONObject.put("height", viewFindViewById.getHeight());
                    jSONObject.put(TextureRenderKeys.KEY_IS_ALPHA, viewFindViewById.getAlpha());
                } catch (JSONException e2) {
                    Log.e("TTAppOpenAdActivity", "run: ", e2);
                    TTAppOpenAdActivity.this.finish();
                    return;
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("root_view", jSONObject.toString());
            jSONObject2.put("ad_root", TTAppOpenAdActivity.this.Vgq);
            jSONObject2.put("openad_creative_type", TTAppOpenAdActivity.this.blP ? "video_normal_ad" : "image_normal_ad");
            if (com.bytedance.sdk.openadsdk.component.JEb.CjQ.JXf() == null) {
                jSONObject2.put("appicon_acquirefail", "1");
            }
            if (TTAppOpenAdActivity.this.lU || TTAppOpenAdActivity.this.lw.Jk()) {
                jSONObject2.put("dynamic_show_type", TTAppOpenAdActivity.this.blP());
                TTAppOpenAdActivity.this.ZAy(jSONObject2);
            }
            jSONObject2.put("is_icon_only", TTAppOpenAdActivity.this.lw.zJF() ? 1 : 0);
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(TTAppOpenAdActivity.this.lw, "open_ad", jSONObject2);
            com.bytedance.sdk.openadsdk.ycf.ed.ys.ZAy(TTAppOpenAdActivity.this.findViewById(R.id.content), TTAppOpenAdActivity.this.lw, new ys.ZAy(TTAppOpenAdActivity.this.blP()));
            com.bytedance.sdk.openadsdk.ycf.ZAy.JXf.ZAy(TTAppOpenAdActivity.this.lw);
            TTAppOpenAdActivity.this.bzE.set(true);
        }
    };

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public boolean ZAy() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        DZJ.ZAy((Activity) this);
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.7
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public void onSystemUiVisibilityChange(int i7) {
                if (i7 == 0) {
                    try {
                        if (TTAppOpenAdActivity.this.isFinishing()) {
                            return;
                        }
                        TTAppOpenAdActivity.this.getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.7.1
                            @Override // java.lang.Runnable
                            public void run() {
                                DZJ.ZAy((Activity) TTAppOpenAdActivity.this);
                            }
                        }, 2500L);
                    } catch (Exception e2) {
                        VN.JXf("TTAppOpenAdActivity", e2.getMessage());
                    }
                }
            }
        });
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        YF();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        uLe.ed(getApplicationContext());
        if (!ed(bundle)) {
            finish();
            return;
        }
        if (!bzE.ys()) {
            finish();
            return;
        }
        if (bundle != null) {
            com.bytedance.sdk.openadsdk.pc.JXf.ys(this.lw, "open_ad", (JSONObject) null);
        }
        this.blP = hjQ.ys(this.lw);
        new StringBuilder("onCreate: isVideo is ").append(this.blP);
        if (this.blP) {
            this.cMH.ZAy((float) this.lw.JA().HFI());
        } else {
            this.cMH.ZAy(uLe.pc().lw(String.valueOf(this.VN)));
        }
        com.bytedance.sdk.openadsdk.component.HFI.ed edVar = new com.bytedance.sdk.openadsdk.component.HFI.ed(this.cMH);
        this.par = edVar;
        edVar.ZAy(this.uBq);
        cMH();
        FrameLayout frameLayout = new FrameLayout(this);
        this.Ztl = frameLayout;
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        try {
            setContentView(this.Ztl);
            this.Ztl.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.2
                /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public void run() {
                    /*
                        Method dump skipped, instruction units count: 219
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.AnonymousClass2.run():void");
                }
            });
            try {
                final View decorView = getWindow().getDecorView();
                if (Build.VERSION.SDK_INT >= 35) {
                    decorView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.3
                        @Override // android.view.View.OnApplyWindowInsetsListener
                        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                            List boundingRects;
                            try {
                                DisplayCutout displayCutout = windowInsets.getDisplayCutout();
                                if (displayCutout != null && (boundingRects = displayCutout.getBoundingRects()) != null && !boundingRects.isEmpty()) {
                                    decorView.setPadding(displayCutout.getSafeInsetLeft(), displayCutout.getSafeInsetTop(), displayCutout.getSafeInsetRight(), displayCutout.getSafeInsetBottom());
                                }
                            } catch (Throwable unused) {
                            }
                            return windowInsets;
                        }
                    });
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            com.bytedance.sdk.openadsdk.GEA.JXf.ed();
            finish();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.lw != null) {
            com.bytedance.sdk.openadsdk.HFI.ed.ZAy().ZAy("videoForceBreak", this.lw);
        }
        this.ed.removeCallbacksAndMessages(null);
        com.bytedance.sdk.openadsdk.component.HFI.ed edVar = this.par;
        if (edVar != null) {
            edVar.ys();
        }
        com.bytedance.sdk.openadsdk.ycf.ed.ys.ZAy(this.lw);
        com.bytedance.sdk.openadsdk.ycf.ZAy.JXf.ed(this.lw);
        if (this.blP) {
            com.bytedance.sdk.openadsdk.component.pc.ZAy.ZAy(this.lw, this.cMH.JXf(), this.cMH.ed(), true);
        } else {
            com.bytedance.sdk.openadsdk.component.pc.ZAy.ZAy(this.lw, -1L, this.cMH.ed(), false);
        }
        if (this.GEA.HFI() && this.bzE.get()) {
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(String.valueOf(this.GEA.pc()), this.lw, "open_ad", this.NJ);
            this.GEA = OB.JXf();
        }
        com.bytedance.sdk.openadsdk.component.JXf jXf = this.RMZ;
        if (jXf != null) {
            jXf.JXf();
        }
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            ZAy("recycleRes");
        }
        JEb();
        JEb = null;
        this.ycf = null;
        GEA gea = this.QgL;
        if (gea != null) {
            gea.setCallback(null);
        }
        hjQ hjq = this.lw;
        if (hjq == null || hjQ.qQ(hjq) || this.lw.PU()) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.HFI.ZAy(uLe.ZAy()).ZAy(this.gp);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.ys = false;
        ys();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        com.bytedance.sdk.openadsdk.component.JXf jXf;
        super.onResume();
        this.ys = true;
        if (this.ZAy.getAndSet(true)) {
            if (!this.zJF.get()) {
                pc();
                return;
            }
            hjQ();
            if (this.blP && (jXf = this.RMZ) != null && jXf.qQ() != null) {
                zJF();
                this.RMZ.qQ().ZAy(3);
            }
            finish();
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            int iZAy = this.lw != null ? com.bytedance.sdk.openadsdk.core.uH.ZAy().ZAy(this.lw) : -1;
            this.qQ = iZAy;
            bundle.putInt("meta_index", iZAy);
            bundle.putString(TTAdConstant.MULTI_PROCESS_META_MD5, this.nZD);
            bundle.putInt("ad_source", this.Vgq);
            bundle.putLong("start_show_time", this.HFI);
        } catch (Throwable th) {
            VN.JXf("TTAppOpenAdActivity", th.getMessage());
        }
        JEb = this.ycf;
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        if (this.qQ >= 0) {
            com.bytedance.sdk.openadsdk.core.uH.ZAy().JXf(this.qQ);
            this.qQ = -1;
        }
        com.bytedance.sdk.openadsdk.utils.pc.ZAy(this, this.lw);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z3) {
        super.onWindowFocusChanged(z3);
        if (z3) {
            if (!this.lU) {
                this.GEA.ys();
            }
            hjQ hjq = this.lw;
            if (hjq != null && hjq.xt() && !this.lw.lw()) {
                this.lw.HFI(true);
                hjQ hjq2 = this.lw;
                com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq2, "open_ad", hjq2.axB());
            }
        } else if (this.bzE.get()) {
            if (this.GEA.HFI()) {
                com.bytedance.sdk.openadsdk.pc.JXf.ZAy(String.valueOf(this.GEA.pc()), this.lw, "open_ad", this.NJ);
            }
            this.GEA = OB.JXf();
        }
        com.bytedance.sdk.openadsdk.ycf.ed.ys.ZAy(this.lw, z3 ? 4 : 8);
        com.bytedance.sdk.openadsdk.ycf.ZAy.JXf.ZAy(this.lw, z3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void CjQ() {
        Log.d("TTAppOpenAdActivity", "startCountDownTimer() called");
        hjQ hjq = this.lw;
        int iNZD = (hjq == null || hjq.ZAy() < 0) ? uLe.pc().nZD(String.valueOf(this.VN)) : this.lw.ZAy();
        this.par.ZAy(this.cMH.ed());
        this.par.ed(iNZD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void GEA() {
        if (!this.blP || this.lw.zJF()) {
            return;
        }
        this.ed.removeMessages(100);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void JEb() {
        VN.ZAy("TTAppOpenAdActivity", "invoke callback onAdDismiss, ".concat(String.valueOf(this)));
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            ZAy("onAdTimeOver");
            return;
        }
        com.bytedance.sdk.openadsdk.ZAy.pc.ed edVar = this.ycf;
        if (edVar != null) {
            edVar.JXf();
        }
    }

    private void NJ() {
        this.TH.show(TTAdDislikeToast.getDislikeTip());
    }

    private void QgL() {
        if (this.uH != 2) {
            setRequestedOrientation(1);
        } else if (qQ()) {
            setRequestedOrientation(8);
        } else {
            setRequestedOrientation(0);
        }
        if (this.uH == 2 || !DZJ.JXf((Activity) this)) {
            getWindow().addFlags(1024);
        }
    }

    private void TH() {
        if (this.QgL == null) {
            GEA gea = new GEA(this, this.lw);
            this.QgL = gea;
            gea.setDislikeSource("video_player");
            this.QgL.setCallback(new GEA.ZAy() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.4
                @Override // com.bytedance.sdk.openadsdk.common.GEA.ZAy
                public void ZAy(View view) {
                    TTAppOpenAdActivity.this.JXf.set(true);
                    TTAppOpenAdActivity.this.ys();
                    com.bytedance.sdk.openadsdk.ycf.ZAy.JXf.ZAy(TTAppOpenAdActivity.this.lw, 8);
                }

                @Override // com.bytedance.sdk.openadsdk.common.GEA.ZAy
                public void ed(View view) {
                    TTAppOpenAdActivity.this.JXf.set(false);
                    TTAppOpenAdActivity.this.pc();
                    com.bytedance.sdk.openadsdk.ycf.ZAy.JXf.ZAy(TTAppOpenAdActivity.this.lw, 4);
                }

                @Override // com.bytedance.sdk.openadsdk.common.GEA.ZAy
                public void ZAy(FilterWord filterWord) {
                    if (TTAppOpenAdActivity.this.f18346pc.get() || filterWord == null || filterWord.hasSecondOptions()) {
                        return;
                    }
                    TTAppOpenAdActivity.this.f18346pc.set(true);
                    TTAppOpenAdActivity.this.uLe();
                }
            });
        }
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.content);
        frameLayout.addView(this.QgL);
        if (this.TH == null) {
            TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this);
            this.TH = tTAdDislikeToast;
            frameLayout.addView(tTAdDislikeToast);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void VN() {
        if (this.bzE.get()) {
            return;
        }
        try {
            getWindow().getDecorView().post(this.SEt);
        } catch (Throwable unused) {
            finish();
        }
    }

    private void YF() {
        if (uLe.pc().VN(String.valueOf(this.VN)) == 1) {
            if (this.cMH.JXf() >= ((long) uLe.pc().nZD(String.valueOf(this.VN))) * 1000) {
                ycf();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int blP() {
        if (this.lw.Jk()) {
            return 5;
        }
        if (this.lU) {
            return this.RMZ.pc();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bzE() {
        if (!this.blP || this.lw.zJF() || this.ms) {
            return;
        }
        this.ed.sendEmptyMessageDelayed(100, 5000L);
    }

    private void cMH() {
        if (26 != Build.VERSION.SDK_INT) {
            this.uH = this.lw.lAz();
        } else if (getResources().getConfiguration().orientation == 1) {
            this.uH = 1;
        } else {
            this.uH = 2;
        }
        par();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hjQ() {
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            ZAy("onAdSkip");
            return;
        }
        com.bytedance.sdk.openadsdk.ZAy.pc.ed edVar = this.ycf;
        if (edVar != null) {
            edVar.ed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lw() {
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            ZAy("onAdClicked");
        } else {
            com.bytedance.sdk.openadsdk.ZAy.pc.ed edVar = this.ycf;
            if (edVar != null) {
                edVar.onAdClicked();
            }
        }
        if (TH.JA().hjQ(String.valueOf(this.VN))) {
            this.zJF.set(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nZD() {
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            ZAy("onAdShow");
            return;
        }
        com.bytedance.sdk.openadsdk.ZAy.pc.ed edVar = this.ycf;
        if (edVar != null) {
            edVar.ZAy();
        }
    }

    private void par() {
        int iMin;
        int iMax;
        new StringBuilder("changeScreenOrientation: mOrientation=").append(this.uH);
        int i7 = Build.VERSION.SDK_INT;
        if (i7 != 26) {
            if (i7 == 27) {
                try {
                    QgL();
                } catch (Throwable th) {
                    VN.JXf("TTAppOpenAdActivity", th.getMessage());
                    return;
                }
            } else {
                QgL();
            }
        }
        Pair<Integer, Integer> pairPar = DZJ.par(getApplicationContext());
        if (this.uH == 2) {
            iMin = Math.max(((Integer) pairPar.first).intValue(), ((Integer) pairPar.second).intValue());
            iMax = Math.min(((Integer) pairPar.first).intValue(), ((Integer) pairPar.second).intValue());
        } else {
            iMin = Math.min(((Integer) pairPar.first).intValue(), ((Integer) pairPar.second).intValue());
            iMax = Math.max(((Integer) pairPar.first).intValue(), ((Integer) pairPar.second).intValue());
        }
        this.uLe = iMax;
        this.YF = iMin;
        float fZAy = DZJ.ZAy();
        if (DZJ.JXf((Activity) this)) {
            int i9 = this.uH;
            if (i9 == 1) {
                this.uLe -= fZAy;
            } else if (i9 == 2) {
                this.YF -= fZAy;
            }
        }
        com.bytedance.sdk.openadsdk.component.JXf jXf = this.RMZ;
        if (jXf != null) {
            jXf.ZAy(this.YF, this.uLe);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uLe() {
        this.TH.show(TTAdDislikeToast.getDislikeSendTip());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycf() {
        com.bytedance.sdk.openadsdk.core.model.pc pcVarAM;
        com.bytedance.sdk.openadsdk.core.par.pc pcVarZAy;
        com.bytedance.sdk.openadsdk.component.JXf jXf;
        Vgq.JXf(this.VN);
        hjQ();
        if (this.blP && (jXf = this.RMZ) != null && jXf.qQ() != null) {
            zJF();
            this.RMZ.qQ().ZAy(4);
        }
        com.bytedance.sdk.openadsdk.component.pc.ZAy.ZAy(this.lw, (int) this.cMH.JXf(), this.par.ZAy(), this.cMH.ed());
        hjQ hjq = this.lw;
        if (hjq != null && (pcVarAM = hjq.AM()) != null && (pcVarZAy = pcVarAM.ZAy()) != null) {
            com.bytedance.sdk.openadsdk.component.JXf jXf2 = this.RMZ;
            long jTH = (jXf2 == null || jXf2.qQ() == null) ? 0L : this.RMZ.qQ().TH();
            pcVarZAy.HFI(jTH);
            pcVarZAy.ys(jTH);
        }
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zJF() {
        hjQ hjq;
        try {
            if (this.par == null || (hjq = this.lw) == null || hjq.lB() == null) {
                return;
            }
            int iEd = this.lw.lB().ed();
            if (iEd == 1 || iEd == 2) {
                this.par.ZAy(iEd, this.lw.lB().ZAy(), false);
                com.bytedance.sdk.openadsdk.component.JXf jXf = this.RMZ;
                if (jXf == null || jXf.qQ() == null) {
                    return;
                }
                this.RMZ.qQ().ed().ZAy(this.cMH.ZAy());
                this.RMZ.qQ().ed().ZAy(1.0f);
            }
        } catch (Throwable th) {
            VN.JXf("TTAppOpenAdActivity", th.getMessage());
        }
    }

    public IListenerManager HFI() {
        if (this.hjQ == null) {
            this.hjQ = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.ZAy.ZAy().ZAy(7));
        }
        return this.hjQ;
    }

    public void JXf() {
        if (isFinishing()) {
            return;
        }
        if (this.f18346pc.get()) {
            NJ();
            return;
        }
        if (this.QgL == null) {
            try {
                TH();
            } catch (Throwable th) {
                ApmHelper.reportCustomError("initDislike error", "TTAppOpenAdActivity", th);
            }
        }
        GEA gea = this.QgL;
        if (gea != null) {
            gea.ZAy();
        }
    }

    public void pc() {
        if (this.JXf.get()) {
            return;
        }
        if (this.blP) {
            com.bytedance.sdk.openadsdk.component.JXf jXf = this.RMZ;
            if (jXf != null && jXf.qQ() != null && this.RMZ.qQ().HFI()) {
                this.RMZ.qQ().par();
            }
            bzE();
        }
        com.bytedance.sdk.openadsdk.component.HFI.ed edVar = this.par;
        if (edVar != null) {
            edVar.JXf();
        }
    }

    public boolean qQ() {
        try {
            return getIntent().getIntExtra("orientation_angle", 0) == 3;
        } catch (Exception e2) {
            VN.JXf("TTAppOpenAdActivity", e2.getMessage());
            return false;
        }
    }

    public void ys() {
        if (this.blP) {
            com.bytedance.sdk.openadsdk.component.JXf jXf = this.RMZ;
            if (jXf != null && jXf.qQ() != null && this.RMZ.qQ().ys()) {
                this.RMZ.qQ().CjQ();
            }
            GEA();
        }
        com.bytedance.sdk.openadsdk.component.HFI.ed edVar = this.par;
        if (edVar != null) {
            edVar.pc();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public void ed() {
        YF();
    }

    private boolean ed(Bundle bundle) {
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            Intent intent = getIntent();
            if (intent != null) {
                String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
                if (stringExtra != null) {
                    try {
                        this.lw = com.bytedance.sdk.openadsdk.core.ed.ZAy(new JSONObject(stringExtra));
                    } catch (Exception e2) {
                        VN.JXf("TTAppOpenAdActivity", "open_ad", "initData MultiGlobalInfo throws ", e2);
                    }
                }
                this.nZD = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_META_MD5);
            }
        } else {
            this.lw = com.bytedance.sdk.openadsdk.core.uH.ZAy().ZAy(com.bytedance.sdk.openadsdk.core.uH.ZAy(getIntent()));
            this.ycf = com.bytedance.sdk.openadsdk.core.uH.ZAy().pc();
            com.bytedance.sdk.openadsdk.core.uH.ZAy().ys();
        }
        ZAy(getIntent());
        ZAy(bundle);
        hjQ hjq = this.lw;
        if (hjq == null) {
            finish();
            return false;
        }
        this.gp = hjq.qzz();
        this.lw.ZAy(this.HFI);
        this.VN = this.lw.mwh();
        com.bytedance.sdk.openadsdk.utils.ed.ZAy(this.lw);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject ZAy(JSONObject jSONObject) {
        if (blP() == 0) {
            return this.RMZ.ZAy(jSONObject);
        }
        return null;
    }

    private void ZAy(final String str) {
        Dvk.JXf(new com.bytedance.sdk.component.CjQ.CjQ("AppOpenAd_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTAppOpenAdActivity.this.HFI().executeAppOpenAdCallback(TTAppOpenAdActivity.this.nZD, str);
                } catch (Throwable th) {
                    VN.JXf("TTAppOpenAdActivity", "open_ad", "executeAppOpenAdCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    public void ZAy(Intent intent) {
        if (intent != null) {
            this.Vgq = intent.getIntExtra("ad_source", 0);
            this.HFI = intent.getLongExtra("start_show_time", 0L);
        }
    }

    public void ZAy(Bundle bundle) {
        if (bundle != null) {
            if (this.ycf == null) {
                this.ycf = JEb;
                JEb = null;
            }
            try {
                int i7 = bundle.getInt("meta_index", -1);
                this.nZD = bundle.getString(TTAdConstant.MULTI_PROCESS_META_MD5);
                this.Vgq = bundle.getInt("ad_source", 0);
                this.HFI = bundle.getLong("start_show_time", 0L);
                this.lw = com.bytedance.sdk.openadsdk.core.uH.ZAy().ZAy(i7);
            } catch (Throwable th) {
                VN.JXf("TTAppOpenAdActivity", th.getMessage());
            }
        }
    }

    @Override // com.bytedance.sdk.component.utils.uH.ZAy
    public void ZAy(Message message) {
        com.bytedance.sdk.openadsdk.core.model.pc pcVarAM;
        com.bytedance.sdk.openadsdk.core.par.pc pcVarZAy;
        com.bytedance.sdk.openadsdk.component.JXf jXf;
        if (message.what == 100) {
            if (this.blP && (jXf = this.RMZ) != null && jXf.qQ() != null) {
                zJF();
                this.RMZ.qQ().ZAy(1);
            }
            hjQ hjq = this.lw;
            if (hjq != null && (pcVarAM = hjq.AM()) != null && (pcVarZAy = pcVarAM.ZAy()) != null) {
                pcVarZAy.ZAy(com.bytedance.sdk.openadsdk.core.par.ZAy.ZAy.GENERAL_LINEAR_AD_ERROR);
            }
            hjQ();
            finish();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy.InterfaceC0117ZAy
    public void ZAy(int i7) {
        if (i7 == 2 || i7 == 3 || i7 == 4) {
            zJF();
        }
    }
}
