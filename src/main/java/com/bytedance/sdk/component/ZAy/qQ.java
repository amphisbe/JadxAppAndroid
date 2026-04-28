package com.bytedance.sdk.component.ZAy;

import com.bytedance.sdk.component.ZAy.blP;
import com.bytedance.sdk.component.ZAy.lw;
import com.bytedance.sdk.component.ZAy.nZD;
import com.bytedance.sdk.component.ZAy.pc;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
class qQ implements lw.ZAy {
    private final boolean CjQ;
    private final boolean JEb;
    private final CjQ ZAy;
    private final com.bytedance.sdk.component.ZAy.ZAy cMH;
    private final VN ed;
    private final TH qQ;
    private final Map<String, ed> JXf = new HashMap();

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final Map<String, pc.ed> f18157pc = new HashMap();
    private final List<NJ> ys = new ArrayList();
    private final Set<pc> HFI = new HashSet();

    public static final class ZAy {
        boolean ZAy;
        String ed;

        private ZAy(boolean z3, String str) {
            this.ZAy = z3;
            this.ed = str;
        }
    }

    public qQ(cMH cmh, com.bytedance.sdk.component.ZAy.ZAy zAy, nZD nzd) {
        this.cMH = zAy;
        this.ZAy = cmh.f18155pc;
        VN vn = new VN(nzd, cmh.QgL, cmh.TH);
        this.ed = vn;
        vn.ZAy(this);
        vn.ZAy(cmh.NJ);
        this.qQ = cmh.JEb;
        this.CjQ = cmh.CjQ;
        this.JEb = cmh.GEA;
    }

    private hjQ ed(String str, ed edVar) {
        return this.JEb ? hjQ.PRIVATE : this.ed.ZAy(this.CjQ, str, edVar);
    }

    public ZAy ZAy(NJ nj, HFI hfi) throws Exception {
        ed edVar = this.JXf.get(nj.f18150pc);
        if (edVar != null) {
            try {
                hjQ hjqEd = ed(hfi.ed, edVar);
                hfi.f18149pc = hjqEd;
                if (hjqEd == null) {
                    nj.toString();
                    throw new YF(-1);
                }
                if (edVar instanceof ys) {
                    nj.toString();
                    return ZAy(nj, (ys) edVar, hfi);
                }
                if (edVar instanceof JXf) {
                    nj.toString();
                    return ZAy(nj, (JXf) edVar, hjqEd);
                }
            } catch (nZD.ZAy unused) {
                nj.toString();
                this.ys.add(nj);
                return new ZAy(false, ycf.ZAy());
            }
        }
        pc.ed edVar2 = this.f18157pc.get(nj.f18150pc);
        if (edVar2 == null) {
            nj.toString();
            return null;
        }
        pc pcVarZAy = edVar2.ZAy();
        pcVarZAy.ZAy(nj.f18150pc);
        hjQ hjqEd2 = ed(hfi.ed, pcVarZAy);
        hfi.f18149pc = hjqEd2;
        if (hjqEd2 != null) {
            nj.toString();
            return ZAy(nj, pcVarZAy, hfi);
        }
        nj.toString();
        pcVarZAy.pc();
        throw new YF(-1);
    }

    public void ZAy(String str, ys<?, ?> ysVar) {
        ysVar.ZAy(str);
        this.JXf.put(str, ysVar);
    }

    public void ZAy(String str, pc.ed edVar) {
        this.f18157pc.put(str, edVar);
    }

    public void ZAy() {
        Iterator<pc> it = this.HFI.iterator();
        while (it.hasNext()) {
            it.next().ys();
        }
        this.HFI.clear();
        this.JXf.clear();
        this.f18157pc.clear();
        this.ed.ed(this);
    }

    private ZAy ZAy(NJ nj, ys ysVar, HFI hfi) throws Exception {
        return new ZAy(true, ycf.ZAy(this.ZAy.ZAy(ysVar.ZAy(ZAy(nj.ys, (ed) ysVar), hfi))));
    }

    private ZAy ZAy(final NJ nj, final pc pcVar, HFI hfi) throws Exception {
        this.HFI.add(pcVar);
        pcVar.ZAy(ZAy(nj.ys, pcVar), hfi, new pc.ZAy() { // from class: com.bytedance.sdk.component.ZAy.qQ.1
            @Override // com.bytedance.sdk.component.ZAy.pc.ZAy
            public void ZAy(Object obj) {
                if (qQ.this.cMH == null) {
                    return;
                }
                qQ.this.cMH.ed(ycf.ZAy(qQ.this.ZAy.ZAy(obj)), nj);
                qQ.this.HFI.remove(pcVar);
            }

            @Override // com.bytedance.sdk.component.ZAy.pc.ZAy
            public void ZAy(Throwable th) {
                if (qQ.this.cMH == null) {
                    return;
                }
                qQ.this.cMH.ed(ycf.ZAy(th), nj);
                qQ.this.HFI.remove(pcVar);
            }
        });
        return new ZAy(false, ycf.ZAy());
    }

    private ZAy ZAy(final NJ nj, JXf jXf, hjQ hjq) throws Exception {
        new blP(nj.f18150pc, hjq, new blP.ZAy() { // from class: com.bytedance.sdk.component.ZAy.qQ.2
        });
        return new ZAy(false, ycf.ZAy());
    }

    private Object ZAy(String str, ed edVar) throws JSONException {
        return this.ZAy.ZAy(str, ZAy(edVar)[0]);
    }

    private static Type[] ZAy(Object obj) {
        Type genericSuperclass = obj.getClass().getGenericSuperclass();
        if (genericSuperclass != null) {
            return ((ParameterizedType) genericSuperclass).getActualTypeArguments();
        }
        throw new IllegalStateException("Method is not parameterized?!");
    }
}
