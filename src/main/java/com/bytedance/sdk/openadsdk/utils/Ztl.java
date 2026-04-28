package com.bytedance.sdk.openadsdk.utils;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.consent_sdk.a;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class Ztl implements com.bytedance.sdk.component.ys.NJ {
    private final WeakReference<ImageView> ZAy;

    public Ztl(ImageView imageView) {
        this.ZAy = new WeakReference<>(imageView);
    }

    @Override // com.bytedance.sdk.component.ys.NJ
    public void ZAy(com.bytedance.sdk.component.ys.par parVar) {
        ImageView imageView = this.ZAy.get();
        if (imageView == null) {
            return;
        }
        try {
            Object objEd = parVar.ed();
            if (objEd instanceof Bitmap) {
                imageView.setImageBitmap((Bitmap) objEd);
                return;
            }
            if (!(objEd instanceof Drawable)) {
                imageView.setVisibility(8);
                return;
            }
            if (Build.VERSION.SDK_INT >= 28 && a.s((Drawable) objEd)) {
                a.g((Drawable) objEd).start();
            }
            imageView.setImageDrawable((Drawable) objEd);
        } catch (Throwable unused) {
            imageView.setVisibility(8);
        }
    }

    @Override // com.bytedance.sdk.component.ys.NJ
    public void ZAy(int i7, String str, @Nullable Throwable th) {
        ImageView imageView = this.ZAy.get();
        if (imageView == null) {
            return;
        }
        imageView.setVisibility(8);
    }
}
