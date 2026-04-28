package K2;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class G implements B2.j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final B2.g f4620d = new B2.g("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new i());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final B2.g f4621e = new B2.g("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new j());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final N6.e f4622f = new N6.e(9);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E f4623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E2.a f4624b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final N6.e f4625c = f4622f;

    public G(E2.a aVar, E e2) {
        this.f4624b = aVar;
        this.f4623a = e2;
    }

    public static Bitmap c(MediaMetadataRetriever mediaMetadataRetriever, long j, int i7, int i9, int i10, n nVar) {
        Bitmap frameAtTime = null;
        if (Build.VERSION.SDK_INT >= 27 && i9 != Integer.MIN_VALUE && i10 != Integer.MIN_VALUE && nVar != n.f4648e) {
            try {
                int i11 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
                int i12 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
                int i13 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
                if (i13 == 90 || i13 == 270) {
                    i12 = i11;
                    i11 = i12;
                }
                float fB = nVar.b(i11, i12, i9, i10);
                frameAtTime = mediaMetadataRetriever.getScaledFrameAtTime(j, i7, Math.round(i11 * fB), Math.round(fB * i12));
            } catch (Throwable th) {
                if (Log.isLoggable("VideoDecoder", 3)) {
                    Log.d("VideoDecoder", "Exception trying to decode a scaled frame on oreo+, falling back to a fullsize frame", th);
                }
            }
        }
        if (frameAtTime == null) {
            frameAtTime = mediaMetadataRetriever.getFrameAtTime(j, i7);
        }
        if (frameAtTime != null) {
            return frameAtTime;
        }
        throw new F("MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details");
    }

    @Override // B2.j
    public final boolean a(Object obj, B2.h hVar) {
        return true;
    }

    @Override // B2.j
    public final D2.B b(Object obj, int i7, int i9, B2.h hVar) throws IOException {
        long jLongValue = ((Long) hVar.c(f4620d)).longValue();
        if (jLongValue < 0 && jLongValue != -1) {
            throw new IllegalArgumentException(Z1.a.f(jLongValue, "Requested frame must be non-negative, or DEFAULT_FRAME, given: "));
        }
        Integer num = (Integer) hVar.c(f4621e);
        if (num == null) {
            num = 2;
        }
        n nVar = (n) hVar.c(n.f4650g);
        if (nVar == null) {
            nVar = n.f4649f;
        }
        n nVar2 = nVar;
        this.f4625c.getClass();
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            this.f4623a.m(mediaMetadataRetriever, obj);
            Bitmap bitmapC = c(mediaMetadataRetriever, jLongValue, num.intValue(), i7, i9, nVar2);
            mediaMetadataRetriever.release();
            return C0512c.a(this.f4624b, bitmapC);
        } catch (Throwable th) {
            mediaMetadataRetriever.release();
            throw th;
        }
    }
}
