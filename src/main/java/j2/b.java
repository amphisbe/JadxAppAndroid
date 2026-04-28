package J2;

import B2.i;
import K2.C0510a;
import K2.n;
import K2.v;
import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import com.ss.texturerender.TextureRenderKeys;

/* JADX INFO: loaded from: classes.dex */
public final class b implements ImageDecoder$OnHeaderDecodedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f4325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f4326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B2.a f4327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f4328e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f4329f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0510a f4330g;

    public b(C0510a c0510a, int i7, int i9, boolean z3, B2.a aVar, n nVar, i iVar) {
        this.f4330g = c0510a;
        this.f4324a = i7;
        this.f4325b = i9;
        this.f4326c = z3;
        this.f4327d = aVar;
        this.f4328e = nVar;
        this.f4329f = iVar;
    }

    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        if (((v) this.f4330g.f4627b).b(this.f4324a, this.f4325b, this.f4326c, false)) {
            imageDecoder.setAllocator(3);
        } else {
            imageDecoder.setAllocator(1);
        }
        if (this.f4327d == B2.a.f468b) {
            imageDecoder.setMemorySizePolicy(0);
        }
        imageDecoder.setOnPartialImageListener(new a());
        Size size = imageInfo.getSize();
        int width = this.f4324a;
        if (width == Integer.MIN_VALUE) {
            width = size.getWidth();
        }
        int height = this.f4325b;
        if (height == Integer.MIN_VALUE) {
            height = size.getHeight();
        }
        float fB = this.f4328e.b(size.getWidth(), size.getHeight(), width, height);
        int iRound = Math.round(size.getWidth() * fB);
        int iRound2 = Math.round(size.getHeight() * fB);
        if (Log.isLoggable("ImageDecoder", 2)) {
            Log.v("ImageDecoder", "Resizing from [" + size.getWidth() + TextureRenderKeys.KEY_IS_X + size.getHeight() + "] to [" + iRound + TextureRenderKeys.KEY_IS_X + iRound2 + "] scaleFactor: " + fB);
        }
        imageDecoder.setTargetSize(iRound, iRound2);
        if (Build.VERSION.SDK_INT >= 28) {
            imageDecoder.setTargetColorSpace(ColorSpace.get((this.f4329f == i.f479b && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB));
        } else {
            imageDecoder.setTargetColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
        }
    }
}
