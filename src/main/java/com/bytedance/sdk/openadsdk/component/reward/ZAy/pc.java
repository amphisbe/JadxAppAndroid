package com.bytedance.sdk.openadsdk.component.reward.ZAy;

import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.ed.JXf;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class pc {
    private final String JXf;
    com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.HFI ZAy;
    private final hjQ ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private boolean f18439pc;
    private final com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy ys;

    public interface ZAy {
        void ZAy(View view, float f5, float f10, float f11, float f12, SparseArray<JXf.ZAy> sparseArray, int i7, int i9, int i10);

        void ZAy(String str, JSONObject jSONObject);
    }

    public pc(com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy) {
        this.ys = zAy;
        this.ed = zAy.ed;
        this.JXf = zAy.ys;
    }

    private void pc() {
        if (!com.bytedance.sdk.openadsdk.multipro.ed.JXf() && this.ed.Ds() == 4) {
            this.ZAy = com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.qQ.ZAy(this.ys.bE, this.JXf);
        }
        if (this.ZAy == null) {
            this.ZAy = com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.qQ.ZAy(this.ys.DZJ, this.JXf);
        }
    }

    public com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.HFI JXf() {
        return this.ZAy;
    }

    public void ZAy() {
        if (this.f18439pc) {
            return;
        }
        this.f18439pc = true;
        pc();
    }

    public void ed() {
        com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.HFI hfi = this.ZAy;
        if (hfi != null) {
            hfi.JXf(this.ed);
        }
    }

    public void ZAy(View view, float f5, float f10, float f11, float f12, SparseArray<JXf.ZAy> sparseArray, int i7, int i9, int i10, ZAy zAy) {
        if (this.ZAy != null) {
            int id = view.getId();
            if (id == com.bytedance.sdk.openadsdk.utils.NJ.ys) {
                zAy.ZAy("click_play_star_level", null);
                return;
            }
            if (id == com.bytedance.sdk.openadsdk.utils.NJ.f18685pc) {
                zAy.ZAy("click_play_star_nums", null);
                return;
            } else if (id == com.bytedance.sdk.openadsdk.utils.NJ.JXf) {
                zAy.ZAy("click_play_source", null);
                return;
            } else {
                if (id == com.bytedance.sdk.openadsdk.utils.NJ.ed) {
                    zAy.ZAy("click_play_logo", null);
                    return;
                }
                return;
            }
        }
        zAy.ZAy(view, f5, f10, f11, f12, sparseArray, i7, i9, i10);
    }
}
