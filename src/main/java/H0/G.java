package H0;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class G implements InterfaceC0484e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f3577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f3578d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C0482c f3579e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C0482c f3580f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C0482c f3581g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C0482c f3582h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3583i;
    public F j;
    public ByteBuffer k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ShortBuffer f3584l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ByteBuffer f3585m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f3586n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f3587o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f3588p;

    @Override // H0.InterfaceC0484e
    public final C0482c a(C0482c c0482c) throws C0483d {
        if (c0482c.f3602c != 2) {
            throw new C0483d(c0482c);
        }
        int i7 = this.f3576b;
        if (i7 == -1) {
            i7 = c0482c.f3600a;
        }
        this.f3579e = c0482c;
        C0482c c0482c2 = new C0482c(i7, c0482c.f3601b, 2);
        this.f3580f = c0482c2;
        this.f3583i = true;
        return c0482c2;
    }

    @Override // H0.InterfaceC0484e
    public final void flush() {
        if (isActive()) {
            C0482c c0482c = this.f3579e;
            this.f3581g = c0482c;
            C0482c c0482c2 = this.f3580f;
            this.f3582h = c0482c2;
            if (this.f3583i) {
                this.j = new F(c0482c.f3600a, c0482c.f3601b, this.f3577c, this.f3578d, c0482c2.f3600a);
            } else {
                F f5 = this.j;
                if (f5 != null) {
                    f5.k = 0;
                    f5.f3566m = 0;
                    f5.f3568o = 0;
                    f5.f3569p = 0;
                    f5.f3570q = 0;
                    f5.f3571r = 0;
                    f5.f3572s = 0;
                    f5.f3573t = 0;
                    f5.f3574u = 0;
                    f5.f3575v = 0;
                }
            }
        }
        this.f3585m = InterfaceC0484e.f3604a;
        this.f3586n = 0L;
        this.f3587o = 0L;
        this.f3588p = false;
    }

    @Override // H0.InterfaceC0484e
    public final ByteBuffer getOutput() {
        F f5 = this.j;
        if (f5 != null) {
            int i7 = f5.f3566m;
            int i9 = f5.f3557b;
            int i10 = i7 * i9 * 2;
            if (i10 > 0) {
                if (this.k.capacity() < i10) {
                    ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(i10).order(ByteOrder.nativeOrder());
                    this.k = byteBufferOrder;
                    this.f3584l = byteBufferOrder.asShortBuffer();
                } else {
                    this.k.clear();
                    this.f3584l.clear();
                }
                ShortBuffer shortBuffer = this.f3584l;
                int iMin = Math.min(shortBuffer.remaining() / i9, f5.f3566m);
                int i11 = iMin * i9;
                shortBuffer.put(f5.f3565l, 0, i11);
                int i12 = f5.f3566m - iMin;
                f5.f3566m = i12;
                short[] sArr = f5.f3565l;
                System.arraycopy(sArr, i11, sArr, 0, i12 * i9);
                this.f3587o += (long) i10;
                this.k.limit(i10);
                this.f3585m = this.k;
            }
        }
        ByteBuffer byteBuffer = this.f3585m;
        this.f3585m = InterfaceC0484e.f3604a;
        return byteBuffer;
    }

    @Override // H0.InterfaceC0484e
    public final boolean isActive() {
        return this.f3580f.f3600a != -1 && (Math.abs(this.f3577c - 1.0f) >= 1.0E-4f || Math.abs(this.f3578d - 1.0f) >= 1.0E-4f || this.f3580f.f3600a != this.f3579e.f3600a);
    }

    @Override // H0.InterfaceC0484e
    public final boolean isEnded() {
        F f5;
        return this.f3588p && ((f5 = this.j) == null || (f5.f3566m * f5.f3557b) * 2 == 0);
    }

    @Override // H0.InterfaceC0484e
    public final void queueEndOfStream() {
        F f5 = this.j;
        if (f5 != null) {
            int i7 = f5.k;
            float f10 = f5.f3558c;
            float f11 = f5.f3559d;
            int i9 = f5.f3566m + ((int) ((((i7 / (f10 / f11)) + f5.f3568o) / (f5.f3560e * f11)) + 0.5f));
            short[] sArr = f5.j;
            int i10 = f5.f3563h * 2;
            f5.j = f5.c(sArr, i7, i10 + i7);
            int i11 = 0;
            while (true) {
                int i12 = f5.f3557b;
                if (i11 >= i10 * i12) {
                    break;
                }
                f5.j[(i12 * i7) + i11] = 0;
                i11++;
            }
            f5.k = i10 + f5.k;
            f5.f();
            if (f5.f3566m > i9) {
                f5.f3566m = i9;
            }
            f5.k = 0;
            f5.f3571r = 0;
            f5.f3568o = 0;
        }
        this.f3588p = true;
    }

    @Override // H0.InterfaceC0484e
    public final void queueInput(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            F f5 = this.j;
            f5.getClass();
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.f3586n += (long) iRemaining;
            int iRemaining2 = shortBufferAsShortBuffer.remaining();
            int i7 = f5.f3557b;
            int i9 = iRemaining2 / i7;
            short[] sArrC = f5.c(f5.j, f5.k, i9);
            f5.j = sArrC;
            shortBufferAsShortBuffer.get(sArrC, f5.k * i7, ((i9 * i7) * 2) / 2);
            f5.k += i9;
            f5.f();
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
    }

    @Override // H0.InterfaceC0484e
    public final void reset() {
        this.f3577c = 1.0f;
        this.f3578d = 1.0f;
        C0482c c0482c = C0482c.f3599e;
        this.f3579e = c0482c;
        this.f3580f = c0482c;
        this.f3581g = c0482c;
        this.f3582h = c0482c;
        ByteBuffer byteBuffer = InterfaceC0484e.f3604a;
        this.k = byteBuffer;
        this.f3584l = byteBuffer.asShortBuffer();
        this.f3585m = byteBuffer;
        this.f3576b = -1;
        this.f3583i = false;
        this.j = null;
        this.f3586n = 0L;
        this.f3587o = 0L;
        this.f3588p = false;
    }
}
