package com.kwai.network.a;

import kotlin.jvm.internal.ByteCompanionObject;
import m.AbstractC3879d;

/* JADX INFO: renamed from: com.kwai.network.a.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3134a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f21699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f21701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21702d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f21703e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f21704f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f21706h;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f21705g = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f21707i = 64;

    public C3134a(byte[] bArr, int i7, int i9) {
        this.f21699a = bArr;
        this.f21700b = i7;
        this.f21701c = i9 + i7;
        this.f21703e = i7;
    }

    public int a() {
        int i7 = this.f21705g;
        if (i7 == Integer.MAX_VALUE) {
            return -1;
        }
        return i7 - this.f21703e;
    }

    public int b() {
        return this.f21703e - this.f21700b;
    }

    public Object c(int i7) throws C3136c {
        switch (i7) {
            case 1:
                return Double.valueOf(Double.longBitsToDouble(f()));
            case 2:
                return Float.valueOf(Float.intBitsToFloat(e()));
            case 3:
                return Long.valueOf(h());
            case 4:
                return Long.valueOf(h());
            case 5:
                return Integer.valueOf(g());
            case 6:
                return Long.valueOf(f());
            case 7:
                return Integer.valueOf(e());
            case 8:
                return Boolean.valueOf(c());
            case 9:
                return i();
            case 10:
            case 11:
            default:
                throw new IllegalArgumentException(AbstractC3879d.k(i7, "Unknown type "));
            case 12:
                int iG = g();
                int i9 = this.f21701c;
                int i10 = this.f21703e;
                if (iG > i9 - i10 || iG <= 0) {
                    return iG == 0 ? C3140g.f22109d : d(iG);
                }
                byte[] bArr = new byte[iG];
                System.arraycopy(this.f21699a, i10, bArr, 0, iG);
                this.f21703e += iG;
                return bArr;
            case 13:
                return Integer.valueOf(g());
            case 14:
                return Integer.valueOf(g());
            case 15:
                return Integer.valueOf(e());
            case 16:
                return Long.valueOf(f());
            case 17:
                int iG2 = g();
                return Integer.valueOf((-(iG2 & 1)) ^ (iG2 >>> 1));
            case 18:
                long jH = h();
                return Long.valueOf((-(jH & 1)) ^ (jH >>> 1));
        }
    }

    public byte d() throws C3136c {
        int i7 = this.f21703e;
        if (i7 == this.f21701c) {
            throw C3136c.b();
        }
        byte[] bArr = this.f21699a;
        this.f21703e = i7 + 1;
        return bArr[i7];
    }

    public int e() throws C3136c {
        return (d() & 255) | ((d() & 255) << 8) | ((d() & 255) << 16) | ((d() & 255) << 24);
    }

    public long f() throws C3136c {
        byte bD = d();
        return ((((long) d()) & 255) << 8) | (((long) bD) & 255) | ((((long) d()) & 255) << 16) | ((((long) d()) & 255) << 24) | ((((long) d()) & 255) << 32) | ((((long) d()) & 255) << 40) | ((((long) d()) & 255) << 48) | ((((long) d()) & 255) << 56);
    }

    public void g(int i7) throws C3136c {
        if (i7 < 0) {
            throw C3136c.a();
        }
        int i9 = this.f21703e;
        int i10 = i9 + i7;
        int i11 = this.f21705g;
        if (i10 > i11) {
            g(i11 - i9);
            throw C3136c.b();
        }
        if (i7 > this.f21701c - i9) {
            throw C3136c.b();
        }
        this.f21703e = i10;
    }

    public long h() throws C3136c {
        long j = 0;
        for (int i7 = 0; i7 < 64; i7 += 7) {
            byte bD = d();
            j |= ((long) (bD & ByteCompanionObject.MAX_VALUE)) << i7;
            if ((bD & ByteCompanionObject.MIN_VALUE) == 0) {
                return j;
            }
        }
        throw new C3136c("CodedInputStream encountered a malformed varint.");
    }

    public String i() throws C3136c {
        int iG = g();
        int i7 = this.f21701c;
        int i9 = this.f21703e;
        if (iG > i7 - i9 || iG <= 0) {
            return new String(d(iG), C3135b.f21757a);
        }
        String str = new String(this.f21699a, i9, iG, C3135b.f21757a);
        this.f21703e += iG;
        return str;
    }

    public int j() throws C3136c {
        if (this.f21703e == this.f21701c) {
            this.f21704f = 0;
            return 0;
        }
        int iG = g();
        this.f21704f = iG;
        if (iG != 0) {
            return iG;
        }
        throw new C3136c("Protocol message contained an invalid tag (zero).");
    }

    public final void k() {
        int i7 = this.f21701c + this.f21702d;
        this.f21701c = i7;
        int i9 = this.f21705g;
        if (i7 <= i9) {
            this.f21702d = 0;
            return;
        }
        int i10 = i7 - i9;
        this.f21702d = i10;
        this.f21701c = i7 - i10;
    }

    public void a(int i7) {
        if (this.f21704f != i7) {
            throw new C3136c("Protocol message end-group tag did not match expected tag.");
        }
    }

    public int b(int i7) throws C3136c {
        if (i7 < 0) {
            throw C3136c.a();
        }
        int i9 = i7 + this.f21703e;
        int i10 = this.f21705g;
        if (i9 > i10) {
            throw C3136c.b();
        }
        this.f21705g = i9;
        k();
        return i10;
    }

    public byte[] d(int i7) throws C3136c {
        if (i7 < 0) {
            throw C3136c.a();
        }
        int i9 = this.f21703e;
        int i10 = i9 + i7;
        int i11 = this.f21705g;
        if (i10 > i11) {
            g(i11 - i9);
            throw C3136c.b();
        }
        if (i7 > this.f21701c - i9) {
            throw C3136c.b();
        }
        byte[] bArr = new byte[i7];
        System.arraycopy(this.f21699a, i9, bArr, 0, i7);
        this.f21703e += i7;
        return bArr;
    }

    public void e(int i7) {
        int i9 = this.f21703e;
        int i10 = this.f21700b;
        if (i7 > i9 - i10) {
            StringBuilder sbQ = AbstractC3879d.q(i7, "Position ", " is beyond current ");
            sbQ.append(this.f21703e - this.f21700b);
            throw new IllegalArgumentException(sbQ.toString());
        }
        if (i7 < 0) {
            throw new IllegalArgumentException(AbstractC3879d.k(i7, "Bad position "));
        }
        this.f21703e = i10 + i7;
    }

    public boolean f(int i7) throws C3136c {
        int iJ;
        int i9 = i7 & 7;
        if (i9 == 0) {
            g();
            return true;
        }
        if (i9 == 1) {
            f();
            return true;
        }
        if (i9 == 2) {
            g(g());
            return true;
        }
        if (i9 != 3) {
            if (i9 == 4) {
                return false;
            }
            if (i9 != 5) {
                throw new C3136c("Protocol message tag had invalid wire type.");
            }
            e();
            return true;
        }
        do {
            iJ = j();
            if (iJ == 0) {
                break;
            }
        } while (f(iJ));
        a(((i7 >>> 3) << 3) | 4);
        return true;
    }

    public int g() throws C3136c {
        int i7;
        byte bD = d();
        if (bD >= 0) {
            return bD;
        }
        int i9 = bD & ByteCompanionObject.MAX_VALUE;
        byte bD2 = d();
        if (bD2 >= 0) {
            i7 = bD2 << 7;
        } else {
            i9 |= (bD2 & ByteCompanionObject.MAX_VALUE) << 7;
            byte bD3 = d();
            if (bD3 >= 0) {
                i7 = bD3 << 14;
            } else {
                i9 |= (bD3 & ByteCompanionObject.MAX_VALUE) << 14;
                byte bD4 = d();
                if (bD4 < 0) {
                    int i10 = i9 | ((bD4 & ByteCompanionObject.MAX_VALUE) << 21);
                    byte bD5 = d();
                    int i11 = i10 | (bD5 << 28);
                    if (bD5 >= 0) {
                        return i11;
                    }
                    for (int i12 = 0; i12 < 5; i12++) {
                        if (d() >= 0) {
                            return i11;
                        }
                    }
                    throw new C3136c("CodedInputStream encountered a malformed varint.");
                }
                i7 = bD4 << 21;
            }
        }
        return i9 | i7;
    }

    public void a(AbstractC3138e abstractC3138e) throws C3136c {
        int iG = g();
        if (this.f21706h < this.f21707i) {
            int iB = b(iG);
            this.f21706h++;
            abstractC3138e.a(this);
            a(0);
            this.f21706h--;
            this.f21705g = iB;
            k();
            return;
        }
        throw new C3136c("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
    }

    public boolean c() {
        return g() != 0;
    }
}
