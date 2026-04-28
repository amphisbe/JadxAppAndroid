package com.kwai.network.a;

import android.content.Context;
import android.view.TextureView;

/* JADX INFO: loaded from: classes3.dex */
public class sl extends TextureView {
    public sl(Context context) {
        super(context);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        try {
            super.onDetachedFromWindow();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
