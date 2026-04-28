package com.bytedance.sdk.openadsdk.VN.ZAy;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.QgL.HFI;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.utils.DZJ;

/* JADX INFO: loaded from: classes.dex */
public class ed extends ZAy {
    private String HFI;
    private HFI JXf;
    private volatile boolean ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final FrameLayout f18334pc;
    private FrameLayout ys;

    public ed(Context context, hjQ hjq, int i7, boolean z3, FrameLayout frameLayout, String str) {
        super(context, hjq, i7, z3, frameLayout);
        this.f18334pc = frameLayout;
        this.HFI = str;
        ed(false);
        int iJXf = DZJ.JXf(context);
        int iYs = DZJ.ys(context);
        if (i7 == 1) {
            if (iJXf <= iYs) {
                this.ZAy.layout(0, 0, iJXf, iYs);
                return;
            }
        } else {
            if (i7 != 2) {
                return;
            }
            if (iJXf > iYs) {
                this.ZAy.layout(0, 0, iJXf, iYs);
                return;
            }
        }
        this.ZAy.layout(0, 0, iYs, iJXf);
    }

    public String CjQ() {
        return this.HFI;
    }

    public void qQ() {
        super.ZAy(true, new HFI() { // from class: com.bytedance.sdk.openadsdk.VN.ZAy.ed.1
            @Override // com.bytedance.sdk.openadsdk.QgL.HFI
            public void ZAy() {
                if (ed.this.JXf != null) {
                    ed.this.JXf.ZAy();
                } else {
                    ed.this.ed = true;
                }
            }
        });
    }

    public void ZAy(FrameLayout frameLayout, HFI hfi) {
        this.ys = frameLayout;
        frameLayout.addView(this.f18334pc);
        this.JXf = hfi;
        if (this.ed) {
            this.JXf.ZAy();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.VN.ZAy.ZAy
    public void ZAy() {
        this.ys.setVisibility(0);
        super.ZAy();
    }
}
