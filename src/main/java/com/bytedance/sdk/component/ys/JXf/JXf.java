package com.bytedance.sdk.component.ys.JXf;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.widget.ImageView;
import com.bytedance.sdk.component.ys.CjQ;
import com.bytedance.sdk.component.ys.JEb;
import com.bytedance.sdk.component.ys.NJ;
import com.bytedance.sdk.component.ys.blP;
import com.bytedance.sdk.component.ys.bzE;
import com.bytedance.sdk.component.ys.cMH;
import com.bytedance.sdk.component.ys.nZD;
import com.bytedance.sdk.component.ys.par;
import com.just.agentweb.DefaultWebClient;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public class JXf implements JEb {
    private int CjQ;
    private boolean GEA;
    private ImageView.ScaleType HFI;
    private int JEb;
    private String JXf;
    private blP NJ;
    private WeakReference<ImageView> QgL;
    private boolean RMZ;
    private volatile boolean TH;
    private boolean VN;
    private int Vgq;
    private Queue<com.bytedance.sdk.component.ys.ys.JEb> YF;
    Future<?> ZAy;
    private boolean Ztl;
    private final Handler blP;
    private boolean bzE;
    private CjQ cMH;
    private String ed;
    private bzE gp;
    private HFI hjQ;
    private ExecutorService lU;
    private int lw;
    private com.bytedance.sdk.component.ys.qQ nZD;
    private int par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private String f18259pc;
    private Bitmap.Config qQ;
    private int uH;
    private int uLe;
    private com.bytedance.sdk.component.ys.JXf.ZAy ycf;
    private NJ ys;
    private com.bytedance.sdk.component.ys.ed zJF;

    public class ZAy implements NJ {
        private NJ ed;

        public ZAy(NJ nj) {
            this.ed = nj;
        }

        @Override // com.bytedance.sdk.component.ys.NJ
        public void ZAy(final par parVar) {
            Bitmap bitmapZAy;
            final ImageView imageView = (ImageView) JXf.this.QgL.get();
            if (imageView != null && JXf.this.par != 3 && ZAy(imageView) && (parVar.ed() instanceof Bitmap)) {
                final Bitmap bitmap = (Bitmap) parVar.ed();
                JXf.this.blP.post(new Runnable() { // from class: com.bytedance.sdk.component.ys.JXf.JXf.ZAy.1
                    @Override // java.lang.Runnable
                    public void run() {
                        imageView.setImageBitmap(bitmap);
                    }
                });
            }
            try {
                if (JXf.this.cMH != null && (parVar.ed() instanceof Bitmap) && (bitmapZAy = JXf.this.cMH.ZAy((Bitmap) parVar.ed())) != null) {
                    parVar.ZAy(bitmapZAy);
                }
            } catch (Throwable unused) {
            }
            if (JXf.this.uLe == 5) {
                JXf.this.blP.postAtFrontOfQueue(new Runnable() { // from class: com.bytedance.sdk.component.ys.JXf.JXf.ZAy.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (ZAy.this.ed != null) {
                            ZAy.this.ed.ZAy(parVar);
                        }
                    }
                });
                return;
            }
            NJ nj = this.ed;
            if (nj != null) {
                nj.ZAy(parVar);
            }
        }

        private boolean ZAy(ImageView imageView) {
            Object tag;
            return (imageView == null || (tag = imageView.getTag(1094453505)) == null || !tag.equals(JXf.this.JXf)) ? false : true;
        }

        @Override // com.bytedance.sdk.component.ys.NJ
        public void ZAy(final int i7, final String str, final Throwable th) {
            if (JXf.this.uLe == 5) {
                JXf.this.blP.post(new Runnable() { // from class: com.bytedance.sdk.component.ys.JXf.JXf.ZAy.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (ZAy.this.ed != null) {
                            ZAy.this.ed.ZAy(i7, str, th);
                        }
                    }
                });
                return;
            }
            NJ nj = this.ed;
            if (nj != null) {
                nj.ZAy(i7, str, th);
            }
        }
    }

    public static class ed implements cMH {
        private int CjQ;
        private com.bytedance.sdk.component.ys.ed GEA;
        private Bitmap.Config HFI;
        private String JXf;
        private HFI NJ;
        private boolean QgL;
        private boolean TH;
        private boolean VN;
        private int YF;
        private NJ ZAy;
        private int blP;
        private String bzE;
        private ImageView ed;
        private bzE hjQ;
        private boolean lw;
        private ExecutorService nZD;
        private blP par;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private String f18261pc;
        private int qQ;
        private CjQ uLe;
        private ImageView.ScaleType ys;
        private int JEb = 1;
        private int cMH = 5;

        public ed(HFI hfi) {
            this.NJ = hfi;
        }

        public cMH JXf(String str) {
            this.f18261pc = str;
            return this;
        }

        @Override // com.bytedance.sdk.component.ys.cMH
        public cMH ZAy(String str) {
            this.JXf = str;
            return this;
        }

        @Override // com.bytedance.sdk.component.ys.cMH
        public cMH ed(int i7) {
            this.CjQ = i7;
            return this;
        }

        @Override // com.bytedance.sdk.component.ys.cMH
        public cMH pc(int i7) {
            this.YF = i7;
            return this;
        }

        @Override // com.bytedance.sdk.component.ys.cMH
        public cMH ys(int i7) {
            this.blP = i7;
            return this;
        }

        @Override // com.bytedance.sdk.component.ys.cMH
        public cMH JXf(int i7) {
            this.JEb = i7;
            return this;
        }

        @Override // com.bytedance.sdk.component.ys.cMH
        public cMH ZAy(ImageView.ScaleType scaleType) {
            this.ys = scaleType;
            return this;
        }

        @Override // com.bytedance.sdk.component.ys.cMH
        public cMH ed(String str) {
            this.bzE = str;
            return this;
        }

        @Override // com.bytedance.sdk.component.ys.cMH
        public cMH ZAy(Bitmap.Config config) {
            this.HFI = config;
            return this;
        }

        @Override // com.bytedance.sdk.component.ys.cMH
        public cMH ZAy(int i7) {
            this.qQ = i7;
            return this;
        }

        @Override // com.bytedance.sdk.component.ys.cMH
        public cMH ZAy(blP blp) {
            this.par = blp;
            return this;
        }

        @Override // com.bytedance.sdk.component.ys.cMH
        public cMH ZAy(boolean z3) {
            this.TH = z3;
            return this;
        }

        @Override // com.bytedance.sdk.component.ys.cMH
        public JEb ZAy(NJ nj, int i7) {
            this.cMH = i7;
            return ZAy(nj);
        }

        @Override // com.bytedance.sdk.component.ys.cMH
        public JEb ZAy(NJ nj) {
            this.ZAy = nj;
            return new JXf(this).hjQ();
        }

        @Override // com.bytedance.sdk.component.ys.cMH
        public JEb ZAy(ImageView imageView) {
            this.ed = imageView;
            return new JXf(this).hjQ();
        }

        @Override // com.bytedance.sdk.component.ys.cMH
        public cMH ZAy(CjQ cjQ) {
            this.uLe = cjQ;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JEb hjQ() {
        try {
        } catch (Exception e2) {
            Log.e("ImageRequest", e2.getMessage());
        }
        if (this.hjQ == null) {
            NJ nj = this.ys;
            if (nj != null) {
                nj.ZAy(1005, "not init !", null);
            }
            return this;
        }
        String strZAy = ZAy();
        if (TextUtils.isEmpty(strZAy)) {
            NJ nj2 = this.ys;
            if (nj2 != null) {
                nj2.ZAy(2000, "url is empty", null);
            }
            return this;
        }
        nZD nzdYs = this.hjQ.ys();
        if (!strZAy.startsWith(DefaultWebClient.HTTP_SCHEME) && !strZAy.startsWith(DefaultWebClient.HTTPS_SCHEME) && nzdYs != null) {
            nzdYs.ZAy(1006, "url is not validate ".concat(strZAy));
        }
        ExecutorService executorServiceQQ = this.lU == null ? this.hjQ.qQ() : null;
        Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.ys.JXf.JXf.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.component.ys.ys.JEb jEb;
                while (!JXf.this.TH && (jEb = (com.bytedance.sdk.component.ys.ys.JEb) JXf.this.YF.poll()) != null) {
                    try {
                        if (JXf.this.NJ != null) {
                            JXf.this.NJ.ZAy(jEb.ZAy(), JXf.this);
                        }
                        jEb.ZAy(JXf.this);
                        if (JXf.this.NJ != null) {
                            JXf.this.NJ.ed(jEb.ZAy(), JXf.this);
                        }
                    } catch (Throwable th) {
                        JXf.this.ZAy(2000, th.getMessage(), th);
                        if (JXf.this.NJ != null) {
                            JXf.this.NJ.ed("exception", JXf.this);
                            return;
                        }
                        return;
                    }
                }
                if (JXf.this.TH) {
                    JXf.this.ZAy(1003, "canceled", null);
                }
            }
        };
        if (this.RMZ) {
            runnable.run();
        } else {
            ExecutorService executorService = this.lU;
            if (executorService != null) {
                this.ZAy = executorService.submit(runnable);
            } else if (executorServiceQQ != null) {
                this.ZAy = executorServiceQQ.submit(runnable);
            }
        }
        return this;
    }

    public boolean GEA() {
        return this.VN;
    }

    public com.bytedance.sdk.component.ys.qQ NJ() {
        return this.nZD;
    }

    public int QgL() {
        return this.par;
    }

    public boolean TH() {
        return this.bzE;
    }

    public boolean VN() {
        return this.Ztl;
    }

    public HFI YF() {
        return this.hjQ;
    }

    public com.bytedance.sdk.component.ys.ed blP() {
        return this.zJF;
    }

    public boolean bzE() {
        return this.GEA;
    }

    public String lw() {
        return cMH() + QgL();
    }

    public bzE nZD() {
        return this.gp;
    }

    public Bitmap.Config par() {
        return this.qQ;
    }

    public int uLe() {
        return this.lw;
    }

    private JXf(ed edVar) {
        this.YF = new LinkedBlockingQueue();
        this.blP = new Handler(Looper.getMainLooper());
        this.VN = true;
        this.ed = edVar.f18261pc;
        this.ys = new ZAy(edVar.ZAy);
        this.QgL = new WeakReference<>(edVar.ed);
        this.HFI = edVar.ys;
        this.qQ = edVar.HFI;
        this.CjQ = edVar.qQ;
        this.JEb = edVar.CjQ;
        this.par = edVar.JEb;
        this.uLe = edVar.cMH;
        this.NJ = edVar.par;
        this.zJF = ZAy(edVar);
        if (!TextUtils.isEmpty(edVar.JXf)) {
            ed(edVar.JXf);
            ZAy(edVar.JXf);
        }
        this.bzE = edVar.QgL;
        this.GEA = edVar.TH;
        this.hjQ = edVar.NJ;
        this.cMH = edVar.uLe;
        this.uH = edVar.blP;
        this.Vgq = edVar.YF;
        this.lU = edVar.nZD;
        this.Ztl = edVar.VN;
        this.RMZ = edVar.lw;
        this.gp = edVar.hjQ;
        this.YF.add(new com.bytedance.sdk.component.ys.ys.JXf());
    }

    public NJ CjQ() {
        return this.ys;
    }

    public int HFI() {
        return this.Vgq;
    }

    public String JEb() {
        return this.f18259pc;
    }

    @Override // com.bytedance.sdk.component.ys.JEb
    public int JXf() {
        return this.JEb;
    }

    public String cMH() {
        return this.JXf;
    }

    public void ed(String str) {
        WeakReference<ImageView> weakReference = this.QgL;
        if (weakReference != null && weakReference.get() != null) {
            this.QgL.get().setTag(1094453505, str);
        }
        this.JXf = str;
    }

    @Override // com.bytedance.sdk.component.ys.JEb
    public ImageView.ScaleType pc() {
        return this.HFI;
    }

    public int qQ() {
        return this.uH;
    }

    @Override // com.bytedance.sdk.component.ys.JEb
    public Bitmap.Config ys() {
        return this.qQ;
    }

    private com.bytedance.sdk.component.ys.ed ZAy(ed edVar) {
        if (edVar.GEA != null) {
            return edVar.GEA;
        }
        if (!TextUtils.isEmpty(edVar.bzE)) {
            return com.bytedance.sdk.component.ys.JXf.ZAy.ZAy.ZAy(new File(edVar.bzE));
        }
        return com.bytedance.sdk.component.ys.JXf.ZAy.ZAy.cMH();
    }

    @Override // com.bytedance.sdk.component.ys.JEb
    public int ed() {
        return this.CjQ;
    }

    @Override // com.bytedance.sdk.component.ys.JEb
    public String ZAy() {
        return this.ed;
    }

    public void ZAy(String str) {
        this.f18259pc = str;
    }

    public void ZAy(boolean z3) {
        this.VN = z3;
    }

    public void ZAy(com.bytedance.sdk.component.ys.qQ qQVar) {
        this.nZD = qQVar;
    }

    public void ZAy(int i7) {
        this.lw = i7;
    }

    public void ZAy(com.bytedance.sdk.component.ys.JXf.ZAy zAy) {
        this.ycf = zAy;
    }

    public boolean ZAy(com.bytedance.sdk.component.ys.ys.JEb jEb) {
        if (this.TH) {
            return false;
        }
        return this.YF.add(jEb);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(int i7, String str, Throwable th) {
        new com.bytedance.sdk.component.ys.ys.CjQ(i7, str, th).ZAy(this);
        this.YF.clear();
    }
}
