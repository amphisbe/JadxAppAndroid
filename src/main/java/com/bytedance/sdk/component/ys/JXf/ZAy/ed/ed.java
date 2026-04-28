package com.bytedance.sdk.component.ys.JXf.ZAy.ed;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.ys.uLe;

/* JADX INFO: loaded from: classes.dex */
public class ed implements uLe {
    private com.bytedance.sdk.component.ys.JXf.ZAy.JXf<String, Bitmap> JXf;
    private int ZAy;
    private int ed;

    public ed(int i7, int i9) {
        this.ed = i7;
        this.ZAy = i9;
        this.JXf = new com.bytedance.sdk.component.ys.JXf.ZAy.JXf<String, Bitmap>(i7) { // from class: com.bytedance.sdk.component.ys.JXf.ZAy.ed.ed.1
            @Override // com.bytedance.sdk.component.ys.JXf.ZAy.JXf
            /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
            public int ed(String str, Bitmap bitmap) {
                if (bitmap == null) {
                    return 0;
                }
                return ed.ZAy(bitmap);
            }
        };
    }

    @Override // com.bytedance.sdk.component.ys.ZAy
    public boolean ed(String str) {
        return this.JXf.ZAy(str) != null;
    }

    @Override // com.bytedance.sdk.component.ys.ZAy
    public boolean ZAy(String str, Bitmap bitmap) {
        if (str == null || bitmap == null) {
            return false;
        }
        this.JXf.ZAy(str, bitmap);
        return true;
    }

    @Override // com.bytedance.sdk.component.ys.ZAy
    public Bitmap ZAy(String str) {
        return this.JXf.ZAy(str);
    }

    public static int ZAy(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }
}
