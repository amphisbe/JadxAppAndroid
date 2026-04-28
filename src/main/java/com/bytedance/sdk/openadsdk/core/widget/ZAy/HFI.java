package com.bytedance.sdk.openadsdk.core.widget.ZAy;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewTreeObserver;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.component.utils.uH;
import com.bytedance.sdk.openadsdk.GEA.ZAy.ZAy;
import com.bytedance.sdk.openadsdk.core.bzE;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class HFI implements uH.ZAy {
    boolean CjQ;
    float GEA;
    String JEb;
    long NJ;
    float QgL;
    private long RMZ;
    float TH;
    boolean YF;
    Context ZAy;
    long blP;
    float bzE;
    int cMH;
    hjQ ed;
    private boolean gp;
    float par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    WebView f18600pc;
    boolean qQ;
    private final boolean uH;
    boolean uLe;
    private final Handler Vgq = new uH(bzE.ed().getLooper(), this);
    String JXf = "landingpage";
    int HFI = 0;
    private final String Ztl = ".*\\/serp\\?sc=.*&clkt=\\d+$";
    private final String lU = ".*\\/\\?caf_results=.*&clkt=\\d+$";
    ZAy ycf = new ZAy() { // from class: com.bytedance.sdk.openadsdk.core.widget.ZAy.HFI.1
        @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.HFI.ZAy
        public void ZAy() {
            HFI hfi = HFI.this;
            hfi.CjQ = true;
            hfi.HFI();
            HFI hfi2 = HFI.this;
            hfi2.ZAy(2, hfi2.JEb, hfi2.cMH);
        }
    };
    GestureDetector zJF = new GestureDetector(uLe.ZAy(), new GestureDetector.SimpleOnGestureListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.ZAy.HFI.2
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f5, float f10) {
            HFI.this.uLe = true;
            return false;
        }
    });
    int ys = uLe.pc().ju();
    Map<Integer, Long> VN = new HashMap();
    Map<Integer, Float> nZD = new HashMap();
    Map<Integer, Long> lw = new HashMap();
    List<Integer> hjQ = new ArrayList();

    public interface ZAy {
        void ZAy();
    }

    public HFI(WebView webView, hjQ hjq, Context context, boolean z3) {
        this.ed = hjq;
        this.f18600pc = webView;
        this.ZAy = context;
        this.uH = z3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void CjQ() {
        WebBackForwardList webBackForwardListCopyBackForwardList = this.f18600pc.copyBackForwardList();
        if (webBackForwardListCopyBackForwardList != null) {
            int currentIndex = webBackForwardListCopyBackForwardList.getCurrentIndex();
            this.cMH = currentIndex + 1;
            if (this.uH) {
                this.cMH = currentIndex + 2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void HFI() {
        if (this.nZD.get(Integer.valueOf(this.cMH)) != null) {
            return;
        }
        float height = this.f18600pc.getHeight() / DZJ.ed(this.ZAy, this.f18600pc.getContentHeight());
        if (height < 0.0f || height > 1.0f) {
            height = 0.0f;
        }
        this.nZD.put(Integer.valueOf(this.cMH), Float.valueOf(height));
    }

    private void pc(String str) {
        if (qQ()) {
            return;
        }
        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(this.ed, new ZAy.C0095ZAy().ZAy(this.JEb).ed(Uri.decode(str)).ZAy(), this.JXf);
    }

    private boolean qQ() {
        int i7 = this.HFI + 1;
        this.HFI = i7;
        if (i7 > this.ys) {
            return true;
        }
        return ("landingpage".equals(this.JXf) || "landingpage_endcard".equals(this.JXf) || "landingpage_split_screen".equals(this.JXf) || "landingpage_direct".equals(this.JXf) || "landingpage_split_ceiling".equals(this.JXf)) ? false : true;
    }

    private boolean ys() {
        try {
            int i7 = this.cMH;
            if (i7 != 2 && i7 != 3) {
                return false;
            }
            if (Pattern.matches(".*\\/serp\\?sc=.*&clkt=\\d+$", this.JEb)) {
                return true;
            }
            return Pattern.matches(".*\\/\\?caf_results=.*&clkt=\\d+$", this.JEb);
        } catch (Throwable th) {
            VN.JXf("WebArbitrageBehavior", th.toString());
            return false;
        }
    }

    public void JXf(String str) {
        if (this.qQ) {
            this.YF = true;
        }
        if (this.cMH == 1 && !TextUtils.isEmpty(str) && str.contains("query=")) {
            int iIndexOf = str.indexOf("query=") + 6;
            int iIndexOf2 = str.indexOf("&", iIndexOf);
            if (iIndexOf < 0 || iIndexOf2 >= str.length() || iIndexOf2 <= iIndexOf) {
                return;
            }
            pc(str.substring(iIndexOf, iIndexOf2));
        }
    }

    public void ed(String str) {
        this.JEb = str;
        CjQ();
        this.VN.put(Integer.valueOf(this.cMH), Long.valueOf(SystemClock.elapsedRealtime()));
        this.lw.put(Integer.valueOf(this.cMH), Long.valueOf(SystemClock.elapsedRealtime()));
        this.gp = ys();
    }

    public void ZAy(String str) {
        this.JXf = str;
    }

    public void ZAy() {
        ed(this.cMH);
    }

    public void ZAy(int i7) {
        float height = (this.f18600pc.getHeight() + i7) / DZJ.ed(this.ZAy, this.f18600pc.getContentHeight());
        Float f5 = this.nZD.get(Integer.valueOf(this.cMH));
        if (height > (f5 == null ? 0.0f : f5.floatValue())) {
            this.nZD.put(Integer.valueOf(this.cMH), Float.valueOf(height));
        }
    }

    public void ed() {
        this.f18600pc.getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.ZAy.HFI.3
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public void onWindowFocusChanged(boolean z3) {
                if (!z3) {
                    HFI hfi = HFI.this;
                    if (!hfi.CjQ) {
                        hfi.HFI();
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        if (jElapsedRealtime - HFI.this.RMZ >= 50) {
                            HFI hfi2 = HFI.this;
                            hfi2.ZAy(3, hfi2.JEb, hfi2.cMH);
                            HFI.this.RMZ = jElapsedRealtime;
                            return;
                        }
                        return;
                    }
                    hfi.CjQ = false;
                }
                if (z3) {
                    HFI.this.CjQ();
                    HFI hfi3 = HFI.this;
                    hfi3.VN.put(Integer.valueOf(hfi3.cMH), Long.valueOf(SystemClock.elapsedRealtime()));
                }
            }
        });
    }

    private void pc() {
        if (qQ()) {
            return;
        }
        com.bytedance.sdk.openadsdk.GEA.ZAy.ZAy ZAy2 = new ZAy.C0095ZAy().ZAy(this.JEb).ZAy(this.cMH).pc(this.par).ys(this.QgL).HFI(this.GEA).qQ(this.blP).ZAy();
        Message messageObtain = Message.obtain();
        messageObtain.what = 100;
        messageObtain.obj = ZAy2;
        this.Vgq.sendMessageDelayed(messageObtain, 20L);
    }

    private void ed(int i7) {
        if (qQ() || this.hjQ.contains(Integer.valueOf(i7))) {
            return;
        }
        this.hjQ.add(Integer.valueOf(i7));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.bytedance.sdk.openadsdk.pc.JXf.ed(this.ed, new ZAy.C0095ZAy().ZAy(this.JEb).ZAy(this.cMH).cMH(jElapsedRealtime - (this.lw.get(Integer.valueOf(i7)) != null ? r6.longValue() : jElapsedRealtime)).ZAy(), this.JXf);
    }

    public ZAy JXf() {
        return this.ycf;
    }

    private void JXf(int i7) {
        if (qQ()) {
            return;
        }
        HFI();
        this.qQ = true;
        com.bytedance.sdk.openadsdk.GEA.ZAy.ZAy ZAy2 = new ZAy.C0095ZAy().ZAy(this.JEb).ZAy(this.cMH).ZAy(this.par).ed(this.QgL).JXf(this.blP).JXf(i7).ZAy();
        try {
            if (this.gp) {
                WebView.HitTestResult hitTestResult = this.f18600pc.getHitTestResult();
                ZAy2.ZAy(hitTestResult.getExtra());
                ZAy2.ZAy(hitTestResult.getType());
            }
        } catch (Throwable unused) {
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 200;
        messageObtain.obj = ZAy2;
        this.Vgq.sendMessageDelayed(messageObtain, 100L);
    }

    public void ZAy(MotionEvent motionEvent) {
        this.zJF.onTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.par = motionEvent.getX();
            this.QgL = motionEvent.getY();
            this.NJ = SystemClock.elapsedRealtime();
        } else if (action != 1) {
            if (action != 3) {
                return;
            }
            JXf(2);
        } else {
            this.blP = SystemClock.elapsedRealtime() - this.NJ;
            if (ed(motionEvent)) {
                pc();
            } else {
                JXf(1);
            }
        }
    }

    private boolean ed(MotionEvent motionEvent) {
        this.TH = motionEvent.getX();
        float y10 = motionEvent.getY();
        this.bzE = y10;
        float f5 = this.QgL;
        if (y10 - f5 == 0.0f) {
            return false;
        }
        this.GEA = y10 - f5;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(int i7, String str, int i9) {
        if (qQ()) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Long l9 = this.VN.get(Integer.valueOf(i9));
        long jLongValue = l9 != null ? l9.longValue() : jElapsedRealtime;
        Float f5 = this.nZD.get(Integer.valueOf(i9));
        com.bytedance.sdk.openadsdk.pc.JXf.JXf(this.ed, new ZAy.C0095ZAy().ZAy(str).ZAy(i9).CjQ(jElapsedRealtime - jLongValue).JEb(f5 == null ? 0.0f : f5.floatValue()).ed(i7).ZAy(), this.JXf);
    }

    @Override // com.bytedance.sdk.component.utils.uH.ZAy
    public void ZAy(Message message) {
        int i7 = message.what;
        com.bytedance.sdk.openadsdk.GEA.ZAy.ZAy zAy = (com.bytedance.sdk.openadsdk.GEA.ZAy.ZAy) message.obj;
        if (i7 == 100) {
            zAy.pc(this.uLe ? 2 : 1);
            com.bytedance.sdk.openadsdk.pc.JXf.pc(this.ed, zAy, this.JXf);
            this.uLe = false;
        } else if (i7 == 200) {
            if (this.YF) {
                ZAy(1, zAy.JXf(), zAy.pc());
            }
            zAy.JXf(this.YF ? 1 : 0);
            com.bytedance.sdk.openadsdk.pc.JXf.ys(this.ed, zAy, this.JXf);
            this.qQ = false;
            this.YF = false;
        }
    }
}
