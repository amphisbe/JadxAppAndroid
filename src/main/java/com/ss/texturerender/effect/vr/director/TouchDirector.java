package com.ss.texturerender.effect.vr.director;

import android.opengl.Matrix;
import android.os.Bundle;
import android.view.Display;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* JADX INFO: loaded from: classes3.dex */
public class TouchDirector extends GestureDetector.SimpleOnGestureListener implements IDirector {
    private DeviceOrientation mDeviceOriToScreenOri;
    private DeviceOrientation mDeviceOrientation;
    private Display mDisplay;
    private float mRadius;
    private float[] mRotationMatrix;
    private float mDiffX = 0.0f;
    private float mDiffY = 0.0f;
    private boolean mSensorEnabled = true;

    /* JADX INFO: renamed from: com.ss.texturerender.effect.vr.director.TouchDirector$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$ss$texturerender$effect$vr$director$TouchDirector$DeviceOrientation;

        static {
            int[] iArr = new int[DeviceOrientation.values().length];
            $SwitchMap$com$ss$texturerender$effect$vr$director$TouchDirector$DeviceOrientation = iArr;
            try {
                iArr[DeviceOrientation.PORTRAIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$ss$texturerender$effect$vr$director$TouchDirector$DeviceOrientation[DeviceOrientation.LANDSCAPE_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$ss$texturerender$effect$vr$director$TouchDirector$DeviceOrientation[DeviceOrientation.UPSIDE_DOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$ss$texturerender$effect$vr$director$TouchDirector$DeviceOrientation[DeviceOrientation.LANDSCAPE_LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public enum DeviceOrientation {
        PORTRAIT,
        LANDSCAPE_LEFT,
        UPSIDE_DOWN,
        LANDSCAPE_RIGHT
    }

    public TouchDirector(Display display) {
        DeviceOrientation deviceOrientation = DeviceOrientation.PORTRAIT;
        this.mDeviceOrientation = deviceOrientation;
        this.mDeviceOriToScreenOri = deviceOrientation;
        this.mDisplay = display;
    }

    public float getDiffX() {
        return this.mDiffX;
    }

    public float getDiffY() {
        return this.mDiffY;
    }

    @Override // com.ss.texturerender.effect.vr.director.IDirector
    public void getView(float[] fArr, int i7) {
        System.arraycopy(this.mRotationMatrix, 0, fArr, i7, fArr.length - i7);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f5, float f10) {
        float f11 = this.mRadius;
        float f12 = (float) ((((double) (f5 / f11)) / 3.141592653589793d) * 180.0d);
        float f13 = (float) ((((double) (f10 / f11)) / 3.141592653589793d) * 180.0d);
        if (!this.mSensorEnabled) {
            this.mDiffX += f13;
            this.mDiffY += f12;
            return true;
        }
        int i7 = AnonymousClass1.$SwitchMap$com$ss$texturerender$effect$vr$director$TouchDirector$DeviceOrientation[this.mDeviceOriToScreenOri.ordinal()];
        if (i7 == 1) {
            this.mDiffX += f13;
            this.mDiffY += f12;
        } else if (i7 == 2) {
            this.mDiffX += f12;
            this.mDiffY -= f13;
        } else if (i7 == 3) {
            this.mDiffX -= f13;
            this.mDiffY -= f12;
        } else if (i7 == 4) {
            this.mDiffX -= f12;
            this.mDiffY += f13;
        }
        return true;
    }

    @Override // com.ss.texturerender.effect.vr.director.IDirector
    public void reset() {
        this.mDiffX = 0.0f;
        this.mDiffY = 0.0f;
    }

    @Override // com.ss.texturerender.effect.vr.director.IDirector
    public void setParam(Bundle bundle) {
    }

    public void setRadius(float f5) {
        this.mRadius = f5;
    }

    @Override // com.ss.texturerender.effect.vr.director.IDirector
    public void start() {
        float[] fArr = new float[16];
        this.mRotationMatrix = fArr;
        Matrix.setIdentityM(fArr, 0);
    }

    @Override // com.ss.texturerender.effect.vr.director.IDirector
    public void stop() {
    }

    public void updateDeviceOrientation(int i7, boolean z3) {
        this.mSensorEnabled = z3;
        if ((i7 >= 315 && i7 < 360) || (i7 >= 0 && i7 < 45)) {
            this.mDeviceOrientation = DeviceOrientation.PORTRAIT;
        } else if (i7 >= 45 && i7 < 135) {
            this.mDeviceOrientation = DeviceOrientation.LANDSCAPE_RIGHT;
        } else if (i7 >= 135 && i7 < 225) {
            this.mDeviceOrientation = DeviceOrientation.UPSIDE_DOWN;
        } else if (i7 >= 225 && i7 < 315) {
            this.mDeviceOrientation = DeviceOrientation.LANDSCAPE_LEFT;
        }
        if (this.mDisplay != null) {
            int iOrdinal = this.mDeviceOrientation.ordinal() - this.mDisplay.getRotation();
            if (iOrdinal < 0) {
                iOrdinal += DeviceOrientation.values().length;
            }
            this.mDeviceOriToScreenOri = DeviceOrientation.values()[iOrdinal];
        }
    }
}
