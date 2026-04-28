package com.bytedance.sdk.component.JEb;

import android.content.Context;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.utils.VN;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class pc extends JXf {
    private float CjQ;
    private View.OnTouchListener HFI;
    private float JEb;
    private final long JXf;
    private final View.OnTouchListener ZAy;
    private String cMH;
    private final int ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final Context f18143pc;
    private long qQ = -1;
    private final HFI ys;

    public pc(Context context, View.OnTouchListener onTouchListener, int i7, long j, HFI hfi) {
        this.f18143pc = context;
        this.ZAy = onTouchListener;
        this.ed = i7;
        this.JXf = j;
        this.ys = hfi;
    }

    private boolean ZAy(long j) {
        long j9 = this.qQ;
        if (j9 == -1) {
            this.qQ = j;
            return false;
        }
        int i7 = this.ed;
        if (i7 == 1) {
            if (j - j9 <= this.JXf) {
                return true;
            }
            this.qQ = j;
            return false;
        }
        if (i7 == 2) {
            if (j - j9 <= this.JXf) {
                this.qQ = j;
                return true;
            }
            this.qQ = j;
        }
        return false;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        motionEvent.getX();
        motionEvent.getY();
        float x3 = motionEvent.getX();
        float y10 = motionEvent.getY();
        if (action == 0) {
            this.CjQ = x3;
            this.JEb = y10;
        } else if (action == 1 && ZAy(x3, y10, this.CjQ, this.JEb, this.f18143pc)) {
            if (ZAy(SystemClock.elapsedRealtime())) {
                motionEvent.setAction(3);
                ZAy(1, x3, y10);
            } else {
                ZAy(0, x3, y10);
            }
        }
        View.OnTouchListener onTouchListener = this.ZAy;
        if (onTouchListener != null) {
            onTouchListener.onTouch(view, motionEvent);
        }
        View.OnTouchListener onTouchListener2 = this.HFI;
        if (onTouchListener2 != null) {
            onTouchListener2.onTouch(view, motionEvent);
        }
        return false;
    }

    private void ZAy(int i7, float f5, float f10) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("is_interceptor", i7);
            jSONObject2.put("click_x", f5);
            jSONObject2.put("click_y", f10);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("lp_click_type", this.ed);
            jSONObject3.put("lp_click_interval", this.JXf);
            jSONObject2.put("pag_json_data", jSONObject3.toString());
            jSONObject.put("ad_extra_data", jSONObject2.toString());
        } catch (Throwable th) {
            VN.ZAy("LpClickIntervalTouchListener", "sendLpClickInterceptEvent", th);
        }
        if (com.bytedance.sdk.component.JEb.ZAy.ZAy.ZAy().ed() != null) {
            com.bytedance.sdk.component.JEb.ZAy.ed edVarEd = com.bytedance.sdk.component.JEb.ZAy.ZAy.ZAy().ed();
            HFI hfi = this.ys;
            edVarEd.ZAy(hfi != null ? hfi.getMaterialMeta() : null, this.cMH, "click_interval_intercept", jSONObject);
        }
    }

    public void ZAy(String str) {
        this.cMH = str;
    }

    @Override // com.bytedance.sdk.component.JEb.JXf
    public void ZAy(View.OnTouchListener onTouchListener) {
        this.HFI = onTouchListener;
    }
}
