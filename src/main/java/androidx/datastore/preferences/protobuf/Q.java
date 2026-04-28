package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class Q implements a0 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int[] f9755o = new int[0];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Unsafe f9756p = q0.l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f9757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f9758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AbstractC0724a f9761e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f9762f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f9763g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f9764h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f9765i;
    public final int j;
    public final T k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final F f9766l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final i0 f9767m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final M f9768n;

    public Q(int[] iArr, Object[] objArr, int i7, int i9, AbstractC0724a abstractC0724a, boolean z3, int[] iArr2, int i10, int i11, T t10, F f5, i0 i0Var, C0736m c0736m, M m3) {
        this.f9757a = iArr;
        this.f9758b = objArr;
        this.f9759c = i7;
        this.f9760d = i9;
        this.f9762f = abstractC0724a instanceof AbstractC0743u;
        this.f9763g = z3;
        this.f9764h = iArr2;
        this.f9765i = i10;
        this.j = i11;
        this.k = t10;
        this.f9766l = f5;
        this.f9767m = i0Var;
        this.f9761e = abstractC0724a;
        this.f9768n = m3;
    }

    public static Field E(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("Field ", str, " for ");
            Z1.a.x(cls, sbK, " not found. Known fields are ");
            sbK.append(Arrays.toString(declaredFields));
            throw new RuntimeException(sbK.toString());
        }
    }

    public static int H(int i7) {
        return (i7 & 267386880) >>> 20;
    }

    public static void L(int i7, Object obj, I i9) throws IOException {
        if (!(obj instanceof String)) {
            i9.b(i7, (C0729f) obj);
        } else {
            ((C0732i) i9.f9744a).c0(i7, (String) obj);
        }
    }

    public static List p(AbstractC0724a abstractC0724a, long j) {
        return (List) q0.f9848c.i(abstractC0724a, j);
    }

    public static Q u(Z z3, T t10, F f5, i0 i0Var, C0736m c0736m, M m3) {
        if (z3 instanceof Z) {
            return v(z3, t10, f5, i0Var, c0736m, m3);
        }
        z3.getClass();
        throw new ClassCastException();
    }

    public static Q v(Z z3, T t10, F f5, i0 i0Var, C0736m c0736m, M m3) {
        int i7;
        int iCharAt;
        int iCharAt2;
        int i9;
        int i10;
        int i11;
        int i12;
        int[] iArr;
        int i13;
        int i14;
        char cCharAt;
        int i15;
        char cCharAt2;
        int i16;
        char cCharAt3;
        int i17;
        char cCharAt4;
        int i18;
        char cCharAt5;
        int i19;
        char cCharAt6;
        int i20;
        char cCharAt7;
        int i21;
        char cCharAt8;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        String str;
        char c5;
        int i30;
        int iObjectFieldOffset;
        int i31;
        int i32;
        int i33;
        Field fieldE;
        int i34;
        char cCharAt9;
        int i35;
        int i36;
        int i37;
        Field fieldE2;
        Field fieldE3;
        int i38;
        char cCharAt10;
        int i39;
        char cCharAt11;
        int i40;
        char cCharAt12;
        int i41;
        char cCharAt13;
        char cCharAt14;
        int i42 = 0;
        boolean z7 = z3.d() == 2;
        String strC = z3.c();
        int length = strC.length();
        int iCharAt3 = strC.charAt(0);
        if (iCharAt3 >= 55296) {
            int i43 = iCharAt3 & 8191;
            int i44 = 1;
            int i45 = 13;
            while (true) {
                i7 = i44 + 1;
                cCharAt14 = strC.charAt(i44);
                if (cCharAt14 < 55296) {
                    break;
                }
                i43 |= (cCharAt14 & 8191) << i45;
                i45 += 13;
                i44 = i7;
            }
            iCharAt3 = i43 | (cCharAt14 << i45);
        } else {
            i7 = 1;
        }
        int i46 = i7 + 1;
        int iCharAt4 = strC.charAt(i7);
        if (iCharAt4 >= 55296) {
            int i47 = iCharAt4 & 8191;
            int i48 = 13;
            while (true) {
                i41 = i46 + 1;
                cCharAt13 = strC.charAt(i46);
                if (cCharAt13 < 55296) {
                    break;
                }
                i47 |= (cCharAt13 & 8191) << i48;
                i48 += 13;
                i46 = i41;
            }
            iCharAt4 = i47 | (cCharAt13 << i48);
            i46 = i41;
        }
        if (iCharAt4 == 0) {
            i13 = 0;
            iCharAt = 0;
            iCharAt2 = 0;
            i12 = 0;
            i10 = 0;
            iArr = f9755o;
            i11 = 0;
        } else {
            int i49 = i46 + 1;
            int iCharAt5 = strC.charAt(i46);
            if (iCharAt5 >= 55296) {
                int i50 = iCharAt5 & 8191;
                int i51 = 13;
                while (true) {
                    i21 = i49 + 1;
                    cCharAt8 = strC.charAt(i49);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt8 & 8191) << i51;
                    i51 += 13;
                    i49 = i21;
                }
                iCharAt5 = i50 | (cCharAt8 << i51);
                i49 = i21;
            }
            int i52 = i49 + 1;
            int iCharAt6 = strC.charAt(i49);
            if (iCharAt6 >= 55296) {
                int i53 = iCharAt6 & 8191;
                int i54 = 13;
                while (true) {
                    i20 = i52 + 1;
                    cCharAt7 = strC.charAt(i52);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt7 & 8191) << i54;
                    i54 += 13;
                    i52 = i20;
                }
                iCharAt6 = i53 | (cCharAt7 << i54);
                i52 = i20;
            }
            int i55 = i52 + 1;
            iCharAt = strC.charAt(i52);
            if (iCharAt >= 55296) {
                int i56 = iCharAt & 8191;
                int i57 = 13;
                while (true) {
                    i19 = i55 + 1;
                    cCharAt6 = strC.charAt(i55);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt6 & 8191) << i57;
                    i57 += 13;
                    i55 = i19;
                }
                iCharAt = i56 | (cCharAt6 << i57);
                i55 = i19;
            }
            int i58 = i55 + 1;
            iCharAt2 = strC.charAt(i55);
            if (iCharAt2 >= 55296) {
                int i59 = iCharAt2 & 8191;
                int i60 = 13;
                while (true) {
                    i18 = i58 + 1;
                    cCharAt5 = strC.charAt(i58);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i59 |= (cCharAt5 & 8191) << i60;
                    i60 += 13;
                    i58 = i18;
                }
                iCharAt2 = i59 | (cCharAt5 << i60);
                i58 = i18;
            }
            int i61 = i58 + 1;
            int iCharAt7 = strC.charAt(i58);
            if (iCharAt7 >= 55296) {
                int i62 = iCharAt7 & 8191;
                int i63 = 13;
                while (true) {
                    i17 = i61 + 1;
                    cCharAt4 = strC.charAt(i61);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i62 |= (cCharAt4 & 8191) << i63;
                    i63 += 13;
                    i61 = i17;
                }
                iCharAt7 = i62 | (cCharAt4 << i63);
                i61 = i17;
            }
            int i64 = i61 + 1;
            int iCharAt8 = strC.charAt(i61);
            if (iCharAt8 >= 55296) {
                int i65 = iCharAt8 & 8191;
                int i66 = 13;
                while (true) {
                    i16 = i64 + 1;
                    cCharAt3 = strC.charAt(i64);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i65 |= (cCharAt3 & 8191) << i66;
                    i66 += 13;
                    i64 = i16;
                }
                iCharAt8 = i65 | (cCharAt3 << i66);
                i64 = i16;
            }
            int i67 = i64 + 1;
            int iCharAt9 = strC.charAt(i64);
            if (iCharAt9 >= 55296) {
                int i68 = iCharAt9 & 8191;
                int i69 = i67;
                int i70 = 13;
                while (true) {
                    i15 = i69 + 1;
                    cCharAt2 = strC.charAt(i69);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i68 |= (cCharAt2 & 8191) << i70;
                    i70 += 13;
                    i69 = i15;
                }
                iCharAt9 = i68 | (cCharAt2 << i70);
                i9 = i15;
            } else {
                i9 = i67;
            }
            int i71 = i9 + 1;
            int iCharAt10 = strC.charAt(i9);
            if (iCharAt10 >= 55296) {
                int i72 = iCharAt10 & 8191;
                int i73 = i71;
                int i74 = 13;
                while (true) {
                    i14 = i73 + 1;
                    cCharAt = strC.charAt(i73);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i72 |= (cCharAt & 8191) << i74;
                    i74 += 13;
                    i73 = i14;
                }
                iCharAt10 = i72 | (cCharAt << i74);
                i71 = i14;
            }
            int[] iArr2 = new int[iCharAt10 + iCharAt8 + iCharAt9];
            i10 = (iCharAt5 * 2) + iCharAt6;
            i11 = iCharAt8;
            i12 = iCharAt10;
            i42 = iCharAt5;
            i46 = i71;
            int i75 = iCharAt7;
            iArr = iArr2;
            i13 = i75;
        }
        Unsafe unsafe = f9756p;
        Object[] objArrB = z3.b();
        Class<?> cls = z3.a().getClass();
        int i76 = i46;
        int[] iArr3 = new int[i13 * 3];
        Object[] objArr = new Object[i13 * 2];
        int i77 = i12 + i11;
        int i78 = i12;
        int i79 = i76;
        int i80 = i77;
        int i81 = 0;
        int i82 = 0;
        while (i79 < length) {
            int i83 = i79 + 1;
            int iCharAt11 = strC.charAt(i79);
            if (iCharAt11 >= 55296) {
                int i84 = iCharAt11 & 8191;
                int i85 = i83;
                int i86 = 13;
                while (true) {
                    i40 = i85 + 1;
                    cCharAt12 = strC.charAt(i85);
                    i22 = length;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i84 |= (cCharAt12 & 8191) << i86;
                    i86 += 13;
                    i85 = i40;
                    length = i22;
                }
                iCharAt11 = i84 | (cCharAt12 << i86);
                i23 = i40;
            } else {
                i22 = length;
                i23 = i83;
            }
            int i87 = i23 + 1;
            int iCharAt12 = strC.charAt(i23);
            if (iCharAt12 >= 55296) {
                int i88 = iCharAt12 & 8191;
                int i89 = i87;
                int i90 = 13;
                while (true) {
                    i39 = i89 + 1;
                    cCharAt11 = strC.charAt(i89);
                    i24 = i12;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i88 |= (cCharAt11 & 8191) << i90;
                    i90 += 13;
                    i89 = i39;
                    i12 = i24;
                }
                iCharAt12 = i88 | (cCharAt11 << i90);
                i25 = i39;
            } else {
                i24 = i12;
                i25 = i87;
            }
            int i91 = iCharAt12 & 255;
            boolean z10 = z7;
            if ((iCharAt12 & 1024) != 0) {
                iArr[i81] = i82;
                i81++;
            }
            if (i91 >= 51) {
                int i92 = i25 + 1;
                int iCharAt13 = strC.charAt(i25);
                if (iCharAt13 >= 55296) {
                    int i93 = iCharAt13 & 8191;
                    int i94 = i92;
                    int i95 = 13;
                    while (true) {
                        i38 = i94 + 1;
                        cCharAt10 = strC.charAt(i94);
                        i26 = iCharAt2;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i93 |= (cCharAt10 & 8191) << i95;
                        i95 += 13;
                        i94 = i38;
                        iCharAt2 = i26;
                    }
                    iCharAt13 = i93 | (cCharAt10 << i95);
                    i36 = i38;
                } else {
                    i26 = iCharAt2;
                    i36 = i92;
                }
                int i96 = i91 - 51;
                int i97 = i36;
                if (i96 == 9 || i96 == 17) {
                    i37 = 2;
                    objArr[((i82 / 3) * 2) + 1] = objArrB[i10];
                    i10++;
                } else {
                    if (i96 == 12 && (iCharAt3 & 1) == 1) {
                        objArr[((i82 / 3) * 2) + 1] = objArrB[i10];
                        i10++;
                    }
                    i37 = 2;
                }
                int i98 = iCharAt13 * i37;
                Object obj = objArrB[i98];
                if (obj instanceof Field) {
                    fieldE2 = (Field) obj;
                } else {
                    fieldE2 = E(cls, (String) obj);
                    objArrB[i98] = fieldE2;
                }
                int i99 = iCharAt;
                int iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldE2);
                int i100 = i98 + 1;
                Object obj2 = objArrB[i100];
                if (obj2 instanceof Field) {
                    fieldE3 = (Field) obj2;
                } else {
                    fieldE3 = E(cls, (String) obj2);
                    objArrB[i100] = fieldE3;
                }
                i33 = iObjectFieldOffset2;
                c5 = 2;
                i28 = iCharAt12;
                i32 = i10;
                str = strC;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldE3);
                i31 = 0;
                i27 = i99;
                i30 = i97;
            } else {
                i26 = iCharAt2;
                int i101 = iCharAt;
                int i102 = i10 + 1;
                Field fieldE4 = E(cls, (String) objArrB[i10]);
                i27 = i101;
                if (i91 == 9 || i91 == 17) {
                    i28 = iCharAt12;
                    i29 = 1;
                    objArr[((i82 / 3) * 2) + 1] = fieldE4.getType();
                } else {
                    if (i91 == 27 || i91 == 49) {
                        i28 = iCharAt12;
                        i29 = 1;
                        i35 = i10 + 2;
                        objArr[((i82 / 3) * 2) + 1] = objArrB[i102];
                    } else if (i91 == 12 || i91 == 30 || i91 == 44) {
                        i28 = iCharAt12;
                        i29 = 1;
                        if ((iCharAt3 & 1) == 1) {
                            i35 = i10 + 2;
                            objArr[((i82 / 3) * 2) + 1] = objArrB[i102];
                        }
                    } else if (i91 == 50) {
                        int i103 = i78 + 1;
                        iArr[i78] = i82;
                        int i104 = (i82 / 3) * 2;
                        int i105 = i10 + 2;
                        objArr[i104] = objArrB[i102];
                        if ((iCharAt12 & 2048) != 0) {
                            i102 = i10 + 3;
                            objArr[i104 + 1] = objArrB[i105];
                            i28 = iCharAt12;
                            i78 = i103;
                            i29 = 1;
                        } else {
                            i78 = i103;
                            i102 = i105;
                            i28 = iCharAt12;
                            i29 = 1;
                        }
                    } else {
                        i28 = iCharAt12;
                        i29 = 1;
                    }
                    i102 = i35;
                }
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldE4);
                if ((iCharAt3 & 1) != i29 || i91 > 17) {
                    str = strC;
                    c5 = 2;
                    i30 = i25;
                    iObjectFieldOffset = 0;
                    i31 = 0;
                } else {
                    i30 = i25 + 1;
                    int iCharAt14 = strC.charAt(i25);
                    if (iCharAt14 >= 55296) {
                        int i106 = iCharAt14 & 8191;
                        int i107 = 13;
                        while (true) {
                            i34 = i30 + 1;
                            cCharAt9 = strC.charAt(i30);
                            if (cCharAt9 < 55296) {
                                break;
                            }
                            i106 |= (cCharAt9 & 8191) << i107;
                            i107 += 13;
                            i30 = i34;
                        }
                        iCharAt14 = i106 | (cCharAt9 << i107);
                        i30 = i34;
                    }
                    c5 = 2;
                    int i108 = (iCharAt14 / 32) + (i42 * 2);
                    Object obj3 = objArrB[i108];
                    if (obj3 instanceof Field) {
                        fieldE = (Field) obj3;
                    } else {
                        fieldE = E(cls, (String) obj3);
                        objArrB[i108] = fieldE;
                    }
                    str = strC;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldE);
                    i31 = iCharAt14 % 32;
                }
                if (i91 >= 18 && i91 <= 49) {
                    iArr[i80] = iObjectFieldOffset3;
                    i80++;
                }
                i32 = i102;
                i33 = iObjectFieldOffset3;
            }
            int i109 = i82 + 1;
            iArr3[i82] = iCharAt11;
            int i110 = i82 + 2;
            int i111 = i32;
            int i112 = i28;
            int i113 = i42;
            iArr3[i109] = ((i112 & 256) != 0 ? com.ss.ttm.player.C.ENCODING_PCM_MU_LAW : 0) | ((i112 & 512) != 0 ? com.ss.ttm.player.C.ENCODING_PCM_A_LAW : 0) | (i91 << 20) | i33;
            i82 += 3;
            iArr3[i110] = iObjectFieldOffset | (i31 << 20);
            i79 = i30;
            strC = str;
            z7 = z10;
            i10 = i111;
            iCharAt = i27;
            length = i22;
            i12 = i24;
            i42 = i113;
            iCharAt2 = i26;
        }
        return new Q(iArr3, objArr, iCharAt, iCharAt2, z3.a(), z7, iArr, i12, i77, t10, f5, i0Var, c0736m, m3);
    }

    public static long w(int i7) {
        return i7 & 1048575;
    }

    public static int x(Object obj, long j) {
        return ((Integer) q0.f9848c.i(obj, j)).intValue();
    }

    public static long y(Object obj, long j) {
        return ((Long) q0.f9848c.i(obj, j)).longValue();
    }

    public final void A(Object obj, long j, E5.h hVar, a0 a0Var, C0735l c0735l) throws C0747y {
        int iZ;
        List listC = this.f9766l.c(obj, j);
        int i7 = hVar.f2363a;
        if ((i7 & 7) != 3) {
            throw C0748z.b();
        }
        do {
            listC.add(hVar.u(a0Var, c0735l));
            C0730g c0730g = (C0730g) hVar.f2366d;
            if (c0730g.c() || hVar.f2365c != 0) {
                return;
            } else {
                iZ = c0730g.z();
            }
        } while (iZ == i7);
        hVar.f2365c = iZ;
    }

    public final void B(Object obj, int i7, E5.h hVar, a0 a0Var, C0735l c0735l) throws C0747y {
        int iZ;
        List listC = this.f9766l.c(obj, i7 & 1048575);
        int i9 = hVar.f2363a;
        if ((i9 & 7) != 2) {
            throw C0748z.b();
        }
        do {
            listC.add(hVar.A(a0Var, c0735l));
            C0730g c0730g = (C0730g) hVar.f2366d;
            if (c0730g.c() || hVar.f2365c != 0) {
                return;
            } else {
                iZ = c0730g.z();
            }
        } while (iZ == i9);
        hVar.f2365c = iZ;
    }

    public final void C(Object obj, int i7, E5.h hVar) {
        if ((536870912 & i7) != 0) {
            q0.r(obj, i7 & 1048575, hVar.M());
        } else if (this.f9762f) {
            q0.r(obj, i7 & 1048575, hVar.K());
        } else {
            q0.r(obj, i7 & 1048575, hVar.h());
        }
    }

    public final void D(Object obj, int i7, E5.h hVar) throws C0747y {
        boolean z3 = (536870912 & i7) != 0;
        F f5 = this.f9766l;
        if (z3) {
            hVar.L(f5.c(obj, i7 & 1048575), true);
        } else {
            hVar.L(f5.c(obj, i7 & 1048575), false);
        }
    }

    public final void F(Object obj, int i7) {
        if (this.f9763g) {
            return;
        }
        int i9 = this.f9757a[i7 + 2];
        long j = i9 & 1048575;
        q0.p(obj, j, q0.f9848c.g(obj, j) | (1 << (i9 >>> 20)));
    }

    public final void G(Object obj, int i7, int i9) {
        q0.p(obj, this.f9757a[i9 + 2] & 1048575, i7);
    }

    public final int I(int i7) {
        return this.f9757a[i7 + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void J(Object obj, I i7) throws IOException {
        int i9;
        boolean z3;
        int[] iArr = this.f9757a;
        int length = iArr.length;
        Unsafe unsafe = f9756p;
        int i10 = -1;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int I10 = I(i12);
            int i13 = iArr[i12];
            int iH = H(I10);
            if (this.f9763g || iH > 17) {
                i9 = 0;
            } else {
                int i14 = iArr[i12 + 2];
                int i15 = i14 & 1048575;
                if (i15 != i10) {
                    i11 = unsafe.getInt(obj, i15);
                    i10 = i15;
                }
                i9 = 1 << (i14 >>> 20);
            }
            long j = I10 & 1048575;
            switch (iH) {
                case 0:
                    if ((i9 & i11) != 0) {
                        i7.c(i13, q0.f9848c.e(obj, j));
                    }
                    break;
                case 1:
                    if ((i9 & i11) != 0) {
                        i7.g(i13, q0.f9848c.f(obj, j));
                    }
                    break;
                case 2:
                    if ((i9 & i11) != 0) {
                        i7.j(i13, unsafe.getLong(obj, j));
                    }
                    break;
                case 3:
                    if ((i9 & i11) != 0) {
                        i7.q(i13, unsafe.getLong(obj, j));
                    }
                    break;
                case 4:
                    if ((i9 & i11) != 0) {
                        i7.i(i13, unsafe.getInt(obj, j));
                    }
                    break;
                case 5:
                    if ((i9 & i11) != 0) {
                        i7.f(i13, unsafe.getLong(obj, j));
                    }
                    break;
                case 6:
                    if ((i9 & i11) != 0) {
                        i7.e(i13, unsafe.getInt(obj, j));
                    }
                    break;
                case 7:
                    if ((i9 & i11) != 0) {
                        i7.a(i13, q0.f9848c.c(obj, j));
                    }
                    break;
                case 8:
                    if ((i9 & i11) != 0) {
                        L(i13, unsafe.getObject(obj, j), i7);
                    }
                    break;
                case 9:
                    if ((i9 & i11) != 0) {
                        i7.k(i13, unsafe.getObject(obj, j), k(i12));
                    }
                    break;
                case 10:
                    if ((i9 & i11) != 0) {
                        i7.b(i13, (C0729f) unsafe.getObject(obj, j));
                    }
                    break;
                case 11:
                    if ((i9 & i11) != 0) {
                        i7.p(i13, unsafe.getInt(obj, j));
                    }
                    break;
                case 12:
                    if ((i9 & i11) != 0) {
                        i7.d(i13, unsafe.getInt(obj, j));
                    }
                    break;
                case 13:
                    if ((i9 & i11) != 0) {
                        i7.l(i13, unsafe.getInt(obj, j));
                    }
                    break;
                case 14:
                    if ((i9 & i11) != 0) {
                        i7.m(i13, unsafe.getLong(obj, j));
                    }
                    break;
                case 15:
                    if ((i9 & i11) != 0) {
                        i7.n(i13, unsafe.getInt(obj, j));
                    }
                    break;
                case 16:
                    if ((i9 & i11) != 0) {
                        i7.o(i13, unsafe.getLong(obj, j));
                    }
                    break;
                case 17:
                    if ((i9 & i11) != 0) {
                        i7.h(i13, unsafe.getObject(obj, j), k(i12));
                    }
                    break;
                case 18:
                    b0.F(iArr[i12], (List) unsafe.getObject(obj, j), i7, false);
                    break;
                case 19:
                    b0.J(iArr[i12], (List) unsafe.getObject(obj, j), i7, false);
                    break;
                case 20:
                    b0.M(iArr[i12], (List) unsafe.getObject(obj, j), i7, false);
                    break;
                case 21:
                    b0.U(iArr[i12], (List) unsafe.getObject(obj, j), i7, false);
                    break;
                case 22:
                    b0.L(iArr[i12], (List) unsafe.getObject(obj, j), i7, false);
                    break;
                case 23:
                    b0.I(iArr[i12], (List) unsafe.getObject(obj, j), i7, false);
                    break;
                case 24:
                    b0.H(iArr[i12], (List) unsafe.getObject(obj, j), i7, false);
                    break;
                case 25:
                    b0.D(iArr[i12], (List) unsafe.getObject(obj, j), i7, false);
                    break;
                case 26:
                    b0.S(iArr[i12], (List) unsafe.getObject(obj, j), i7);
                    break;
                case 27:
                    b0.N(iArr[i12], (List) unsafe.getObject(obj, j), i7, k(i12));
                    break;
                case 28:
                    b0.E(iArr[i12], (List) unsafe.getObject(obj, j), i7);
                    break;
                case 29:
                    z3 = false;
                    b0.T(iArr[i12], (List) unsafe.getObject(obj, j), i7, false);
                    break;
                case 30:
                    z3 = false;
                    b0.G(iArr[i12], (List) unsafe.getObject(obj, j), i7, false);
                    break;
                case 31:
                    z3 = false;
                    b0.O(iArr[i12], (List) unsafe.getObject(obj, j), i7, false);
                    break;
                case 32:
                    z3 = false;
                    b0.P(iArr[i12], (List) unsafe.getObject(obj, j), i7, false);
                    break;
                case 33:
                    z3 = false;
                    b0.Q(iArr[i12], (List) unsafe.getObject(obj, j), i7, false);
                    break;
                case 34:
                    z3 = false;
                    b0.R(iArr[i12], (List) unsafe.getObject(obj, j), i7, false);
                    break;
                case 35:
                    b0.F(iArr[i12], (List) unsafe.getObject(obj, j), i7, true);
                    break;
                case 36:
                    b0.J(iArr[i12], (List) unsafe.getObject(obj, j), i7, true);
                    break;
                case 37:
                    b0.M(iArr[i12], (List) unsafe.getObject(obj, j), i7, true);
                    break;
                case 38:
                    b0.U(iArr[i12], (List) unsafe.getObject(obj, j), i7, true);
                    break;
                case 39:
                    b0.L(iArr[i12], (List) unsafe.getObject(obj, j), i7, true);
                    break;
                case 40:
                    b0.I(iArr[i12], (List) unsafe.getObject(obj, j), i7, true);
                    break;
                case 41:
                    b0.H(iArr[i12], (List) unsafe.getObject(obj, j), i7, true);
                    break;
                case 42:
                    b0.D(iArr[i12], (List) unsafe.getObject(obj, j), i7, true);
                    break;
                case 43:
                    b0.T(iArr[i12], (List) unsafe.getObject(obj, j), i7, true);
                    break;
                case 44:
                    b0.G(iArr[i12], (List) unsafe.getObject(obj, j), i7, true);
                    break;
                case 45:
                    b0.O(iArr[i12], (List) unsafe.getObject(obj, j), i7, true);
                    break;
                case 46:
                    b0.P(iArr[i12], (List) unsafe.getObject(obj, j), i7, true);
                    break;
                case 47:
                    b0.Q(iArr[i12], (List) unsafe.getObject(obj, j), i7, true);
                    break;
                case 48:
                    b0.R(iArr[i12], (List) unsafe.getObject(obj, j), i7, true);
                    break;
                case 49:
                    b0.K(iArr[i12], (List) unsafe.getObject(obj, j), i7, k(i12));
                    break;
                case 50:
                    K(i7, i13, unsafe.getObject(obj, j), i12);
                    break;
                case 51:
                    if (o(obj, i13, i12)) {
                        i7.c(i13, ((Double) q0.f9848c.i(obj, j)).doubleValue());
                    }
                    break;
                case 52:
                    if (o(obj, i13, i12)) {
                        i7.g(i13, ((Float) q0.f9848c.i(obj, j)).floatValue());
                    }
                    break;
                case 53:
                    if (o(obj, i13, i12)) {
                        i7.j(i13, y(obj, j));
                    }
                    break;
                case 54:
                    if (o(obj, i13, i12)) {
                        i7.q(i13, y(obj, j));
                    }
                    break;
                case 55:
                    if (o(obj, i13, i12)) {
                        i7.i(i13, x(obj, j));
                    }
                    break;
                case 56:
                    if (o(obj, i13, i12)) {
                        i7.f(i13, y(obj, j));
                    }
                    break;
                case 57:
                    if (o(obj, i13, i12)) {
                        i7.e(i13, x(obj, j));
                    }
                    break;
                case 58:
                    if (o(obj, i13, i12)) {
                        i7.a(i13, ((Boolean) q0.f9848c.i(obj, j)).booleanValue());
                    }
                    break;
                case 59:
                    if (o(obj, i13, i12)) {
                        L(i13, unsafe.getObject(obj, j), i7);
                    }
                    break;
                case 60:
                    if (o(obj, i13, i12)) {
                        i7.k(i13, unsafe.getObject(obj, j), k(i12));
                    }
                    break;
                case 61:
                    if (o(obj, i13, i12)) {
                        i7.b(i13, (C0729f) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    if (o(obj, i13, i12)) {
                        i7.p(i13, x(obj, j));
                    }
                    break;
                case 63:
                    if (o(obj, i13, i12)) {
                        i7.d(i13, x(obj, j));
                    }
                    break;
                case 64:
                    if (o(obj, i13, i12)) {
                        i7.l(i13, x(obj, j));
                    }
                    break;
                case 65:
                    if (o(obj, i13, i12)) {
                        i7.m(i13, y(obj, j));
                    }
                    break;
                case 66:
                    if (o(obj, i13, i12)) {
                        i7.n(i13, x(obj, j));
                    }
                    break;
                case 67:
                    if (o(obj, i13, i12)) {
                        i7.o(i13, y(obj, j));
                    }
                    break;
                case 68:
                    if (o(obj, i13, i12)) {
                        i7.h(i13, unsafe.getObject(obj, j), k(i12));
                    }
                    break;
            }
        }
        this.f9767m.getClass();
        ((AbstractC0743u) obj).unknownFields.d(i7);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x013f A[SYNTHETIC] */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1060)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:390)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:23)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:370)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:85)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:33)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1085)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:23)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void K(androidx.datastore.preferences.protobuf.I r23, int r24, java.lang.Object r25, int r26) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 628
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.Q.K(androidx.datastore.preferences.protobuf.I, int, java.lang.Object, int):void");
    }

    @Override // androidx.datastore.preferences.protobuf.a0
    public final void a(Object obj, I i7) throws IOException {
        i7.getClass();
        if (!this.f9763g) {
            J(obj, i7);
            return;
        }
        int[] iArr = this.f9757a;
        int length = iArr.length;
        for (int i9 = 0; i9 < length; i9 += 3) {
            int I10 = I(i9);
            int i10 = iArr[i9];
            switch (H(I10)) {
                case 0:
                    if (n(obj, i9)) {
                        i7.c(i10, q0.f9848c.e(obj, I10 & 1048575));
                    }
                    break;
                case 1:
                    if (n(obj, i9)) {
                        i7.g(i10, q0.f9848c.f(obj, I10 & 1048575));
                    }
                    break;
                case 2:
                    if (n(obj, i9)) {
                        i7.j(i10, q0.f9848c.h(obj, I10 & 1048575));
                    }
                    break;
                case 3:
                    if (n(obj, i9)) {
                        i7.q(i10, q0.f9848c.h(obj, I10 & 1048575));
                    }
                    break;
                case 4:
                    if (n(obj, i9)) {
                        i7.i(i10, q0.f9848c.g(obj, I10 & 1048575));
                    }
                    break;
                case 5:
                    if (n(obj, i9)) {
                        i7.f(i10, q0.f9848c.h(obj, I10 & 1048575));
                    }
                    break;
                case 6:
                    if (n(obj, i9)) {
                        i7.e(i10, q0.f9848c.g(obj, I10 & 1048575));
                    }
                    break;
                case 7:
                    if (n(obj, i9)) {
                        i7.a(i10, q0.f9848c.c(obj, I10 & 1048575));
                    }
                    break;
                case 8:
                    if (n(obj, i9)) {
                        L(i10, q0.f9848c.i(obj, I10 & 1048575), i7);
                    }
                    break;
                case 9:
                    if (n(obj, i9)) {
                        i7.k(i10, q0.f9848c.i(obj, I10 & 1048575), k(i9));
                    }
                    break;
                case 10:
                    if (n(obj, i9)) {
                        i7.b(i10, (C0729f) q0.f9848c.i(obj, I10 & 1048575));
                    }
                    break;
                case 11:
                    if (n(obj, i9)) {
                        i7.p(i10, q0.f9848c.g(obj, I10 & 1048575));
                    }
                    break;
                case 12:
                    if (n(obj, i9)) {
                        i7.d(i10, q0.f9848c.g(obj, I10 & 1048575));
                    }
                    break;
                case 13:
                    if (n(obj, i9)) {
                        i7.l(i10, q0.f9848c.g(obj, I10 & 1048575));
                    }
                    break;
                case 14:
                    if (n(obj, i9)) {
                        i7.m(i10, q0.f9848c.h(obj, I10 & 1048575));
                    }
                    break;
                case 15:
                    if (n(obj, i9)) {
                        i7.n(i10, q0.f9848c.g(obj, I10 & 1048575));
                    }
                    break;
                case 16:
                    if (n(obj, i9)) {
                        i7.o(i10, q0.f9848c.h(obj, I10 & 1048575));
                    }
                    break;
                case 17:
                    if (n(obj, i9)) {
                        i7.h(i10, q0.f9848c.i(obj, I10 & 1048575), k(i9));
                    }
                    break;
                case 18:
                    b0.F(iArr[i9], (List) q0.f9848c.i(obj, I10 & 1048575), i7, false);
                    break;
                case 19:
                    b0.J(iArr[i9], (List) q0.f9848c.i(obj, I10 & 1048575), i7, false);
                    break;
                case 20:
                    b0.M(iArr[i9], (List) q0.f9848c.i(obj, I10 & 1048575), i7, false);
                    break;
                case 21:
                    b0.U(iArr[i9], (List) q0.f9848c.i(obj, I10 & 1048575), i7, false);
                    break;
                case 22:
                    b0.L(iArr[i9], (List) q0.f9848c.i(obj, I10 & 1048575), i7, false);
                    break;
                case 23:
                    b0.I(iArr[i9], (List) q0.f9848c.i(obj, I10 & 1048575), i7, false);
                    break;
                case 24:
                    b0.H(iArr[i9], (List) q0.f9848c.i(obj, I10 & 1048575), i7, false);
                    break;
                case 25:
                    b0.D(iArr[i9], (List) q0.f9848c.i(obj, I10 & 1048575), i7, false);
                    break;
                case 26:
                    b0.S(iArr[i9], (List) q0.f9848c.i(obj, I10 & 1048575), i7);
                    break;
                case 27:
                    b0.N(iArr[i9], (List) q0.f9848c.i(obj, I10 & 1048575), i7, k(i9));
                    break;
                case 28:
                    b0.E(iArr[i9], (List) q0.f9848c.i(obj, I10 & 1048575), i7);
                    break;
                case 29:
                    b0.T(iArr[i9], (List) q0.f9848c.i(obj, I10 & 1048575), i7, false);
                    break;
                case 30:
                    b0.G(iArr[i9], (List) q0.f9848c.i(obj, I10 & 1048575), i7, false);
                    break;
                case 31:
                    b0.O(iArr[i9], (List) q0.f9848c.i(obj, I10 & 1048575), i7, false);
                    break;
                case 32:
                    b0.P(iArr[i9], (List) q0.f9848c.i(obj, I10 & 1048575), i7, false);
                    break;
                case 33:
                    b0.Q(iArr[i9], (List) q0.f9848c.i(obj, I10 & 1048575), i7, false);
                    break;
                case 34:
                    b0.R(iArr[i9], (List) q0.f9848c.i(obj, I10 & 1048575), i7, false);
                    break;
                case 35:
                    b0.F(iArr[i9], (List) q0.f9848c.i(obj, I10 & 1048575), i7, true);
                    break;
                case 36:
                    b0.J(iArr[i9], (List) q0.f9848c.i(obj, I10 & 1048575), i7, true);
                    break;
                case 37:
                    b0.M(iArr[i9], (List) q0.f9848c.i(obj, I10 & 1048575), i7, true);
                    break;
                case 38:
                    b0.U(iArr[i9], (List) q0.f9848c.i(obj, I10 & 1048575), i7, true);
                    break;
                case 39:
                    b0.L(iArr[i9], (List) q0.f9848c.i(obj, I10 & 1048575), i7, true);
                    break;
                case 40:
                    b0.I(iArr[i9], (List) q0.f9848c.i(obj, I10 & 1048575), i7, true);
                    break;
                case 41:
                    b0.H(iArr[i9], (List) q0.f9848c.i(obj, I10 & 1048575), i7, true);
                    break;
                case 42:
                    b0.D(iArr[i9], (List) q0.f9848c.i(obj, I10 & 1048575), i7, true);
                    break;
                case 43:
                    b0.T(iArr[i9], (List) q0.f9848c.i(obj, I10 & 1048575), i7, true);
                    break;
                case 44:
                    b0.G(iArr[i9], (List) q0.f9848c.i(obj, I10 & 1048575), i7, true);
                    break;
                case 45:
                    b0.O(iArr[i9], (List) q0.f9848c.i(obj, I10 & 1048575), i7, true);
                    break;
                case 46:
                    b0.P(iArr[i9], (List) q0.f9848c.i(obj, I10 & 1048575), i7, true);
                    break;
                case 47:
                    b0.Q(iArr[i9], (List) q0.f9848c.i(obj, I10 & 1048575), i7, true);
                    break;
                case 48:
                    b0.R(iArr[i9], (List) q0.f9848c.i(obj, I10 & 1048575), i7, true);
                    break;
                case 49:
                    b0.K(iArr[i9], (List) q0.f9848c.i(obj, I10 & 1048575), i7, k(i9));
                    break;
                case 50:
                    K(i7, i10, q0.f9848c.i(obj, I10 & 1048575), i9);
                    break;
                case 51:
                    if (o(obj, i10, i9)) {
                        i7.c(i10, ((Double) q0.f9848c.i(obj, I10 & 1048575)).doubleValue());
                    }
                    break;
                case 52:
                    if (o(obj, i10, i9)) {
                        i7.g(i10, ((Float) q0.f9848c.i(obj, I10 & 1048575)).floatValue());
                    }
                    break;
                case 53:
                    if (o(obj, i10, i9)) {
                        i7.j(i10, y(obj, I10 & 1048575));
                    }
                    break;
                case 54:
                    if (o(obj, i10, i9)) {
                        i7.q(i10, y(obj, I10 & 1048575));
                    }
                    break;
                case 55:
                    if (o(obj, i10, i9)) {
                        i7.i(i10, x(obj, I10 & 1048575));
                    }
                    break;
                case 56:
                    if (o(obj, i10, i9)) {
                        i7.f(i10, y(obj, I10 & 1048575));
                    }
                    break;
                case 57:
                    if (o(obj, i10, i9)) {
                        i7.e(i10, x(obj, I10 & 1048575));
                    }
                    break;
                case 58:
                    if (o(obj, i10, i9)) {
                        i7.a(i10, ((Boolean) q0.f9848c.i(obj, I10 & 1048575)).booleanValue());
                    }
                    break;
                case 59:
                    if (o(obj, i10, i9)) {
                        L(i10, q0.f9848c.i(obj, I10 & 1048575), i7);
                    }
                    break;
                case 60:
                    if (o(obj, i10, i9)) {
                        i7.k(i10, q0.f9848c.i(obj, I10 & 1048575), k(i9));
                    }
                    break;
                case 61:
                    if (o(obj, i10, i9)) {
                        i7.b(i10, (C0729f) q0.f9848c.i(obj, I10 & 1048575));
                    }
                    break;
                case 62:
                    if (o(obj, i10, i9)) {
                        i7.p(i10, x(obj, I10 & 1048575));
                    }
                    break;
                case 63:
                    if (o(obj, i10, i9)) {
                        i7.d(i10, x(obj, I10 & 1048575));
                    }
                    break;
                case 64:
                    if (o(obj, i10, i9)) {
                        i7.l(i10, x(obj, I10 & 1048575));
                    }
                    break;
                case 65:
                    if (o(obj, i10, i9)) {
                        i7.m(i10, y(obj, I10 & 1048575));
                    }
                    break;
                case 66:
                    if (o(obj, i10, i9)) {
                        i7.n(i10, x(obj, I10 & 1048575));
                    }
                    break;
                case 67:
                    if (o(obj, i10, i9)) {
                        i7.o(i10, y(obj, I10 & 1048575));
                    }
                    break;
                case 68:
                    if (o(obj, i10, i9)) {
                        i7.h(i10, q0.f9848c.i(obj, I10 & 1048575), k(i9));
                    }
                    break;
            }
        }
        this.f9767m.getClass();
        ((AbstractC0743u) obj).unknownFields.d(i7);
    }

    @Override // androidx.datastore.preferences.protobuf.a0
    public final int b(AbstractC0724a abstractC0724a) {
        return this.f9763g ? m(abstractC0724a) : l(abstractC0724a);
    }

    @Override // androidx.datastore.preferences.protobuf.a0
    public final void c(Object obj, E5.h hVar, C0735l c0735l) throws Throwable {
        c0735l.getClass();
        q(this.f9767m, obj, hVar, c0735l);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    @Override // androidx.datastore.preferences.protobuf.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean d(androidx.datastore.preferences.protobuf.AbstractC0743u r12, java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 662
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.Q.d(androidx.datastore.preferences.protobuf.u, java.lang.Object):boolean");
    }

    @Override // androidx.datastore.preferences.protobuf.a0
    public final void e(AbstractC0743u abstractC0743u, AbstractC0743u abstractC0743u2) {
        abstractC0743u2.getClass();
        int i7 = 0;
        while (true) {
            int[] iArr = this.f9757a;
            if (i7 >= iArr.length) {
                if (this.f9763g) {
                    return;
                }
                b0.B(this.f9767m, abstractC0743u, abstractC0743u2);
                return;
            }
            int I10 = I(i7);
            long j = 1048575 & I10;
            int i9 = iArr[i7];
            switch (H(I10)) {
                case 0:
                    if (n(abstractC0743u2, i7)) {
                        p0 p0Var = q0.f9848c;
                        p0Var.m(abstractC0743u, j, p0Var.e(abstractC0743u2, j));
                        F(abstractC0743u, i7);
                    }
                    break;
                case 1:
                    if (n(abstractC0743u2, i7)) {
                        p0 p0Var2 = q0.f9848c;
                        p0Var2.n(abstractC0743u, j, p0Var2.f(abstractC0743u2, j));
                        F(abstractC0743u, i7);
                    }
                    break;
                case 2:
                    if (n(abstractC0743u2, i7)) {
                        q0.q(abstractC0743u, j, q0.f9848c.h(abstractC0743u2, j));
                        F(abstractC0743u, i7);
                    }
                    break;
                case 3:
                    if (n(abstractC0743u2, i7)) {
                        q0.q(abstractC0743u, j, q0.f9848c.h(abstractC0743u2, j));
                        F(abstractC0743u, i7);
                    }
                    break;
                case 4:
                    if (n(abstractC0743u2, i7)) {
                        q0.p(abstractC0743u, j, q0.f9848c.g(abstractC0743u2, j));
                        F(abstractC0743u, i7);
                    }
                    break;
                case 5:
                    if (n(abstractC0743u2, i7)) {
                        q0.q(abstractC0743u, j, q0.f9848c.h(abstractC0743u2, j));
                        F(abstractC0743u, i7);
                    }
                    break;
                case 6:
                    if (n(abstractC0743u2, i7)) {
                        q0.p(abstractC0743u, j, q0.f9848c.g(abstractC0743u2, j));
                        F(abstractC0743u, i7);
                    }
                    break;
                case 7:
                    if (n(abstractC0743u2, i7)) {
                        p0 p0Var3 = q0.f9848c;
                        p0Var3.k(abstractC0743u, j, p0Var3.c(abstractC0743u2, j));
                        F(abstractC0743u, i7);
                    }
                    break;
                case 8:
                    if (n(abstractC0743u2, i7)) {
                        q0.r(abstractC0743u, j, q0.f9848c.i(abstractC0743u2, j));
                        F(abstractC0743u, i7);
                    }
                    break;
                case 9:
                    s(abstractC0743u, abstractC0743u2, i7);
                    break;
                case 10:
                    if (n(abstractC0743u2, i7)) {
                        q0.r(abstractC0743u, j, q0.f9848c.i(abstractC0743u2, j));
                        F(abstractC0743u, i7);
                    }
                    break;
                case 11:
                    if (n(abstractC0743u2, i7)) {
                        q0.p(abstractC0743u, j, q0.f9848c.g(abstractC0743u2, j));
                        F(abstractC0743u, i7);
                    }
                    break;
                case 12:
                    if (n(abstractC0743u2, i7)) {
                        q0.p(abstractC0743u, j, q0.f9848c.g(abstractC0743u2, j));
                        F(abstractC0743u, i7);
                    }
                    break;
                case 13:
                    if (n(abstractC0743u2, i7)) {
                        q0.p(abstractC0743u, j, q0.f9848c.g(abstractC0743u2, j));
                        F(abstractC0743u, i7);
                    }
                    break;
                case 14:
                    if (n(abstractC0743u2, i7)) {
                        q0.q(abstractC0743u, j, q0.f9848c.h(abstractC0743u2, j));
                        F(abstractC0743u, i7);
                    }
                    break;
                case 15:
                    if (n(abstractC0743u2, i7)) {
                        q0.p(abstractC0743u, j, q0.f9848c.g(abstractC0743u2, j));
                        F(abstractC0743u, i7);
                    }
                    break;
                case 16:
                    if (n(abstractC0743u2, i7)) {
                        q0.q(abstractC0743u, j, q0.f9848c.h(abstractC0743u2, j));
                        F(abstractC0743u, i7);
                    }
                    break;
                case 17:
                    s(abstractC0743u, abstractC0743u2, i7);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.f9766l.b(abstractC0743u, abstractC0743u2, j);
                    break;
                case 50:
                    Class cls = b0.f9785a;
                    p0 p0Var4 = q0.f9848c;
                    Object objI = p0Var4.i(abstractC0743u, j);
                    Object objI2 = p0Var4.i(abstractC0743u2, j);
                    this.f9768n.getClass();
                    q0.r(abstractC0743u, j, M.b(objI, objI2));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (o(abstractC0743u2, i9, i7)) {
                        q0.r(abstractC0743u, j, q0.f9848c.i(abstractC0743u2, j));
                        G(abstractC0743u, i9, i7);
                    }
                    break;
                case 60:
                    t(abstractC0743u, abstractC0743u2, i7);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (o(abstractC0743u2, i9, i7)) {
                        q0.r(abstractC0743u, j, q0.f9848c.i(abstractC0743u2, j));
                        G(abstractC0743u, i9, i7);
                    }
                    break;
                case 68:
                    t(abstractC0743u, abstractC0743u2, i7);
                    break;
            }
            i7 += 3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00e1 A[PHI: r3
  0x00e1: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:83:0x0216, B:41:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.datastore.preferences.protobuf.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int f(androidx.datastore.preferences.protobuf.AbstractC0743u r12) {
        /*
            Method dump skipped, instruction units count: 794
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.Q.f(androidx.datastore.preferences.protobuf.u):int");
    }

    public final boolean g(AbstractC0743u abstractC0743u, Object obj, int i7) {
        return n(abstractC0743u, i7) == n(obj, i7);
    }

    public final void h(int i7, Object obj, Object obj2) {
        int i9 = this.f9757a[i7];
        if (q0.f9848c.i(obj, I(i7) & 1048575) == null) {
            return;
        }
        i(i7);
    }

    public final void i(int i7) {
        if (this.f9758b[((i7 / 3) * 2) + 1] != null) {
            throw new ClassCastException();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00d4  */
    @Override // androidx.datastore.preferences.protobuf.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean isInitialized(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 294
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.Q.isInitialized(java.lang.Object):boolean");
    }

    public final Object j(int i7) {
        return this.f9758b[(i7 / 3) * 2];
    }

    public final a0 k(int i7) {
        int i9 = (i7 / 3) * 2;
        Object[] objArr = this.f9758b;
        a0 a0Var = (a0) objArr[i9];
        if (a0Var != null) {
            return a0Var;
        }
        a0 a0VarA = X.f9774c.a((Class) objArr[i9 + 1]);
        objArr[i9] = a0VarA;
        return a0VarA;
    }

    public final int l(AbstractC0724a abstractC0724a) {
        int i7;
        int iV;
        int iT;
        Unsafe unsafe = f9756p;
        int i9 = -1;
        int i10 = 0;
        int iB = 0;
        int i11 = 0;
        while (true) {
            int[] iArr = this.f9757a;
            if (i10 >= iArr.length) {
                this.f9767m.getClass();
                return ((AbstractC0743u) abstractC0724a).unknownFields.a() + iB;
            }
            int I10 = I(i10);
            int i12 = iArr[i10];
            int iH = H(I10);
            if (iH <= 17) {
                int i13 = iArr[i10 + 2];
                int i14 = i13 & 1048575;
                i7 = 1 << (i13 >>> 20);
                if (i14 != i9) {
                    i11 = unsafe.getInt(abstractC0724a, i14);
                    i9 = i14;
                }
            } else {
                i7 = 0;
            }
            long j = I10 & 1048575;
            switch (iH) {
                case 0:
                    if ((i7 & i11) != 0) {
                        iV = C0732i.v(i12);
                        iB += iV;
                    }
                    break;
                case 1:
                    if ((i7 & i11) != 0) {
                        iV = C0732i.z(i12);
                        iB += iV;
                    }
                    break;
                case 2:
                    if ((i7 & i11) != 0) {
                        iV = C0732i.D(i12, unsafe.getLong(abstractC0724a, j));
                        iB += iV;
                    }
                    break;
                case 3:
                    if ((i7 & i11) != 0) {
                        iV = C0732i.N(i12, unsafe.getLong(abstractC0724a, j));
                        iB += iV;
                    }
                    break;
                case 4:
                    if ((i7 & i11) != 0) {
                        iV = C0732i.B(i12, unsafe.getInt(abstractC0724a, j));
                        iB += iV;
                    }
                    break;
                case 5:
                    if ((i7 & i11) != 0) {
                        iV = C0732i.y(i12);
                        iB += iV;
                    }
                    break;
                case 6:
                    if ((i7 & i11) != 0) {
                        iV = C0732i.x(i12);
                        iB += iV;
                    }
                    break;
                case 7:
                    if ((i7 & i11) != 0) {
                        iV = C0732i.s(i12);
                        iB += iV;
                    }
                    break;
                case 8:
                    if ((i7 & i11) != 0) {
                        Object object = unsafe.getObject(abstractC0724a, j);
                        iT = object instanceof C0729f ? C0732i.t(i12, (C0729f) object) : C0732i.I(i12, (String) object);
                        iB = iT + iB;
                    }
                    break;
                case 9:
                    if ((i7 & i11) != 0) {
                        iV = b0.o(i12, unsafe.getObject(abstractC0724a, j), k(i10));
                        iB += iV;
                    }
                    break;
                case 10:
                    if ((i7 & i11) != 0) {
                        iV = C0732i.t(i12, (C0729f) unsafe.getObject(abstractC0724a, j));
                        iB += iV;
                    }
                    break;
                case 11:
                    if ((i7 & i11) != 0) {
                        iV = C0732i.L(i12, unsafe.getInt(abstractC0724a, j));
                        iB += iV;
                    }
                    break;
                case 12:
                    if ((i7 & i11) != 0) {
                        iV = C0732i.w(i12, unsafe.getInt(abstractC0724a, j));
                        iB += iV;
                    }
                    break;
                case 13:
                    if ((i7 & i11) != 0) {
                        iV = C0732i.E(i12);
                        iB += iV;
                    }
                    break;
                case 14:
                    if ((i7 & i11) != 0) {
                        iV = C0732i.F(i12);
                        iB += iV;
                    }
                    break;
                case 15:
                    if ((i7 & i11) != 0) {
                        iV = C0732i.G(i12, unsafe.getInt(abstractC0724a, j));
                        iB += iV;
                    }
                    break;
                case 16:
                    if ((i7 & i11) != 0) {
                        iV = C0732i.H(i12, unsafe.getLong(abstractC0724a, j));
                        iB += iV;
                    }
                    break;
                case 17:
                    if ((i7 & i11) != 0) {
                        iV = C0732i.A(i12, (AbstractC0724a) unsafe.getObject(abstractC0724a, j), k(i10));
                        iB += iV;
                    }
                    break;
                case 18:
                    iV = b0.h(i12, (List) unsafe.getObject(abstractC0724a, j));
                    iB += iV;
                    break;
                case 19:
                    iV = b0.f(i12, (List) unsafe.getObject(abstractC0724a, j));
                    iB += iV;
                    break;
                case 20:
                    iV = b0.m(i12, (List) unsafe.getObject(abstractC0724a, j));
                    iB += iV;
                    break;
                case 21:
                    iV = b0.x(i12, (List) unsafe.getObject(abstractC0724a, j));
                    iB += iV;
                    break;
                case 22:
                    iV = b0.k(i12, (List) unsafe.getObject(abstractC0724a, j));
                    iB += iV;
                    break;
                case 23:
                    iV = b0.h(i12, (List) unsafe.getObject(abstractC0724a, j));
                    iB += iV;
                    break;
                case 24:
                    iV = b0.f(i12, (List) unsafe.getObject(abstractC0724a, j));
                    iB += iV;
                    break;
                case 25:
                    iV = b0.a(i12, (List) unsafe.getObject(abstractC0724a, j));
                    iB += iV;
                    break;
                case 26:
                    iV = b0.u(i12, (List) unsafe.getObject(abstractC0724a, j));
                    iB += iV;
                    break;
                case 27:
                    iV = b0.p(i12, (List) unsafe.getObject(abstractC0724a, j), k(i10));
                    iB += iV;
                    break;
                case 28:
                    iV = b0.c(i12, (List) unsafe.getObject(abstractC0724a, j));
                    iB += iV;
                    break;
                case 29:
                    iV = b0.v(i12, (List) unsafe.getObject(abstractC0724a, j));
                    iB += iV;
                    break;
                case 30:
                    iV = b0.d(i12, (List) unsafe.getObject(abstractC0724a, j));
                    iB += iV;
                    break;
                case 31:
                    iV = b0.f(i12, (List) unsafe.getObject(abstractC0724a, j));
                    iB += iV;
                    break;
                case 32:
                    iV = b0.h(i12, (List) unsafe.getObject(abstractC0724a, j));
                    iB += iV;
                    break;
                case 33:
                    iV = b0.q(i12, (List) unsafe.getObject(abstractC0724a, j));
                    iB += iV;
                    break;
                case 34:
                    iV = b0.s(i12, (List) unsafe.getObject(abstractC0724a, j));
                    iB += iV;
                    break;
                case 35:
                    int i15 = b0.i((List) unsafe.getObject(abstractC0724a, j));
                    if (i15 > 0) {
                        iB = Z1.a.b(i15, C0732i.K(i12), i15, iB);
                    }
                    break;
                case 36:
                    int iG = b0.g((List) unsafe.getObject(abstractC0724a, j));
                    if (iG > 0) {
                        iB = Z1.a.b(iG, C0732i.K(i12), iG, iB);
                    }
                    break;
                case 37:
                    int iN = b0.n((List) unsafe.getObject(abstractC0724a, j));
                    if (iN > 0) {
                        iB = Z1.a.b(iN, C0732i.K(i12), iN, iB);
                    }
                    break;
                case 38:
                    int iY = b0.y((List) unsafe.getObject(abstractC0724a, j));
                    if (iY > 0) {
                        iB = Z1.a.b(iY, C0732i.K(i12), iY, iB);
                    }
                    break;
                case 39:
                    int iL = b0.l((List) unsafe.getObject(abstractC0724a, j));
                    if (iL > 0) {
                        iB = Z1.a.b(iL, C0732i.K(i12), iL, iB);
                    }
                    break;
                case 40:
                    int i16 = b0.i((List) unsafe.getObject(abstractC0724a, j));
                    if (i16 > 0) {
                        iB = Z1.a.b(i16, C0732i.K(i12), i16, iB);
                    }
                    break;
                case 41:
                    int iG2 = b0.g((List) unsafe.getObject(abstractC0724a, j));
                    if (iG2 > 0) {
                        iB = Z1.a.b(iG2, C0732i.K(i12), iG2, iB);
                    }
                    break;
                case 42:
                    int iB2 = b0.b((List) unsafe.getObject(abstractC0724a, j));
                    if (iB2 > 0) {
                        iB = Z1.a.b(iB2, C0732i.K(i12), iB2, iB);
                    }
                    break;
                case 43:
                    int iW = b0.w((List) unsafe.getObject(abstractC0724a, j));
                    if (iW > 0) {
                        iB = Z1.a.b(iW, C0732i.K(i12), iW, iB);
                    }
                    break;
                case 44:
                    int iE = b0.e((List) unsafe.getObject(abstractC0724a, j));
                    if (iE > 0) {
                        iB = Z1.a.b(iE, C0732i.K(i12), iE, iB);
                    }
                    break;
                case 45:
                    int iG3 = b0.g((List) unsafe.getObject(abstractC0724a, j));
                    if (iG3 > 0) {
                        iB = Z1.a.b(iG3, C0732i.K(i12), iG3, iB);
                    }
                    break;
                case 46:
                    int i17 = b0.i((List) unsafe.getObject(abstractC0724a, j));
                    if (i17 > 0) {
                        iB = Z1.a.b(i17, C0732i.K(i12), i17, iB);
                    }
                    break;
                case 47:
                    int iR = b0.r((List) unsafe.getObject(abstractC0724a, j));
                    if (iR > 0) {
                        iB = Z1.a.b(iR, C0732i.K(i12), iR, iB);
                    }
                    break;
                case 48:
                    int iT2 = b0.t((List) unsafe.getObject(abstractC0724a, j));
                    if (iT2 > 0) {
                        iB = Z1.a.b(iT2, C0732i.K(i12), iT2, iB);
                    }
                    break;
                case 49:
                    iV = b0.j(i12, (List) unsafe.getObject(abstractC0724a, j), k(i10));
                    iB += iV;
                    break;
                case 50:
                    Object object2 = unsafe.getObject(abstractC0724a, j);
                    Object objJ = j(i10);
                    this.f9768n.getClass();
                    iV = M.a(i12, object2, objJ);
                    iB += iV;
                    break;
                case 51:
                    if (o(abstractC0724a, i12, i10)) {
                        iV = C0732i.v(i12);
                        iB += iV;
                    }
                    break;
                case 52:
                    if (o(abstractC0724a, i12, i10)) {
                        iV = C0732i.z(i12);
                        iB += iV;
                    }
                    break;
                case 53:
                    if (o(abstractC0724a, i12, i10)) {
                        iV = C0732i.D(i12, y(abstractC0724a, j));
                        iB += iV;
                    }
                    break;
                case 54:
                    if (o(abstractC0724a, i12, i10)) {
                        iV = C0732i.N(i12, y(abstractC0724a, j));
                        iB += iV;
                    }
                    break;
                case 55:
                    if (o(abstractC0724a, i12, i10)) {
                        iV = C0732i.B(i12, x(abstractC0724a, j));
                        iB += iV;
                    }
                    break;
                case 56:
                    if (o(abstractC0724a, i12, i10)) {
                        iV = C0732i.y(i12);
                        iB += iV;
                    }
                    break;
                case 57:
                    if (o(abstractC0724a, i12, i10)) {
                        iV = C0732i.x(i12);
                        iB += iV;
                    }
                    break;
                case 58:
                    if (o(abstractC0724a, i12, i10)) {
                        iV = C0732i.s(i12);
                        iB += iV;
                    }
                    break;
                case 59:
                    if (o(abstractC0724a, i12, i10)) {
                        Object object3 = unsafe.getObject(abstractC0724a, j);
                        iT = object3 instanceof C0729f ? C0732i.t(i12, (C0729f) object3) : C0732i.I(i12, (String) object3);
                        iB = iT + iB;
                    }
                    break;
                case 60:
                    if (o(abstractC0724a, i12, i10)) {
                        iV = b0.o(i12, unsafe.getObject(abstractC0724a, j), k(i10));
                        iB += iV;
                    }
                    break;
                case 61:
                    if (o(abstractC0724a, i12, i10)) {
                        iV = C0732i.t(i12, (C0729f) unsafe.getObject(abstractC0724a, j));
                        iB += iV;
                    }
                    break;
                case 62:
                    if (o(abstractC0724a, i12, i10)) {
                        iV = C0732i.L(i12, x(abstractC0724a, j));
                        iB += iV;
                    }
                    break;
                case 63:
                    if (o(abstractC0724a, i12, i10)) {
                        iV = C0732i.w(i12, x(abstractC0724a, j));
                        iB += iV;
                    }
                    break;
                case 64:
                    if (o(abstractC0724a, i12, i10)) {
                        iV = C0732i.E(i12);
                        iB += iV;
                    }
                    break;
                case 65:
                    if (o(abstractC0724a, i12, i10)) {
                        iV = C0732i.F(i12);
                        iB += iV;
                    }
                    break;
                case 66:
                    if (o(abstractC0724a, i12, i10)) {
                        iV = C0732i.G(i12, x(abstractC0724a, j));
                        iB += iV;
                    }
                    break;
                case 67:
                    if (o(abstractC0724a, i12, i10)) {
                        iV = C0732i.H(i12, y(abstractC0724a, j));
                        iB += iV;
                    }
                    break;
                case 68:
                    if (o(abstractC0724a, i12, i10)) {
                        iV = C0732i.A(i12, (AbstractC0724a) unsafe.getObject(abstractC0724a, j), k(i10));
                        iB += iV;
                    }
                    break;
            }
            i10 += 3;
        }
    }

    public final int m(AbstractC0724a abstractC0724a) {
        int iV;
        Unsafe unsafe = f9756p;
        int i7 = 0;
        int iB = 0;
        while (true) {
            int[] iArr = this.f9757a;
            if (i7 >= iArr.length) {
                this.f9767m.getClass();
                return ((AbstractC0743u) abstractC0724a).unknownFields.a() + iB;
            }
            int I10 = I(i7);
            int iH = H(I10);
            int i9 = iArr[i7];
            long j = I10 & 1048575;
            if (iH >= EnumC0739p.f9840b.a() && iH <= EnumC0739p.f9841c.a()) {
                int i10 = iArr[i7 + 2];
            }
            switch (iH) {
                case 0:
                    if (!n(abstractC0724a, i7)) {
                        i7 += 3;
                    } else {
                        iV = C0732i.v(i9);
                    }
                    break;
                case 1:
                    if (!n(abstractC0724a, i7)) {
                        i7 += 3;
                    } else {
                        iV = C0732i.z(i9);
                    }
                    break;
                case 2:
                    if (!n(abstractC0724a, i7)) {
                        i7 += 3;
                    } else {
                        iV = C0732i.D(i9, q0.j(abstractC0724a, j));
                    }
                    break;
                case 3:
                    if (!n(abstractC0724a, i7)) {
                        i7 += 3;
                    } else {
                        iV = C0732i.N(i9, q0.j(abstractC0724a, j));
                    }
                    break;
                case 4:
                    if (!n(abstractC0724a, i7)) {
                        i7 += 3;
                    } else {
                        iV = C0732i.B(i9, q0.i(abstractC0724a, j));
                    }
                    break;
                case 5:
                    if (!n(abstractC0724a, i7)) {
                        i7 += 3;
                    } else {
                        iV = C0732i.y(i9);
                    }
                    break;
                case 6:
                    if (!n(abstractC0724a, i7)) {
                        i7 += 3;
                    } else {
                        iV = C0732i.x(i9);
                    }
                    break;
                case 7:
                    if (!n(abstractC0724a, i7)) {
                        i7 += 3;
                    } else {
                        iV = C0732i.s(i9);
                    }
                    break;
                case 8:
                    if (!n(abstractC0724a, i7)) {
                        i7 += 3;
                    } else {
                        Object objK = q0.k(abstractC0724a, j);
                        iV = !(objK instanceof C0729f) ? C0732i.I(i9, (String) objK) : C0732i.t(i9, (C0729f) objK);
                    }
                    break;
                case 9:
                    if (!n(abstractC0724a, i7)) {
                        i7 += 3;
                    } else {
                        iV = b0.o(i9, q0.k(abstractC0724a, j), k(i7));
                    }
                    break;
                case 10:
                    if (!n(abstractC0724a, i7)) {
                        i7 += 3;
                    } else {
                        iV = C0732i.t(i9, (C0729f) q0.k(abstractC0724a, j));
                    }
                    break;
                case 11:
                    if (!n(abstractC0724a, i7)) {
                        i7 += 3;
                    } else {
                        iV = C0732i.L(i9, q0.i(abstractC0724a, j));
                    }
                    break;
                case 12:
                    if (!n(abstractC0724a, i7)) {
                        i7 += 3;
                    } else {
                        iV = C0732i.w(i9, q0.i(abstractC0724a, j));
                    }
                    break;
                case 13:
                    if (!n(abstractC0724a, i7)) {
                        i7 += 3;
                    } else {
                        iV = C0732i.E(i9);
                    }
                    break;
                case 14:
                    if (!n(abstractC0724a, i7)) {
                        i7 += 3;
                    } else {
                        iV = C0732i.F(i9);
                    }
                    break;
                case 15:
                    if (!n(abstractC0724a, i7)) {
                        i7 += 3;
                    } else {
                        iV = C0732i.G(i9, q0.i(abstractC0724a, j));
                    }
                    break;
                case 16:
                    if (!n(abstractC0724a, i7)) {
                        i7 += 3;
                    } else {
                        iV = C0732i.H(i9, q0.j(abstractC0724a, j));
                    }
                    break;
                case 17:
                    if (!n(abstractC0724a, i7)) {
                        i7 += 3;
                    } else {
                        iV = C0732i.A(i9, (AbstractC0724a) q0.k(abstractC0724a, j), k(i7));
                    }
                    break;
                case 18:
                    iV = b0.h(i9, p(abstractC0724a, j));
                    break;
                case 19:
                    iV = b0.f(i9, p(abstractC0724a, j));
                    break;
                case 20:
                    iV = b0.m(i9, p(abstractC0724a, j));
                    break;
                case 21:
                    iV = b0.x(i9, p(abstractC0724a, j));
                    break;
                case 22:
                    iV = b0.k(i9, p(abstractC0724a, j));
                    break;
                case 23:
                    iV = b0.h(i9, p(abstractC0724a, j));
                    break;
                case 24:
                    iV = b0.f(i9, p(abstractC0724a, j));
                    break;
                case 25:
                    iV = b0.a(i9, p(abstractC0724a, j));
                    break;
                case 26:
                    iV = b0.u(i9, p(abstractC0724a, j));
                    break;
                case 27:
                    iV = b0.p(i9, p(abstractC0724a, j), k(i7));
                    break;
                case 28:
                    iV = b0.c(i9, p(abstractC0724a, j));
                    break;
                case 29:
                    iV = b0.v(i9, p(abstractC0724a, j));
                    break;
                case 30:
                    iV = b0.d(i9, p(abstractC0724a, j));
                    break;
                case 31:
                    iV = b0.f(i9, p(abstractC0724a, j));
                    break;
                case 32:
                    iV = b0.h(i9, p(abstractC0724a, j));
                    break;
                case 33:
                    iV = b0.q(i9, p(abstractC0724a, j));
                    break;
                case 34:
                    iV = b0.s(i9, p(abstractC0724a, j));
                    break;
                case 35:
                    int i11 = b0.i((List) unsafe.getObject(abstractC0724a, j));
                    if (i11 > 0) {
                        iB = Z1.a.b(i11, C0732i.K(i9), i11, iB);
                    } else {
                        continue;
                    }
                    i7 += 3;
                    break;
                case 36:
                    int iG = b0.g((List) unsafe.getObject(abstractC0724a, j));
                    if (iG > 0) {
                        iB = Z1.a.b(iG, C0732i.K(i9), iG, iB);
                    } else {
                        continue;
                    }
                    i7 += 3;
                    break;
                case 37:
                    int iN = b0.n((List) unsafe.getObject(abstractC0724a, j));
                    if (iN > 0) {
                        iB = Z1.a.b(iN, C0732i.K(i9), iN, iB);
                    } else {
                        continue;
                    }
                    i7 += 3;
                    break;
                case 38:
                    int iY = b0.y((List) unsafe.getObject(abstractC0724a, j));
                    if (iY > 0) {
                        iB = Z1.a.b(iY, C0732i.K(i9), iY, iB);
                    } else {
                        continue;
                    }
                    i7 += 3;
                    break;
                case 39:
                    int iL = b0.l((List) unsafe.getObject(abstractC0724a, j));
                    if (iL > 0) {
                        iB = Z1.a.b(iL, C0732i.K(i9), iL, iB);
                    } else {
                        continue;
                    }
                    i7 += 3;
                    break;
                case 40:
                    int i12 = b0.i((List) unsafe.getObject(abstractC0724a, j));
                    if (i12 > 0) {
                        iB = Z1.a.b(i12, C0732i.K(i9), i12, iB);
                    } else {
                        continue;
                    }
                    i7 += 3;
                    break;
                case 41:
                    int iG2 = b0.g((List) unsafe.getObject(abstractC0724a, j));
                    if (iG2 > 0) {
                        iB = Z1.a.b(iG2, C0732i.K(i9), iG2, iB);
                    } else {
                        continue;
                    }
                    i7 += 3;
                    break;
                case 42:
                    int iB2 = b0.b((List) unsafe.getObject(abstractC0724a, j));
                    if (iB2 > 0) {
                        iB = Z1.a.b(iB2, C0732i.K(i9), iB2, iB);
                    } else {
                        continue;
                    }
                    i7 += 3;
                    break;
                case 43:
                    int iW = b0.w((List) unsafe.getObject(abstractC0724a, j));
                    if (iW > 0) {
                        iB = Z1.a.b(iW, C0732i.K(i9), iW, iB);
                    } else {
                        continue;
                    }
                    i7 += 3;
                    break;
                case 44:
                    int iE = b0.e((List) unsafe.getObject(abstractC0724a, j));
                    if (iE > 0) {
                        iB = Z1.a.b(iE, C0732i.K(i9), iE, iB);
                    } else {
                        continue;
                    }
                    i7 += 3;
                    break;
                case 45:
                    int iG3 = b0.g((List) unsafe.getObject(abstractC0724a, j));
                    if (iG3 > 0) {
                        iB = Z1.a.b(iG3, C0732i.K(i9), iG3, iB);
                    } else {
                        continue;
                    }
                    i7 += 3;
                    break;
                case 46:
                    int i13 = b0.i((List) unsafe.getObject(abstractC0724a, j));
                    if (i13 > 0) {
                        iB = Z1.a.b(i13, C0732i.K(i9), i13, iB);
                    } else {
                        continue;
                    }
                    i7 += 3;
                    break;
                case 47:
                    int iR = b0.r((List) unsafe.getObject(abstractC0724a, j));
                    if (iR > 0) {
                        iB = Z1.a.b(iR, C0732i.K(i9), iR, iB);
                    } else {
                        continue;
                    }
                    i7 += 3;
                    break;
                case 48:
                    int iT = b0.t((List) unsafe.getObject(abstractC0724a, j));
                    if (iT > 0) {
                        iB = Z1.a.b(iT, C0732i.K(i9), iT, iB);
                    } else {
                        continue;
                    }
                    i7 += 3;
                    break;
                case 49:
                    iV = b0.j(i9, p(abstractC0724a, j), k(i7));
                    break;
                case 50:
                    Object objK2 = q0.k(abstractC0724a, j);
                    Object objJ = j(i7);
                    this.f9768n.getClass();
                    iV = M.a(i9, objK2, objJ);
                    break;
                case 51:
                    if (!o(abstractC0724a, i9, i7)) {
                        i7 += 3;
                    } else {
                        iV = C0732i.v(i9);
                    }
                    break;
                case 52:
                    if (!o(abstractC0724a, i9, i7)) {
                        i7 += 3;
                    } else {
                        iV = C0732i.z(i9);
                    }
                    break;
                case 53:
                    if (!o(abstractC0724a, i9, i7)) {
                        i7 += 3;
                    } else {
                        iV = C0732i.D(i9, y(abstractC0724a, j));
                    }
                    break;
                case 54:
                    if (!o(abstractC0724a, i9, i7)) {
                        i7 += 3;
                    } else {
                        iV = C0732i.N(i9, y(abstractC0724a, j));
                    }
                    break;
                case 55:
                    if (!o(abstractC0724a, i9, i7)) {
                        i7 += 3;
                    } else {
                        iV = C0732i.B(i9, x(abstractC0724a, j));
                    }
                    break;
                case 56:
                    if (!o(abstractC0724a, i9, i7)) {
                        i7 += 3;
                    } else {
                        iV = C0732i.y(i9);
                    }
                    break;
                case 57:
                    if (!o(abstractC0724a, i9, i7)) {
                        i7 += 3;
                    } else {
                        iV = C0732i.x(i9);
                    }
                    break;
                case 58:
                    if (!o(abstractC0724a, i9, i7)) {
                        i7 += 3;
                    } else {
                        iV = C0732i.s(i9);
                    }
                    break;
                case 59:
                    if (!o(abstractC0724a, i9, i7)) {
                        i7 += 3;
                    } else {
                        Object objK3 = q0.k(abstractC0724a, j);
                        iV = !(objK3 instanceof C0729f) ? C0732i.I(i9, (String) objK3) : C0732i.t(i9, (C0729f) objK3);
                    }
                    break;
                case 60:
                    if (!o(abstractC0724a, i9, i7)) {
                        i7 += 3;
                    } else {
                        iV = b0.o(i9, q0.k(abstractC0724a, j), k(i7));
                    }
                    break;
                case 61:
                    if (!o(abstractC0724a, i9, i7)) {
                        i7 += 3;
                    } else {
                        iV = C0732i.t(i9, (C0729f) q0.k(abstractC0724a, j));
                    }
                    break;
                case 62:
                    if (!o(abstractC0724a, i9, i7)) {
                        i7 += 3;
                    } else {
                        iV = C0732i.L(i9, x(abstractC0724a, j));
                    }
                    break;
                case 63:
                    if (!o(abstractC0724a, i9, i7)) {
                        i7 += 3;
                    } else {
                        iV = C0732i.w(i9, x(abstractC0724a, j));
                    }
                    break;
                case 64:
                    if (!o(abstractC0724a, i9, i7)) {
                        i7 += 3;
                    } else {
                        iV = C0732i.E(i9);
                    }
                    break;
                case 65:
                    if (!o(abstractC0724a, i9, i7)) {
                        i7 += 3;
                    } else {
                        iV = C0732i.F(i9);
                    }
                    break;
                case 66:
                    if (!o(abstractC0724a, i9, i7)) {
                        i7 += 3;
                    } else {
                        iV = C0732i.G(i9, x(abstractC0724a, j));
                    }
                    break;
                case 67:
                    if (!o(abstractC0724a, i9, i7)) {
                        i7 += 3;
                    } else {
                        iV = C0732i.H(i9, y(abstractC0724a, j));
                    }
                    break;
                case 68:
                    if (!o(abstractC0724a, i9, i7)) {
                        i7 += 3;
                    } else {
                        iV = C0732i.A(i9, (AbstractC0724a) q0.k(abstractC0724a, j), k(i7));
                    }
                    break;
                default:
                    i7 += 3;
                    break;
            }
            iB = iV + iB;
            i7 += 3;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.a0
    public final void makeImmutable(Object obj) {
        int[] iArr;
        int i7;
        int i9 = this.f9765i;
        while (true) {
            iArr = this.f9764h;
            i7 = this.j;
            if (i9 >= i7) {
                break;
            }
            long jI = I(iArr[i9]) & 1048575;
            Object objI = q0.f9848c.i(obj, jI);
            if (objI != null) {
                this.f9768n.getClass();
                ((L) objI).f9750a = false;
                q0.r(obj, jI, objI);
            }
            i9++;
        }
        int length = iArr.length;
        while (i7 < length) {
            this.f9766l.a(obj, iArr[i7]);
            i7++;
        }
        this.f9767m.getClass();
        ((AbstractC0743u) obj).unknownFields.f9820e = false;
    }

    public final boolean n(Object obj, int i7) {
        if (!this.f9763g) {
            int i9 = this.f9757a[i7 + 2];
            return (q0.f9848c.g(obj, (long) (i9 & 1048575)) & (1 << (i9 >>> 20))) != 0;
        }
        int I10 = I(i7);
        long j = I10 & 1048575;
        switch (H(I10)) {
            case 0:
                return q0.f9848c.e(obj, j) != 0.0d;
            case 1:
                return q0.f9848c.f(obj, j) != 0.0f;
            case 2:
                return q0.f9848c.h(obj, j) != 0;
            case 3:
                return q0.f9848c.h(obj, j) != 0;
            case 4:
                return q0.f9848c.g(obj, j) != 0;
            case 5:
                return q0.f9848c.h(obj, j) != 0;
            case 6:
                return q0.f9848c.g(obj, j) != 0;
            case 7:
                return q0.f9848c.c(obj, j);
            case 8:
                Object objI = q0.f9848c.i(obj, j);
                if (objI instanceof String) {
                    return !((String) objI).isEmpty();
                }
                if (objI instanceof C0729f) {
                    return !C0729f.f9799c.equals(objI);
                }
                throw new IllegalArgumentException();
            case 9:
                return q0.f9848c.i(obj, j) != null;
            case 10:
                return !C0729f.f9799c.equals(q0.f9848c.i(obj, j));
            case 11:
                return q0.f9848c.g(obj, j) != 0;
            case 12:
                return q0.f9848c.g(obj, j) != 0;
            case 13:
                return q0.f9848c.g(obj, j) != 0;
            case 14:
                return q0.f9848c.h(obj, j) != 0;
            case 15:
                return q0.f9848c.g(obj, j) != 0;
            case 16:
                return q0.f9848c.h(obj, j) != 0;
            case 17:
                return q0.f9848c.i(obj, j) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    @Override // androidx.datastore.preferences.protobuf.a0
    public final Object newInstance() {
        this.k.getClass();
        return ((AbstractC0743u) this.f9761e).d(4);
    }

    public final boolean o(Object obj, int i7, int i9) {
        return q0.f9848c.g(obj, (long) (this.f9757a[i9 + 2] & 1048575)) == i7;
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x05f1 A[Catch: all -> 0x024d, TryCatch #3 {all -> 0x024d, blocks: (B:132:0x05ec, B:134:0x05f1, B:136:0x05f8, B:138:0x05ff, B:73:0x0248, B:76:0x0250, B:77:0x0260, B:78:0x0270, B:79:0x0280, B:80:0x0290, B:81:0x02a6, B:82:0x02b6, B:83:0x02c6, B:84:0x02d6, B:85:0x02e6, B:86:0x02f6, B:87:0x0306, B:88:0x0316, B:89:0x0326, B:90:0x0336, B:91:0x0346, B:92:0x0356, B:93:0x0366, B:94:0x0376, B:95:0x038c, B:96:0x039c, B:97:0x03ac, B:98:0x03c0, B:99:0x03c8, B:100:0x03d8, B:101:0x03e8, B:102:0x03f8, B:103:0x0408, B:104:0x0418, B:105:0x0428, B:106:0x0438, B:107:0x0448, B:109:0x0451, B:110:0x046e, B:111:0x0482, B:112:0x0495, B:113:0x04a8, B:114:0x04bb, B:115:0x04ce, B:116:0x04e4, B:117:0x04f7, B:118:0x050a, B:120:0x0513, B:121:0x0530, B:122:0x0544, B:123:0x054f, B:124:0x0564, B:125:0x0577, B:126:0x058a, B:127:0x059d, B:128:0x05b0, B:129:0x05c2, B:130:0x05d6), top: B:160:0x05ec }] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0605 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void q(androidx.datastore.preferences.protobuf.i0 r18, java.lang.Object r19, E5.h r20, androidx.datastore.preferences.protobuf.C0735l r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1730
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.Q.q(androidx.datastore.preferences.protobuf.i0, java.lang.Object, E5.h, androidx.datastore.preferences.protobuf.l):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x009b, code lost:
    
        r10.put(r2, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x009e, code lost:
    
        r0.d(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a1, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void r(java.lang.Object r9, int r10, java.lang.Object r11, androidx.datastore.preferences.protobuf.C0735l r12, E5.h r13) throws androidx.datastore.preferences.protobuf.C0747y {
        /*
            r8 = this;
            int r10 = r8.I(r10)
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r10 = r10 & r0
            long r0 = (long) r10
            androidx.datastore.preferences.protobuf.p0 r10 = androidx.datastore.preferences.protobuf.q0.f9848c
            java.lang.Object r10 = r10.i(r9, r0)
            androidx.datastore.preferences.protobuf.M r2 = r8.f9768n
            if (r10 != 0) goto L20
            r2.getClass()
            androidx.datastore.preferences.protobuf.L r10 = androidx.datastore.preferences.protobuf.L.f9749b
            androidx.datastore.preferences.protobuf.L r10 = r10.b()
            androidx.datastore.preferences.protobuf.q0.r(r9, r0, r10)
            goto L37
        L20:
            r2.getClass()
            r3 = r10
            androidx.datastore.preferences.protobuf.L r3 = (androidx.datastore.preferences.protobuf.L) r3
            boolean r3 = r3.f9750a
            if (r3 != 0) goto L37
            androidx.datastore.preferences.protobuf.L r3 = androidx.datastore.preferences.protobuf.L.f9749b
            androidx.datastore.preferences.protobuf.L r3 = r3.b()
            androidx.datastore.preferences.protobuf.M.b(r3, r10)
            androidx.datastore.preferences.protobuf.q0.r(r9, r0, r3)
            r10 = r3
        L37:
            r2.getClass()
            androidx.datastore.preferences.protobuf.L r10 = (androidx.datastore.preferences.protobuf.L) r10
            androidx.datastore.preferences.protobuf.K r11 = (androidx.datastore.preferences.protobuf.K) r11
            androidx.datastore.preferences.protobuf.J r9 = r11.f9748a
            r11 = 2
            r13.S(r11)
            java.lang.Object r0 = r13.f2366d
            androidx.datastore.preferences.protobuf.g r0 = (androidx.datastore.preferences.protobuf.C0730g) r0
            int r1 = r0.A()
            int r1 = r0.e(r1)
            java.lang.String r2 = ""
            m0.i r3 = r9.f9747c
            r4 = r3
        L55:
            int r5 = r13.c()     // Catch: java.lang.Throwable -> L79
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r5 == r6) goto L9b
            boolean r6 = r0.c()     // Catch: java.lang.Throwable -> L79
            if (r6 == 0) goto L65
            goto L9b
        L65:
            r6 = 1
            java.lang.String r7 = "Unable to parse map entry."
            if (r5 == r6) goto L86
            if (r5 == r11) goto L7b
            boolean r5 = r13.T()     // Catch: java.lang.Throwable -> L79 androidx.datastore.preferences.protobuf.C0747y -> L8e
            if (r5 == 0) goto L73
            goto L55
        L73:
            androidx.datastore.preferences.protobuf.z r5 = new androidx.datastore.preferences.protobuf.z     // Catch: java.lang.Throwable -> L79 androidx.datastore.preferences.protobuf.C0747y -> L8e
            r5.<init>(r7)     // Catch: java.lang.Throwable -> L79 androidx.datastore.preferences.protobuf.C0747y -> L8e
            throw r5     // Catch: java.lang.Throwable -> L79 androidx.datastore.preferences.protobuf.C0747y -> L8e
        L79:
            r9 = move-exception
            goto La2
        L7b:
            androidx.datastore.preferences.protobuf.w0 r5 = r9.f9746b     // Catch: java.lang.Throwable -> L79 androidx.datastore.preferences.protobuf.C0747y -> L8e
            java.lang.Class r6 = r3.getClass()     // Catch: java.lang.Throwable -> L79 androidx.datastore.preferences.protobuf.C0747y -> L8e
            java.lang.Object r4 = r13.n(r5, r6, r12)     // Catch: java.lang.Throwable -> L79 androidx.datastore.preferences.protobuf.C0747y -> L8e
            goto L55
        L86:
            androidx.datastore.preferences.protobuf.u0 r5 = r9.f9745a     // Catch: java.lang.Throwable -> L79 androidx.datastore.preferences.protobuf.C0747y -> L8e
            r6 = 0
            java.lang.Object r2 = r13.n(r5, r6, r6)     // Catch: java.lang.Throwable -> L79 androidx.datastore.preferences.protobuf.C0747y -> L8e
            goto L55
        L8e:
            boolean r5 = r13.T()     // Catch: java.lang.Throwable -> L79
            if (r5 == 0) goto L95
            goto L55
        L95:
            androidx.datastore.preferences.protobuf.z r9 = new androidx.datastore.preferences.protobuf.z     // Catch: java.lang.Throwable -> L79
            r9.<init>(r7)     // Catch: java.lang.Throwable -> L79
            throw r9     // Catch: java.lang.Throwable -> L79
        L9b:
            r10.put(r2, r4)     // Catch: java.lang.Throwable -> L79
            r0.d(r1)
            return
        La2:
            r0.d(r1)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.Q.r(java.lang.Object, int, java.lang.Object, androidx.datastore.preferences.protobuf.l, E5.h):void");
    }

    public final void s(AbstractC0743u abstractC0743u, AbstractC0743u abstractC0743u2, int i7) {
        long jI = I(i7) & 1048575;
        if (n(abstractC0743u2, i7)) {
            p0 p0Var = q0.f9848c;
            Object objI = p0Var.i(abstractC0743u, jI);
            Object objI2 = p0Var.i(abstractC0743u2, jI);
            if (objI != null && objI2 != null) {
                q0.r(abstractC0743u, jI, AbstractC0746x.c(objI, objI2));
                F(abstractC0743u, i7);
            } else if (objI2 != null) {
                q0.r(abstractC0743u, jI, objI2);
                F(abstractC0743u, i7);
            }
        }
    }

    public final void t(AbstractC0743u abstractC0743u, AbstractC0743u abstractC0743u2, int i7) {
        int I10 = I(i7);
        int i9 = this.f9757a[i7];
        long j = I10 & 1048575;
        if (o(abstractC0743u2, i9, i7)) {
            p0 p0Var = q0.f9848c;
            Object objI = p0Var.i(abstractC0743u, j);
            Object objI2 = p0Var.i(abstractC0743u2, j);
            if (objI != null && objI2 != null) {
                q0.r(abstractC0743u, j, AbstractC0746x.c(objI, objI2));
                G(abstractC0743u, i9, i7);
            } else if (objI2 != null) {
                q0.r(abstractC0743u, j, objI2);
                G(abstractC0743u, i9, i7);
            }
        }
    }

    public final int z(int i7) {
        if (i7 < this.f9759c || i7 > this.f9760d) {
            return -1;
        }
        int[] iArr = this.f9757a;
        int length = (iArr.length / 3) - 1;
        int i9 = 0;
        while (i9 <= length) {
            int i10 = (length + i9) >>> 1;
            int i11 = i10 * 3;
            int i12 = iArr[i11];
            if (i7 == i12) {
                return i11;
            }
            if (i7 < i12) {
                length = i10 - 1;
            } else {
                i9 = i10 + 1;
            }
        }
        return -1;
    }
}
