package com.aliyun.loader;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.aliyun.player.bean.ErrorCode;
import com.aliyun.player.bean.ErrorInfo;
import com.aliyun.player.nativeclass.MediaInfo;
import com.aliyun.player.source.VidAuth;
import com.aliyun.player.source.VidSts;
import com.aliyun.utils.f;
import com.cicada.player.utils.NativeUsed;

/* JADX INFO: loaded from: classes.dex */
public class VodMediaLoader {
    private static final String TAG;
    private static Handler mMainHandler;
    private static VodMediaLoader sInstance;
    private OnLoadStatusListener onLoadStatusListener = null;

    public interface OnLoadStatusListener {
        void onCanceled(String str, int i7);

        void onCompleted(String str, int i7);

        void onError(String str, int i7, int i9, String str2);

        void onErrorV2(String str, int i7, ErrorInfo errorInfo);

        void onPrepared(MediaInfo mediaInfo);
    }

    static {
        f.f();
        TAG = "MediaLoader";
        sInstance = null;
        mMainHandler = new Handler(Looper.getMainLooper());
    }

    private VodMediaLoader() {
    }

    public static VodMediaLoader getInstance() {
        if (sInstance == null) {
            synchronized (MediaLoader.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new VodMediaLoader();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public static void loadClass() {
    }

    private static native void nCancel(String str, int i7);

    private static native void nLoad(String str, int i7, long j);

    @NativeUsed
    private static void nOnCanceled(final String str, final int i7) {
        mMainHandler.post(new Runnable() { // from class: com.aliyun.loader.VodMediaLoader.5
            @Override // java.lang.Runnable
            public void run() {
                if (VodMediaLoader.getInstance().onLoadStatusListener != null) {
                    VodMediaLoader.getInstance().onLoadStatusListener.onCanceled(str, i7);
                }
            }
        });
    }

    @NativeUsed
    private static void nOnCompleted(final String str, final int i7) {
        mMainHandler.post(new Runnable() { // from class: com.aliyun.loader.VodMediaLoader.4
            @Override // java.lang.Runnable
            public void run() {
                if (VodMediaLoader.getInstance().onLoadStatusListener != null) {
                    VodMediaLoader.getInstance().onLoadStatusListener.onCompleted(str, i7);
                }
            }
        });
    }

    @NativeUsed
    private static void nOnError(final String str, final int i7, final int i9, final String str2) {
        mMainHandler.post(new Runnable() { // from class: com.aliyun.loader.VodMediaLoader.2
            @Override // java.lang.Runnable
            public void run() {
                if (VodMediaLoader.getInstance().onLoadStatusListener != null) {
                    VodMediaLoader.getInstance().onLoadStatusListener.onError(str, i7, i9, str2);
                }
            }
        });
    }

    @NativeUsed
    private static void nOnErrorV2(final String str, final int i7, int i9, final String str2) {
        final ErrorCode errorCode = ErrorCode.ERROR_UNKNOWN;
        ErrorCode[] errorCodeArrValues = ErrorCode.values();
        int length = errorCodeArrValues.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                break;
            }
            ErrorCode errorCode2 = errorCodeArrValues[i10];
            if (errorCode2.getValue() == i9) {
                errorCode = errorCode2;
                break;
            }
            i10++;
        }
        mMainHandler.post(new Runnable() { // from class: com.aliyun.loader.VodMediaLoader.3
            @Override // java.lang.Runnable
            public void run() {
                if (VodMediaLoader.getInstance().onLoadStatusListener != null) {
                    ErrorInfo errorInfo = new ErrorInfo();
                    errorInfo.setCode(errorCode);
                    errorInfo.setMsg(str2);
                    VodMediaLoader.getInstance().onLoadStatusListener.onErrorV2(str, i7, errorInfo);
                    MediaLoader.getInstance().cancel(str);
                }
            }
        });
    }

    @NativeUsed
    private static void nOnPrepared(final Object obj) {
        mMainHandler.post(new Runnable() { // from class: com.aliyun.loader.VodMediaLoader.1
            @Override // java.lang.Runnable
            public void run() {
                if (VodMediaLoader.getInstance().onLoadStatusListener != null) {
                    VodMediaLoader.getInstance().onLoadStatusListener.onPrepared((MediaInfo) obj);
                }
            }
        });
    }

    private static native void nPause(boolean z3, String str, int i7);

    private static native void nPrepareAuth(Object obj);

    private static native void nPrepareSts(Object obj);

    private static native void nRemoveSource(String str);

    public void cancel(String str, int i7) {
        if (f.b()) {
            nCancel(str, i7);
        }
    }

    public void load(String str, int i7, long j) {
        if (!f.b()) {
            f.f();
        } else {
            if (TextUtils.isEmpty(str) || i7 < 0) {
                return;
            }
            nLoad(str, i7, j);
        }
    }

    public void pause(String str, int i7) {
        if (f.b() && !TextUtils.isEmpty(str) && i7 >= 0) {
            nPause(true, str, i7);
        }
    }

    public void prepareVidSource(VidAuth vidAuth) {
        if (f.b()) {
            nPrepareAuth(vidAuth);
        }
    }

    public void removeVidSource(String str) {
        if (f.b()) {
            nRemoveSource(str);
        }
    }

    public void resume(String str, int i7) {
        if (f.b() && !TextUtils.isEmpty(str) && i7 >= 0) {
            nPause(false, str, i7);
        }
    }

    public void setOnLoadStatusListener(OnLoadStatusListener onLoadStatusListener) {
        this.onLoadStatusListener = onLoadStatusListener;
    }

    public void prepareVidSource(VidSts vidSts) {
        if (f.b()) {
            nPrepareSts(vidSts);
        }
    }
}
