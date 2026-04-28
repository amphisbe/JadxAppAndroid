package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class pc {

    public static class ZAy implements View.OnLayoutChangeListener {
        private int JXf;
        private final Drawable ZAy;
        private int ed;

        public ZAy(Drawable drawable) {
            this.ZAy = drawable;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i7, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
            int i16 = i10 - i7;
            int i17 = i11 - i9;
            if (i16 == this.ed && i17 == this.JXf) {
                return;
            }
            this.ed = i16;
            this.JXf = i17;
            this.ZAy.setBounds(0, 0, i16, i17);
        }
    }

    public static void ZAy(ViewGroup viewGroup, com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        if (viewGroup == null || hjq == null || TextUtils.isEmpty(hjq.ycf())) {
            return;
        }
        try {
            int i7 = NJ.QTp;
            if (viewGroup.getTag(i7) != null) {
                return;
            }
            viewGroup.setTag(i7, Integer.valueOf(i7));
            Drawable drawableZAy = ZAy(viewGroup.getResources(), hjq);
            if (drawableZAy == null) {
                return;
            }
            viewGroup.setForeground(drawableZAy);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.JXf("add overlay fail", th.getMessage());
        }
    }

    public static void ZAy(Activity activity, com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        if (activity == null || hjq == null || TextUtils.isEmpty(hjq.ycf())) {
            return;
        }
        try {
            View decorView = activity.getWindow().getDecorView();
            int i7 = NJ.QTp;
            if (decorView.getTag(i7) != null) {
                return;
            }
            activity.getWindow().getDecorView().setTag(i7, Integer.valueOf(i7));
            Drawable drawableZAy = ZAy(activity.getResources(), hjq);
            if (drawableZAy == null) {
                return;
            }
            activity.getWindow().getDecorView().setForeground(drawableZAy);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.JXf("add overlay fail", th.getMessage());
        }
    }

    @Nullable
    private static Drawable ZAy(Resources resources, com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        try {
            String strYcf = hjq.ycf();
            if (TextUtils.isEmpty(strYcf)) {
                return null;
            }
            byte[] bArrDecode = Base64.decode(strYcf, 0);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length));
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            bitmapDrawable.setTileModeXY(tileMode, tileMode);
            bitmapDrawable.setTargetDensity(resources.getDisplayMetrics());
            return bitmapDrawable;
        } catch (Throwable unused) {
            return null;
        }
    }
}
