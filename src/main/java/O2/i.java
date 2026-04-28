package O2;

import B2.j;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.InputStream;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class i implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f6099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f6100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E2.f f6101c;

    public i(ArrayList arrayList, a aVar, E2.f fVar) {
        this.f6099a = arrayList;
        this.f6100b = aVar;
        this.f6101c = fVar;
    }

    @Override // B2.j
    public final boolean a(Object obj, B2.h hVar) {
        InputStream inputStream = (InputStream) obj;
        if (!((Boolean) hVar.c(h.f6098b)).booleanValue()) {
            if (T8.a.n(this.f6101c, inputStream, this.f6099a) == ImageHeaderParser$ImageType.GIF) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    @Override // B2.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final D2.B b(java.lang.Object r6, int r7, int r8, B2.h r9) {
        /*
            r5 = this;
            java.io.InputStream r6 = (java.io.InputStream) r6
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r1 = 16384(0x4000, float:2.2959E-41)
            r0.<init>(r1)
            r2 = 0
            byte[] r1 = new byte[r1]     // Catch: java.io.IOException -> L18
        Lc:
            int r3 = r6.read(r1)     // Catch: java.io.IOException -> L18
            r4 = -1
            if (r3 == r4) goto L1a
            r4 = 0
            r0.write(r1, r4, r3)     // Catch: java.io.IOException -> L18
            goto Lc
        L18:
            r6 = move-exception
            goto L22
        L1a:
            r0.flush()     // Catch: java.io.IOException -> L18
            byte[] r6 = r0.toByteArray()
            goto L31
        L22:
            java.lang.String r0 = "StreamGifDecoder"
            r1 = 5
            boolean r1 = android.util.Log.isLoggable(r0, r1)
            if (r1 == 0) goto L30
            java.lang.String r1 = "Error reading data from stream"
            android.util.Log.w(r0, r1, r6)
        L30:
            r6 = r2
        L31:
            if (r6 != 0) goto L34
            goto L3e
        L34:
            java.nio.ByteBuffer r6 = java.nio.ByteBuffer.wrap(r6)
            O2.a r0 = r5.f6100b
            D2.B r2 = r0.b(r6, r7, r8, r9)
        L3e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: O2.i.b(java.lang.Object, int, int, B2.h):D2.B");
    }
}
