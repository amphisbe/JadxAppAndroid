package com.bytedance.adsdk.ugeno.ed;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.ZAy;
import com.bytedance.adsdk.ugeno.core.CjQ;
import com.bytedance.adsdk.ugeno.core.GEA;
import com.bytedance.adsdk.ugeno.core.IAnimation;
import com.bytedance.adsdk.ugeno.core.NJ;
import com.bytedance.adsdk.ugeno.core.TH;
import com.bytedance.adsdk.ugeno.core.YF;
import com.bytedance.adsdk.ugeno.core.bzE;
import com.bytedance.adsdk.ugeno.core.cMH;
import com.bytedance.adsdk.ugeno.core.ed.HFI;
import com.bytedance.adsdk.ugeno.core.ed.pc;
import com.bytedance.adsdk.ugeno.core.ed.ys;
import com.bytedance.adsdk.ugeno.core.par;
import com.bytedance.adsdk.ugeno.core.qQ;
import com.bytedance.adsdk.ugeno.ed.ZAy;
import com.bytedance.adsdk.ugeno.pc;
import com.bytedance.adsdk.ugeno.pc.JEb;
import com.bytedance.adsdk.ugeno.qQ.ZAy;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class JXf<T extends View> implements View.OnTouchListener, GEA.ZAy, GEA.ed, pc {
    protected boolean Al;
    private YF BVN;
    protected boolean Bc;
    protected qQ.ZAy CjQ;
    private String CyS;
    private boolean DE;

    @Deprecated
    private com.bytedance.adsdk.ugeno.core.ed.ed DX;
    protected ImageView.ScaleType DZJ;
    protected boolean Dh;
    private boolean Ds;
    protected boolean Dvk;
    private GradientDrawable EQP;
    private boolean Ey;
    protected float GEA;
    private boolean GZ;
    protected float Gse;
    protected ZAy<ViewGroup> HFI;
    private float HhT;
    private JSONObject INq;
    private boolean JA;
    protected par JEb;
    private boolean JJJ;
    protected JSONObject JXf;
    private com.bytedance.adsdk.ugeno.core.ZAy Jve;

    /* JADX INFO: renamed from: Ka, reason: collision with root package name */
    protected boolean f17234Ka;
    protected float MG;
    private boolean MQh;
    private String Mr;
    protected float NJ;
    protected float NK;

    @Deprecated
    private HFI NNl;
    private boolean NfI;
    protected int OB;
    private boolean OQ;
    private boolean Pq;
    protected String QgL;
    protected float RMZ;
    protected Map<Integer, TH> RUe;
    protected float RW;
    protected com.bytedance.adsdk.ugeno.ZAy.HFI Re;
    protected boolean SEt;
    protected float TGa;
    protected float TH;
    protected ZAy.C0063ZAy Tw;
    private boolean UK;
    private boolean Uw;
    protected float VN;
    private boolean VR;
    protected float Vgq;

    @Deprecated
    private com.bytedance.adsdk.ugeno.core.ed.JXf Wml;
    protected float XC;
    protected float YF;
    protected float Yh;
    private boolean ZAy;
    protected int Zei;
    private boolean Zj;
    protected float Ztl;
    protected float Zv;
    private boolean aB;
    protected float aM;
    private com.bytedance.adsdk.ugeno.pc.ZAy.ZAy ae;
    private cMH as;
    protected boolean bE;
    private long bZe;
    protected com.bytedance.adsdk.ugeno.core.HFI bhT;
    protected float bkN;
    protected float blP;
    protected float bzE;
    protected com.bytedance.adsdk.ugeno.ZAy.ZAy cA;
    protected boolean cMH;
    private boolean dsM;
    protected Context ed;
    private boolean gK;
    protected GEA gMv;
    protected String gon;
    protected boolean gp;
    protected boolean hjQ;
    protected boolean iXK;
    protected float igG;
    protected float jPh;
    protected float ju;
    protected float lU;
    protected boolean lw;
    protected boolean ms;
    protected int mtK;
    protected ViewGroup.LayoutParams nEt;
    protected float nZD;
    protected JEb nsT;
    protected boolean ocr;
    protected float pNG;
    protected String pOH;
    protected String par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    protected JSONObject f17235pc;
    protected CjQ pf;

    @Deprecated
    private ys qOE;
    protected ZAy<ViewGroup> qQ;
    protected boolean qld;
    protected float qzz;

    @Deprecated
    private pc.ZAy sSc;
    private boolean sl;
    protected NJ tbb;
    protected float th;
    private boolean tnr;
    protected boolean uBq;
    protected float uH;
    protected float uLe;
    protected float uk;
    protected float yZ;
    protected boolean ycf;
    protected T ys;
    protected float zEM;
    protected boolean zJF;

    public JXf(Context context) {
        this(context, null);
    }

    private void JEb() {
        TH th;
        if (this.gMv == null || !ed(18) || (th = this.RUe.get(18)) == null) {
            return;
        }
        JSONObject jSONObjectJXf = th.JXf();
        if (jSONObjectJXf != null) {
            try {
                jSONObjectJXf.put("rotateZ", com.bytedance.adsdk.ugeno.JXf.ed.ZAy(jSONObjectJXf.optString("rotateZ"), this.f17235pc));
            } catch (JSONException unused) {
            }
        }
        this.gMv.ZAy(th, this, this);
    }

    private void cMH() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.par);
        this.ys.setContentDescription(sb2);
    }

    private void iXK() {
        if (TextUtils.equals("dashed", this.gon)) {
            GradientDrawable gradientDrawable = this.EQP;
            float f5 = this.bkN;
            gradientDrawable.setStroke((int) f5, this.Zei, 3.0f * f5, f5);
        } else {
            if (!TextUtils.equals("dotted", this.gon)) {
                this.EQP.setStroke((int) this.bkN, this.Zei);
                return;
            }
            GradientDrawable gradientDrawable2 = this.EQP;
            float f10 = this.bkN;
            gradientDrawable2.setStroke((int) f10, this.Zei, f10 / 2.0f, f10);
        }
    }

    @Deprecated
    private void pc() {
        com.bytedance.adsdk.ugeno.core.ed.pc pcVarPc;
        this.ys.setVisibility(this.mtK);
        float f5 = this.pNG;
        if (f5 != 0.0f) {
            this.ys.setRotation(f5);
        }
        qQ.ZAy zAy = this.CjQ;
        if (zAy != null && TextUtils.isEmpty(zAy.ed())) {
            this.ys.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.adsdk.ugeno.ed.JXf.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    JXf jXf = JXf.this;
                    if (jXf.pf != null) {
                        boolean unused = jXf.Pq;
                    }
                }
            });
        } else if (ed(1) && !this.aB) {
            this.ys.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.adsdk.ugeno.ed.JXf.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Log.d("GesThrough_UGenWidget", "UGenWidget onClick handling");
                    JXf jXf = JXf.this;
                    if (jXf.gMv == null || !jXf.Pq) {
                        return;
                    }
                    JXf jXf2 = JXf.this;
                    GEA gea = jXf2.gMv;
                    TH th = jXf2.RUe.get(1);
                    JXf jXf3 = JXf.this;
                    gea.ZAy(th, jXf3, jXf3);
                }
            });
        }
        if (this.gMv != null && ed(4)) {
            if (ed(1)) {
                Log.d("GesThrough_UGenWidget", "onSlide & onTap, view.id: " + uBq());
                this.OQ = true;
                this.qOE = new ys(this.ed, this.RUe.get(4), this.RUe.get(1), this.OQ, Al());
            } else {
                Log.d("GesThrough_UGenWidget", "onSlide only, view.id: " + uBq());
                this.qOE = new ys(this.ed, this.RUe.get(4), this.OQ, Al());
            }
        }
        if (this.gMv != null && ed(1) && this.aB) {
            Log.d("GesThrough_UGenWidget", "onTap only, mOnlyTap: " + this.aB + ", view.id: " + uBq());
            this.Wml = new com.bytedance.adsdk.ugeno.core.ed.JXf(this.ed, this.RUe.get(1));
        }
        JEb();
        if (this.gMv != null && ed(3) && (pcVarPc = com.bytedance.adsdk.ugeno.ys.ZAy().pc()) != null) {
            this.sSc = pcVarPc.ZAy(this.ed, this);
            new Object() { // from class: com.bytedance.adsdk.ugeno.ed.JXf.3
            };
        }
        if (this.gMv != null && ed(9)) {
            HFI hfi = new HFI(this.ed, this.RUe.get(9), this);
            this.NNl = hfi;
            hfi.ZAy(this.gMv);
        }
        if (ed(10)) {
            com.bytedance.adsdk.ugeno.core.ed.ed edVar = new com.bytedance.adsdk.ugeno.core.ed.ed(this.ed, this.RUe.get(10), this);
            this.DX = edVar;
            edVar.ZAy(this.gMv);
        }
    }

    private void qld() {
        float f5 = this.Dh ? this.Zv : this.XC;
        float f10 = this.Al ? this.RW : this.XC;
        float f11 = this.iXK ? this.yZ : this.XC;
        float f12 = this.qld ? this.uk : this.XC;
        this.EQP.setCornerRadii(new float[]{f5, f5, f10, f10, f12, f12, f11, f11});
    }

    public boolean Al() {
        return this.GZ;
    }

    public void Bc() {
    }

    public void CjQ() {
        cMH cmh = this.as;
        if (cmh != null) {
            cmh.ed();
        }
        com.bytedance.adsdk.ugeno.ZAy.ZAy zAy = this.cA;
        if (zAy != null) {
            zAy.JXf();
        }
        com.bytedance.adsdk.ugeno.ZAy.HFI hfi = this.Re;
        if (hfi != null) {
            hfi.JXf();
        }
    }

    public int DZJ() {
        return this.OB;
    }

    public boolean Dh() {
        return this.Ey;
    }

    public int Dvk() {
        return (int) this.TH;
    }

    public float GEA() {
        return this.ju;
    }

    public JXf<T> HFI(String str) {
        return JXf(str);
    }

    public float NJ() {
        return this.jPh;
    }

    public com.bytedance.adsdk.ugeno.pc.ZAy.ZAy NK() {
        return this.ae;
    }

    public int OB() {
        return (int) this.bzE;
    }

    public JSONObject QgL() {
        return this.f17235pc;
    }

    public qQ.ZAy RMZ() {
        return this.CjQ;
    }

    public float RW() {
        T t10 = this.ys;
        if (t10 instanceof com.bytedance.adsdk.ugeno.ZAy.qQ) {
            return ((com.bytedance.adsdk.ugeno.ZAy.qQ) t10).getStretch();
        }
        return 0.0f;
    }

    public String SEt() {
        return this.QgL;
    }

    public void TH() {
        this.GZ = this.f17235pc.optBoolean("gesture_through_enable", false);
        Log.d("GesThrough_UGenWidget", "mGestureThroughEnabled: " + this.GZ);
    }

    public float VN() {
        return this.qzz;
    }

    public JSONObject Vgq() {
        return this.JXf;
    }

    public boolean XC() {
        return this.zEM > 0.0f;
    }

    public float YF() {
        return this.Yh;
    }

    public T ZAy() {
        return null;
    }

    public void Ztl() {
        com.bytedance.adsdk.ugeno.ys.ZAy().ed().ZAy(this.JEb, this.pOH, new ZAy.InterfaceC0058ZAy() { // from class: com.bytedance.adsdk.ugeno.ed.JXf.4
            @Override // com.bytedance.adsdk.ugeno.ZAy.InterfaceC0058ZAy
            public void ZAy(final Bitmap bitmap) {
                if (bitmap == null) {
                    return;
                }
                JXf jXf = JXf.this;
                if (!jXf.bE) {
                    com.bytedance.adsdk.ugeno.qQ.CjQ.ZAy(new Runnable() { // from class: com.bytedance.adsdk.ugeno.ed.JXf.4.2
                        @Override // java.lang.Runnable
                        public void run() {
                            JXf.this.ZAy(new BitmapDrawable(bitmap));
                        }
                    });
                    return;
                }
                final Bitmap bitmapZAy = com.bytedance.adsdk.ugeno.qQ.CjQ.ZAy(jXf.ed, bitmap, (int) jXf.NK);
                if (bitmapZAy != null) {
                    com.bytedance.adsdk.ugeno.qQ.CjQ.ZAy(new Runnable() { // from class: com.bytedance.adsdk.ugeno.ed.JXf.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            JXf.this.ZAy(new BitmapDrawable(bitmapZAy));
                        }
                    });
                }
            }
        });
    }

    public float Zv() {
        T t10 = this.ys;
        if (t10 instanceof com.bytedance.adsdk.ugeno.ZAy.qQ) {
            return ((com.bytedance.adsdk.ugeno.ZAy.qQ) t10).getRipple();
        }
        return 0.0f;
    }

    public void bE() {
    }

    public float blP() {
        return this.igG;
    }

    public void bzE() {
        this.ys.setPadding((int) (this.ms ? this.uH : this.Vgq), (int) (this.SEt ? this.lU : this.Vgq), (int) (this.uBq ? this.Ztl : this.Vgq), (int) (this.Dvk ? this.RMZ : this.Vgq));
    }

    public void ed(JSONObject jSONObject) {
        this.f17235pc = jSONObject;
        TH();
    }

    public boolean gp() {
        return this.cMH;
    }

    public float hjQ() {
        return this.XC;
    }

    public ViewGroup.LayoutParams lU() {
        return this.nEt;
    }

    public float lw() {
        return this.MG;
    }

    public ZAy ms() {
        return this.HFI;
    }

    public float nZD() {
        return this.pNG;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ys ysVar;
        GEA gea;
        com.bytedance.adsdk.ugeno.core.ed.JXf jXf;
        Log.d("GesThrough_UGenWidget", "UGenWidget onTouch event: " + motionEvent.toString());
        int action = motionEvent.getAction();
        if (action == 0) {
            bE();
        } else if (action == 1 || action == 3) {
            Bc();
        }
        NJ nj = this.tbb;
        if (nj != null) {
            nj.ZAy(this, motionEvent);
        }
        if (ed(17) && motionEvent.getAction() == 0) {
            this.gMv.ZAy(this.RUe.get(17), this, this);
        }
        if (ed(1) && this.aB && (gea = this.gMv) != null && (jXf = this.Wml) != null) {
            return jXf.ZAy(gea, this, motionEvent);
        }
        GEA gea2 = this.gMv;
        if (gea2 != null && (ysVar = this.qOE) != null) {
            return ysVar.ZAy(gea2, this, motionEvent, Al());
        }
        JEb jEb = this.nsT;
        if (jEb != null) {
            return jEb.ZAy(motionEvent);
        }
        return false;
    }

    public boolean pOH() {
        return this.f17234Ka;
    }

    public T par() {
        return this.ys;
    }

    public void qQ() {
        com.bytedance.adsdk.ugeno.core.ZAy zAy = this.Jve;
        if (zAy != null) {
            cMH cmh = new cMH(this.ys, zAy);
            this.as = cmh;
            cmh.ZAy();
        }
        com.bytedance.adsdk.ugeno.ZAy.ZAy zAy2 = this.cA;
        if (zAy2 != null) {
            zAy2.ZAy();
        }
        com.bytedance.adsdk.ugeno.ZAy.HFI hfi = this.Re;
        if (hfi != null) {
            hfi.ed();
        }
        JEb jEb = this.nsT;
        if (jEb != null) {
            jEb.ys();
        }
        if (this.DX != null && ed(10)) {
            this.DX.ZAy();
        }
        if (this.NNl != null && ed(9)) {
            this.NNl.ZAy();
        }
        ys ysVar = this.qOE;
        if (ysVar != null) {
            ysVar.ZAy();
        }
        this.bZe = System.currentTimeMillis();
    }

    public String uBq() {
        return this.par;
    }

    public void uH() {
        BitmapDrawable bitmapDrawable;
        Bitmap bitmapZAy;
        if (TextUtils.isEmpty(this.pOH)) {
            if (this.ocr) {
                ZAy(this.Tw);
                return;
            } else {
                this.EQP.setColor(this.OB);
                pc(this.OB);
                return;
            }
        }
        if (!this.pOH.startsWith("local://")) {
            Ztl();
            return;
        }
        String strReplace = this.pOH.replace("local://", "");
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPreferredConfig = this.bE ? Bitmap.Config.ARGB_4444 : Bitmap.Config.RGB_565;
            options.inPurgeable = true;
            options.inInputShareable = true;
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(this.ed.getResources().openRawResource(com.bytedance.adsdk.ugeno.qQ.pc.ed(this.ed, strReplace)), null, options);
            if (this.bE && (bitmapZAy = com.bytedance.adsdk.ugeno.qQ.CjQ.ZAy(this.ed, bitmapDecodeStream, (int) this.NK)) != null) {
                bitmapDrawable = new BitmapDrawable(this.ed.getResources(), bitmapZAy);
                ZAy(bitmapDrawable);
            } else {
                BitmapDrawable bitmapDrawable2 = new BitmapDrawable(this.ed.getResources(), bitmapDecodeStream);
                bitmapDrawable = bitmapDrawable2;
                ZAy(bitmapDrawable);
            }
        } catch (Throwable unused) {
        }
    }

    public float uLe() {
        return this.Gse;
    }

    public float uk() {
        T t10 = this.ys;
        if (t10 instanceof com.bytedance.adsdk.ugeno.ZAy.qQ) {
            return ((com.bytedance.adsdk.ugeno.ZAy.qQ) t10).getRubIn();
        }
        return 0.0f;
    }

    public float yZ() {
        T t10 = this.ys;
        if (t10 instanceof com.bytedance.adsdk.ugeno.ZAy.qQ) {
            return ((com.bytedance.adsdk.ugeno.ZAy.qQ) t10).getShine();
        }
        return 0.0f;
    }

    public GEA ycf() {
        return this.gMv;
    }

    public JXf<T> ys(String str) {
        return ed(str);
    }

    public long zJF() {
        return this.bZe;
    }

    public JXf(Context context, ZAy<ViewGroup> zAy) {
        this.TH = -2.0f;
        this.bzE = -2.0f;
        this.gon = "solid";
        this.mtK = 0;
        this.f17234Ka = true;
        this.th = 0.0f;
        this.ju = 0.0f;
        this.jPh = 0.0f;
        this.aM = 1.0f;
        this.Gse = 1.0f;
        this.Yh = 1.0f;
        this.TGa = 0.0f;
        this.igG = 0.0f;
        this.qzz = 0.0f;
        this.pNG = 0.0f;
        this.MG = 1.0f;
        this.Ds = true;
        this.Pq = true;
        this.VR = false;
        this.UK = false;
        this.GZ = false;
        this.HhT = 12.0f;
        this.ed = context;
        this.HFI = zAy;
        this.RUe = new HashMap();
        this.EQP = new GradientDrawable();
        this.ys = (T) ZAy();
    }

    private void JXf() {
        if (this.ZAy) {
            this.ys.setTranslationX(this.ju);
        }
        if (this.JJJ) {
            this.ys.setTranslationY(this.jPh);
        }
        if (this.DE) {
            this.ys.setScaleX(this.Gse);
        }
        if (this.NfI) {
            this.ys.setScaleY(this.Yh);
        }
        if (this.tnr) {
            this.ys.setRotation(this.TGa);
        }
        if (this.JA) {
            this.ys.setRotationX(this.igG);
        }
        if (this.gK) {
            this.ys.setRotationY(-this.qzz);
        }
        if (this.Zj) {
            this.ys.setAlpha(this.MG);
        }
        float f5 = this.pNG;
        if (f5 != 0.0f) {
            this.ys.setRotation(f5);
        }
        if (this.tnr || this.JA || this.gK) {
            this.ys.setCameraDistance(10000.0f);
        }
    }

    private boolean QgL(String str) {
        return TextUtils.isEmpty(str) || !TextUtils.equals(str, "hidden");
    }

    private ImageView.ScaleType par(String str) {
        str.getClass();
        switch (str) {
            case "center":
                this.DZJ = ImageView.ScaleType.CENTER;
                break;
            case "fit":
                this.DZJ = ImageView.ScaleType.FIT_CENTER;
                break;
            case "crop":
                this.DZJ = ImageView.ScaleType.CENTER_CROP;
                break;
            default:
                this.DZJ = ImageView.ScaleType.FIT_XY;
                break;
        }
        return this.DZJ;
    }

    @Override // com.bytedance.adsdk.ugeno.pc
    public void HFI() {
        if (this.BVN == null || this.MQh) {
            return;
        }
        this.MQh = true;
    }

    public void ZAy(JSONObject jSONObject) {
        this.f17235pc = jSONObject;
        TH();
        JSONObject jSONObject2 = this.JXf;
        if (jSONObject2 == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject2.keys();
        ZAy.C0061ZAy c0061ZAyCMH = this.HFI != null ? this.HFI.cMH() : null;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strZAy = com.bytedance.adsdk.ugeno.JXf.ed.ZAy(this.JXf.optString(next), jSONObject);
            ZAy(next, strZAy);
            if (c0061ZAyCMH != null) {
                c0061ZAyCMH.ZAy(this.ed, next, strZAy);
            }
        }
        if (c0061ZAyCMH != null) {
            ZAy(c0061ZAyCMH.ZAy());
        }
        if (this.INq == null || this.f17235pc == null) {
            return;
        }
        try {
            if (!gp()) {
                this.f17235pc.put("i18n", this.INq);
                return;
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("i18n", this.INq);
            this.f17235pc.put("xNode", jSONObject3);
        } catch (JSONException unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.pc
    public void ys() {
        if (this.BVN == null || this.Uw) {
            return;
        }
        this.Uw = true;
    }

    public void ed() {
        uH();
        bzE();
        JXf(this.mtK);
        JXf();
        pc();
        JEb jEb = this.nsT;
        if (jEb != null) {
            jEb.ZAy();
            this.nsT.ed();
            this.nsT.JXf();
        }
        this.ys.setOnTouchListener(this);
        cMH();
        ViewGroup viewGroup = (ViewGroup) this.ys.getParent();
        if (viewGroup != null) {
            viewGroup.setClipChildren(!this.Ds);
        }
        com.bytedance.adsdk.ugeno.ZAy.ZAy zAy = this.cA;
        if (zAy != null) {
            zAy.pc();
        }
        com.bytedance.adsdk.ugeno.ZAy.HFI hfi = this.Re;
        if (hfi != null) {
            hfi.ZAy();
        }
        JEb jEb2 = this.nsT;
        if (jEb2 != null) {
            jEb2.pc();
        }
        if (this.gMv == null || !ed(22)) {
            return;
        }
        this.gMv.ZAy(this.RUe.get(22), this, this);
    }

    public com.bytedance.adsdk.ugeno.ZAy.ZAy cMH(String str) {
        com.bytedance.adsdk.ugeno.ZAy.ZAy zAy = this.cA;
        if (zAy != null && TextUtils.equals(str, zAy.ys())) {
            return this.cA;
        }
        com.bytedance.adsdk.ugeno.ZAy.HFI hfi = this.Re;
        if (hfi != null) {
            return hfi.ZAy(str);
        }
        return null;
    }

    public void HFI(int i7) {
        if (gp()) {
            T t10 = this.ys;
            if (t10 instanceof ed) {
                ((ed) t10).ed(i7);
                return;
            }
            ViewParent viewParent = (ViewGroup) t10.getParent();
            if (viewParent instanceof ed) {
                ((ed) viewParent).ed(this.ys, i7);
                return;
            }
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.ys.getLayoutParams();
        layoutParams.height = i7;
        this.ys.setLayoutParams(layoutParams);
    }

    public void ys(int i7) {
        if (gp()) {
            T t10 = this.ys;
            if (t10 instanceof ed) {
                ((ed) t10).ZAy(i7);
                return;
            }
            ViewParent viewParent = (ViewGroup) t10.getParent();
            if (viewParent instanceof ed) {
                ((ed) viewParent).ZAy(this.ys, i7);
                return;
            }
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.ys.getLayoutParams();
        layoutParams.width = i7;
        this.ys.setLayoutParams(layoutParams);
    }

    public void CjQ(String str) {
        this.QgL = str;
    }

    public List<com.bytedance.adsdk.ugeno.pc.pc.JXf> JEb(String str) {
        JEb jEb;
        if (TextUtils.isEmpty(str) || (jEb = this.nsT) == null) {
            return null;
        }
        return jEb.ZAy(str);
    }

    public void qQ(String str) {
        this.par = str;
    }

    public void ZAy(YF yf) {
        this.BVN = yf;
    }

    public void ZAy(NJ nj) {
        this.tbb = nj;
    }

    public void JXf(int i7) {
        ViewParent viewParent = (ViewGroup) this.ys.getParent();
        if (viewParent instanceof ed) {
            ((ed) viewParent).JXf(this.ys, i7);
        } else {
            this.ys.setVisibility(i7);
        }
    }

    public void ZAy(GEA gea) {
        this.gMv = gea;
    }

    public void ZAy(ZAy.C0063ZAy c0063ZAy) {
        if (c0063ZAy == null) {
            return;
        }
        this.EQP.setShape(0);
        this.EQP.setOrientation(c0063ZAy.ZAy);
        if (Build.VERSION.SDK_INT >= 29) {
            this.EQP.setColors(c0063ZAy.ed, c0063ZAy.JXf);
        } else {
            this.EQP.setColors(c0063ZAy.ed);
        }
        qld();
        iXK();
        this.ys.setBackground(this.EQP);
    }

    public boolean ed(int i7) {
        Map<Integer, TH> map = this.RUe;
        return map != null && map.containsKey(Integer.valueOf(i7));
    }

    public void JXf(JSONObject jSONObject) {
        this.JXf = jSONObject;
    }

    public JXf<T> ed(String str) {
        if (TextUtils.isEmpty(this.QgL) || !TextUtils.equals(this.QgL, str)) {
            return null;
        }
        return this;
    }

    public JXf<T> JXf(String str) {
        if (cMH(str) != null) {
            return this;
        }
        return null;
    }

    public void ed(String str, String str2) {
        if (TextUtils.isEmpty(str2) || this.RUe == null) {
            return;
        }
        try {
            int iZAy = bzE.ZAy(str).ZAy();
            TH th = new TH();
            th.ZAy(iZAy);
            th.ZAy(this);
            JSONObject jSONObject = new JSONObject(str2);
            if (iZAy == 3) {
                try {
                    this.HhT = Float.parseFloat(com.bytedance.adsdk.ugeno.JXf.ed.ZAy(jSONObject.optString("shakeAmplitude"), this.f17235pc));
                } catch (NumberFormatException unused) {
                    this.HhT = 12.0f;
                }
            }
            if (!(this.gMv instanceof com.bytedance.adsdk.ugeno.core.ZAy.ed)) {
                ZAy(iZAy, jSONObject, th);
                return;
            }
            throw null;
        } catch (JSONException unused2) {
        }
    }

    public void pc(int i7) {
        this.EQP.setShape(0);
        this.EQP.setColor(i7);
        qld();
        iXK();
        this.ys.setBackground(this.EQP);
    }

    public void ZAy(Drawable drawable) {
        this.ys.setBackground(drawable);
    }

    public void ZAy(ViewGroup.LayoutParams layoutParams) {
        T t10 = this.ys;
        if (t10 != null) {
            t10.setLayoutParams(layoutParams);
        }
        this.nEt = layoutParams;
    }

    public void ZAy(boolean z3, boolean z7) {
        if (this.ys != null) {
            ZAy(this.nEt);
            if (z3) {
                ys((int) this.TH);
            }
            if (z7) {
                HFI((int) this.bzE);
            }
        }
    }

    public JXf<T> pc(String str) {
        return ZAy(str);
    }

    public void ZAy(qQ.ZAy zAy) {
        this.CjQ = zAy;
    }

    @Override // com.bytedance.adsdk.ugeno.pc
    public void ed(Canvas canvas) {
        if (this instanceof ZAy) {
            com.bytedance.adsdk.ugeno.ZAy.ZAy zAy = this.cA;
            if (zAy != null) {
                zAy.ed(canvas);
            }
            com.bytedance.adsdk.ugeno.ZAy.HFI hfi = this.Re;
            if (hfi != null) {
                hfi.ed(canvas);
            }
        }
    }

    public JXf<T> ZAy(String str) {
        if (TextUtils.isEmpty(this.par) || !TextUtils.equals(this.par, str)) {
            return null;
        }
        return this;
    }

    public void ZAy(boolean z3) {
        this.cMH = z3;
    }

    public void ZAy(ZAy zAy) {
        this.HFI = zAy;
    }

    public void ZAy(par parVar) {
        this.JEb = parVar;
    }

    public void ZAy(CjQ cjQ) {
        this.pf = cjQ;
    }

    @Override // com.bytedance.adsdk.ugeno.pc
    public void ed(int i7, int i9, int i10, int i11) {
        cMH cmh = this.as;
        if (cmh != null) {
            cmh.ZAy(i7, i9);
        }
        com.bytedance.adsdk.ugeno.ZAy.ZAy zAy = this.cA;
        if (zAy != null) {
            zAy.ZAy(i7, i9);
        }
        com.bytedance.adsdk.ugeno.ZAy.HFI hfi = this.Re;
        if (hfi != null) {
            hfi.ZAy(i7, i9);
        }
    }

    public void ZAy(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
        }
        str.getClass();
        switch (str) {
            case "clickable":
                this.Pq = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, true);
                break;
            case "onRenderSuccess":
            case "onDelay":
            case "onShake":
            case "onSlide":
            case "onTimer":
            case "onTwist":
            case "onDown":
            case "onTap":
            case "onLoadMore":
            case "onExposure":
            case "onAnimation":
            case "onPullToRefresh":
            case "onScroll":
            case "onLongTap":
                ed(str, str2);
                break;
            case "translateX":
                this.ZAy = true;
                this.ju = com.bytedance.adsdk.ugeno.qQ.CjQ.ZAy(this.ed, com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 0.0f));
                break;
            case "translateY":
                this.JJJ = true;
                this.jPh = com.bytedance.adsdk.ugeno.qQ.CjQ.ZAy(this.ed, com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 0.0f));
                break;
            case "paddingLeft":
                this.uH = com.bytedance.adsdk.ugeno.qQ.CjQ.ZAy(this.ed, str2);
                this.ms = true;
                break;
            case "minWidth":
                this.VN = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 0.0f);
                break;
            case "background":
            case "backgroundColor":
                if (com.bytedance.adsdk.ugeno.qQ.ZAy.JXf(str2)) {
                    this.ocr = true;
                    this.Tw = com.bytedance.adsdk.ugeno.qQ.ZAy.ed(str2);
                    break;
                } else {
                    this.OB = com.bytedance.adsdk.ugeno.qQ.ZAy.ZAy(str2, 0);
                    this.ocr = false;
                    break;
                }
                break;
            case "events":
                this.nsT = JEb.ZAy(this, str2);
                break;
            case "opacity":
                this.Zj = true;
                this.MG = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 1.0f);
                break;
            case "borderTopLeftRadius":
                this.Zv = com.bytedance.adsdk.ugeno.qQ.CjQ.ZAy(this.ed, str2);
                this.Dh = true;
                break;
            case "height":
                if (TextUtils.equals(str2, "match_parent")) {
                    this.bzE = -1.0f;
                } else if (TextUtils.equals(str2, "wrap_content")) {
                    this.bzE = -2.0f;
                } else {
                    this.bzE = com.bytedance.adsdk.ugeno.qQ.CjQ.ZAy(this.ed, str2);
                }
                this.UK = true;
                break;
            case "margin":
                this.GEA = com.bytedance.adsdk.ugeno.qQ.CjQ.ZAy(this.ed, str2);
                break;
            case "marginTop":
                this.YF = com.bytedance.adsdk.ugeno.qQ.CjQ.ZAy(this.ed, str2);
                this.ycf = true;
                break;
            case "backgroundDrawable":
            case "backgroundImage":
                this.pOH = str2;
                break;
            case "rotate":
                this.tnr = true;
                this.TGa = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 0.0f);
                break;
            case "scaleX":
                this.DE = true;
                this.Gse = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 0.0f);
                break;
            case "scaleY":
                this.NfI = true;
                this.Yh = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 0.0f);
                break;
            case "padding":
                this.Vgq = com.bytedance.adsdk.ugeno.qQ.CjQ.ZAy(this.ed, str2);
                this.gp = true;
                break;
            case "triggerFunc":
                this.CyS = str2;
                break;
            case "marginBottom":
                this.blP = com.bytedance.adsdk.ugeno.qQ.CjQ.ZAy(this.ed, str2);
                this.zJF = true;
                break;
            case "minHeight":
                this.nZD = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 0.0f);
                break;
            case "id":
                this.par = str2;
                break;
            case "i18n":
                this.INq = com.bytedance.adsdk.ugeno.qQ.ed.ZAy(str2, (JSONObject) null);
                break;
            case "name":
                this.QgL = str2;
                break;
            case "backgroundImageBlur":
                float fZAy = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 0.0f);
                this.NK = fZAy;
                if (fZAy > 0.0f) {
                    this.bE = true;
                    break;
                }
                break;
            case "paddingTop":
                this.lU = com.bytedance.adsdk.ugeno.qQ.CjQ.ZAy(this.ed, str2);
                this.SEt = true;
                break;
            case "click":
                this.Mr = str2;
                break;
            case "ratio":
                this.zEM = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 0.0f);
                break;
            case "scale":
                this.DE = true;
                this.NfI = true;
                float[] fArrJXf = com.bytedance.adsdk.ugeno.ZAy.pc.JXf(str2);
                this.Gse = fArrJXf[0];
                this.Yh = fArrJXf[1];
                break;
            case "width":
                if (TextUtils.equals(str2, "match_parent")) {
                    this.TH = -1.0f;
                } else if (TextUtils.equals(str2, "wrap_content")) {
                    this.TH = -2.0f;
                } else {
                    this.TH = com.bytedance.adsdk.ugeno.qQ.CjQ.ZAy(this.ed, str2);
                }
                this.VR = true;
                break;
            case "paddingBottom":
                this.RMZ = com.bytedance.adsdk.ugeno.qQ.CjQ.ZAy(this.ed, str2);
                this.Dvk = true;
                break;
            case "animations":
                List<com.bytedance.adsdk.ugeno.ZAy.JXf> listZAy = com.bytedance.adsdk.ugeno.ZAy.pc.ZAy(str2, this.f17235pc);
                if (listZAy != null && !listZAy.isEmpty()) {
                    this.Re = new com.bytedance.adsdk.ugeno.ZAy.HFI(this.ed, this, listZAy);
                    break;
                }
                break;
            case "borderTopRightRadius":
                this.RW = com.bytedance.adsdk.ugeno.qQ.CjQ.ZAy(this.ed, str2);
                this.Al = true;
                break;
            case "overflow":
                this.Ds = QgL(str2);
                break;
            case "borderBottomLeftRadius":
                this.yZ = com.bytedance.adsdk.ugeno.qQ.CjQ.ZAy(this.ed, str2);
                this.iXK = true;
                break;
            case "borderBottomRightRadius":
                this.uk = com.bytedance.adsdk.ugeno.qQ.CjQ.ZAy(this.ed, str2);
                this.qld = true;
                break;
            case "paddingRight":
                this.Ztl = com.bytedance.adsdk.ugeno.qQ.CjQ.ZAy(this.ed, str2);
                this.uBq = true;
                break;
            case "borderColor":
                this.Zei = com.bytedance.adsdk.ugeno.qQ.ZAy.ZAy(str2);
                break;
            case "borderStyle":
                this.gon = str2;
                break;
            case "borderWidth":
                this.bkN = com.bytedance.adsdk.ugeno.qQ.CjQ.ZAy(this.ed, str2);
                break;
            case "marginRight":
                this.uLe = com.bytedance.adsdk.ugeno.qQ.CjQ.ZAy(this.ed, str2);
                this.hjQ = true;
                break;
            case "translate":
                this.ZAy = true;
                this.JJJ = true;
                float[] fArrJXf2 = com.bytedance.adsdk.ugeno.ZAy.pc.JXf(str2);
                this.ju = com.bytedance.adsdk.ugeno.qQ.CjQ.ZAy(this.ed, fArrJXf2[0]);
                this.jPh = com.bytedance.adsdk.ugeno.qQ.CjQ.ZAy(this.ed, fArrJXf2[1]);
                break;
            case "animation":
                try {
                    this.cA = new com.bytedance.adsdk.ugeno.ZAy.ZAy(this.ed, this, com.bytedance.adsdk.ugeno.ZAy.pc.ZAy(new JSONObject(str2), this.f17235pc));
                    break;
                } catch (JSONException unused) {
                    return;
                }
                break;
            case "animatorSet":
                this.Jve = com.bytedance.adsdk.ugeno.core.ZAy.ZAy(str2, this);
                break;
            case "backgroundScale":
                this.Bc = true;
                this.DZJ = par(str2);
                break;
            case "borderRadius":
                this.XC = com.bytedance.adsdk.ugeno.qQ.CjQ.ZAy(this.ed, str2);
                break;
            case "rotateX":
                this.JA = true;
                this.igG = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 0.0f);
                break;
            case "rotateY":
                this.gK = true;
                this.qzz = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 0.0f);
                break;
            case "rotateZ":
                this.pNG = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 0.0f);
                break;
            case "disable":
                this.Ey = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, false);
                break;
            case "visibility":
                if (TextUtils.equals("visible", str2)) {
                    this.mtK = 0;
                } else if (TextUtils.equals("invisible", str2)) {
                    this.mtK = 4;
                } else if (TextUtils.equals("gone", str2) || TextUtils.equals("hidden", str2)) {
                    this.mtK = 8;
                }
                this.ys.setVisibility(this.mtK);
                break;
            case "marginLeft":
                this.NJ = com.bytedance.adsdk.ugeno.qQ.CjQ.ZAy(this.ed, str2);
                this.lw = true;
                break;
            case "availability":
                this.f17234Ka = !TextUtils.equals(str2, "unavailable");
                break;
        }
    }

    public JXf ed(JXf jXf) {
        return (jXf.ms() == null && (jXf instanceof ZAy)) ? jXf : ed(jXf.ms());
    }

    @Deprecated
    public void ZAy(int i7, JSONObject jSONObject, TH th) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("success");
        if (jSONObjectOptJSONObject != null) {
            TH th2 = new TH();
            th2.ZAy(jSONObjectOptJSONObject);
            th2.ZAy(this);
            th.ZAy(th2);
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("fail");
        if (jSONObjectOptJSONObject2 != null) {
            TH th3 = new TH();
            th3.ZAy(jSONObjectOptJSONObject2);
            th3.ZAy(this);
            th.ed(th3);
        }
        th.ZAy(jSONObject);
        this.RUe.put(Integer.valueOf(i7), th);
    }

    @Override // com.bytedance.adsdk.ugeno.pc
    public int[] ZAy(int i7, int i9) {
        if (this.zEM > 0.0f) {
            if (this.VR) {
                int size = View.MeasureSpec.getSize(i7);
                float f5 = this.zEM;
                if (f5 != 0.0f) {
                    i9 = View.MeasureSpec.makeMeasureSpec((int) (size / f5), 1073741824);
                }
            } else if (this.UK) {
                int size2 = View.MeasureSpec.getSize(i9);
                float f10 = this.zEM;
                if (f10 != 0.0f) {
                    i7 = View.MeasureSpec.makeMeasureSpec((int) (size2 * f10), 1073741824);
                }
            }
        }
        if (this.BVN != null && !this.sl) {
            this.sl = true;
        }
        return new int[]{i7, i9};
    }

    @Override // com.bytedance.adsdk.ugeno.pc
    public void ZAy(int i7, int i9, int i10, int i11) {
        if (this.BVN == null || this.dsM) {
            return;
        }
        this.dsM = true;
    }

    @Override // com.bytedance.adsdk.ugeno.pc
    public void ZAy(Canvas canvas, IAnimation iAnimation) {
        cMH cmh = this.as;
        if (cmh != null) {
            cmh.ZAy(canvas, iAnimation);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.pc
    public void ZAy(Canvas canvas) {
        if (this instanceof ZAy) {
            return;
        }
        com.bytedance.adsdk.ugeno.ZAy.ZAy zAy = this.cA;
        if (zAy != null) {
            zAy.ZAy(canvas);
        }
        com.bytedance.adsdk.ugeno.ZAy.HFI hfi = this.Re;
        if (hfi != null) {
            hfi.ZAy(canvas);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.GEA.ed
    public void ZAy(TH th) {
        ZAy<ViewGroup> zAy;
        JXf<T> jXfPc;
        if (th == null || th.JXf() == null || !TextUtils.equals(th.JXf().optString("type"), "onDismiss")) {
            return;
        }
        String strOptString = th.JXf().optString("nodeId");
        JXf(8);
        this.qQ = (ZAy) ed(this);
        if (TextUtils.isEmpty(strOptString) || (zAy = this.qQ) == null || (jXfPc = zAy.pc(strOptString)) == null) {
            return;
        }
        jXfPc.JXf(8);
    }

    public void ZAy(com.bytedance.adsdk.ugeno.pc.ZAy.ZAy zAy) {
        this.ae = zAy;
    }

    public void ZAy(String str, Object... objArr) {
        List<com.bytedance.adsdk.ugeno.pc.pc.JXf> listJEb = JEb(str);
        if (listJEb == null || listJEb.isEmpty()) {
            return;
        }
        for (com.bytedance.adsdk.ugeno.pc.pc.JXf jXf : listJEb) {
            jXf.ZAy(this.nsT);
            jXf.ZAy(objArr);
        }
    }

    public void ZAy(com.bytedance.adsdk.ugeno.core.ys ysVar) {
        JEb jEb = this.nsT;
        if (jEb != null) {
            jEb.ZAy(ysVar);
        }
    }

    public void ZAy(com.bytedance.adsdk.ugeno.core.HFI hfi) {
        this.bhT = hfi;
    }
}
