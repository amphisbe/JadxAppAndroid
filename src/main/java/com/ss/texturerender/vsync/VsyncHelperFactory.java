package com.ss.texturerender.vsync;

import android.content.Context;
import android.os.Bundle;
import android.view.Display;
import android.view.WindowManager;
import com.ss.texturerender.DeviceManager;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.texturerender.TextureRenderLog;

/* JADX INFO: loaded from: classes3.dex */
public final class VsyncHelperFactory {
    private static String TAG = "VsyncHelperFactory";

    public static IVsyncHelper createVsyncHelper(Context context, int i7, Bundle bundle) {
        if (DeviceManager.isVRDevice()) {
            return new VRVsyncHelper();
        }
        float f5 = bundle != null ? bundle.getFloat(TextureRenderKeys.KEY_IS_VSYNC_FPS) : 60.0f;
        Display defaultDisplay = null;
        if (context != null) {
            context = context.getApplicationContext();
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager != null) {
                defaultDisplay = windowManager.getDefaultDisplay();
            }
        }
        float refreshRate = defaultDisplay != null ? defaultDisplay.getRefreshRate() : 60.0f;
        TextureRenderLog.d(i7, TAG, "fpsWanted:" + f5 + ",defaultDisplayRefreshRate:" + refreshRate);
        return (f5 >= refreshRate || f5 <= 0.0f) ? new VsyncHelper(context, i7) : new LocalVsyncHelper(i7, f5);
    }
}
