package com.mbridge.msdk.video.module.listener.impl;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.o0;

/* JADX INFO: loaded from: classes3.dex */
public class j extends e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f29917d;

    public j(ImageView imageView, int i7) {
        super(imageView);
        this.f29917d = i7;
    }

    @Override // com.mbridge.msdk.video.module.listener.impl.e, com.mbridge.msdk.foundation.same.image.c
    public void onSuccessLoad(Bitmap bitmap, String str) {
        Bitmap bitmapA;
        if (bitmap == null) {
            return;
        }
        try {
            if (this.f29910a == null || bitmap.isRecycled() || (bitmapA = o0.a(bitmap, 1, this.f29917d)) == null) {
                return;
            }
            this.f29910a.setImageBitmap(bitmapA);
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                th.printStackTrace();
            }
        }
    }
}
