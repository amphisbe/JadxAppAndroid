package E9;

import m.AbstractC3879d;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g f2394f = new g(k.f2403a, 0, 1, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f2395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2399e;

    public g(a aVar, int i7, int i9, int i10) {
        this(aVar, i7, i9, 1 << (i10 & 3), i10 >> 2);
    }

    public final c a() {
        int i7 = this.f2399e;
        if (i7 != 25 && i7 != 5) {
            return c.f2388e;
        }
        int i9 = this.f2396b;
        int i10 = this.f2397c;
        a aVar = this.f2395a;
        return new c(k.a(i9, i10, aVar), this.f2398d, aVar);
    }

    public final boolean b() {
        return this.f2399e == 26 ? this.f2395a.f2375a[this.f2396b] != 0 : h() != 0;
    }

    public final double c() {
        int i7 = this.f2397c;
        int i9 = this.f2396b;
        a aVar = this.f2395a;
        int i10 = this.f2399e;
        if (i10 == 3) {
            return k.b(i9, i7, aVar);
        }
        if (i10 == 1) {
            return (int) k.e(i9, i7, aVar);
        }
        if (i10 != 2) {
            if (i10 == 5) {
                return Double.parseDouble(g());
            }
            int i11 = this.f2398d;
            if (i10 == 6) {
                return (int) k.e(k.a(i9, i7, aVar), i11, aVar);
            }
            if (i10 == 7) {
                return k.f(k.a(i9, i7, aVar), i11, aVar);
            }
            if (i10 == 8) {
                return k.b(k.a(i9, i7, aVar), i11, aVar);
            }
            if (i10 == 10) {
                return i().f2400d;
            }
            if (i10 != 26) {
                return 0.0d;
            }
        }
        return k.f(i9, i7, aVar);
    }

    public final int d() {
        int i7 = this.f2396b;
        a aVar = this.f2395a;
        int i9 = this.f2397c;
        int i10 = this.f2399e;
        if (i10 == 1) {
            return (int) k.e(i7, i9, aVar);
        }
        if (i10 == 2) {
            return (int) k.f(i7, i9, aVar);
        }
        if (i10 == 3) {
            return (int) k.b(i7, i9, aVar);
        }
        if (i10 == 5) {
            return Integer.parseInt(g());
        }
        int i11 = this.f2398d;
        if (i10 == 6) {
            return (int) k.e(k.a(i7, i9, aVar), i11, aVar);
        }
        if (i10 == 7) {
            return (int) k.f(k.a(i7, i9, aVar), i9, aVar);
        }
        if (i10 == 8) {
            return (int) k.b(k.a(i7, i9, aVar), i11, aVar);
        }
        if (i10 == 10) {
            return i().f2400d;
        }
        if (i10 != 26) {
            return 0;
        }
        return (int) k.e(i7, i9, aVar);
    }

    public final long e() {
        double dB;
        int i7 = this.f2396b;
        a aVar = this.f2395a;
        int i9 = this.f2397c;
        int i10 = this.f2399e;
        if (i10 == 1) {
            return k.e(i7, i9, aVar);
        }
        if (i10 == 2) {
            return k.f(i7, i9, aVar);
        }
        if (i10 == 3) {
            dB = k.b(i7, i9, aVar);
        } else {
            if (i10 == 5) {
                try {
                    return Long.parseLong(g());
                } catch (NumberFormatException unused) {
                    return 0L;
                }
            }
            int i11 = this.f2398d;
            if (i10 == 6) {
                return k.e(k.a(i7, i9, aVar), i11, aVar);
            }
            if (i10 == 7) {
                return k.f(k.a(i7, i9, aVar), i9, aVar);
            }
            if (i10 != 8) {
                if (i10 == 10) {
                    return i().f2400d;
                }
                if (i10 != 26) {
                    return 0L;
                }
                return (int) k.e(i7, i9, aVar);
            }
            dB = k.b(k.a(i7, i9, aVar), i11, aVar);
        }
        return (long) dB;
    }

    public final e f() {
        if (this.f2399e != 9) {
            return e.f2390f;
        }
        int i7 = this.f2396b;
        int i9 = this.f2397c;
        a aVar = this.f2395a;
        return new e(k.a(i7, i9, aVar), this.f2398d, aVar);
    }

    public final String g() {
        int i7 = this.f2399e;
        boolean z3 = i7 == 5;
        int i9 = this.f2398d;
        int i10 = this.f2396b;
        a aVar = this.f2395a;
        if (z3) {
            int iA = k.a(i10, this.f2397c, aVar);
            return aVar.c(iA, (int) k.f(iA - i9, i9, aVar));
        }
        if (i7 != 4) {
            return "";
        }
        int iA2 = k.a(i10, i9, aVar);
        int i11 = iA2;
        while (aVar.f2375a[i11] != 0) {
            i11++;
        }
        return aVar.c(iA2, i11 - iA2);
    }

    public final long h() {
        int i7 = this.f2396b;
        a aVar = this.f2395a;
        int i9 = this.f2397c;
        int i10 = this.f2399e;
        if (i10 == 2) {
            return k.f(i7, i9, aVar);
        }
        if (i10 == 1) {
            return k.e(i7, i9, aVar);
        }
        if (i10 == 3) {
            return (long) k.b(i7, i9, aVar);
        }
        if (i10 == 10) {
            return i().f2400d;
        }
        if (i10 == 26) {
            return (int) k.e(i7, i9, aVar);
        }
        if (i10 == 5) {
            return Long.parseLong(g());
        }
        int i11 = this.f2398d;
        if (i10 == 6) {
            return k.e(k.a(i7, i9, aVar), i11, aVar);
        }
        if (i10 == 7) {
            return k.f(k.a(i7, i9, aVar), i11, aVar);
        }
        if (i10 != 8) {
            return 0L;
        }
        return (long) k.b(k.a(i7, i9, aVar), i9, aVar);
    }

    public final j i() {
        boolean zJ = j();
        int i7 = this.f2398d;
        int i9 = this.f2397c;
        int i10 = this.f2396b;
        a aVar = this.f2395a;
        if (zJ) {
            return new j(k.a(i10, i9, aVar), i7, aVar);
        }
        int i11 = this.f2399e;
        return i11 == 15 ? new i(aVar, k.a(i10, i9, aVar), i7, 4) : ((i11 < 11 || i11 > 15) && i11 != 36) ? j.f2402e : new i(aVar, k.a(i10, i9, aVar), i7, i11 - 10);
    }

    public final boolean j() {
        int i7 = this.f2399e;
        return i7 == 10 || i7 == 9;
    }

    public final StringBuilder k(StringBuilder sb2) {
        d dVar;
        int i7 = this.f2399e;
        if (i7 != 36) {
            switch (i7) {
                case 0:
                    sb2.append("null");
                    return sb2;
                case 1:
                case 6:
                    sb2.append(e());
                    return sb2;
                case 2:
                case 7:
                    sb2.append(h());
                    return sb2;
                case 3:
                case 8:
                    sb2.append(c());
                    return sb2;
                case 4:
                    if (i7 == 4) {
                        a aVar = this.f2395a;
                        dVar = new d(k.a(this.f2396b, this.f2397c, aVar), this.f2398d, aVar);
                    } else {
                        dVar = d.f2389d;
                    }
                    sb2.append('\"');
                    dVar.a(sb2);
                    sb2.append('\"');
                    return sb2;
                case 5:
                    sb2.append('\"');
                    sb2.append(g());
                    sb2.append('\"');
                    return sb2;
                case 9:
                    f().a(sb2);
                    return sb2;
                case 10:
                    i().a(sb2);
                    return sb2;
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                    break;
                case 16:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                    throw new A0.f(AbstractC3879d.k(i7, "not_implemented:"));
                case 25:
                    a().a(sb2);
                    return sb2;
                case 26:
                    sb2.append(b());
                    return sb2;
                default:
                    return sb2;
            }
        }
        sb2.append(i());
        return sb2;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        k(sb2);
        return sb2.toString();
    }

    public g(a aVar, int i7, int i9, int i10, int i11) {
        this.f2395a = aVar;
        this.f2396b = i7;
        this.f2397c = i9;
        this.f2398d = i10;
        this.f2399e = i11;
    }
}
