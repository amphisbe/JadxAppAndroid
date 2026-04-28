package A2;

import android.util.Log;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ByteBuffer f114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f115c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f113a = new byte[256];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f116d = 0;

    public final boolean a() {
        return this.f115c.f105b != 0;
    }

    public final b b() {
        byte[] bArr;
        if (this.f114b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (a()) {
            return this.f115c;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i7 = 0; i7 < 6; i7++) {
            sb2.append((char) c());
        }
        if (sb2.toString().startsWith("GIF")) {
            this.f115c.f109f = this.f114b.getShort();
            this.f115c.f110g = this.f114b.getShort();
            int iC = c();
            b bVar = this.f115c;
            bVar.f111h = (iC & 128) != 0;
            bVar.f112i = (int) Math.pow(2.0d, (iC & 7) + 1);
            this.f115c.j = c();
            b bVar2 = this.f115c;
            c();
            bVar2.getClass();
            if (this.f115c.f111h && !a()) {
                b bVar3 = this.f115c;
                bVar3.f104a = e(bVar3.f112i);
                b bVar4 = this.f115c;
                bVar4.k = bVar4.f104a[bVar4.j];
            }
        } else {
            this.f115c.f105b = 1;
        }
        if (!a()) {
            boolean z3 = false;
            while (!z3 && !a() && this.f115c.f106c <= Integer.MAX_VALUE) {
                int iC2 = c();
                if (iC2 == 33) {
                    int iC3 = c();
                    if (iC3 == 1) {
                        f();
                    } else if (iC3 == 249) {
                        this.f115c.f107d = new a();
                        c();
                        int iC4 = c();
                        a aVar = this.f115c.f107d;
                        int i9 = (iC4 & 28) >> 2;
                        aVar.f101g = i9;
                        if (i9 == 0) {
                            aVar.f101g = 1;
                        }
                        aVar.f100f = (iC4 & 1) != 0;
                        short s3 = this.f114b.getShort();
                        if (s3 < 2) {
                            s3 = 10;
                        }
                        a aVar2 = this.f115c.f107d;
                        aVar2.f103i = s3 * 10;
                        aVar2.f102h = c();
                        c();
                    } else if (iC3 == 254) {
                        f();
                    } else if (iC3 != 255) {
                        f();
                    } else {
                        d();
                        StringBuilder sb3 = new StringBuilder();
                        int i10 = 0;
                        while (true) {
                            bArr = this.f113a;
                            if (i10 >= 11) {
                                break;
                            }
                            sb3.append((char) bArr[i10]);
                            i10++;
                        }
                        if (sb3.toString().equals("NETSCAPE2.0")) {
                            do {
                                d();
                                if (bArr[0] == 1) {
                                    byte b8 = bArr[1];
                                    byte b10 = bArr[2];
                                    this.f115c.getClass();
                                }
                                if (this.f116d > 0) {
                                }
                            } while (!a());
                        } else {
                            f();
                        }
                    }
                } else if (iC2 == 44) {
                    b bVar5 = this.f115c;
                    if (bVar5.f107d == null) {
                        bVar5.f107d = new a();
                    }
                    bVar5.f107d.f95a = this.f114b.getShort();
                    this.f115c.f107d.f96b = this.f114b.getShort();
                    this.f115c.f107d.f97c = this.f114b.getShort();
                    this.f115c.f107d.f98d = this.f114b.getShort();
                    int iC5 = c();
                    boolean z7 = (iC5 & 128) != 0;
                    int iPow = (int) Math.pow(2.0d, (iC5 & 7) + 1);
                    a aVar3 = this.f115c.f107d;
                    aVar3.f99e = (iC5 & 64) != 0;
                    if (z7) {
                        aVar3.k = e(iPow);
                    } else {
                        aVar3.k = null;
                    }
                    this.f115c.f107d.j = this.f114b.position();
                    c();
                    f();
                    if (!a()) {
                        b bVar6 = this.f115c;
                        bVar6.f106c++;
                        bVar6.f108e.add(bVar6.f107d);
                    }
                } else if (iC2 != 59) {
                    this.f115c.f105b = 1;
                } else {
                    z3 = true;
                }
            }
            b bVar7 = this.f115c;
            if (bVar7.f106c < 0) {
                bVar7.f105b = 1;
            }
        }
        return this.f115c;
    }

    public final int c() {
        try {
            return this.f114b.get() & 255;
        } catch (Exception unused) {
            this.f115c.f105b = 1;
            return 0;
        }
    }

    public final void d() {
        int iC = c();
        this.f116d = iC;
        if (iC <= 0) {
            return;
        }
        int i7 = 0;
        int i9 = 0;
        while (true) {
            try {
                i9 = this.f116d;
                if (i7 >= i9) {
                    return;
                }
                i9 -= i7;
                this.f114b.get(this.f113a, i7, i9);
                i7 += i9;
            } catch (Exception e2) {
                if (Log.isLoggable("GifHeaderParser", 3)) {
                    StringBuilder sbS = AbstractC3879d.s("Error Reading Block n: ", i7, " count: ", i9, " blockSize: ");
                    sbS.append(this.f116d);
                    Log.d("GifHeaderParser", sbS.toString(), e2);
                }
                this.f115c.f105b = 1;
                return;
            }
        }
    }

    public final int[] e(int i7) {
        byte[] bArr = new byte[i7 * 3];
        int[] iArr = null;
        try {
            this.f114b.get(bArr);
            iArr = new int[256];
            int i9 = 0;
            int i10 = 0;
            while (i9 < i7) {
                int i11 = bArr[i10] & 255;
                int i12 = i10 + 2;
                int i13 = bArr[i10 + 1] & 255;
                i10 += 3;
                int i14 = i9 + 1;
                iArr[i9] = (i13 << 8) | (i11 << 16) | (-16777216) | (bArr[i12] & 255);
                i9 = i14;
            }
        } catch (BufferUnderflowException e2) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e2);
            }
            this.f115c.f105b = 1;
        }
        return iArr;
    }

    public final void f() {
        int iC;
        do {
            iC = c();
            this.f114b.position(Math.min(this.f114b.position() + iC, this.f114b.limit()));
        } while (iC > 0);
    }
}
