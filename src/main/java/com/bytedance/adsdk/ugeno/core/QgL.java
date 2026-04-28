package com.bytedance.adsdk.ugeno.core;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.bytedance.adsdk.ugeno.core.qQ;
import com.bytedance.adsdk.ugeno.ed.ZAy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class QgL {
    private qQ CjQ;
    private List<String> GEA;
    private YF HFI;
    private String JEb;
    private com.bytedance.adsdk.ugeno.ed.JXf<View> JXf;
    private ys NJ;
    private com.bytedance.adsdk.ugeno.pc.ZAy.ZAy TH;
    private float YF;
    private Context ZAy;
    private JEb blP;
    private boolean bzE;
    private par cMH;
    private JSONObject ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private CjQ f17221pc;
    private NJ qQ;
    private float uLe;
    private GEA ys;
    private boolean par = true;
    private boolean QgL = false;

    public QgL(Context context) {
        this.ZAy = context;
    }

    public void ZAy(String str, par parVar) {
        this.cMH = parVar;
        this.JEb = str;
        if (parVar != null) {
            this.ed = parVar.ZAy();
        }
    }

    public com.bytedance.adsdk.ugeno.ed.JXf<View> ed(qQ.ZAy zAy, com.bytedance.adsdk.ugeno.ed.JXf<View> jXf) {
        List<qQ.ZAy> listJXf;
        ZAy.C0061ZAy c0061ZAyCMH = null;
        if (!qQ.pc(zAy)) {
            return null;
        }
        String strJXf = zAy.JXf();
        ed edVarZAy = pc.ZAy(strJXf);
        if (edVarZAy == null) {
            Log.d("UGTemplateEngine", "not found component ".concat(String.valueOf(strJXf)));
            this.bzE = true;
            if (this.GEA == null) {
                this.GEA = new ArrayList();
            }
            this.GEA.add(strJXf);
            return null;
        }
        com.bytedance.adsdk.ugeno.ed.JXf jXfZAy = edVarZAy.ZAy(this.ZAy);
        if (jXfZAy == null) {
            return null;
        }
        jXfZAy.qQ(com.bytedance.adsdk.ugeno.JXf.ed.ZAy(zAy.ZAy(), this.ed));
        jXfZAy.CjQ(strJXf);
        jXfZAy.JXf(zAy.pc());
        jXfZAy.ZAy(zAy);
        jXfZAy.ZAy(this.cMH);
        if (jXf instanceof com.bytedance.adsdk.ugeno.ed.ZAy) {
            com.bytedance.adsdk.ugeno.ed.ZAy zAy2 = (com.bytedance.adsdk.ugeno.ed.ZAy) jXf;
            jXfZAy.ZAy(zAy2);
            c0061ZAyCMH = zAy2.cMH();
        }
        Iterator<String> itKeys = zAy.pc().keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strZAy = com.bytedance.adsdk.ugeno.JXf.ed.ZAy(zAy.pc().optString(next), this.ed);
            jXfZAy.ZAy(next, strZAy);
            if (c0061ZAyCMH != null) {
                c0061ZAyCMH.ZAy(this.ZAy, next, strZAy);
            }
        }
        if (jXfZAy instanceof com.bytedance.adsdk.ugeno.ed.ZAy) {
            List<qQ.ZAy> listYs = zAy.ys();
            if (listYs == null || listYs.size() <= 0) {
                if (TextUtils.equals(jXfZAy.SEt(), "RecyclerLayout") && (listJXf = this.CjQ.JXf()) != null && listJXf.size() > 0) {
                    Iterator<qQ.ZAy> it = listJXf.iterator();
                    while (it.hasNext()) {
                        com.bytedance.adsdk.ugeno.ed.JXf<View> jXfEd = ed(it.next(), jXfZAy);
                        if (jXfEd != null && jXfEd.pOH()) {
                            ((com.bytedance.adsdk.ugeno.ed.ZAy) jXfZAy).ZAy(jXfEd);
                        }
                    }
                }
                return jXfZAy;
            }
            if (TextUtils.equals(jXfZAy.SEt(), "Swiper") && listYs.size() != 1) {
                Log.e("UGTemplateEngine", "Swiper must be only one widget");
            }
            Iterator<qQ.ZAy> it2 = listYs.iterator();
            while (it2.hasNext()) {
                com.bytedance.adsdk.ugeno.ed.JXf<View> jXfEd2 = ed(it2.next(), jXfZAy);
                if (jXfEd2 != null && jXfEd2.pOH()) {
                    ((com.bytedance.adsdk.ugeno.ed.ZAy) jXfZAy).ZAy(jXfEd2);
                }
            }
        }
        if (c0061ZAyCMH != null) {
            jXfZAy.ZAy(c0061ZAyCMH.ZAy());
        }
        this.JXf = jXfZAy;
        return jXfZAy;
    }

    public com.bytedance.adsdk.ugeno.ed.JXf<View> ZAy(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        this.ed = jSONObject2;
        YF yf = this.HFI;
        if (yf != null) {
            yf.ZAy();
        }
        qQ qQVar = new qQ(jSONObject, jSONObject2, jSONObject3);
        this.CjQ = qQVar;
        qQVar.ZAy(this.uLe, this.YF);
        this.TH = new com.bytedance.adsdk.ugeno.pc.ZAy.ZAy();
        if (!(this.ys instanceof com.bytedance.adsdk.ugeno.core.ZAy.ed)) {
            this.JXf = ZAy(this.CjQ.ZAy(), (com.bytedance.adsdk.ugeno.ed.JXf<View>) null);
            if (this.blP == null) {
                YF yf2 = this.HFI;
                if (yf2 != null) {
                    yf2.ed();
                    this.JXf.ZAy(this.HFI);
                    this.HFI.JXf();
                }
                ZAy(this.JXf);
                if (this.HFI != null) {
                    uLe ule = new uLe();
                    ule.ZAy(0);
                    ule.ZAy(this.JXf);
                    this.HFI.ZAy(ule);
                }
                return this.JXf;
            }
            throw null;
        }
        this.CjQ.ed();
        throw null;
    }

    public com.bytedance.adsdk.ugeno.ed.JXf<View> ZAy(qQ.ZAy zAy, JSONObject jSONObject, JSONObject jSONObject2) {
        this.ed = jSONObject;
        YF yf = this.HFI;
        if (yf != null) {
            yf.ZAy();
        }
        this.TH = new com.bytedance.adsdk.ugeno.pc.ZAy.ZAy();
        if (!(this.ys instanceof com.bytedance.adsdk.ugeno.core.ZAy.ed)) {
            this.JXf = ZAy(zAy, (com.bytedance.adsdk.ugeno.ed.JXf<View>) null);
            YF yf2 = this.HFI;
            if (yf2 != null) {
                yf2.ed();
                this.JXf.ZAy(this.HFI);
            }
            ZAy(this.JXf);
            return this.JXf;
        }
        throw null;
    }

    public com.bytedance.adsdk.ugeno.ed.JXf<View> ZAy(qQ.ZAy zAy, com.bytedance.adsdk.ugeno.ed.JXf<View> jXf) {
        ZAy.C0061ZAy c0061ZAyCMH;
        List<qQ.ZAy> listJXf;
        if (!qQ.pc(zAy)) {
            return null;
        }
        String strJXf = zAy.JXf();
        ed edVarZAy = pc.ZAy(strJXf);
        ed edVar = edVarZAy;
        if (edVarZAy == null) {
            this.bzE = true;
            if (this.GEA == null) {
                this.GEA = new ArrayList();
            }
            this.GEA.add(strJXf);
            strJXf = "View";
            zAy.ZAy("View");
            ed edVarZAy2 = pc.ZAy("View");
            Log.d("UGTemplateEngine", "unknown component; use view widget");
            edVar = edVarZAy2;
            if (edVarZAy2 == null) {
                Log.d("UGTemplateEngine", "not found component ".concat("View"));
                return null;
            }
        }
        com.bytedance.adsdk.ugeno.ed.JXf jXfZAy = edVar.ZAy(this.ZAy);
        if (jXfZAy == null) {
            return null;
        }
        JSONObject jSONObjectPc = zAy.pc();
        jXfZAy.qQ(com.bytedance.adsdk.ugeno.JXf.ed.ZAy(zAy.ZAy(), this.ed));
        jXfZAy.CjQ(strJXf);
        jXfZAy.JXf(jSONObjectPc);
        jXfZAy.ZAy(zAy);
        jXfZAy.ed(this.ed);
        qQ qQVar = this.CjQ;
        if (qQVar == null) {
            jXfZAy.ZAy(true);
        } else {
            jXfZAy.ZAy(qQVar.pc());
        }
        jXfZAy.ZAy(this.cMH);
        jXfZAy.ZAy(this.TH);
        Iterator<String> itKeys = jSONObjectPc.keys();
        if (jXf instanceof com.bytedance.adsdk.ugeno.ed.ZAy) {
            com.bytedance.adsdk.ugeno.ed.ZAy zAy2 = (com.bytedance.adsdk.ugeno.ed.ZAy) jXf;
            c0061ZAyCMH = zAy2.cMH();
            jXfZAy.ZAy(zAy2);
        } else {
            c0061ZAyCMH = null;
        }
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strZAy = com.bytedance.adsdk.ugeno.JXf.ed.ZAy(jSONObjectPc.optString(next), this.ed);
            jXfZAy.ZAy(next, strZAy);
            if (this.blP != null) {
                throw null;
            }
            if (c0061ZAyCMH != null) {
                c0061ZAyCMH.ZAy(this.ZAy, next, strZAy);
            }
        }
        if (c0061ZAyCMH != null) {
            jXfZAy.ZAy(c0061ZAyCMH.ZAy());
        }
        if (jXfZAy instanceof com.bytedance.adsdk.ugeno.ed.ZAy) {
            List<qQ.ZAy> listYs = zAy.ys();
            if (listYs != null && listYs.size() > 0) {
                if (TextUtils.equals(jXfZAy.SEt(), "Swiper") && listYs.size() != 1) {
                    Log.e("UGTemplateEngine", "Swiper must be only one widget");
                }
                try {
                    Collections.sort(listYs, new Comparator<qQ.ZAy>() { // from class: com.bytedance.adsdk.ugeno.core.QgL.1
                        @Override // java.util.Comparator
                        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
                        public int compare(qQ.ZAy zAy3, qQ.ZAy zAy4) {
                            return zAy3.pc().optInt("order", 0) - zAy4.pc().optInt("order", 0);
                        }
                    });
                } catch (Throwable unused) {
                }
                Iterator<qQ.ZAy> it = listYs.iterator();
                while (it.hasNext()) {
                    com.bytedance.adsdk.ugeno.ed.JXf<View> jXfZAy2 = ZAy(it.next(), (com.bytedance.adsdk.ugeno.ed.JXf<View>) jXfZAy);
                    if (jXfZAy2 != null && !jXfZAy2.Dh()) {
                        ((com.bytedance.adsdk.ugeno.ed.ZAy) jXfZAy).ZAy(jXfZAy2, jXfZAy2.lU());
                    }
                }
            } else {
                if (TextUtils.equals(jXfZAy.SEt(), "RecyclerLayout") && (listJXf = this.CjQ.JXf()) != null && listJXf.size() > 0) {
                    Iterator<qQ.ZAy> it2 = listJXf.iterator();
                    while (it2.hasNext()) {
                        com.bytedance.adsdk.ugeno.ed.JXf<View> jXfZAy3 = ZAy(it2.next(), (com.bytedance.adsdk.ugeno.ed.JXf<View>) jXfZAy);
                        if (jXfZAy3 != null && jXfZAy3.pOH()) {
                            ((com.bytedance.adsdk.ugeno.ed.ZAy) jXfZAy).ZAy(jXfZAy3);
                        }
                    }
                }
                return jXfZAy;
            }
        }
        this.JXf = jXfZAy;
        return jXfZAy;
    }

    public void ed(JSONObject jSONObject) {
        YF yf = this.HFI;
        if (yf != null) {
            yf.JXf();
        }
        this.ed = jSONObject;
        ZAy(this.JXf, jSONObject);
        ZAy(this.JXf);
        if (this.HFI != null) {
            uLe ule = new uLe();
            ule.ZAy(0);
            ule.ZAy(this.JXf);
            this.HFI.ZAy(ule);
        }
    }

    private void ed(com.bytedance.adsdk.ugeno.ed.JXf jXf) {
        try {
            if (!jXf.gp() || jXf.RMZ() == null || jXf.RMZ().HFI() == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("i18n", jXf.RMZ().HFI());
            this.ed.put("xNode", jSONObject);
        } catch (Exception unused) {
        }
    }

    public List<String> ed() {
        return this.GEA;
    }

    public com.bytedance.adsdk.ugeno.ed.JXf<View> ZAy(JSONObject jSONObject) {
        YF yf = this.HFI;
        if (yf != null) {
            yf.ZAy();
        }
        qQ qQVar = new qQ(jSONObject, this.ed);
        this.CjQ = qQVar;
        if (!(this.ys instanceof com.bytedance.adsdk.ugeno.core.ZAy.ed)) {
            this.JXf = ed(qQVar.ZAy(), null);
            YF yf2 = this.HFI;
            if (yf2 != null) {
                yf2.ed();
                this.JXf.ZAy(this.HFI);
            }
            return this.JXf;
        }
        qQVar.ed();
        throw null;
    }

    public void ZAy(com.bytedance.adsdk.ugeno.ed.JXf jXf, JSONObject jSONObject) {
        if (jXf == null) {
            return;
        }
        if (jXf instanceof com.bytedance.adsdk.ugeno.ed.ZAy) {
            jXf.ZAy(jSONObject);
            List<com.bytedance.adsdk.ugeno.ed.JXf<View>> listJEb = ((com.bytedance.adsdk.ugeno.ed.ZAy) jXf).JEb();
            if (listJEb == null || listJEb.size() <= 0) {
                return;
            }
            Iterator<com.bytedance.adsdk.ugeno.ed.JXf<View>> it = listJEb.iterator();
            while (it.hasNext()) {
                ZAy(it.next(), jSONObject);
            }
            return;
        }
        jXf.ZAy(jSONObject);
    }

    private void ZAy(com.bytedance.adsdk.ugeno.ed.JXf<View> jXf) {
        List<com.bytedance.adsdk.ugeno.ed.JXf<View>> listJEb;
        if (jXf == null) {
            return;
        }
        JSONObject jSONObjectVgq = jXf.Vgq();
        Iterator<String> itKeys = jSONObjectVgq.keys();
        com.bytedance.adsdk.ugeno.ed.ZAy zAyMs = jXf.ms();
        ZAy.C0061ZAy c0061ZAyCMH = zAyMs != null ? zAyMs.cMH() : null;
        ed(jXf);
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strZAy = com.bytedance.adsdk.ugeno.JXf.ed.ZAy(jSONObjectVgq.optString(next), this.ed);
            jXf.ZAy(next, strZAy);
            if (c0061ZAyCMH != null) {
                c0061ZAyCMH.ZAy(this.ZAy, next, strZAy);
            }
        }
        jXf.ZAy(this.f17221pc);
        jXf.ZAy(this.ys);
        jXf.ZAy(this.qQ);
        JEb jEb = this.blP;
        if (jEb != null) {
            jXf.ZAy(jEb);
        }
        ys ysVar = this.NJ;
        if (ysVar != null) {
            jXf.ZAy(ysVar);
        }
        if ((jXf instanceof com.bytedance.adsdk.ugeno.ed.ZAy) && (listJEb = ((com.bytedance.adsdk.ugeno.ed.ZAy) jXf).JEb()) != null && listJEb.size() > 0) {
            Iterator<com.bytedance.adsdk.ugeno.ed.JXf<View>> it = listJEb.iterator();
            while (it.hasNext()) {
                ZAy(it.next());
            }
        }
        if (c0061ZAyCMH != null) {
            jXf.ZAy(c0061ZAyCMH.ZAy());
        }
        jXf.ed();
    }

    public void ZAy(GEA gea) {
        com.bytedance.adsdk.ugeno.core.ZAy.ZAy zAyYs = com.bytedance.adsdk.ugeno.ys.ZAy().ys();
        if (zAyYs == null) {
            this.ys = gea;
        } else {
            if (zAyYs.ZAy(gea) == null) {
                this.ys = gea;
                return;
            }
            throw null;
        }
    }

    public void ZAy(NJ nj) {
        this.qQ = nj;
    }

    public void ZAy(com.bytedance.adsdk.ugeno.ed.JXf jXf, String str, Object... objArr) {
        List<com.bytedance.adsdk.ugeno.ed.JXf<View>> listJEb;
        if (jXf == null) {
            return;
        }
        jXf.ZAy(str, objArr);
        if (!(jXf instanceof com.bytedance.adsdk.ugeno.ed.ZAy) || (listJEb = ((com.bytedance.adsdk.ugeno.ed.ZAy) jXf).JEb()) == null || listJEb.isEmpty()) {
            return;
        }
        Iterator<com.bytedance.adsdk.ugeno.ed.JXf<View>> it = listJEb.iterator();
        while (it.hasNext()) {
            ZAy(it.next(), str, objArr);
        }
    }

    public boolean ZAy() {
        return this.bzE;
    }

    public void ZAy(ys ysVar) {
        this.NJ = ysVar;
    }
}
