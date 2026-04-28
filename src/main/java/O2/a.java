package O2;

import B2.j;
import D2.B;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.ss.texturerender.TextureRenderKeys;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import m.AbstractC3879d;
import r6.C4350b;

/* JADX INFO: loaded from: classes.dex */
public final class a implements j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C4350b f6057f = new C4350b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final A4.i f6058g = new A4.i(20);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f6059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f6060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final A4.i f6061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C4350b f6062d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final qc.c f6063e;

    public a(Context context, ArrayList arrayList, E2.a aVar, E2.f fVar) {
        C4350b c4350b = f6057f;
        this.f6059a = context.getApplicationContext();
        this.f6060b = arrayList;
        this.f6062d = c4350b;
        this.f6063e = new qc.c(17, aVar, fVar);
        this.f6061c = f6058g;
    }

    public static int d(A2.b bVar, int i7, int i9) {
        int iMin = Math.min(bVar.f110g / i9, bVar.f109f / i7);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            StringBuilder sbS = AbstractC3879d.s("Downsampling GIF, sampleSize: ", iMax, ", target dimens: [", i7, TextureRenderKeys.KEY_IS_X);
            sbS.append(i9);
            sbS.append("], actual dimens: [");
            sbS.append(bVar.f109f);
            sbS.append(TextureRenderKeys.KEY_IS_X);
            sbS.append(bVar.f110g);
            sbS.append("]");
            Log.v("BufferGifDecoder", sbS.toString());
        }
        return iMax;
    }

    @Override // B2.j
    public final boolean a(Object obj, B2.h hVar) {
        ImageHeaderParser$ImageType imageHeaderParser$ImageType;
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        if (((Boolean) hVar.c(h.f6098b)).booleanValue()) {
            return false;
        }
        if (byteBuffer == null) {
            imageHeaderParser$ImageType = ImageHeaderParser$ImageType.UNKNOWN;
        } else {
            ArrayList arrayList = this.f6060b;
            int size = arrayList.size();
            int i7 = 0;
            while (true) {
                if (i7 >= size) {
                    imageHeaderParser$ImageType = ImageHeaderParser$ImageType.UNKNOWN;
                    break;
                }
                ImageHeaderParser$ImageType imageHeaderParser$ImageTypeA = ((B2.d) arrayList.get(i7)).a(byteBuffer);
                if (imageHeaderParser$ImageTypeA != ImageHeaderParser$ImageType.UNKNOWN) {
                    imageHeaderParser$ImageType = imageHeaderParser$ImageTypeA;
                    break;
                }
                i7++;
            }
        }
        return imageHeaderParser$ImageType == ImageHeaderParser$ImageType.GIF;
    }

    @Override // B2.j
    public final B b(Object obj, int i7, int i9, B2.h hVar) {
        A2.c cVar;
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        A4.i iVar = this.f6061c;
        synchronized (iVar) {
            try {
                A2.c cVar2 = (A2.c) ((ArrayDeque) iVar.f153b).poll();
                if (cVar2 == null) {
                    cVar2 = new A2.c();
                }
                cVar = cVar2;
                cVar.f114b = null;
                Arrays.fill(cVar.f113a, (byte) 0);
                cVar.f115c = new A2.b();
                cVar.f116d = 0;
                ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                cVar.f114b = byteBufferAsReadOnlyBuffer;
                byteBufferAsReadOnlyBuffer.position(0);
                cVar.f114b.order(ByteOrder.LITTLE_ENDIAN);
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            return c(byteBuffer, i7, i9, cVar, hVar);
        } finally {
            this.f6061c.w(cVar);
        }
    }

    public final M2.a c(ByteBuffer byteBuffer, int i7, int i9, A2.c cVar, B2.h hVar) throws Throwable {
        A2.b bVarB;
        Bitmap.Config config;
        int i10 = X2.h.f8298b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        int i11 = 2;
        try {
            bVarB = cVar.b();
        } catch (Throwable th) {
            th = th;
            i11 = 2;
        }
        if (bVarB.f106c > 0 && bVarB.f105b == 0) {
            if (hVar.c(h.f6097a) == B2.a.f468b) {
                try {
                    config = Bitmap.Config.RGB_565;
                } catch (Throwable th2) {
                    th = th2;
                }
            } else {
                config = Bitmap.Config.ARGB_8888;
            }
            int iD = d(bVarB, i7, i9);
            C4350b c4350b = this.f6062d;
            qc.c cVar2 = this.f6063e;
            c4350b.getClass();
            A2.d dVar = new A2.d(cVar2, bVarB, byteBuffer, iD);
            dVar.c(config);
            dVar.k = (dVar.k + 1) % dVar.f126l.f106c;
            Bitmap bitmapB = dVar.b();
            if (bitmapB == null) {
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    Log.v("BufferGifDecoder", "Decoded GIF from stream in " + X2.h.a(jElapsedRealtimeNanos));
                }
                return null;
            }
            M2.a aVar = new M2.a(new b(new L1.e(new g(com.bumptech.glide.b.b(this.f6059a), dVar, i7, i9, bitmapB), 1)), 1);
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + X2.h.a(jElapsedRealtimeNanos));
            }
            return aVar;
            if (Log.isLoggable("BufferGifDecoder", i11)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + X2.h.a(jElapsedRealtimeNanos));
            }
            throw th;
        }
        if (Log.isLoggable("BufferGifDecoder", 2)) {
            Log.v("BufferGifDecoder", "Decoded GIF from stream in " + X2.h.a(jElapsedRealtimeNanos));
        }
        return null;
    }
}
