package com.bytedance.sdk.openadsdk.utils;

import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.YF.ZAy.ZAy;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class uLe {

    public interface ZAy {
        void ZAy();

        void ZAy(com.bytedance.sdk.openadsdk.YF.ZAy.ed edVar);
    }

    public static void ZAy(com.bytedance.sdk.openadsdk.YF.ZAy zAy, int i7, int i9, ZAy zAy2, String str) {
        ZAy(zAy, i7, i9, zAy2, str, 0);
    }

    public static void ZAy(com.bytedance.sdk.openadsdk.YF.ZAy zAy, int i7, int i9, final ZAy zAy2, String str, int i10) {
        Objects.toString(zAy);
        com.bytedance.sdk.openadsdk.YF.ed.ed().pc().ZAy(zAy, new ZAy.InterfaceC0100ZAy() { // from class: com.bytedance.sdk.openadsdk.utils.uLe.1
            @Override // com.bytedance.sdk.openadsdk.YF.ZAy.ZAy.InterfaceC0100ZAy
            public void ZAy(String str2, com.bytedance.sdk.openadsdk.YF.ZAy.ed edVar) {
                ZAy zAy3;
                if (edVar.ys() && (zAy3 = zAy2) != null) {
                    zAy3.ZAy(edVar);
                    return;
                }
                ZAy zAy4 = zAy2;
                if (zAy4 != null) {
                    zAy4.ZAy();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.YF.ZAy.ZAy.InterfaceC0100ZAy
            public void ZAy(int i11, String str2, Throwable th) {
                ZAy zAy3 = zAy2;
                if (zAy3 != null) {
                    zAy3.ZAy();
                }
            }
        }, i7, i9, ImageView.ScaleType.CENTER_INSIDE, str, i10, null);
    }

    public static Drawable ZAy(byte[] bArr, int i7) {
        if (bArr != null && bArr.length > 0) {
            try {
                return new BitmapDrawable(BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
            } catch (Throwable unused) {
                return new ColorDrawable(0);
            }
        }
        return new ColorDrawable(0);
    }
}
