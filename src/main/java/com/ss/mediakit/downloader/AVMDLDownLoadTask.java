package com.ss.mediakit.downloader;

import android.annotation.SuppressLint;
import com.ss.mediakit.medialoader.AVMDLLog;
import com.ss.mediakit.net.AVMDLThreadPool;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Locale;
import java.util.concurrent.Future;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public class AVMDLDownLoadTask {
    public static final int IsHttpOpen = 0;
    public static final int IsHttpRead = 1;
    public static final int IsInValidStep = -1;
    public static final int IsReponseHeader = 0;
    public static final int IsResponseComplete = 3;
    public static final int IsResponseData = 1;
    public static final int IsResponseDownloadInterruptEnd = 5;
    public static final int IsResponseError = 2;
    public static final int IsResponseInfo = 4;
    private static final String TAG = "AVMDLDownLoadTask";
    private File file;
    FileOutputStream fos;
    private Future mFuture;
    private AVMDLRequest mRequest;
    private AVMDLResponse mResponse;
    private long mHandle = 0;
    private boolean mIsRunning = false;
    private int mStep = -1;
    private Lock mHandleLock = new ReentrantLock();
    private Lock mResonseLock = new ReentrantLock();

    private static native void _notifyLoadInfo(long j, int i7, long j9, long j10, String str);

    private static native int _onRecvData(long j, byte[] bArr, int i7);

    @SuppressLint({"CI_DefaultLocale"})
    private void cancelResponse() {
        try {
            this.mResonseLock.lock();
            if (this.mResponse != null) {
                AVMDLLog.d(TAG, "start cancel response");
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.mResponse.cancel();
                Locale locale = Locale.US;
                AVMDLLog.d(TAG, "end cancel cost time:" + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
        } finally {
            this.mResonseLock.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CI_DefaultLocale"})
    public AVMDLResponse httOpen(AVMDLRequest aVMDLRequest) throws Exception {
        int i7;
        AVMDLResponse aVMDLResponseExcute;
        int i9;
        AVMDLLog.d(TAG, "start http open, url:" + aVMDLRequest.urls[aVMDLRequest.mCurlUrlIndex] + "object:" + this + "handle:" + this.mHandle);
        int i10 = aVMDLRequest.mCurlUrlIndex;
        setResponse(null);
        int length = i10;
        do {
            StringBuilder sb2 = new StringBuilder();
            Locale locale = Locale.US;
            int i11 = aVMDLRequest.mUrlState[length];
            int i12 = aVMDLRequest.mUrlErrCount[length];
            int i13 = aVMDLRequest.mMaxTryCout;
            StringBuilder sbS = AbstractC3879d.s("http open index:", length, " state:", i11, " trycount:");
            sbS.append(i12);
            sbS.append(" maxTry:");
            sbS.append(i13);
            sb2.append(sbS.toString());
            sb2.append(" url:");
            sb2.append(aVMDLRequest.urls[length]);
            AVMDLLog.d(TAG, sb2.toString());
            if (aVMDLRequest.mUrlState[length] == 0 && ((i7 = aVMDLRequest.mMaxTryCout) <= 0 || aVMDLRequest.mUrlErrCount[length] < i7)) {
                try {
                    aVMDLResponseExcute = AVMDLHttpExcutor.excute(aVMDLRequest, length);
                } catch (IOException e2) {
                    AVMDLLog.d(TAG, "io exception:" + e2.getLocalizedMessage() + "for url:" + aVMDLRequest.urls[length]);
                    aVMDLResponseExcute = null;
                }
                if (aVMDLResponseExcute != null && aVMDLResponseExcute.isOpenSuccessful()) {
                    AVMDLLog.d(TAG, "http open suc");
                    setResponse(aVMDLResponseExcute);
                    notifyToNative(0, aVMDLResponseExcute.statusCode, aVMDLResponseExcute.contentlength, null);
                    AVMDLLog.d(TAG, "end http open");
                    aVMDLResponseExcute.request = aVMDLRequest;
                    return aVMDLResponseExcute;
                }
                int[] iArr = aVMDLRequest.mUrlErrCount;
                iArr[length] = iArr[length] + 1;
                if (aVMDLResponseExcute != null && (i9 = aVMDLResponseExcute.statusCode) >= 400 && i9 < 600) {
                    aVMDLRequest.mUrlState[length] = 1;
                    Locale locale2 = Locale.US;
                    AVMDLLog.d(TAG, "set url state forbidden index:" + length);
                }
            }
            length = (length + 1) % aVMDLRequest.urls.length;
        } while (length != i10);
        AVMDLLog.d(TAG, "end http open");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CI_DefaultLocale"})
    public AVMDLResponse httpRead(AVMDLResponse aVMDLResponse, byte[] bArr) {
        int data = aVMDLResponse.readData(bArr);
        if (data > 0) {
            try {
                this.mHandleLock.lock();
                long j = this.mHandle;
                if (j != 0) {
                    _onRecvData(j, bArr, data);
                }
            } finally {
                this.mHandleLock.unlock();
            }
        }
        return aVMDLResponse;
    }

    @SuppressLint({"CI_DefaultLocale"})
    private void setHandle(long j) {
        try {
            this.mHandleLock.lock();
            this.mHandle = j;
            Locale locale = Locale.US;
            AVMDLLog.d(TAG, "set handle:" + j);
        } finally {
            this.mHandleLock.unlock();
        }
    }

    private void setResponse(AVMDLResponse aVMDLResponse) {
        this.mResonseLock.lock();
        this.mResponse = aVMDLResponse;
        this.mResonseLock.unlock();
    }

    public void close() {
        setHandle(0L);
        this.mIsRunning = false;
        cancelResponse();
    }

    @SuppressLint({"CI_DefaultLocale"})
    public void notifyToNative(int i7, long j, long j9, String str) {
        Locale locale = Locale.US;
        AVMDLLog.d(TAG, "notify type:" + i7 + " code:" + j + " param:" + j9 + " ");
        try {
            this.mHandleLock.lock();
            long j10 = this.mHandle;
            if (j10 != 0) {
                _notifyLoadInfo(j10, i7, j, j9, str);
            }
        } finally {
            this.mHandleLock.unlock();
        }
    }

    public int open(long j, Object obj, Object obj2, int i7, int i9, int i10) {
        if (j == 0 || obj == null) {
            AVMDLLog.e(TAG, "handle zero err");
            return -1;
        }
        AVMDLRequest aVMDLRequest = (AVMDLRequest) obj;
        String[] strArr = aVMDLRequest.urls;
        if (strArr == null || strArr.length == 0) {
            AVMDLLog.e(TAG, "no url err");
            return -2;
        }
        this.mRequest = aVMDLRequest;
        setHandle(j);
        this.mStep = 0;
        this.mIsRunning = true;
        this.mFuture = AVMDLThreadPool.addExecuteTask(new Runnable() { // from class: com.ss.mediakit.downloader.AVMDLDownLoadTask.1
            @Override // java.lang.Runnable
            public void run() throws Exception {
                StringBuilder sb2 = new StringBuilder("request start:");
                sb2.append(AVMDLDownLoadTask.this.mRequest.urls[0]);
                AVMDLLog.d(AVMDLDownLoadTask.TAG, sb2.toString() != null ? AVMDLDownLoadTask.this.mRequest.urls[0] : "url is null");
                AVMDLResponse aVMDLResponse = new AVMDLResponse(AVMDLDownLoadTask.this.mRequest, null, null);
                byte[] bArr = new byte[32768];
                while (AVMDLDownLoadTask.this.mIsRunning) {
                    int i11 = AVMDLDownLoadTask.this.mStep;
                    if (i11 == 0) {
                        aVMDLResponse = AVMDLDownLoadTask.this.httOpen(aVMDLResponse.request);
                        if (aVMDLResponse == null || !aVMDLResponse.isOpenSuccessful()) {
                            AVMDLDownLoadTask.this.notifyToNative(2, -777L, 0L, null);
                            AVMDLLog.d(AVMDLDownLoadTask.TAG, "request is error http open fail");
                            return;
                        }
                        AVMDLDownLoadTask.this.mStep = 1;
                    } else if (i11 != 1) {
                        continue;
                    } else {
                        aVMDLResponse = AVMDLDownLoadTask.this.httpRead(aVMDLResponse, bArr);
                        if (!aVMDLResponse.isReadSuccessful()) {
                            AVMDLLog.d(AVMDLDownLoadTask.TAG, "read fail try http open");
                            AVMDLDownLoadTask.this.mStep = 0;
                        } else if (aVMDLResponse.isFinish()) {
                            AVMDLDownLoadTask.this.notifyToNative(3, 0L, aVMDLResponse.contentlength, null);
                            AVMDLLog.d(AVMDLDownLoadTask.TAG, "request is finish");
                            return;
                        }
                    }
                }
                AVMDLLog.d(AVMDLDownLoadTask.TAG, "request is interrupt end url:" + AVMDLDownLoadTask.this.mRequest.urls[0]);
                AVMDLDownLoadTask.this.notifyToNative(5, 0L, 0L, null);
            }
        });
        return 0;
    }
}
