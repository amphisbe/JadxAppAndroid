package com.bytedance.sdk.openadsdk.core.par.JXf;

import android.content.Context;
import android.graphics.Point;
import android.view.Display;
import android.view.WindowManager;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    public static final Set<String> ZAy = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.core.par.JXf.ZAy.1
        {
            add("image/jpeg");
            add("image/png");
            add("image/bmp");
            add("image/gif");
            add("image/jpg");
        }
    };
    public static Set<String> ed = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.core.par.JXf.ZAy.2
        {
            add("application/x-javascript");
        }
    };

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.par.JXf.ZAy$ZAy, reason: collision with other inner class name */
    public enum EnumC0133ZAy {
        NONE,
        IMAGE,
        JAVASCRIPT
    }

    public enum ed {
        HTML_RESOURCE,
        STATIC_RESOURCE,
        IFRAME_RESOURCE
    }

    public static Point ZAy(Context context, int i7, int i9, ed edVar) {
        if (context == null) {
            context = uLe.ZAy();
        }
        Point point = new Point(i7, i9);
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        int width = defaultDisplay.getWidth();
        int height = defaultDisplay.getHeight();
        int iEd = DZJ.ed(context, i7);
        int iEd2 = DZJ.ed(context, i9);
        if (iEd <= width && iEd2 <= height) {
            return point;
        }
        Point point2 = new Point();
        if (ed.HTML_RESOURCE == edVar) {
            point2.x = Math.min(width, iEd);
            point2.y = Math.min(height, iEd2);
        } else {
            float f5 = iEd;
            float f10 = f5 / width;
            float f11 = iEd2;
            float f12 = f11 / height;
            if (f10 >= f12) {
                point2.x = width;
                point2.y = (int) (f11 / f10);
            } else {
                point2.x = (int) (f5 / f12);
                point2.y = height;
            }
        }
        int i10 = point2.x;
        if (i10 < 0 || point2.y < 0) {
            return point;
        }
        point2.x = DZJ.JXf(context, i10);
        point2.y = DZJ.JXf(context, point2.y);
        return point2;
    }
}
