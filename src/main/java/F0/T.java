package F0;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;

/* JADX INFO: loaded from: classes.dex */
public final class T implements SurfaceHolder.Callback, TextureView.SurfaceTextureListener, y0.M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ V f2706a;

    public T(V v10) {
        this.f2706a = v10;
    }

    @Override // y0.M
    public final void onIsLoadingChanged(boolean z3) {
        this.f2706a.getClass();
    }

    @Override // y0.M
    public final void onPlayWhenReadyChanged(boolean z3, int i7) {
        V.D0(this.f2706a);
    }

    @Override // y0.M
    public final void onPlaybackStateChanged(int i7) {
        V.D0(this.f2706a);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i7, int i9) {
        V v10 = this.f2706a;
        v10.getClass();
        Surface surface = new Surface(surfaceTexture);
        v10.J0(surface);
        v10.f2721p = surface;
        v10.H0(i7, i9);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        V v10 = this.f2706a;
        v10.J0(null);
        v10.H0(0, 0);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i7, int i9) {
        this.f2706a.H0(i7, i9);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i7, int i9, int i10) {
        this.f2706a.H0(i9, i10);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.f2706a.getClass();
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        V v10 = this.f2706a;
        v10.getClass();
        v10.H0(0, 0);
    }
}
