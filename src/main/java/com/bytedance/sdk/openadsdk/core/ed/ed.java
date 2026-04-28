package com.bytedance.sdk.openadsdk.core.ed;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.JEb;
import com.bytedance.sdk.openadsdk.core.SEt;
import com.bytedance.sdk.openadsdk.core.ed.JXf;
import com.bytedance.sdk.openadsdk.core.model.NJ;
import com.bytedance.sdk.openadsdk.core.model.QgL;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ed extends JXf {
    private static int SEt = Integer.MIN_VALUE;
    protected final int CjQ;
    protected boolean GEA;
    protected final hjQ HFI;
    protected WeakReference<View> JEb;
    private boolean JXf;
    protected com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.HFI NJ;
    protected ZAy QgL;
    protected PAGNativeAd TH;
    protected int VN;
    protected com.bytedance.sdk.openadsdk.core.JXf.ZAy YF;
    private String ZAy;
    protected com.bytedance.sdk.openadsdk.core.CjQ.ed blP;
    protected com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf bzE;
    protected WeakReference<View> cMH;
    private WeakReference<Activity> ed;
    protected QgL par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    protected Context f18528pc;
    protected final String qQ;
    protected Map<String, Object> uLe;
    public NJ ys;

    public interface ZAy {
        void ZAy(View view, int i7);
    }

    public ed(Context context, hjQ hjq, String str, int i7) {
        this.GEA = false;
        this.VN = 0;
        this.JXf = false;
        this.f18528pc = context;
        this.HFI = hjq;
        this.qQ = str;
        this.CjQ = i7;
    }

    public String HFI() {
        return this.ZAy;
    }

    public void JXf(int i7) {
        this.uH = i7;
    }

    public boolean ZAy(QgL qgL, Map<String, Object> map) {
        return false;
    }

    public void ed(View view) {
        if (view == null) {
            return;
        }
        this.cMH = new WeakReference<>(view);
    }

    public View pc() {
        WeakReference<Activity> weakReference = this.ed;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return this.ed.get().findViewById(R.id.content);
    }

    public void ys(boolean z3) {
        this.GEA = z3;
    }

    public static boolean JXf(View view) {
        return 520093705 == view.getId() || 520093707 == view.getId() || 520093703 == view.getId() || ZAy(view.getContext()) == view.getId() || com.bytedance.sdk.openadsdk.utils.NJ.RUe == view.getId() || com.bytedance.sdk.openadsdk.utils.NJ.wiN == view.getId();
    }

    public void ZAy(com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.HFI hfi) {
        this.NJ = hfi;
    }

    public void ed(int i7) {
        this.Ztl = i7;
    }

    public View ys() {
        WeakReference<Activity> weakReference = this.ed;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        View viewFindViewById = this.ed.get().findViewById(520093713);
        return viewFindViewById == null ? this.ed.get().findViewById(520093713) : viewFindViewById;
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.CjQ.ed edVar) {
        this.blP = edVar;
    }

    public void pc(int i7) {
        this.VN = i7;
    }

    public void ZAy(PAGNativeAd pAGNativeAd) {
        this.TH = pAGNativeAd;
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.JXf.ZAy zAy) {
        this.YF = zAy;
    }

    public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf) {
        this.bzE = jXf;
    }

    public void ZAy(ZAy zAy) {
        this.QgL = zAy;
    }

    public void ZAy(Activity activity) {
        if (activity == null) {
            return;
        }
        this.ed = new WeakReference<>(activity);
    }

    public ed(Context context, hjQ hjq, String str, int i7, boolean z3) {
        this(context, hjq, str, i7);
        this.JXf = z3;
    }

    public void ZAy(View view) {
        if (view == null) {
            return;
        }
        this.JEb = new WeakReference<>(view);
    }

    public void ZAy(Map<String, Object> map) {
        Map<String, Object> map2 = this.uLe;
        if (map2 != null) {
            map2.putAll(map);
            map.putAll(this.uLe);
        }
        this.uLe = map;
    }

    public void ZAy(int i7) {
        this.lU = i7;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ed.JXf
    public void ZAy(View view, float f5, float f10, float f11, float f12, SparseArray<JXf.ZAy> sparseArray, boolean z3) {
        int i7;
        boolean z7;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        com.bytedance.sdk.openadsdk.core.par.pc pcVarZAy;
        if (this.f18528pc == null) {
            this.f18528pc = uLe.ZAy();
        }
        if ((this.JXf || !ZAy(view, 1, f5, f10, f11, f12, sparseArray, z3)) && this.f18528pc != null) {
            NJ nj = this.ys;
            if (nj != null) {
                int i9 = nj.QgL;
                JSONObject jSONObject3 = nj.TH;
                JSONObject jSONObject4 = nj.uLe;
                z7 = nj.YF;
                i7 = i9;
                jSONObject = jSONObject3;
                jSONObject2 = jSONObject4;
            } else {
                i7 = -1;
                z7 = false;
                jSONObject = null;
                jSONObject2 = null;
            }
            long j = this.zJF;
            long j9 = this.Vgq;
            WeakReference<View> weakReference = this.JEb;
            View view2 = weakReference == null ? null : weakReference.get();
            WeakReference<View> weakReference2 = this.cMH;
            QgL qgLZAy = ZAy(f5, f10, f11, f12, sparseArray, j, j9, view2, weakReference2 == null ? null : weakReference2.get(), HFI(), DZJ.CjQ(this.f18528pc), DZJ.cMH(this.f18528pc), DZJ.JEb(this.f18528pc), i7, jSONObject, jSONObject2);
            this.par = qgLZAy;
            if (ZAy(qgLZAy, this.uLe)) {
                return;
            }
            if (this.bzE != null) {
                if (this.uLe == null) {
                    this.uLe = new HashMap();
                }
                this.uLe.put("duration", Long.valueOf(this.bzE.HFI()));
            }
            hjQ hjq = this.HFI;
            if (!this.JXf && !z7) {
                ZAy zAy = this.QgL;
                if (zAy != null) {
                    zAy.ZAy(view, -1);
                }
                if (ZAy(view, z3)) {
                    boolean zEd = Ztl.ed(hjq);
                    String strZAy = zEd ? this.qQ : pOH.ZAy(this.CjQ);
                    if (view != null) {
                        try {
                            if (((Boolean) view.getTag(520093762)).booleanValue()) {
                                SEt.ZAy(true);
                            }
                        } catch (Exception unused) {
                        }
                    }
                    Activity activityZAy = view != null ? com.bytedance.sdk.component.utils.ed.ZAy(view) : null;
                    boolean zZAy = SEt.ZAy(activityZAy == null ? this.f18528pc : activityZAy, hjq, this.CjQ, this.TH, this.YF, strZAy, this.NJ, zEd, 0);
                    SEt.ZAy(false);
                    if (zZAy || hjq == null || hjq.UK() == null || hjq.UK().JXf() != 2) {
                        if (hjq != null && !zZAy && TextUtils.isEmpty(hjq.qOE()) && com.bytedance.sdk.openadsdk.pc.ed.ZAy(this.qQ)) {
                            com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.qQ.ZAy(this.f18528pc, this.qQ).JXf(hjq);
                        }
                        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(CampaignEx.JSON_NATIVE_VIDEO_CLICK, hjq, this.par, this.qQ, zZAy, this.uLe, z3 ? 1 : 2);
                        return;
                    }
                    return;
                }
                return;
            }
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(CampaignEx.JSON_NATIVE_VIDEO_CLICK, hjq, this.par, this.qQ, true, this.uLe, z3 ? 1 : 2);
            com.bytedance.sdk.openadsdk.core.model.pc pcVarAM = hjq.AM();
            if (pcVarAM == null || hjq.EuA() || (pcVarZAy = pcVarAM.ZAy()) == null) {
                return;
            }
            com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf = this.bzE;
            pcVarZAy.qQ(jXf != null ? jXf.HFI() : 0L);
        }
    }

    public boolean ZAy(View view, boolean z3) {
        return ZAy(view, this.HFI, z3);
    }

    public static boolean ZAy(View view, hjQ hjq, boolean z3) {
        if (view != null && hjq != null) {
            try {
                int i7 = com.bytedance.sdk.component.adexpress.dynamic.ZAy.VN;
                String strValueOf = String.valueOf(view.getTag(i7));
                if (view.getTag(i7) != null && !TextUtils.isEmpty(strValueOf)) {
                    if (CampaignEx.JSON_NATIVE_VIDEO_CLICK.equals(strValueOf)) {
                        return z3;
                    }
                    return true;
                }
            } catch (Exception unused) {
            }
            if (JXf(view)) {
                return hjq.Zei() != 1 || z3;
            }
            if (hjq.bkN() == 1 && !z3) {
                return false;
            }
        }
        return true;
    }

    public QgL ZAy(float f5, float f10, float f11, float f12, SparseArray<JXf.ZAy> sparseArray, long j, long j9, View view, View view2, String str, float f13, int i7, float f14, int i9, JSONObject jSONObject, JSONObject jSONObject2) {
        return new QgL.ZAy().HFI(f5).ys(f10).pc(f11).JXf(f12).ed(j).ZAy(j9).ed(DZJ.ZAy(view)).ZAy(DZJ.ZAy(view2)).JXf(DZJ.JXf(view)).pc(DZJ.JXf(view2)).pc(this.uH).ys(this.Ztl).HFI(this.lU).ZAy(sparseArray).ed(JEb.ed().ZAy() ? 1 : 2).ZAy(str).ZAy(f13).JXf(i7).ed(f14).ZAy(i9).ZAy(jSONObject).ed(jSONObject2).ZAy();
    }

    public boolean ZAy(View view, int i7, float f5, float f10, float f11, float f12, SparseArray<JXf.ZAy> sparseArray, boolean z3) {
        if (this.blP == null) {
            return false;
        }
        int[] iArrZAy = new int[2];
        int[] iArrJXf = new int[2];
        WeakReference<View> weakReference = this.cMH;
        if (weakReference != null) {
            iArrZAy = DZJ.ZAy(weakReference.get());
            iArrJXf = DZJ.JXf(this.cMH.get());
        }
        this.blP.ZAy(view, i7, new NJ.ZAy().pc(f5).JXf(f10).ed(f11).ZAy(f12).ed(this.zJF).ZAy(this.Vgq).pc(iArrZAy[0]).ys(iArrZAy[1]).HFI(iArrJXf[0]).qQ(iArrJXf[1]).ZAy(sparseArray).ZAy(z3).ZAy());
        return true;
    }

    private static int ZAy(Context context) {
        if (SEt == Integer.MIN_VALUE) {
            SEt = com.bytedance.sdk.component.utils.hjQ.ys(context, "btn_native_creative");
        }
        return SEt;
    }

    public void ZAy(String str) {
        this.ZAy = str;
    }
}
