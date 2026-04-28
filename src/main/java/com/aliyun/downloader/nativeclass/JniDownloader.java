package com.aliyun.downloader.nativeclass;

import Z1.a;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.aliyun.downloader.AliMediaDownloader;
import com.aliyun.downloader.DownloaderConfig;
import com.aliyun.player.bean.ErrorCode;
import com.aliyun.player.bean.ErrorInfo;
import com.aliyun.player.nativeclass.MediaInfo;
import com.aliyun.player.source.VidAuth;
import com.aliyun.player.source.VidSts;
import com.aliyun.utils.f;
import com.cicada.player.utils.Logger;
import java.lang.ref.WeakReference;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public class JniDownloader {
    static final String TAG = "JniDownloader";
    private static AliMediaDownloader.ConvertURLCallback sConvertURLCallback;
    private MainHandler mCurrentThreadHandler;
    private long mNativeContext;
    private AliMediaDownloader.OnPreparedListener mOnPreparedListener = null;
    private AliMediaDownloader.OnErrorListener mOnErrorListener = null;
    private AliMediaDownloader.OnProgressListener mOnProgressListener = null;
    private AliMediaDownloader.OnCompletionListener mOnCompletionListener = null;

    public static class MainHandler extends Handler {
        private WeakReference<JniDownloader> downloaderWeakReference;

        public MainHandler(JniDownloader jniDownloader, Looper looper) {
            super(looper);
            this.downloaderWeakReference = new WeakReference<>(jniDownloader);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            JniDownloader jniDownloader = this.downloaderWeakReference.get();
            if (jniDownloader != null) {
                jniDownloader.handleMessage(message);
            }
            super.handleMessage(message);
        }
    }

    static {
        f.f();
        f.e();
        sConvertURLCallback = null;
    }

    public JniDownloader(Context context) {
        if (!f.b()) {
            f.f();
        } else if (!f.a()) {
            f.e();
        } else {
            this.mCurrentThreadHandler = new MainHandler(this, Looper.getMainLooper());
            nConstruct();
        }
    }

    public static int deleteFile(String str, String str2, String str3, int i7) {
        if (f.b() && f.a()) {
            return sDeleteFile(str, str2, str3, i7);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleMessage(Message message) {
    }

    public static String nConvertURLCallback(String str, String str2) {
        AliMediaDownloader.ConvertURLCallback convertURLCallback = sConvertURLCallback;
        if (convertURLCallback != null) {
            return convertURLCallback.convertURL(str, str2);
        }
        return null;
    }

    private void onCompletion() {
        Logger.v(TAG, "onCompletion() ");
        this.mCurrentThreadHandler.post(new Runnable() { // from class: com.aliyun.downloader.nativeclass.JniDownloader.4
            @Override // java.lang.Runnable
            public void run() {
                if (JniDownloader.this.mOnCompletionListener != null) {
                    JniDownloader.this.mOnCompletionListener.onCompletion();
                }
            }
        });
    }

    private void onError(int i7, final String str, final String str2, String str3) {
        String str4 = TAG;
        StringBuilder sbP = a.p(i7, "onError() .. code = ", " , msg = ", str, " , extra = ");
        sbP.append(str2);
        sbP.append(" , requestid = ");
        sbP.append(str3);
        Logger.v(str4, sbP.toString());
        final ErrorCode errorCode = ErrorCode.ERROR_UNKNOWN;
        ErrorCode[] errorCodeArrValues = ErrorCode.values();
        int length = errorCodeArrValues.length;
        int i9 = 0;
        while (true) {
            if (i9 >= length) {
                break;
            }
            ErrorCode errorCode2 = errorCodeArrValues[i9];
            if (errorCode2.getValue() == i7) {
                errorCode = errorCode2;
                break;
            }
            i9++;
        }
        this.mCurrentThreadHandler.post(new Runnable() { // from class: com.aliyun.downloader.nativeclass.JniDownloader.2
            @Override // java.lang.Runnable
            public void run() {
                if (JniDownloader.this.mOnErrorListener != null) {
                    ErrorInfo errorInfo = new ErrorInfo();
                    errorInfo.setCode(errorCode);
                    errorInfo.setMsg(str);
                    errorInfo.setExtra(str2);
                    JniDownloader.this.mOnErrorListener.onError(errorInfo);
                }
            }
        });
    }

    private void onPrepared(Object obj) {
        Logger.v(TAG, "onPrepared(mediaInfo) = " + obj);
        if (obj == null) {
            return;
        }
        final MediaInfo mediaInfo = (MediaInfo) obj;
        this.mCurrentThreadHandler.post(new Runnable() { // from class: com.aliyun.downloader.nativeclass.JniDownloader.1
            @Override // java.lang.Runnable
            public void run() {
                if (JniDownloader.this.mOnPreparedListener != null) {
                    JniDownloader.this.mOnPreparedListener.onPrepared(mediaInfo);
                }
            }
        });
    }

    private void onProgress(final int i7, final int i9) {
        Logger.v(TAG, AbstractC4549a.f("onProgress() .. type = ", i7, ", percent = ", i9, "%"));
        this.mCurrentThreadHandler.post(new Runnable() { // from class: com.aliyun.downloader.nativeclass.JniDownloader.3
            @Override // java.lang.Runnable
            public void run() {
                if (JniDownloader.this.mOnProgressListener != null) {
                    if (i7 == 0) {
                        JniDownloader.this.mOnProgressListener.onDownloadingProgress(i9);
                    } else {
                        JniDownloader.this.mOnProgressListener.onProcessingProgress(i9);
                    }
                }
            }
        });
    }

    public static native int sDeleteFile(String str, String str2, String str3, int i7);

    public static void setConvertURLCallback(AliMediaDownloader.ConvertURLCallback convertURLCallback) {
        sConvertURLCallback = convertURLCallback;
    }

    public String getFilePath() {
        if (!f.b() || !f.a()) {
            return "";
        }
        String strNGetFilePath = nGetFilePath();
        Logger.v(TAG, "getFilePath() , return = " + strNGetFilePath);
        return strNGetFilePath;
    }

    public long getNativeContext() {
        return this.mNativeContext;
    }

    public native void nConstruct();

    public native void nDeleteFile();

    public native String nGetFilePath();

    public native void nPrepare(VidAuth vidAuth);

    public native void nPrepare(VidSts vidSts);

    public native void nRelease();

    public native void nSelectItem(int i7);

    public native void nSetConnectivityManager(Object obj);

    public native void nSetDownloaderConfig(Object obj);

    public native void nSetSaveDir(String str);

    public native void nStart();

    public native void nStop();

    public native void nUpdateSource(VidAuth vidAuth);

    public native void nUpdateSource(VidSts vidSts);

    public void prepare(VidAuth vidAuth) {
        if (f.b() && f.a()) {
            Logger.v(TAG, "prepare(vidAuth) vid :" + vidAuth.getVid());
            nPrepare(vidAuth);
        }
    }

    public void release() {
        if (f.b() && f.a()) {
            Logger.v(TAG, "release()");
            nRelease();
        }
    }

    public void selectItem(int i7) {
        if (f.b() && f.a()) {
            Logger.v(TAG, "selectItem(index) index :" + i7);
            nSelectItem(i7);
        }
    }

    public void setDownloaderConfig(DownloaderConfig downloaderConfig) {
        if (f.b() && f.a()) {
            Logger.v(TAG, "setDownloaderConfig() ");
            nSetDownloaderConfig(downloaderConfig);
        }
    }

    public void setNativeContext(long j) {
        Logger.d(TAG, "setNativeContext " + j);
        this.mNativeContext = j;
    }

    public void setOnCompletionListener(AliMediaDownloader.OnCompletionListener onCompletionListener) {
        this.mOnCompletionListener = onCompletionListener;
    }

    public void setOnErrorListener(AliMediaDownloader.OnErrorListener onErrorListener) {
        this.mOnErrorListener = onErrorListener;
    }

    public void setOnPreparedListener(AliMediaDownloader.OnPreparedListener onPreparedListener) {
        this.mOnPreparedListener = onPreparedListener;
    }

    public void setOnProgressListener(AliMediaDownloader.OnProgressListener onProgressListener) {
        this.mOnProgressListener = onProgressListener;
    }

    public void setSaveDir(String str) {
        if (f.b() && f.a()) {
            Logger.v(TAG, "setSaveDir() :" + str);
            nSetSaveDir(str);
        }
    }

    public void start() {
        if (f.b() && f.a()) {
            Logger.v(TAG, "start()");
            nStart();
        }
    }

    public void stop() {
        if (f.b() && f.a()) {
            Logger.v(TAG, "stop()");
            nStop();
        }
    }

    public void updateSource(VidAuth vidAuth) {
        if (f.b() && f.a()) {
            Logger.v(TAG, "updateSource(vidAuth) vid :" + vidAuth.getVid());
            nUpdateSource(vidAuth);
        }
    }

    public void deleteFile() {
        if (f.b() && f.a()) {
            Logger.v(TAG, "deleteFile()");
            nDeleteFile();
        }
    }

    public void prepare(VidSts vidSts) {
        if (f.b() && f.a()) {
            Logger.v(TAG, "prepare(vidSts) vid :" + vidSts.getVid());
            nPrepare(vidSts);
        }
    }

    public void updateSource(VidSts vidSts) {
        if (f.b() && f.a()) {
            Logger.v(TAG, "updateSource(vidsts) vid :" + vidSts.getVid());
            nUpdateSource(vidSts);
        }
    }
}
