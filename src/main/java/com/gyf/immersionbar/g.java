package com.gyf.immersionbar;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup.LayoutParams f20719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f20720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f20721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Integer f20722d;

    public g(ViewGroup.LayoutParams layoutParams, View view, int i7, Integer num) {
        this.f20719a = layoutParams;
        this.f20720b = view;
        this.f20721c = i7;
        this.f20722d = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f20720b;
        int height = view.getHeight();
        int i7 = this.f20721c;
        Integer num = this.f20722d;
        int iIntValue = (height + i7) - num.intValue();
        ViewGroup.LayoutParams layoutParams = this.f20719a;
        layoutParams.height = iIntValue;
        view.setPadding(view.getPaddingLeft(), (view.getPaddingTop() + i7) - num.intValue(), view.getPaddingRight(), view.getPaddingBottom());
        view.setLayoutParams(layoutParams);
    }
}
