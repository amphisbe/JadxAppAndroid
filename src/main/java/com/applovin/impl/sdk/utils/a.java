package com.applovin.impl.sdk.utils;

import android.net.Uri;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Uri f15954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ImageView f15955c;

    public /* synthetic */ a(Uri uri, ImageView imageView) {
        this.f15953a = 1;
        this.f15954b = uri;
        this.f15955c = imageView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15953a) {
            case 0:
                ImageViewUtils.b(this.f15955c, this.f15954b);
                break;
            case 1:
                ImageViewUtils.a(this.f15954b, this.f15955c);
                break;
            default:
                ImageViewUtils.setAndDownscaleBitmap(this.f15955c, this.f15954b);
                break;
        }
    }

    public /* synthetic */ a(ImageView imageView, Uri uri, int i7) {
        this.f15953a = i7;
        this.f15955c = imageView;
        this.f15954b = uri;
    }
}
