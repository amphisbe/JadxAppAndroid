package com.bytedance.sdk.openadsdk.core.cMH.JXf;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.CjQ.GEA;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.model.uLe;
import com.bytedance.sdk.openadsdk.core.ms;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    private hjQ JXf;
    private JXf ZAy;
    private Context ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.core.cMH.JXf.ZAy f18513pc;

    public static class ZAy {
        public static JXf ZAy(Context context, hjQ hjq) {
            if (uLe.ZAy(hjq)) {
                return new pc(context, hjq);
            }
            return null;
        }
    }

    public ed(Context context, hjQ hjq) {
        this.ed = context;
        this.JXf = hjq;
    }

    public void JXf() {
        JXf jXf = this.ZAy;
        if (jXf != null) {
            jXf.JXf();
        }
    }

    public void ZAy(GEA gea) {
        JXf jXfZAy = ZAy.ZAy(this.ed, this.JXf);
        this.ZAy = jXfZAy;
        if (jXfZAy != null) {
            jXfZAy.ZAy();
            this.ZAy.ZAy(gea);
        }
    }

    public View ed() {
        JXf jXf = this.ZAy;
        if (jXf != null) {
            return jXf.pc();
        }
        return null;
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.cMH.JXf.ZAy zAy) {
        this.f18513pc = zAy;
        JXf jXf = this.ZAy;
        if (jXf != null) {
            jXf.ZAy(zAy);
        }
    }

    public void ZAy(int i7) {
        ms msVarYs;
        JXf jXf = this.ZAy;
        if (!(jXf instanceof pc) || (msVarYs = ((pc) jXf).ys()) == null || msVarYs.ZAy() == null) {
            return;
        }
        msVarYs.ZAy().ZAy(i7);
    }

    public void ZAy() {
        JXf jXf = this.ZAy;
        if (jXf != null) {
            jXf.ed();
        }
    }
}
