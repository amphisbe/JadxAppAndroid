package com.ss.mediakit.fetcher;

import android.text.TextUtils;
import com.bytedance.vodsetting.FetcherListener;
import com.ss.mediakit.medialoader.AVMDLLog;
import java.util.Locale;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes3.dex */
public class AVMDLURLFetcherBridge implements AVMDLURLFetcherListener {
    private static final String TAG = "AVMDLURLFetcherBridge";
    private static AVMDLFetcherMakerInterface fetcherMaker = null;
    private static AVMDLNewFetcherMakerInterface newFetcherMaker = null;
    private static int sJniVersion = 2;
    private AVMDLURLFetcherInterface fetcherInstance;
    public String rawKey = null;
    public String fileKey = null;
    public String oldURL = null;
    String newURL = null;
    public String engineId = null;
    boolean isFinish = false;
    private Lock lock = new ReentrantLock();
    private long handle = 0;

    private static native void _notifyFetcherResult(long j, String str, String str2, String str3);

    private static native void _notifyFetcherResult(long j, String str, String str2, String str3, int i7);

    public static void setFetcherMaker(AVMDLFetcherMakerInterface aVMDLFetcherMakerInterface) {
        if (aVMDLFetcherMakerInterface != null) {
            fetcherMaker = aVMDLFetcherMakerInterface;
        }
    }

    public static void setNewFetcherMaker(AVMDLNewFetcherMakerInterface aVMDLNewFetcherMakerInterface) {
        if (aVMDLNewFetcherMakerInterface != null) {
            newFetcherMaker = aVMDLNewFetcherMakerInterface;
        }
    }

    public int getNewUrl(AVMDLURLFetcherInterface aVMDLURLFetcherInterface, String str, String str2, String str3) {
        this.rawKey = str;
        this.fileKey = str2;
        this.oldURL = str3;
        int iStart = aVMDLURLFetcherInterface.start(str, str2, str3, this);
        if (iStart <= 0) {
            return 0;
        }
        String[] uRLs = aVMDLURLFetcherInterface.getURLs();
        if (uRLs == null || uRLs.length == 0) {
            Locale locale = Locale.US;
            AVMDLLog.d(TAG, "****end fail start ret:" + iStart + ", but getURLs null");
            return -2;
        }
        if (this.handle == 0) {
            return 0;
        }
        this.newURL = uRLs[0];
        AVMDLLog.d(TAG, "start notify result");
        if (sJniVersion == 2) {
            try {
                _notifyFetcherResult(this.handle, str, str2, uRLs[0], 1);
            } catch (UnsatisfiedLinkError unused) {
                sJniVersion = 1;
            }
        }
        if (sJniVersion == 1) {
            _notifyFetcherResult(this.handle, str, str2, uRLs[0]);
        }
        AVMDLLog.d(TAG, "end notify result");
        return 1;
    }

    public String getResult() {
        this.lock.lock();
        try {
            String str = this.newURL;
            this.lock.unlock();
            AVMDLLog.d(TAG, "****get result:" + str);
            return str;
        } catch (Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }

    public boolean isFinish() {
        return this.isFinish;
    }

    @Override // com.ss.mediakit.fetcher.AVMDLURLFetcherListener
    public void onCompletion(int i7, String str, String str2, String[] strArr) {
        this.lock.lock();
        try {
            if (this.isFinish) {
                Locale locale = Locale.US;
                AVMDLLog.d(TAG, "has fetch finished not need cur completion code:" + i7 + " result:" + this.newURL);
            } else {
                if (strArr != null && strArr.length > 0) {
                    this.newURL = strArr[0];
                }
                Locale locale2 = Locale.US;
                AVMDLLog.d(TAG, "receive completion code:" + i7 + " result:" + this.newURL);
                this.isFinish = true;
                if (this.handle != 0) {
                    AVMDLLog.d(TAG, "start notify result");
                    if (sJniVersion == 2) {
                        try {
                            _notifyFetcherResult(this.handle, str, str2, this.newURL, i7);
                        } catch (UnsatisfiedLinkError unused) {
                            sJniVersion = 1;
                        }
                    }
                    if (sJniVersion == 1) {
                        _notifyFetcherResult(this.handle, str, str2, this.newURL);
                    }
                    AVMDLLog.d(TAG, "end notify result");
                }
            }
            this.lock.unlock();
        } catch (Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }

    public void release() {
        Locale locale = Locale.US;
        AVMDLLog.d(TAG, String.format(locale, "----start release fetcher:%s", this));
        this.lock.lock();
        try {
            this.handle = 0L;
            this.lock.unlock();
            AVMDLLog.d(TAG, "remove fetcher rawkey:" + this.rawKey + ", fileKey:" + this.fileKey);
            AVMDLLog.d(TAG, String.format(locale, "****end call release:%s", this));
        } catch (Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }

    public int start(long j, String str, String str2, String str3) {
        int newUrl;
        AVMDLURLFetcherInterface fetcher;
        AVMDLLog.d(TAG, "----old api fallback retry Jni");
        AVMDLLog.d(TAG, "----start fetch rawkey:" + str);
        if (fetcherMaker == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            AVMDLLog.d(TAG, "****end fetch fail,fetcherMaker is null or rawky or filekey or originurl is null");
            return -1;
        }
        AVMDLLog.d(TAG, "----old api fallback retry engine");
        this.lock.lock();
        this.handle = j;
        try {
            try {
                fetcher = fetcherMaker.getFetcher(str, str2, str3);
                this.fetcherInstance = fetcher;
            } catch (Exception e2) {
                Locale locale = Locale.US;
                AVMDLLog.d(TAG, "****call start failed, get exception: " + e2.toString());
                this.lock.unlock();
                newUrl = FetcherListener.ErrorOverRetryTimesCode;
            }
            if (fetcher == null) {
                AVMDLLog.d(TAG, "****fail, get fetcher is null");
                return -1;
            }
            newUrl = getNewUrl(fetcher, str, str2, str3);
            Locale locale2 = Locale.US;
            AVMDLLog.d(TAG, "****call start end, result:" + newUrl);
            return newUrl;
        } finally {
            this.lock.unlock();
        }
    }

    public int start(long j, String str, String str2, String str3, String str4) {
        int newUrl;
        AVMDLURLFetcherInterface fetcher;
        AVMDLLog.d(TAG, "----new api fallback retry Jni");
        AVMDLLog.d(TAG, "----start fetch rawkey:" + str);
        AVMDLLog.d(TAG, "----start fetch engineID is:" + str4);
        if (newFetcherMaker != null) {
            AVMDLLog.d(TAG, "----new api fallback retry engine");
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                this.lock.lock();
                this.handle = j;
                try {
                    try {
                        this.engineId = str4;
                        fetcher = newFetcherMaker.getFetcher(str, str2, str3, str4);
                        this.fetcherInstance = fetcher;
                    } catch (Exception e2) {
                        Locale locale = Locale.US;
                        AVMDLLog.d(TAG, "****call start failed, get exception: " + e2.toString());
                        this.lock.unlock();
                        newUrl = FetcherListener.ErrorOverRetryTimesCode;
                    }
                    if (fetcher == null) {
                        AVMDLLog.d(TAG, "****fail, get fetcher is null");
                        return -1;
                    }
                    newUrl = getNewUrl(fetcher, str, str2, str3);
                    Locale locale2 = Locale.US;
                    AVMDLLog.d(TAG, "****call start end, result:" + newUrl);
                    return newUrl;
                } finally {
                    this.lock.unlock();
                }
            }
            AVMDLLog.d(TAG, "****end fetch fail,fetcherMaker is null or rawky or filekey or originurl or engineId is null");
            return -1;
        }
        AVMDLLog.d(TAG, "----old api fallback retry engine");
        return start(j, str, str2, str3);
    }
}
