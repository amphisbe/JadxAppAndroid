package com.unity3d.services.core.misc;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.unity3d.services.core.log.DeviceLog;

/* JADX INFO: loaded from: classes4.dex */
public class ViewUtilities {
    public static float dpFromPx(Context context, float f5) {
        return f5 / context.getResources().getDisplayMetrics().density;
    }

    public static float pxFromDp(Context context, float f5) {
        return f5 * context.getResources().getDisplayMetrics().density;
    }

    public static void removeViewFromParent(View view) {
        if (view == null || view.getParent() == null) {
            return;
        }
        try {
            ((ViewGroup) view.getParent()).removeView(view);
        } catch (Exception e2) {
            DeviceLog.exception("Error while removing view from it's parent", e2);
        }
    }

    public static void setBackground(View view, Drawable drawable) {
        try {
            View.class.getMethod("setBackground", Drawable.class).invoke(view, drawable);
        } catch (Exception e2) {
            DeviceLog.exception("Couldn't run".concat("setBackground"), e2);
        }
    }
}
