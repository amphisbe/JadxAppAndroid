package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoMediaView;
import com.bytedance.sdk.openadsdk.core.ed.JXf;
import com.bytedance.sdk.openadsdk.core.ed.ed;
import com.bytedance.sdk.openadsdk.core.qQ;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.NK;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.ss.texturerender.TextureRenderKeys;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class NJ {
    private long CjQ;
    private final String HFI;
    private final Context JXf;
    private com.bytedance.sdk.openadsdk.core.ed.ed TH;
    private final com.bytedance.sdk.openadsdk.core.model.hjQ ZAy;
    private com.bytedance.sdk.openadsdk.core.ed.ZAy bzE;
    private final com.bytedance.sdk.openadsdk.ZAy.ed.ZAy cMH;
    private com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.HFI ed;
    private com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final PAGNativeAd f18489pc;
    private com.bytedance.sdk.openadsdk.ZAy.ed.HFI qQ;
    private List<View> ys = new ArrayList();
    private final com.bytedance.sdk.openadsdk.pc.qQ JEb = new com.bytedance.sdk.openadsdk.pc.qQ();
    private final AtomicBoolean QgL = new AtomicBoolean(false);

    public static class ZAy implements View.OnLayoutChangeListener {
        private final com.bytedance.sdk.openadsdk.pc.qQ ZAy;
        private final ViewGroup ed;

        public ZAy(com.bytedance.sdk.openadsdk.pc.qQ qQVar, ViewGroup viewGroup) {
            this.ZAy = qQVar;
            this.ed = viewGroup;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i7, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
            this.ZAy.ZAy(System.currentTimeMillis(), uBq.ZAy(this.ed));
        }
    }

    public NJ(Context context, PAGNativeAd pAGNativeAd, com.bytedance.sdk.openadsdk.core.model.hjQ hjq, String str, com.bytedance.sdk.openadsdk.ZAy.ed.ZAy zAy) {
        this.f18489pc = pAGNativeAd;
        this.ZAy = hjq;
        this.JXf = context;
        this.HFI = str;
        this.cMH = zAy;
        if (hjq.Ds() == 4) {
            this.ed = com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.qQ.ZAy(context, str);
        }
    }

    private void JXf(ViewGroup viewGroup) {
        com.bytedance.sdk.openadsdk.core.model.hjQ hjq;
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.ys != null) {
                JSONArray jSONArray = new JSONArray();
                for (View view : this.ys) {
                    if (view != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            jSONObject2.put("width", view.getWidth());
                            jSONObject2.put("height", view.getHeight());
                            jSONObject2.put(TextureRenderKeys.KEY_IS_ALPHA, view.getAlpha());
                        } catch (Throwable unused) {
                        }
                        jSONArray.put(jSONObject2);
                    }
                }
                jSONObject.put("image_view", jSONArray.toString());
            }
            if (viewGroup != null) {
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("width", viewGroup.getWidth());
                    jSONObject3.put("height", viewGroup.getHeight());
                    jSONObject3.put(TextureRenderKeys.KEY_IS_ALPHA, viewGroup.getAlpha());
                } catch (Throwable unused2) {
                }
                jSONObject.put("root_view", jSONObject3.toString());
            }
            if (this.cMH.CjQ() != null) {
                JSONObject jSONObject4 = new JSONObject();
                try {
                    jSONObject4.put("width", DZJ.JXf(this.JXf, r11.getWidth()) * 1.0f);
                    jSONObject4.put("height", DZJ.JXf(this.JXf, r11.getHeight()) * 1.0f);
                } catch (Throwable unused3) {
                }
                jSONObject.put("media_view", jSONObject4.toString());
            }
            com.bytedance.sdk.openadsdk.core.CjQ.VN vnEd = this.cMH.ed();
            if (vnEd != null && (hjq = this.ZAy) != null) {
                jSONObject.put("dynamic_show_type", hjq.ju());
                vnEd.ZAy(jSONObject, this.ZAy);
            }
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(this.ZAy, this.HFI, jSONObject);
            com.bytedance.sdk.openadsdk.ycf.ZAy.JXf.ZAy(this.ZAy);
        } catch (JSONException e2) {
            com.bytedance.sdk.component.utils.VN.ZAy("InteractionManager", "onShowFun json error", e2);
        }
    }

    private qQ ed(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, com.bytedance.sdk.openadsdk.ZAy.ed.HFI hfi) {
        this.qQ = hfi;
        viewGroup.addOnLayoutChangeListener(new ZAy(this.JEb, viewGroup));
        this.ys = list;
        qQ qQVarPc = pc(viewGroup);
        if (qQVarPc == null) {
            qQVarPc = new qQ(this.JXf, viewGroup, false);
            viewGroup.addView(qQVarPc);
        }
        qQVarPc.ZAy();
        qQVarPc.setRefClickViews(list2);
        if (list != null) {
            for (View view : this.ys) {
                if (view != null) {
                    view.setTag(520093762, Boolean.TRUE);
                }
            }
            if (list3 != null) {
                list3.addAll(list);
            }
        }
        qQVarPc.setRefCreativeViews(list3);
        return qQVarPc;
    }

    private qQ pc(ViewGroup viewGroup) {
        for (int i7 = 0; i7 < viewGroup.getChildCount(); i7++) {
            View childAt = viewGroup.getChildAt(i7);
            if (childAt instanceof qQ) {
                return (qQ) childAt;
            }
        }
        return null;
    }

    public com.bytedance.sdk.openadsdk.pc.qQ ZAy() {
        return this.JEb;
    }

    public void ZAy(View view, int i7) {
        com.bytedance.sdk.openadsdk.ZAy.ed.HFI hfi = this.qQ;
        if (hfi != null) {
            hfi.onAdClicked();
        }
    }

    public void ZAy(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, View view, com.bytedance.sdk.openadsdk.ZAy.ed.HFI hfi) {
        ZAy(viewGroup, list, list2, list3, hfi);
        ZAy(viewGroup, view);
        ZAy(viewGroup, list2, list3);
    }

    private void ZAy(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, com.bytedance.sdk.openadsdk.ZAy.ed.HFI hfi) {
        this.qQ = hfi;
        viewGroup.addOnLayoutChangeListener(new ZAy(this.JEb, viewGroup));
        this.ys = list;
        ZAy(list2, (com.bytedance.sdk.openadsdk.core.ed.JXf) null);
        if (list != null) {
            for (View view : this.ys) {
                if (view != null) {
                    view.setTag(520093762, Boolean.TRUE);
                }
            }
            if (list3 != null) {
                list3.addAll(list);
            }
        }
        ZAy(list3, (com.bytedance.sdk.openadsdk.core.ed.JXf) null);
    }

    private void ed(com.bytedance.sdk.openadsdk.core.ed.ed edVar, com.bytedance.sdk.openadsdk.core.ed.ZAy zAy) {
        com.bytedance.sdk.openadsdk.ZAy.ed.ZAy zAy2 = this.cMH;
        if (zAy2 != null && zAy2.ed() != null) {
            com.bytedance.sdk.openadsdk.core.CjQ.VN vnEd = this.cMH.ed();
            if ((edVar instanceof com.bytedance.sdk.openadsdk.core.CjQ.JEb) && (zAy instanceof com.bytedance.sdk.openadsdk.core.CjQ.CjQ)) {
                vnEd.setClickListener((com.bytedance.sdk.openadsdk.core.CjQ.JEb) edVar);
                vnEd.setClickCreativeListener((com.bytedance.sdk.openadsdk.core.CjQ.CjQ) zAy);
            }
            vnEd.setJsbLandingPageOpenListener(new com.bytedance.sdk.openadsdk.core.widget.ys() { // from class: com.bytedance.sdk.openadsdk.core.NJ.3
                @Override // com.bytedance.sdk.openadsdk.core.widget.ys
                public void ZAy() {
                    if (NJ.this.qQ != null) {
                        NJ.this.qQ.onAdClicked();
                    }
                }
            });
        }
        com.bytedance.sdk.openadsdk.ZAy.ed.ZAy zAy3 = this.cMH;
        if (zAy3 != null && zAy3.ZAy() != null) {
            this.cMH.ZAy().setOnClickListener(zAy);
            this.cMH.ZAy().setOnTouchListener(zAy);
        }
        com.bytedance.sdk.openadsdk.ZAy.ed.ZAy zAy4 = this.cMH;
        if (zAy4 != null) {
            zAy4.ZAy(zAy);
            this.cMH.ZAy(edVar);
        }
    }

    private void ZAy(List<View> list, com.bytedance.sdk.openadsdk.core.ed.JXf jXf) {
        if (com.bytedance.sdk.component.utils.TH.ed(list)) {
            for (View view : list) {
                if (view != null) {
                    view.setOnClickListener(jXf);
                    view.setOnTouchListener(jXf);
                }
            }
        }
    }

    public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf) {
        this.par = jXf;
        com.bytedance.sdk.openadsdk.core.ed.ed edVar = this.TH;
        if (edVar != null) {
            edVar.ZAy(jXf);
        }
        com.bytedance.sdk.openadsdk.core.ed.ZAy zAy = this.bzE;
        if (zAy != null) {
            zAy.ZAy(jXf);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed(ViewGroup viewGroup) {
        this.JEb.ZAy(System.currentTimeMillis(), uBq.ZAy(viewGroup));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed() {
        if (this.CjQ > 0) {
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(String.valueOf(SystemClock.elapsedRealtime() - this.CjQ), this.ZAy, this.HFI, this.JEb);
            this.CjQ = 0L;
        }
    }

    private void ZAy(ViewGroup viewGroup, View view) {
        HashMap map = new HashMap();
        map.put("click_scence", 1);
        Context contextZAy = viewGroup != null ? com.bytedance.sdk.component.utils.ed.ZAy(viewGroup) : null;
        if (contextZAy == null) {
            contextZAy = this.JXf;
        }
        if (this.ZAy.zEM() == 2) {
            com.bytedance.sdk.openadsdk.core.model.hjQ hjq = this.ZAy;
            String str = this.HFI;
            this.TH = new com.bytedance.sdk.openadsdk.core.CjQ.JEb(contextZAy, hjq, str, pOH.ZAy(str));
        } else {
            com.bytedance.sdk.openadsdk.core.model.hjQ hjq2 = this.ZAy;
            String str2 = this.HFI;
            this.TH = new com.bytedance.sdk.openadsdk.core.ed.ed(contextZAy, hjq2, str2, pOH.ZAy(str2));
        }
        this.TH.ZAy(viewGroup);
        this.TH.ZAy(this.par);
        this.TH.ed(view);
        this.TH.ZAy(this.ed);
        this.TH.ZAy(this.f18489pc);
        this.TH.ZAy(map);
        this.TH.ZAy(new ed.ZAy() { // from class: com.bytedance.sdk.openadsdk.core.NJ.1
            @Override // com.bytedance.sdk.openadsdk.core.ed.ed.ZAy
            public void ZAy(View view2, int i7) {
                if (NJ.this.qQ != null) {
                    NJ.this.qQ.onAdClicked();
                }
            }
        });
        if (this.ZAy.zEM() == 2) {
            Context context = this.JXf;
            com.bytedance.sdk.openadsdk.core.model.hjQ hjq3 = this.ZAy;
            String str3 = this.HFI;
            this.bzE = new com.bytedance.sdk.openadsdk.core.CjQ.CjQ(context, hjq3, str3, pOH.ZAy(str3));
        } else {
            Context context2 = this.JXf;
            com.bytedance.sdk.openadsdk.core.model.hjQ hjq4 = this.ZAy;
            String str4 = this.HFI;
            this.bzE = new com.bytedance.sdk.openadsdk.core.ed.ZAy(context2, hjq4, str4, pOH.ZAy(str4));
        }
        this.bzE.ZAy(viewGroup);
        this.bzE.ZAy(this.par);
        this.bzE.ed(view);
        this.bzE.ZAy(this.ed);
        this.bzE.ZAy(this.f18489pc);
        this.bzE.ZAy(map);
        this.bzE.ZAy(new ed.ZAy() { // from class: com.bytedance.sdk.openadsdk.core.NJ.2
            @Override // com.bytedance.sdk.openadsdk.core.ed.ed.ZAy
            public void ZAy(View view2, int i7) {
                if (NJ.this.qQ != null) {
                    NJ.this.qQ.onAdClicked();
                }
                com.bytedance.sdk.openadsdk.ycf.ed.ys.ZAy(NJ.this.ZAy, 9);
                NJ.this.cMH.TH();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed(ViewGroup viewGroup, View view) {
        com.bytedance.sdk.openadsdk.core.par.pc pcVarZAy;
        if (this.QgL.get()) {
            return;
        }
        this.QgL.set(true);
        if (this.f18489pc instanceof com.bytedance.sdk.openadsdk.ZAy.ed.ZAy.JXf) {
            com.bytedance.sdk.openadsdk.core.CjQ.VN vnEd = this.cMH.ed();
            if (vnEd != null) {
                vnEd.YF();
            }
            ((com.bytedance.sdk.openadsdk.ZAy.ed.ZAy.JXf) this.f18489pc).ZAy(true);
        }
        this.JEb.ZAy(System.currentTimeMillis(), uBq.ZAy(viewGroup));
        this.CjQ = SystemClock.elapsedRealtime();
        JXf(viewGroup);
        com.bytedance.sdk.openadsdk.ZAy.ed.HFI hfi = this.qQ;
        if (hfi != null) {
            hfi.ZAy(this.f18489pc);
        }
        if (this.ZAy.If()) {
            pOH.ZAy(this.ZAy, view);
        }
        com.bytedance.sdk.openadsdk.core.model.pc pcVarAM = this.ZAy.AM();
        if (pcVarAM == null || (pcVarZAy = pcVarAM.ZAy()) == null) {
            return;
        }
        pcVarZAy.ZAy(0L);
    }

    private void ZAy(ViewGroup viewGroup, qQ qQVar, List<View> list, List<View> list2) {
        com.bytedance.sdk.openadsdk.core.ed.ed edVar = this.TH;
        if (edVar == null || this.bzE == null) {
            return;
        }
        qQVar.ZAy(list, edVar);
        qQVar.ZAy(list2, this.bzE);
        ZAy(this.TH, this.bzE);
        ZAy(qQVar, viewGroup);
    }

    private void ZAy(ViewGroup viewGroup, List<View> list, List<View> list2) {
        com.bytedance.sdk.openadsdk.core.ed.ed edVar = this.TH;
        if (edVar == null || this.bzE == null) {
            return;
        }
        ZAy(list, edVar);
        ZAy(list2, this.bzE);
        ZAy(this.TH, this.bzE);
        ZAy(viewGroup);
    }

    private void ZAy(com.bytedance.sdk.openadsdk.core.ed.ed edVar, com.bytedance.sdk.openadsdk.core.ed.ZAy zAy) {
        if (this.ZAy.zEM() == 2) {
            ed(edVar, zAy);
        } else {
            ZAy(zAy);
        }
    }

    private void ZAy(com.bytedance.sdk.openadsdk.core.ed.ZAy zAy) {
        if (com.bytedance.sdk.openadsdk.core.settings.TH.JA().JXf(String.valueOf(this.ZAy.mwh()))) {
            com.bytedance.sdk.openadsdk.ZAy.ed.ZAy zAy2 = this.cMH;
            if (zAy2 != null && zAy2.ZAy() != null) {
                this.cMH.ZAy().setOnClickListener(zAy);
                this.cMH.ZAy().setOnTouchListener(zAy);
            }
            com.bytedance.sdk.openadsdk.ZAy.ed.ZAy zAy3 = this.cMH;
            if (zAy3 != null) {
                zAy3.ZAy(zAy);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.ZAy.ed.ZAy zAy4 = this.cMH;
        if (zAy4 != null && zAy4.ZAy() != null) {
            PAGMediaView pAGMediaViewZAy = this.cMH.ZAy();
            com.bytedance.sdk.openadsdk.core.ed.JXf jXf = new com.bytedance.sdk.openadsdk.core.ed.JXf() { // from class: com.bytedance.sdk.openadsdk.core.NJ.4
                @Override // com.bytedance.sdk.openadsdk.core.ed.JXf
                public void ZAy(View view, float f5, float f10, float f11, float f12, SparseArray<JXf.ZAy> sparseArray, boolean z3) {
                    if (view instanceof PAGVideoMediaView) {
                        ((PAGVideoMediaView) view).handleInterruptVideo();
                    }
                }
            };
            pAGMediaViewZAy.setOnClickListener(jXf);
            pAGMediaViewZAy.setOnTouchListener(jXf);
        }
        com.bytedance.sdk.openadsdk.ZAy.ed.ZAy zAy5 = this.cMH;
        if (zAy5 != null) {
            zAy5.ZAy((com.bytedance.sdk.openadsdk.core.ed.ZAy) null);
        }
    }

    private void ZAy(qQ qQVar, final ViewGroup viewGroup) {
        qQVar.setCallback(new qQ.ZAy() { // from class: com.bytedance.sdk.openadsdk.core.NJ.5
            @Override // com.bytedance.sdk.openadsdk.core.qQ.ZAy
            public void ZAy(boolean z3) {
                NJ.this.ZAy(z3, viewGroup);
            }

            @Override // com.bytedance.sdk.openadsdk.core.qQ.ZAy
            public void ed() {
                NJ.this.ed();
            }

            @Override // com.bytedance.sdk.openadsdk.core.qQ.ZAy
            public void ZAy() {
                NJ.this.ed(viewGroup);
            }

            @Override // com.bytedance.sdk.openadsdk.core.qQ.ZAy
            public void ZAy(View view) {
                NJ.this.ed(viewGroup, view);
            }
        });
    }

    private void ZAy(final ViewGroup viewGroup) {
        NK.ZAy(viewGroup, true, 5, false, new NK.ed() { // from class: com.bytedance.sdk.openadsdk.core.NJ.6
            @Override // com.bytedance.sdk.openadsdk.utils.NK.ed
            public void ZAy(boolean z3) {
                NJ.this.ZAy(z3, viewGroup);
            }

            @Override // com.bytedance.sdk.openadsdk.utils.NK.ed
            public void ed() {
                NJ.this.ed();
            }

            @Override // com.bytedance.sdk.openadsdk.utils.NK.ed
            public void ZAy() {
                NJ.this.ed(viewGroup);
            }

            @Override // com.bytedance.sdk.openadsdk.utils.NK.ed
            public void ZAy(View view, boolean z3) {
                if (!z3) {
                    com.bytedance.sdk.openadsdk.ycf.ZAy.JXf.ZAy(NJ.this.ZAy, 8);
                } else {
                    com.bytedance.sdk.openadsdk.ycf.ZAy.JXf.ZAy(NJ.this.ZAy, 4);
                    NJ.this.ed(viewGroup, view);
                }
            }
        }, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(boolean z3, ViewGroup viewGroup) {
        if (z3 && this.ZAy.xt() && !this.ZAy.lw()) {
            this.ZAy.HFI(true);
            com.bytedance.sdk.openadsdk.core.model.hjQ hjq = this.ZAy;
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, this.HFI, hjq.axB());
        }
        if (!z3 && this.CjQ > 0) {
            String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - this.CjQ);
            this.JEb.ZAy(System.currentTimeMillis(), uBq.ZAy(viewGroup));
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(strValueOf, this.ZAy, this.HFI, this.JEb);
            this.CjQ = 0L;
            return;
        }
        this.JEb.ZAy(System.currentTimeMillis(), uBq.ZAy(viewGroup));
        this.CjQ = SystemClock.elapsedRealtime();
    }
}
