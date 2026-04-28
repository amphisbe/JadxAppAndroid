package com.ss.mediakit.net;

import android.net.Network;
import android.os.Handler;
import android.text.TextUtils;
import com.ss.mediakit.medialoader.AVMDLLog;
import java.lang.ref.WeakReference;
import java.net.InetAddress;
import java.util.Locale;
import java.util.concurrent.Future;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes3.dex */
public class LocalDNS extends BaseDNS {
    private static final String TAG = "LocalDNS";
    private static final int TIME_OUT = 10000;
    private InetAddress[] mAddress;
    private Future mFuture;
    private boolean mRet;

    public static class MyRunnable implements Runnable {
        private final WeakReference<LocalDNS> mLocalDNSRef;

        public MyRunnable(LocalDNS localDNS) {
            this.mLocalDNSRef = new WeakReference<>(localDNS);
        }

        @Override // java.lang.Runnable
        public void run() {
            Locale locale = Locale.US;
            AVMDLLog.d(LocalDNS.TAG, "----implement delayed check for local dns");
            LocalDNS localDNS = this.mLocalDNSRef.get();
            if (localDNS == null) {
                AVMDLLog.d(LocalDNS.TAG, "****end implement delayed check for local dns, dns object null");
            } else {
                if (localDNS.mRet) {
                    return;
                }
                localDNS.cancel();
                AVMDLLog.d(LocalDNS.TAG, "****end implement delayed check cancel local dns,");
                localDNS.notifyError(new AVMDLDNSInfo(0, localDNS.mHostname, (String) null, 0L, localDNS.mId));
            }
        }
    }

    public LocalDNS(String str, Handler handler) {
        super(str, handler);
        this.mRet = false;
    }

    @Override // com.ss.mediakit.net.BaseDNS
    public void cancel() {
        if (this.mCancelled) {
            return;
        }
        this.mCancelled = true;
        Future future = this.mFuture;
        if (future != null) {
            future.cancel(true);
            this.mFuture = null;
        }
    }

    @Override // com.ss.mediakit.net.BaseDNS
    public void close() {
        super.close();
        Future future = this.mFuture;
        if (future != null) {
            future.cancel(true);
            this.mFuture = null;
        }
    }

    @Override // com.ss.mediakit.net.BaseDNS
    public boolean isRunning() {
        return this.mRet;
    }

    @Override // com.ss.mediakit.net.BaseDNS
    public void start() {
        try {
            this.mFuture = AVMDLThreadPool.addExecuteTask(new Runnable() { // from class: com.ss.mediakit.net.LocalDNS.1
                @Override // java.lang.Runnable
                public void run() {
                    Locale locale = Locale.US;
                    AVMDLLog.d(LocalDNS.TAG, "----call local dns, host:" + LocalDNS.this.mHostname);
                    try {
                        Network curNetwork = AVMDLMultiNetwork.getCurNetwork();
                        if (curNetwork != null) {
                            AVMDLLog.d(LocalDNS.TAG, "do local by cellular network");
                            LocalDNS localDNS = LocalDNS.this;
                            localDNS.mAddress = curNetwork.getAllByName(localDNS.mHostname);
                        } else {
                            AVMDLLog.d(LocalDNS.TAG, "do local by default network");
                            LocalDNS localDNS2 = LocalDNS.this;
                            localDNS2.mAddress = InetAddress.getAllByName(localDNS2.mHostname);
                        }
                        LocalDNS.this.mRet = true;
                        if (LocalDNS.this.mAddress == null) {
                            AVMDLLog.d(LocalDNS.TAG, "****end call local dns, not get address host:" + LocalDNS.this.mHostname);
                            LocalDNS localDNS3 = LocalDNS.this;
                            localDNS3.notifyError(new AVMDLDNSInfo(0, localDNS3.mHostname, (String) null, 0L, localDNS3.mId));
                            return;
                        }
                        String strM = "";
                        for (int i7 = 0; i7 < LocalDNS.this.mAddress.length; i7++) {
                            String hostAddress = LocalDNS.this.mAddress[i7].getHostAddress();
                            if (!TextUtils.isEmpty(hostAddress)) {
                                strM = TextUtils.isEmpty(strM) ? AbstractC3879d.m(strM, hostAddress) : AbstractC3879d.n(strM, ",", hostAddress);
                            }
                        }
                        if (TextUtils.isEmpty(strM)) {
                            Locale locale2 = Locale.US;
                            AVMDLLog.d(LocalDNS.TAG, "****end call local dns, iplist null host:" + LocalDNS.this.mHostname);
                            LocalDNS localDNS4 = LocalDNS.this;
                            localDNS4.notifyError(new AVMDLDNSInfo(0, localDNS4.mHostname, (String) null, 0L, localDNS4.mId));
                            return;
                        }
                        Locale locale3 = Locale.US;
                        AVMDLLog.d(LocalDNS.TAG, AbstractC4549a.f("****default expiredtime:", AVMDLDNSParser.mGlobalDefaultExpiredTime, " force expiredtime:", AVMDLDNSParser.mGlobalForceExpiredTime, " "));
                        int i9 = AVMDLDNSParser.mGlobalForceExpiredTime;
                        if (i9 <= 0) {
                            i9 = AVMDLDNSParser.mGlobalDefaultExpiredTime;
                        }
                        AVMDLDNSInfo aVMDLDNSInfo = new AVMDLDNSInfo(0, LocalDNS.this.mHostname, strM, System.currentTimeMillis() + ((long) (i9 * 1000)), LocalDNS.this.mId);
                        IPCache.getInstance().put(LocalDNS.this.mHostname, aVMDLDNSInfo);
                        LocalDNS.this.notifySuccess(aVMDLDNSInfo);
                        AVMDLLog.d(LocalDNS.TAG, "****end call local dns, suc iplist:" + strM + " host:" + LocalDNS.this.mHostname);
                    } catch (Throwable th) {
                        th.printStackTrace();
                        LocalDNS.this.mRet = true;
                        AVMDLLog.d(LocalDNS.TAG, String.format(Locale.US, "****end call local dns, end exception:%s host:%s", th, LocalDNS.this.mHostname));
                        LocalDNS localDNS5 = LocalDNS.this;
                        localDNS5.notifyError(new AVMDLDNSInfo(0, localDNS5.mHostname, (String) null, 0L, localDNS5.mId));
                    }
                }
            });
        } catch (Exception e2) {
            AVMDLLog.d(TAG, String.format(Locale.US, "****end call local dns, exception:%s host:%s", e2, this.mHostname));
            notifyError(new AVMDLDNSInfo(0, this.mHostname, (String) null, 0L, this.mId));
        }
        this.mHandler.postDelayed(new MyRunnable(this), 10000L);
    }
}
