package com.bytedance.sdk.openadsdk.core.CjQ;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.core.QgL.ed.HFI;
import com.bytedance.sdk.openadsdk.core.Ztl;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.pOH;

/* JADX INFO: loaded from: classes.dex */
public abstract class ZAy extends com.bytedance.sdk.openadsdk.core.ys.JXf {
    protected int CjQ;
    protected String HFI;
    protected int JEb;
    protected com.bytedance.sdk.openadsdk.core.model.hjQ JXf;
    protected String QgL;
    private com.bytedance.sdk.openadsdk.pc.qQ ZAy;
    protected boolean cMH;
    protected Context ed;
    protected boolean par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    protected com.bytedance.sdk.openadsdk.JXf.JXf f18470pc;
    protected int qQ;
    protected TTDislikeDialogAbstract ys;

    public ZAy(Context context) {
        super(context);
        this.HFI = "embeded_ad";
        this.cMH = true;
        this.par = true;
        setTag("tt_express_backup_fl_tag_26");
    }

    public void ZAy() {
        TTDislikeDialogAbstract tTDislikeDialogAbstract = this.ys;
        if (tTDislikeDialogAbstract != null) {
            tTDislikeDialogAbstract.show();
            return;
        }
        com.bytedance.sdk.openadsdk.JXf.JXf jXf = this.f18470pc;
        if (jXf != null) {
            jXf.ZAy();
        } else {
            TTDelegateActivity.ZAy(this.JXf, (String) null);
        }
    }

    public abstract void ZAy(View view, int i7, com.bytedance.sdk.openadsdk.core.model.NJ nj);

    public String getDescription() {
        return !TextUtils.isEmpty(this.JXf.BVN()) ? this.JXf.BVN() : !TextUtils.isEmpty(this.JXf.Uw()) ? this.JXf.Uw() : "";
    }

    public String getNameOrSource() {
        com.bytedance.sdk.openadsdk.core.model.hjQ hjq = this.JXf;
        return hjq == null ? "" : (hjq.VR() == null || TextUtils.isEmpty(this.JXf.VR().ed())) ? !TextUtils.isEmpty(this.JXf.gK()) ? this.JXf.gK() : "" : this.JXf.VR().ed();
    }

    public float getRealHeight() {
        return DZJ.JXf(this.ed, this.CjQ);
    }

    public float getRealWidth() {
        return DZJ.JXf(this.ed, this.qQ);
    }

    @Override // android.view.View
    public Object getTag() {
        return "tt_express_backup_fl_tag_26";
    }

    public String getTitle() {
        return (this.JXf.VR() == null || TextUtils.isEmpty(this.JXf.VR().ed())) ? !TextUtils.isEmpty(this.JXf.gK()) ? this.JXf.gK() : !TextUtils.isEmpty(this.JXf.BVN()) ? this.JXf.BVN() : "" : this.JXf.VR().ed();
    }

    public com.bytedance.sdk.openadsdk.core.QgL.ed.HFI getVideoView() {
        com.bytedance.sdk.openadsdk.core.QgL.ed.HFI hfi;
        com.bytedance.sdk.openadsdk.core.model.hjQ hjq = this.JXf;
        if (hjq != null && this.ed != null) {
            if (com.bytedance.sdk.openadsdk.core.model.hjQ.ys(hjq)) {
                try {
                    hfi = new com.bytedance.sdk.openadsdk.core.QgL.ed.HFI(this.ed, this.JXf, this.HFI, true, false, this.ZAy);
                    hfi.setVideoCacheUrl(this.QgL);
                    hfi.setControllerStatusCallBack(new HFI.ed() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.ZAy.2
                        @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.HFI.ed
                        public void ZAy(boolean z3, long j, long j9, long j10, boolean z7) {
                        }
                    });
                    hfi.setIsAutoPlay(this.cMH);
                    hfi.ZAy(this.par, "bannerGetVideoView");
                } catch (Throwable unused) {
                    hfi = null;
                }
                if (!com.bytedance.sdk.openadsdk.core.model.hjQ.ys(this.JXf) && hfi != null && hfi.ZAy(0L, true, false)) {
                    return hfi;
                }
            } else {
                hfi = null;
                if (!com.bytedance.sdk.openadsdk.core.model.hjQ.ys(this.JXf)) {
                }
            }
        }
        return null;
    }

    public void setDislikeInner(Ztl ztl) {
        if (ztl instanceof com.bytedance.sdk.openadsdk.JXf.JXf) {
            this.f18470pc = (com.bytedance.sdk.openadsdk.JXf.JXf) ztl;
        }
    }

    public void setDislikeOuter(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        com.bytedance.sdk.openadsdk.core.model.hjQ hjq;
        if (tTDislikeDialogAbstract != null && (hjq = this.JXf) != null) {
            tTDislikeDialogAbstract.setMaterialMeta(hjq.ae(), this.JXf.bZe());
        }
        this.ys = tTDislikeDialogAbstract;
    }

    @Override // android.view.View
    public void setTag(Object obj) {
        super.setTag("tt_express_backup_fl_tag_26");
    }

    public ZAy(Context context, String str) {
        super(context);
        this.HFI = "embeded_ad";
        this.cMH = true;
        this.par = true;
        this.QgL = str;
        setTag("tt_express_backup_fl_tag_26");
    }

    public void ZAy(View view, boolean z3) {
        com.bytedance.sdk.openadsdk.core.ed.ed edVar;
        if (view == null) {
            return;
        }
        if (z3) {
            Context context = this.ed;
            com.bytedance.sdk.openadsdk.core.model.hjQ hjq = this.JXf;
            String str = this.HFI;
            edVar = new com.bytedance.sdk.openadsdk.core.ed.ZAy(context, hjq, str, pOH.ZAy(str));
        } else {
            Context context2 = this.ed;
            com.bytedance.sdk.openadsdk.core.model.hjQ hjq2 = this.JXf;
            String str2 = this.HFI;
            edVar = new com.bytedance.sdk.openadsdk.core.ed.ed(context2, hjq2, str2, pOH.ZAy(str2));
        }
        view.setOnTouchListener(edVar);
        view.setOnClickListener(edVar);
        edVar.ZAy(new ed() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.ZAy.1
            @Override // com.bytedance.sdk.openadsdk.core.CjQ.ed
            public void ZAy(View view2, int i7, com.bytedance.sdk.openadsdk.core.model.NJ nj) {
                ZAy.this.ZAy(view2, i7, nj);
            }
        });
    }

    public void ZAy(int i7) {
        this.par = com.bytedance.sdk.openadsdk.core.uLe.pc().ed(String.valueOf(this.JEb));
        int iEd = com.bytedance.sdk.openadsdk.core.uLe.pc().ed(i7);
        if (3 == iEd) {
            this.cMH = false;
            return;
        }
        int iJXf = com.bytedance.sdk.component.utils.YF.JXf(com.bytedance.sdk.openadsdk.core.uLe.ZAy());
        if (1 != iEd || !pOH.pc(iJXf)) {
            if (2 == iEd) {
                if (pOH.ys(iJXf) || pOH.pc(iJXf) || pOH.HFI(iJXf)) {
                    this.cMH = true;
                    return;
                }
                return;
            }
            if (5 != iEd) {
                return;
            }
            if (!pOH.pc(iJXf) && !pOH.HFI(iJXf)) {
                return;
            }
        }
        this.cMH = true;
    }

    public void ZAy(View view) {
        com.bytedance.sdk.openadsdk.core.model.hjQ hjq = this.JXf;
        if (hjq == null || hjq.JA() == null || view == null) {
            return;
        }
        ZAy(view, this.JXf.th() == 1 && this.cMH);
    }
}
