package com.facebook.ads.internal.api;

import android.view.View;
import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public interface AdComponentViewParentApi extends AdComponentView {
    void bringChildToFront(View view);

    void onAttachedToWindow();

    void onDetachedFromWindow();

    void onMeasure(int i7, int i9);

    void onVisibilityChanged(View view, int i7);

    void setMeasuredDimension(int i7, int i9);
}
