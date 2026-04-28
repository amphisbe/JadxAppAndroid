package com.bytedance.sdk.component.ys.JXf;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.bytedance.sdk.component.ys.QgL;
import com.bytedance.sdk.component.ys.TH;
import com.bytedance.sdk.component.ys.VN;
import com.bytedance.sdk.component.ys.YF;
import com.bytedance.sdk.component.ys.nZD;
import com.bytedance.sdk.component.ys.uLe;
import java.io.File;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class HFI {
    private ExecutorService CjQ;
    private com.bytedance.sdk.component.ys.pc HFI;
    private final TH ed;
    private QgL qQ;
    private Map<String, List<JXf>> ZAy = new ConcurrentHashMap();
    private Map<String, uLe> JXf = new HashMap();

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private Map<String, YF> f18258pc = new HashMap();
    private Map<String, com.bytedance.sdk.component.ys.JXf> ys = new HashMap();

    public HFI(Context context, TH th) {
        this.ed = (TH) qQ.ZAy(th);
        com.bytedance.sdk.component.ys.JXf.ZAy.ZAy.ZAy(context, th.CjQ());
    }

    private com.bytedance.sdk.component.ys.JXf HFI(com.bytedance.sdk.component.ys.ed edVar) {
        com.bytedance.sdk.component.ys.JXf jXfQQ = this.ed.qQ();
        return jXfQQ != null ? jXfQQ : new com.bytedance.sdk.component.ys.JXf.ZAy.ZAy.ed(edVar.CjQ(), edVar.ZAy(), qQ());
    }

    private com.bytedance.sdk.component.ys.pc JEb() {
        com.bytedance.sdk.component.ys.pc pcVarPc = this.ed.pc();
        return pcVarPc == null ? new com.bytedance.sdk.component.ys.ed.ZAy() : pcVarPc;
    }

    private QgL cMH() {
        QgL qgLZAy = this.ed.ZAy();
        return qgLZAy != null ? qgLZAy : com.bytedance.sdk.component.ys.ZAy.ed.ZAy();
    }

    private ExecutorService par() {
        ExecutorService executorServiceEd = this.ed.ed();
        return executorServiceEd != null ? executorServiceEd : com.bytedance.sdk.component.ys.ZAy.JXf.ZAy();
    }

    private uLe pc(com.bytedance.sdk.component.ys.ed edVar) {
        uLe uleYs = this.ed.ys();
        return uleYs != null ? com.bytedance.sdk.component.ys.JXf.ZAy.ed.ZAy.ZAy(uleYs) : com.bytedance.sdk.component.ys.JXf.ZAy.ed.ZAy.ZAy(edVar.ed());
    }

    private YF ys(com.bytedance.sdk.component.ys.ed edVar) {
        YF yfHFI = this.ed.HFI();
        return yfHFI != null ? yfHFI : com.bytedance.sdk.component.ys.JXf.ZAy.ed.ys.ZAy(edVar.ed());
    }

    public Map<String, List<JXf>> CjQ() {
        return this.ZAy;
    }

    public Collection<com.bytedance.sdk.component.ys.JXf> JXf() {
        return this.ys.values();
    }

    public Collection<uLe> ZAy() {
        return this.JXf.values();
    }

    public Collection<YF> ed() {
        return this.f18258pc.values();
    }

    public ExecutorService qQ() {
        ExecutorService executorServiceZAy;
        VN vnJXf = this.ed.JXf();
        if (vnJXf != null && (executorServiceZAy = vnJXf.ZAy()) != null) {
            return executorServiceZAy;
        }
        if (this.CjQ == null) {
            this.CjQ = par();
        }
        return this.CjQ;
    }

    public com.bytedance.sdk.component.ys.JXf JXf(com.bytedance.sdk.component.ys.ed edVar) {
        if (edVar == null) {
            edVar = com.bytedance.sdk.component.ys.JXf.ZAy.ZAy.cMH();
        }
        String string = edVar.CjQ().toString();
        com.bytedance.sdk.component.ys.JXf jXf = this.ys.get(string);
        if (jXf != null) {
            return jXf;
        }
        com.bytedance.sdk.component.ys.JXf jXfHFI = HFI(edVar);
        this.ys.put(string, jXfHFI);
        return jXfHFI;
    }

    public uLe ZAy(com.bytedance.sdk.component.ys.ed edVar) {
        if (edVar == null) {
            edVar = com.bytedance.sdk.component.ys.JXf.ZAy.ZAy.cMH();
        }
        String string = edVar.CjQ().toString();
        uLe ule = this.JXf.get(string);
        if (ule != null) {
            return ule;
        }
        uLe ulePc = pc(edVar);
        this.JXf.put(string, ulePc);
        return ulePc;
    }

    public YF ed(com.bytedance.sdk.component.ys.ed edVar) {
        if (edVar == null) {
            edVar = com.bytedance.sdk.component.ys.JXf.ZAy.ZAy.cMH();
        }
        String string = edVar.CjQ().toString();
        YF yf = this.f18258pc.get(string);
        if (yf != null) {
            return yf;
        }
        YF yfYs = ys(edVar);
        this.f18258pc.put(string, yfYs);
        return yfYs;
    }

    public QgL HFI() {
        if (this.qQ == null) {
            this.qQ = cMH();
        }
        return this.qQ;
    }

    public nZD ys() {
        TH th = this.ed;
        if (th != null) {
            return th.JEb();
        }
        return null;
    }

    public com.bytedance.sdk.component.ys.pc pc() {
        if (this.HFI == null) {
            this.HFI = JEb();
        }
        return this.HFI;
    }

    public com.bytedance.sdk.component.ys.JXf ZAy(String str) {
        return JXf(com.bytedance.sdk.component.ys.JXf.ZAy.ZAy.ZAy(new File(str)));
    }

    public com.bytedance.sdk.component.ys.JXf.ed.ZAy ZAy(JXf jXf) {
        ImageView.ScaleType scaleTypePc = jXf.pc();
        if (scaleTypePc == null) {
            scaleTypePc = com.bytedance.sdk.component.ys.JXf.ed.ZAy.ZAy;
        }
        ImageView.ScaleType scaleType = scaleTypePc;
        Bitmap.Config configPar = jXf.par();
        if (configPar == null) {
            configPar = com.bytedance.sdk.component.ys.JXf.ed.ZAy.ed;
        }
        return new com.bytedance.sdk.component.ys.JXf.ed.ZAy(jXf.ed(), jXf.JXf(), scaleType, configPar, jXf.HFI(), jXf.qQ());
    }
}
