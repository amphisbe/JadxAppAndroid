package com.facebook.ads.internal.api;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public interface AdComponentView {
    void addView(View view);

    void addView(View view, int i7);

    void addView(View view, int i7, int i9);

    void addView(View view, int i7, ViewGroup.LayoutParams layoutParams);

    void addView(View view, ViewGroup.LayoutParams layoutParams);

    void onWindowFocusChanged(boolean z3);

    void setLayoutParams(ViewGroup.LayoutParams layoutParams);
}
