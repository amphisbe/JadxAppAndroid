package com.aliyun.loader;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.aliyun.player.bean.ErrorCode;
import com.aliyun.player.bean.ErrorInfo;
import com.aliyun.utils.f;
import com.cicada.player.utils.NativeUsed;

/* JADX INFO: loaded from: classes.dex */
public class MediaLoader {
    public static final int OLD_CODE_EADDED = -300;
    public static final int OLD_CODE_ENOT_ENABLE = -301;
    private static final String TAG;
    private static Handler mMainHandler;
    private static MediaLoader sInstance;
    private OnLoadStatusListener onLoadStatusListener = null;

    public interface OnLoadStatusListener {
        void onCanceled(String str);

        void onCompleted(String str);

        @Deprecated
        void onError(String str, int i7, String str2);

        default void onErrorV2(String str, ErrorInfo errorInfo) {
        }
    }

    static {
        f.f();
        TAG = "MediaLoader";
        sInstance = null;
        mMainHandler = new Handler(Looper.getMainLooper());
    }

    private MediaLoader() {
    }

    public static MediaLoader getInstance() {
        if (sInstance == null) {
            synchronized (MediaLoader.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new MediaLoader();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public static void loadClass() {
    }

    private static native void nCancel(String str);

    private static native void nCancelAll();

    private static native void nLoad(String str, long j, int i7);

    @NativeUsed
    private static void nOnCanceled(final String str) {
        mMainHandler.post(new Runnable() { // from class: com.aliyun.loader.MediaLoader.4
            @Override // java.lang.Runnable
            public void run() {
                if (MediaLoader.getInstance().onLoadStatusListener != null) {
                    MediaLoader.getInstance().onLoadStatusListener.onCanceled(str);
                }
            }
        });
    }

    @NativeUsed
    private static void nOnCompleted(final String str) {
        mMainHandler.post(new Runnable() { // from class: com.aliyun.loader.MediaLoader.3
            @Override // java.lang.Runnable
            public void run() {
                if (MediaLoader.getInstance().onLoadStatusListener != null) {
                    MediaLoader.getInstance().onLoadStatusListener.onCompleted(str);
                    MediaLoader.getInstance().cancel(str);
                }
            }
        });
    }

    @NativeUsed
    private static void nOnError(final String str, final int i7, final String str2) {
        mMainHandler.post(new Runnable() { // from class: com.aliyun.loader.MediaLoader.1
            @Override // java.lang.Runnable
            public void run() {
                if (MediaLoader.getInstance().onLoadStatusListener != null) {
                    MediaLoader.getInstance().onLoadStatusListener.onError(str, i7, str2);
                }
                if (i7 != -300) {
                    MediaLoader.getInstance().cancel(str);
                }
            }
        });
    }

    @NativeUsed
    private static void nOnErrorV2(final String str, final int i7, final String str2) {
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
        mMainHandler.post(new Runnable() { // from class: com.aliyun.loader.MediaLoader.2
            @Override // java.lang.Runnable
            public void run() {
                if (MediaLoader.getInstance().onLoadStatusListener != null) {
                    ErrorInfo errorInfo = new ErrorInfo();
                    errorInfo.setCode(errorCode);
                    errorInfo.setMsg(str2);
                    MediaLoader.getInstance().onLoadStatusListener.onErrorV2(str, errorInfo);
                }
                if (i7 != ErrorCode.MEDIALOADER_ERROR_ADDED.getValue()) {
                    MediaLoader.getInstance().cancel(str);
                }
            }
        });
    }

    private static native void nPause(boolean z3, String str);

    public void cancel(String str) {
        if (f.b()) {
            if (TextUtils.isEmpty(str)) {
                nCancelAll();
            } else {
                nCancel(str);
            }
        }
    }

    public void load(String str, long j) {
        if (!f.b()) {
            f.f();
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            nLoad(str, j, 0);
        }
    }

    public void pause(String str) {
        if (f.b()) {
            nPause(true, str);
        }
    }

    public void resume(String str) {
        if (f.b()) {
            nPause(false, str);
        }
    }

    public void setOnLoadStatusListener(OnLoadStatusListener onLoadStatusListener) {
        this.onLoadStatusListener = onLoadStatusListener;
    }

    public void load(String str, long j, int i7) {
        if (f.b() && !TextUtils.isEmpty(str)) {
            nLoad(str, j, i7);
        }
    }
}
