package com.bytedance.sdk.openadsdk.core.cMH.HFI;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.adsdk.ugeno.core.GEA;
import com.bytedance.adsdk.ugeno.core.NJ;
import com.bytedance.adsdk.ugeno.core.QgL;
import com.bytedance.adsdk.ugeno.pc.HFI;
import com.bytedance.sdk.component.adexpress.ed.CjQ;
import com.bytedance.sdk.component.adexpress.ed.bzE;
import com.bytedance.sdk.openadsdk.core.CjQ.VN;
import com.bytedance.sdk.openadsdk.core.ed.JXf;
import com.bytedance.sdk.openadsdk.core.model.NJ;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.settings.TH;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.kuaishou.weapon.p0.t;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class JXf implements GEA, NJ, com.bytedance.sdk.component.adexpress.dynamic.pc, com.bytedance.sdk.component.adexpress.ed.pc<View> {
    private static float RMZ = 0.0f;
    private static long Ztl = 0;
    private static float gp = 0.0f;
    private static float lU = 0.0f;
    private static float ms = 0.0f;
    protected static int nZD = 24;
    protected CjQ CjQ;
    protected float GEA;
    protected ZAy HFI;
    protected com.bytedance.sdk.openadsdk.core.CjQ.GEA JEb;
    protected com.bytedance.adsdk.ugeno.ed.JXf<View> JXf;
    protected float NJ;
    protected com.bytedance.adsdk.ugeno.ed.JXf QgL;
    private VN SEt;
    protected com.bytedance.adsdk.ugeno.ed.JXf TH;
    private com.bytedance.sdk.component.adexpress.ed.qQ Vgq;
    protected long YF;
    protected QgL ZAy;
    protected long blP;
    protected float bzE;
    protected bzE cMH;
    protected Context ed;
    protected String hjQ;
    protected WeakReference<View> lw;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    protected JSONObject f18507pc;
    protected FrameLayout qQ;
    private pc uBq;
    private final boolean uH;
    protected float uLe;
    protected hjQ ys;
    protected JSONObject zJF;
    protected boolean VN = true;
    public SparseArray<JXf.ZAy> ycf = new SparseArray<>();
    private String Dvk = "";
    private final com.bytedance.sdk.component.CjQ.CjQ OB = new com.bytedance.sdk.component.CjQ.CjQ("ugen_render_template") { // from class: com.bytedance.sdk.openadsdk.core.cMH.HFI.JXf.1
        @Override // java.lang.Runnable
        public void run() {
            JXf jXf = JXf.this;
            jXf.f18507pc = jXf.ZAy();
            if (JXf.this.SEt != null) {
                JXf jXf2 = JXf.this;
                jXf2.Dvk = jXf2.SEt.getUgenTemplateErrorReason();
            } else {
                JXf.this.Dvk = "expressView is null";
            }
            com.bytedance.sdk.openadsdk.core.bzE.JXf().post(JXf.this.pOH);
        }
    };
    private final Runnable pOH = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.cMH.HFI.JXf.2
        @Override // java.lang.Runnable
        public void run() {
            if (JXf.this.Vgq != null) {
                JXf jXf = JXf.this;
                jXf.ed(jXf.Vgq);
            }
        }
    };
    private boolean DZJ = false;
    protected AtomicBoolean par = new AtomicBoolean(false);

    static {
        if (uLe.ZAy() != null) {
            nZD = uLe.ed();
        }
    }

    public JXf(Context context, hjQ hjq, boolean z3, ZAy zAy, ViewGroup viewGroup) {
        this.ed = context;
        this.uH = z3;
        this.ZAy = new QgL(context);
        this.ys = hjq;
        this.HFI = zAy;
        this.qQ = new FrameLayout(context);
        if (viewGroup instanceof VN) {
            this.SEt = (VN) viewGroup;
        }
        this.hjQ = zAy.pc();
        JSONObject jSONObjectEd = ed();
        this.zJF = jSONObjectEd;
        this.uBq = new pc(this.ed, this.ys, this.hjQ, jSONObjectEd);
    }

    private void cMH() {
        com.bytedance.adsdk.ugeno.ed.JXf<T> jXfPc;
        if (this.JXf == null) {
            return;
        }
        if (this.ys.Hyx() && (jXfPc = this.JXf.pc("tvskip")) != 0) {
            jXfPc.JXf(8);
        }
        com.bytedance.adsdk.ugeno.ed.JXf<T> jXfPc2 = this.JXf.pc("skip");
        if (jXfPc2 != 0 && (jXfPc2 instanceof com.bytedance.adsdk.ugeno.JEb.pc.JXf)) {
            if (!TH.JA().TH(String.valueOf(this.ys.mwh())) || this.ys.iXK() == 5 || this.ys.iXK() == 6 || this.ys.uyq() == 3) {
                ((com.bytedance.adsdk.ugeno.JEb.pc.JXf) jXfPc2).QgL("local://tt_close_btn");
                jXfPc2.ed();
            }
        }
    }

    public com.bytedance.adsdk.ugeno.ed.JXf CjQ() {
        com.bytedance.adsdk.ugeno.ed.JXf<View> jXf = this.JXf;
        if (jXf == null) {
            return null;
        }
        return jXf.pc("video");
    }

    public com.bytedance.adsdk.ugeno.ed.JXf HFI() {
        com.bytedance.adsdk.ugeno.ed.JXf<View> jXf = this.JXf;
        if (jXf == null) {
            return null;
        }
        return jXf.ys("PlayableComponent");
    }

    public com.bytedance.adsdk.ugeno.ed.JXf JEb() {
        com.bytedance.adsdk.ugeno.ed.JXf<View> jXf = this.JXf;
        if (jXf == null) {
            return null;
        }
        return jXf.pc("feedback");
    }

    public void ZAy(long j, long j9) {
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.pc
    public void onvideoComplate() {
    }

    public int pc() {
        this.ZAy.ZAy((GEA) this);
        this.ZAy.ZAy((NJ) this);
        com.bytedance.adsdk.ugeno.ed.JXf<View> jXfZAy = this.ZAy.ZAy(this.f18507pc);
        this.JXf = jXfZAy;
        pc pcVar = this.uBq;
        if (pcVar != null && jXfZAy != null) {
            pcVar.ZAy(jXfZAy);
        }
        this.HFI.ms().ed();
        this.HFI.ms().JXf();
        this.ZAy.ed(this.zJF);
        return 0;
    }

    public com.bytedance.adsdk.ugeno.ed.JXf qQ() {
        return null;
    }

    public void setSoundMute(boolean z3) {
        com.bytedance.adsdk.ugeno.ed.JXf<T> jXfPc;
        com.bytedance.adsdk.ugeno.ed.JXf<View> jXf = this.JXf;
        if (jXf == null || (jXfPc = jXf.pc("mute")) == 0) {
            return;
        }
        if (z3) {
            ((com.bytedance.adsdk.ugeno.JEb.pc.JXf) jXfPc).QgL("local://tt_reward_full_mute");
        } else {
            ((com.bytedance.adsdk.ugeno.JEb.pc.JXf) jXfPc).QgL("local://tt_reward_full_unmute");
        }
        jXfPc.ed();
    }

    public void setTime(CharSequence charSequence, int i7, int i9, boolean z3) {
        if (this.JXf == null) {
            return;
        }
        boolean z7 = i7 == 1;
        ZAy(charSequence, z7, i9, z3);
        ed(charSequence, z7, i9, z3);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.pc
    public void setTimeUpdate(int i7) {
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.pc
    public View ys() {
        return this.qQ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed(com.bytedance.sdk.component.adexpress.ed.qQ qQVar) {
        this.HFI.ms().ZAy();
        if (this.f18507pc == null) {
            qQVar.ZAy(133, "ugen template is null real reason is " + this.Dvk);
            return;
        }
        if (this.zJF == null) {
            qQVar.ZAy(133, "ugen data is null");
            return;
        }
        int iPc = pc();
        if (this.ZAy.ZAy()) {
            List<String> listEd = this.ZAy.ed();
            if (listEd == null) {
                qQVar.ZAy(138, "unknow widget");
                return;
            }
            qQVar.ZAy(138, "unknow widget;" + listEd.toString());
            return;
        }
        if (iPc != 0) {
            qQVar.ZAy(iPc, "ugen render fail");
            return;
        }
        if (this.JXf == null) {
            qQVar.ZAy(138, "ugen render error");
            return;
        }
        ed edVar = new ed();
        this.cMH = edVar;
        edVar.ZAy(true);
        this.cMH.ZAy(JXf());
        setSoundMute(this.uH);
        cMH();
        com.bytedance.adsdk.ugeno.ed.JXf jXfCjQ = CjQ();
        this.QgL = jXfCjQ;
        if (jXfCjQ != null && (jXfCjQ instanceof com.bytedance.sdk.openadsdk.core.cMH.ed.pc.ed)) {
            ((ed) this.cMH).ZAy((FrameLayout) ((com.bytedance.sdk.openadsdk.core.cMH.ed.pc.ed) jXfCjQ).pc());
        }
        com.bytedance.adsdk.ugeno.ed.JXf jXfJEb = JEb();
        pc pcVar = this.uBq;
        if (pcVar != null) {
            pcVar.ZAy();
        }
        if (jXfJEb != null && jXfJEb.par() != null) {
            this.lw = new WeakReference<>(jXfJEb.par());
        }
        com.bytedance.adsdk.ugeno.ed.JXf jXfHFI = HFI();
        this.TH = jXfHFI;
        if (jXfHFI != null && (jXfHFI instanceof com.bytedance.adsdk.ugeno.JEb.ed.ed)) {
            ((ed) this.cMH).ed((FrameLayout) jXfHFI.par());
        }
        if (Ztl.JXf(this.ys)) {
            com.bytedance.adsdk.ugeno.ed.JXf jXfQQ = qQ();
            if (jXfQQ instanceof com.bytedance.sdk.openadsdk.core.cMH.ed.ed.ed) {
                ((ed) this.cMH).JXf(((com.bytedance.sdk.openadsdk.core.cMH.ed.ed.ed) jXfQQ).pc());
            }
        }
        int iDvk = this.JXf.Dvk();
        int iOB = this.JXf.OB();
        this.qQ.removeAllViews();
        this.qQ.addView(this.JXf.par(), new FrameLayout.LayoutParams(iDvk, iOB));
        float fLU = this.HFI.lU();
        float fRMZ = this.HFI.RMZ();
        float fEd = DZJ.ed(this.ed, fLU);
        float fEd2 = DZJ.ed(this.ed, fRMZ);
        if (JXf() != 7) {
            this.qQ.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        } else if (fRMZ <= 0.0f) {
            this.qQ.setLayoutParams(new FrameLayout.LayoutParams((int) fEd, -2));
        } else {
            this.qQ.setLayoutParams(new FrameLayout.LayoutParams((int) fEd, (int) fEd2));
        }
        if (fRMZ <= 0.0f || fLU <= 0.0f) {
            this.qQ.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            int iJXf = DZJ.JXf(this.ed, this.qQ.getMeasuredWidth());
            int iJXf2 = DZJ.JXf(this.ed, this.qQ.getMeasuredHeight());
            this.cMH.ZAy(iJXf);
            this.cMH.ed(iJXf2);
        } else {
            this.cMH.ZAy(fLU);
            this.cMH.ed(fRMZ);
        }
        if (this.par.get()) {
            qQVar.ZAy(137, "ugen render timeout");
        } else {
            this.ZAy.ZAy(this.JXf, "renderDidFinish", new Object[0]);
            qQVar.ZAy(this.qQ, this.cMH);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.pc
    public int JXf() {
        return this.ys.ju();
    }

    @Override // com.bytedance.adsdk.ugeno.core.GEA
    public void ZAy(com.bytedance.adsdk.ugeno.ed.JXf jXf, String str, HFI.ZAy zAy) {
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.pc
    public void ZAy(com.bytedance.sdk.component.adexpress.ed.qQ qQVar) {
        this.Vgq = qQVar;
        Dvk.ed(this.OB);
    }

    public JSONObject ZAy() {
        return this.HFI.JXf();
    }

    public void ZAy(boolean z3) {
        this.par.set(z3);
    }

    public void ZAy(CjQ cjQ) {
        this.CjQ = cjQ;
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.CjQ.GEA gea) {
        this.JEb = gea;
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.widget.ys ysVar) {
        pc pcVar = this.uBq;
        if (pcVar != null) {
            pcVar.ZAy(ysVar);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.GEA
    public void ZAy(com.bytedance.adsdk.ugeno.core.TH th, GEA.ed edVar, GEA.ZAy zAy) {
        if (th == null) {
            return;
        }
        if (th.ed() == 1 || th.ed() == 4) {
            ZAy(th);
        }
        if (th.ed() == 10) {
            ZAy(th.JXf());
        }
        if (edVar == null || th.pc() == null) {
            return;
        }
        edVar.ZAy(th.pc());
    }

    private void ZAy(JSONObject jSONObject) {
        com.bytedance.adsdk.ugeno.ed.JXf<T> jXfPc;
        if (this.JXf == null || jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("type");
        String strOptString2 = jSONObject.optString("nodeId");
        if (TextUtils.isEmpty(strOptString2) || (jXfPc = this.JXf.pc(strOptString2)) == 0) {
            return;
        }
        if (TextUtils.equals(strOptString, "onShow")) {
            jXfPc.JXf(0);
        } else if (TextUtils.equals(strOptString, "onDismiss")) {
            jXfPc.JXf(8);
        }
    }

    private void ZAy(com.bytedance.adsdk.ugeno.core.TH th) {
        JSONObject jSONObjectPc;
        boolean zZAy;
        int i7;
        String str;
        pc pcVar;
        pc pcVar2;
        pc pcVar3;
        int i9 = 5;
        boolean z3 = true;
        if (this.CjQ == null) {
            return;
        }
        String strOptString = th.JXf().optString("type");
        if ("swiperLeft".equals(strOptString) && (pcVar3 = this.uBq) != null) {
            pcVar3.ed();
            return;
        }
        if ("swiperRight".equals(strOptString) && (pcVar2 = this.uBq) != null) {
            pcVar2.JXf();
            return;
        }
        if (!"swiperClick".equals(strOptString) || (pcVar = this.uBq) == null) {
            jSONObjectPc = null;
            zZAy = false;
            i7 = 0;
        } else {
            zZAy = pcVar.ZAy(th);
            jSONObjectPc = this.uBq.pc();
            i7 = 2;
        }
        strOptString.getClass();
        switch (strOptString) {
            case "privacy":
                i9 = 7;
                break;
            case "feedback":
                i9 = 3;
                break;
            case "mute":
                break;
            case "skip":
                i9 = 6;
                break;
            case "video":
                i9 = 4;
                break;
            case "creative":
                i9 = 2;
                break;
            default:
                i9 = i7;
                break;
        }
        com.bytedance.adsdk.ugeno.ed.JXf jXfZAy = th.ZAy();
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        WeakReference<View> weakReference = this.lw;
        if (weakReference != null) {
            int[] iArrZAy = DZJ.ZAy(weakReference.get());
            if (iArrZAy != null) {
                iArr = iArrZAy;
            }
            int[] iArrJXf = DZJ.JXf(this.lw.get());
            if (iArrJXf != null) {
                iArr2 = iArrJXf;
            }
        }
        NJ.ZAy ZAy = new NJ.ZAy().pc(this.bzE).JXf(this.GEA).ed(this.NJ).ZAy(this.uLe).ed(this.YF).ZAy(this.blP).pc(iArr[0]).ys(iArr[1]).HFI(iArr2[0]).qQ(iArr2[1]).ZAy(this.ycf);
        if (th.ed() == 1 && !this.VN) {
            z3 = false;
        }
        NJ.ZAy ZAy2 = ZAy.ZAy(z3);
        if (jXfZAy == null) {
            str = "";
        } else {
            str = jXfZAy.SEt() + "_" + jXfZAy.uBq();
        }
        this.CjQ.ZAy(th.ZAy().par(), i9, ZAy2.ZAy(str).ed(zZAy).ed(jSONObjectPc).ZAy());
    }

    public JSONObject ed() {
        return this.HFI.gp();
    }

    private void ed(CharSequence charSequence, boolean z3, int i7, boolean z7) {
        com.bytedance.adsdk.ugeno.ed.JXf<T> jXfPc;
        View viewPar;
        com.bytedance.adsdk.ugeno.ed.JXf<View> jXf = this.JXf;
        if (jXf == null || (jXfPc = jXf.pc("skip")) == 0 || (viewPar = jXfPc.par()) == null) {
            return;
        }
        int i9 = 0;
        if (!z3 && !z7) {
            i9 = 8;
        }
        viewPar.setVisibility(i9);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00af  */
    @Override // com.bytedance.adsdk.ugeno.core.NJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ZAy(com.bytedance.adsdk.ugeno.ed.JXf r12, android.view.MotionEvent r13) {
        /*
            Method dump skipped, instruction units count: 245
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.cMH.HFI.JXf.ZAy(com.bytedance.adsdk.ugeno.ed.JXf, android.view.MotionEvent):void");
    }

    private void ZAy(CharSequence charSequence, boolean z3, int i7, boolean z7) {
        com.bytedance.adsdk.ugeno.ed.JXf<T> jXfPc;
        int i9;
        com.bytedance.adsdk.ugeno.ed.JXf<View> jXf = this.JXf;
        if (jXf == null || (jXfPc = jXf.pc("countdown")) == 0) {
            return;
        }
        View viewPar = jXfPc.par();
        if (viewPar instanceof TextView) {
            try {
                i9 = Integer.parseInt((String) charSequence);
            } catch (Exception unused) {
                com.bytedance.sdk.component.utils.VN.JXf("UGenRender", "parse duration exception", charSequence);
                i9 = 0;
            }
            if (!z7 && i9 > 0 && !this.DZJ) {
                viewPar.setVisibility(0);
                if (!z3 && this.HFI.ZAy() && com.bytedance.sdk.component.adexpress.pc.HFI.ed(this.HFI.pc())) {
                    ((TextView) viewPar).setText(String.format(com.bytedance.sdk.component.utils.hjQ.ZAy(com.bytedance.sdk.component.adexpress.pc.ZAy(), "tt_reward_full_skip"), Integer.valueOf(i7)));
                    return;
                }
                if (!"open_ad".equals(this.HFI.pc()) && this.HFI.ZAy()) {
                    this.DZJ = true;
                    viewPar.setVisibility(8);
                    return;
                } else {
                    ((TextView) viewPar).setText(((Object) charSequence) + t.f21490g);
                    return;
                }
            }
            viewPar.setVisibility(8);
        }
    }
}
