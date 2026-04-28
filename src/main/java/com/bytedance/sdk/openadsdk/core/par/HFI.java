package com.bytedance.sdk.openadsdk.core.par;

import android.os.Handler;
import android.util.Pair;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class HFI {
    final Set<Pair<View, FriendlyObstructionPurpose>> ZAy = new HashSet();
    private qQ ed;

    private HFI() {
        ys.ZAy(uLe.ZAy());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void CjQ() {
        qQ qQVar = this.ed;
        if (qQVar != null) {
            try {
                qQVar.JXf();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void HFI() {
        if (this.ed != null) {
            try {
                ZAy((View) null, (FriendlyObstructionPurpose) null);
                this.ed.ed();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qQ() {
        qQ qQVar = this.ed;
        if (qQVar != null) {
            try {
                qQVar.pc();
            } catch (Throwable unused) {
            }
        }
    }

    private Handler ys() {
        return com.bytedance.sdk.component.utils.JEb.ed();
    }

    public void pc() {
        if (com.bykv.vk.openvk.ZAy.ZAy.ed.ed.ZAy.ZAy()) {
            CjQ();
        } else {
            ys().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.par.HFI.7
                @Override // java.lang.Runnable
                public void run() {
                    HFI.this.CjQ();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed(WebView webView) {
        try {
            if (this.ed == null) {
                this.ed = CjQ.ZAy(webView);
            }
        } catch (Throwable th) {
            VN.JXf("createWebViewSession failed : ".concat(String.valueOf(th)), new Object[0]);
            HashMap map = new HashMap();
            map.put("scene", "createWebViewSession");
            map.put(PglCryptUtils.KEY_MESSAGE, th.getMessage());
            ys.ZAy(map);
        }
    }

    public void JXf() {
        if (com.bykv.vk.openvk.ZAy.ZAy.ed.ed.ZAy.ZAy()) {
            qQ();
        } else {
            ys().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.par.HFI.6
                @Override // java.lang.Runnable
                public void run() {
                    HFI.this.qQ();
                }
            });
        }
    }

    public static HFI ZAy() {
        return new HFI();
    }

    public void ZAy(final WebView webView) {
        if (webView == null || this.ed != null) {
            return;
        }
        if (com.bykv.vk.openvk.ZAy.ZAy.ed.ed.ZAy.ZAy()) {
            ed(webView);
        } else {
            ys().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.par.HFI.1
                @Override // java.lang.Runnable
                public void run() {
                    HFI.this.ed(webView);
                }
            });
        }
    }

    public void ed() {
        if (com.bykv.vk.openvk.ZAy.ZAy.ed.ed.ZAy.ZAy()) {
            HFI();
        } else {
            ys().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.par.HFI.4
                @Override // java.lang.Runnable
                public void run() {
                    HFI.this.HFI();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed(boolean z3, float f5) {
        if (this.ed != null) {
            try {
                ZAy((View) null, (FriendlyObstructionPurpose) null);
                this.ed.ZAy(z3, f5);
            } catch (Throwable unused) {
            }
        }
    }

    public void ZAy(final View view, final hjQ hjq) {
        if (this.ed != null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.model.pc pcVarAM = hjq.AM();
        final Set<cMH> setEd = pcVarAM != null ? pcVarAM.ed() : null;
        if (view == null || setEd == null) {
            return;
        }
        if (com.bykv.vk.openvk.ZAy.ZAy.ed.ed.ZAy.ZAy()) {
            ZAy(view, setEd, hjq);
        } else {
            ys().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.par.HFI.3
                @Override // java.lang.Runnable
                public void run() {
                    HFI.this.ZAy(view, (Set<cMH>) setEd, hjq);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        qQ qQVar = this.ed;
        try {
            if (qQVar == null) {
                if (view == null || friendlyObstructionPurpose == null) {
                    return;
                }
                this.ZAy.add(new Pair<>(view, friendlyObstructionPurpose));
                return;
            }
            if (view != null && friendlyObstructionPurpose != null) {
                qQVar.ZAy(view, friendlyObstructionPurpose);
            }
            if (this.ZAy.size() > 0) {
                qQVar.ZAy(this.ZAy);
                this.ZAy.clear();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(View view, Set<cMH> set, hjQ hjq) {
        try {
            if (this.ed == null) {
                this.ed = CjQ.ZAy(view, set);
                if (hjq.EuA()) {
                    return;
                }
                com.bytedance.sdk.openadsdk.pc.JXf.ed(hjq, hjq.pc(), "track_create", (JSONObject) null);
            }
        } catch (Throwable th) {
            VN.JXf("createVideoSession failed : ".concat(String.valueOf(th)), new Object[0]);
            HashMap map = new HashMap();
            map.put("scene", "createVideoSession");
            map.put(PglCryptUtils.KEY_MESSAGE, th.getMessage());
            ys.ZAy(map);
        }
    }

    public void ed(long j, boolean z3) {
        qQ qQVar = this.ed;
        if (qQVar != null) {
            try {
                qQVar.ZAy(j / 1000.0f, z3);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed(boolean z3) {
        qQ qQVar = this.ed;
        if (qQVar != null) {
            try {
                qQVar.ZAy(z3);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed(int i7) {
        qQ qQVar = this.ed;
        if (qQVar != null) {
            try {
                qQVar.ed(i7);
            } catch (Throwable unused) {
            }
        }
    }

    public void ZAy(final boolean z3, final float f5) {
        if (com.bykv.vk.openvk.ZAy.ZAy.ed.ed.ZAy.ZAy()) {
            ed(z3, f5);
        } else {
            ys().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.par.HFI.5
                @Override // java.lang.Runnable
                public void run() {
                    HFI.this.ed(z3, f5);
                }
            });
        }
    }

    public void ZAy(final View view, final FriendlyObstructionPurpose friendlyObstructionPurpose) {
        if (com.bykv.vk.openvk.ZAy.ZAy.ed.ed.ZAy.ZAy()) {
            ed(view, friendlyObstructionPurpose);
        } else {
            ys().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.par.HFI.8
                @Override // java.lang.Runnable
                public void run() {
                    HFI.this.ed(view, friendlyObstructionPurpose);
                }
            });
        }
    }

    public void ZAy(final long j, final boolean z3) {
        if (com.bykv.vk.openvk.ZAy.ZAy.ed.ed.ZAy.ZAy()) {
            ed(j, z3);
        } else {
            ys().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.par.HFI.9
                @Override // java.lang.Runnable
                public void run() {
                    HFI.this.ed(j, z3);
                }
            });
        }
    }

    public void ZAy(final boolean z3) {
        if (com.bykv.vk.openvk.ZAy.ZAy.ed.ed.ZAy.ZAy()) {
            ed(z3);
        } else {
            ys().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.par.HFI.10
                @Override // java.lang.Runnable
                public void run() {
                    HFI.this.ed(z3);
                }
            });
        }
    }

    public void ZAy(final int i7) {
        if (com.bykv.vk.openvk.ZAy.ZAy.ed.ed.ZAy.ZAy()) {
            ed(i7);
        } else {
            ys().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.par.HFI.2
                @Override // java.lang.Runnable
                public void run() {
                    HFI.this.ed(i7);
                }
            });
        }
    }
}
