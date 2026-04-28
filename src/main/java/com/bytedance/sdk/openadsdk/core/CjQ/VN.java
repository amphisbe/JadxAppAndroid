package com.bytedance.sdk.openadsdk.core.CjQ;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.ed.TH;
import com.bytedance.sdk.component.adexpress.ed.cMH;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.JXf.qQ;
import com.bytedance.sdk.openadsdk.core.SEt;
import com.bytedance.sdk.openadsdk.core.ed.JXf;
import com.bytedance.sdk.openadsdk.core.ed.ZAy;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.ms;
import com.bytedance.sdk.openadsdk.core.uBq;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.bytedance.sdk.openadsdk.ycf.ed.ys;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class VN extends com.bytedance.sdk.openadsdk.core.ys.JXf implements com.bytedance.sdk.component.adexpress.dynamic.pc, com.bytedance.sdk.component.adexpress.ed.CjQ, com.bytedance.sdk.component.adexpress.ed.GEA, GEA, ZAy.InterfaceC0128ZAy {
    private com.bytedance.sdk.component.adexpress.ed.NJ Al;
    private final Runnable Bc;
    private String CjQ;
    private final AtomicBoolean DZJ;
    private List<com.bytedance.sdk.component.adexpress.ed.cMH> Dh;
    private qQ.ZAy Dvk;
    protected boolean GEA;
    private CjQ HFI;
    protected final Context JEb;
    private com.bytedance.sdk.openadsdk.JXf.JXf JXf;

    /* JADX INFO: renamed from: Ka, reason: collision with root package name */
    private float f18467Ka;
    protected com.bytedance.sdk.component.adexpress.ed.JXf NJ;
    private JXf NK;
    private boolean OB;
    protected com.bytedance.sdk.openadsdk.core.model.hjQ QgL;
    private float RMZ;
    private ycf RW;
    private float Re;
    private String SEt;
    public FrameLayout TH;
    protected HashSet<String> VN;
    long Vgq;
    private final Runnable XC;
    protected int YF;
    private boolean ZAy;
    private com.bytedance.sdk.component.adexpress.ed.JEb Zei;
    public com.bytedance.sdk.component.adexpress.ed.pc<? extends View> Ztl;
    private final Runnable Zv;
    private final ViewTreeObserver.OnScrollChangedListener bE;
    private com.bytedance.sdk.openadsdk.core.cMH.HFI.JXf bkN;
    protected String blP;
    protected boolean bzE;
    private float cA;
    protected String cMH;
    private int ed;
    private com.bytedance.sdk.component.adexpress.ed.TH gon;
    private com.bytedance.sdk.openadsdk.pc.pc.ys gp;
    int hjQ;
    private com.bytedance.sdk.component.adexpress.ed.HFI iXK;
    private com.bytedance.sdk.openadsdk.core.JXf.JEb ju;
    private float lU;
    public boolean lw;
    private String ms;
    private int mtK;
    private float nEt;
    protected ViewGroup nZD;
    private lw pOH;
    protected AdSlot par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private TTDislikeDialogAbstract f18468pc;
    private JEb qQ;
    private com.bytedance.sdk.openadsdk.core.cMH.ed.qQ qld;
    private long th;
    private com.bytedance.sdk.openadsdk.core.cMH.JXf.ed uBq;
    protected com.bytedance.sdk.component.adexpress.ed.ed uH;
    boolean uLe;
    private cMH.ZAy uk;
    private ThemeStatusBroadcastReceiver yZ;
    boolean ycf;
    private PAGExpressAdWrapperListener ys;
    private final SparseArray<JXf.ZAy> zEM;
    public com.bytedance.sdk.openadsdk.pc.qQ zJF;

    public VN(Context context, com.bytedance.sdk.openadsdk.core.model.hjQ hjq, AdSlot adSlot, String str) {
        super(context);
        this.ZAy = true;
        this.ed = 0;
        this.cMH = "embeded_ad";
        this.CjQ = null;
        this.GEA = false;
        this.uLe = true;
        this.YF = -1;
        this.ms = "";
        this.lw = false;
        this.OB = true;
        this.hjQ = -1;
        this.zJF = new com.bytedance.sdk.openadsdk.pc.qQ();
        this.Vgq = 0L;
        this.DZJ = new AtomicBoolean(false);
        this.bE = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.VN.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                VN vn = VN.this;
                if (vn.uLe && vn.JEb()) {
                    VN.this.Vgq();
                    VN vn2 = VN.this;
                    vn2.removeCallbacks(vn2.Bc);
                    VN vn3 = VN.this;
                    vn3.postDelayed(vn3.Bc, 500L);
                }
            }
        };
        this.Bc = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.VN.2
            @Override // java.lang.Runnable
            public void run() {
                if (!uBq.ZAy(VN.this, 0, 5, false)) {
                    VN.this.HFI(8);
                } else {
                    VN vn = VN.this;
                    vn.HFI(vn.getVisibility());
                }
            }
        };
        this.XC = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.VN.3
            @Override // java.lang.Runnable
            public void run() {
                VN.this.HFI(0);
            }
        };
        this.Zv = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.VN.4
            @Override // java.lang.Runnable
            public void run() {
                VN.this.HFI(8);
            }
        };
        this.mtK = 8;
        this.zEM = new SparseArray<>();
        this.f18467Ka = -1.0f;
        this.nEt = -1.0f;
        this.cA = -1.0f;
        this.Re = -1.0f;
        this.th = 0L;
        this.cMH = str;
        this.JEb = context;
        this.QgL = hjq;
        this.par = adSlot;
        this.lw = false;
        qQ();
    }

    private void GEA() {
        if (this.QgL.GQ() == 1 && this.QgL.EuA()) {
            com.bytedance.sdk.component.adexpress.ed.HFI hfi = new com.bytedance.sdk.component.adexpress.ed.HFI(this.JEb, this.gon, new nZD(this, this.yZ, this.gon));
            this.iXK = hfi;
            this.Dh.add(hfi);
            this.uk = new com.bytedance.sdk.component.adexpress.ed.QgL(this.Dh, this.Zei);
            return;
        }
        if (RMZ()) {
            NJ();
            return;
        }
        try {
            uLe();
            ycf ycfVar = new ycf(this.JEb, this.gon, this.yZ, this.gp, this.QgL);
            this.RW = ycfVar;
            com.bytedance.sdk.component.adexpress.ed.NJ nj = new com.bytedance.sdk.component.adexpress.ed.NJ(this.JEb, this.gon, ycfVar, this);
            this.Al = nj;
            this.Dh.add(nj);
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.VN.ZAy("NativeExpressView", "NativeExpressView dynamicRender fail", e2);
        }
        com.bytedance.sdk.component.adexpress.ed.HFI hfi2 = new com.bytedance.sdk.component.adexpress.ed.HFI(this.JEb, this.gon, new nZD(this, this.yZ, this.gon));
        this.iXK = hfi2;
        this.Dh.add(hfi2);
        this.uk = new com.bytedance.sdk.component.adexpress.ed.QgL(this.Dh, this.Zei);
    }

    private void NJ() {
        this.ed = this.QgL.ju();
        try {
            uLe();
            zJF();
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.VN.ZAy("NativeExpressView", "NativeExpressView dynamicRender fail", e2);
        }
        boolean z3 = this.QgL.jPh() == 1;
        this.ZAy = z3;
        if (z3) {
            com.bytedance.sdk.component.adexpress.ed.HFI hfi = new com.bytedance.sdk.component.adexpress.ed.HFI(this.JEb, this.gon, new nZD(this, this.yZ, this.gon));
            this.iXK = hfi;
            this.Dh.add(hfi);
        }
        Objects.toString(this.Dh);
        this.uk = new com.bytedance.sdk.component.adexpress.ed.QgL(this.Dh, this.Zei);
    }

    private boolean RMZ() {
        return TextUtils.equals(this.cMH, "fullscreen_interstitial_ad") || TextUtils.equals(this.cMH, "rewarded_video") || TextUtils.equals("open_ad", this.cMH) || ycf.ed(this.cMH) || TextUtils.equals(this.cMH, "embeded_ad");
    }

    private void TH() {
        hjQ.ZAy zAyTw = this.QgL.Tw();
        if (!TextUtils.equals(this.cMH, "embeded_ad") || zAyTw == null) {
            return;
        }
        String strCMH = zAyTw.cMH();
        if (TextUtils.isEmpty(strCMH)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(strCMH);
            int iOptInt = jSONObject.optInt("width");
            int iOptInt2 = jSONObject.optInt("height");
            if (iOptInt == 0 || iOptInt2 == 0) {
                return;
            }
            this.RMZ = iOptInt2;
            this.lU = iOptInt;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Vgq() {
        if (this.DZJ.get()) {
            this.zJF.ZAy(System.currentTimeMillis(), uBq.ZAy(this));
        }
    }

    private void Ztl() {
        List<com.bytedance.sdk.component.adexpress.ed.cMH> list = this.Dh;
        if (list == null) {
            return;
        }
        Iterator<com.bytedance.sdk.component.adexpress.ed.cMH> it = list.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void bzE() {
        /*
            Method dump skipped, instruction units count: 450
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.CjQ.VN.bzE():void");
    }

    private void lU() {
        List<com.bytedance.sdk.component.adexpress.ed.cMH> list = this.Dh;
        if (list == null) {
            return;
        }
        Iterator<com.bytedance.sdk.component.adexpress.ed.cMH> it = list.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    private boolean uH() {
        return com.bytedance.sdk.openadsdk.core.model.hjQ.ys(this.QgL);
    }

    private void uLe() {
        if (com.bytedance.sdk.openadsdk.core.bzE.ys()) {
            return;
        }
        QgL.ZAy();
    }

    private void zJF() {
        com.bytedance.sdk.openadsdk.core.model.hjQ hjq = this.QgL;
        if (hjq == null || hjq.GQ() != 1 || this.QgL.zEM() == 2) {
            com.bytedance.sdk.openadsdk.core.HFI.ZAy.ZAy zAy = new com.bytedance.sdk.openadsdk.core.HFI.ZAy.ZAy();
            int i7 = this.ed;
            if (i7 != 0) {
                if (i7 == 3) {
                    com.bytedance.sdk.component.adexpress.dynamic.ys.qQ qQVar = new com.bytedance.sdk.component.adexpress.dynamic.ys.qQ();
                    Context applicationContext = this.JEb.getApplicationContext();
                    com.bytedance.sdk.component.adexpress.ed.TH th = this.gon;
                    ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver = this.yZ;
                    boolean z3 = this.lw;
                    com.bytedance.sdk.component.adexpress.ed.ed edVar = new com.bytedance.sdk.component.adexpress.ed.ed(applicationContext, th, themeStatusBroadcastReceiver, z3, qQVar, this, zAy, new HFI(this.JEb, themeStatusBroadcastReceiver, z3, qQVar, th, zAy));
                    this.uH = edVar;
                    this.Dh.add(edVar);
                    return;
                }
                if (i7 == 7) {
                    com.bytedance.sdk.openadsdk.core.cMH.HFI.JXf jXf = new com.bytedance.sdk.openadsdk.core.cMH.HFI.JXf(this.JEb, this.QgL, this.lw, (com.bytedance.sdk.openadsdk.core.cMH.HFI.ZAy) this.gon, this);
                    this.bkN = jXf;
                    com.bytedance.sdk.openadsdk.core.cMH.ed.qQ qQVar2 = new com.bytedance.sdk.openadsdk.core.cMH.ed.qQ(this.JEb, jXf, this, this.gon);
                    this.qld = qQVar2;
                    qQVar2.ZAy(this);
                    this.Dh.add(this.qld);
                    return;
                }
                if (i7 != 9) {
                    if (i7 != 10) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.core.cMH.HFI.HFI hfi = new com.bytedance.sdk.openadsdk.core.cMH.HFI.HFI(this.JEb, this.QgL, this.lw, (com.bytedance.sdk.openadsdk.core.cMH.HFI.ZAy) this.gon, this);
                    this.bkN = hfi;
                    com.bytedance.sdk.openadsdk.core.cMH.ed.qQ qQVar3 = new com.bytedance.sdk.openadsdk.core.cMH.ed.qQ(this.JEb, hfi, this, this.gon);
                    this.qld = qQVar3;
                    qQVar3.ZAy(this);
                    this.Dh.add(this.qld);
                    return;
                }
            }
            ycf ycfVar = new ycf(this.JEb, this.gon, this.yZ, this.gp, this.QgL);
            this.RW = ycfVar;
            com.bytedance.sdk.component.adexpress.ed.NJ nj = new com.bytedance.sdk.component.adexpress.ed.NJ(this.JEb, this.gon, ycfVar, this);
            this.Al = nj;
            this.Dh.add(nj);
        }
    }

    public boolean CjQ() {
        return true;
    }

    public void HFI() {
    }

    public boolean JEb() {
        return true;
    }

    public long JXf() {
        return 0L;
    }

    public void QgL() {
        try {
            JXf jXf = this.NK;
            if (jXf != null) {
                jXf.ed();
            }
            lw();
            removeAllViews();
            if (getParent() != null) {
                ((ViewGroup) getParent()).removeView(this);
            }
            List<com.bytedance.sdk.component.adexpress.ed.cMH> list = this.Dh;
            if (list != null) {
                Iterator<com.bytedance.sdk.component.adexpress.ed.cMH> it = list.iterator();
                while (it.hasNext()) {
                    it.next().ZAy();
                }
            }
            com.bytedance.sdk.openadsdk.ycf.ed.ys.ZAy(this.QgL);
            com.bytedance.sdk.openadsdk.ycf.ZAy.JXf.ed(this.QgL);
            this.JXf = null;
            this.f18468pc = null;
            this.par = null;
            this.QgL = null;
            this.ys = null;
            this.HFI = null;
            this.NJ = null;
            this.qQ = null;
            com.bytedance.sdk.openadsdk.core.cMH.JXf.ed edVar = this.uBq;
            if (edVar != null) {
                edVar.JXf();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.ZAy("NativeExpressView", "detach error", th);
        }
    }

    public void VN() {
        try {
            FrameLayout frameLayout = this.TH;
            if (frameLayout == null || frameLayout.getParent() == null) {
                return;
            }
            removeView(this.TH);
        } catch (Throwable unused) {
        }
    }

    public void YF() {
        com.bytedance.sdk.openadsdk.core.model.pc pcVarAM;
        com.bytedance.sdk.openadsdk.core.par.pc pcVarZAy;
        com.bytedance.sdk.component.adexpress.ed.pc<? extends View> pcVar = this.Ztl;
        if (pcVar instanceof ycf) {
            if (pcVar == null) {
                return;
            }
            ((ycf) pcVar).CjQ();
            com.bytedance.sdk.openadsdk.core.model.hjQ hjq = this.QgL;
            com.bytedance.sdk.component.utils.JEb.ed().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.VN.6
                @Override // java.lang.Runnable
                public void run() {
                    VN.this.ys(1);
                }
            }, ((long) (hjq != null ? hjq.nZD().pc() : 5)) * 1000);
        } else if (pcVar instanceof com.bytedance.sdk.openadsdk.core.cMH.HFI.HFI) {
            ((com.bytedance.sdk.openadsdk.core.cMH.HFI.HFI) pcVar).par();
        }
        com.bytedance.sdk.openadsdk.core.model.hjQ hjq2 = this.QgL;
        if (hjq2 != null && (pcVarAM = hjq2.AM()) != null && (pcVarZAy = pcVarAM.ZAy()) != null) {
            pcVarZAy.ZAy(0L);
        }
        if ((this.Ztl instanceof com.bytedance.sdk.openadsdk.core.cMH.HFI.HFI) && com.bytedance.sdk.openadsdk.core.model.uLe.ZAy(this.QgL)) {
            ZAy(this.Ztl);
        }
    }

    public void ZAy() {
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.GEA
    public void a_(int i7) {
        com.bytedance.sdk.component.adexpress.ed.JEb jEb = this.Zei;
        if (jEb != null) {
            if (!this.ZAy) {
                jEb.CjQ();
            }
            this.Zei.JEb();
            ((TH) this.Zei).par();
        }
        PAGExpressAdWrapperListener pAGExpressAdWrapperListener = this.ys;
        if (pAGExpressAdWrapperListener != null) {
            pAGExpressAdWrapperListener.onRenderFail(this, com.bytedance.sdk.openadsdk.core.CjQ.ZAy(i7), i7);
        }
        lw lwVar = this.pOH;
        if (lwVar != null) {
            lwVar.ZAy(this.QgL, this.cMH);
        }
    }

    public void blP() {
        if (this.QgL == null) {
            return;
        }
        this.Vgq = SystemClock.elapsedRealtime();
        if (this.QgL.Jk()) {
            JXf jXf = this.NK;
            if (jXf == null) {
                a_(106);
                return;
            } else {
                jXf.ZAy((com.bytedance.sdk.component.adexpress.ed.GEA) this);
                this.NK.ZAy();
                return;
            }
        }
        this.gp.ZAy();
        cMH.ZAy zAy = this.uk;
        if (zAy != null) {
            zAy.ZAy(this);
        }
        try {
            this.uk.ZAy();
        } catch (Throwable unused) {
        }
    }

    public void cMH() {
        ycf ycfVar = this.RW;
        if (ycfVar == null || ycfVar.ys() == null) {
            return;
        }
        this.RW.HFI();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b4  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r13) {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.CjQ.VN.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public void ed() {
    }

    public com.bytedance.sdk.openadsdk.pc.qQ getAdShowTime() {
        return this.zJF;
    }

    public JXf getBrandBannerController() {
        return this.NK;
    }

    public CjQ getClickCreativeListener() {
        return this.HFI;
    }

    public JEb getClickListener() {
        return this.qQ;
    }

    public String getClosedListenerKey() {
        return this.SEt;
    }

    public int getDynamicShowType() {
        com.bytedance.sdk.component.adexpress.ed.pc<? extends View> pcVar = this.Ztl;
        if (pcVar != null) {
            return pcVar.JXf();
        }
        return 0;
    }

    public int getExpectExpressHeight() {
        return Float.valueOf(this.RMZ).intValue();
    }

    public int getExpectExpressWidth() {
        return Float.valueOf(this.lU).intValue();
    }

    public ms getJsObject() {
        ycf ycfVar = this.RW;
        if (ycfVar != null) {
            return ycfVar.NJ();
        }
        return null;
    }

    public int getRenderEngineCacheType() {
        cMH cmhGEA;
        com.bytedance.sdk.component.adexpress.ed.pc<? extends View> pcVar = this.Ztl;
        if (!(pcVar instanceof ycf) || (cmhGEA = ((ycf) pcVar).GEA()) == null) {
            return 0;
        }
        return cmhGEA.ZAy();
    }

    public int getRenderTimeout() {
        return com.bytedance.sdk.openadsdk.core.uLe.pc().ycf();
    }

    public String getUgenTemplateErrorReason() {
        return this.ms;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ed.ZAy.InterfaceC0128ZAy
    public long getVideoProgress() {
        com.bytedance.sdk.openadsdk.core.JXf.JEb jEb = this.ju;
        if (jEb != null) {
            return jEb.getVideoProgress();
        }
        return 0L;
    }

    public com.bytedance.sdk.component.JEb.HFI getWebView() {
        ycf ycfVar = this.RW;
        if (ycfVar == null) {
            return null;
        }
        return ycfVar.ZAy();
    }

    public boolean hjQ() {
        return this.DZJ.get();
    }

    public void lw() {
        com.bytedance.sdk.openadsdk.core.model.pc pcVarAM;
        com.bytedance.sdk.openadsdk.core.par.pc pcVarZAy;
        com.bytedance.sdk.openadsdk.core.model.hjQ hjq = this.QgL;
        if (hjq == null || (pcVarAM = hjq.AM()) == null || (pcVarZAy = pcVarAM.ZAy()) == null) {
            return;
        }
        pcVarZAy.ys(getVideoProgress());
    }

    public boolean nZD() {
        com.bytedance.sdk.component.adexpress.ed.pc<? extends View> pcVar = this.Ztl;
        return pcVar != null && (pcVar instanceof nZD);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Vgq();
        Ztl();
        getViewTreeObserver().addOnScrollChangedListener(this.bE);
        com.bytedance.sdk.openadsdk.core.JEb.ed().ZAy(this.SEt, this.Dvk);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnScrollChangedListener(this.bE);
        com.bytedance.sdk.openadsdk.core.JEb.ed().HFI(this.SEt);
        lU();
        ZAy(8, true, true);
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        super.onLayout(z3, i7, i9, i10, i11);
        Vgq();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z3) {
        super.onWindowFocusChanged(z3);
        if (Build.VERSION.SDK_INT < 28) {
            onWindowVisibilityChanged(z3 ? getVisibility() : 8);
        }
        Vgq();
        com.bytedance.sdk.openadsdk.ycf.ZAy.JXf.ZAy(this.QgL, z3);
        if (z3) {
            com.bytedance.sdk.openadsdk.ycf.ed.ys.ZAy(this.QgL, 4);
        } else {
            com.bytedance.sdk.openadsdk.ycf.ed.ys.ZAy(this.QgL, 8);
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i7) {
        super.onWindowVisibilityChanged(i7);
        ZAy(i7, true, false);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.pc
    public void onvideoComplate() {
    }

    public void par() {
    }

    public long pc() {
        return 0L;
    }

    public void qQ() {
        this.VN = new HashSet<>();
        this.yZ = new ThemeStatusBroadcastReceiver();
        AdSlot adSlot = this.par;
        if (adSlot != null) {
            this.lU = adSlot.getExpressViewAcceptedWidth();
            this.RMZ = this.par.getExpressViewAcceptedHeight();
            TH();
            this.CjQ = this.par.getCodeId();
            if (TextUtils.equals(this.cMH, "fullscreen_interstitial_ad")) {
                this.hjQ = this.QgL.Dr();
            } else if (TextUtils.equals(this.cMH, "rewarded_video")) {
                this.hjQ = this.QgL.Tkq();
            } else if (TextUtils.equals(this.cMH, "open_ad")) {
                com.bytedance.sdk.openadsdk.core.model.hjQ hjq = this.QgL;
                if (hjq == null || hjq.ZAy() < 0) {
                    this.hjQ = com.bytedance.sdk.openadsdk.core.uLe.pc().nZD(this.CjQ);
                } else {
                    this.hjQ = this.QgL.ZAy();
                }
                if (this.hjQ < 0) {
                    this.hjQ = 5;
                }
            }
        }
        setBackgroundColor(0);
        if (this.QgL.Jk()) {
            this.NK = new JXf(this.JEb, this, this.QgL, this.cMH);
            return;
        }
        bzE();
        this.Dh = new ArrayList();
        GEA();
        com.bytedance.sdk.component.adexpress.ed.NJ nj = this.Al;
        if (nj != null) {
            this.RW = (ycf) nj.ed();
        }
        ms jsObject = getJsObject();
        if (jsObject != null) {
            jsObject.HFI(this.cMH);
        }
    }

    public void setBackupListener(com.bytedance.sdk.component.adexpress.ed.JXf jXf) {
        this.NJ = jXf;
        com.bytedance.sdk.component.adexpress.ed.HFI hfi = this.iXK;
        if (hfi != null) {
            hfi.ZAy(jXf);
        }
    }

    public void setBannerClickClosedListener(qQ.ZAy zAy) {
        this.Dvk = zAy;
    }

    public void setClickCreativeListener(CjQ cjQ) {
        this.HFI = cjQ;
        if (cjQ != null) {
            cjQ.ZAy((ZAy.InterfaceC0128ZAy) this);
        }
    }

    public void setClickListener(JEb jEb) {
        this.qQ = jEb;
    }

    public void setClosedListenerKey(String str) {
        this.SEt = str;
        JXf jXf = this.NK;
        if (jXf != null) {
            jXf.ZAy(str);
        }
    }

    public void setDislike(com.bytedance.sdk.openadsdk.JXf.JXf jXf) {
        ZAy zAy;
        com.bytedance.sdk.component.adexpress.ed.pc<? extends View> pcVar = this.Ztl;
        if (pcVar != null && (pcVar instanceof nZD) && (zAy = (ZAy) pcVar.ys()) != null) {
            zAy.setDislikeInner(jXf);
        }
        JXf jXf2 = this.NK;
        if (jXf2 != null) {
            jXf2.ZAy(jXf);
        }
        this.JXf = jXf;
    }

    public void setExpressInteractionListener(PAGExpressAdWrapperListener pAGExpressAdWrapperListener) {
        this.ys = pAGExpressAdWrapperListener;
        JXf jXf = this.NK;
        if (jXf != null) {
            jXf.ZAy(pAGExpressAdWrapperListener);
        }
    }

    public void setJsbLandingPageOpenListener(com.bytedance.sdk.openadsdk.core.widget.ys ysVar) {
        if (this.RW != null && getJsObject() != null) {
            getJsObject().ZAy(ysVar);
        }
        com.bytedance.sdk.openadsdk.core.cMH.HFI.JXf jXf = this.bkN;
        if (jXf != null) {
            jXf.ZAy(ysVar);
        }
    }

    public void setOuterDislike(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        ZAy zAy;
        com.bytedance.sdk.component.adexpress.ed.pc<? extends View> pcVar = this.Ztl;
        if (pcVar != null && (pcVar instanceof nZD) && (zAy = (ZAy) pcVar.ys()) != null) {
            zAy.setDislikeOuter(tTDislikeDialogAbstract);
        }
        JXf jXf = this.NK;
        if (jXf != null) {
            jXf.ZAy(tTDislikeDialogAbstract);
        }
        this.f18468pc = tTDislikeDialogAbstract;
    }

    public void setSoundMute(boolean z3) {
        this.lw = z3;
        com.bytedance.sdk.component.adexpress.ed.ed edVar = this.uH;
        if (edVar != null && edVar.ed() != null) {
            this.uH.ed().setSoundMute(z3);
        }
        com.bytedance.sdk.component.adexpress.ed.pc<? extends View> pcVar = this.Ztl;
        if (pcVar instanceof com.bytedance.sdk.openadsdk.core.cMH.HFI.JXf) {
            ((com.bytedance.sdk.openadsdk.core.cMH.HFI.JXf) pcVar).setSoundMute(z3);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.pc
    public void setTime(CharSequence charSequence, int i7, int i9, boolean z3) {
        try {
            int i10 = Integer.parseInt(String.valueOf(charSequence));
            ed(i10, i7);
            com.bytedance.sdk.openadsdk.core.cMH.JXf.ed edVar = this.uBq;
            if (edVar != null) {
                edVar.ZAy(i10);
            }
        } catch (NumberFormatException unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.pc
    public void setTimeUpdate(int i7) {
    }

    public void setVastVideoHelper(com.bytedance.sdk.openadsdk.core.JXf.JEb jEb) {
        this.ju = jEb;
    }

    public void setVideoBusiness(com.bytedance.sdk.openadsdk.core.QgL.pc.ed edVar) {
        ycf ycfVar = this.RW;
        if (ycfVar != null) {
            ycfVar.ZAy(edVar);
        }
    }

    public void setVideoFrameChangeListener(com.bytedance.sdk.openadsdk.QgL.qQ qQVar) {
        if (this.RW == null || getJsObject() == null) {
            return;
        }
        getJsObject().ZAy(qQVar);
    }

    public void ycf() {
        com.bytedance.sdk.openadsdk.core.cMH.JXf.ed edVar = new com.bytedance.sdk.openadsdk.core.cMH.JXf.ed(this.JEb, this.QgL);
        this.uBq = edVar;
        edVar.ZAy(this);
        this.uBq.ZAy(new com.bytedance.sdk.openadsdk.core.cMH.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.VN.7
        });
    }

    public int ys() {
        return 0;
    }

    public void HFI(int i7) {
        com.bytedance.sdk.component.adexpress.ed.pc<? extends View> pcVar = this.Ztl;
        if (pcVar == null || !(pcVar instanceof ycf)) {
            return;
        }
        ((ycf) pcVar).ZAy(i7);
        this.mtK = i7;
    }

    public void JXf(JSONObject jSONObject) {
    }

    public void ZAy(int i7) {
    }

    public void ed(int i7) {
    }

    public void ZAy(int i7, com.bytedance.sdk.component.adexpress.ed.bzE bze) {
    }

    public boolean ed(com.bytedance.sdk.component.adexpress.ed.bzE bze) {
        return true;
    }

    public void ys(int i7) {
        if (com.bytedance.sdk.openadsdk.core.model.VN.JXf(this.QgL)) {
            com.bytedance.sdk.component.adexpress.ed.pc<? extends View> pcVar = this.Ztl;
            if (pcVar instanceof ycf) {
                ((ycf) pcVar).ed(i7);
            }
        }
    }

    public ys.ZAy JXf(int i7) {
        return new ys.ZAy(i7);
    }

    public void ZAy(int i7, String str) {
    }

    public boolean ed(JSONObject jSONObject) {
        return false;
    }

    public void ZAy(TH.ZAy zAy) {
    }

    public void ZAy(String str, JSONObject jSONObject) {
    }

    public void ed(int i7, int i9) {
        int iMin;
        if (TextUtils.equals(this.cMH, "banner_ad")) {
            return;
        }
        int i10 = this.hjQ;
        int i11 = ((i9 < i10 || i10 < 0 || !(this.ycf || TextUtils.equals(this.cMH, "open_ad"))) && !((i7 == 0 && TextUtils.equals(this.cMH, "open_ad")) || ys() == 5)) ? 0 : 1;
        if (i9 <= this.hjQ) {
            com.bytedance.sdk.openadsdk.core.model.hjQ hjq = this.QgL;
            if (hjq != null && hjq.JA() != null) {
                iMin = (int) (Math.min(this.hjQ, this.QgL.JA().HFI() * ((double) this.QgL.JA().lw())) - ((double) i9));
            } else {
                iMin = this.hjQ - i9;
            }
        } else {
            iMin = 0;
        }
        com.bytedance.sdk.component.adexpress.ed.ed edVar = this.uH;
        if (edVar != null && edVar.ed() != null) {
            this.uH.ed().setTime(String.valueOf(i7), i11, iMin, false);
        }
        com.bytedance.sdk.component.adexpress.ed.pc<? extends View> pcVar = this.Ztl;
        if (pcVar instanceof com.bytedance.sdk.openadsdk.core.cMH.HFI.JXf) {
            ((com.bytedance.sdk.openadsdk.core.cMH.HFI.JXf) pcVar).setTime(String.valueOf(i7), i11, iMin, false);
        }
    }

    public void ZAy(boolean z3, String str) {
    }

    public boolean ZAy(JSONObject jSONObject) {
        return false;
    }

    public void ZAy(int i7, boolean z3, boolean z7) {
        this.uLe = z3;
        removeCallbacks(this.Zv);
        removeCallbacks(this.XC);
        if (i7 == 0) {
            if (z7) {
                this.XC.run();
                return;
            } else {
                postDelayed(this.XC, 50L);
                return;
            }
        }
        if (z7) {
            this.Zv.run();
        } else {
            postDelayed(this.Zv, 50L);
        }
    }

    public void ed(int i7, String str) {
        ms msVarNJ;
        com.bytedance.sdk.component.adexpress.ed.pc<? extends View> pcVar = this.Ztl;
        if (pcVar == null || !(pcVar instanceof ycf) || (msVarNJ = ((ycf) pcVar).NJ()) == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("time", i7);
            jSONObject.put("flag", str);
            msVarNJ.ZAy("onVideoPaused", jSONObject);
        } catch (JSONException unused) {
        }
    }

    public void ZAy(View view, int i7, com.bytedance.sdk.component.adexpress.JXf jXf) {
        View view2;
        JSONObject jSONObject;
        com.bytedance.sdk.component.utils.VN.ZAy("ClickCreativeListener", "trigger Class2 method1", Integer.valueOf(i7));
        if (i7 == -1 || jXf == null) {
            return;
        }
        HashMap map = new HashMap();
        if (Ztl.JXf(this.QgL)) {
            map.put("click_scence", 3);
        } else {
            map.put("click_scence", 1);
        }
        com.bytedance.sdk.openadsdk.core.model.NJ nj = (com.bytedance.sdk.openadsdk.core.model.NJ) jXf;
        if (com.bytedance.sdk.openadsdk.core.model.VN.JXf(this.QgL)) {
            try {
                JSONObject jSONObject2 = nj.uLe;
                if (jSONObject2 != null) {
                    int iOptInt = jSONObject2.optInt("click_type", 0);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("click_type", iOptInt);
                    map.put("pag_json_data", jSONObject3.toString());
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.VN.JXf(th.toString(), new Object[0]);
            }
        }
        CjQ cjQ = this.HFI;
        if (cjQ != null) {
            cjQ.pc(getDynamicShowType());
            this.HFI.ZAy(map);
        }
        JEb jEb = this.qQ;
        if (jEb != null) {
            jEb.pc(getDynamicShowType());
            this.qQ.ZAy(map);
        }
        float f5 = nj.ZAy;
        float f10 = nj.ed;
        float f11 = nj.JXf;
        float f12 = nj.f18536pc;
        boolean z3 = nj.GEA;
        SparseArray<JXf.ZAy> sparseArray = nj.bzE;
        if (sparseArray == null || sparseArray.size() == 0) {
            sparseArray = this.zEM;
        }
        SparseArray<JXf.ZAy> sparseArray2 = sparseArray;
        String str = nj.par;
        if (view == null) {
            view2 = this;
        } else {
            jSONObjectZAy = view != this ? ZAy(view) : null;
            view2 = view;
        }
        nj.QgL = i7;
        if (jSONObjectZAy != null && nj.TH == null) {
            nj.TH = jSONObjectZAy;
        }
        if (i7 != 13) {
            switch (i7) {
                case 1:
                    FrameLayout frameLayout = this.TH;
                    if (frameLayout != null) {
                        frameLayout.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0));
                    }
                    com.bytedance.sdk.openadsdk.core.model.hjQ hjq = this.QgL;
                    if (hjq == null || hjq.bkN() != 1 || z3) {
                        JEb jEb2 = this.qQ;
                        if (jEb2 != null) {
                            jEb2.ZAy(nj);
                            this.qQ.ZAy(str);
                            this.qQ.ZAy(view2, f5, f10, f11, f12, sparseArray2, z3);
                        }
                        PAGExpressAdWrapperListener pAGExpressAdWrapperListener = this.ys;
                        if (pAGExpressAdWrapperListener != null && !nj.YF) {
                            pAGExpressAdWrapperListener.onAdClicked();
                            break;
                        }
                    }
                    break;
                case 2:
                    if (nj.NJ > 0) {
                        SEt.ZAy(true);
                    }
                    CjQ cjQ2 = this.HFI;
                    if (cjQ2 != null) {
                        cjQ2.ZAy(nj);
                        this.HFI.ZAy(str);
                        if (com.bytedance.sdk.openadsdk.core.model.VN.JXf(this.QgL) && (jSONObject = nj.uLe) != null) {
                            this.HFI.pc(jSONObject.optBoolean("is_ceiling_page", false));
                        }
                        this.HFI.ZAy(view2, f5, f10, f11, f12, sparseArray2, z3);
                    }
                    PAGExpressAdWrapperListener pAGExpressAdWrapperListener2 = this.ys;
                    if (pAGExpressAdWrapperListener2 != null && !nj.YF) {
                        pAGExpressAdWrapperListener2.onAdClicked();
                    }
                    SEt.ZAy(false);
                    com.bytedance.sdk.openadsdk.ycf.ed.ys.ZAy(this.QgL, 9);
                    break;
                case 3:
                    TTDislikeDialogAbstract tTDislikeDialogAbstract = this.f18468pc;
                    if (tTDislikeDialogAbstract != null) {
                        tTDislikeDialogAbstract.show();
                    } else {
                        com.bytedance.sdk.openadsdk.JXf.JXf jXf2 = this.JXf;
                        if (jXf2 != null) {
                            jXf2.ZAy();
                        } else {
                            TTDelegateActivity.ZAy(this.QgL, this.SEt);
                        }
                    }
                    break;
                case 4:
                    FrameLayout frameLayout2 = this.TH;
                    if (frameLayout2 != null) {
                        frameLayout2.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0));
                    }
                    com.bytedance.sdk.openadsdk.core.model.hjQ hjq2 = this.QgL;
                    if (hjq2 == null || hjq2.bkN() != 1 || z3) {
                        pOH.JXf(this.QgL);
                        if ("embeded_ad".equals(this.cMH) && uH() && !this.bzE && pOH.JXf(this.QgL)) {
                            CjQ cjQ3 = this.HFI;
                            if (cjQ3 != null) {
                                cjQ3.ZAy(nj);
                                this.HFI.ZAy(str);
                                this.HFI.ZAy(view2, f5, f10, f11, f12, sparseArray2, z3);
                            }
                        } else {
                            JEb jEb3 = this.qQ;
                            if (jEb3 != null) {
                                jEb3.ZAy(nj);
                                this.qQ.ZAy(str);
                                this.qQ.ZAy(view2, f5, f10, f11, f12, sparseArray2, z3);
                            }
                        }
                        PAGExpressAdWrapperListener pAGExpressAdWrapperListener3 = this.ys;
                        if (pAGExpressAdWrapperListener3 != null && !nj.YF) {
                            pAGExpressAdWrapperListener3.onAdClicked();
                            break;
                        }
                    }
                    break;
                case 5:
                    ZAy(!this.lw, "dynamicClick");
                    break;
                case 6:
                    ZAy();
                    break;
                case 7:
                    TTWebsiteActivity.ZAy(this.JEb, this.QgL, this.cMH);
                    break;
            }
            return;
        }
        int i9 = nj.blP;
        if (i9 >= 0) {
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("switch", i9);
                ZAy(jSONObject4);
            } catch (Throwable unused) {
            }
        }
    }

    public void qQ(int i7) {
        com.bytedance.sdk.component.adexpress.ed.pc<? extends View> pcVar = this.Ztl;
        if ((pcVar instanceof com.bytedance.sdk.openadsdk.core.cMH.HFI.HFI) && i7 == 4) {
            ((com.bytedance.sdk.openadsdk.core.cMH.HFI.HFI) pcVar).cMH();
        }
    }

    public VN(Context context, com.bytedance.sdk.openadsdk.core.model.hjQ hjq, AdSlot adSlot, String str, boolean z3, boolean z7) {
        super(context);
        this.ZAy = true;
        this.ed = 0;
        this.cMH = "embeded_ad";
        this.CjQ = null;
        this.GEA = false;
        this.uLe = true;
        this.YF = -1;
        this.ms = "";
        this.lw = false;
        this.OB = true;
        this.hjQ = -1;
        this.zJF = new com.bytedance.sdk.openadsdk.pc.qQ();
        this.Vgq = 0L;
        this.DZJ = new AtomicBoolean(false);
        this.bE = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.VN.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                VN vn = VN.this;
                if (vn.uLe && vn.JEb()) {
                    VN.this.Vgq();
                    VN vn2 = VN.this;
                    vn2.removeCallbacks(vn2.Bc);
                    VN vn3 = VN.this;
                    vn3.postDelayed(vn3.Bc, 500L);
                }
            }
        };
        this.Bc = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.VN.2
            @Override // java.lang.Runnable
            public void run() {
                if (!uBq.ZAy(VN.this, 0, 5, false)) {
                    VN.this.HFI(8);
                } else {
                    VN vn = VN.this;
                    vn.HFI(vn.getVisibility());
                }
            }
        };
        this.XC = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.VN.3
            @Override // java.lang.Runnable
            public void run() {
                VN.this.HFI(0);
            }
        };
        this.Zv = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.VN.4
            @Override // java.lang.Runnable
            public void run() {
                VN.this.HFI(8);
            }
        };
        this.mtK = 8;
        this.zEM = new SparseArray<>();
        this.f18467Ka = -1.0f;
        this.nEt = -1.0f;
        this.cA = -1.0f;
        this.Re = -1.0f;
        this.th = 0L;
        this.cMH = str;
        this.JEb = context;
        this.QgL = hjq;
        this.par = adSlot;
        this.lw = z3;
        this.OB = z7;
        qQ();
    }

    public static JSONObject ZAy(View view) {
        try {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", view.getWidth());
            jSONObject.put("height", view.getHeight());
            jSONObject.put(TtmlNode.LEFT, iArr[0]);
            jSONObject.put("top", iArr[1]);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public void ZAy(com.bytedance.sdk.component.adexpress.ed.pc<? extends View> pcVar, com.bytedance.sdk.component.adexpress.ed.bzE bze) {
        com.bytedance.sdk.openadsdk.core.model.hjQ hjq;
        this.DZJ.set(true);
        this.Ztl = pcVar;
        pcVar.JXf();
        if (this.mtK != getWindowVisibility() && CjQ()) {
            HFI(getWindowVisibility());
        }
        if (pcVar.JXf() == 3 && (hjq = this.QgL) != null && hjq.iXK() == 1) {
            this.QgL.CjQ(0);
        }
        if (pcVar.JXf() != 1) {
            View viewYs = pcVar.ys();
            if (viewYs.getParent() != null) {
                ((ViewGroup) viewYs.getParent()).removeView(viewYs);
            }
            ArrayList arrayList = new ArrayList();
            for (int i7 = 0; i7 < getChildCount(); i7++) {
                arrayList.add(getChildAt(i7));
            }
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                if (arrayList.get(i9) instanceof com.bytedance.sdk.component.JEb.HFI) {
                    removeView((View) arrayList.get(i9));
                }
            }
            if (com.bytedance.sdk.openadsdk.core.model.VN.JXf(this.QgL)) {
                addView(pcVar.ys(), new FrameLayout.LayoutParams(-1, -1));
            } else {
                addView(pcVar.ys());
            }
        }
        com.bytedance.sdk.openadsdk.core.model.hjQ hjq2 = this.QgL;
        if (hjq2 != null) {
            com.bytedance.sdk.openadsdk.GEA.JXf.ZAy(hjq2.qQ(), this.Vgq, this.cMH, pcVar.JXf());
        }
        com.bytedance.sdk.component.adexpress.ed.JEb jEb = this.Zei;
        if (jEb != null) {
            ((TH) jEb).par();
        }
        PAGExpressAdWrapperListener pAGExpressAdWrapperListener = this.ys;
        if (pAGExpressAdWrapperListener != null) {
            pAGExpressAdWrapperListener.onRenderSuccess(this, (float) bze.JXf(), (float) bze.pc());
        }
        if ((this.Ztl instanceof com.bytedance.sdk.openadsdk.core.cMH.HFI.HFI) && com.bytedance.sdk.openadsdk.core.model.uLe.ZAy(this.QgL)) {
            ycf();
        }
        if (ed(bze)) {
            com.bytedance.sdk.openadsdk.ycf.ed.ys.ZAy(this, this.QgL, JXf(getDynamicShowType()));
        }
        lw lwVar = this.pOH;
        if (lwVar != null) {
            lwVar.ZAy(this.QgL, this.cMH);
        }
    }

    public JSONObject ZAy(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        if (!(this.Ztl instanceof ycf)) {
            return null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            int renderEngineCacheType = getRenderEngineCacheType();
            if (hjq != null) {
                if (hjq.Tw() != null && hjq.Tw().QgL()) {
                    jSONObject.put("engine_version", hjq.Tw().par());
                } else if (hjq.DE() != null) {
                    jSONObject.put("engine_version", "v3");
                } else {
                    jSONObject.put("engine_version", "v1");
                }
            }
            jSONObject.put("engine_type", renderEngineCacheType);
        } catch (Exception e2) {
            e2.getMessage();
        }
        return jSONObject;
    }

    public void ZAy(com.bytedance.sdk.component.adexpress.ed.pc pcVar) {
        if (this.uBq == null) {
            return;
        }
        try {
            if (pcVar instanceof com.bytedance.sdk.openadsdk.core.cMH.HFI.HFI) {
                ViewGroup viewGroup = (ViewGroup) ((com.bytedance.sdk.openadsdk.core.cMH.HFI.HFI) pcVar).HFI().par();
                this.nZD = viewGroup;
                if (viewGroup != null) {
                    this.uBq.ZAy();
                    View viewEd = this.uBq.ed();
                    if (viewEd != null) {
                        ViewGroup viewGroup2 = (ViewGroup) viewEd.getParent();
                        if (viewGroup2 != null) {
                            viewGroup2.removeView(viewEd);
                        }
                        this.nZD.addView(viewEd, new ViewGroup.LayoutParams(-1, -1));
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }
}
