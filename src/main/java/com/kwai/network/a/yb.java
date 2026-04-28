package com.kwai.network.a;

import android.graphics.Bitmap;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public abstract class yb implements vb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Reference<View> f23797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f23798b;

    public yb(View view) {
        this(view, true);
    }

    @Override // com.kwai.network.a.vb
    public boolean a() {
        return this.f23797a.get() == null;
    }

    @Override // com.kwai.network.a.vb
    public int b() {
        View view = this.f23797a.get();
        return view == null ? super.hashCode() : view.hashCode();
    }

    @Override // com.kwai.network.a.vb
    public View d() {
        return this.f23797a.get();
    }

    @Override // com.kwai.network.a.vb
    public int e() {
        View view = this.f23797a.get();
        int width = 0;
        if (view == null) {
            return 0;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (this.f23798b && layoutParams != null && layoutParams.width != -2) {
            width = view.getWidth();
        }
        return (width > 0 || layoutParams == null) ? width : layoutParams.width;
    }

    @Override // com.kwai.network.a.vb
    public int f() {
        View view = this.f23797a.get();
        int height = 0;
        if (view == null) {
            return 0;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (this.f23798b && layoutParams != null && layoutParams.height != -2) {
            height = view.getHeight();
        }
        return (height > 0 || layoutParams == null) ? height : layoutParams.height;
    }

    public yb(View view, boolean z3) {
        if (view == null) {
            throw new IllegalArgumentException("view must not be null");
        }
        this.f23797a = new WeakReference(view);
        this.f23798b = z3;
    }

    @Override // com.kwai.network.a.vb
    public boolean a(Bitmap bitmap) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            View view = this.f23797a.get();
            if (view != null) {
                ((ImageView) view).setImageBitmap(bitmap);
                return true;
            }
        } else {
            cc.c("Can't set a bitmap into view. You should call ImageLoader on UI thread for it.", new Object[0]);
        }
        return false;
    }

    @Override // com.kwai.network.a.vb
    public boolean a(Drawable drawable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            View view = this.f23797a.get();
            if (view != null) {
                ((ImageView) view).setImageDrawable(drawable);
                if (!(drawable instanceof AnimationDrawable)) {
                    return true;
                }
                ((AnimationDrawable) drawable).start();
                return true;
            }
        } else {
            cc.c("Can't set a drawable into view. You should call ImageLoader on UI thread for it.", new Object[0]);
        }
        return false;
    }
}
