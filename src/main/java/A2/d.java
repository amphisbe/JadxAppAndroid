package A2;

import E2.f;
import android.graphics.Bitmap;
import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f117a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final qc.c f119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ByteBuffer f120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f121e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public short[] f122f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f123g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f124h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte[] f125i;
    public final int[] j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public b f126l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Bitmap f127m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f128n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f129o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f130p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f131q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f132r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Boolean f133s;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f118b = new int[256];

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Bitmap.Config f134t = Bitmap.Config.ARGB_8888;

    public d(qc.c cVar, b bVar, ByteBuffer byteBuffer, int i7) {
        this.f119c = cVar;
        this.f126l = new b();
        synchronized (this) {
            try {
                if (i7 <= 0) {
                    throw new IllegalArgumentException("Sample size must be >=0, not: " + i7);
                }
                int iHighestOneBit = Integer.highestOneBit(i7);
                this.f129o = 0;
                this.f126l = bVar;
                this.k = -1;
                ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                this.f120d = byteBufferAsReadOnlyBuffer;
                byteBufferAsReadOnlyBuffer.position(0);
                this.f120d.order(ByteOrder.LITTLE_ENDIAN);
                this.f128n = false;
                Iterator it = bVar.f108e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (((a) it.next()).f101g == 3) {
                        this.f128n = true;
                        break;
                    }
                }
                this.f130p = iHighestOneBit;
                int i9 = bVar.f109f;
                this.f132r = i9 / iHighestOneBit;
                int i10 = bVar.f110g;
                this.f131q = i10 / iHighestOneBit;
                int i11 = i9 * i10;
                f fVar = (f) this.f119c.f36530c;
                this.f125i = fVar == null ? new byte[i11] : (byte[]) fVar.c(byte[].class, i11);
                qc.c cVar2 = this.f119c;
                int i12 = this.f132r * this.f131q;
                f fVar2 = (f) cVar2.f36530c;
                this.j = fVar2 == null ? new int[i12] : (int[]) fVar2.c(int[].class, i12);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Bitmap a() {
        Boolean bool = this.f133s;
        Bitmap bitmapB = ((E2.a) this.f119c.f36529b).b(this.f132r, this.f131q, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f134t);
        bitmapB.setHasAlpha(true);
        return bitmapB;
    }

    public final synchronized Bitmap b() {
        try {
            if (this.f126l.f106c <= 0 || this.k < 0) {
                if (Log.isLoggable("d", 3)) {
                    Log.d("d", "Unable to decode frame, frameCount=" + this.f126l.f106c + ", framePointer=" + this.k);
                }
                this.f129o = 1;
            }
            int i7 = this.f129o;
            if (i7 != 1 && i7 != 2) {
                this.f129o = 0;
                if (this.f121e == null) {
                    f fVar = (f) this.f119c.f36530c;
                    this.f121e = fVar == null ? new byte[255] : (byte[]) fVar.c(byte[].class, 255);
                }
                a aVar = (a) this.f126l.f108e.get(this.k);
                int i9 = this.k - 1;
                a aVar2 = i9 >= 0 ? (a) this.f126l.f108e.get(i9) : null;
                int[] iArr = aVar.k;
                if (iArr == null) {
                    iArr = this.f126l.f104a;
                }
                this.f117a = iArr;
                if (iArr == null) {
                    if (Log.isLoggable("d", 3)) {
                        Log.d("d", "No valid color table found for frame #" + this.k);
                    }
                    this.f129o = 1;
                    return null;
                }
                if (aVar.f100f) {
                    System.arraycopy(iArr, 0, this.f118b, 0, iArr.length);
                    int[] iArr2 = this.f118b;
                    this.f117a = iArr2;
                    iArr2[aVar.f102h] = 0;
                    if (aVar.f101g == 2 && this.k == 0) {
                        this.f133s = Boolean.TRUE;
                    }
                }
                return d(aVar, aVar2);
            }
            if (Log.isLoggable("d", 3)) {
                Log.d("d", "Unable to decode frame, status=" + this.f129o);
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void c(Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.f134t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v32, types: [short] */
    /* JADX WARN: Type inference failed for: r5v34 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.Bitmap d(A2.a r34, A2.a r35) {
        /*
            Method dump skipped, instruction units count: 1085
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: A2.d.d(A2.a, A2.a):android.graphics.Bitmap");
    }
}
