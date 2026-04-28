package com.bytedance.sdk.openadsdk.multipro.aidl;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteException;
import com.bytedance.sdk.component.utils.JEb;
import com.bytedance.sdk.openadsdk.IBinderPool;
import com.bytedance.sdk.openadsdk.core.settings.TH;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.multipro.aidl.ZAy.HFI;
import com.bytedance.sdk.openadsdk.multipro.aidl.ZAy.pc;
import com.bytedance.sdk.openadsdk.multipro.aidl.ZAy.qQ;
import com.bytedance.sdk.openadsdk.multipro.aidl.ZAy.ys;

/* JADX INFO: loaded from: classes.dex */
public class BinderPoolService extends Service {
    private static boolean JXf;
    public static volatile boolean ZAy;
    private final Binder ed = new ZAy();

    public static class ZAy extends IBinderPool.Stub {
        @Override // com.bytedance.sdk.openadsdk.IBinderPool
        public IBinder queryBinder(int i7) throws RemoteException {
            if (i7 == 0) {
                return qQ.ZAy();
            }
            if (i7 == 1) {
                return ys.ZAy();
            }
            if (i7 == 4) {
                return com.bytedance.sdk.openadsdk.multipro.aidl.ZAy.JXf.ZAy();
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
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.ed;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        uLe.ed(getApplicationContext());
        ZAy = true;
        if (!JXf) {
            JEb.ed().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService.1
                @Override // java.lang.Runnable
                public void run() {
                    TH.JA().ZAy(BinderPoolService.this.getApplicationContext());
                }
            });
        }
        JXf = true;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }
}
