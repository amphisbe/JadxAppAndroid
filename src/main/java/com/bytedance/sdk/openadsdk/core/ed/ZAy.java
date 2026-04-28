package com.bytedance.sdk.openadsdk.core.ed;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.utils.YF;
import com.bytedance.sdk.openadsdk.core.CjQ.CjQ;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.utils.NJ;
import com.bytedance.sdk.openadsdk.utils.pOH;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class ZAy extends ed {
    private boolean Dvk;
    private boolean JXf;
    private int OB;
    private WeakReference<InterfaceC0128ZAy> SEt;
    private boolean ZAy;
    private boolean ed;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.ed.ZAy$ZAy, reason: collision with other inner class name */
    public interface InterfaceC0128ZAy {
        long getVideoProgress();
    }

    public ZAy(Context context, hjQ hjq, String str, int i7) {
        super(context, hjq, str, i7);
        this.ZAy = true;
        this.ed = false;
        this.JXf = false;
        this.Dvk = false;
    }

    private boolean CjQ() {
        hjQ hjq = ((ed) this).HFI;
        return hjQ.ys(hjq) && hjq.th() == 1;
    }

    private boolean JEb() {
        return this instanceof CjQ;
    }

    private boolean cMH() {
        hjQ hjq = ((ed) this).HFI;
        if (hjq == null || JEb()) {
            return false;
        }
        if (hjq.GZ() != 5 && hjq.GZ() != 15) {
            return false;
        }
        if (this.OB == 0) {
            this.OB = hjq.GQ();
        }
        ed();
        ZAy();
        JXf();
        if (this.OB == 5 && CjQ() && ZAy() && !ed() && !JXf()) {
            return false;
        }
        int i7 = this.OB;
        return i7 == 1 || i7 == 2 || i7 == 5;
    }

    private boolean pc(View view) {
        if (view == null) {
            return false;
        }
        if ((view instanceof com.bytedance.sdk.openadsdk.core.QgL.ed.HFI) || view.getId() == NJ.Ds || view.getId() == NJ.NK || view.getId() == NJ.bE || view.getId() == NJ.Bc || view.getId() == NJ.XC || view.getId() == 520093726 || view.getId() == NJ.NNl) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        int i7 = 0;
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i7 >= viewGroup.getChildCount()) {
                return false;
            }
            if (pc(viewGroup.getChildAt(i7))) {
                return true;
            }
            i7++;
        }
    }

    public boolean JXf() {
        return false;
    }

    public void ZAy(boolean z3) {
        this.ZAy = z3;
    }

    public boolean ed() {
        return false;
    }

    public void JXf(boolean z3) {
        this.JXf = z3;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0366 A[Catch: Exception -> 0x0378, TryCatch #0 {Exception -> 0x0378, blocks: (B:195:0x0359, B:197:0x0362, B:201:0x0375, B:199:0x0366), top: B:225:0x0359 }] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0375 A[Catch: Exception -> 0x0378, TRY_LEAVE, TryCatch #0 {Exception -> 0x0378, blocks: (B:195:0x0359, B:197:0x0362, B:201:0x0375, B:199:0x0366), top: B:225:0x0359 }] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ff  */
    @Override // com.bytedance.sdk.openadsdk.core.ed.ed, com.bytedance.sdk.openadsdk.core.ed.JXf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ZAy(android.view.View r32, float r33, float r34, float r35, float r36, android.util.SparseArray<com.bytedance.sdk.openadsdk.core.ed.JXf.ZAy> r37, boolean r38) {
        /*
            Method dump skipped, instruction units count: 965
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.ed.ZAy.ZAy(android.view.View, float, float, float, float, android.util.SparseArray, boolean):void");
    }

    public void ed(boolean z3) {
        this.ed = z3;
    }

    private String ed(String str) {
        str.getClass();
        switch (str) {
            case "banner_ad":
                return "banner_call";
            case "open_ad":
                return "open_ad";
            case "embeded_ad":
                return "feed_call";
            case "interaction":
                return "interaction_call";
            case "slide_banner_ad":
                return "banner_call";
            default:
                return "";
        }
    }

    public void pc(boolean z3) {
        this.Dvk = z3;
    }

    public boolean ZAy() {
        hjQ hjq = ((ed) this).HFI;
        if (hjq == null) {
            return true;
        }
        int iEd = uLe.pc().ed(hjq.mwh());
        int iJXf = YF.JXf(uLe.ZAy());
        if (iEd == 1) {
            return pOH.pc(iJXf);
        }
        if (iEd == 2) {
            return pOH.ys(iJXf) || pOH.pc(iJXf) || pOH.HFI(iJXf);
        }
        if (iEd != 3) {
            return iEd != 5 || pOH.pc(iJXf) || pOH.HFI(iJXf);
        }
        return false;
    }

    public void ZAy(InterfaceC0128ZAy interfaceC0128ZAy) {
        this.SEt = new WeakReference<>(interfaceC0128ZAy);
    }
}
