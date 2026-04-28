package com.bytedance.sdk.component.adexpress.ed;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.component.adexpress.ed.cMH;

/* JADX INFO: loaded from: classes.dex */
public class HFI implements cMH {
    private TH JXf;
    private Context ZAy;
    private ZAy ed;

    public HFI(Context context, TH th, ZAy zAy) {
        this.ZAy = context;
        this.ed = zAy;
        this.JXf = th;
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.cMH
    public void ZAy() {
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.cMH
    public boolean ZAy(final cMH.ZAy zAy) {
        this.JXf.ys().HFI();
        this.ed.ZAy(new qQ() { // from class: com.bytedance.sdk.component.adexpress.ed.HFI.1
            @Override // com.bytedance.sdk.component.adexpress.ed.qQ
            public void ZAy(View view, bzE bze) {
                if (zAy.JXf()) {
                    return;
                }
                GEA geaEd = zAy.ed();
                if (geaEd != null) {
                    geaEd.ZAy(HFI.this.ed, bze);
                }
                zAy.ZAy(true);
            }

            @Override // com.bytedance.sdk.component.adexpress.ed.qQ
            public void ZAy(int i7, String str) {
                GEA geaEd = zAy.ed();
                if (geaEd != null) {
                    geaEd.a_(i7);
                }
            }
        });
        return true;
    }

    public void ZAy(JXf jXf) {
        this.ed.ZAy(jXf);
    }
}
