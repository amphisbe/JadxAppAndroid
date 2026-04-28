package com.bytedance.sdk.component.ys.pc.JXf;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.bytedance.sdk.component.ys.TH;
import com.bytedance.sdk.component.ys.VN;
import com.bytedance.sdk.component.ys.YF;
import com.bytedance.sdk.component.ys.nZD;
import com.bytedance.sdk.component.ys.uLe;
import java.io.File;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class HFI {
    private ExecutorService CjQ;
    private com.bytedance.sdk.component.ys.pc HFI;
    private Context JEb;
    private volatile uLe JXf;
    private final TH ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private volatile YF f18275pc;
    private ExecutorService qQ;
    private Map<String, List<JXf>> ZAy = new ConcurrentHashMap();
    private Map<String, com.bytedance.sdk.component.ys.JXf> ys = new ConcurrentHashMap();

    public HFI(Context context, TH th) {
        this.ed = (TH) qQ.ZAy(th);
        this.JEb = context;
        com.bytedance.sdk.component.ys.pc.JXf.ZAy.ed.ZAy(context, th.CjQ());
    }

    private com.bytedance.sdk.component.ys.pc cMH() {
        com.bytedance.sdk.component.ys.pc pcVarPc = this.ed.pc();
        return pcVarPc == null ? new com.bytedance.sdk.component.ys.ed.ZAy() : pcVarPc;
    }

    private ExecutorService par() {
        ExecutorService executorServiceEd = this.ed.ed();
        return executorServiceEd != null ? executorServiceEd : com.bytedance.sdk.component.ys.pc.ZAy.ed.ZAy();
    }

    private com.bytedance.sdk.component.ys.JXf pc(com.bytedance.sdk.component.ys.ed edVar) {
        com.bytedance.sdk.component.ys.JXf jXfQQ = this.ed.qQ();
        return jXfQQ != null ? jXfQQ : new com.bytedance.sdk.component.ys.pc.JXf.ZAy.ZAy.ed(edVar.CjQ(), edVar.ZAy());
    }

    public ExecutorService CjQ() {
        ExecutorService executorServiceEd;
        VN vnJXf = this.ed.JXf();
        if (vnJXf != null && (executorServiceEd = vnJXf.ed()) != null) {
            return executorServiceEd;
        }
        if (this.CjQ == null) {
            this.CjQ = com.bytedance.sdk.component.ys.pc.ZAy.ed.ZAy();
        }
        return this.CjQ;
    }

    public nZD HFI() {
        TH th = this.ed;
        if (th != null) {
            return th.JEb();
        }
        return null;
    }

    public Map<String, List<JXf>> JEb() {
        return this.ZAy;
    }

    public Collection<com.bytedance.sdk.component.ys.JXf> JXf() {
        return this.ys.values();
    }

    public Context ZAy() {
        return this.JEb;
    }

    public YF ed() {
        return this.f18275pc;
    }

    public boolean qQ() {
        TH th = this.ed;
        if (th != null) {
            return th.cMH();
        }
        return false;
    }

    public ExecutorService ys() {
        ExecutorService executorServiceZAy;
        VN vnJXf = this.ed.JXf();
        if (vnJXf != null && (executorServiceZAy = vnJXf.ZAy()) != null) {
            return executorServiceZAy;
        }
        if (this.qQ == null) {
            this.qQ = par();
        }
        return this.qQ;
    }

    public com.bytedance.sdk.component.ys.JXf JXf(com.bytedance.sdk.component.ys.ed edVar) {
        if (edVar == null) {
            edVar = com.bytedance.sdk.component.ys.pc.JXf.ZAy.ed.cMH();
        }
        String string = edVar.CjQ().toString();
        com.bytedance.sdk.component.ys.JXf jXf = this.ys.get(string);
        if (jXf != null) {
            return jXf;
        }
        com.bytedance.sdk.component.ys.JXf jXfPc = pc(edVar);
        this.ys.put(string, jXfPc);
        return jXfPc;
    }

    public uLe ZAy(com.bytedance.sdk.component.ys.ed edVar) {
        if (edVar == null) {
            edVar = com.bytedance.sdk.component.ys.pc.JXf.ZAy.ed.cMH();
        }
        if (this.JXf == null) {
            synchronized (com.bytedance.sdk.component.ys.pc.JXf.ZAy.ed.JXf.class) {
                try {
                    if (this.JXf == null) {
                        this.JXf = new com.bytedance.sdk.component.ys.pc.JXf.ZAy.ed.JXf(new com.bytedance.sdk.component.ys.pc.JXf.ZAy.ed.ZAy(edVar.ed(), edVar.JXf()));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.JXf;
    }

    public YF ed(com.bytedance.sdk.component.ys.ed edVar) {
        if (edVar == null) {
            edVar = com.bytedance.sdk.component.ys.pc.JXf.ZAy.ed.cMH();
        }
        if (this.f18275pc == null) {
            synchronized (com.bytedance.sdk.component.ys.pc.JXf.ZAy.ed.ed.class) {
                try {
                    if (this.f18275pc == null) {
                        this.f18275pc = new com.bytedance.sdk.component.ys.pc.JXf.ZAy.ed.ed(edVar.ed(), edVar.pc());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f18275pc;
    }

    public com.bytedance.sdk.component.ys.pc pc() {
        if (this.HFI == null) {
            this.HFI = cMH();
        }
        return this.HFI;
    }

    public com.bytedance.sdk.component.ys.JXf ZAy(String str) {
        return JXf(com.bytedance.sdk.component.ys.pc.JXf.ZAy.ed.ZAy(new File(str)));
    }

    public com.bytedance.sdk.component.ys.pc.JXf.ed.ed ZAy(JXf jXf) {
        ImageView.ScaleType scaleTypePc = jXf.pc();
        if (scaleTypePc == null) {
            scaleTypePc = com.bytedance.sdk.component.ys.pc.JXf.ed.ed.ZAy;
        }
        ImageView.ScaleType scaleType = scaleTypePc;
        Bitmap.Config configPar = jXf.par();
        if (configPar == null) {
            configPar = com.bytedance.sdk.component.ys.pc.JXf.ed.ed.ed;
        }
        return new com.bytedance.sdk.component.ys.pc.JXf.ed.ed(jXf.ed(), jXf.JXf(), scaleType, configPar, jXf.HFI(), jXf.qQ());
    }
}
