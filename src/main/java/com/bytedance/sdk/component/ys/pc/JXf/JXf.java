package com.bytedance.sdk.component.ys.pc.JXf;

import R1.j;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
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
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public class JXf implements JEb {
    private int CjQ;
    private boolean GEA;
    private ImageView.ScaleType HFI;
    private int JEb;
    private String JXf;
    private blP NJ;
    private WeakReference<ImageView> QgL;
    private volatile boolean TH;
    private com.bytedance.sdk.component.ys.qQ VN;
    private ExecutorService Vgq;
    private final Handler YF;
    Future<?> ZAy;
    private bzE Ztl;
    private boolean blP;
    private boolean bzE;
    private CjQ cMH;
    private String ed;
    private com.bytedance.sdk.component.ys.ed hjQ;
    private byte[] lU;
    private HFI lw;
    private int nZD;
    private int par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private String f18276pc;
    private Bitmap.Config qQ;
    private boolean uH;
    private int uLe;
    private int ycf;
    private NJ ys;
    private int zJF;

    public class ZAy implements NJ {
        private NJ ed;

        public ZAy(NJ nj) {
            this.ed = nj;
        }

        @Override // com.bytedance.sdk.component.ys.NJ
        public void ZAy(final par parVar) {
            Bitmap bitmapZAy;
            final ImageView imageView = (ImageView) JXf.this.QgL.get();
            if (imageView != null && JXf.this.par != 3 && ZAy(imageView)) {
                Object objEd = parVar.ed();
                if (objEd instanceof Bitmap) {
                    final Bitmap bitmap = (Bitmap) parVar.ed();
                    JXf.this.YF.post(new Runnable() { // from class: com.bytedance.sdk.component.ys.pc.JXf.JXf.ZAy.1
                        @Override // java.lang.Runnable
                        public void run() {
                            imageView.setImageBitmap(bitmap);
                        }
                    });
                } else if (objEd instanceof Drawable) {
                    final Drawable drawable = (Drawable) parVar.ed();
                    JXf.this.YF.post(new Runnable() { // from class: com.bytedance.sdk.component.ys.pc.JXf.JXf.ZAy.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (Build.VERSION.SDK_INT >= 28 && j.x(drawable)) {
                                j.h(drawable).start();
                            }
                            imageView.setImageDrawable(drawable);
                        }
                    });
                }
            }
            try {
                if (JXf.this.cMH != null && (parVar.ed() instanceof Bitmap) && (bitmapZAy = JXf.this.cMH.ZAy((Bitmap) parVar.ed())) != null) {
                    parVar.ZAy(bitmapZAy);
                }
            } catch (Throwable unused) {
            }
            if (JXf.this.uLe == 5) {
                JXf.this.YF.postAtFrontOfQueue(new Runnable() { // from class: com.bytedance.sdk.component.ys.pc.JXf.JXf.ZAy.3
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
                JXf.this.YF.post(new Runnable() { // from class: com.bytedance.sdk.component.ys.pc.JXf.JXf.ZAy.4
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
        private ExecutorService VN;
        private int YF;
        private NJ ZAy;
        private int blP;
        private String bzE;
        private ImageView ed;
        private bzE lw;
        private boolean nZD;
        private blP par;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private String f18278pc;
        private int qQ;
        private CjQ uLe;
        private ImageView.ScaleType ys;
        private int JEb = 1;
        private int cMH = 5;

        public ed(HFI hfi) {
            this.NJ = hfi;
        }

        public cMH JXf(String str) {
            this.f18278pc = str;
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
            return new JXf(this).nZD();
        }

        @Override // com.bytedance.sdk.component.ys.cMH
        public JEb ZAy(ImageView imageView) {
            this.ed = imageView;
            return new JXf(this).nZD();
        }

        @Override // com.bytedance.sdk.component.ys.cMH
        public cMH ZAy(CjQ cjQ) {
            this.uLe = cjQ;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JEb nZD() {
        try {
        } catch (Exception e2) {
            Log.e("ImageRequest", e2.getMessage());
        }
        if (this.lw == null) {
            NJ nj = this.ys;
            if (nj != null) {
                nj.ZAy(1005, "not init !", null);
            }
            return this;
        }
        String strZAy = ZAy();
        if (TextUtils.isEmpty(strZAy)) {
            this.ys.ZAy(2000, "url is empty", null);
            return this;
        }
        nZD nzdHFI = this.lw.HFI();
        if (!strZAy.startsWith(DefaultWebClient.HTTP_SCHEME) && !strZAy.startsWith(DefaultWebClient.HTTPS_SCHEME) && nzdHFI != null) {
            nzdHFI.ZAy(1006, "url is not validate ".concat(strZAy));
        }
        ExecutorService executorServiceYs = this.Vgq == null ? this.lw.ys() : null;
        Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.ys.pc.JXf.JXf.1
            @Override // java.lang.Runnable
            public void run() {
                JXf jXf = JXf.this;
                com.bytedance.sdk.component.ys.pc.JXf.ZAy zAy = new com.bytedance.sdk.component.ys.pc.JXf.ZAy(jXf, jXf.NJ);
                try {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new com.bytedance.sdk.component.ys.pc.ed.ed());
                    arrayList.add(new com.bytedance.sdk.component.ys.pc.ed.ys());
                    arrayList.add(new com.bytedance.sdk.component.ys.pc.ed.ZAy());
                    arrayList.add(new com.bytedance.sdk.component.ys.pc.ed.JXf());
                    arrayList.add(new com.bytedance.sdk.component.ys.pc.ed.pc());
                    for (int i7 = 0; i7 < arrayList.size(); i7++) {
                        if (JXf.this.TH) {
                            zAy.ZAy(1003, "canceled", null);
                            return;
                        }
                        com.bytedance.sdk.component.ys.pc.ed.HFI hfi = (com.bytedance.sdk.component.ys.pc.ed.HFI) arrayList.get(i7);
                        if (JXf.this.NJ != null && hfi != null && !"data_intercept".equals(hfi.ZAy())) {
                            JXf.this.NJ.ZAy(hfi.ZAy(), JXf.this);
                        }
                        JXf jXf2 = JXf.this;
                        boolean zZAy = hfi.ZAy(jXf2, jXf2.NJ, zAy);
                        if (JXf.this.NJ != null && !"data_intercept".equals(hfi.ZAy())) {
                            JXf.this.NJ.ed(hfi.ZAy(), JXf.this);
                        }
                        if (!zZAy) {
                            return;
                        }
                    }
                } catch (Throwable th) {
                    zAy.ZAy(2000, th.getMessage(), th);
                }
            }
        };
        if (this.uH) {
            runnable.run();
        } else {
            ExecutorService executorService = this.Vgq;
            if (executorService != null) {
                this.ZAy = executorService.submit(runnable);
            } else if (executorServiceYs != null) {
                this.ZAy = executorServiceYs.submit(runnable);
            }
        }
        return this;
    }

    public com.bytedance.sdk.component.ys.qQ GEA() {
        return this.VN;
    }

    public int NJ() {
        return this.nZD;
    }

    public int QgL() {
        return this.par;
    }

    public boolean TH() {
        return this.blP;
    }

    public String VN() {
        return cMH() + QgL();
    }

    public com.bytedance.sdk.component.ys.ed YF() {
        return this.hjQ;
    }

    public bzE blP() {
        return this.Ztl;
    }

    public byte[] bzE() {
        return this.lU;
    }

    public String cMH() {
        return this.JXf;
    }

    public Bitmap.Config par() {
        return this.qQ;
    }

    public HFI uLe() {
        return this.lw;
    }

    private JXf(ed edVar) {
        this.YF = new Handler(Looper.getMainLooper());
        this.blP = true;
        this.lU = null;
        this.ed = edVar.f18278pc;
        this.ys = new ZAy(edVar.ZAy);
        this.QgL = new WeakReference<>(edVar.ed);
        this.HFI = edVar.ys;
        this.qQ = edVar.HFI;
        this.CjQ = edVar.qQ;
        this.JEb = edVar.CjQ;
        this.par = edVar.JEb;
        this.uLe = edVar.cMH;
        this.NJ = edVar.par;
        this.hjQ = ZAy(edVar);
        if (!TextUtils.isEmpty(edVar.JXf)) {
            ed(edVar.JXf);
            ZAy(edVar.JXf);
        }
        this.bzE = edVar.QgL;
        this.GEA = edVar.TH;
        this.lw = edVar.NJ;
        this.cMH = edVar.uLe;
        this.zJF = edVar.blP;
        this.ycf = edVar.YF;
        this.Vgq = edVar.VN;
        this.uH = edVar.nZD;
        this.Ztl = edVar.lw;
    }

    private com.bytedance.sdk.component.ys.ed ZAy(ed edVar) {
        return edVar.GEA != null ? edVar.GEA : !TextUtils.isEmpty(edVar.bzE) ? com.bytedance.sdk.component.ys.pc.JXf.ZAy.ed.ZAy(new File(edVar.bzE)) : com.bytedance.sdk.component.ys.pc.JXf.ZAy.ed.cMH();
    }

    public NJ CjQ() {
        return this.ys;
    }

    public int HFI() {
        return this.ycf;
    }

    public String JEb() {
        return this.f18276pc;
    }

    @Override // com.bytedance.sdk.component.ys.JEb
    public int JXf() {
        return this.JEb;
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
        return this.zJF;
    }

    @Override // com.bytedance.sdk.component.ys.JEb
    public Bitmap.Config ys() {
        return this.qQ;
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
        this.f18276pc = str;
    }

    public void ZAy(boolean z3) {
        this.blP = z3;
    }

    public void ZAy(byte[] bArr) {
        this.lU = bArr;
    }

    public void ZAy(int i7) {
        this.nZD = i7;
    }
}
