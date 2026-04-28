package com.kuaishou.weapon.p0;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.UnsupportedEncodingException;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f21156a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f21157b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f21158c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f21159d = 4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f21160e = 8;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f21161f = 16;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ boolean f21162g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Pattern f21163h = Pattern.compile("^([A-Za-z0-9+/]{4})*([A-Za-z0-9+/]{4}|[A-Za-z0-9+/]{3}=|[A-Za-z0-9+/]{2}==)$");

    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte[] f21164a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f21165b;

        public abstract int a(int i7);

        public abstract boolean a(byte[] bArr, int i7, int i9, boolean z3);
    }

    public static class b extends a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int[] f21166c = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int[] f21167d = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f21168e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f21169f = -2;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f21170g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f21171h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int[] f21172i;

        public b(int i7, byte[] bArr) {
            this.f21164a = bArr;
            this.f21172i = (i7 & 8) == 0 ? f21166c : f21167d;
            this.f21170g = 0;
            this.f21171h = 0;
        }

        @Override // com.kuaishou.weapon.p0.c.a
        public int a(int i7) {
            return Z1.a.A(i7, 3, 4, 10);
        }

        @Override // com.kuaishou.weapon.p0.c.a
        public boolean a(byte[] bArr, int i7, int i9, boolean z3) {
            int i10 = this.f21170g;
            if (i10 == 6) {
                return false;
            }
            int i11 = i9 + i7;
            int i12 = this.f21171h;
            byte[] bArr2 = this.f21164a;
            int[] iArr = this.f21172i;
            int i13 = 0;
            int i14 = i12;
            int i15 = i10;
            int i16 = i7;
            while (i16 < i11) {
                if (i15 == 0) {
                    while (true) {
                        int i17 = i16 + 4;
                        if (i17 > i11 || (i14 = (iArr[bArr[i16] & 255] << 18) | (iArr[bArr[i16 + 1] & 255] << 12) | (iArr[bArr[i16 + 2] & 255] << 6) | iArr[bArr[i16 + 3] & 255]) < 0) {
                            break;
                        }
                        bArr2[i13 + 2] = (byte) i14;
                        bArr2[i13 + 1] = (byte) (i14 >> 8);
                        bArr2[i13] = (byte) (i14 >> 16);
                        i13 += 3;
                        i16 = i17;
                    }
                    if (i16 >= i11) {
                        break;
                    }
                }
                int i18 = i16 + 1;
                int i19 = iArr[bArr[i16] & 255];
                if (i15 != 0) {
                    if (i15 == 1) {
                        if (i19 < 0) {
                            if (i19 != -1) {
                                this.f21170g = 6;
                                return false;
                            }
                        }
                        i19 |= i14 << 6;
                    } else if (i15 == 2) {
                        if (i19 < 0) {
                            if (i19 == -2) {
                                bArr2[i13] = (byte) (i14 >> 4);
                                i13++;
                                i15 = 4;
                            } else if (i19 != -1) {
                                this.f21170g = 6;
                                return false;
                            }
                        }
                        i19 |= i14 << 6;
                    } else if (i15 != 3) {
                        if (i15 != 4) {
                            if (i15 == 5 && i19 != -1) {
                                this.f21170g = 6;
                                return false;
                            }
                        } else if (i19 == -2) {
                            i15++;
                        } else if (i19 != -1) {
                            this.f21170g = 6;
                            return false;
                        }
                    } else if (i19 >= 0) {
                        int i20 = i19 | (i14 << 6);
                        bArr2[i13 + 2] = (byte) i20;
                        bArr2[i13 + 1] = (byte) (i20 >> 8);
                        bArr2[i13] = (byte) (i20 >> 16);
                        i13 += 3;
                        i14 = i20;
                        i15 = 0;
                    } else if (i19 == -2) {
                        bArr2[i13 + 1] = (byte) (i14 >> 2);
                        bArr2[i13] = (byte) (i14 >> 10);
                        i13 += 2;
                        i15 = 5;
                    } else if (i19 != -1) {
                        this.f21170g = 6;
                        return false;
                    }
                    i15++;
                    i14 = i19;
                } else if (i19 >= 0) {
                    i15++;
                    i14 = i19;
                } else if (i19 != -1) {
                    this.f21170g = 6;
                    return false;
                }
                i16 = i18;
            }
            if (!z3) {
                this.f21170g = i15;
                this.f21171h = i14;
            } else {
                if (i15 == 1) {
                    this.f21170g = 6;
                    return false;
                }
                if (i15 == 2) {
                    bArr2[i13] = (byte) (i14 >> 4);
                    i13++;
                } else if (i15 == 3) {
                    int i21 = i13 + 1;
                    bArr2[i13] = (byte) (i14 >> 10);
                    i13 += 2;
                    bArr2[i21] = (byte) (i14 >> 2);
                } else if (i15 == 4) {
                    this.f21170g = 6;
                    return false;
                }
                this.f21170g = i15;
            }
            this.f21165b = i13;
            return true;
        }
    }

    /* JADX INFO: renamed from: com.kuaishou.weapon.p0.c$c, reason: collision with other inner class name */
    public static class C0192c extends a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f21173c = 19;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final /* synthetic */ boolean f21174h = true;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final byte[] f21175i = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
        public static final byte[] j = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f21176d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f21177e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f21178f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f21179g;
        public final byte[] k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f21180l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final byte[] f21181m;

        public C0192c(int i7, byte[] bArr) {
            this.f21164a = bArr;
            this.f21177e = (i7 & 1) == 0;
            boolean z3 = (i7 & 2) == 0;
            this.f21178f = z3;
            this.f21179g = (i7 & 4) != 0;
            this.f21181m = (i7 & 8) == 0 ? f21175i : j;
            this.k = new byte[2];
            this.f21176d = 0;
            this.f21180l = z3 ? 19 : -1;
        }

        @Override // com.kuaishou.weapon.p0.c.a
        public int a(int i7) {
            return Z1.a.A(i7, 8, 5, 10);
        }

        /* JADX WARN: Removed duplicated region for block: B:100:0x00e6 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:12:0x0050  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0094  */
        /* JADX WARN: Removed duplicated region for block: B:81:0x01c0  */
        /* JADX WARN: Removed duplicated region for block: B:87:0x01cd A[ADDED_TO_REGION] */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // com.kuaishou.weapon.p0.c.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean a(byte[] r19, int r20, int r21, boolean r22) {
            /*
                Method dump skipped, instruction units count: 515
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kuaishou.weapon.p0.c.C0192c.a(byte[], int, int, boolean):boolean");
        }
    }

    public static String a(byte[] bArr, String str) {
        try {
            return new String(c(bArr, 0), str);
        } catch (UnsupportedEncodingException e2) {
            throw new AssertionError(e2);
        }
    }

    public static String b(String str, int i7) {
        try {
            return new String(a(str.getBytes(), i7));
        } catch (Throwable unused) {
            return "";
        }
    }

    public static byte[] c(byte[] bArr, int i7) {
        try {
            return c(bArr, 0, bArr.length, i7);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean a(String str) {
        if (str != null) {
            try {
                if (!str.equals("")) {
                    return f21163h.matcher(str).matches();
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static String b(byte[] bArr, int i7) {
        try {
            return new String(c(bArr, i7), C.ASCII_NAME);
        } catch (UnsupportedEncodingException e2) {
            throw new AssertionError(e2);
        }
    }

    public static byte[] c(byte[] bArr, int i7, int i9, int i10) {
        C0192c c0192c = new C0192c(i10, null);
        int i11 = (i9 / 3) * 4;
        if (!c0192c.f21177e) {
            int i12 = i9 % 3;
            if (i12 == 1) {
                i11 += 2;
            } else if (i12 == 2) {
                i11 += 3;
            }
        } else if (i9 % 3 > 0) {
            i11 += 4;
        }
        if (c0192c.f21178f && i9 > 0) {
            i11 += (((i9 - 1) / 57) + 1) * (c0192c.f21179g ? 2 : 1);
        }
        c0192c.f21164a = new byte[i11];
        c0192c.a(bArr, i7, i9, true);
        if (f21162g || c0192c.f21165b == i11) {
            return c0192c.f21164a;
        }
        throw new AssertionError();
    }

    public static byte[] a(String str, int i7) {
        return a(str.getBytes(), i7);
    }

    public static String b(byte[] bArr, int i7, int i9, int i10) {
        try {
            return new String(c(bArr, i7, i9, i10), C.ASCII_NAME);
        } catch (Throwable th) {
            throw new AssertionError(th);
        }
    }

    public static byte[] a(byte[] bArr) {
        return a(bArr, 0, bArr.length, 0);
    }

    public static byte[] a(byte[] bArr, int i7) {
        return a(bArr, 0, bArr.length, i7);
    }

    public static byte[] a(byte[] bArr, int i7, int i9, int i10) {
        b bVar = new b(i10, new byte[(i9 * 3) / 4]);
        if (!bVar.a(bArr, i7, i9, true)) {
            throw new IllegalArgumentException("bad base-64");
        }
        int i11 = bVar.f21165b;
        byte[] bArr2 = bVar.f21164a;
        if (i11 == bArr2.length) {
            return bArr2;
        }
        byte[] bArr3 = new byte[i11];
        System.arraycopy(bArr2, 0, bArr3, 0, i11);
        return bArr3;
    }
}
