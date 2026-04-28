package com.bytedance.sdk.openadsdk.multipro.aidl.ZAy;

import Z1.a;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.IRewardAdInteractionListener;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class qQ extends ZAy {
    private static final Map<String, RemoteCallbackList<IRewardAdInteractionListener>> ZAy = a.s();
    private static volatile qQ ed;

    public static qQ ZAy() {
        if (ed == null) {
            synchronized (qQ.class) {
                try {
                    if (ed == null) {
                        ed = new qQ();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ed;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.ZAy.ZAy, com.bytedance.sdk.openadsdk.IListenerManager
    public void executeRewardVideoCallback(String str, String str2, boolean z3, int i7, String str3, int i9, String str4) throws RemoteException {
        ZAy(str, str2, z3, i7, str3, i9, str4);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.ZAy.ZAy, com.bytedance.sdk.openadsdk.IListenerManager
    public synchronized void registerRewardVideoListener(String str, IRewardAdInteractionListener iRewardAdInteractionListener) throws RemoteException {
        RemoteCallbackList<IRewardAdInteractionListener> remoteCallbackList = new RemoteCallbackList<>();
        remoteCallbackList.register(iRewardAdInteractionListener);
        ZAy.put(str, remoteCallbackList);
    }

    private synchronized void ZAy(String str, String str2, boolean z3, int i7, String str3, int i9, String str4) {
        RemoteCallbackList<IRewardAdInteractionListener> remoteCallbackListRemove;
        try {
            Map<String, RemoteCallbackList<IRewardAdInteractionListener>> map = ZAy;
            if (map != null) {
                if ("recycleRes".equals(str2)) {
                    remoteCallbackListRemove = map.remove(str);
                } else {
                    remoteCallbackListRemove = map.get(str);
                }
                RemoteCallbackList<IRewardAdInteractionListener> remoteCallbackList = remoteCallbackListRemove;
                if (remoteCallbackList != null) {
                    int iBeginBroadcast = remoteCallbackList.beginBroadcast();
                    for (int i10 = 0; i10 < iBeginBroadcast; i10++) {
                        try {
                            IRewardAdInteractionListener iRewardAdInteractionListener = (IRewardAdInteractionListener) remoteCallbackList.getBroadcastItem(i10);
                            if (iRewardAdInteractionListener != null) {
                                if ("onAdShow".equals(str2)) {
                                    iRewardAdInteractionListener.onAdShow();
                                } else if ("onAdClose".equals(str2)) {
                                    iRewardAdInteractionListener.onAdClose();
                                } else if ("onAdVideoBarClick".equals(str2)) {
                                    iRewardAdInteractionListener.onAdVideoBarClick();
                                } else if ("onRewardVerify".equals(str2)) {
                                    iRewardAdInteractionListener.onRewardVerify(z3, i7, str3, i9, str4);
                                } else if ("recycleRes".equals(str2)) {
                                    iRewardAdInteractionListener.onDestroy();
                                }
                            }
                        } catch (Throwable th) {
                            VN.ZAy("MultiProcess", "reward1 '" + str2 + "'  throws Exception :", th);
                        }
                    }
                    remoteCallbackList.finishBroadcast();
                    if ("recycleRes".equals(str2)) {
                        remoteCallbackList.kill();
                    }
                }
            }
        } catch (Throwable th2) {
            VN.ZAy("MultiProcess", "reward2 '" + str2 + "'  throws Exception :", th2);
        }
    }
}
