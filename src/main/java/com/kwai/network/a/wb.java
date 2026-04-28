package com.kwai.network.a;

import android.view.View;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes3.dex */
public class wb extends yb {
    public wb(ImageView imageView) {
        super(imageView);
    }

    @Override // com.kwai.network.a.vb
    public lb c() {
        ImageView imageView = (ImageView) this.f23797a.get();
        return imageView != null ? lb.a(imageView) : lb.CROP;
    }

    @Override // com.kwai.network.a.yb, com.kwai.network.a.vb
    public View d() {
        return (ImageView) super.d();
    }

    @Override // com.kwai.network.a.yb, com.kwai.network.a.vb
    public int e() {
        ImageView imageView;
        int iIntValue;
        int iE = super.e();
        if (iE > 0 || (imageView = (ImageView) this.f23797a.get()) == null) {
            return iE;
        }
        try {
            iIntValue = ((Integer) j7.a(imageView, "mMaxWidth")).intValue();
        } catch (Exception unused) {
        }
        if (iIntValue <= 0 || iIntValue >= Integer.MAX_VALUE) {
            return 0;
        }
        return iIntValue;
    }

    @Override // com.kwai.network.a.yb, com.kwai.network.a.vb
    public int f() {
        ImageView imageView;
        int iIntValue;
        int iF = super.f();
        if (iF > 0 || (imageView = (ImageView) this.f23797a.get()) == null) {
            return iF;
        }
        try {
            iIntValue = ((Integer) j7.a(imageView, "mMaxHeight")).intValue();
        } catch (Exception unused) {
        }
        if (iIntValue <= 0 || iIntValue >= Integer.MAX_VALUE) {
            return 0;
        }
        return iIntValue;
    }
}
