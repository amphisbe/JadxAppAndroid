package com.ss.texturerender.effect.vr.director.picodirector;

import com.ss.texturerender.math.Quaternion;
import com.ss.texturerender.math.Vector3d;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class PicoQuaternion {
    private static Vector3d mCameraForward;
    private static float mFieldView;
    private static ArrayList<Integer> mSubIndexArray = new ArrayList<>();
    private static Quaternion mVRQuaternion;

    public static Vector3d getCameraForward() {
        return mCameraForward;
    }

    public static float getFieldView() {
        return mFieldView;
    }

    public static ArrayList<Integer> getSubIndexArray() {
        return mSubIndexArray;
    }

    public static Quaternion getVRQuaternion() {
        return mVRQuaternion;
    }

    public static void updateVRCameraForaward(float f5, float f10, float f11, float f12) {
        mCameraForward = new Vector3d(f5, f10, f11);
        mFieldView = f12;
    }

    public static void updateVRQuaternion(float f5, float f10, float f11, float f12, int i7) {
        mVRQuaternion = new Quaternion(f5, f10, i7 == 1 ? f11 : -f11, f12);
    }

    public static void updateVRSubIndex(int[] iArr, int i7) {
        mSubIndexArray.clear();
        for (int i9 = 0; i9 < i7; i9++) {
            mSubIndexArray.add(Integer.valueOf(iArr[i9]));
        }
    }
}
