package com.bytedance.sdk.component.ys.pc.JXf.ZAy.ed;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.ys.uLe;

/* JADX INFO: loaded from: classes.dex */
public class ZAy implements uLe {
    private int JXf;
    private long ZAy = 4194304;
    private int ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private com.bytedance.sdk.component.ys.pc.JXf.ZAy.JXf<String, Bitmap> f18280pc;

    public ZAy(int i7, int i9) {
        this.ed = i9;
        this.JXf = i7;
        this.f18280pc = new com.bytedance.sdk.component.ys.pc.JXf.ZAy.JXf<>(i9);
    }

    @Override // com.bytedance.sdk.component.ys.ZAy
    public boolean ed(String str) {
        return this.f18280pc.ZAy(str) != null;
    }

    @Override // com.bytedance.sdk.component.ys.ZAy
    public boolean ZAy(String str, Bitmap bitmap) {
        if (str != null && bitmap != null) {
            try {
                int iZAy = ZAy(bitmap);
                if (iZAy <= this.ZAy && iZAy != 0) {
                    this.f18280pc.ZAy(str, bitmap);
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.component.ys.ZAy
    public Bitmap ZAy(String str) {
        try {
            return this.f18280pc.ZAy(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int ZAy(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }
}
