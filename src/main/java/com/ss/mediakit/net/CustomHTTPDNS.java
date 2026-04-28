package com.ss.mediakit.net;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.text.TextUtils;
import com.ss.mediakit.medialoader.AVMDLLog;
import java.lang.ref.WeakReference;
import java.net.InetAddress;
import java.util.Locale;
import java.util.concurrent.Future;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes3.dex */
public class CustomHTTPDNS extends BaseDNS {
    private static final String TAG = "CustomHTTPDNS";
    private static final int TIME_OUT = 10000;
    private InetAddress[] mAddress;
    private Future mFuture;
    private boolean mRet;

    public static class MyRunnable implements Runnable {
        private final WeakReference<CustomHTTPDNS> mCustomHTTPDNSRef;

        public MyRunnable(CustomHTTPDNS customHTTPDNS) {
            this.mCustomHTTPDNSRef = new WeakReference<>(customHTTPDNS);
        }

        @Override // java.lang.Runnable
        public void run() {
            Locale locale = Locale.US;
            AVMDLLog.d(CustomHTTPDNS.TAG, "----implement delayed check for custom httpdns");
            CustomHTTPDNS customHTTPDNS = this.mCustomHTTPDNSRef.get();
            if (customHTTPDNS == null) {
                AVMDLLog.d(CustomHTTPDNS.TAG, "****end implement delayed check for custom httpdns, dns object null");
            } else {
                if (customHTTPDNS.mRet) {
                    return;
                }
                customHTTPDNS.cancel();
                AVMDLLog.d(CustomHTTPDNS.TAG, "****end implement delayed check cancel custom httpdns,");
                customHTTPDNS.notifyError(new AVMDLDNSInfo(4, customHTTPDNS.mHostname, (String) null, 0L, customHTTPDNS.mId));
            }
        }
    }

    public CustomHTTPDNS(String str, Handler handler) {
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
            this.mFuture = AVMDLThreadPool.addExecuteTask(new Runnable() { // from class: com.ss.mediakit.net.CustomHTTPDNS.1
                @Override // java.lang.Runnable
                @SuppressLint({"CI_DefaultLocale"})
                public void run() {
                    Locale locale = Locale.US;
                    AVMDLLog.d(CustomHTTPDNS.TAG, "----call custom httpdns, host:" + CustomHTTPDNS.this.mHostname + " custom parser:" + (AVMDLDNSParser.mCustomHttpDNSParser == null ? 0 : 1));
                    AVMDLCustomHTTPDNSParser aVMDLCustomHTTPDNSParser = AVMDLDNSParser.mCustomHttpDNSParser;
                    AVMDLCustomHTTPDNSParserResult host = aVMDLCustomHTTPDNSParser != null ? aVMDLCustomHTTPDNSParser.parseHost(CustomHTTPDNS.this.mHostname) : null;
                    CustomHTTPDNS.this.mRet = true;
                    if (host == null || TextUtils.isEmpty(host.mIPList)) {
                        AVMDLLog.d(CustomHTTPDNS.TAG, "****end call custom httpdns, result null or iplist null host:" + CustomHTTPDNS.this.mHostname);
                        CustomHTTPDNS customHTTPDNS = CustomHTTPDNS.this;
                        customHTTPDNS.notifyError(new AVMDLDNSInfo(4, customHTTPDNS.mHostname, (String) null, 0L, customHTTPDNS.mId));
                        return;
                    }
                    AVMDLLog.d(CustomHTTPDNS.TAG, AbstractC4549a.f("****default expiredtime:", AVMDLDNSParser.mGlobalDefaultExpiredTime, " force expiredtime:", AVMDLDNSParser.mGlobalForceExpiredTime, " "));
                    int i7 = AVMDLDNSParser.mGlobalForceExpiredTime;
                    AVMDLDNSInfo aVMDLDNSInfo = new AVMDLDNSInfo(4, CustomHTTPDNS.this.mHostname, host.mIPList, ((i7 > 0 ? i7 : host.mTTL) * 1000) + System.currentTimeMillis(), CustomHTTPDNS.this.mId);
                    IPCache.getInstance().put(CustomHTTPDNS.this.mHostname, aVMDLDNSInfo);
                    CustomHTTPDNS.this.notifySuccess(aVMDLDNSInfo);
                    AVMDLLog.d(CustomHTTPDNS.TAG, "****end call custom httpdns, suc iplist:" + host.mIPList + " host:" + CustomHTTPDNS.this.mHostname);
                }
            });
        } catch (Exception e2) {
            AVMDLLog.d(TAG, String.format(Locale.US, "****end call custom httpdns, exception:%s host:%s", e2, this.mHostname));
            notifyError(new AVMDLDNSInfo(4, this.mHostname, (String) null, 0L, this.mId));
        }
        this.mHandler.postDelayed(new MyRunnable(this), 10000L);
    }
}
