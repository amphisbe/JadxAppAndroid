package com.bytedance.sdk.openadsdk.multipro.aidl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.bytedance.sdk.component.CjQ.CjQ;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.IBinderPool;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.multipro.aidl.ZAy.HFI;
import com.bytedance.sdk.openadsdk.multipro.aidl.ZAy.pc;
import com.bytedance.sdk.openadsdk.multipro.aidl.ZAy.qQ;
import com.bytedance.sdk.openadsdk.multipro.aidl.ZAy.ys;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.pOH;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    private static final ZAy ed = new ZAy();
    private ed JXf;
    private IBinderPool ZAy;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private long f18617pc = 0;
    private final ServiceConnection ys = new ServiceConnection() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.ZAy.2
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
            Dvk.ZAy(new CjQ("onServiceConnected") { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.ZAy.2.1
                @Override // java.lang.Runnable
                public void run() {
                    ZAy.this.ZAy = IBinderPool.Stub.asInterface(iBinder);
                    try {
                        ZAy.this.ZAy.asBinder().linkToDeath(ZAy.this.HFI, 0);
                    } catch (RemoteException e2) {
                        VN.ZAy("TTAD.BinderPool", "onServiceConnected throws :", e2);
                    }
                    System.currentTimeMillis();
                    long unused = ZAy.this.f18617pc;
                    if (ZAy.this.JXf != null) {
                        ZAy.this.JXf.onServiceConnected();
                    }
                }
            }, 5);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    };
    private final IBinder.DeathRecipient HFI = new IBinder.DeathRecipient() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.ZAy.3
        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            Dvk.ZAy(new CjQ("binderDied") { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.ZAy.3.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (ZAy.this.ZAy.asBinder().isBinderAlive()) {
                            ZAy.this.ZAy.asBinder().unlinkToDeath(ZAy.this.HFI, 0);
                        }
                    } catch (Exception e2) {
                        VN.JXf("TTAD.BinderPool", e2.getMessage());
                    }
                    ZAy.this.ZAy = null;
                    ZAy.this.pc();
                }
            }, 5);
        }
    };

    private ZAy() {
        pc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pc() {
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            JXf();
        }
    }

    public void JXf() {
        try {
            Context contextZAy = uLe.ZAy();
            contextZAy.bindService(new Intent(contextZAy, (Class<?>) BinderPoolService.class), this.ys, 1);
            this.f18617pc = System.currentTimeMillis();
        } catch (Throwable unused) {
        }
    }

    public void ed() {
        try {
            Context contextZAy = uLe.ZAy();
            contextZAy.startService(new Intent(contextZAy, (Class<?>) BinderPoolService.class));
        } catch (Exception unused) {
        }
    }

    public static ZAy ZAy() {
        return ed;
    }

    public void ZAy(ed edVar) {
        this.JXf = edVar;
        if (this.ZAy != null) {
            Dvk.ZAy(new CjQ("onServiceConnected2") { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.ZAy.1
                @Override // java.lang.Runnable
                public void run() {
                    if (ZAy.this.JXf != null) {
                        ZAy.this.JXf.onServiceConnected();
                    }
                }
            }, 5);
        }
    }

    public IBinder ZAy(int i7) {
        try {
            if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
                try {
                    IBinderPool iBinderPool = this.ZAy;
                    if (iBinderPool != null) {
                        return iBinderPool.queryBinder(i7);
                    }
                    return null;
                } catch (RemoteException e2) {
                    VN.JXf("TTAD.BinderPool", e2.getMessage());
                    pOH.CjQ("queryBinder error");
                    return null;
                }
            }
            if (i7 == 0) {
                return qQ.ZAy();
            }
            if (i7 == 1) {
                return ys.ZAy();
            }
            if (i7 == 5) {
                return HFI.ed();
            }
            if (i7 == 6) {
                return pc.ZAy();
            }
            if (i7 != 7) {
                return null;
            }
            return com.bytedance.sdk.openadsdk.multipro.aidl.ZAy.ed.ZAy();
        } catch (Throwable unused) {
            return null;
        }
    }
}
