package com.bytedance.sdk.openadsdk.core.cMH.JXf;

import android.R;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import com.bytedance.sdk.component.JEb.HFI;
import com.bytedance.sdk.component.adexpress.ed.bzE;
import com.bytedance.sdk.component.adexpress.ed.par;
import com.bytedance.sdk.openadsdk.core.CjQ.GEA;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.model.uLe;
import com.bytedance.sdk.openadsdk.core.ms;
import com.bytedance.sdk.openadsdk.core.widget.ZAy.ys;
import com.bytedance.sdk.openadsdk.utils.NK;
import com.bytedance.sdk.openadsdk.utils.blP;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class pc implements par, JXf<HFI> {
    private ZAy HFI;
    private HFI JXf;
    private Context ZAy;
    private hjQ ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private ms f18514pc;
    private int qQ;
    private String ys;

    public pc(Context context, hjQ hjq) {
        this.qQ = 1;
        this.ZAy = context;
        this.ed = hjq;
        this.qQ = hjq.lAz();
        this.ys = uLe.ed(this.ed).ZAy(this.qQ == 1);
    }

    private void CjQ() {
        ms msVar = new ms(this.ZAy);
        this.f18514pc = msVar;
        msVar.ed(this.JXf).ZAy(this.ed).JXf(this.ed.dsM()).pc(this.ed.ae()).ys(this.ed.yt()).ZAy(com.bytedance.sdk.openadsdk.core.CjQ.ZAy.ed.ZAy(0.0f, 0.0f, false, this.ed, null, null)).ZAy(this).ZAy(this.JXf);
    }

    private void qQ() {
        this.JXf.setBackgroundColor(0);
        this.JXf.setBackgroundResource(R.color.transparent);
        this.JXf.setVisibility(8);
        ZAy(this.JXf);
        if (this.ed != null) {
            this.JXf.setWebViewClient(new ys(this.ZAy, this.f18514pc, this.ed.dsM(), null, false));
        }
        com.bytedance.sdk.component.adexpress.ys.ys.ZAy().ZAy(this.JXf, this.f18514pc);
        this.JXf.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.ZAy.pc(this.f18514pc));
    }

    @Override // com.bytedance.sdk.openadsdk.core.cMH.JXf.JXf
    /* JADX INFO: renamed from: HFI, reason: merged with bridge method [inline-methods] */
    public HFI pc() {
        return this.JXf;
    }

    @Override // com.bytedance.sdk.openadsdk.core.cMH.JXf.JXf
    public void JXf() {
        ms msVar = this.f18514pc;
        if (msVar != null) {
            msVar.JXf();
        }
        this.f18514pc = null;
        try {
            HFI hfi = this.JXf;
            if (hfi != null) {
                ViewGroup viewGroup = (ViewGroup) hfi.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(this.JXf);
                }
                this.JXf.NJ();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.par
    public void ZAy(View view, int i7, com.bytedance.sdk.component.adexpress.JXf jXf) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.cMH.JXf.JXf
    public void ed() {
        if (TextUtils.isEmpty(this.ys)) {
            this.JXf.setVisibility(8);
        } else {
            this.JXf.a_(this.ys);
        }
    }

    public ms ys() {
        return this.f18514pc;
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.par
    public void ZAy(bzE bze) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.cMH.JXf.JXf
    public void ZAy() {
        this.JXf = new HFI(this.ZAy);
        qQ();
        CjQ();
        NK.ZAy(this.JXf, false, this.ed.uyq(), false, new NK.ed() { // from class: com.bytedance.sdk.openadsdk.core.cMH.JXf.pc.1
            @Override // com.bytedance.sdk.openadsdk.utils.NK.ed
            public void ZAy(View view, boolean z3) {
            }

            @Override // com.bytedance.sdk.openadsdk.utils.NK.ed
            public void ed() {
                pc.this.ZAy(false);
            }

            @Override // com.bytedance.sdk.openadsdk.utils.NK.ed
            public void ZAy(boolean z3) {
                pc.this.ZAy(z3);
            }

            @Override // com.bytedance.sdk.openadsdk.utils.NK.ed
            public void ZAy() {
                pc.this.ZAy(true);
            }
        }, null);
    }

    @Override // com.bytedance.sdk.openadsdk.core.cMH.JXf.JXf
    public void ZAy(ZAy zAy) {
        this.HFI = zAy;
    }

    private void ZAy(HFI hfi) {
        if (hfi == null) {
            return;
        }
        try {
            com.bytedance.sdk.openadsdk.core.widget.ZAy.JXf.ZAy(this.ZAy).ZAy(false).ZAy(hfi.getWebView());
            hfi.setVerticalScrollBarEnabled(false);
            hfi.setHorizontalScrollBarEnabled(false);
            com.bytedance.sdk.openadsdk.core.widget.ZAy.JXf.ZAy(hfi);
            hfi.bzE();
            hfi.setUserAgentString(blP.ZAy(hfi.getWebView(), 7502));
            hfi.setMixedContentMode(0);
            hfi.setJavaScriptEnabled(true);
            hfi.setJavaScriptCanOpenWindowsAutomatically(true);
            hfi.setDomStorageEnabled(true);
            hfi.setDatabaseEnabled(true);
            hfi.setAllowFileAccess(false);
            hfi.setSupportZoom(true);
            hfi.setBuiltInZoomControls(true);
            hfi.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
            hfi.setUseWideViewPort(true);
            hfi.setCacheMode(-1);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.cMH.JXf.JXf
    public void ZAy(GEA gea) {
        ms msVar = this.f18514pc;
        if (msVar != null) {
            msVar.ZAy(gea);
        }
    }

    public void ZAy(boolean z3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("visibleState", !z3 ? 1 : 0);
        } catch (Exception e2) {
            e2.getMessage();
        }
        this.f18514pc.ZAy("visibleStateChange", jSONObject);
    }
}
