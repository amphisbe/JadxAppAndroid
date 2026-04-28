package j1;

import A0.t;
import A0.u;
import android.text.SpannableStringBuilder;
import android.util.Log;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public final class f extends h {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final u f33359g = new u();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final t f33360h = new t();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f33361i = -1;
    public final int j;
    public final e[] k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public e f33362l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public List f33363m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public List f33364n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public t f33365o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f33366p;

    public f(int i7, List list) {
        this.j = i7 == -1 ? 1 : i7;
        if (list != null && list.size() == 1 && ((byte[]) list.get(0)).length == 1) {
            byte b8 = ((byte[]) list.get(0))[0];
        }
        this.k = new e[8];
        for (int i9 = 0; i9 < 8; i9++) {
            this.k[i9] = new e();
        }
        this.f33362l = this.k[0];
    }

    @Override // j1.h
    public final Z6.a a() {
        List list = this.f33363m;
        this.f33364n = list;
        list.getClass();
        return new Z6.a(list, 18);
    }

    @Override // j1.h
    public final void c(g gVar) {
        ByteBuffer byteBuffer = gVar.f2059d;
        byteBuffer.getClass();
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        u uVar = this.f33359g;
        uVar.w(bArrArray, iLimit);
        while (uVar.a() >= 3) {
            int iO = uVar.o();
            int i7 = iO & 3;
            boolean z3 = (iO & 4) == 4;
            byte bO = (byte) uVar.o();
            byte bO2 = (byte) uVar.o();
            if (i7 == 2 || i7 == 3) {
                if (z3) {
                    if (i7 == 3) {
                        f();
                        int i9 = (bO & 192) >> 6;
                        int i10 = this.f33361i;
                        if (i10 != -1 && i9 != (i10 + 1) % 4) {
                            h();
                            int i11 = this.f33361i;
                            StringBuilder sb2 = new StringBuilder(71);
                            sb2.append("Sequence number discontinuity. previous=");
                            sb2.append(i11);
                            sb2.append(" current=");
                            sb2.append(i9);
                            Log.w("Cea708Decoder", sb2.toString());
                        }
                        this.f33361i = i9;
                        int i12 = bO & 63;
                        if (i12 == 0) {
                            i12 = 64;
                        }
                        t tVar = new t(i9, i12);
                        this.f33365o = tVar;
                        tVar.f67e = 1;
                        tVar.f64b[0] = bO2;
                    } else {
                        A0.b.e(i7 == 2);
                        t tVar2 = this.f33365o;
                        if (tVar2 == null) {
                            Log.e("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr = tVar2.f64b;
                            int i13 = tVar2.f67e;
                            int i14 = i13 + 1;
                            tVar2.f67e = i14;
                            bArr[i13] = bO;
                            tVar2.f67e = i13 + 2;
                            bArr[i14] = bO2;
                        }
                    }
                    t tVar3 = this.f33365o;
                    if (tVar3.f67e == (tVar3.f66d * 2) - 1) {
                        f();
                    }
                }
            }
        }
    }

    @Override // j1.h
    public final boolean e() {
        return this.f33363m != this.f33364n;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void f() {
        int i7;
        String str;
        boolean z3;
        int i9;
        int i10;
        char c5;
        String str2;
        t tVar = this.f33365o;
        if (tVar == null) {
            return;
        }
        int i11 = tVar.f67e;
        int i12 = 2;
        int i13 = (tVar.f66d * 2) - 1;
        String str3 = "Cea708Decoder";
        if (i11 != i13) {
            StringBuilder sb2 = new StringBuilder(115);
            sb2.append("DtvCcPacket ended prematurely; size is ");
            sb2.append(i13);
            sb2.append(", but current index is ");
            sb2.append(i11);
            sb2.append(" (sequence number ");
            sb2.append(tVar.f65c);
            sb2.append(");");
            Log.d("Cea708Decoder", sb2.toString());
        }
        t tVar2 = this.f33365o;
        byte[] bArr = tVar2.f64b;
        int i14 = tVar2.f67e;
        t tVar3 = this.f33360h;
        tVar3.m(bArr, i14);
        int i15 = 3;
        int iH = tVar3.h(3);
        int iH2 = tVar3.h(5);
        int i16 = 7;
        if (iH == 7) {
            tVar3.q(2);
            iH = tVar3.h(6);
            if (iH < 7) {
                AbstractC4549a.m(44, iH, "Invalid extended service number: ", "Cea708Decoder");
            }
        }
        if (iH2 == 0) {
            if (iH != 0) {
                StringBuilder sb3 = new StringBuilder(59);
                sb3.append("serviceNumber is non-zero (");
                sb3.append(iH);
                sb3.append(") when blockSize is 0");
                Log.w("Cea708Decoder", sb3.toString());
            }
        } else if (iH == this.j) {
            boolean z7 = false;
            while (tVar3.b() > 0) {
                int iH3 = tVar3.h(8);
                if (iH3 != 16) {
                    if (iH3 <= 31) {
                        if (iH3 != 0) {
                            if (iH3 == i15) {
                                this.f33363m = g();
                            } else if (iH3 != 8) {
                                switch (iH3) {
                                    case 12:
                                        h();
                                        break;
                                    case 13:
                                        this.f33362l.a('\n');
                                        break;
                                    case 14:
                                        break;
                                    default:
                                        if (iH3 >= 17 && iH3 <= 23) {
                                            AbstractC4549a.m(55, iH3, "Currently unsupported COMMAND_EXT1 Command: ", str3);
                                            tVar3.q(8);
                                        } else if (iH3 < 24 || iH3 > 31) {
                                            AbstractC4549a.m(31, iH3, "Invalid C0 command: ", str3);
                                        } else {
                                            AbstractC4549a.m(54, iH3, "Currently unsupported COMMAND_P16 Command: ", str3);
                                            tVar3.q(16);
                                        }
                                        break;
                                }
                            } else {
                                SpannableStringBuilder spannableStringBuilder = this.f33362l.f33340b;
                                int length = spannableStringBuilder.length();
                                if (length > 0) {
                                    spannableStringBuilder.delete(length - 1, length);
                                }
                            }
                        }
                        i10 = i12;
                        i9 = i16;
                    } else if (iH3 <= 127) {
                        if (iH3 == 127) {
                            this.f33362l.a((char) 9835);
                        } else {
                            this.f33362l.a((char) (iH3 & 255));
                        }
                        i10 = i12;
                        i9 = i16;
                        z7 = true;
                    } else {
                        if (iH3 <= 159) {
                            e[] eVarArr = this.k;
                            switch (iH3) {
                                case 128:
                                case 129:
                                case 130:
                                case 131:
                                case 132:
                                case 133:
                                case 134:
                                case 135:
                                    i7 = i15;
                                    str2 = str3;
                                    z3 = true;
                                    int i17 = iH3 - 128;
                                    if (this.f33366p != i17) {
                                        this.f33366p = i17;
                                        this.f33362l = eVarArr[i17];
                                    }
                                    break;
                                case 136:
                                    i7 = i15;
                                    str2 = str3;
                                    z3 = true;
                                    for (int i18 = 1; i18 <= 8; i18++) {
                                        if (tVar3.g()) {
                                            e eVar = eVarArr[8 - i18];
                                            eVar.f33339a.clear();
                                            eVar.f33340b.clear();
                                            eVar.f33352p = -1;
                                            eVar.f33353q = -1;
                                            eVar.f33354r = -1;
                                            eVar.f33356t = -1;
                                            eVar.f33358v = 0;
                                        }
                                    }
                                    break;
                                case 137:
                                    i7 = i15;
                                    str2 = str3;
                                    for (int i19 = 1; i19 <= 8; i19++) {
                                        if (tVar3.g()) {
                                            eVarArr[8 - i19].f33342d = true;
                                        }
                                    }
                                    z3 = true;
                                    break;
                                case 138:
                                    i7 = i15;
                                    str2 = str3;
                                    for (int i20 = 1; i20 <= 8; i20++) {
                                        if (tVar3.g()) {
                                            eVarArr[8 - i20].f33342d = false;
                                        }
                                    }
                                    z3 = true;
                                    break;
                                case 139:
                                    i7 = i15;
                                    str2 = str3;
                                    for (int i21 = 1; i21 <= 8; i21++) {
                                        if (tVar3.g()) {
                                            eVarArr[8 - i21].f33342d = !r2.f33342d;
                                        }
                                    }
                                    z3 = true;
                                    break;
                                case 140:
                                    i7 = i15;
                                    str2 = str3;
                                    for (int i22 = 1; i22 <= 8; i22++) {
                                        if (tVar3.g()) {
                                            eVarArr[8 - i22].d();
                                        }
                                    }
                                    z3 = true;
                                    break;
                                case 141:
                                    i7 = i15;
                                    str2 = str3;
                                    tVar3.q(8);
                                    z3 = true;
                                    break;
                                case 142:
                                    i7 = i15;
                                    str2 = str3;
                                    z3 = true;
                                    break;
                                case 143:
                                    i7 = i15;
                                    str2 = str3;
                                    h();
                                    z3 = true;
                                    break;
                                case 144:
                                    str2 = str3;
                                    if (this.f33362l.f33341c) {
                                        tVar3.h(4);
                                        tVar3.h(2);
                                        tVar3.h(2);
                                        boolean zG = tVar3.g();
                                        boolean zG2 = tVar3.g();
                                        i7 = 3;
                                        tVar3.h(3);
                                        tVar3.h(3);
                                        this.f33362l.e(zG, zG2);
                                        z3 = true;
                                    } else {
                                        tVar3.q(16);
                                        i7 = 3;
                                        z3 = true;
                                    }
                                    break;
                                case 145:
                                    str2 = str3;
                                    if (this.f33362l.f33341c) {
                                        int iC = e.c(tVar3.h(2), tVar3.h(2), tVar3.h(2), tVar3.h(2));
                                        int iC2 = e.c(tVar3.h(2), tVar3.h(2), tVar3.h(2), tVar3.h(2));
                                        tVar3.q(2);
                                        e.c(tVar3.h(2), tVar3.h(2), tVar3.h(2), 0);
                                        this.f33362l.f(iC, iC2);
                                    } else {
                                        tVar3.q(24);
                                    }
                                    i7 = 3;
                                    z3 = true;
                                    break;
                                case 146:
                                    str2 = str3;
                                    if (this.f33362l.f33341c) {
                                        tVar3.q(4);
                                        int iH4 = tVar3.h(4);
                                        tVar3.q(2);
                                        tVar3.h(6);
                                        e eVar2 = this.f33362l;
                                        if (eVar2.f33358v != iH4) {
                                            eVar2.a('\n');
                                        }
                                        eVar2.f33358v = iH4;
                                    } else {
                                        tVar3.q(16);
                                    }
                                    i7 = 3;
                                    z3 = true;
                                    break;
                                case 147:
                                case 148:
                                case 149:
                                case 150:
                                default:
                                    AbstractC4549a.m(31, iH3, "Invalid C1 command: ", str3);
                                    i7 = i15;
                                    str2 = str3;
                                    z3 = true;
                                    break;
                                case 151:
                                    str2 = str3;
                                    if (this.f33362l.f33341c) {
                                        int iC3 = e.c(tVar3.h(2), tVar3.h(2), tVar3.h(2), tVar3.h(2));
                                        tVar3.h(2);
                                        e.c(tVar3.h(2), tVar3.h(2), tVar3.h(2), 0);
                                        tVar3.g();
                                        tVar3.g();
                                        tVar3.h(2);
                                        tVar3.h(2);
                                        int iH5 = tVar3.h(2);
                                        tVar3.q(8);
                                        e eVar3 = this.f33362l;
                                        eVar3.f33351o = iC3;
                                        eVar3.f33348l = iH5;
                                    } else {
                                        tVar3.q(32);
                                    }
                                    i7 = 3;
                                    z3 = true;
                                    break;
                                case 152:
                                case 153:
                                case 154:
                                case 155:
                                case 156:
                                case 157:
                                case 158:
                                case 159:
                                    int i23 = iH3 - 152;
                                    e eVar4 = eVarArr[i23];
                                    tVar3.q(i12);
                                    boolean zG3 = tVar3.g();
                                    boolean zG4 = tVar3.g();
                                    tVar3.g();
                                    int iH6 = tVar3.h(i15);
                                    boolean zG5 = tVar3.g();
                                    int iH7 = tVar3.h(i16);
                                    int iH8 = tVar3.h(8);
                                    int iH9 = tVar3.h(4);
                                    int iH10 = tVar3.h(4);
                                    tVar3.q(i12);
                                    tVar3.h(6);
                                    tVar3.q(i12);
                                    int iH11 = tVar3.h(3);
                                    str2 = str3;
                                    int iH12 = tVar3.h(3);
                                    eVar4.f33341c = true;
                                    eVar4.f33342d = zG3;
                                    eVar4.k = zG4;
                                    eVar4.f33343e = iH6;
                                    eVar4.f33344f = zG5;
                                    eVar4.f33345g = iH7;
                                    eVar4.f33346h = iH8;
                                    eVar4.f33347i = iH9;
                                    int i24 = iH10 + 1;
                                    if (eVar4.j != i24) {
                                        eVar4.j = i24;
                                        while (true) {
                                            ArrayList arrayList = eVar4.f33339a;
                                            if ((zG4 && arrayList.size() >= eVar4.j) || arrayList.size() >= 15) {
                                                arrayList.remove(0);
                                            }
                                        }
                                    }
                                    if (iH11 != 0 && eVar4.f33349m != iH11) {
                                        eVar4.f33349m = iH11;
                                        int i25 = iH11 - 1;
                                        int i26 = e.f33331C[i25];
                                        boolean z10 = e.f33330B[i25];
                                        int i27 = e.f33338z[i25];
                                        int i28 = e.f33329A[i25];
                                        int i29 = e.f33337y[i25];
                                        eVar4.f33351o = i26;
                                        eVar4.f33348l = i29;
                                    }
                                    if (iH12 != 0 && eVar4.f33350n != iH12) {
                                        eVar4.f33350n = iH12;
                                        int i30 = iH12 - 1;
                                        int i31 = e.f33333E[i30];
                                        int i32 = e.f33332D[i30];
                                        eVar4.e(false, false);
                                        eVar4.f(e.f33335w, e.f33334F[i30]);
                                    }
                                    if (this.f33366p != i23) {
                                        this.f33366p = i23;
                                        this.f33362l = eVarArr[i23];
                                    }
                                    i7 = 3;
                                    z3 = true;
                                    break;
                            }
                        } else {
                            i7 = i15;
                            str2 = str3;
                            z3 = true;
                            if (iH3 <= 255) {
                                this.f33362l.a((char) (iH3 & 255));
                            } else {
                                str = str2;
                                AbstractC4549a.m(33, iH3, "Invalid base command: ", str);
                                i9 = 7;
                                i10 = 2;
                                c5 = 6;
                            }
                        }
                        z7 = z3;
                        str = str2;
                        i9 = 7;
                        i10 = 2;
                        c5 = 6;
                    }
                    c5 = 6;
                    i7 = i15;
                    str = str3;
                    z3 = true;
                } else {
                    i7 = i15;
                    str = str3;
                    z3 = true;
                    int iH13 = tVar3.h(8);
                    if (iH13 <= 31) {
                        i9 = 7;
                        if (iH13 > 7) {
                            if (iH13 <= 15) {
                                tVar3.q(8);
                            } else if (iH13 <= 23) {
                                tVar3.q(16);
                            } else if (iH13 <= 31) {
                                tVar3.q(24);
                            }
                        }
                    } else {
                        i9 = 7;
                        if (iH13 <= 127) {
                            if (iH13 == 32) {
                                this.f33362l.a(' ');
                            } else if (iH13 == 33) {
                                this.f33362l.a((char) 160);
                            } else if (iH13 == 37) {
                                this.f33362l.a((char) 8230);
                            } else if (iH13 == 42) {
                                this.f33362l.a((char) 352);
                            } else if (iH13 == 44) {
                                this.f33362l.a((char) 338);
                            } else if (iH13 == 63) {
                                this.f33362l.a((char) 376);
                            } else if (iH13 == 57) {
                                this.f33362l.a((char) 8482);
                            } else if (iH13 == 58) {
                                this.f33362l.a((char) 353);
                            } else if (iH13 == 60) {
                                this.f33362l.a((char) 339);
                            } else if (iH13 != 61) {
                                switch (iH13) {
                                    case 48:
                                        this.f33362l.a((char) 9608);
                                        break;
                                    case 49:
                                        this.f33362l.a((char) 8216);
                                        break;
                                    case 50:
                                        this.f33362l.a((char) 8217);
                                        break;
                                    case 51:
                                        this.f33362l.a((char) 8220);
                                        break;
                                    case 52:
                                        this.f33362l.a((char) 8221);
                                        break;
                                    case 53:
                                        this.f33362l.a((char) 8226);
                                        break;
                                    default:
                                        switch (iH13) {
                                            case 118:
                                                this.f33362l.a((char) 8539);
                                                break;
                                            case 119:
                                                this.f33362l.a((char) 8540);
                                                break;
                                            case 120:
                                                this.f33362l.a((char) 8541);
                                                break;
                                            case 121:
                                                this.f33362l.a((char) 8542);
                                                break;
                                            case 122:
                                                this.f33362l.a((char) 9474);
                                                break;
                                            case 123:
                                                this.f33362l.a((char) 9488);
                                                break;
                                            case 124:
                                                this.f33362l.a((char) 9492);
                                                break;
                                            case 125:
                                                this.f33362l.a((char) 9472);
                                                break;
                                            case 126:
                                                this.f33362l.a((char) 9496);
                                                break;
                                            case 127:
                                                this.f33362l.a((char) 9484);
                                                break;
                                            default:
                                                AbstractC4549a.m(33, iH13, "Invalid G2 character: ", str);
                                                break;
                                        }
                                        break;
                                }
                            } else {
                                this.f33362l.a((char) 8480);
                            }
                            z7 = true;
                        } else if (iH13 > 159) {
                            i10 = 2;
                            c5 = 6;
                            if (iH13 <= 255) {
                                if (iH13 == 160) {
                                    this.f33362l.a((char) 13252);
                                } else {
                                    AbstractC4549a.m(33, iH13, "Invalid G3 character: ", str);
                                    this.f33362l.a('_');
                                }
                                z7 = true;
                            } else {
                                AbstractC4549a.m(37, iH13, "Invalid extended command: ", str);
                            }
                        } else if (iH13 <= 135) {
                            tVar3.q(32);
                        } else if (iH13 <= 143) {
                            tVar3.q(40);
                        } else if (iH13 <= 159) {
                            i10 = 2;
                            tVar3.q(2);
                            c5 = 6;
                            tVar3.q(tVar3.h(6) * 8);
                        }
                    }
                    i10 = 2;
                    c5 = 6;
                }
                i15 = i7;
                str3 = str;
                i16 = i9;
                i12 = i10;
            }
            if (z7) {
                this.f33363m = g();
            }
        }
        this.f33365o = null;
    }

    @Override // j1.h, E0.c
    public final void flush() {
        super.flush();
        this.f33363m = null;
        this.f33364n = null;
        this.f33366p = 0;
        this.f33362l = this.k[0];
        h();
        this.f33365o = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List g() {
        /*
            Method dump skipped, instruction units count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j1.f.g():java.util.List");
    }

    public final void h() {
        for (int i7 = 0; i7 < 8; i7++) {
            this.k[i7].d();
        }
    }
}
