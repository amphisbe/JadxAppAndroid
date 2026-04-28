package com.bytedance.sdk.openadsdk.JEb;

import R1.j;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.ImageView;
import com.bytedance.sdk.component.ys.NJ;
import com.bytedance.sdk.component.ys.par;
import com.bytedance.sdk.openadsdk.core.bzE;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class JXf implements NJ {
    private NJ JXf;
    private final WeakReference<ImageView> ZAy;
    private final String ed = "ImageLoaderToViewWrapper";

    private JXf(ImageView imageView, NJ nj) {
        this.ZAy = new WeakReference<>(imageView);
        this.JXf = nj;
    }

    public static NJ ZAy(hjQ hjq, String str, ImageView imageView) {
        return new ed(hjq, str, new JXf(imageView));
    }

    public static NJ ZAy(hjQ hjq, String str, ImageView imageView, NJ nj) {
        return new ed(hjq, str, new JXf(imageView, nj));
    }

    private JXf(ImageView imageView) {
        this.ZAy = new WeakReference<>(imageView);
    }

    @Override // com.bytedance.sdk.component.ys.NJ
    public void ZAy(par parVar) {
        final ImageView imageView = this.ZAy.get();
        if (imageView != null) {
            final Object objEd = parVar.ed();
            if (objEd instanceof Bitmap) {
                if (Dvk.HFI()) {
                    imageView.setImageBitmap((Bitmap) objEd);
                } else {
                    bzE.JXf().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.JEb.JXf.1
                        @Override // java.lang.Runnable
                        public void run() {
                            imageView.setImageBitmap((Bitmap) objEd);
                        }
                    });
                }
                NJ nj = this.JXf;
                if (nj != null) {
                    nj.ZAy(parVar);
                    return;
                }
                return;
            }
            if (objEd instanceof Drawable) {
                if (Dvk.HFI()) {
                    ZAy(objEd, imageView);
                } else {
                    bzE.JXf().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.JEb.JXf.2
                        @Override // java.lang.Runnable
                        public void run() {
                            JXf.this.ZAy(objEd, imageView);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(Object obj, ImageView imageView) {
        if (Build.VERSION.SDK_INT >= 28 && j.x(obj)) {
            j.h(obj).start();
        }
        imageView.setImageDrawable((Drawable) obj);
    }

    @Override // com.bytedance.sdk.component.ys.NJ
    public void ZAy(int i7, String str, Throwable th) {
        NJ nj = this.JXf;
        if (nj != null) {
            nj.ZAy(i7, str, th);
        }
    }
}
