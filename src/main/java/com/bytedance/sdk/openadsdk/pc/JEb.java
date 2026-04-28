package com.bytedance.sdk.openadsdk.pc;

import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class JEb {
    private final WebView CjQ;
    private int HFI;
    private final hjQ ZAy;
    private long cMH;
    private int qQ;
    private final boolean ys;
    private String JEb = "landingpage";
    private final Map<Integer, Long> ed = new HashMap();
    private final List<Integer> JXf = new ArrayList();

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final Map<Integer, String> f18625pc = new HashMap();

    public JEb(hjQ hjq, WebView webView, boolean z3) {
        this.ZAy = hjq;
        this.CjQ = webView;
        this.ys = z3;
    }

    public void JXf(String str) {
        this.JEb = str;
    }

    public void ZAy(String str, int i7) {
        if (this.ys) {
            i7++;
        }
        if (ZAy(true)) {
            JXf.ZAy(this.ZAy, this.JEb, this.HFI, str, i7);
            this.f18625pc.put(Integer.valueOf(this.HFI), str);
            this.cMH = SystemClock.elapsedRealtime();
        }
    }

    public void ed(String str) {
        String str2 = this.f18625pc.get(Integer.valueOf(this.HFI));
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        String str3 = str2;
        int i7 = this.HFI;
        if (i7 > 0) {
            JXf.ZAy(this.ZAy, this.JEb, i7, str3, str, 1);
        }
    }

    private void ed(boolean z3) {
        try {
            WebBackForwardList webBackForwardListCopyBackForwardList = this.CjQ.copyBackForwardList();
            if (webBackForwardListCopyBackForwardList != null) {
                if (z3) {
                    int currentIndex = webBackForwardListCopyBackForwardList.getCurrentIndex();
                    this.HFI = currentIndex + 1;
                    if (this.ys) {
                        this.HFI = currentIndex + 2;
                        return;
                    }
                    return;
                }
                int currentIndex2 = webBackForwardListCopyBackForwardList.getCurrentIndex();
                this.qQ = currentIndex2 + 1;
                if (this.ys) {
                    this.qQ = currentIndex2 + 2;
                }
            }
        } catch (Throwable th) {
            VN.JXf("ArbitrageLandingLog", th.toString());
        }
    }

    public void ZAy(String str) {
        if (ZAy(false)) {
            JXf.ZAy(this.ZAy, this.JEb, this.HFI, str, SystemClock.elapsedRealtime() - this.cMH);
        }
    }

    public void ZAy(WebView webView, String str) {
        hjQ hjq = this.ZAy;
        if (hjq == null || !com.bytedance.sdk.component.JEb.ed.ZAy(hjq.VN().ed(), str)) {
            return;
        }
        String str2 = this.f18625pc.get(Integer.valueOf(this.HFI));
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        JXf.ZAy(this.ZAy, this.JEb, this.HFI, str2, str, 2);
    }

    private boolean ZAy(boolean z3) {
        int i7 = z3 ? this.HFI : this.qQ;
        ed(z3);
        int i9 = z3 ? this.HFI : this.qQ;
        return i9 > 0 && i9 != i7;
    }
}
