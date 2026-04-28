package com.ss.texturerender;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.bmf_mods_lite_api.SuperResolutionLiteApi;
import com.bytedance.bmf_mods_lite_api.bean.MultiScaleParams;
import com.bytedance.bmf_mods_lite_api.bean.OesParams;
import com.bytedance.bmf_mods_lite_api.bean.RoiParams;
import com.bytedance.bmf_mods_lite_api.bean.SRConfig;
import com.bytedance.bmf_mods_lite_api.bean.SharpLevelParams;
import com.bytedance.bmf_mods_lite_api.callback.SRInitCallback;
import com.mbridge.msdk.video.bt.component.e;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public class VideoOCLSRBmfWrapperDirectInvoke extends VideoOCLSRBaseWrapper {
    public static final int ASYC_INIT_DOWNLOADING = 200010;
    private static final int ASYNC_INIT_STATUS_INITING = 1;
    private static final int ASYNC_INIT_STATUS_INIT_FAIL = 3;
    private static final int ASYNC_INIT_STATUS_INIT_SUCCESS = 2;
    private static final int ASYNC_INIT_STATUS_UNKONW = 0;
    private static final int HEIGHT_DEFAULT = 4096;
    private static final String LOG_TAG = "VideoOCLSRBmfWrapperDirectInovke";
    private static final String VIDEO_OCLSR_COMPONENT_CLASS_NAME = "com.bytedance.bmf_mods_lite.VideoSuperResolution";
    private static final int WIDTH_DEFAULT = 4096;
    private int algType;
    private int mTexType;
    private SuperResolutionLiteApi mSRObject = null;
    private int bmflogCount = 0;
    private int oTextureId = -1;
    private volatile int mAsyncInitStatus = 0;
    private volatile int mSupportSharpness = SRConfig.SHARP_LEVEL_DEFAULT;
    private MySRInitCallback mMySRInitCallback = null;

    public static class MySRInitCallback implements SRInitCallback {
        private final WeakReference<VideoOCLSRBmfWrapperDirectInvoke> mRef;

        public MySRInitCallback(VideoOCLSRBmfWrapperDirectInvoke videoOCLSRBmfWrapperDirectInvoke) {
            this.mRef = new WeakReference<>(videoOCLSRBmfWrapperDirectInvoke);
        }

        public void onInitResult(int i7, int i9) {
            VideoOCLSRBmfWrapperDirectInvoke videoOCLSRBmfWrapperDirectInvoke = this.mRef.get();
            if (videoOCLSRBmfWrapperDirectInvoke == null) {
                TextureRenderLog.i(-1, VideoOCLSRBmfWrapperDirectInvoke.LOG_TAG, "bmf on initResult fail vst is null");
            } else {
                videoOCLSRBmfWrapperDirectInvoke.onSRAsyncInitResult(i7, i9);
            }
        }
    }

    public VideoOCLSRBmfWrapperDirectInvoke(int i7) {
        this.mTexType = -1;
        this.mTexType = i7;
        TextureRenderLog.d(i7, LOG_TAG, "new VideoOCLSRBmfWrapperDirectInvoke");
        _initObjAndMethod();
    }

    private void _initObjAndMethod() {
        try {
            Class<?> clzUsingPluginLoader = TextureRenderHelper.getClzUsingPluginLoader(1, VIDEO_OCLSR_COMPONENT_CLASS_NAME);
            if (clzUsingPluginLoader != null) {
                this.mSRObject = (SuperResolutionLiteApi) clzUsingPluginLoader.getConstructor(Context.class).newInstance(TextureRenderManager.getManager().getContext());
            }
        } catch (Exception e2) {
            TextureRenderLog.e(this.mTexType, LOG_TAG, "VideoOCLSR get fail:" + e2.toString());
            this.mSRObject = null;
        }
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public int GetVideoOclSrOutput() {
        return this.oTextureId;
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public boolean InitVideoAsyncOclSr(String str, int i7, boolean z3, boolean z7, int i9, int i10, String str2, int i11, int i12, int i13, String str3, String str4, Bundle bundle) {
        SRConfig sRConfigBuild;
        Integer numValueOf;
        if (this.mAsyncInitStatus == 1 || this.mAsyncInitStatus == 2) {
            return false;
        }
        if (this.mSRObject == null) {
            _initObjAndMethod();
        }
        this.algType = i7;
        Integer num = null;
        if (this.mSRObject != null) {
            if (this.mMySRInitCallback == null) {
                this.mMySRInitCallback = new MySRInitCallback(this);
            }
            if (bundle != null) {
                sRConfigBuild = new SRConfig.Builder().setHostAndAccessKey(bundle.getString(TextureRenderKeys.KEY_IS_DOWNLOAD_MODEL_INIT_CONFIG_HOST, ""), bundle.getString(TextureRenderKeys.KEY_IS_DOWNLOAD_MODEL_INIT_CONFIG_ACCESSKEY, "")).setDeviceId(bundle.getString(TextureRenderKeys.KEY_IS_DOWNLOAD_MODEL_INIT_CONFIG_DEVIECEID, "")).setAppId(bundle.getString(TextureRenderKeys.KEY_IS_DOWNLOAD_MODEL_INIT_CONFIG_APP_ID, "")).setAppVersion(bundle.getString(TextureRenderKeys.KEY_IS_DOWNLOAD_MODEL_INIT_CONFIG_APP_VERSION, "")).setSharpLevels(bundle.getInt(TextureRenderKeys.KEY_IS_BMF_INIT_CONFIG_SHARP_LEVELS), bundle.getBoolean(TextureRenderKeys.KEY_IS_BMF_INIT_CONFIG_ALLOW_FALLBACK)).setModelSource(bundle.getInt(TextureRenderKeys.KEY_IS_BMF_INIT_CONFIG_MODEL_SOURCE, 0)).build();
            } else {
                sRConfigBuild = null;
            }
            if (str2 == null || str2.length() <= 0) {
                numValueOf = Integer.valueOf(this.mSRObject.Init(i7, i11, i12, i13, str3, "", str4, i10, i9, sRConfigBuild, this.mMySRInitCallback));
            } else {
                TextureRenderLog.i(this.mTexType, LOG_TAG, "mInitWithLicenseMethod ".concat(str2));
                numValueOf = Integer.valueOf(this.mSRObject.Init(i7, i11, i12, i13, str3, str2, str4, i10, i9));
            }
            num = numValueOf;
            if (num.intValue() == 200010) {
                this.mAsyncInitStatus = 1;
            } else if (num.intValue() == 0) {
                this.mSupportSharpness = SRConfig.SHARP_LEVEL_DEFAULT | SRConfig.SHARP_LEVEL_WEAK | SRConfig.SHARP_LEVEL_MEDIUM | SRConfig.SHARP_LEVEL_STRONG;
                this.mAsyncInitStatus = 2;
            }
        }
        if (num == null || num.intValue() < 0) {
            this.mAsyncInitStatus = 3;
        }
        return num != null && num.intValue() == 0;
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public boolean InitVideoOclSr(String str, int i7, boolean z3, String str2, int i9, int i10, int i11, String str3, String str4) {
        return InitVideoOclSr(str, i7, z3, false, 4096, 4096, str2, i9, i10, i11, str3, str4);
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public void ReleaseVideoOclSr() {
        SuperResolutionLiteApi superResolutionLiteApi = this.mSRObject;
        if (superResolutionLiteApi != null) {
            superResolutionLiteApi.Free();
        }
        this.mAsyncInitStatus = 0;
        this.mSRObject = null;
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public int VideoOclSrOesProcess(int i7, int i9, int i10, float[] fArr, boolean z3, int i11, int i12, int i13, int i14, int i15, long j, int i16, int i17, Bundle bundle) {
        SharpLevelParams sharpLevelParams;
        Integer numValueOf;
        if (this.mAsyncInitStatus != 2) {
            return -1;
        }
        if (this.mSRObject == null) {
            _initObjAndMethod();
        }
        RoiParams roiParams = new RoiParams(i11, i12, i13, i14, i15, j);
        if (bundle == null || !bundle.containsKey(TextureRenderKeys.KEY_IS_BMF_SHARP_LEVEL)) {
            sharpLevelParams = null;
        } else {
            int i18 = bundle.getInt(TextureRenderKeys.KEY_IS_BMF_SHARP_LEVEL);
            if (i18 != -1 && (this.mSupportSharpness & i18) == 0) {
                i18 = SRConfig.SHARP_LEVEL_DEFAULT;
            }
            sharpLevelParams = new SharpLevelParams(i18);
        }
        if (this.algType < 7) {
            numValueOf = Integer.valueOf(this.mSRObject.ProcessOesTexture(i7, i9, i10, fArr, roiParams, (MultiScaleParams) null, sharpLevelParams, (OesParams) null));
        } else {
            numValueOf = Integer.valueOf(this.mSRObject.ProcessOesTexture(i7, i9, i10, fArr, roiParams, new MultiScaleParams(i17), sharpLevelParams, (OesParams) null));
        }
        int iIntValue = numValueOf.intValue();
        this.oTextureId = iIntValue;
        int i19 = this.bmflogCount;
        if (i19 < 100 || iIntValue <= 0) {
            this.bmflogCount = i19 + 1;
        } else {
            TextureRenderLog.d(this.mTexType, LOG_TAG, "bmfTextureProcess oes sucess, scale type: " + i17);
            this.bmflogCount = 0;
        }
        return numValueOf.intValue();
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public int VideoOclSrProcess(int i7, int i9, int i10, boolean z3, int i11, int i12, int i13, int i14, int i15, long j, int i16, int i17, Bundle bundle) {
        SharpLevelParams sharpLevelParams;
        Integer numValueOf;
        if (this.mAsyncInitStatus != 2) {
            return -1;
        }
        if (this.mSRObject == null) {
            _initObjAndMethod();
        }
        RoiParams roiParams = new RoiParams(i11, i12, i13, i14, i15, j);
        if (bundle == null || !bundle.containsKey(TextureRenderKeys.KEY_IS_BMF_SHARP_LEVEL)) {
            sharpLevelParams = null;
        } else {
            int i18 = bundle.getInt(TextureRenderKeys.KEY_IS_BMF_SHARP_LEVEL);
            if (i18 != -1 && (this.mSupportSharpness & i18) == 0) {
                i18 = SRConfig.SHARP_LEVEL_DEFAULT;
            }
            sharpLevelParams = new SharpLevelParams(i18);
        }
        if (this.algType < 7) {
            numValueOf = Integer.valueOf(this.mSRObject.ProcessTexture(i7, i9, i10, roiParams, (MultiScaleParams) null, sharpLevelParams));
        } else {
            numValueOf = Integer.valueOf(this.mSRObject.ProcessTexture(i7, i9, i10, roiParams, new MultiScaleParams(i17), sharpLevelParams));
        }
        int iIntValue = numValueOf.intValue();
        this.oTextureId = iIntValue;
        int i19 = this.bmflogCount;
        if (i19 < 100 || iIntValue <= 0) {
            this.bmflogCount = i19 + 1;
        } else {
            TextureRenderLog.d(this.mTexType, LOG_TAG, "bmfTextureProcess sucess, scale type: " + i17);
            this.bmflogCount = 0;
        }
        return numValueOf.intValue();
    }

    public void onSRAsyncInitResult(int i7, int i9) {
        this.mSupportSharpness = i9;
        if (i7 != 0) {
            this.mAsyncInitStatus = 3;
            e.o(i7, this.mTexType, "bmf asyncinit fail:", LOG_TAG);
        } else {
            e.o(i9, this.mTexType, "bmf asyncinit success:", LOG_TAG);
            this.mAsyncInitStatus = 2;
        }
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public boolean InitVideoOclSr(String str, int i7, boolean z3, int i9, int i10) {
        return InitVideoOclSr(str, i7, z3, false, i9, i10, "", 0, 0, 0, "", "");
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public boolean InitVideoOclSr(String str, int i7, boolean z3, boolean z7, int i9, int i10, String str2, int i11, int i12, int i13, String str3, String str4) {
        Integer numValueOf;
        if (this.mSRObject == null) {
            _initObjAndMethod();
        }
        this.algType = i7;
        if (this.mSRObject == null) {
            numValueOf = null;
        } else if (str2 != null && str2.length() > 0) {
            TextureRenderLog.i(this.mTexType, LOG_TAG, "mInitWithLicenseMethod ".concat(str2));
            numValueOf = Integer.valueOf(this.mSRObject.Init(i7, i11, i12, i13, str3, str2, str4, i10, i9));
        } else {
            numValueOf = Integer.valueOf(this.mSRObject.Init(i7, i11, i12, i13, str3, "", str4, i10, i9));
        }
        this.mAsyncInitStatus = 2;
        return numValueOf != null && numValueOf.intValue() == 0;
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public int VideoOclSrOesProcess(int i7, int i9, int i10, float[] fArr, float[] fArr2, float[] fArr3, boolean z3, Bundle bundle) {
        if (this.mAsyncInitStatus != 2) {
            return -1;
        }
        if (this.mSRObject == null) {
            _initObjAndMethod();
        }
        OesParams oesParams = new OesParams(fArr2, fArr3, z3);
        SharpLevelParams sharpLevelParams = (bundle == null || !bundle.containsKey(TextureRenderKeys.KEY_IS_BMF_SHARP_LEVEL)) ? null : new SharpLevelParams(bundle.getInt(TextureRenderKeys.KEY_IS_BMF_SHARP_LEVEL));
        int i11 = this.algType;
        Integer numValueOf = (i11 == 12 || i11 == 14) ? Integer.valueOf(this.mSRObject.ProcessOesTexture(i7, i9, i10, fArr, (RoiParams) null, (MultiScaleParams) null, sharpLevelParams, oesParams)) : null;
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            this.oTextureId = iIntValue;
            int i12 = this.bmflogCount;
            if (i12 >= 100 && iIntValue > 0) {
                TextureRenderLog.d(this.mTexType, LOG_TAG, "bmfTextureProcess oes yuv sucess");
                this.bmflogCount = 0;
            } else {
                this.bmflogCount = i12 + 1;
            }
        }
        if (numValueOf == null) {
            return -1;
        }
        return numValueOf.intValue();
    }
}
