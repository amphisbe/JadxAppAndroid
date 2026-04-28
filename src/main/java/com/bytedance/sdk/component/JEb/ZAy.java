package com.bytedance.sdk.component.JEb;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.JEb;
import com.bytedance.sdk.component.utils.Ztl;
import com.bytedance.sdk.component.utils.uH;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ZAy extends JXf implements uH.ZAy {
    private volatile float CjQ;
    private final Context HFI;
    private final int JXf;
    private boolean NJ;
    private long QgL;
    private int TH;
    private View.OnTouchListener VN;
    private float YF;
    private String blP;
    private final int ed;
    private long par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final List<Integer> f18142pc;
    private volatile float qQ;
    private float uLe;
    private final int ys;
    private float JEb = -1.0f;
    private float cMH = -1.0f;
    private final Handler GEA = new uH(JEb.ZAy().getLooper(), this);
    InterfaceC0075ZAy ZAy = new InterfaceC0075ZAy() { // from class: com.bytedance.sdk.component.JEb.ZAy.1
        @Override // com.bytedance.sdk.component.JEb.ZAy.InterfaceC0075ZAy
        public void ZAy() {
            if (ZAy.this.JEb == -1.0f && ZAy.this.cMH == -1.0f && ZAy.this.QgL == -1) {
                float unused = ZAy.this.JEb;
                float unused2 = ZAy.this.cMH;
                ZAy zAy = ZAy.this;
                zAy.JEb = zAy.qQ;
                ZAy zAy2 = ZAy.this;
                zAy2.cMH = zAy2.CjQ;
                ZAy zAy3 = ZAy.this;
                zAy3.QgL = zAy3.par;
                ZAy.this.NJ = true;
            }
            float unused3 = ZAy.this.JEb;
            float unused4 = ZAy.this.cMH;
        }

        @Override // com.bytedance.sdk.component.JEb.ZAy.InterfaceC0075ZAy
        public void ZAy(int i7) {
            ZAy.this.TH = i7;
            ZAy.this.ed();
        }
    };
    private int nZD = -1;
    private final List<Integer> bzE = new ArrayList();

    /* JADX INFO: renamed from: com.bytedance.sdk.component.JEb.ZAy$ZAy, reason: collision with other inner class name */
    public interface InterfaceC0075ZAy {
        void ZAy();

        void ZAy(int i7);
    }

    public ZAy(Context context, int i7, int i9, List<Integer> list, int i10) {
        this.HFI = context;
        if (i7 == -1) {
            this.ed = Ztl.ZAy(context);
        } else {
            this.ed = Ztl.ZAy(context, i7);
        }
        this.JXf = Ztl.ZAy(context, i9);
        this.f18142pc = list;
        this.ys = i10;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        motionEvent.getX();
        motionEvent.getY();
        float x3 = motionEvent.getX();
        float y10 = motionEvent.getY();
        this.par = SystemClock.elapsedRealtime();
        this.qQ = x3;
        this.CjQ = y10;
        if (action == 0) {
            this.uLe = x3;
            this.YF = y10;
        } else if (action == 1 && ZAy(x3, y10, this.uLe, this.YF, this.HFI)) {
            int iZAy = ZAy(this.qQ, this.CjQ, this.par);
            boolean zContains = this.bzE.contains(Integer.valueOf(this.TH));
            ZAy(view, motionEvent, iZAy, !zContains);
            if (!zContains) {
                this.bzE.add(Integer.valueOf(this.TH));
            }
            if (iZAy == 0) {
                motionEvent.setAction(3);
            }
        }
        View.OnTouchListener onTouchListener = this.VN;
        if (onTouchListener != null) {
            return onTouchListener.onTouch(view, motionEvent);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed() {
        this.JEb = -1.0f;
        this.cMH = -1.0f;
        this.QgL = -1L;
    }

    @Override // com.bytedance.sdk.component.JEb.JXf
    public void ZAy(View.OnTouchListener onTouchListener) {
        this.VN = onTouchListener;
    }

    public InterfaceC0075ZAy ZAy() {
        return this.ZAy;
    }

    private void ZAy(View view, MotionEvent motionEvent, int i7, boolean z3) {
        String url;
        JSONObject jSONObject = new JSONObject();
        WebView webView = view instanceof WebView ? (WebView) view : null;
        if (webView != null) {
            try {
                url = webView.getUrl();
            } catch (Throwable unused) {
            }
        } else {
            url = "";
        }
        jSONObject.put("arbi_current_url", url);
        jSONObject.put("click_x", motionEvent.getX());
        jSONObject.put("click_y", motionEvent.getY());
        jSONObject.put("is_interceptor", i7 == 0 ? 1 : 0);
        jSONObject.put("is_first_click", z3 ? 1 : 0);
        jSONObject.put("click_timestamp", System.currentTimeMillis());
        jSONObject.put("arbi_interceptor_type", i7);
        jSONObject.put("current_url_index", this.TH);
        Message messageObtain = Message.obtain();
        messageObtain.what = 100;
        messageObtain.obj = jSONObject;
        this.GEA.sendMessageDelayed(messageObtain, 200L);
    }

    public void ZAy(String str) {
        this.blP = str;
    }

    private int ZAy(float f5, float f10, long j) {
        if (this.JEb == -1.0f && this.cMH == -1.0f && this.QgL == -1) {
            return 1;
        }
        if (!this.f18142pc.contains(Integer.valueOf(this.TH))) {
            return 2;
        }
        if (j - this.QgL > this.ys) {
            ed();
            return 3;
        }
        float fAbs = Math.abs(f5 - this.JEb);
        float fAbs2 = Math.abs(f10 - this.cMH);
        if (fAbs <= this.ed / 2.0f && fAbs2 <= this.JXf / 2.0f) {
            return 0;
        }
        ed();
        return 4;
    }

    @Override // com.bytedance.sdk.component.utils.uH.ZAy
    public void ZAy(Message message) {
        int i7 = message.what;
        Object obj = message.obj;
        JSONObject jSONObject = new JSONObject();
        if (i7 == 100) {
            if (obj instanceof JSONObject) {
                jSONObject = (JSONObject) obj;
                try {
                    jSONObject.put("is_trigger_jump", this.NJ ? 1 : 0);
                    this.NJ = false;
                } catch (Throwable unused) {
                }
            }
            if (com.bytedance.sdk.component.JEb.ZAy.ZAy.ZAy().ed() != null) {
                com.bytedance.sdk.component.JEb.ZAy.ZAy.ZAy().ed().ZAy(this.blP, "arbitrage_click_event", jSONObject);
            }
        }
    }
}
