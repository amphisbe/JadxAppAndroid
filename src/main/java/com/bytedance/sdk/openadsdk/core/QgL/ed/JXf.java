package com.bytedance.sdk.openadsdk.core.QgL.ed;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Pair;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy;
import com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf;
import com.bytedance.sdk.component.utils.JEb;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.component.utils.Vgq;
import com.bytedance.sdk.component.utils.YF;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.bzE.TH;
import com.bytedance.sdk.openadsdk.bzE.bzE;
import com.bytedance.sdk.openadsdk.core.CjQ.ycf;
import com.bytedance.sdk.openadsdk.core.QgL.ed.HFI;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.pc.qQ;
import com.bytedance.sdk.openadsdk.pc.ys.ed.GEA;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class JXf extends com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy {
    private final ZAy.InterfaceC0044ZAy Al;
    private WeakReference<JXf.pc> Bc;
    private final boolean DZJ;
    private int Dh;
    private long Dvk;
    private final boolean NK;
    private final boolean OB;
    private qQ RW;
    private long SEt;
    private WeakReference<ZAy> XC;
    private int Zei;
    private int Zv;
    private boolean bE;
    private final Vgq.ZAy bkN;
    private boolean gon;
    private int iXK;
    private final String pOH;
    private final Runnable qld;
    private ed uk;
    private int yZ;

    public interface ZAy {
        void HFI();

        void ZAy(int i7);
    }

    public JXf(Context context, ViewGroup viewGroup, hjQ hjq, String str, boolean z3, boolean z7, boolean z10, qQ qQVar) {
        super(context, hjq, viewGroup);
        this.SEt = 0L;
        this.Dvk = 0L;
        this.bE = true;
        this.Zv = 0;
        this.yZ = 0;
        this.Al = new ZAy.InterfaceC0044ZAy() { // from class: com.bytedance.sdk.openadsdk.core.QgL.ed.JXf.1
            @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.InterfaceC0044ZAy
            public void JXf(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy) {
            }

            @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.InterfaceC0044ZAy
            public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy) {
                com.bytedance.sdk.openadsdk.core.par.pc pcVarZAy;
                ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).JXf.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.QgL.ed.JXf.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            com.bytedance.sdk.openadsdk.ycf.ed.ys.ZAy(((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).CjQ, 5);
                            com.bytedance.sdk.openadsdk.ycf.ZAy.JXf.ZAy(((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).CjQ, 5);
                            if (((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).lU != null) {
                                ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).lU.ZAy(9);
                            }
                        } catch (Exception unused) {
                        }
                        JXf.this.NK();
                    }
                });
                com.bytedance.sdk.openadsdk.core.model.pc pcVarAM = ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).CjQ.AM();
                if (pcVarAM == null || (pcVarZAy = pcVarAM.ZAy()) == null) {
                    return;
                }
                pcVarZAy.pc(((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).JEb);
            }

            @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.InterfaceC0044ZAy
            public void ed(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy, int i7) {
            }

            @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.InterfaceC0044ZAy
            public void pc(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy) {
                com.bytedance.sdk.openadsdk.core.par.pc pcVarZAy;
                com.bytedance.sdk.openadsdk.core.model.pc pcVarAM = ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).CjQ.AM();
                if (pcVarAM != null && (pcVarZAy = pcVarAM.ZAy()) != null) {
                    pcVarZAy.ed(((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).JEb);
                }
                com.bytedance.sdk.openadsdk.ycf.ed.ys.ZAy(((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).CjQ, 3);
                if (((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).lU != null) {
                    ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).lU.ZAy(0);
                }
            }

            @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.InterfaceC0044ZAy
            public void ys(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy) {
                com.bytedance.sdk.openadsdk.core.par.pc pcVarZAy;
                com.bytedance.sdk.openadsdk.core.model.pc pcVarAM = ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).CjQ.AM();
                if (pcVarAM != null && (pcVarZAy = pcVarAM.ZAy()) != null) {
                    pcVarZAy.JXf(((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).JEb);
                }
                if (((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).lU != null) {
                    ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).lU.ZAy(1);
                }
            }

            @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.InterfaceC0044ZAy
            public void ed(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy) {
                ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).JXf.removeCallbacks(JXf.this.qld);
                ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).JXf.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.QgL.ed.JXf.1.4
                    @Override // java.lang.Runnable
                    public void run() {
                        if (JXf.this.Bc != null && JXf.this.Bc.get() != null) {
                            JXf.this.Bc.get();
                        }
                        if (((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).qQ != null) {
                            ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).qQ.ed();
                        }
                    }
                });
                if (JXf.this.OB) {
                    return;
                }
                JXf jXf = JXf.this;
                jXf.ZAy(jXf.RW);
            }

            @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.InterfaceC0044ZAy
            public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy, long j) {
                if (!((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).nZD.get()) {
                    JXf.this.Ztl();
                }
                ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).zJF = false;
                ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).JXf.removeCallbacks(JXf.this.qld);
                ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).JXf.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.QgL.ed.JXf.1.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).qQ != null) {
                            ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).qQ.ed();
                        }
                        if (!((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).GEA || JXf.this.XC == null || JXf.this.XC.get() == null) {
                            return;
                        }
                        ((ZAy) JXf.this.XC.get()).HFI();
                    }
                });
                JXf.this.SEt();
                com.bytedance.sdk.openadsdk.ycf.ed.ys.ZAy(((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).CjQ, 0);
                if (((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).lU != null) {
                    ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).lU.JXf();
                }
                JXf jXf = JXf.this;
                jXf.ZAy(jXf.RW);
            }

            @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.InterfaceC0044ZAy
            public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy, final com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ZAy zAy2) {
                com.bytedance.sdk.openadsdk.core.par.pc pcVarZAy;
                if (hjQ.HFI(((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).CjQ)) {
                    com.bytedance.sdk.openadsdk.uLe.JXf.JXf(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.core.QgL.ed.JXf.1.5
                        @Override // com.bytedance.sdk.openadsdk.uLe.pc
                        public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                            com.bytedance.sdk.openadsdk.uLe.ed.ZAy zAy3 = new com.bytedance.sdk.openadsdk.uLe.ed.ZAy();
                            try {
                                zAy3.ed("video_player");
                                zAy3.pc(pOH.ZAy(((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).CjQ));
                                zAy3.ZAy(BuildConfig.VERSION_NAME);
                            } catch (Throwable unused) {
                            }
                            return zAy3;
                        }
                    });
                }
                String unused = ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).ZAy;
                zAy2.ZAy();
                zAy2.ed();
                zAy2.JXf();
                ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).JXf.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.QgL.ed.JXf.1.6
                    @Override // java.lang.Runnable
                    public void run() {
                        int iZAy = zAy2.ZAy();
                        int iEd = zAy2.ed();
                        if (!JXf.this.uH() || iEd == -1004) {
                            if (JXf.this.pc(iZAy, iEd)) {
                                String unused2 = ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).ZAy;
                                ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).qQ.ZAy(((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).CjQ, (WeakReference<Context>) null, false);
                                JXf.this.ed(true);
                                JXf.this.ys();
                            }
                            if (((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).qQ != null) {
                                ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).qQ.ed();
                            }
                            if (((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).Ztl != null) {
                                ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).Ztl.ed(JXf.this.Dvk, com.bykv.vk.openvk.ZAy.ZAy.ed.pc.ZAy.ZAy(((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).JEb, ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).ms));
                            }
                            if (JXf.this.Bc == null || JXf.this.Bc.get() == null || JXf.this.uH()) {
                                return;
                            }
                            ((JXf.pc) JXf.this.Bc.get()).ZAy(iZAy, iEd);
                        }
                    }
                });
                JXf.this.ZAy(zAy2);
                com.bytedance.sdk.openadsdk.core.model.pc pcVarAM = ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).CjQ.AM();
                if (pcVarAM != null && (pcVarZAy = pcVarAM.ZAy()) != null) {
                    pcVarZAy.ZAy(com.bytedance.sdk.openadsdk.core.par.ZAy.ZAy.GENERAL_LINEAR_AD_ERROR);
                }
                com.bytedance.sdk.openadsdk.ycf.ed.ys.ZAy(((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).CjQ, 6);
                com.bytedance.sdk.openadsdk.ycf.ZAy.JXf.ed(((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).CjQ);
                if (((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).lU != null) {
                    ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).lU.ZAy(14);
                }
            }

            @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.InterfaceC0044ZAy
            public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy, boolean z11) {
                ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).JXf.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.QgL.ed.JXf.1.7
                    @Override // java.lang.Runnable
                    public void run() {
                        if (((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).qQ != null) {
                            ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).qQ.ed();
                        }
                    }
                });
            }

            @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.InterfaceC0044ZAy
            public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy, int i7, int i9) {
                JEb.ZAy().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.QgL.ed.JXf.1.8
                    @Override // java.lang.Runnable
                    public void run() {
                        JXf.this.Bc();
                    }
                });
            }

            @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.InterfaceC0044ZAy
            public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy, int i7, int i9, int i10) {
                ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).zJF = true;
                ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).JXf.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.QgL.ed.JXf.1.9
                    @Override // java.lang.Runnable
                    public void run() {
                        if (((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).qQ != null) {
                            ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).qQ.uLe();
                            ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).JXf.postDelayed(JXf.this.qld, 8000L);
                        }
                    }
                });
                com.bytedance.sdk.openadsdk.ycf.ed.ys.ZAy(((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).CjQ, 2);
                if (((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).lU != null) {
                    ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).lU.ZAy(4);
                }
            }

            @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.InterfaceC0044ZAy
            public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy, int i7) {
                ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).zJF = false;
                ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).JXf.removeCallbacks(JXf.this.qld);
                ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).JXf.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.QgL.ed.JXf.1.10
                    @Override // java.lang.Runnable
                    public void run() {
                        ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).qQ.ed();
                    }
                });
                com.bytedance.sdk.openadsdk.ycf.ed.ys.ZAy(((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).CjQ, 0);
                if (((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).lU != null) {
                    ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).lU.ZAy(5);
                }
            }

            @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.InterfaceC0044ZAy
            public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy, final long j, final long j9) {
                if (Math.abs(j - ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).JEb) < 50) {
                    return;
                }
                if (!((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).nZD.get()) {
                    JXf.this.Ztl();
                }
                JXf jXf = JXf.this;
                jXf.ZAy(jXf.RW);
                ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).JXf.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.QgL.ed.JXf.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        JXf.this.ZAy(j, j9);
                        JXf.this.ed(j, j9);
                    }
                });
            }
        };
        this.iXK = 0;
        this.qld = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.QgL.ed.JXf.4
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).qQ != null) {
                    ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).qQ.ZAy(((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).CjQ, (WeakReference<Context>) null, false);
                    ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).qQ.ed();
                    JXf.this.ed(true);
                    String unused = ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).ZAy;
                }
            }
        };
        this.bkN = new Vgq.ZAy() { // from class: com.bytedance.sdk.openadsdk.core.QgL.ed.JXf.6
            @Override // com.bytedance.sdk.component.utils.Vgq.ZAy
            public void ZAy(Context context2, Intent intent, boolean z11, final int i7) {
                Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.QgL.ed.JXf.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        JXf.this.HFI(i7);
                    }
                });
            }
        };
        this.gon = false;
        this.Zei = YF.JXf(context);
        ZAy(z3);
        this.pOH = str;
        try {
            this.Zv = viewGroup.getWidth();
            this.yZ = viewGroup.getHeight();
        } catch (Throwable unused) {
        }
        ZAy(context);
        this.OB = true;
        this.DZJ = z7;
        this.NK = z10;
        if (qQVar != null) {
            this.RW = qQVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean pc(int i7, int i9) {
        boolean z3 = i7 == -1010 || i7 == -1007 || i7 == -1004 || i7 == -110 || i7 == 100 || i7 == 200;
        if (i9 == 1 || i9 == 700 || i9 == 800) {
            return true;
        }
        return z3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Bc() {
        com.bytedance.sdk.openadsdk.core.QgL.pc.JXf jXf;
        int i7;
        int i9;
        try {
            if (XC() != null && (jXf = this.HFI) != null && this.Vgq != null) {
                int iPc = jXf.pc();
                int iYs = this.HFI.ys();
                final int width = this.Vgq.getWidth();
                final int height = this.Vgq.getHeight();
                if (width > 0 && height > 0 && iYs > 0 && iPc > 0) {
                    if (iPc == iYs) {
                        i9 = width > height ? height : width;
                        i7 = i9;
                    } else if (iPc > iYs) {
                        i9 = (int) ((((double) width) * 1.0d) / ((double) ((iPc * 1.0f) / iYs)));
                        i7 = width;
                    } else {
                        i7 = (int) ((((double) height) * 1.0d) / ((double) ((iYs * 1.0f) / iPc)));
                        i9 = height;
                    }
                    if (i9 <= height && i9 > 0) {
                        height = i9;
                    }
                    if (i7 <= width && i7 > 0) {
                        width = i7;
                    }
                    this.JXf.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.QgL.ed.JXf.5
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(width, height);
                                layoutParams.addRule(13);
                                if (JXf.this.XC() instanceof TextureView) {
                                    ((TextureView) JXf.this.XC()).setLayoutParams(layoutParams);
                                    String unused = ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).ZAy;
                                } else if (JXf.this.XC() instanceof SurfaceView) {
                                    ((SurfaceView) JXf.this.XC()).setLayoutParams(layoutParams);
                                    String unused2 = ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).ZAy;
                                }
                            } catch (Throwable unused3) {
                                String unused4 = ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).ZAy;
                            }
                        }
                    });
                    return;
                }
                return;
            }
            Objects.toString(this.par);
            Objects.toString(XC());
        } catch (Throwable th) {
            th.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NK() {
        this.iXK++;
        ys ysVar = this.qQ;
        if (ysVar == null) {
            return;
        }
        ysVar.ed();
        JXf.ZAy zAy = this.Ztl;
        if (zAy != null) {
            zAy.ZAy(this.Dvk, com.bykv.vk.openvk.ZAy.ZAy.ed.pc.ZAy.ZAy(this.JEb, this.ms));
        }
        this.Dvk = System.currentTimeMillis() - this.SEt;
        if (this.bE) {
            this.qQ.ZAy(this.CjQ, (WeakReference<Context>) null, true);
        }
        if (!this.lw) {
            this.lw = true;
            long j = this.ms;
            ed(j, j);
            long j9 = this.ms;
            this.JEb = j9;
            this.cMH = j9;
            ed(this.RW);
        }
        if (!this.GEA && this.blP) {
            ys(this.qQ, null);
        }
        this.bzE = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.bykv.vk.openvk.ZAy.ZAy.ZAy.HFI.ed XC() {
        ys ysVar;
        if (this.par.getResources().getConfiguration().orientation != 1 || (ysVar = this.qQ) == null) {
            return null;
        }
        return ysVar.TH();
    }

    private void bE() {
        com.bytedance.sdk.openadsdk.core.QgL.pc.JXf jXf = this.HFI;
        if (jXf != null) {
            if (!jXf.qQ()) {
                this.HFI.ZAy(false, this.JEb, this.NJ);
            } else if (this.TH) {
                VN();
            } else {
                ed(this.uBq);
            }
        }
        if (this.VN.get()) {
            lU();
        }
    }

    public int DZJ() {
        return this.Dh;
    }

    public void Dvk() {
        if (this.gon && this.hjQ) {
            this.gon = false;
            Vgq.ZAy(this.bkN);
        }
    }

    public void HFI(boolean z3) {
        this.bE = z3;
    }

    public void NJ() {
        if (this.gon || !this.hjQ) {
            return;
        }
        Context applicationContext = uLe.ZAy().getApplicationContext();
        this.gon = true;
        Vgq.ZAy(this.bkN, applicationContext);
    }

    public void OB() {
        com.bytedance.sdk.openadsdk.core.par.HFI hfi = this.lU;
        if (hfi != null) {
            hfi.ZAy(13);
        }
    }

    public void pOH() {
        if (this.HFI != null) {
            ed(false);
            gp();
            this.VN.set(false);
            this.lw = false;
            ZAy(this.RW);
            this.HFI.JEb();
        }
    }

    public void qQ(boolean z3) {
        ys ysVar = this.qQ;
        if (ysVar != null) {
            ysVar.ZAy();
        }
        ys ysVar2 = this.qQ;
        if (ysVar2 != null && z3) {
            ysVar2.YF();
        }
        bE();
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public void ys() {
        com.bytedance.sdk.openadsdk.core.QgL.pc.JXf jXf = this.HFI;
        if (jXf != null) {
            jXf.QgL();
            this.HFI = null;
        }
        if (this.bE) {
            if ("embeded_ad".equals(this.pOH)) {
                this.qQ.VN();
            } else {
                this.qQ.ZAy(this.CjQ, (WeakReference<Context>) null, true);
            }
            this.JXf.removeCallbacksAndMessages(null);
            this.QgL.clear();
            if (this.GEA) {
                Dvk();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void HFI(int i7) {
        ys(i7);
        if (i7 == 4) {
            this.uLe = false;
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public void pc() {
        ZAy(true, 3);
    }

    private void JXf(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf) {
        jXf.pc(0);
        this.HFI.ZAy(jXf);
        this.SEt = System.currentTimeMillis();
        this.qQ.JXf(8);
        this.qQ.JXf(0);
        ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.QgL.ed.JXf.3
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).HFI == null) {
                    return;
                }
                JXf.this.SEt = System.currentTimeMillis();
                ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).qQ.pc(0);
                ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).HFI.ZAy(true, ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).JEb, ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) JXf.this).NJ);
            }
        });
        if (this.GEA) {
            NJ();
        }
    }

    public void pc(int i7) {
        this.Dh = i7;
    }

    public void ed(int i7, int i9) {
        ZAy(i7, i9);
        ys ysVar = this.qQ;
        if (ysVar == null || i7 <= 0 || i9 <= 0) {
            return;
        }
        ysVar.JXf(i7, i9);
        this.qQ.ZAy(i7, i9);
        Bc();
    }

    public void ZAy(final HFI.ZAy zAy) {
        ys ysVar;
        if (!this.GEA || (ysVar = this.qQ) == null) {
            return;
        }
        ysVar.ZAy(new HFI.ZAy() { // from class: com.bytedance.sdk.openadsdk.core.QgL.ed.JXf.2
            @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.HFI.ZAy
            public void ZAy(View view, int i7) {
                HFI.ZAy zAy2 = zAy;
                if (zAy2 != null) {
                    zAy2.ZAy(view, i7);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed(long j, long j9) {
        com.bytedance.sdk.openadsdk.core.par.pc pcVarZAy;
        this.CjQ.JXf(j);
        this.JEb = j;
        this.ms = j9;
        this.qQ.ZAy(j, j9);
        this.qQ.ZAy(com.bykv.vk.openvk.ZAy.ZAy.ed.pc.ZAy.ZAy(j, j9));
        try {
            JXf.ZAy zAy = this.Ztl;
            if (zAy != null) {
                zAy.ZAy(j, j9);
            }
        } catch (Throwable th) {
            VN.ZAy(this.ZAy, "onProgressUpdate error: ", th);
        }
        com.bytedance.sdk.openadsdk.core.model.pc pcVarAM = this.CjQ.AM();
        if (pcVarAM == null || (pcVarZAy = pcVarAM.ZAy()) == null) {
            return;
        }
        pcVarZAy.ZAy(j, j9, this.lU);
    }

    public void ZAy(PAGNativeAd pAGNativeAd) {
        ys ysVar;
        if (!this.GEA || (ysVar = this.qQ) == null) {
            return;
        }
        ysVar.ZAy(pAGNativeAd);
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public void JXf() {
        ys ysVar = this.qQ;
        if (ysVar != null) {
            ysVar.ZAy();
        }
        ys ysVar2 = this.qQ;
        if (ysVar2 != null) {
            ysVar2.YF();
        }
        bE();
    }

    private void ys(int i7) {
        if (this.Zei == i7) {
            return;
        }
        this.Zei = i7;
        if (i7 != 4 && i7 != 0) {
            this.YF = false;
        }
        if (!this.YF && !TH() && this.DZJ) {
            JXf(2, i7);
        }
        WeakReference<ZAy> weakReference = this.XC;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.XC.get().ZAy(this.Zei);
    }

    public void ZAy(int i7, int i9) {
        if (i7 == 0 || i9 == 0) {
            return;
        }
        this.Zv = i7;
        this.yZ = i9;
    }

    public void ZAy(ed edVar) {
        this.uk = edVar;
    }

    private void ZAy(Context context) {
        ViewGroup th;
        if (this.GEA) {
            th = new bzE(context);
        } else {
            th = new TH(context);
        }
        ViewGroup viewGroup = th;
        if (this.GEA) {
            this.qQ = new ys(context, viewGroup, true, 17, this.CjQ, this, lw());
        } else {
            this.qQ = new pc(context, viewGroup, true, 17, this.CjQ, this, false);
        }
        this.qQ.ZAy(this);
    }

    private boolean JXf(int i7, int i9) {
        if (i9 == 0) {
            ed();
            this.uLe = true;
            ys ysVar = this.qQ;
            if (ysVar != null) {
                ysVar.ZAy(this.CjQ, (WeakReference<Context>) null, false);
            }
        }
        if (i9 != 4 && i9 != 0) {
            ys ysVar2 = this.qQ;
            if (ysVar2 != null) {
                ysVar2.ZAy();
            }
            ed();
            this.uLe = true;
            this.YF = false;
            ys ysVar3 = this.qQ;
            if (ysVar3 != null) {
                return ysVar3.ZAy(i7, this.CjQ.JA(), this.NK);
            }
        } else if (i9 == 4) {
            this.uLe = false;
            ys ysVar4 = this.qQ;
            if (ysVar4 != null) {
                ysVar4.GEA();
            }
        }
        return true;
    }

    public com.bytedance.sdk.openadsdk.core.par.HFI ZAy(View view, List<Pair<View, FriendlyObstructionPurpose>> list) {
        if (!this.CjQ.jE()) {
            return null;
        }
        if (this.lU == null) {
            this.lU = com.bytedance.sdk.openadsdk.core.par.HFI.ZAy();
        }
        this.lU.ZAy(view, this.CjQ);
        if (list != null && list.size() > 0) {
            for (Pair<View, FriendlyObstructionPurpose> pair : list) {
                if (pair != null) {
                    Object obj = pair.second;
                    this.lU.ZAy((View) pair.first, obj == null ? FriendlyObstructionPurpose.OTHER : (FriendlyObstructionPurpose) obj);
                }
            }
        }
        return this.lU;
    }

    public void JXf(int i7) {
        ys(i7);
        if (i7 == 4) {
            this.uLe = false;
            JXf();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy
    public void ZAy(JXf.pc pcVar) {
        this.Bc = new WeakReference<>(pcVar);
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public void ZAy() {
        com.bytedance.sdk.openadsdk.core.QgL.pc.JXf jXf = this.HFI;
        if (jXf != null) {
            jXf.JEb();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy, com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public boolean ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf) {
        super.ZAy(jXf);
        if (this.HFI != null) {
            ApmHelper.reportCustomError("", "twice playVideoUrl", new IllegalStateException());
            return true;
        }
        if (TextUtils.isEmpty(jXf.NJ())) {
            return false;
        }
        ed(false);
        jXf.NJ();
        jXf.ed(com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("player_force_raw_url", 0) == 1);
        int i7 = this.Dh + 1;
        this.Dh = i7;
        jXf.ys = i7;
        ed(jXf);
        gp();
        com.bytedance.sdk.openadsdk.core.par.HFI hfi = this.lU;
        if (hfi != null) {
            hfi.ZAy(false, 0.0f);
        }
        if (!ycf.ed(this.pOH) || this.JEb <= 0) {
            this.JEb = jXf.cMH();
        }
        if (ycf.ed(this.pOH) && this.JEb == this.ms) {
            this.JEb = 0L;
        }
        if (jXf.cMH() <= 0) {
            this.lw = false;
            this.VN.set(false);
        } else {
            long jCMH = jXf.cMH();
            this.JEb = jCMH;
            this.cMH = Math.max(this.cMH, jCMH);
        }
        ys ysVar = this.qQ;
        if (ysVar != null) {
            ysVar.ZAy();
            if (this.iXK == 0) {
                this.qQ.qQ();
            }
            this.qQ.JXf(jXf.CjQ(), jXf.JEb());
            this.qQ.JXf(this.Vgq);
            this.qQ.ZAy(jXf.CjQ(), jXf.JEb());
        }
        if (this.HFI == null) {
            com.bytedance.sdk.openadsdk.core.QgL.pc.JXf jXf2 = new com.bytedance.sdk.openadsdk.core.QgL.pc.JXf();
            this.HFI = jXf2;
            jXf2.ZAy(this.Al);
        }
        YF();
        this.Dvk = 0L;
        try {
            JXf(jXf);
            return true;
        } catch (Exception e2) {
            ZAy(new com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ZAy(-10, 0, e2.getMessage()));
            VN.JXf(this.ZAy, "[video] invoke NativeVideoController#playVideo cause exception :".concat(String.valueOf(e2)));
            return false;
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public void ZAy(boolean z3, int i7) {
        if (!this.lw && this.VN.get()) {
            if (z3) {
                ZAy(i7, false);
                this.lw = false;
            } else {
                RMZ();
            }
        }
        ys();
        com.bytedance.sdk.openadsdk.core.par.HFI hfi = this.lU;
        if (hfi != null) {
            hfi.pc();
        }
    }

    public final void ZAy(int i7, boolean z3) {
        if (z3 || this.gp) {
            if (z3) {
                this.gp = false;
            }
            if (this.lw || !this.VN.get()) {
                return;
            }
            GEA.ZAy zAy = new GEA.ZAy();
            zAy.ed(HFI());
            zAy.pc(JEb());
            zAy.JXf(qQ());
            zAy.JXf(i7);
            zAy.pc(CjQ());
            com.bytedance.sdk.openadsdk.pc.ys.ZAy.ZAy.ZAy(this.qQ, zAy, this.RW);
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ZAy
    public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ed edVar, View view) {
        com.bytedance.sdk.openadsdk.core.QgL.pc.JXf jXf = this.HFI;
        if (jXf == null) {
            return;
        }
        if (jXf.HFI()) {
            ed();
            this.qQ.ed(true, false);
            this.qQ.HFI();
            return;
        }
        if (!this.HFI.qQ()) {
            ys ysVar = this.qQ;
            if (ysVar != null) {
                ysVar.JXf(this.Vgq);
            }
            ys(this.JEb);
            ys ysVar2 = this.qQ;
            if (ysVar2 != null) {
                ysVar2.ed(false, false);
                return;
            }
            return;
        }
        qQ(false);
        ys ysVar3 = this.qQ;
        if (ysVar3 != null) {
            ysVar3.ed(false, false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy
    public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ed edVar, View view, boolean z3) {
        JXf(!this.blP);
        if (this.par instanceof Activity) {
            ys ysVar = this.qQ;
            if (ysVar != null) {
                ysVar.ed(this.Vgq);
                this.qQ.JXf(false);
            }
            ZAy(1);
            WeakReference<JXf.ed> weakReference = this.uH;
            JXf.ed edVar2 = weakReference != null ? weakReference.get() : null;
            if (edVar2 != null) {
                edVar2.ZAy(this.blP);
            }
        }
    }

    public void ZAy(ZAy zAy) {
        this.XC = new WeakReference<>(zAy);
    }
}
