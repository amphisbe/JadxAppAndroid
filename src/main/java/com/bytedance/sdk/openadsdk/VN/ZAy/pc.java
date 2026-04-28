package com.bytedance.sdk.openadsdk.VN.ZAy;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.adjust.sdk.Constants;
import com.bytedance.sdk.component.CjQ.CjQ;
import com.bytedance.sdk.openadsdk.QgL.HFI;
import com.bytedance.sdk.openadsdk.VN.ZAy.ZAy;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.pOH;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class pc {
    private static volatile pc ed;
    private final Handler ZAy;
    private int JXf = 0;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private int f18335pc = 2;
    private int ys = Constants.ONE_HOUR;
    private final ArrayList<ed> HFI = new ArrayList<>();

    private pc() {
        Dvk.ed(new CjQ("pag_pre_render_init") { // from class: com.bytedance.sdk.openadsdk.VN.ZAy.pc.1
            @Override // java.lang.Runnable
            public void run() {
                pc.this.JXf = com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("plb_pre_render_enable", 0);
                pc.this.f18335pc = com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("plb_pre_render_max_count", 2);
                if (pc.this.f18335pc <= 0 || pc.this.f18335pc > 4) {
                    pc.this.f18335pc = 2;
                }
                pc.this.ys = com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("plb_pre_render_alive_time", Constants.ONE_HOUR);
                if (pc.this.ys <= 0 || pc.this.ys > 3600000) {
                    pc.this.ys = Constants.ONE_HOUR;
                }
            }
        });
        this.ZAy = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.bytedance.sdk.openadsdk.VN.ZAy.pc.2
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (!(message.obj instanceof ed)) {
                    return false;
                }
                pc.this.HFI.remove(message.obj);
                ((ed) message.obj).pc();
                return true;
            }
        });
    }

    public static pc ZAy() {
        if (ed == null) {
            synchronized (pc.class) {
                try {
                    if (ed == null) {
                        ed = new pc();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ed;
    }

    public boolean ed() {
        return this.JXf == 1;
    }

    public void ZAy(final hjQ hjq) {
        if (ed() && hjq != null && Ztl.HFI(hjq)) {
            final String strUd = hjq.Ud();
            if (TextUtils.isEmpty(strUd)) {
                return;
            }
            Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.VN.ZAy.pc.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (pc.this.HFI.size() >= pc.this.f18335pc) {
                            pc.this.HFI.size();
                            ed edVar = (ed) pc.this.HFI.remove(0);
                            if (edVar != null) {
                                pc.this.ZAy.removeMessages(edVar.CjQ().hashCode());
                                edVar.pc();
                            }
                        }
                        hjq.QgL(true);
                        Context contextZAy = uLe.ZAy();
                        hjQ hjq2 = hjq;
                        final ed edVar2 = new ed(contextZAy, hjq2, hjq2.lAz(), true, new FrameLayout(uLe.ZAy()), strUd);
                        pc.this.HFI.add(edVar2);
                        edVar2.qQ();
                        Message messageObtain = Message.obtain();
                        messageObtain.what = strUd.hashCode();
                        messageObtain.obj = edVar2;
                        pc.this.ZAy.sendMessageDelayed(messageObtain, pc.this.ys);
                        edVar2.ZAy(new ZAy.InterfaceC0098ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.ZAy.pc.3.1
                            @Override // com.bytedance.sdk.openadsdk.VN.ZAy.ZAy.InterfaceC0098ZAy
                            public void ZAy() {
                                pc.this.ZAy.removeMessages(strUd.hashCode());
                                pc.this.HFI.remove(edVar2);
                                edVar2.pc();
                            }
                        });
                        hjQ hjq3 = hjq;
                        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq3, pOH.JXf(hjq3.qzz().getDurationSlotType()), "PL_start_pre_render", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.ZAy.pc.3.2
                            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
                            public JSONObject ZAy() {
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put("is_pre_render", 1);
                                } catch (JSONException unused) {
                                }
                                return jSONObject;
                            }
                        });
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
            });
        }
    }

    public ed ZAy(hjQ hjq, FrameLayout frameLayout, HFI hfi) {
        ed edVar;
        if (ed() && hjq.qzz() != null && !TextUtils.isEmpty(hjq.qzz().getBidAdm()) && Ztl.HFI(hjq) && frameLayout != null) {
            String strUd = hjq.Ud();
            if (TextUtils.isEmpty(strUd)) {
                return null;
            }
            int i7 = 0;
            while (true) {
                if (i7 >= this.HFI.size()) {
                    i7 = -1;
                    edVar = null;
                    break;
                }
                edVar = this.HFI.get(i7);
                if (strUd.equals(edVar.CjQ())) {
                    break;
                }
                i7++;
            }
            if (edVar != null) {
                this.ZAy.removeMessages(strUd.hashCode());
                this.HFI.remove(i7);
                this.HFI.size();
                hjq.QgL(true);
                edVar.ZAy(frameLayout, hfi);
                com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, pOH.JXf(hjq.qzz().getDurationSlotType()), "PL_use_pre_render", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.ZAy.pc.4
                    @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
                    public JSONObject ZAy() {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("is_pre_render", 1);
                        } catch (JSONException unused) {
                        }
                        return jSONObject;
                    }
                });
                return edVar;
            }
        }
        return null;
    }
}
