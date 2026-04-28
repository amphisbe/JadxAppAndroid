package com.ss.ttvideoengine.model;

import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class MediaBitrateFitterInfo {
    public static final String KEY_FITTER_DURATION = "duration";
    public static final String KEY_FITTER_FUNC_PARAMS = "func_params";
    public static final String KEY_FITTER_FUNC_TYPE = "func_method";
    public static final String KEY_FITTER_HEADER_SIZE = "header_size";
    private static final String TAG = "FitterInfo";
    private int mDuration;
    private float[] mFunctionParams = null;
    private int mFunctionType = 0;
    private int mHeaderSize;

    private int calculateSize(float f5) {
        float[] functionParams = getFunctionParams();
        getHeaderSize();
        if (functionParams.length > 50) {
            TTVideoEngineLog.e(TAG, "bitrateFitterParams num: " + functionParams.length);
            return 0;
        }
        double d9 = 0.0d;
        for (int i7 = 0; i7 < functionParams.length; i7++) {
            double d10 = 1.0d;
            for (int i9 = 0; i9 < (functionParams.length - i7) - 1; i9++) {
                d10 *= (double) f5;
            }
            d9 += d10 * ((double) functionParams[i7]);
        }
        return (int) (((d9 * ((double) f5)) * 1024.0d) / 8.0d);
    }

    private int calculateSizeByFun2(float f5) {
        float[] functionParams = getFunctionParams();
        if (functionParams.length != 3) {
            return 0;
        }
        double d9 = f5;
        return (int) (((((functionParams[0] / Math.pow(d9, functionParams[2])) + ((double) functionParams[1])) * d9) * 1024.0d) / 8.0d);
    }

    public int calculateSizeBySecond(float f5) {
        if (this.mFunctionParams == null) {
            TTVideoEngineLog.e(TAG, "fitter params empty");
            return 0;
        }
        if (f5 > getDuration() || f5 <= 0.0f) {
            TTVideoEngineLog.e(TAG, String.format("preload second:%f, fitter duration:%d", Float.valueOf(f5), Integer.valueOf(getDuration())));
            return 0;
        }
        int i7 = this.mFunctionType;
        if (i7 != 0 && i7 == 1) {
            return calculateSizeByFun2(f5);
        }
        return calculateSize(f5);
    }

    public void extractFields(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.has(KEY_FITTER_FUNC_PARAMS)) {
                JSONArray jSONArray = jSONObject.getJSONArray(KEY_FITTER_FUNC_PARAMS);
                if (jSONArray.length() <= 0) {
                    return;
                }
                this.mFunctionParams = new float[jSONArray.length()];
                for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                    this.mFunctionParams[i7] = (float) jSONArray.optDouble(i7);
                }
            }
            this.mHeaderSize = jSONObject.optInt(KEY_FITTER_HEADER_SIZE);
            this.mDuration = jSONObject.optInt("duration");
            this.mFunctionType = jSONObject.optInt(KEY_FITTER_FUNC_TYPE);
        } catch (Exception e2) {
            TTVideoEngineLog.d(e2);
        }
    }

    public int getDuration() {
        return this.mDuration;
    }

    public float[] getFunctionParams() {
        return this.mFunctionParams;
    }

    public int getFunctionType() {
        return this.mFunctionType;
    }

    public int getHeaderSize() {
        return this.mHeaderSize;
    }
}
