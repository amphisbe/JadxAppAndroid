package com.ss.ttm.player;

import android.media.ImageReader;
import android.os.Build;
import android.os.Handler;
import android.view.Surface;
import com.ss.ttm.utils.AVLogger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class AJProducerManager {
    private static final int DEFAULT_MAX_CACHE_SIZE = 2;
    public static final int DEFAULT_MAX_IMAGE = 2;
    public static final int IMAGEREADER_STATUS = 1;
    public static final int IMAGEREADER_STATUS_CLOSE = 1;
    public static final int IMAGEREADER_STATUS_OPEN = 2;
    private static int MaxImages = 2;
    public static final int NATIVE_WINDOW_API_CPU = 2;
    public static final int NATIVE_WINDOW_API_EGL = 1;
    public static final int NATIVE_WINDOW_API_MEDIA = 3;
    public static final int NATIVE_WINDOW_API_NONE = 0;
    private static final String TAG = "AJProducerManager";
    private static HashMap<Long, ImageReaderListenerWrapper> mIRLWrapperMap = new HashMap<>();
    private static ArrayList<AJImageReaderProducer> mFreeIRProducerList = new ArrayList<>();
    private static ArrayList<AJImageReaderProducer> mUsingIRProducerList = new ArrayList<>();

    public static class AJImageReaderProducer {
        private int mApiType;
        private ImageReader mImageReader;
        private ImageReader.OnImageAvailableListener mListener;
        private long mUsingPlayerId;

        public AJImageReaderProducer(long j, int i7, int i9) {
            this.mApiType = 0;
            this.mUsingPlayerId = 0L;
            if (Build.VERSION.SDK_INT >= 29) {
                this.mImageReader = ImageReader.newInstance(1, 1, 35, i7 <= 0 ? 2 : i7, 304L);
            } else {
                this.mImageReader = ImageReader.newInstance(1, 1, 35, i7 <= 0 ? 2 : i7);
            }
            this.mApiType = i9;
            this.mUsingPlayerId = j;
            AVLogger.d(AJProducerManager.TAG, "new:" + this);
        }

        public Surface getSurface() {
            ImageReader imageReader = this.mImageReader;
            if (imageReader == null) {
                return null;
            }
            return imageReader.getSurface();
        }

        public void release() {
            ImageReader imageReader = this.mImageReader;
            if (imageReader != null) {
                imageReader.close();
                this.mImageReader = null;
            }
        }

        public void setOnImageAvailableListener(ImageReader.OnImageAvailableListener onImageAvailableListener, Handler handler) {
            ImageReader imageReader = this.mImageReader;
            if (imageReader != null) {
                imageReader.setOnImageAvailableListener(onImageAvailableListener, handler);
                AVLogger.d(AJProducerManager.TAG, "setOnImageAvailableListener:" + this + ",handler:" + handler);
                if (onImageAvailableListener != null) {
                    AJProducerManager.notifyImageReaderStatus(onImageAvailableListener, 2);
                } else {
                    AJProducerManager.notifyImageReaderStatus(this.mListener, 1);
                }
                this.mListener = onImageAvailableListener;
            }
        }

        public String toString() {
            return "[" + super.toString() + ",pid:" + this.mUsingPlayerId + ",reader:" + this.mImageReader + "]";
        }
    }

    public static class ImageReaderListenerWrapper {
        public Handler handler;
        public ImageReader.OnImageAvailableListener listener;

        public ImageReaderListenerWrapper(ImageReader.OnImageAvailableListener onImageAvailableListener, Handler handler) {
            this.listener = onImageAvailableListener;
            this.handler = handler;
        }
    }

    @CalledByNative
    public static synchronized Surface getAvailableSurface(long j, int i7, int i9) {
        if (j == 0) {
            return null;
        }
        ImageReaderListenerWrapper imageReaderListenerWrapper = mIRLWrapperMap.get(Long.valueOf(j));
        if (imageReaderListenerWrapper == null) {
            AVLogger.w(TAG, "no listener,playerId:" + j);
            return null;
        }
        for (AJImageReaderProducer aJImageReaderProducer : mUsingIRProducerList) {
            if (aJImageReaderProducer.mUsingPlayerId == j && aJImageReaderProducer.mApiType == i7) {
                return aJImageReaderProducer.getSurface();
            }
        }
        Iterator<AJImageReaderProducer> it = mFreeIRProducerList.iterator();
        while (it.hasNext()) {
            AJImageReaderProducer next = it.next();
            if ((i7 == 2 && next.mApiType == 2) || (i7 != 2 && next.mApiType != 2)) {
                it.remove();
                next.mUsingPlayerId = j;
                mUsingIRProducerList.add(next);
                next.setOnImageAvailableListener(imageReaderListenerWrapper.listener, imageReaderListenerWrapper.handler);
                return next.getSurface();
            }
        }
        AJImageReaderProducer aJImageReaderProducer2 = new AJImageReaderProducer(j, MaxImages, i7);
        mUsingIRProducerList.add(aJImageReaderProducer2);
        aJImageReaderProducer2.setOnImageAvailableListener(imageReaderListenerWrapper.listener, imageReaderListenerWrapper.handler);
        return aJImageReaderProducer2.getSurface();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void notifyImageReaderStatus(ImageReader.OnImageAvailableListener onImageAvailableListener, int i7) {
        if (onImageAvailableListener != null) {
            try {
                Class<?> cls = onImageAvailableListener.getClass();
                Class cls2 = Integer.TYPE;
                cls.getDeclaredMethod("setIntOption", cls2, cls2).invoke(onImageAvailableListener, 1, Integer.valueOf(i7));
            } catch (Exception unused) {
            }
        }
    }

    @CalledByNative
    public static synchronized void releaseSurface(long j, int i7) {
        try {
            Iterator<AJImageReaderProducer> it = mUsingIRProducerList.iterator();
            while (it.hasNext()) {
                AJImageReaderProducer next = it.next();
                if (next.mUsingPlayerId == j && next.mApiType == i7) {
                    it.remove();
                    next.setOnImageAvailableListener(null, null);
                    next.mUsingPlayerId = 0L;
                    if (mFreeIRProducerList.size() >= 2) {
                        mFreeIRProducerList.remove(0).release();
                    }
                    mFreeIRProducerList.add(next);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static void setMaxImages(int i7) {
        if (i7 <= 0) {
            i7 = 2;
        }
        MaxImages = i7;
    }

    public static synchronized void setOnImageAvailableListener(long j, ImageReader.OnImageAvailableListener onImageAvailableListener, Handler handler) {
        try {
            AVLogger.d(TAG, "setOnImageAvailableListener,playerId:" + j + ",listener:" + onImageAvailableListener + ",handler:" + handler);
            if (j == 0) {
                return;
            }
            if (onImageAvailableListener == null) {
                mIRLWrapperMap.remove(Long.valueOf(j));
            } else {
                mIRLWrapperMap.put(Long.valueOf(j), new ImageReaderListenerWrapper(onImageAvailableListener, handler));
            }
            for (AJImageReaderProducer aJImageReaderProducer : mUsingIRProducerList) {
                if (aJImageReaderProducer.mUsingPlayerId == j) {
                    aJImageReaderProducer.setOnImageAvailableListener(onImageAvailableListener, handler);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
