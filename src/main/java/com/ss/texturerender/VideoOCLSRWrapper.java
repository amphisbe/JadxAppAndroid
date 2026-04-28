package com.ss.texturerender;

import android.os.Bundle;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public class VideoOCLSRWrapper extends VideoOCLSRBaseWrapper {
    private static final int HEIGHT_DEFAULT = 720;
    private static final String LOG_TAG = "VideoOCLSRWrapper";
    private static final String VIDEO_OCLSR_CLASS_NAME = "com.ss.lens.algorithm.VideoOCLSR";
    private static final int WIDTH_DEFAULT = 1440;
    private int mTexType;
    private Object mSRObject = null;
    private Method mInitMethod = null;
    private Method mInitMethodMax = null;
    private Method mInitMethodMaxMalisync = null;
    private Method mInitWithLicenseMethod = null;
    private Method mProcessOesMethod = null;
    private Method mProcessMethod = null;
    private Method mGetOutputMethod = null;
    private Method mReleaseMethod = null;

    public VideoOCLSRWrapper(int i7) {
        this.mTexType = i7;
        TextureRenderLog.i(i7, LOG_TAG, "new VideoOCLSRWrapper");
        _initObjAndMethod();
    }

    private void _initObjAndMethod() {
        Class<?> clzUsingPluginLoader;
        try {
            clzUsingPluginLoader = TextureRenderHelper.getClzUsingPluginLoader(1, VIDEO_OCLSR_CLASS_NAME);
            if (clzUsingPluginLoader != null) {
                try {
                    Class cls = Integer.TYPE;
                    Class cls2 = Boolean.TYPE;
                    this.mInitMethod = clzUsingPluginLoader.getDeclaredMethod("InitVideoOclSr", String.class, cls, cls2);
                    this.mInitMethodMax = clzUsingPluginLoader.getDeclaredMethod("InitVideoOclSr", String.class, cls, cls2, cls, cls);
                    this.mProcessOesMethod = clzUsingPluginLoader.getDeclaredMethod("VideoOclSrOesProcess", cls, cls, cls, float[].class, cls2);
                    this.mProcessMethod = clzUsingPluginLoader.getDeclaredMethod("VideoOclSrProcess", cls, cls, cls, cls2);
                    this.mGetOutputMethod = clzUsingPluginLoader.getDeclaredMethod("GetVideoOclSrOutput", null);
                    this.mReleaseMethod = clzUsingPluginLoader.getDeclaredMethod("ReleaseVideoOclSr", null);
                    this.mSRObject = clzUsingPluginLoader.newInstance();
                } catch (Exception e2) {
                    e = e2;
                    TextureRenderLog.e(this.mTexType, LOG_TAG, "VideoOCLSR get fail:" + e.toString());
                    this.mSRObject = null;
                    this.mInitMethod = null;
                    this.mInitMethodMax = null;
                    this.mProcessOesMethod = null;
                    this.mProcessMethod = null;
                    this.mGetOutputMethod = null;
                    this.mReleaseMethod = null;
                }
            }
        } catch (Exception e10) {
            e = e10;
            clzUsingPluginLoader = null;
        }
        if (clzUsingPluginLoader != null) {
            try {
                Class cls3 = Integer.TYPE;
                Class cls4 = Boolean.TYPE;
                this.mInitMethodMaxMalisync = clzUsingPluginLoader.getDeclaredMethod("InitVideoOclSr", String.class, cls3, cls4, cls4, cls3, cls3);
            } catch (Exception e11) {
                TextureRenderLog.e(this.mTexType, LOG_TAG, "getmethod error:" + e11.toString() + ",old lens version maybe");
            }
        }
        if (clzUsingPluginLoader != null) {
            try {
                Class cls5 = Integer.TYPE;
                Class cls6 = Boolean.TYPE;
                this.mInitWithLicenseMethod = clzUsingPluginLoader.getDeclaredMethod("InitVideoOclSrWithLicense", String.class, cls5, cls6, cls6, String.class, cls5, cls5);
            } catch (Exception e12) {
                TextureRenderLog.e(this.mTexType, LOG_TAG, "getmethod error:" + e12.toString() + ", maybe no license");
            }
        }
    }

    private Object _invokeMethod(Method method, Object obj, Object... objArr) {
        if (method == null || obj == null) {
            return null;
        }
        try {
            return method.invoke(obj, objArr);
        } catch (Exception e2) {
            TextureRenderLog.e(this.mTexType, LOG_TAG, e2.toString());
            return null;
        }
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public int GetVideoOclSrOutput() {
        if (this.mSRObject == null || this.mGetOutputMethod == null) {
            _initObjAndMethod();
        }
        Object obj_invokeMethod = _invokeMethod(this.mGetOutputMethod, this.mSRObject, new Object[0]);
        if (obj_invokeMethod == null) {
            return -1;
        }
        return ((Integer) obj_invokeMethod).intValue();
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public boolean InitVideoAsyncOclSr(String str, int i7, boolean z3, boolean z7, int i9, int i10, String str2, int i11, int i12, int i13, String str3, String str4, Bundle bundle) {
        return InitVideoOclSr(str, i7, z3, i9, i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0065  */
    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean InitVideoOclSr(java.lang.String r12, int r13, boolean r14, java.lang.String r15, int r16, int r17, int r18, java.lang.String r19, java.lang.String r20) {
        /*
            r11 = this;
            r0 = r11
            java.lang.Object r1 = r0.mSRObject
            if (r1 == 0) goto L9
            java.lang.reflect.Method r1 = r0.mInitWithLicenseMethod
            if (r1 != 0) goto Lc
        L9:
            r11._initObjAndMethod()
        Lc:
            java.lang.Object r1 = r0.mSRObject
            if (r1 == 0) goto L65
            java.lang.reflect.Method r2 = r0.mInitWithLicenseMethod
            if (r2 == 0) goto L4f
            int r1 = r0.mTexType
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "mInitWithLicenseMethod "
            r2.<init>(r3)
            r3 = r15
            r2.append(r15)
            java.lang.String r2 = r2.toString()
            java.lang.String r4 = "VideoOCLSRWrapper"
            com.ss.texturerender.TextureRenderLog.i(r1, r4, r2)
            java.lang.reflect.Method r1 = r0.mInitWithLicenseMethod
            java.lang.Object r2 = r0.mSRObject
            java.lang.Integer r5 = java.lang.Integer.valueOf(r13)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r14)
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            r4 = 720(0x2d0, float:1.009E-42)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r4)
            r4 = 1440(0x5a0, float:2.018E-42)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r4)
            r4 = r12
            r8 = r15
            java.lang.Object[] r3 = new java.lang.Object[]{r4, r5, r6, r7, r8, r9, r10}
            java.lang.Object r1 = r11._invokeMethod(r1, r2, r3)
            goto L66
        L4f:
            java.lang.reflect.Method r2 = r0.mInitMethod
            if (r2 == 0) goto L65
            java.lang.Integer r3 = java.lang.Integer.valueOf(r13)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r14)
            r5 = r12
            java.lang.Object[] r3 = new java.lang.Object[]{r12, r3, r4}
            java.lang.Object r1 = r11._invokeMethod(r2, r1, r3)
            goto L66
        L65:
            r1 = 0
        L66:
            if (r1 == 0) goto L72
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L72
            r1 = 1
            goto L73
        L72:
            r1 = 0
        L73:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.VideoOCLSRWrapper.InitVideoOclSr(java.lang.String, int, boolean, java.lang.String, int, int, int, java.lang.String, java.lang.String):boolean");
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public void ReleaseVideoOclSr() {
        Method method;
        Object obj = this.mSRObject;
        if (obj != null && (method = this.mReleaseMethod) != null) {
            _invokeMethod(method, obj, new Object[0]);
            TextureRenderLog.i(this.mTexType, LOG_TAG, "ReleaseVideoOclSr");
        }
        this.mSRObject = null;
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public int VideoOclSrOesProcess(int i7, int i9, int i10, float[] fArr, boolean z3, int i11, int i12, int i13, int i14, int i15, long j, int i16, int i17, Bundle bundle) {
        if (this.mSRObject == null || this.mProcessOesMethod == null) {
            _initObjAndMethod();
        }
        Object obj_invokeMethod = _invokeMethod(this.mProcessOesMethod, this.mSRObject, Integer.valueOf(i7), Integer.valueOf(i9), Integer.valueOf(i10), fArr, Boolean.valueOf(z3));
        if (obj_invokeMethod != null) {
            TextureRenderLog.d(this.mTexType, LOG_TAG, "lensTextureProcess sucess");
        }
        if (obj_invokeMethod == null) {
            return -1;
        }
        return ((Integer) obj_invokeMethod).intValue();
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public int VideoOclSrProcess(int i7, int i9, int i10, boolean z3, int i11, int i12, int i13, int i14, int i15, long j, int i16, int i17, Bundle bundle) {
        if (this.mSRObject == null || this.mProcessMethod == null) {
            _initObjAndMethod();
        }
        Object obj_invokeMethod = _invokeMethod(this.mProcessMethod, this.mSRObject, Integer.valueOf(i7), Integer.valueOf(i9), Integer.valueOf(i10), Boolean.valueOf(z3));
        if (obj_invokeMethod != null) {
            TextureRenderLog.d(this.mTexType, LOG_TAG, "lensTextureProcess sucess");
        }
        if (obj_invokeMethod == null) {
            return -1;
        }
        return ((Integer) obj_invokeMethod).intValue();
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public boolean glSrInit(String str, int i7, boolean z3, int i9, int i10) {
        return InitVideoOclSr(str, i7, z3, i10, i9);
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public boolean InitVideoOclSr(String str, int i7, boolean z3, int i9, int i10) {
        if (this.mSRObject == null || this.mInitMethodMax == null) {
            _initObjAndMethod();
        }
        Object obj_invokeMethod = _invokeMethod(this.mInitMethodMax, this.mSRObject, str, Integer.valueOf(i7), Boolean.valueOf(z3), Integer.valueOf(i9), Integer.valueOf(i10));
        return obj_invokeMethod != null && ((Boolean) obj_invokeMethod).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00be  */
    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean InitVideoOclSr(java.lang.String r11, int r12, boolean r13, boolean r14, int r15, int r16, java.lang.String r17, int r18, int r19, int r20, java.lang.String r21, java.lang.String r22) {
        /*
            Method dump skipped, instruction units count: 205
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.VideoOCLSRWrapper.InitVideoOclSr(java.lang.String, int, boolean, boolean, int, int, java.lang.String, int, int, int, java.lang.String, java.lang.String):boolean");
    }
}
