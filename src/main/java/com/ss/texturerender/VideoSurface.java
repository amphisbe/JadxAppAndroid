package com.ss.texturerender;

import Z1.a;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.media.ImageReader;
import android.opengl.EGLContext;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.MotionEvent;
import android.view.Surface;
import com.ss.texturerender.VideoSurfaceTexture;
import com.ss.texturerender.effect.PicoTextureObj;
import com.ss.texturerender.effect.vr.director.picodirector.PicoQuaternion;
import com.ss.texturerender.math.Quaternion;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public class VideoSurface extends Surface implements VideoSurfaceTexture.TextureDrawCallback, VideoSurfaceTexture.TextureErrorCallback, Handler.Callback {
    public static final int ERROR_SR_EXE_FAIL = 2;
    public static final int ERROR_SR_INIT_FAIL = 1;
    private static final int MSG_EFFECT_ERROR = 4097;
    private static final int MSG_HEADPOSE_UPDATE = 4098;
    private static final int MSG_TEXTURE_UPDATE = 4096;
    public static final int OPERATE_ADD = 1;
    public static final int OPERATE_RELEASE = 2;
    public static final int OPERATE_RELEASE_ALL = 3;
    public static final int SUPER_RES_CLOSE = 0;
    public static final int SUPER_RES_NN_ALG = 2;
    public static final int SUPER_RES_OPEN = 1;
    public static final int SUPER_RES_STAT_1_5 = 4;
    public static final int SUPER_RES_STAT_ALG_R = 0;
    public static final int SUPER_RES_STAT_ALG_V = 1;
    public static final int SUPER_RES_STAT_BMF_BACKEND_AUTO = 0;
    public static final int SUPER_RES_STAT_BMF_BACKEND_CPU = 1;
    public static final int SUPER_RES_STAT_BMF_BACKEND_DSP = 4;
    public static final int SUPER_RES_STAT_BMF_BACKEND_OPENCL = 2;
    public static final int SUPER_RES_STAT_BMF_BACKEND_OPENGL = 3;
    public static final int SUPER_RES_STAT_BMF_SRV1 = 8;
    public static final int SUPER_RES_STAT_BMF_SRV1_COMPOUND_OPT = 13;
    public static final int SUPER_RES_STAT_BMF_SRV1_COMPOUND_YUV = 12;
    public static final int SUPER_RES_STAT_BMF_SRV1_OPT = 10;
    public static final int SUPER_RES_STAT_BMF_SRV1_OPT_YUV = 11;
    public static final int SUPER_RES_STAT_BMF_SRV2 = 9;
    public static final int SUPER_RES_STAT_BMF_SRV3_4_OPT_OES = 17;
    public static final int SUPER_RES_STAT_BMF_SR_HP_V4_1 = 18;
    public static final int SUPER_RES_STAT_BMF_SR_HP_V6_1 = 19;

    @Deprecated
    public static final int SUPER_RES_STAT_BMF_V1 = 5;

    @Deprecated
    public static final int SUPER_RES_STAT_BMF_V1_OPT = 7;

    @Deprecated
    public static final int SUPER_RES_STAT_BMF_V2 = 6;
    public static final int SUPER_SCALE_TYPE_1_1 = 4;
    public static final int SUPER_SCALE_TYPE_1_2 = 8;
    public static final int SUPER_SCALE_TYPE_1_3 = 16;
    public static final int SUPER_SCALE_TYPE_1_4 = 32;
    public static final int SUPER_SCALE_TYPE_1_5 = 1;
    public static final int SUPER_SCALE_TYPE_2_0 = 0;
    public static final int SUPER_SCALE_TYPE_2_0_NEW = 2;
    private static final String TAG = "VideoSurface";
    private RenderCheckDispatcher mCheckDispatcher;
    private OnDrawFrameListener mDrawFrameListener;
    private boolean mEnableNoRenderCheck;
    private ArrayList<OnErrorListenerExt> mErrorListenerExts;

    @Deprecated
    private ArrayList<OnErrorListener> mErrorListeners;
    private OnExtraSurfaceDrawListener mExtraSurfaceDrawFrameListener;
    private Object mHandlerObject;
    private OnHeadposeChangedListener mHeadposeChangedListener;
    private Bundle mMsgObjectBundle;
    private Handler mNotifyHandler;
    private OnSetSurfaceListener mOnSetSurfaceListener;
    private float mQuatW;
    private float mQuatX;
    private float mQuatY;
    private float mQuatZ;
    private FrameRenderChecker mRenderChecker;
    private int mRenderDevice;
    protected int mSurfaceHeight;
    private VideoSurfaceTexture mSurfaceTexture;
    private VideoSurfaceTexturePicoInterface mSurfaceTexturePicoListener;
    protected int mSurfaceWidth;
    private int mTexType;

    public interface FrameRenderCallback extends Serializable {
        int onBytebufferCallbck(int i7, ByteBuffer byteBuffer, int i9, int i10, long j);

        int onTextureCallback(int i7, int i9, int i10, EGLContext eGLContext, int i11, int i12, long j);
    }

    public interface OnDrawFrameListener {
        void onDraw(long j);
    }

    @Deprecated
    public interface OnErrorListener {
        void onError(int i7);
    }

    public static class OnErrorListenerExt {
        public void onError(int i7, int i9, String str) {
            StringBuilder sbS = AbstractC3879d.s("OnErrorListenerExt (default impl) onError reason=", i7, " type=", i9, " msg=");
            sbS.append(str);
            TextureRenderLog.i(-1, VideoSurface.TAG, sbS.toString());
        }
    }

    public interface OnExtraSurfaceDrawListener {
        void onExtraSurfaceDraw(Surface surface, long j);
    }

    public interface OnHeadposeChangedListener {
        void onHeadposeChanged(Quaternion quaternion);
    }

    public interface OnNoRenderListener {
        void onNoRenderEnd(int i7);

        void onNoRenderStart(int i7);
    }

    public interface OnSetSurfaceListener {
        int onSetSurface(VideoSurface videoSurface, Surface surface);
    }

    public interface SaveFrameCallback extends Serializable {
        int onFrame(ByteBuffer byteBuffer, int i7, int i9);
    }

    public interface VQScoreCallback extends Serializable {
        int onProcessScore(float f5, long j, long j9);
    }

    public VideoSurface(VideoSurfaceTexture videoSurfaceTexture) {
        super(videoSurfaceTexture);
        this.mSurfaceTexturePicoListener = null;
        this.mErrorListeners = null;
        this.mErrorListenerExts = null;
        this.mTexType = -1;
        this.mQuatX = 0.0f;
        this.mQuatY = 0.0f;
        this.mQuatZ = 0.0f;
        this.mQuatW = 1.0f;
        this.mRenderDevice = -1;
        this.mSurfaceWidth = 0;
        this.mSurfaceHeight = 0;
        init(videoSurfaceTexture, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void init(VideoSurfaceTexture videoSurfaceTexture, boolean z3) {
        this.mSurfaceTexture = videoSurfaceTexture;
        if (z3) {
            this.mSurfaceTexturePicoListener = (VideoSurfaceTexturePicoInterface) videoSurfaceTexture;
        }
        if (videoSurfaceTexture != 0) {
            this.mTexType = videoSurfaceTexture.texType();
        }
        if (Looper.myLooper() != null) {
            this.mNotifyHandler = new Handler(this);
        } else {
            this.mNotifyHandler = new Handler(Looper.getMainLooper(), this);
        }
        this.mHandlerObject = new Object();
        this.mMsgObjectBundle = new Bundle();
        this.mRenderChecker = new FrameRenderChecker(this.mCheckDispatcher, videoSurfaceTexture);
    }

    private synchronized void releaseTexture() {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.releaseOffScreenSurface(false);
            this.mSurfaceTexture = null;
        }
    }

    public int drawImage(Bitmap bitmap) {
        VideoSurfaceTexture videoSurfaceTexture;
        if (bitmap == null || bitmap.isRecycled() || (videoSurfaceTexture = this.mSurfaceTexture) == null) {
            TextureRenderLog.e(this.mTexType, TAG, "drawImage error");
            return -1;
        }
        videoSurfaceTexture.setDefaultBufferSize(bitmap.getWidth(), bitmap.getHeight());
        updateTexDimension(bitmap.getWidth(), bitmap.getHeight());
        Canvas canvasLockCanvas = lockCanvas(null);
        canvasLockCanvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        unlockCanvasAndPost(canvasLockCanvas);
        return 0;
    }

    @Override // android.view.Surface
    public void finalize() throws Throwable {
        releaseTexture();
        super.finalize();
    }

    public void frameMetaCallback(long j, long j9, Map<Integer, String> map) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.frameMetaCallback(j, j9, map);
        }
    }

    public VideoSurface getExtraVideoSurface() {
        VideoSurfaceTexture extraVideoSurfaceTexture;
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture == null || (extraVideoSurfaceTexture = videoSurfaceTexture.getExtraVideoSurfaceTexture()) == null) {
            return null;
        }
        return extraVideoSurfaceTexture.getOffScreenSurface();
    }

    public float getFloatOption(int i7) {
        switch (i7) {
            case 112:
                return this.mQuatX;
            case 113:
                return this.mQuatY;
            case 114:
                return this.mQuatZ;
            case 115:
                return this.mQuatW;
            default:
                return getFloatOption(i7, -1);
        }
    }

    public int[] getFovResult() {
        VideoSurfaceTexturePicoInterface videoSurfaceTexturePicoInterface = this.mSurfaceTexturePicoListener;
        if (videoSurfaceTexturePicoInterface != null) {
            return videoSurfaceTexturePicoInterface.getFovResult();
        }
        return null;
    }

    public ImageReader.OnImageAvailableListener getFrameProducer() {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture == null) {
            return null;
        }
        return (ImageReader.OnImageAvailableListener) videoSurfaceTexture.getFrameProducer();
    }

    public int getIntOption(int i7) {
        return i7 != 133 ? getIntOption(i7, -1) : this.mRenderDevice;
    }

    public long getLongOption(int i7) {
        return getLongOption(i7, -1);
    }

    public Object getOption(Bundle bundle) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            return videoSurfaceTexture.getOption(bundle);
        }
        return null;
    }

    public Surface getRenderSurface() {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            return videoSurfaceTexture.getRenderSurface();
        }
        return null;
    }

    public Handler getRenderhandler() {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture == null) {
            return null;
        }
        return videoSurfaceTexture.getRenderHandler();
    }

    public String getStringOption(int i7) {
        return getStringOption(i7, -1);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        VideoSurfaceTexture videoSurfaceTexture;
        switch (message.what) {
            case 4096:
                if (this.mDrawFrameListener != null && (videoSurfaceTexture = this.mSurfaceTexture) != null) {
                    int i7 = message.arg1;
                    int serial = videoSurfaceTexture.getSerial();
                    if (i7 == serial) {
                        Bundle data = message.getData();
                        long j = data.getLong(VideoSurfaceTexture.KEY_TIME);
                        if (data.getParcelable(VideoSurfaceTexture.KEY_SURFACE) != null) {
                            Surface surface = (Surface) data.getParcelable(VideoSurfaceTexture.KEY_SURFACE);
                            OnExtraSurfaceDrawListener onExtraSurfaceDrawListener = this.mExtraSurfaceDrawFrameListener;
                            if (onExtraSurfaceDrawListener != null) {
                                onExtraSurfaceDrawListener.onExtraSurfaceDraw(surface, j);
                            }
                        } else {
                            this.mQuatX = data.getFloat(VideoSurfaceTexture.KEY_QUATERNION_X);
                            this.mQuatY = data.getFloat(VideoSurfaceTexture.KEY_QUATERNION_Y);
                            this.mQuatZ = data.getFloat(VideoSurfaceTexture.KEY_QUATERNION_Z);
                            this.mQuatW = data.getFloat(VideoSurfaceTexture.KEY_QUATERNION_W);
                            OnDrawFrameListener onDrawFrameListener = this.mDrawFrameListener;
                            if (onDrawFrameListener != null) {
                                onDrawFrameListener.onDraw(j);
                            }
                        }
                    } else {
                        TextureRenderLog.i(this.mTexType, TAG, a.e(i7, serial, "serial change :", ", "));
                    }
                    break;
                }
                break;
            case MSG_EFFECT_ERROR /* 4097 */:
                if (this.mSurfaceTexture != null) {
                    int i9 = message.arg1;
                    int i10 = message.arg2;
                    String string = message.obj.toString();
                    ArrayList<OnErrorListener> arrayList = this.mErrorListeners;
                    if (arrayList != null) {
                        Iterator<OnErrorListener> it = arrayList.iterator();
                        while (it.hasNext()) {
                            it.next().onError(i9);
                        }
                    }
                    ArrayList<OnErrorListenerExt> arrayList2 = this.mErrorListenerExts;
                    if (arrayList2 != null) {
                        Iterator<OnErrorListenerExt> it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            it2.next().onError(i9, i10, string);
                        }
                    }
                    break;
                }
                break;
            case MSG_HEADPOSE_UPDATE /* 4098 */:
                if (this.mHeadposeChangedListener != null && this.mSurfaceTexture != null) {
                    Bundle data2 = message.getData();
                    this.mQuatX = data2.getFloat(VideoSurfaceTexture.KEY_QUATERNION_X);
                    this.mQuatY = data2.getFloat(VideoSurfaceTexture.KEY_QUATERNION_Y);
                    this.mQuatZ = data2.getFloat(VideoSurfaceTexture.KEY_QUATERNION_Z);
                    float f5 = data2.getFloat(VideoSurfaceTexture.KEY_QUATERNION_W);
                    this.mQuatW = f5;
                    OnHeadposeChangedListener onHeadposeChangedListener = this.mHeadposeChangedListener;
                    if (onHeadposeChangedListener != null) {
                        onHeadposeChangedListener.onHeadposeChanged(new Quaternion(this.mQuatX, this.mQuatY, this.mQuatZ, f5));
                    }
                    break;
                }
                break;
        }
        return true;
    }

    public void ignoreSRResolutionCheck(boolean z3) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.ignoreSRResolutionCheck(z3);
        }
    }

    public boolean isUpdateFrame() {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            return videoSurfaceTexture.isUpdateFrame();
        }
        return false;
    }

    public void onHeadposeChanged(int i7, float f5, float f10, float f11, float f12) {
        if (this.mHeadposeChangedListener == null) {
            return;
        }
        synchronized (this.mHandlerObject) {
            Message messageObtainMessage = this.mNotifyHandler.obtainMessage(MSG_HEADPOSE_UPDATE);
            this.mMsgObjectBundle.putFloat(VideoSurfaceTexture.KEY_QUATERNION_X, f5);
            this.mMsgObjectBundle.putFloat(VideoSurfaceTexture.KEY_QUATERNION_Y, f10);
            this.mMsgObjectBundle.putFloat(VideoSurfaceTexture.KEY_QUATERNION_Z, f11);
            this.mMsgObjectBundle.putFloat(VideoSurfaceTexture.KEY_QUATERNION_W, f12);
            messageObtainMessage.arg1 = i7;
            messageObtainMessage.setData(this.mMsgObjectBundle);
            messageObtainMessage.sendToTarget();
        }
    }

    @Override // com.ss.texturerender.VideoSurfaceTexture.TextureErrorCallback
    public void onTextureRenderError(int i7, int i9, String str) {
        ArrayList<OnErrorListenerExt> arrayList;
        ArrayList<OnErrorListener> arrayList2 = this.mErrorListeners;
        if ((arrayList2 == null || arrayList2.isEmpty()) && ((arrayList = this.mErrorListenerExts) == null || arrayList.isEmpty())) {
            return;
        }
        synchronized (this.mHandlerObject) {
            this.mNotifyHandler.obtainMessage(MSG_EFFECT_ERROR, i7, i9, str).sendToTarget();
        }
    }

    @Override // com.ss.texturerender.VideoSurfaceTexture.TextureDrawCallback
    public void onTextureUpdate(int i7, long j) {
        if (this.mDrawFrameListener == null) {
            return;
        }
        synchronized (this.mHandlerObject) {
            Message messageObtainMessage = this.mNotifyHandler.obtainMessage(4096);
            this.mMsgObjectBundle.putLong(VideoSurfaceTexture.KEY_TIME, j);
            messageObtainMessage.arg1 = i7;
            messageObtainMessage.setData(this.mMsgObjectBundle);
            messageObtainMessage.sendToTarget();
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            return videoSurfaceTexture.onTouchEvent(motionEvent);
        }
        return false;
    }

    public void pause(boolean z3) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.pause(z3, true);
        }
    }

    public void preRender() {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.preRender();
        }
    }

    @Override // android.view.Surface
    public void release() {
        TextureRenderLog.i(this.mTexType, TAG, this + "release");
        super.release();
        this.mRenderChecker.stop();
        releaseTexture();
        synchronized (this.mHandlerObject) {
            try {
                this.mDrawFrameListener = null;
                this.mNotifyHandler = null;
                ArrayList<OnErrorListener> arrayList = this.mErrorListeners;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList<OnErrorListenerExt> arrayList2 = this.mErrorListenerExts;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Bitmap saveFrame() {
        return saveFrame(null, null);
    }

    @TargetApi(15)
    public void setDefaultSize(int i7, int i9) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.setDefaultBufferSize(i7, i9);
        }
    }

    public void setEffect(Bundle bundle) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.setEffect(bundle);
        }
    }

    public void setExtraRenderSurface(Surface surface, int i7) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.setExtraSurface(surface, i7);
        }
    }

    public void setFloatOption(int i7, float f5) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.setOption(i7, f5);
        }
    }

    public void setFrameRenderChecker(RenderCheckDispatcher renderCheckDispatcher) {
        if (renderCheckDispatcher != null) {
            renderCheckDispatcher.setEnabled(this.mEnableNoRenderCheck);
        }
        this.mCheckDispatcher = renderCheckDispatcher;
        this.mRenderChecker.setCheckDispatcher(renderCheckDispatcher);
    }

    public void setIntOption(int i7, int i9) {
        if (i7 == 1) {
            VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
            if (videoSurfaceTexture != null) {
                videoSurfaceTexture.updateVideoState(i9);
                return;
            }
            return;
        }
        if (i7 == 133) {
            if (this.mRenderDevice != 1) {
                this.mRenderDevice = i9;
                TextureRenderLog.i(this.mTexType, TAG, "render device:" + this.mRenderDevice);
                return;
            }
            return;
        }
        if (i7 == 33) {
            if (i9 == 1) {
                this.mRenderChecker.start();
                return;
            } else {
                this.mRenderChecker.stop();
                return;
            }
        }
        if (i7 != 34) {
            VideoSurfaceTexture videoSurfaceTexture2 = this.mSurfaceTexture;
            if (videoSurfaceTexture2 != null) {
                videoSurfaceTexture2.setOption(i7, i9);
                return;
            }
            return;
        }
        boolean z3 = i9 == 1;
        this.mEnableNoRenderCheck = z3;
        RenderCheckDispatcher renderCheckDispatcher = this.mCheckDispatcher;
        if (renderCheckDispatcher != null) {
            renderCheckDispatcher.setEnabled(z3);
        }
    }

    public void setIsPicoVRScene(boolean z3) {
        VideoSurfaceTexturePicoInterface videoSurfaceTexturePicoInterface = this.mSurfaceTexturePicoListener;
        if (videoSurfaceTexturePicoInterface != null) {
            videoSurfaceTexturePicoInterface.setIsPicoVRScene(z3);
        }
    }

    public void setLooper(Looper looper) {
        if (looper != null) {
            this.mNotifyHandler = new Handler(looper, this);
        }
    }

    public void setNoRenderListener(OnNoRenderListener onNoRenderListener) {
        this.mRenderChecker.setListener(onNoRenderListener);
    }

    public void setObjectOption(int i7, Object obj) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.setOption(i7, obj);
        }
    }

    public void setOnDrawFrameListener(OnDrawFrameListener onDrawFrameListener) {
        this.mDrawFrameListener = onDrawFrameListener;
    }

    @Deprecated
    public void setOnErrorListener(OnErrorListener onErrorListener) {
        if (this.mErrorListeners == null) {
            this.mErrorListeners = new ArrayList<>();
        }
        if (this.mErrorListeners.contains(onErrorListener)) {
            return;
        }
        this.mErrorListeners.add(onErrorListener);
    }

    public void setOnErrorListenerExt(OnErrorListenerExt onErrorListenerExt) {
        if (this.mErrorListenerExts == null) {
            this.mErrorListenerExts = new ArrayList<>();
        }
        if (this.mErrorListenerExts.contains(onErrorListenerExt)) {
            return;
        }
        this.mErrorListenerExts.add(onErrorListenerExt);
    }

    public void setOnExtraSurfaceDrawListener(OnExtraSurfaceDrawListener onExtraSurfaceDrawListener) {
        this.mExtraSurfaceDrawFrameListener = onExtraSurfaceDrawListener;
    }

    public void setOnHeadposeChangedListener(OnHeadposeChangedListener onHeadposeChangedListener) {
        this.mHeadposeChangedListener = onHeadposeChangedListener;
    }

    public void setOnSetSurfaceListener(OnSetSurfaceListener onSetSurfaceListener) {
        this.mOnSetSurfaceListener = onSetSurfaceListener;
    }

    public void setSuperResolutionInitConfig(int i7, String str, String str2, String str3) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.setSuperResolutionConfig(i7, str, str2, str3, 0, 0, null);
        }
    }

    public void setSuperResolutionMode(int i7) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.setSuperResolutionMode(i7);
        }
    }

    public void setSurfaceDimensions(int i7, int i9) {
        this.mSurfaceWidth = i7;
        this.mSurfaceHeight = i9;
        TextureRenderLog.d(this.mTexType, TAG, a.e(i7, i9, "setSurfaceDimensions,W:", ",H:"));
    }

    public boolean supportProcessResolution(int i7, int i9) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture == null) {
            return false;
        }
        return videoSurfaceTexture.supportProcessResolution(i7, i9);
    }

    public void updatePicoTextureObjMap(HashMap<Integer, PicoTextureObj> map) {
        VideoSurfaceTexturePicoInterface videoSurfaceTexturePicoInterface = this.mSurfaceTexturePicoListener;
        if (videoSurfaceTexturePicoInterface != null) {
            videoSurfaceTexturePicoInterface.updatePicoTextureObj(map);
        }
    }

    public void updateRenderSurface(Surface surface) {
        VideoSurfaceTexture videoSurfaceTexture;
        OnSetSurfaceListener onSetSurfaceListener = this.mOnSetSurfaceListener;
        if ((onSetSurfaceListener == null || onSetSurfaceListener.onSetSurface(this, surface) <= 0) && (videoSurfaceTexture = this.mSurfaceTexture) != null) {
            videoSurfaceTexture.updateSurface(surface);
        }
    }

    public void updateTexDimension(int i7, int i9) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.updateTexDimension(i7, i9);
        }
    }

    public void updateVRQuaternion(float f5, float f10, float f11, float f12, int i7) {
        PicoQuaternion.updateVRQuaternion(f5, f10, f11, f12, i7);
    }

    public long getLongOption(int i7, int i9) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            return videoSurfaceTexture.getLongOption(i7, i9);
        }
        return -1L;
    }

    public String getStringOption(int i7, int i9) {
        if (i7 == 119) {
            return BuildConfig.VERSION_NAME;
        }
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        return videoSurfaceTexture != null ? videoSurfaceTexture.getStringOption(i7, i9) : "";
    }

    public Bitmap saveFrame(Bundle bundle, SaveFrameCallback saveFrameCallback) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture == null) {
            return null;
        }
        return videoSurfaceTexture.saveFrame(bundle, saveFrameCallback);
    }

    public void updateVRQuaternion(float f5, float f10, float f11, float f12) {
        PicoQuaternion.updateVRCameraForaward(f5, f10, f11, f12);
    }

    public int getIntOption(int i7, int i9) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            return videoSurfaceTexture.getIntOption(i7, i9);
        }
        return -1;
    }

    public void setSuperResolutionInitConfig(int i7, String str, String str2, String str3, int i9, int i10) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.setSuperResolutionConfig(i7, str, str2, str3, i9, i10, null);
        }
    }

    public void updateVRQuaternion(float f5, float f10, float f11, float f12, int i7, int[] iArr, int i9) {
        PicoQuaternion.updateVRQuaternion(f5, f10, f11, f12, i7);
        PicoQuaternion.updateVRSubIndex(iArr, i9);
    }

    public void setSuperResolutionInitConfig(int i7, String str, String str2, String str3, int i9, int i10, String str4) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.setSuperResolutionConfig(i7, str, str2, str3, i9, i10, str4);
        }
    }

    public float getFloatOption(int i7, int i9) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            return videoSurfaceTexture.getFloatOption(i7, i9);
        }
        return 0.0f;
    }

    @Override // com.ss.texturerender.VideoSurfaceTexture.TextureDrawCallback
    public void onTextureUpdate(int i7, float f5, float f10, float f11, float f12) {
        if (this.mDrawFrameListener == null) {
            return;
        }
        synchronized (this.mHandlerObject) {
            Message messageObtainMessage = this.mNotifyHandler.obtainMessage(4096);
            this.mMsgObjectBundle.putFloat(VideoSurfaceTexture.KEY_QUATERNION_X, f5);
            this.mMsgObjectBundle.putFloat(VideoSurfaceTexture.KEY_QUATERNION_Y, f10);
            this.mMsgObjectBundle.putFloat(VideoSurfaceTexture.KEY_QUATERNION_Z, f11);
            this.mMsgObjectBundle.putFloat(VideoSurfaceTexture.KEY_QUATERNION_W, f12);
            messageObtainMessage.arg1 = i7;
            messageObtainMessage.setData(this.mMsgObjectBundle);
            messageObtainMessage.sendToTarget();
        }
    }

    public VideoSurface(VideoSurfaceTexture videoSurfaceTexture, boolean z3) {
        super(videoSurfaceTexture);
        this.mSurfaceTexturePicoListener = null;
        this.mErrorListeners = null;
        this.mErrorListenerExts = null;
        this.mTexType = -1;
        this.mQuatX = 0.0f;
        this.mQuatY = 0.0f;
        this.mQuatZ = 0.0f;
        this.mQuatW = 1.0f;
        this.mRenderDevice = -1;
        this.mSurfaceWidth = 0;
        this.mSurfaceHeight = 0;
        init(videoSurfaceTexture, z3);
    }

    @Override // com.ss.texturerender.VideoSurfaceTexture.TextureDrawCallback
    public void onTextureUpdate(int i7, Surface surface, long j) {
        if (this.mDrawFrameListener == null) {
            return;
        }
        synchronized (this.mHandlerObject) {
            Message messageObtainMessage = this.mNotifyHandler.obtainMessage(4096);
            Bundle bundle = new Bundle();
            bundle.putLong(VideoSurfaceTexture.KEY_TIME, j);
            bundle.putParcelable(VideoSurfaceTexture.KEY_SURFACE, surface);
            messageObtainMessage.arg1 = i7;
            messageObtainMessage.setData(bundle);
            messageObtainMessage.sendToTarget();
        }
    }
}
