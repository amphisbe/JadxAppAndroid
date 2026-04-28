package nb;

import M4.l;
import com.kuaishou.weapon.p0.t;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import kotlin.jvm.internal.Intrinsics;
import w1.AbstractC4549a;

/* JADX INFO: renamed from: nb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4088a implements Comparable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f35201b = new g(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f35202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f35203d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f35204a;

    static {
        int i7 = b.f35205a;
        f35202c = l.g(4611686018427387903L);
        f35203d = l.g(-4611686018427387903L);
    }

    public static final long a(long j, long j9) {
        long j10 = TTVideoEngineInterface.PLAYER_TIME_BASE;
        long j11 = j9 / j10;
        long j12 = j + j11;
        if (-4611686018426L > j12 || j12 >= 4611686018427L) {
            return l.g(S3.b.j(j12, -4611686018427387903L, 4611686018427387903L));
        }
        return l.i((j12 * j10) + (j9 - (j11 * j10)));
    }

    public static final void b(StringBuilder sb2, int i7, int i9, int i10, String str, boolean z3) {
        CharSequence charSequenceSubSequence;
        sb2.append(i7);
        if (i9 != 0) {
            sb2.append('.');
            String strValueOf = String.valueOf(i9);
            Intrinsics.checkNotNullParameter(strValueOf, "<this>");
            Intrinsics.checkNotNullParameter(strValueOf, "<this>");
            if (i10 < 0) {
                throw new IllegalArgumentException(AbstractC4549a.e(i10, "Desired length ", " is less than zero."));
            }
            if (i10 <= strValueOf.length()) {
                charSequenceSubSequence = strValueOf.subSequence(0, strValueOf.length());
            } else {
                StringBuilder sb3 = new StringBuilder(i10);
                int length = i10 - strValueOf.length();
                int i11 = 1;
                if (1 <= length) {
                    while (true) {
                        sb3.append('0');
                        if (i11 == length) {
                            break;
                        } else {
                            i11++;
                        }
                    }
                }
                sb3.append((CharSequence) strValueOf);
                charSequenceSubSequence = sb3;
            }
            String string = charSequenceSubSequence.toString();
            int i12 = -1;
            int length2 = string.length() - 1;
            if (length2 >= 0) {
                while (true) {
                    int i13 = length2 - 1;
                    if (string.charAt(length2) != '0') {
                        i12 = length2;
                        break;
                    } else if (i13 < 0) {
                        break;
                    } else {
                        length2 = i13;
                    }
                }
            }
            int i14 = i12 + 1;
            if (z3 || i14 >= 3) {
                sb2.append((CharSequence) string, 0, ((i12 + 3) / 3) * 3);
                Intrinsics.checkNotNullExpressionValue(sb2, "append(...)");
            } else {
                sb2.append((CharSequence) string, 0, i14);
                Intrinsics.checkNotNullExpressionValue(sb2, "append(...)");
            }
        }
        sb2.append(str);
    }

    public static int c(long j, long j9) {
        long j10 = j ^ j9;
        if (j10 < 0 || (((int) j10) & 1) == 0) {
            return Intrinsics.compare(j, j9);
        }
        int i7 = (((int) j) & 1) - (((int) j9) & 1);
        return j < 0 ? -i7 : i7;
    }

    public static final long d(long j) {
        return ((((int) j) & 1) != 1 || f(j)) ? i(j, c.f35207c) : j >> 1;
    }

    public static final int e(long j) {
        if (f(j)) {
            return 0;
        }
        return (int) ((((int) j) & 1) == 1 ? ((j >> 1) % ((long) 1000)) * ((long) TTVideoEngineInterface.PLAYER_TIME_BASE) : (j >> 1) % ((long) 1000000000));
    }

    public static final boolean f(long j) {
        return j == f35202c || j == f35203d;
    }

    public static final long g(long j, long j9) {
        if (f(j)) {
            if (!f(j9) || (j9 ^ j) >= 0) {
                return j;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (f(j9)) {
            return j9;
        }
        int i7 = ((int) j) & 1;
        if (i7 != (((int) j9) & 1)) {
            return i7 == 1 ? a(j >> 1, j9 >> 1) : a(j9 >> 1, j >> 1);
        }
        long j10 = (j >> 1) + (j9 >> 1);
        return i7 == 0 ? (-4611686018426999999L > j10 || j10 >= 4611686018427000000L) ? l.g(j10 / ((long) TTVideoEngineInterface.PLAYER_TIME_BASE)) : l.i(j10) : l.h(j10);
    }

    public static final double h(long j, c unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (j == f35202c) {
            return Double.POSITIVE_INFINITY;
        }
        if (j == f35203d) {
            return Double.NEGATIVE_INFINITY;
        }
        return P4.f.l(j >> 1, (((int) j) & 1) == 0 ? c.f35206b : c.f35207c, unit);
    }

    public static final long i(long j, c unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (j == f35202c) {
            return Long.MAX_VALUE;
        }
        if (j == f35203d) {
            return Long.MIN_VALUE;
        }
        return P4.f.m(j >> 1, (((int) j) & 1) == 0 ? c.f35206b : c.f35207c, unit);
    }

    public static final long j(long j) {
        long j9 = ((-(j >> 1)) << 1) + ((long) (((int) j) & 1));
        int i7 = b.f35205a;
        return j9;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return c(this.f35204a, ((C4088a) obj).f35204a);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C4088a) {
            return this.f35204a == ((C4088a) obj).f35204a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f35204a);
    }

    public final String toString() {
        int i7;
        long j = this.f35204a;
        if (j == 0) {
            return "0s";
        }
        if (j == f35202c) {
            return "Infinity";
        }
        if (j == f35203d) {
            return "-Infinity";
        }
        boolean z3 = j < 0;
        StringBuilder sb2 = new StringBuilder();
        if (z3) {
            sb2.append('-');
        }
        if (j < 0) {
            j = j(j);
        }
        long jI = i(j, c.f35211g);
        int i9 = f(j) ? 0 : (int) (i(j, c.f35210f) % ((long) 24));
        int i10 = f(j) ? 0 : (int) (i(j, c.f35209e) % ((long) 60));
        int i11 = f(j) ? 0 : (int) (i(j, c.f35208d) % ((long) 60));
        int iE = e(j);
        boolean z7 = jI != 0;
        boolean z10 = i9 != 0;
        boolean z11 = i10 != 0;
        boolean z12 = (i11 == 0 && iE == 0) ? false : true;
        if (z7) {
            sb2.append(jI);
            sb2.append('d');
            i7 = 1;
        } else {
            i7 = 0;
        }
        if (z10 || (z7 && (z11 || z12))) {
            int i12 = i7 + 1;
            if (i7 > 0) {
                sb2.append(' ');
            }
            sb2.append(i9);
            sb2.append('h');
            i7 = i12;
        }
        if (z11 || (z12 && (z10 || z7))) {
            int i13 = i7 + 1;
            if (i7 > 0) {
                sb2.append(' ');
            }
            sb2.append(i10);
            sb2.append('m');
            i7 = i13;
        }
        if (z12) {
            int i14 = i7 + 1;
            if (i7 > 0) {
                sb2.append(' ');
            }
            if (i11 != 0 || z7 || z10 || z11) {
                b(sb2, i11, iE, 9, t.f21490g, false);
            } else if (iE >= 1000000) {
                b(sb2, iE / TTVideoEngineInterface.PLAYER_TIME_BASE, iE % TTVideoEngineInterface.PLAYER_TIME_BASE, 6, "ms", false);
            } else if (iE >= 1000) {
                b(sb2, iE / 1000, iE % 1000, 3, "us", false);
            } else {
                sb2.append(iE);
                sb2.append("ns");
            }
            i7 = i14;
        }
        if (z3 && i7 > 1) {
            sb2.insert(1, '(').append(')');
        }
        return sb2.toString();
    }
}
