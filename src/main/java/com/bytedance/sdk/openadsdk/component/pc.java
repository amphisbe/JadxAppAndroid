package com.bytedance.sdk.openadsdk.component;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import com.bytedance.sdk.component.CjQ.CjQ;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.component.utils.ed;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.bzE;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uH;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.RMZ;
import com.bytedance.sdk.openadsdk.utils.zJF;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class pc extends PAGAppOpenAd {
    private boolean CjQ;
    private boolean JEb;
    private final AdSlot JXf;
    private final Context ZAy;
    private final hjQ ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.ZAy.pc.ed f18410pc;
    private final boolean qQ;
    private final AtomicBoolean ys = new AtomicBoolean(false);
    private final String HFI = zJF.ZAy();

    public pc(Context context, hjQ hjq, boolean z3, AdSlot adSlot) {
        this.ZAy = context;
        this.ed = hjq;
        this.qQ = z3;
        this.JXf = adSlot;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        hjQ hjq = this.ed;
        if (hjq == null || hjq.oS() == null) {
            return null;
        }
        try {
            return this.ed.oS().get(str);
        } catch (Throwable th) {
            VN.JXf("TTAppOpenAdImpl", th.getMessage());
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        hjQ hjq = this.ed;
        if (hjq != null) {
            return hjq.oS();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d9, String str, String str2) {
        if (this.JEb) {
            return;
        }
        RMZ.ZAy(this.ed, d9, str, str2);
        this.JEb = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void setAdInteractionCallback(PAGAppOpenAdInteractionCallback pAGAppOpenAdInteractionCallback) {
        this.f18410pc = new ys(pAGAppOpenAdInteractionCallback);
        ZAy();
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void setAdInteractionListener(PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener) {
        this.f18410pc = new ys(pAGAppOpenAdInteractionListener);
        ZAy();
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void show(Activity activity) {
        int rotation;
        if (activity != null && activity.isFinishing()) {
            activity = null;
        }
        if (this.ys.getAndSet(true)) {
            return;
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("Cannot be called in a child thread ---- TTAppOpenAdImpl.showAppOpenAd");
        }
        IPMiBroadcastReceiver.ZAy(this.ZAy, this.ed);
        Context contextZAy = activity != null ? activity : this.ZAy;
        if (contextZAy == null) {
            contextZAy = uLe.ZAy();
        }
        try {
            rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
        } catch (Exception unused) {
            rotation = 0;
        }
        Intent intent = new Intent(contextZAy, (Class<?>) TTAppOpenAdActivity.class);
        intent.putExtra("orientation_angle", rotation);
        intent.putExtra("ad_source", this.qQ ? 1 : 2);
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            intent.putExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA, this.ed.Hfu().toString());
            intent.putExtra(TTAdConstant.MULTI_PROCESS_META_MD5, this.HFI);
        } else {
            uH.ZAy().ys();
            intent.putExtra("meta_index", uH.ZAy().ZAy(this.ed));
            uH.ZAy().ZAy(this.f18410pc);
            this.f18410pc = null;
        }
        intent.putExtra("start_show_time", SystemClock.elapsedRealtime());
        com.bytedance.sdk.component.utils.ed.ZAy(contextZAy, intent, new ed.InterfaceC0090ed() { // from class: com.bytedance.sdk.openadsdk.component.pc.2
            @Override // com.bytedance.sdk.component.utils.ed.InterfaceC0090ed
            public void ZAy() {
            }

            @Override // com.bytedance.sdk.component.utils.ed.InterfaceC0090ed
            public void ZAy(Throwable th) {
            }
        });
        bzE.ed().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.pc.3
            @Override // java.lang.Runnable
            public void run() {
                if (pc.this.JXf != null) {
                    try {
                        if (pc.this.ed == null || hjQ.qQ(pc.this.ed) || pc.this.ed.PU()) {
                            return;
                        }
                        HFI hfiZAy = HFI.ZAy(pc.this.ZAy);
                        hfiZAy.HFI(Integer.parseInt(pc.this.JXf.getCodeId()));
                        hfiZAy.ZAy(pc.this.JXf);
                    } catch (Throwable unused2) {
                    }
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d9) {
        if (this.CjQ) {
            return;
        }
        RMZ.ZAy(this.ed, d9);
        this.CjQ = true;
    }

    private void ZAy() {
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            Dvk.JXf(new CjQ("AppOpenAd_registerMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.component.pc.1
                @Override // java.lang.Runnable
                public void run() {
                    IListenerManager iListenerManagerAsInterface;
                    com.bytedance.sdk.openadsdk.multipro.aidl.ZAy ZAy = com.bytedance.sdk.openadsdk.multipro.aidl.ZAy.ZAy();
                    if (pc.this.f18410pc == null || (iListenerManagerAsInterface = IListenerManager.Stub.asInterface(ZAy.ZAy(7))) == null) {
                        return;
                    }
                    try {
                        iListenerManagerAsInterface.registerAppOpenAdListener(pc.this.HFI, new com.bytedance.sdk.openadsdk.multipro.aidl.ed.ZAy(pc.this.f18410pc));
                        pc.this.f18410pc = null;
                    } catch (RemoteException e2) {
                        VN.JXf("TTAppOpenAdImpl", e2.getMessage());
                    }
                }
            }, 5);
        }
    }
}
