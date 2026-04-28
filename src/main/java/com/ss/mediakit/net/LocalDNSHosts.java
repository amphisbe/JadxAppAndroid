package com.ss.mediakit.net;

import android.annotation.SuppressLint;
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
public class LocalDNSHosts {
    private static final String TAG = "BatchParseLocalDNSHosts";
    private static final int TIME_OUT = 10000;
    private InetAddress[] mAddress;
    private Future mFuture;
    protected Handler mHandler;
    public String[] mHosts;
    public String mId;
    private boolean mRet = false;
    protected boolean mCancelled = false;
    protected AVMDLNetClient mNetClient = null;

    public static class MyRunnable implements Runnable {
        private final WeakReference<LocalDNSHosts> mLocalDNSRef;

        public MyRunnable(LocalDNSHosts localDNSHosts) {
            this.mLocalDNSRef = new WeakReference<>(localDNSHosts);
        }

        @Override // java.lang.Runnable
        public void run() {
            Locale locale = Locale.US;
            AVMDLLog.d(LocalDNSHosts.TAG, "----implement delayed check for local dns");
            LocalDNSHosts localDNSHosts = this.mLocalDNSRef.get();
            if (localDNSHosts == null) {
                AVMDLLog.d(LocalDNSHosts.TAG, "****end implement delayed check for local dns, dns object null");
            } else {
                if (localDNSHosts.mRet) {
                    return;
                }
                localDNSHosts.cancel();
                AVMDLLog.d(LocalDNSHosts.TAG, "****end implement delayed check cancel local dns,");
            }
        }
    }

    public LocalDNSHosts(String[] strArr, Handler handler) {
        this.mHosts = strArr;
        this.mHandler = handler;
    }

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

    public void close() {
        Future future = this.mFuture;
        if (future != null) {
            future.cancel(true);
            this.mFuture = null;
        }
    }

    public boolean isRunning() {
        return this.mRet;
    }

    public void start() {
        try {
            this.mFuture = AVMDLThreadPool.addExecuteTask(new Runnable() { // from class: com.ss.mediakit.net.LocalDNSHosts.1
                @Override // java.lang.Runnable
                @SuppressLint({"CI_DefaultLocale"})
                public void run() {
                    AVMDLLog.d(LocalDNSHosts.TAG, "----call local dns batch parse");
                    int i7 = 0;
                    while (true) {
                        LocalDNSHosts localDNSHosts = LocalDNSHosts.this;
                        String[] strArr = localDNSHosts.mHosts;
                        if (i7 >= strArr.length) {
                            localDNSHosts.mRet = true;
                            AVMDLLog.d(LocalDNSHosts.TAG, "****end call local dns batch parse");
                            return;
                        }
                        if (!TextUtils.isEmpty(strArr[i7])) {
                            try {
                                LocalDNSHosts localDNSHosts2 = LocalDNSHosts.this;
                                localDNSHosts2.mAddress = InetAddress.getAllByName(localDNSHosts2.mHosts[i7]);
                                String strM = "";
                                for (int i9 = 0; i9 < LocalDNSHosts.this.mAddress.length; i9++) {
                                    String hostAddress = LocalDNSHosts.this.mAddress[i9].getHostAddress();
                                    if (!TextUtils.isEmpty(hostAddress)) {
                                        strM = TextUtils.isEmpty(strM) ? AbstractC3879d.m(strM, hostAddress) : AbstractC3879d.n(strM, ",", hostAddress);
                                    }
                                }
                                Locale locale = Locale.US;
                                AVMDLLog.d(LocalDNSHosts.TAG, "host:" + LocalDNSHosts.this.mHosts[i7] + " pasrse suc result:" + strM);
                                if (!TextUtils.isEmpty(strM)) {
                                    AVMDLLog.d(LocalDNSHosts.TAG, AbstractC4549a.f("****default expiredtime:", AVMDLDNSParser.mGlobalDefaultExpiredTime, " force expiredtime:", AVMDLDNSParser.mGlobalForceExpiredTime, " "));
                                    int i10 = AVMDLDNSParser.mGlobalForceExpiredTime;
                                    if (i10 <= 0) {
                                        i10 = AVMDLDNSParser.mGlobalDefaultExpiredTime;
                                    }
                                    IPCache.getInstance().put(LocalDNSHosts.this.mHosts[i7], new AVMDLDNSInfo(0, LocalDNSHosts.this.mHosts[i7], strM, ((long) (i10 * 1000)) + System.currentTimeMillis(), LocalDNSHosts.this.mId));
                                }
                            } catch (Throwable th) {
                                Locale locale2 = Locale.US;
                                AVMDLLog.d(LocalDNSHosts.TAG, "host:" + LocalDNSHosts.this.mHosts[i7] + " pasrse err:" + th.getMessage());
                            }
                        }
                        i7++;
                    }
                }
            });
        } catch (Exception e2) {
            AVMDLLog.d(TAG, String.format(Locale.US, "****end call local dns, exception:%s", e2));
        }
        this.mHandler.postDelayed(new MyRunnable(this), 10000L);
    }
}
