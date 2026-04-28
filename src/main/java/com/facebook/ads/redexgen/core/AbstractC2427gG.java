package com.facebook.ads.redexgen.core;

import com.applovin.sdk.AppLovinErrorCodes;
import java.util.Arrays;
import java.util.Formattable;
import java.util.MissingFormatArgumentException;
import java.util.UnknownFormatConversionException;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.gG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC2427gG {
    public static byte[] A00;
    public static String[] A01 = {"8Sd1qkECxTgChNdlguLEZkZWMegMfOE5", "eE6tYG5sq9M8IjBBtVPbkf6Vz6TlptaI", "QOK7QojphBw5FabNaFdniimN5leZGYDr", "7RC2mif7S53CKwDAOZDI7R724V8msIlw", "uAGCbL6a5SqKA6tsA4uR", "AhKYWwBlorMFpY7WjQZRM9a3PetGdW8", "8WuUCWPLRijzu2iy4u5OiIf4MXR0TAdJ", "jN3W5Bup4fcwVqh0edpT69G47IDoXIn2"};
    public static final Object[] A02;

    public static String A0G(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i7, i7 + i9);
        int i11 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A01[6].charAt(15) == 'n') {
                throw new RuntimeException();
            }
            A01[1] = "skGE7NcFmlK9UGwd3HQe5P1GOhX2S0Sv";
            if (i11 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] - i10) - 14);
            i11++;
        }
    }

    public static void A0L() {
        A00 = new byte[]{-117, 113, -35, -14, -7, -1, -10, -18, -86, -8, -7, -2, -86, -20, -17, -86, -8, -1, -10, -10, -86, -1, -8, -18, -17, -4, -86, -8, -7, -4, -9, -21, -10, -86, -19, -13, -4, -19, -1, -9, -3, -2, -21, -8, -19, -17, -3, -43, -36, -45, -45};
    }

    static {
        A0L();
        A02 = new Object[]{null};
    }

    public static int A00(String str) {
        return A0C(null, str, 0, null, null, null, null);
    }

    public static int A01(String str, int i7) {
        int length = str.length();
        char ch = 0;
        while (i7 < length) {
            int index = str.charAt(i7);
            if (index == 37) {
                int formatLen = A02(str, i7);
                if (formatLen == -100) {
                    int index2 = i7 + 1;
                    if (str.charAt(index2) == 37) {
                        i7++;
                        ch = 1;
                    } else {
                        int index3 = i7 + 2;
                        return index3;
                    }
                } else {
                    continue;
                }
            }
            i7++;
        }
        return ch != 0 ? AppLovinErrorCodes.UNABLE_TO_PRECACHE_IMAGE_RESOURCES : AppLovinErrorCodes.UNABLE_TO_PRECACHE_RESOURCES;
    }

    public static int A02(String str, int i7) {
        int i9 = i7 + 1;
        int nextIndex = str.length();
        if (nextIndex > i9) {
            char cCharAt = str.charAt(i9);
            if (cCharAt == 's' || cCharAt == 'd') {
                return -100;
            }
            char nextChar = A01[6].charAt(15);
            if (nextChar == 'n') {
                throw new RuntimeException();
            }
            A01[1] = "DuYzmbbLi8NR0v6nZg86VBAdA9cmFFLr";
            if (cCharAt == '%') {
                return -100;
            }
            return -101;
        }
        return -101;
    }

    public static int A03(@Nullable String str, @Nullable int i7, @Nullable Object obj, @Nullable Object obj2, @Nullable Object obj3, Object obj4, Object[] objArr) {
        switch (i7) {
            case 0:
                return A00(str);
            case 1:
                return A04(str, obj);
            case 2:
                return A05(str, obj, obj2);
            case 3:
                return A06(str, obj, obj2, obj3);
            case 4:
                return A07(str, obj, obj2, obj3, obj4);
            default:
                return A08(str, objArr);
        }
    }

    public static int A04(@Nullable String str, Object obj) {
        return A0C(null, str, 1, obj, null, null, null);
    }

    public static int A05(@Nullable String str, @Nullable Object obj, Object obj2) {
        return A0C(null, str, 2, obj, obj2, null, null);
    }

    public static int A06(@Nullable String str, @Nullable Object obj, @Nullable Object obj2, Object obj3) {
        return A0C(null, str, 3, obj, obj2, obj3, null);
    }

    public static int A07(@Nullable String str, @Nullable Object obj, @Nullable Object obj2, @Nullable Object obj3, Object obj4) {
        return A0C(null, str, 4, obj, obj2, obj3, obj4);
    }

    public static int A08(@Nullable String str, Object[] objArr) {
        return A0F(null, str, objArr);
    }

    public static int A09(@Nullable StringBuilder sb2, @Nullable Object obj) {
        int i7 = 0;
        if (obj == null) {
            String strA0G = A0G(47, 4, 89);
            if (sb2 == null) {
                int length = strA0G.length();
                i7 = 0 + length;
            } else {
                sb2.append(strA0G);
            }
        } else {
            boolean z3 = obj instanceof Integer;
            if (A01[1].charAt(0) != 'K') {
                A01[6] = "qj7fRfmIIB6kzsQFMAkTgCFneI3s8jGM";
                if (z3) {
                    if (sb2 == null) {
                        i7 = 0 + 11;
                    } else if (A01[6].charAt(15) != 'n') {
                        A01[6] = "O4ypdRTgmt7luw9ydfRW3B9AFY3tOHa9";
                        int length2 = ((Number) obj).intValue();
                        sb2.append(length2);
                    } else {
                        int length3 = ((Number) obj).intValue();
                        sb2.append(length3);
                    }
                } else if (obj instanceof Short) {
                    if (sb2 == null) {
                        i7 = 0 + 6;
                    } else {
                        int length4 = ((Number) obj).intValue();
                        sb2.append(length4);
                    }
                } else {
                    boolean z7 = obj instanceof Byte;
                    if (A01[4].length() != 19) {
                        String[] strArr = A01;
                        strArr[3] = "csKQFPsvsd8Y7y0GZsslTGMfIZRxrswf";
                        strArr[2] = "wF53Kmv7ZDAYUPjR0E2wAbKHzATsDJ47";
                        if (z7) {
                            if (sb2 == null) {
                                i7 = 0 + 4;
                            } else {
                                int length5 = ((Number) obj).intValue();
                                sb2.append(length5);
                            }
                        } else if (obj instanceof Long) {
                            if (sb2 == null) {
                                i7 = 0 + 20;
                            } else {
                                sb2.append(((Long) obj).longValue());
                            }
                        } else {
                            if (sb2 == null) {
                                return -1;
                            }
                            throw new AssertionError();
                        }
                    }
                }
            }
            throw new RuntimeException();
        }
        if (sb2 == null) {
            return i7;
        }
        return -3;
    }

    public static int A0A(@Nullable StringBuilder sb2, @Nullable Object obj) {
        if (obj instanceof Formattable) {
            if (sb2 == null) {
                return -1;
            }
            throw new AssertionError();
        }
        String string = null;
        if (obj instanceof String) {
            string = (String) obj;
        } else if (obj != null) {
            string = obj.toString();
        }
        if (string == null) {
            string = A0G(47, 4, 89);
        }
        if (sb2 == null) {
            return string.length();
        }
        sb2.append(string);
        return -3;
    }

    public static int A0B(@Nullable StringBuilder sb2, String str, int i7, int i9, boolean z3) {
        int length = str.length();
        int i10 = 0;
        while (i7 < length) {
            char cCharAt = str.charAt(i7);
            if (cCharAt == '%') {
                int formatLen = i7 + 1;
                if (length > formatLen) {
                    int formatLen2 = i7 + 1;
                    if (str.charAt(formatLen2) == 37) {
                        i7++;
                    }
                }
                if (!z3) {
                    throw new AssertionError();
                }
                int index = A01[6].charAt(15);
                if (index == 110) {
                    throw new RuntimeException();
                }
                A01[1] = "fVpeC838v4d09FxkUxUgJ6CBFHJaQPQZ";
                return -1;
            }
            if (sb2 == null) {
                i10++;
            } else {
                sb2.append(cCharAt);
            }
            i7++;
        }
        if (z3) {
            return i9 + i10;
        }
        return -3;
    }

    public static int A0C(@Nullable StringBuilder sb2, @Nullable String str, @Nullable int i7, @Nullable Object obj, @Nullable Object obj2, Object obj3, Object obj4) {
        int i9;
        int iA01 = 0;
        int i10 = 0;
        boolean z3 = sb2 == null;
        int i11 = i7 == 0 ? -1 : 0;
        int length = A01[4].length();
        if (length == 19) {
            throw new RuntimeException();
        }
        A01[7] = "8ynbtcYvJcGQo99l12TWemlAPLQxISIP";
        int segIdx = i11;
        while (true) {
            if (segIdx < i7) {
                int argIdx = segIdx;
                int iA0D = A0D(sb2, str, iA01, obj, obj2, obj3, obj4, argIdx);
                if (iA0D == -1) {
                    return -1;
                }
                if (z3) {
                    i10 += iA0D;
                }
                iA01 = A01(str, iA01);
                if (segIdx == i11) {
                    i9 = AppLovinErrorCodes.UNABLE_TO_PRECACHE_RESOURCES;
                    if (iA01 == -200 && z3) {
                        return -2;
                    }
                } else {
                    i9 = AppLovinErrorCodes.UNABLE_TO_PRECACHE_RESOURCES;
                }
                if (iA01 < 0) {
                    break;
                }
                segIdx++;
            } else {
                i9 = AppLovinErrorCodes.UNABLE_TO_PRECACHE_RESOURCES;
                break;
            }
        }
        if (iA01 == i9 || iA01 == -201) {
            if (z3) {
                return i10;
            }
            return -3;
        }
        return A0B(sb2, str, iA01, i10, z3);
    }

    public static int A0D(@Nullable StringBuilder sb2, @Nullable String str, @Nullable int i7, @Nullable Object obj, @Nullable Object obj2, Object obj3, Object obj4, int i9) {
        switch (i9) {
            case -1:
                return A0E(sb2, str, i7, null, false);
            case 0:
                return A0E(sb2, str, i7, obj, true);
            case 1:
                return A0E(sb2, str, i7, obj2, true);
            case 2:
                int iA0E = A0E(sb2, str, i7, obj3, true);
                if (A01[1].charAt(0) == 'K') {
                    throw new RuntimeException();
                }
                A01[1] = "lLENtgmJN01kc6wViYFGzWwEkJhXf84x";
                return iA0E;
            case 3:
                return A0E(sb2, str, i7, obj4, true);
            default:
                throw new AssertionError();
        }
    }

    public static int A0E(@Nullable StringBuilder sb2, @Nullable String str, int i7, Object obj, boolean z3) {
        int index;
        int length = str.length();
        int i9 = 0;
        while (i7 < length) {
            char cCharAt = str.charAt(i7);
            if (cCharAt == '%') {
                if (A02(str, i7) != -100) {
                    return -1;
                }
                int index2 = i7 + 1;
                int length2 = str.charAt(index2);
                if (!z3 && length2 != 37) {
                    return -1;
                }
                int formatLen = 1;
                if (length2 == 115) {
                    index = A0A(sb2, obj);
                } else if (length2 == 100) {
                    index = A09(sb2, obj);
                } else if (length2 == 37) {
                    formatLen = 0;
                    if (sb2 != null) {
                        sb2.append('%');
                    }
                    index = 1;
                    i7++;
                } else {
                    index = -1;
                }
                if (index == -1) {
                    return -1;
                }
                if (sb2 == null) {
                    i9 += index;
                }
                if (formatLen != 0) {
                    break;
                }
            } else if (sb2 == null) {
                i9++;
            } else {
                sb2.append(cCharAt);
            }
            i7++;
        }
        if (sb2 == null) {
            return i9;
        }
        return -3;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int A0F(@javax.annotation.Nullable java.lang.StringBuilder r11, @javax.annotation.Nullable java.lang.String r12, java.lang.Object... r13) {
        /*
            r7 = 0
            r6 = 0
            r5 = 0
            if (r11 != 0) goto L50
            r4 = 1
        L6:
            r10 = 0
            if (r13 == 0) goto Lc
            int r0 = r13.length
            if (r0 != 0) goto L25
        Lc:
            java.lang.Object[] r13 = com.facebook.ads.redexgen.core.AbstractC2427gG.A02
            java.lang.String[] r1 = com.facebook.ads.redexgen.core.AbstractC2427gG.A01
            r0 = 0
            r1 = r1[r0]
            r0 = 8
            char r1 = r1.charAt(r0)
            r0 = 103(0x67, float:1.44E-43)
            if (r1 == r0) goto L60
            java.lang.String[] r2 = com.facebook.ads.redexgen.core.AbstractC2427gG.A01
            java.lang.String r1 = "FyR6wqN"
            r0 = 4
            r2[r0] = r1
            r10 = 1
        L25:
            r9 = 0
            int r8 = r13.length
        L27:
            r3 = -201(0xffffffffffffff37, float:NaN)
            r2 = -200(0xffffffffffffff38, float:NaN)
            if (r5 >= r8) goto L42
            r1 = r13[r5]
            r0 = r10 ^ 1
            int r1 = A0E(r11, r12, r7, r1, r0)
            r0 = -1
            if (r1 != r0) goto L39
            return r0
        L39:
            if (r4 == 0) goto L3c
            int r6 = r6 + r1
        L3c:
            int r7 = A01(r12, r7)
            if (r7 != r2) goto L48
        L42:
            if (r4 == 0) goto L52
            if (r9 != 0) goto L52
            r0 = -2
            return r0
        L48:
            if (r7 != r3) goto L4c
            r9 = 1
            goto L42
        L4c:
            r9 = 1
            int r5 = r5 + 1
            goto L27
        L50:
            r4 = 0
            goto L6
        L52:
            if (r7 == r2) goto L56
            if (r7 != r3) goto L5b
        L56:
            if (r4 == 0) goto L59
            return r6
        L59:
            r0 = -3
            return r0
        L5b:
            int r0 = A0B(r11, r12, r7, r6, r4)
            return r0
        L60:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.core.AbstractC2427gG.A0F(java.lang.StringBuilder, java.lang.String, java.lang.Object[]):int");
    }

    public static String A0H(@Nullable String str, @Nullable int i7, @Nullable Object obj, @Nullable Object obj2, @Nullable Object obj3, Object obj4, Object[] objArr) {
        switch (i7) {
            case 0:
                return A0K(str, new Object[0]);
            case 1:
                return A0K(str, obj);
            case 2:
                return A0K(str, obj, obj2);
            case 3:
                Object[] objArr2 = {obj, obj2, obj3};
                if (A01[6].charAt(15) == 'n') {
                    throw new RuntimeException();
                }
                A01[0] = "XCWvLacnK9ECASwOW0Hv8sDP0GvXvxfm";
                return A0K(str, objArr2);
            case 4:
                return A0K(str, obj, obj2, obj3, obj4);
            default:
                return A0K(str, objArr);
        }
    }

    public static String A0I(@Nullable String str, @Nullable int i7, @Nullable Object obj, @Nullable Object obj2, @Nullable Object obj3, Object obj4, Object[] objArr) {
        int iA03 = A03(str, i7, obj, obj2, obj3, obj4, objArr);
        if (iA03 == -1) {
            return A0H(str, i7, obj, obj2, obj3, obj4, objArr);
        }
        if (iA03 == -2) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder(iA03);
        if (i7 == -1) {
            A0F(sb2, str, objArr);
        } else {
            A0C(sb2, str, i7, obj, obj2, obj3, obj4);
        }
        return sb2.toString();
    }

    public static String A0J(@Nullable String str, Object obj) {
        return A0I(str, 1, obj, null, null, null, null);
    }

    public static String A0K(@Nullable String str, Object... objArr) {
        try {
            return String.format(null, str, (Object[]) AbstractC2436gP.A00(objArr, A0G(2, 45, 124)));
        } catch (MissingFormatArgumentException | UnknownFormatConversionException ex) {
            throw new RuntimeException(ex.getMessage() + A0G(0, 2, 67) + str);
        }
    }
}
