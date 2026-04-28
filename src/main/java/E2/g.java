package E2;

import X2.m;
import android.graphics.Bitmap;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class g implements a {
    public static final Bitmap.Config j = Bitmap.Config.ARGB_8888;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f2105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f2106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final N6.e f2107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f2108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f2109e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2110f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2111g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2112h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2113i;

    public g(long j9) {
        k kVar = new k();
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        hashSet.add(null);
        hashSet.remove(Bitmap.Config.HARDWARE);
        Set setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
        this.f2108d = j9;
        this.f2105a = kVar;
        this.f2106b = setUnmodifiableSet;
        this.f2107c = new N6.e(5);
    }

    @Override // E2.a
    public final void a(int i7) {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "trimMemory, level=" + i7);
        }
        if (i7 >= 40 || i7 >= 20) {
            d();
        } else if (i7 >= 20 || i7 == 15) {
            h(this.f2108d / 2);
        }
    }

    @Override // E2.a
    public final Bitmap b(int i7, int i9, Bitmap.Config config) {
        Bitmap bitmapG = g(i7, i9, config);
        if (bitmapG != null) {
            return bitmapG;
        }
        if (config == null) {
            config = j;
        }
        return Bitmap.createBitmap(i7, i9, config);
    }

    @Override // E2.a
    public final synchronized void c(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable()) {
                this.f2105a.getClass();
                if (m.c(bitmap) <= this.f2108d && this.f2106b.contains(bitmap.getConfig())) {
                    this.f2105a.getClass();
                    int iC = m.c(bitmap);
                    this.f2105a.e(bitmap);
                    this.f2107c.getClass();
                    this.f2112h++;
                    this.f2109e += (long) iC;
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        StringBuilder sb2 = new StringBuilder("Put bitmap in pool=");
                        this.f2105a.getClass();
                        sb2.append(k.c(m.c(bitmap), bitmap.getConfig()));
                        Log.v("LruBitmapPool", sb2.toString());
                    }
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        f();
                    }
                    h(this.f2108d);
                    return;
                }
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                StringBuilder sb3 = new StringBuilder("Reject bitmap from pool, bitmap: ");
                this.f2105a.getClass();
                sb3.append(k.c(m.c(bitmap), bitmap.getConfig()));
                sb3.append(", is mutable: ");
                sb3.append(bitmap.isMutable());
                sb3.append(", is allowed config: ");
                sb3.append(this.f2106b.contains(bitmap.getConfig()));
                Log.v("LruBitmapPool", sb3.toString());
            }
            bitmap.recycle();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // E2.a
    public final void d() {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "clearMemory");
        }
        h(0L);
    }

    @Override // E2.a
    public final Bitmap e(int i7, int i9, Bitmap.Config config) {
        Bitmap bitmapG = g(i7, i9, config);
        if (bitmapG != null) {
            bitmapG.eraseColor(0);
            return bitmapG;
        }
        if (config == null) {
            config = j;
        }
        return Bitmap.createBitmap(i7, i9, config);
    }

    public final void f() {
        Log.v("LruBitmapPool", "Hits=" + this.f2110f + ", misses=" + this.f2111g + ", puts=" + this.f2112h + ", evictions=" + this.f2113i + ", currentSize=" + this.f2109e + ", maxSize=" + this.f2108d + "\nStrategy=" + this.f2105a);
    }

    public final synchronized Bitmap g(int i7, int i9, Bitmap.Config config) {
        Bitmap bitmapB;
        try {
            if (config == Bitmap.Config.HARDWARE) {
                throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
            }
            bitmapB = this.f2105a.b(i7, i9, config != null ? config : j);
            if (bitmapB == null) {
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    StringBuilder sb2 = new StringBuilder("Missing bitmap=");
                    this.f2105a.getClass();
                    sb2.append(k.c(m.b(i7, i9, config), config));
                    Log.d("LruBitmapPool", sb2.toString());
                }
                this.f2111g++;
            } else {
                this.f2110f++;
                long j9 = this.f2109e;
                this.f2105a.getClass();
                this.f2109e = j9 - ((long) m.c(bitmapB));
                this.f2107c.getClass();
                bitmapB.setHasAlpha(true);
                bitmapB.setPremultiplied(true);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                StringBuilder sb3 = new StringBuilder("Get bitmap=");
                this.f2105a.getClass();
                sb3.append(k.c(m.b(i7, i9, config), config));
                Log.v("LruBitmapPool", sb3.toString());
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                f();
            }
        } catch (Throwable th) {
            throw th;
        }
        return bitmapB;
    }

    public final synchronized void h(long j9) {
        while (this.f2109e > j9) {
            try {
                k kVar = this.f2105a;
                Bitmap bitmap = (Bitmap) kVar.f2124b.v();
                if (bitmap != null) {
                    kVar.a(Integer.valueOf(m.c(bitmap)), bitmap);
                }
                if (bitmap == null) {
                    if (Log.isLoggable("LruBitmapPool", 5)) {
                        Log.w("LruBitmapPool", "Size mismatch, resetting");
                        f();
                    }
                    this.f2109e = 0L;
                    return;
                }
                this.f2107c.getClass();
                long j10 = this.f2109e;
                this.f2105a.getClass();
                this.f2109e = j10 - ((long) m.c(bitmap));
                this.f2113i++;
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Evicting bitmap=");
                    this.f2105a.getClass();
                    sb2.append(k.c(m.c(bitmap), bitmap.getConfig()));
                    Log.d("LruBitmapPool", sb2.toString());
                }
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    f();
                }
                bitmap.recycle();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
