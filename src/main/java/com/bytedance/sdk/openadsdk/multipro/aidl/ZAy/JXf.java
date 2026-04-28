package com.bytedance.sdk.openadsdk.multipro.aidl.ZAy;

import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.ICommonPermissionListener;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class JXf extends ZAy {
    private static final HashMap<String, RemoteCallbackList<ICommonPermissionListener>> ZAy = new HashMap<>();
    private static volatile JXf ed;

    public static JXf ZAy() {
        if (ed == null) {
            synchronized (JXf.class) {
                try {
                    if (ed == null) {
                        ed = new JXf();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ed;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.ZAy.ZAy, com.bytedance.sdk.openadsdk.IListenerManager
    public void broadcastPermissionListener(String str, String str2) throws RemoteException {
        RemoteCallbackList<ICommonPermissionListener> remoteCallbackListRemove = ZAy.remove(str);
        if (remoteCallbackListRemove == null) {
            return;
        }
        int iBeginBroadcast = remoteCallbackListRemove.beginBroadcast();
        for (int i7 = 0; i7 < iBeginBroadcast; i7++) {
            ICommonPermissionListener iCommonPermissionListener = (ICommonPermissionListener) remoteCallbackListRemove.getBroadcastItem(i7);
            if (iCommonPermissionListener != null) {
                if (str2 == null) {
                    iCommonPermissionListener.onGranted();
                } else {
                    iCommonPermissionListener.onDenied(str2);
                }
            }
        }
        remoteCallbackListRemove.finishBroadcast();
        remoteCallbackListRemove.kill();
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.ZAy.ZAy, com.bytedance.sdk.openadsdk.IListenerManager
    public void registerPermissionListener(String str, ICommonPermissionListener iCommonPermissionListener) throws RemoteException {
        if (iCommonPermissionListener == null) {
            return;
        }
        RemoteCallbackList<ICommonPermissionListener> remoteCallbackList = new RemoteCallbackList<>();
        remoteCallbackList.register(iCommonPermissionListener);
        ZAy.put(str, remoteCallbackList);
    }
}
