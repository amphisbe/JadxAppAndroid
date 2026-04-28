package com.bytedance.sdk.component.adexpress.ed;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.component.adexpress.ed.cMH;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;

/* JADX INFO: loaded from: classes.dex */
public class ed implements cMH {
    private int HFI;
    private ThemeStatusBroadcastReceiver JXf;
    private Context ZAy;
    private com.bytedance.sdk.component.adexpress.dynamic.ZAy.ZAy ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private CjQ f18229pc;
    private TH ys;

    public ed(Context context, TH th, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z3, com.bytedance.sdk.component.adexpress.dynamic.ys.CjQ cjQ, CjQ cjQ2, com.bytedance.sdk.component.adexpress.dynamic.HFI.ZAy zAy, com.bytedance.sdk.component.adexpress.dynamic.ZAy.ZAy zAy2) {
        this.ZAy = context;
        this.ys = th;
        this.JXf = themeStatusBroadcastReceiver;
        this.f18229pc = cjQ2;
        if (zAy2 != null) {
            this.ed = zAy2;
        } else {
            this.ed = new com.bytedance.sdk.component.adexpress.dynamic.ZAy.ZAy(context, themeStatusBroadcastReceiver, z3, cjQ, th, zAy);
        }
        this.ed.ZAy(this.f18229pc);
        if (cjQ instanceof com.bytedance.sdk.component.adexpress.dynamic.ys.qQ) {
            this.HFI = 3;
        } else {
            this.HFI = 2;
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.cMH
    public boolean ZAy(final cMH.ZAy zAy) {
        this.ys.ys().ZAy(this.HFI);
        this.ed.ZAy(new qQ() { // from class: com.bytedance.sdk.component.adexpress.ed.ed.1
            @Override // com.bytedance.sdk.component.adexpress.ed.qQ
            public void ZAy(View view, bzE bze) {
                if (zAy.JXf()) {
                    return;
                }
                ed.this.ys.ys().ys(ed.this.HFI);
                ed.this.ys.ys().HFI(ed.this.HFI);
                ed.this.ys.ys().cMH();
                GEA geaEd = zAy.ed();
                if (geaEd == null) {
                    return;
                }
                geaEd.ZAy(ed.this.ed, bze);
                zAy.ZAy(true);
            }

            @Override // com.bytedance.sdk.component.adexpress.ed.qQ
            public void ZAy(int i7, String str) {
                ed.this.ys.ys().ZAy(ed.this.HFI, i7, str, zAy.ed(ed.this));
                if (zAy.ed(ed.this)) {
                    zAy.ZAy(ed.this);
                    return;
                }
                GEA geaEd = zAy.ed();
                if (geaEd == null) {
                    return;
                }
                geaEd.a_(i7);
            }
        });
        return true;
    }

    public com.bytedance.sdk.component.adexpress.dynamic.pc ed() {
        com.bytedance.sdk.component.adexpress.dynamic.ZAy.ZAy zAy = this.ed;
        if (zAy != null) {
            return zAy.pc();
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.cMH
    public void ZAy() {
        com.bytedance.sdk.component.adexpress.dynamic.ZAy.ZAy zAy = this.ed;
        if (zAy != null) {
            zAy.ed();
        }
    }
}
