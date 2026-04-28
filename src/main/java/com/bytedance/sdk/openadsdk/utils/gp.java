package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy;

/* JADX INFO: loaded from: classes2.dex */
public class gp implements Handler.Callback, ZAy.InterfaceC0117ZAy {
    private boolean CjQ;
    private boolean HFI;
    private boolean JEb;
    private int QgL;
    private int cMH;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final com.bytedance.sdk.openadsdk.core.model.hjQ f18688pc;
    private boolean qQ;
    private final com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy ys;
    private float ZAy = 1.0f;
    private int ed = 1000;
    private final Handler JXf = new Handler(Looper.getMainLooper(), this);
    private int par = 0;

    public gp(@NonNull com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy, @NonNull com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        this.cMH = 0;
        this.QgL = 0;
        this.ys = zAy;
        this.f18688pc = hjq;
        if (hjq.Cxj()) {
            if (hjq.Tkq() >= 0) {
                this.QgL = hjq.Tkq();
            } else {
                this.QgL = com.bytedance.sdk.openadsdk.core.uLe.pc().JEb(String.valueOf(hjq.mwh()));
            }
        } else if (hjq.JX()) {
            if (hjq.Dr() >= 0) {
                this.QgL = hjq.Dr();
            } else {
                this.QgL = com.bytedance.sdk.openadsdk.core.uLe.pc().YF(String.valueOf(hjq.mwh()));
            }
        }
        this.cMH = (int) zAy.hjQ.Dvk();
        com.bytedance.sdk.component.utils.VN.ZAy("TTAD.TopLayoutHelper", "totalTime: " + this.cMH + ", skipTime=" + this.QgL);
    }

    public void JXf() {
        if (this.HFI) {
            this.JXf.removeMessages(1024);
            this.JXf.sendEmptyMessage(1024);
            this.qQ = false;
        }
    }

    public boolean ZAy() {
        return this.HFI;
    }

    public void ed() {
        this.JXf.sendEmptyMessage(1024);
        this.qQ = false;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        if (message.what == 1024) {
            int i7 = this.cMH;
            int i9 = this.par;
            int i10 = i7 - i9;
            this.ys.hjQ.ZAy(((long) i9) * 1000);
            com.bytedance.sdk.component.utils.VN.ZAy("TTAD.TopLayoutHelper", "handleMessage: currentTime= " + this.par + ", mRemainTimeInSeconds=" + i10);
            if (i10 > 0) {
                Activity activity = this.ys.DZJ;
                if (activity instanceof TTRewardVideoActivity) {
                    ((TTRewardVideoActivity) activity).ed(((long) this.par) * 1000, this.cMH);
                }
                com.bytedance.sdk.openadsdk.component.reward.view.cMH cmh = this.ys.Vgq;
                boolean z3 = false;
                if (cmh != null && cmh.ZAy() != null) {
                    this.ys.Vgq.ZAy().setTime(String.valueOf(i10), this.par, 0, false);
                }
                if (this.f18688pc.Cxj()) {
                    com.bytedance.sdk.openadsdk.component.reward.view.cMH cmh2 = this.ys.Vgq;
                    if (cmh2 != null) {
                        if (cmh2.JEb() && this.QgL > 0) {
                            z3 = true;
                        }
                        this.JEb = z3;
                    }
                    if (!this.JEb || this.par < this.QgL || this.ys.ed.iXK() == 5 || this.ys.ed.iXK() == 33) {
                        this.ys.SEt.ZAy(String.valueOf(i10), null);
                    } else {
                        this.ys.ZAy(true);
                        this.ys.SEt.ZAy(String.valueOf(i10), TTAdDislikeToast.getSkipText());
                        this.ys.SEt.ys(true);
                    }
                } else if (this.f18688pc.JX() && (this.ys.Vgq.JEb() || this.ys.ed.RU())) {
                    Activity activity2 = this.ys.DZJ;
                    if (activity2 instanceof TTFullScreenVideoActivity) {
                        ((TTFullScreenVideoActivity) activity2).JXf(this.par);
                    }
                    this.ys.SEt.pc(true);
                    this.ys.SEt.ZAy(String.valueOf(i10), null);
                }
                this.par++;
                if (this.ys.hjQ.JXf()) {
                    com.bytedance.sdk.openadsdk.core.model.lU lUVarLB = this.ys.ed.lB();
                    if (lUVarLB != null) {
                        float fZAy = lUVarLB.ZAy();
                        this.ZAy = fZAy;
                        if (fZAy <= 0.0f) {
                            this.ZAy = 1.0f;
                        }
                    }
                } else {
                    this.ZAy = 1.0f;
                }
                int i11 = (int) (1000.0f / this.ZAy);
                com.bytedance.sdk.component.utils.VN.ZAy("TTAD.TopLayoutHelper", "handleMessage: next msg intervalInMillis = ".concat(String.valueOf(i11)));
                this.JXf.sendEmptyMessageDelayed(message.what, i11);
            }
        }
        return true;
    }

    public void pc() {
        if (!this.HFI || this.qQ) {
            return;
        }
        this.JXf.removeMessages(1024);
        this.qQ = true;
    }

    public void ys() {
        this.JXf.removeMessages(1024);
        this.HFI = false;
        this.CjQ = true;
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ys;
        if (zAy != null) {
            zAy.hjQ.RMZ();
        }
    }

    public void ZAy(long j) {
        int iCeil = (int) Math.ceil(j / 1000.0d);
        if (this.qQ && !this.CjQ) {
            this.par = iCeil;
            JXf();
        } else {
            if (this.HFI || this.CjQ) {
                return;
            }
            this.par = iCeil;
            this.HFI = true;
            ed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ZAy.InterfaceC0117ZAy
    public void ZAy(int i7) {
        com.bytedance.sdk.component.utils.VN.ZAy("TTAD.TopLayoutHelper", "onPlayerStateChanged: ".concat(String.valueOf(i7)));
        if (i7 == 1) {
            JXf();
            return;
        }
        if (i7 == 2) {
            pc();
        } else if (i7 == 3 || i7 == 4) {
            ys();
        }
    }
}
