package com.bykv.vk.openvk.ZAy.ZAy.ZAy.HFI;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import com.bykv.vk.openvk.ZAy.ZAy.ZAy.HFI.ed;

/* JADX INFO: loaded from: classes.dex */
public class pc extends TextureView implements TextureView.SurfaceTextureListener, ed {
    private ZAy ZAy;
    private ed.ZAy ed;

    public pc(Context context) {
        this(context, null);
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.HFI.ed
    public void ZAy(ZAy zAy) {
        this.ZAy = zAy;
        setSurfaceTextureListener(this);
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.HFI.ed
    public SurfaceHolder getHolder() {
        return null;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.HFI.ed
    public View getView() {
        return this;
    }

    @Override // android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        try {
            super.onDetachedFromWindow();
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.TextureView, android.view.View
    public void onSizeChanged(int i7, int i9, int i10, int i11) {
        super.onSizeChanged(i7, i9, i10, i11);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i7, int i9) {
        ZAy zAy = this.ZAy;
        if (zAy != null) {
            zAy.ZAy(surfaceTexture, i7, i9);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        ZAy zAy = this.ZAy;
        if (zAy != null) {
            return zAy.ZAy(surfaceTexture);
        }
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i7, int i9) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i7) {
        super.onWindowVisibilityChanged(i7);
    }

    public void setWindowVisibilityChangedListener(ed.ZAy zAy) {
        this.ed = zAy;
    }

    public pc(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.HFI.ed
    public void ZAy(int i7, int i9) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = i9;
        layoutParams.width = i7;
        setLayoutParams(layoutParams);
    }
}
