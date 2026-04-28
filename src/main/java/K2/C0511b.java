package K2;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: K2.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0511b implements B2.k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final B2.g f4629b = B2.g.a(90, "com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final B2.g f4630c = new B2.g("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat", null, B2.g.f472e);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E2.f f4631a;

    public C0511b(E2.f fVar) {
        this.f4631a = fVar;
    }

    @Override // B2.b
    public final boolean k0(Object obj, File file, B2.h hVar) throws Throwable {
        boolean z3;
        Bitmap bitmap = (Bitmap) ((D2.B) obj).get();
        B2.g gVar = f4630c;
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) hVar.c(gVar);
        if (compressFormat == null) {
            compressFormat = bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
        }
        bitmap.getWidth();
        bitmap.getHeight();
        int i7 = X2.h.f8298b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        int iIntValue = ((Integer) hVar.c(f4629b)).intValue();
        OutputStream cVar = null;
        try {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                E2.f fVar = this.f4631a;
                if (fVar != null) {
                    try {
                        cVar = new com.bumptech.glide.load.data.c(fileOutputStream, fVar);
                    } catch (IOException e2) {
                        e = e2;
                        cVar = fileOutputStream;
                        if (Log.isLoggable("BitmapEncoder", 3)) {
                            Log.d("BitmapEncoder", "Failed to encode Bitmap", e);
                        }
                        if (cVar != null) {
                            try {
                                cVar.close();
                            } catch (IOException unused) {
                            }
                        }
                        z3 = false;
                    } catch (Throwable th) {
                        th = th;
                        cVar = fileOutputStream;
                        if (cVar != null) {
                            try {
                                cVar.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                } else {
                    cVar = fileOutputStream;
                }
                bitmap.compress(compressFormat, iIntValue, cVar);
                cVar.close();
                try {
                    cVar.close();
                } catch (IOException unused3) {
                }
                z3 = true;
            } catch (IOException e10) {
                e = e10;
            }
            if (Log.isLoggable("BitmapEncoder", 2)) {
                Log.v("BitmapEncoder", "Compressed with type: " + compressFormat + " of size " + X2.m.c(bitmap) + " in " + X2.h.a(jElapsedRealtimeNanos) + ", options format: " + hVar.c(gVar) + ", hasAlpha: " + bitmap.hasAlpha());
            }
            return z3;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // B2.k
    public final int o0(B2.h hVar) {
        return 2;
    }
}
