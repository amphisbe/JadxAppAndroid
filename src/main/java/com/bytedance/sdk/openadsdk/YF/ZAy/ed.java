package com.bytedance.sdk.openadsdk.YF.ZAy;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.component.utils.pc;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    private byte[] JXf;
    int ZAy;
    private Drawable ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private Bitmap f18340pc;
    private Bitmap ys;

    public ed(Drawable drawable, int i7) {
        this.JXf = null;
        this.f18340pc = null;
        this.ys = null;
        this.ed = drawable;
        this.ZAy = i7;
    }

    public byte[] JXf() {
        try {
            if (this.JXf == null) {
                this.JXf = pc.ZAy(this.f18340pc);
            }
        } catch (OutOfMemoryError e2) {
            VN.JXf("GifRequestResult", e2.getMessage());
        }
        return this.JXf;
    }

    public Bitmap ZAy() {
        return this.f18340pc;
    }

    public Bitmap ed() {
        return this.ys;
    }

    public Drawable pc() {
        return this.ed;
    }

    public boolean ys() {
        if (this.f18340pc != null || this.ed != null) {
            return true;
        }
        byte[] bArr = this.JXf;
        return bArr != null && bArr.length > 0;
    }

    public ed(byte[] bArr, int i7) {
        this.ed = null;
        this.f18340pc = null;
        this.ys = null;
        this.JXf = bArr;
        this.ZAy = i7;
    }

    public ed(Bitmap bitmap, Bitmap bitmap2, int i7) {
        this.ed = null;
        this.JXf = null;
        this.ys = bitmap2;
        this.f18340pc = bitmap;
        this.ZAy = i7;
    }
}
