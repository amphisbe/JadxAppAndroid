package com.bytedance.sdk.openadsdk.core.QgL.pc;

import android.content.Context;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf;
import com.bytedance.sdk.component.utils.JEb;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.bzE.bzE;
import com.bytedance.sdk.openadsdk.core.QgL.pc.JXf;
import com.bytedance.sdk.openadsdk.core.model.VN;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.par.HFI;
import com.bytedance.sdk.openadsdk.core.par.pc;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.pc.qQ;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.NJ;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.bytedance.sdk.openadsdk.ycf.ed.ys;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class ZAy extends com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy {
    private final int Bc;
    private long DZJ;
    protected boolean Dvk;
    private long NK;
    final JXf.ed OB;
    protected long SEt;
    private final AtomicBoolean XC;
    private final Runnable Zv;
    private boolean bE;
    private final qQ pOH;
    private InterfaceC0117ZAy yZ;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy$1, reason: invalid class name */
    public class AnonymousClass1 implements JXf.ed {
        private boolean ed = true;

        public AnonymousClass1() {
        }

        @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.InterfaceC0044ZAy
        public void JXf(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy) {
            String unused = ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).ZAy;
        }

        @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.InterfaceC0044ZAy
        public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy) {
            pc pcVarZAy;
            if (ZAy.this.XC.compareAndSet(false, true)) {
                String unused = ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).ZAy;
                ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).JXf.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).lU != null) {
                            try {
                                ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).lU.ZAy(9);
                            } catch (Exception unused2) {
                            }
                        }
                        ZAy.this.Zv();
                    }
                });
                com.bytedance.sdk.openadsdk.core.model.pc pcVarAM = ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).CjQ.AM();
                if (pcVarAM != null && (pcVarZAy = pcVarAM.ZAy()) != null) {
                    long jHFI = ZAy.this.HFI();
                    pcVarZAy.pc(jHFI);
                    pcVarZAy.ys(jHFI);
                }
                ys.ZAy(((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).CjQ, 5);
                com.bytedance.sdk.openadsdk.ycf.ZAy.JXf.ZAy(((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).CjQ, 5);
                if (ZAy.this.yZ != null) {
                    ZAy.this.yZ.ZAy(3);
                }
            }
        }

        @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.InterfaceC0044ZAy
        public void ed(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy, int i7) {
        }

        @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.InterfaceC0044ZAy
        public void pc(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy) {
            pc pcVarZAy;
            com.bytedance.sdk.openadsdk.core.model.pc pcVarAM = ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).CjQ.AM();
            if (pcVarAM != null && (pcVarZAy = pcVarAM.ZAy()) != null) {
                pcVarZAy.ed(((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).JEb);
            }
            ys.ZAy(((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).CjQ, 3);
            if (((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).lU != null) {
                ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).lU.ZAy(0);
            }
            if (ZAy.this.yZ != null) {
                ZAy.this.yZ.ZAy(2);
            }
        }

        @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.InterfaceC0044ZAy
        public void ys(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy) {
            ys.ZAy(((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).CjQ, 0);
            if (((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).lU != null) {
                ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).lU.ZAy(1);
            }
            if (ZAy.this.yZ != null) {
                ZAy.this.yZ.ZAy(1);
            }
        }

        @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.InterfaceC0044ZAy
        public void ed(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy) {
            String unused = ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).ZAy;
            ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).JXf.removeCallbacks(ZAy.this.Zv);
            ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).JXf.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy.1.4
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).qQ != null) {
                        ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).qQ.ed();
                    }
                }
            });
        }

        @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.InterfaceC0044ZAy
        public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy, long j) {
            String unused = ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).ZAy;
            if (!((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).VN.get()) {
                ZAy.this.Ztl();
            }
            ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).zJF = false;
            ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).JXf.removeCallbacks(ZAy.this.Zv);
            ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).JXf.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy.1.3
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).qQ != null) {
                        ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).qQ.ed();
                    }
                }
            });
            if (!((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).VN.get()) {
                ZAy zAy2 = ZAy.this;
                zAy2.SEt = j;
                zAy2.ZAy(zAy2.pOH);
                ZAy.this.SEt();
            }
            if (((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).lU != null) {
                ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).lU.JXf();
            }
            ys.ZAy(((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).CjQ, 0);
            if (ZAy.this.yZ != null) {
                ZAy.this.yZ.ZAy(1);
            }
        }

        @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.InterfaceC0044ZAy
        public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy, com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ZAy zAy2) {
            pc pcVarZAy;
            String unused = ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).ZAy;
            zAy2.ZAy();
            zAy2.ed();
            zAy2.JXf();
            if (hjQ.HFI(((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).CjQ)) {
                com.bytedance.sdk.openadsdk.uLe.JXf.JXf(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy.1.5
                    @Override // com.bytedance.sdk.openadsdk.uLe.pc
                    public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                        com.bytedance.sdk.openadsdk.uLe.ed.ZAy zAy3 = new com.bytedance.sdk.openadsdk.uLe.ed.ZAy();
                        try {
                            zAy3.ed("video_player");
                            zAy3.pc(pOH.ZAy(((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).CjQ));
                            zAy3.ZAy(BuildConfig.VERSION_NAME);
                        } catch (Throwable unused2) {
                        }
                        return zAy3;
                    }
                });
            }
            ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).JXf.removeCallbacks(ZAy.this.Zv);
            ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).JXf.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy.1.6
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).qQ != null) {
                        ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).qQ.ed();
                    }
                    if (((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).Ztl != null) {
                        ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).Ztl.ed(ZAy.this.NK, com.bykv.vk.openvk.ZAy.ZAy.ed.pc.ZAy.ZAy(((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).JEb, ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).ms));
                    }
                }
            });
            ZAy.this.ZAy(zAy2);
            ys.ZAy(((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).CjQ, 6);
            com.bytedance.sdk.openadsdk.ycf.ZAy.JXf.ed(((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).CjQ);
            if (((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).lU != null) {
                ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).lU.ZAy(14);
            }
            if (ZAy.this.yZ != null) {
                ZAy.this.yZ.ZAy(4);
            }
            com.bytedance.sdk.openadsdk.core.model.pc pcVarAM = ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).CjQ.AM();
            if (pcVarAM == null || (pcVarZAy = pcVarAM.ZAy()) == null) {
                return;
            }
            pcVarZAy.ZAy(com.bytedance.sdk.openadsdk.core.par.ZAy.ZAy.GENERAL_LINEAR_AD_ERROR);
        }

        @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.InterfaceC0044ZAy
        public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy, boolean z3) {
            String unused = ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).ZAy;
            ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).JXf.removeCallbacks(ZAy.this.Zv);
            ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).JXf.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy.1.7
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).qQ != null) {
                        ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).qQ.ed();
                    }
                }
            });
        }

        @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.InterfaceC0044ZAy
        public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy, int i7, int i9) {
            String unused = ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).ZAy;
            JEb.ZAy().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy.1.8
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).HFI == null) {
                        return;
                    }
                    try {
                        final float fPc = ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).HFI.pc();
                        final float fYs = ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).HFI.ys();
                        if (fPc == 0.0f || fYs == 0.0f) {
                            return;
                        }
                        ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).JXf.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy.1.8.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (!ZAy.this.yZ()) {
                                    ZAy.this.ZAy(fPc, fYs);
                                    return;
                                }
                                if (VN.ed(((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).CjQ) || ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).ycf.HFI == 4) {
                                    ZAy.this.ZAy(true, fPc, fYs);
                                    return;
                                }
                                if (VN.JXf(((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).CjQ)) {
                                    ZAy.this.ZAy(true, fPc, fYs);
                                    return;
                                }
                                if (((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).CjQ.Gse() == 3) {
                                    ZAy.this.ZAy(true, fPc, fYs);
                                } else if (((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).CjQ.Gse() == 0) {
                                    ZAy.this.JXf(fPc, fYs);
                                } else {
                                    ZAy.this.ed(fPc, fYs);
                                }
                            }
                        });
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.VN.JXf(((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).ZAy, th.getMessage());
                    }
                }
            });
        }

        @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.InterfaceC0044ZAy
        public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy, int i7, int i9, int i10) {
            String unused = ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).ZAy;
            ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).zJF = true;
            ZAy.this.XC();
            ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).JXf.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy.1.9
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).qQ != null) {
                        ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).qQ.uLe();
                    }
                }
            });
            ys.ZAy(((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).CjQ, 3);
            if (((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).lU != null) {
                ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).lU.ZAy(4);
            }
        }

        @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.InterfaceC0044ZAy
        public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy, int i7) {
            String unused = ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).ZAy;
            ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).zJF = false;
            ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).JXf.removeCallbacks(ZAy.this.Zv);
            ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).JXf.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy.1.10
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).qQ != null) {
                        ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).qQ.ed();
                    }
                }
            });
            ys.ZAy(((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).CjQ, 0);
            if (((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).lU != null) {
                ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).lU.ZAy(5);
            }
        }

        @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.InterfaceC0044ZAy
        public void ZAy(final com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy, long j, long j9) {
            pc pcVarZAy;
            if (Math.abs(j - ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).JEb) < 50) {
                return;
            }
            if (!((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).VN.get()) {
                ZAy.this.Ztl();
            }
            ZAy zAy2 = ZAy.this;
            zAy2.ZAy(zAy2.pOH);
            ZAy.this.ZAy(j, j9);
            ZAy.this.ed(j, j9);
            com.bytedance.sdk.openadsdk.core.model.pc pcVarAM = ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).CjQ.AM();
            if (pcVarAM != null && (pcVarZAy = pcVarAM.ZAy()) != null) {
                pcVarZAy.ZAy(j, j9, ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).lU);
            }
            if (!this.ed || j9 - j >= 500) {
                return;
            }
            this.ed = false;
            ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).JXf.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy.1.2
                @Override // java.lang.Runnable
                public void run() {
                    AnonymousClass1.this.ZAy(zAy);
                }
            }, 1000L);
        }

        @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.JXf.ed
        public void ZAy(int i7, int i9) {
            ZAy.this.bE();
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy$ZAy, reason: collision with other inner class name */
    public interface InterfaceC0117ZAy {
        void ZAy(int i7);
    }

    public ZAy(Context context, ViewGroup viewGroup, hjQ hjq, qQ qQVar) {
        super(context, hjq, viewGroup);
        this.DZJ = 0L;
        this.NK = 0L;
        this.bE = false;
        this.SEt = 0L;
        this.Dvk = false;
        this.XC = new AtomicBoolean(false);
        this.OB = new AnonymousClass1();
        this.Zv = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy.4
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).Ztl != null) {
                    ZAy.this.NJ();
                    ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).Ztl.ZAy();
                }
            }
        };
        this.pOH = qQVar;
        this.Bc = hjq.mwh();
        if (hjq.jE() && this.Vgq != null) {
            if (this.lU == null) {
                this.lU = HFI.ZAy();
            }
            this.lU.ZAy(this.Vgq, hjq);
        }
        com.bytedance.sdk.openadsdk.core.QgL.ed.ys ysVar = new com.bytedance.sdk.openadsdk.core.QgL.ed.ys(context.getApplicationContext(), new bzE(context), true, 17, this.CjQ, this);
        this.qQ = ysVar;
        ysVar.ZAy(this);
    }

    public void NJ() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy
    public boolean zJF() {
        return true;
    }

    private void Bc() {
        this.HFI.JXf(ms());
        this.HFI.ZAy(this.ycf);
        this.DZJ = System.currentTimeMillis();
        this.qQ.JXf(8);
        this.qQ.JXf(0);
        ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy.3
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).HFI == null) {
                    return;
                }
                ZAy.this.DZJ = System.currentTimeMillis();
                ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).qQ.pc(0);
                ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).HFI.ZAy(true, ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).JEb, ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).NJ);
            }
        });
    }

    private boolean RW() {
        return pOH() == null || this.HFI == null || (!com.bytedance.sdk.openadsdk.core.cMH.pc.ZAy(this.CjQ.ju()) ? this.CjQ.Tw() != null : this.CjQ.DE() != null) || this.CjQ.TGa() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void XC() {
        int i7 = this.ycf.HFI;
        int iOB = (i7 == 2 || i7 == 1) ? uLe.pc().OB() * 1000 : i7 == 4 ? uLe.pc().CjQ(String.valueOf(this.Bc)) : 5000;
        this.JXf.removeCallbacks(this.Zv);
        this.JXf.postDelayed(this.Zv, iOB);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Zv() {
        if (this.qQ == null) {
            return;
        }
        this.JXf.removeCallbacks(this.Zv);
        this.qQ.ed();
        this.NK = System.currentTimeMillis() - this.DZJ;
        if (!this.bE) {
            this.bE = true;
            long j = this.ms;
            ed(j, j);
            long j9 = this.ms;
            this.JEb = j9;
            this.cMH = j9;
            ed(this.pOH);
        }
        JXf.ZAy zAy = this.Ztl;
        if (zAy != null) {
            zAy.ZAy(this.NK, com.bykv.vk.openvk.ZAy.ZAy.ed.pc.ZAy.ZAy(this.JEb, this.ms));
        }
        this.bzE = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bE() {
        ed(this.pOH);
        this.ycf.ys = this.HFI.VN();
        if (hjQ.HFI(this.CjQ)) {
            com.bytedance.sdk.openadsdk.uLe.JXf.ZAy(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy.2
                @Override // com.bytedance.sdk.openadsdk.uLe.pc
                public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                    com.bytedance.sdk.openadsdk.uLe.ed.ZAy zAy = new com.bytedance.sdk.openadsdk.uLe.ed.ZAy();
                    try {
                        zAy.ed("video_player");
                        zAy.pc(pOH.ZAy(((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).CjQ));
                        zAy.ZAy(BuildConfig.VERSION_NAME);
                    } catch (Throwable unused) {
                    }
                    return zAy;
                }
            });
        }
        gp();
        this.VN.set(false);
        this.XC.set(false);
        ZAy(this.pOH);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean yZ() {
        return this.CjQ.zy() == 100.0f;
    }

    public void DZJ() {
        HFI hfi = this.lU;
        if (hfi != null) {
            hfi.ZAy(2);
        }
    }

    public void Dvk() {
        this.OB.ZAy((com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy) null, 0, 0);
    }

    public void NK() {
        HFI hfi = this.lU;
        if (hfi != null) {
            hfi.ZAy(13);
        }
    }

    public void OB() {
        pc pcVarZAy;
        if (this.bE || !this.VN.get()) {
            return;
        }
        lU();
        com.bytedance.sdk.openadsdk.core.model.pc pcVarAM = this.CjQ.AM();
        if (pcVarAM == null || (pcVarZAy = pcVarAM.ZAy()) == null) {
            return;
        }
        pcVarZAy.JXf(HFI());
    }

    public com.bykv.vk.openvk.ZAy.ZAy.ZAy.HFI.ed pOH() {
        com.bytedance.sdk.openadsdk.core.QgL.ed.ys ysVar = this.qQ;
        if (ysVar != null) {
            return ysVar.TH();
        }
        return null;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public void pc() {
        JXf jXf = this.HFI;
        if (jXf == null) {
            return;
        }
        jXf.QgL();
        this.HFI = null;
        com.bytedance.sdk.openadsdk.core.QgL.ed.ys ysVar = this.qQ;
        if (ysVar != null) {
            ysVar.JEb();
        }
        this.JXf.removeCallbacks(this.Zv);
        this.JXf.removeCallbacksAndMessages(null);
        HFI hfi = this.lU;
        if (hfi != null) {
            hfi.pc();
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public void ys() {
        pc();
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public void JXf() {
        pc pcVarZAy;
        com.bytedance.sdk.openadsdk.core.QgL.ed.ys ysVar = this.qQ;
        if (ysVar != null) {
            ysVar.ZAy();
            this.qQ.GEA();
            this.qQ.YF();
        }
        JXf jXf = this.HFI;
        if (jXf != null) {
            if (jXf.qQ()) {
                if (this.TH) {
                    if (com.bytedance.sdk.openadsdk.core.JEb.lw()) {
                        this.HFI.ed(3);
                        JXf jXf2 = this.HFI;
                        jXf2.ZAy(false, jXf2.uLe(), this.NJ);
                    } else {
                        VN();
                    }
                } else {
                    ed(this.uBq);
                }
            } else {
                this.HFI.ZAy(false, this.JEb, this.NJ);
            }
        }
        if (this.bE || !this.VN.get()) {
            return;
        }
        lU();
        com.bytedance.sdk.openadsdk.core.model.pc pcVarAM = this.CjQ.AM();
        if (pcVarAM == null || (pcVarZAy = pcVarAM.ZAy()) == null) {
            return;
        }
        pcVarZAy.JXf(HFI());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed(float f5, float f10) {
        try {
            Objects.toString(this.CjQ.qzz());
            if (RW()) {
                return;
            }
            int[] iArrEd = DZJ.ed(uLe.ZAy());
            boolean z3 = false;
            boolean z7 = this.CjQ.lAz() == 1;
            float f11 = iArrEd[0];
            float f12 = iArrEd[1];
            if (z7) {
                if (f5 > f10) {
                    ZAy(f11, f12, f5, f10, true);
                    return;
                }
            } else if (f5 < f10) {
                ZAy(f11, f12, f5, f10, false);
                return;
            }
            float f13 = f5 / f10;
            float f14 = f11 / f12;
            if (z7) {
                if (f14 < 0.5625f && f13 == 0.5625f) {
                    f5 = (9.0f * f12) / 16.0f;
                    z3 = true;
                    f10 = f12;
                }
            } else if (f14 > 1.7777778f && f13 == 1.7777778f) {
                f10 = (9.0f * f11) / 16.0f;
                z3 = true;
                f5 = f11;
            }
            if (z3) {
                f11 = f5;
                f12 = f10;
            }
            int i7 = (int) f11;
            int i9 = (int) f12;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i7, i9);
            layoutParams.addRule(13);
            if (pOH() != null) {
                if (pOH() instanceof TextureView) {
                    ((TextureView) pOH()).setLayoutParams(layoutParams);
                } else if (pOH() instanceof SurfaceView) {
                    ((SurfaceView) pOH()).setLayoutParams(layoutParams);
                }
                ViewGroup.LayoutParams layoutParams2 = this.Vgq.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = i9;
                    layoutParams2.width = i7;
                    this.Vgq.setLayoutParams(layoutParams2);
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.ZAy(this.ZAy, "changeSize error", th);
        }
    }

    public void ZAy(boolean z3, float f5, float f10) {
        try {
            Objects.toString(this.CjQ.qzz());
            if (!RW() || z3) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) f5, (int) f10);
                layoutParams.addRule(13);
                if (pOH() != null) {
                    if (pOH() instanceof TextureView) {
                        ((TextureView) pOH()).setLayoutParams(layoutParams);
                    } else if (pOH() instanceof SurfaceView) {
                        ((SurfaceView) pOH()).setLayoutParams(layoutParams);
                    }
                    ViewGroup.LayoutParams layoutParams2 = this.Vgq.getLayoutParams();
                    if (this.Vgq.getHeight() > 0) {
                        float fMin = Math.min(this.Vgq.getWidth() / f5, this.Vgq.getHeight() / f10);
                        if (layoutParams2 != null) {
                            layoutParams.width = (int) (f5 * fMin);
                            layoutParams.height = (int) (f10 * fMin);
                            if (pOH() instanceof TextureView) {
                                ((TextureView) pOH()).setLayoutParams(layoutParams);
                            } else if (pOH() instanceof SurfaceView) {
                                ((SurfaceView) pOH()).setLayoutParams(layoutParams);
                            }
                            if (this.ycf.HFI == 4) {
                                layoutParams2.width = layoutParams.width;
                                layoutParams2.height = layoutParams.height;
                                this.Vgq.setLayoutParams(layoutParams2);
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.ZAy(this.ZAy, "changeSize error", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void JXf(float f5, float f10) {
        try {
            if (pOH() != null && this.HFI != null) {
                boolean z3 = this.CjQ.lAz() == 1;
                int[] iArrEd = DZJ.ed(uLe.ZAy());
                ZAy(iArrEd[0], iArrEd[1], f5, f10, z3);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed(final long j, final long j9) {
        this.CjQ.JXf(j);
        this.JEb = j;
        this.ms = j9;
        final int iZAy = com.bykv.vk.openvk.ZAy.ZAy.ed.pc.ZAy.ZAy(j, j9);
        this.JXf.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy.5
            @Override // java.lang.Runnable
            public void run() {
                ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).qQ.ZAy(j, j9);
                ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).qQ.ZAy(iZAy);
                try {
                    if (((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).Ztl != null) {
                        ((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).Ztl.ZAy(j, j9);
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.VN.ZAy(((com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy) ZAy.this).ZAy, "onProgressUpdate error: ", th);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.ZAy.ZAy, com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public boolean ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf) {
        int iDr;
        View view;
        super.ZAy(jXf);
        if (this.HFI != null) {
            return false;
        }
        jXf.NJ();
        if (TextUtils.isEmpty(jXf.NJ())) {
            return false;
        }
        jXf.ed(com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("player_force_raw_url", 0) == 1);
        ed(jXf);
        jXf.pc(1);
        this.Dvk = !jXf.NJ().startsWith("http");
        if (this.lU != null) {
            if (this.ycf.HFI == 1) {
                iDr = this.CjQ.Tkq();
            } else {
                iDr = this.CjQ.Dr();
            }
            ViewGroup viewGroup = this.Vgq;
            if (viewGroup != null && (view = (View) viewGroup.getParent()) != null) {
                try {
                    View viewFindViewById = view.findViewById(NJ.QgL);
                    View viewFindViewById2 = view.findViewById(NJ.Jk);
                    HFI hfi = this.lU;
                    FriendlyObstructionPurpose friendlyObstructionPurpose = FriendlyObstructionPurpose.OTHER;
                    hfi.ZAy(viewFindViewById2, friendlyObstructionPurpose);
                    this.lU.ZAy(viewFindViewById, friendlyObstructionPurpose);
                } catch (Throwable unused) {
                }
            }
            this.lU.ZAy(iDr > 0, iDr / 1000.0f);
        }
        gp();
        if (jXf.cMH() > 0) {
            long jCMH = jXf.cMH();
            this.JEb = jCMH;
            this.cMH = Math.max(this.cMH, jCMH);
        }
        if (this.JEb == this.ms) {
            this.JEb = 0L;
        }
        com.bytedance.sdk.openadsdk.core.QgL.ed.ys ysVar = this.qQ;
        if (ysVar != null) {
            ysVar.ZAy();
            this.qQ.qQ();
            this.qQ.JXf(jXf.CjQ(), jXf.JEb());
            this.qQ.JXf(this.Vgq);
        }
        JXf jXf2 = new JXf();
        this.HFI = jXf2;
        jXf2.ZAy(this.OB);
        YF();
        this.NK = 0L;
        Bc();
        return true;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public void ZAy(boolean z3, int i7) {
        pc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(float f5, float f10) {
        ViewGroup viewGroup;
        try {
            if (pOH() != null && this.HFI != null && (viewGroup = this.Vgq) != null) {
                float width = viewGroup.getWidth();
                float f11 = f5 / (width * 1.0f);
                float height = this.Vgq.getHeight();
                if (f11 <= f10 / (1.0f * height)) {
                    width = (height / f10) * f5;
                } else {
                    height = (width / f5) * f10;
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) width, (int) height);
                layoutParams.addRule(13);
                if (pOH() instanceof TextureView) {
                    ((TextureView) pOH()).setLayoutParams(layoutParams);
                } else if (pOH() instanceof SurfaceView) {
                    ((SurfaceView) pOH()).setLayoutParams(layoutParams);
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.ZAy(this.ZAy, "changeVideoSizeSupportInteraction error", th);
        }
    }

    private void ZAy(float f5, float f10, float f11, float f12, boolean z3) {
        RelativeLayout.LayoutParams layoutParams;
        if (f11 <= 0.0f || f12 <= 0.0f) {
            try {
                f11 = this.CjQ.JA().JXf();
                f12 = this.CjQ.JA().ed();
            } catch (Throwable unused) {
                return;
            }
        }
        if (f12 > 0.0f && f11 > 0.0f) {
            if (z3) {
                if (f11 < f12) {
                    return;
                }
                layoutParams = new RelativeLayout.LayoutParams((int) f5, (int) ((f12 * f5) / f11));
            } else if (f11 > f12) {
                return;
            } else {
                layoutParams = new RelativeLayout.LayoutParams((int) ((f11 * f10) / f12), (int) f10);
            }
            layoutParams.addRule(13);
            if (pOH() != null) {
                if (pOH() instanceof TextureView) {
                    ((TextureView) pOH()).setLayoutParams(layoutParams);
                } else if (pOH() instanceof SurfaceView) {
                    ((SurfaceView) pOH()).setLayoutParams(layoutParams);
                }
                ViewGroup.LayoutParams layoutParams2 = this.Vgq.getLayoutParams();
                if (!com.bytedance.sdk.component.adexpress.pc.ed.ZAy(uLe.ZAy()) || this.Vgq.getHeight() <= 0 || layoutParams2 == null) {
                    return;
                }
                layoutParams2.width = layoutParams.width;
                layoutParams2.height = layoutParams.height;
                this.Vgq.setLayoutParams(layoutParams2);
            }
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ZAy
    public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ed edVar, View view) {
        JXf jXf = this.HFI;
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
            com.bytedance.sdk.openadsdk.core.QgL.ed.ys ysVar = this.qQ;
            if (ysVar != null) {
                ysVar.JXf(this.Vgq);
            }
            ys(this.JEb);
            com.bytedance.sdk.openadsdk.core.QgL.ed.ys ysVar2 = this.qQ;
            if (ysVar2 != null) {
                ysVar2.ed(false, false);
                return;
            }
            return;
        }
        JXf();
        com.bytedance.sdk.openadsdk.core.QgL.ed.ys ysVar3 = this.qQ;
        if (ysVar3 != null) {
            ysVar3.ed(false, false);
        }
    }

    public void ZAy(InterfaceC0117ZAy interfaceC0117ZAy) {
        this.yZ = interfaceC0117ZAy;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf
    public void ZAy() {
        if (this.HFI != null) {
            bE();
            this.HFI.JEb();
        }
    }
}
