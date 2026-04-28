package Gb;

import android.util.SparseArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import ka.InterfaceC3818m;
import ka.W;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import qa.C4280B;
import r1.C4311C;
import r1.C4313E;
import t.AbstractC4428f;
import w1.AbstractC4549a;
import wa.C4568a;
import wa.InterfaceC4572e;
import xa.C4610E;
import za.InterfaceC4752e;

/* JADX INFO: loaded from: classes4.dex */
public final class y implements r1.z, InterfaceC4572e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f3478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f3479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f3481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f3482f;

    public y(int i7, String str, String str2, String str3, String str4) {
        this.f3477a = 1;
        this.f3478b = str;
        this.f3479c = str2;
        this.f3480d = i7;
        this.f3481e = str3;
        this.f3482f = str4;
    }

    public static /* synthetic */ void s(y yVar, String str, int i7, String str2, int i9) {
        if ((i9 & 2) != 0) {
            i7 = yVar.f3480d;
        }
        if ((i9 & 4) != 0) {
            str2 = "";
        }
        yVar.r(i7, str, str2);
        throw null;
    }

    public boolean A() {
        int iZ = z();
        String str = (String) this.f3479c;
        if (iZ == str.length() || iZ == -1 || str.charAt(iZ) != ',') {
            return false;
        }
        this.f3480d++;
        return true;
    }

    public boolean B() {
        int iY = y(z());
        String str = (String) this.f3479c;
        int length = str.length() - iY;
        if (length < 4 || iY == -1) {
            return true;
        }
        for (int i7 = 0; i7 < 4; i7++) {
            if ("null".charAt(i7) != str.charAt(iY + i7)) {
                return true;
            }
        }
        if (length > 4 && l.g(str.charAt(iY + 4)) == 0) {
            return true;
        }
        this.f3480d = iY + 4;
        return false;
    }

    public void C(char c5) {
        int i7 = this.f3480d - 1;
        this.f3480d = i7;
        if (i7 >= 0 && c5 == '\"' && Intrinsics.areEqual(o(), "null")) {
            r(this.f3480d - 4, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}` builder to coerce nulls to default values.");
            throw null;
        }
        t(l.g(c5));
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x012d  */
    @Override // r1.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(A0.u r28) {
        /*
            Method dump skipped, instruction units count: 695
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Gb.y.a(A0.u):void");
    }

    @Override // r1.z
    public void b(A0.y yVar, R0.p pVar, C4313E c4313e) {
    }

    @Override // wa.InterfaceC4572e
    public W c(C4280B javaTypeParameter) {
        Intrinsics.checkNotNullParameter(javaTypeParameter, "javaTypeParameter");
        C4610E c4610e = (C4610E) ((Ya.j) this.f3482f).invoke(javaTypeParameter);
        return c4610e != null ? c4610e : ((InterfaceC4572e) ((A5.e) this.f3481e).f191c).c(javaTypeParameter);
    }

    public int d(CharSequence charSequence, int i7) {
        int i9 = i7 + 4;
        if (i9 < charSequence.length()) {
            ((StringBuilder) this.f3482f).append((char) (u(charSequence, i7 + 3) + (u(charSequence, i7) << 12) + (u(charSequence, i7 + 1) << 8) + (u(charSequence, i7 + 2) << 4)));
            return i9;
        }
        this.f3480d = i7;
        if (i9 < charSequence.length()) {
            return d(charSequence, this.f3480d);
        }
        s(this, "Unexpected EOF during unicode escape", 0, null, 6);
        throw null;
    }

    public boolean e() {
        int i7 = this.f3480d;
        if (i7 == -1) {
            return false;
        }
        while (true) {
            String str = (String) this.f3479c;
            if (i7 >= str.length()) {
                this.f3480d = i7;
                return false;
            }
            char cCharAt = str.charAt(i7);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f3480d = i7;
                return !(cCharAt == '}' || cCharAt == ']' || cCharAt == ':' || cCharAt == ',');
            }
            i7++;
        }
    }

    public boolean f(int i7) {
        int iY = y(i7);
        String str = (String) this.f3479c;
        if (iY >= str.length() || iY == -1) {
            s(this, "EOF", 0, null, 6);
            throw null;
        }
        int i9 = iY + 1;
        int iCharAt = str.charAt(iY) | ' ';
        if (iCharAt == 102) {
            g(i9, "alse");
            return false;
        }
        if (iCharAt == 116) {
            g(i9, "rue");
            return true;
        }
        s(this, "Expected valid boolean literal prefix, but had '" + o() + '\'', 0, null, 6);
        throw null;
    }

    public void g(int i7, String str) {
        String str2 = (String) this.f3479c;
        if (str2.length() - i7 < str.length()) {
            s(this, "Unexpected end of boolean literal", 0, null, 6);
            throw null;
        }
        int length = str.length();
        for (int i9 = 0; i9 < length; i9++) {
            if (str.charAt(i9) != (str2.charAt(i7 + i9) | ' ')) {
                s(this, "Expected valid boolean literal prefix, but had '" + o() + '\'', 0, null, 6);
                throw null;
            }
        }
        this.f3480d = str.length() + i7;
    }

    public String h() {
        l('\"');
        int i7 = this.f3480d;
        String source = (String) this.f3479c;
        int iO = mb.u.O(source, '\"', i7, false, 4);
        if (iO == -1) {
            t((byte) 1);
            throw null;
        }
        int i9 = i7;
        while (i9 < iO) {
            if (source.charAt(i9) == '\\') {
                int iY = this.f3480d;
                Intrinsics.checkNotNullParameter(source, "source");
                char cCharAt = source.charAt(i9);
                boolean z3 = false;
                while (cCharAt != '\"') {
                    if (cCharAt == '\\') {
                        ((StringBuilder) this.f3482f).append((CharSequence) source, iY, i9);
                        int iY2 = y(i9 + 1);
                        if (iY2 == -1) {
                            s(this, "Expected escape sequence to continue, got EOF", 0, null, 6);
                            throw null;
                        }
                        int iD = iY2 + 1;
                        char cCharAt2 = source.charAt(iY2);
                        if (cCharAt2 == 'u') {
                            iD = d(source, iD);
                        } else {
                            char c5 = cCharAt2 < 'u' ? d.f3420a[cCharAt2] : (char) 0;
                            if (c5 == 0) {
                                s(this, "Invalid escaped char '" + cCharAt2 + '\'', 0, null, 6);
                                throw null;
                            }
                            ((StringBuilder) this.f3482f).append(c5);
                        }
                        iY = y(iD);
                        if (iY == -1) {
                            s(this, "EOF", iY, null, 4);
                            throw null;
                        }
                    } else {
                        i9++;
                        if (i9 >= source.length()) {
                            ((StringBuilder) this.f3482f).append((CharSequence) source, iY, i9);
                            iY = y(i9);
                            if (iY == -1) {
                                s(this, "EOF", iY, null, 4);
                                throw null;
                            }
                        } else {
                            continue;
                            cCharAt = source.charAt(i9);
                        }
                    }
                    i9 = iY;
                    z3 = true;
                    cCharAt = source.charAt(i9);
                }
                String string = !z3 ? source.subSequence(iY, i9).toString() : q(iY, i9);
                this.f3480d = i9 + 1;
                return string;
            }
            i9++;
        }
        this.f3480d = iO + 1;
        String strSubstring = source.substring(i7, iO);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public String i(String keyToMatch, boolean z3) {
        Intrinsics.checkNotNullParameter(keyToMatch, "keyToMatch");
        int i7 = this.f3480d;
        try {
            if (j() != 6) {
                this.f3480d = i7;
                return null;
            }
            if (!Intrinsics.areEqual(z3 ? h() : p(), keyToMatch)) {
                this.f3480d = i7;
                return null;
            }
            if (j() != 5) {
                this.f3480d = i7;
                return null;
            }
            String strN = z3 ? n() : p();
            this.f3480d = i7;
            return strN;
        } catch (Throwable th) {
            this.f3480d = i7;
            throw th;
        }
    }

    public byte j() {
        byte bG;
        do {
            int i7 = this.f3480d;
            if (i7 == -1) {
                return (byte) 10;
            }
            String str = (String) this.f3479c;
            if (i7 >= str.length()) {
                return (byte) 10;
            }
            int i9 = this.f3480d;
            this.f3480d = i9 + 1;
            bG = l.g(str.charAt(i9));
        } while (bG == 3);
        return bG;
    }

    public byte k(byte b8) {
        byte bJ = j();
        if (bJ == b8) {
            return bJ;
        }
        t(b8);
        throw null;
    }

    public void l(char c5) {
        if (this.f3480d == -1) {
            C(c5);
            throw null;
        }
        while (true) {
            int i7 = this.f3480d;
            String str = (String) this.f3479c;
            if (i7 >= str.length()) {
                C(c5);
                throw null;
            }
            int i9 = this.f3480d;
            this.f3480d = i9 + 1;
            char cCharAt = str.charAt(i9);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                if (cCharAt == c5) {
                    return;
                }
                C(c5);
                throw null;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.String, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.String, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r9v3 */
    public long m() {
        boolean z3;
        int i7;
        ?? r92;
        int i9;
        int iY = y(z());
        String str = (String) this.f3479c;
        int i10 = 6;
        int i11 = 0;
        ?? r7 = 0;
        if (iY >= str.length() || iY == -1) {
            s(this, "EOF", 0, null, 6);
            throw null;
        }
        if (str.charAt(iY) == '\"') {
            iY++;
            if (iY == str.length()) {
                s(this, "EOF", 0, null, 6);
                throw null;
            }
            z3 = true;
        } else {
            z3 = false;
        }
        int i12 = iY;
        boolean z7 = false;
        long j = 0;
        int i13 = 1;
        while (i13 != 0) {
            char cCharAt = str.charAt(i12);
            if (cCharAt != '-') {
                if (l.g(cCharAt) != 0) {
                    break;
                }
                i12++;
                i13 = i12 != str.length() ? 1 : i11;
                int i14 = cCharAt - '0';
                if (i14 < 0) {
                    i7 = i11;
                    r92 = r7;
                    i9 = i10;
                } else if (i14 < 10) {
                    j = (j * ((long) 10)) - ((long) i14);
                    if (j > 0) {
                        s(this, "Numeric value overflow", 0, null, 6);
                        throw null;
                    }
                    i10 = 6;
                    i11 = 0;
                    r7 = 0;
                } else {
                    i7 = i11;
                    r92 = r7;
                    i9 = 6;
                }
                s(this, "Unexpected symbol '" + cCharAt + "' in numeric literal", i7, r92, i9);
                throw r92;
            }
            if (i12 != iY) {
                s(this, "Unexpected symbol '-' in numeric literal", i11, r7, i10);
                throw r7;
            }
            i12++;
            z7 = true;
        }
        if (iY == i12 || (z7 && iY == i12 - 1)) {
            s(this, "Expected numeric literal", 0, null, 6);
            throw null;
        }
        if (z3) {
            if (i13 == 0) {
                s(this, "EOF", 0, null, 6);
                throw null;
            }
            if (str.charAt(i12) != '\"') {
                s(this, "Expected closing quotation mark", 0, null, 6);
                throw null;
            }
            i12++;
        }
        this.f3480d = i12;
        if (z7) {
            return j;
        }
        if (j != Long.MIN_VALUE) {
            return -j;
        }
        s(this, "Numeric value overflow", 0, null, 6);
        throw null;
    }

    public String n() {
        String str = (String) this.f3478b;
        if (str == null) {
            return h();
        }
        Intrinsics.checkNotNull(str);
        this.f3478b = null;
        return str;
    }

    public String o() {
        String str = (String) this.f3478b;
        if (str != null) {
            Intrinsics.checkNotNull(str);
            this.f3478b = null;
            return str;
        }
        int iZ = z();
        String str2 = (String) this.f3479c;
        if (iZ >= str2.length() || iZ == -1) {
            s(this, "EOF", iZ, null, 4);
            throw null;
        }
        byte bG = l.g(str2.charAt(iZ));
        if (bG == 1) {
            return n();
        }
        if (bG != 0) {
            s(this, "Expected beginning of the string, but got " + str2.charAt(iZ), 0, null, 6);
            throw null;
        }
        boolean z3 = false;
        while (l.g(str2.charAt(iZ)) == 0) {
            iZ++;
            if (iZ >= str2.length()) {
                ((StringBuilder) this.f3482f).append((CharSequence) str2, this.f3480d, iZ);
                int iY = y(iZ);
                if (iY == -1) {
                    this.f3480d = iZ;
                    return q(0, 0);
                }
                iZ = iY;
                z3 = true;
            }
        }
        String string = !z3 ? str2.subSequence(this.f3480d, iZ).toString() : q(this.f3480d, iZ);
        this.f3480d = iZ;
        return string;
    }

    public String p() {
        String strO = o();
        if (Intrinsics.areEqual(strO, "null")) {
            if (((String) this.f3479c).charAt(this.f3480d - 1) != '\"') {
                s(this, "Unexpected 'null' value instead of string literal", 0, null, 6);
                throw null;
            }
        }
        return strO;
    }

    public String q(int i7, int i9) {
        ((StringBuilder) this.f3482f).append((CharSequence) this.f3479c, i7, i9);
        StringBuilder sb2 = (StringBuilder) this.f3482f;
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "escapedString.toString()");
        sb2.setLength(0);
        return string;
    }

    public void r(int i7, String message, String hint) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(hint, "hint");
        String strConcat = hint.length() == 0 ? "" : "\n".concat(hint);
        StringBuilder sbC = AbstractC4428f.c(message, " at path: ");
        sbC.append(((B8.d) this.f3481e).i());
        sbC.append(strConcat);
        throw l.d(i7, sbC.toString(), (String) this.f3479c);
    }

    public void t(byte b8) {
        int i7;
        String str = b8 == 1 ? "quotation mark '\"'" : b8 == 4 ? "comma ','" : b8 == 5 ? "colon ':'" : b8 == 6 ? "start of the object '{'" : b8 == 7 ? "end of the object '}'" : b8 == 8 ? "start of the array '['" : b8 == 9 ? "end of the array ']'" : "valid token";
        int i9 = this.f3480d;
        String str2 = (String) this.f3479c;
        s(this, AbstractC4549a.i("Expected ", str, ", but had '", (i9 == str2.length() || (i7 = this.f3480d) <= 0) ? "EOF" : String.valueOf(str2.charAt(i7 - 1)), "' instead"), this.f3480d - 1, null, 4);
        throw null;
    }

    public String toString() {
        switch (this.f3477a) {
            case 0:
                StringBuilder sb2 = new StringBuilder("JsonReader(source='");
                sb2.append(this.f3479c);
                sb2.append("', currentPosition=");
                return com.mbridge.msdk.video.bt.component.e.h(sb2, this.f3480d, ')');
            default:
                return super.toString();
        }
    }

    public int u(CharSequence charSequence, int i7) {
        char cCharAt = charSequence.charAt(i7);
        if ('0' <= cCharAt && cCharAt < ':') {
            return cCharAt - '0';
        }
        if ('a' <= cCharAt && cCharAt < 'g') {
            return cCharAt - 'W';
        }
        if ('A' <= cCharAt && cCharAt < 'G') {
            return cCharAt - '7';
        }
        s(this, "Invalid toHexChar char '" + cCharAt + "' in unicode escape", 0, null, 6);
        throw null;
    }

    public String v() {
        String str = (String) this.f3482f;
        boolean zR = mb.u.R(str);
        String str2 = (String) this.f3481e;
        return zR ? str2 : AbstractC3879d.n(str2, "?", str);
    }

    public String w() {
        String str = (String) this.f3478b;
        boolean zAreEqual = Intrinsics.areEqual(str, "https");
        String str2 = (String) this.f3479c;
        int i7 = this.f3480d;
        if ((zAreEqual && i7 == 443) || (Intrinsics.areEqual(str, "http") && i7 == 80)) {
            return AbstractC4549a.s(str, "://", str2, v());
        }
        return str + "://" + str2 + ":" + i7 + v();
    }

    public byte x() {
        int i7 = this.f3480d;
        while (true) {
            int iY = y(i7);
            if (iY == -1) {
                this.f3480d = iY;
                return (byte) 10;
            }
            char cCharAt = ((String) this.f3479c).charAt(iY);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f3480d = iY;
                return l.g(cCharAt);
            }
            i7 = iY + 1;
        }
    }

    public int y(int i7) {
        if (i7 < ((String) this.f3479c).length()) {
            return i7;
        }
        return -1;
    }

    public int z() {
        char cCharAt;
        int i7 = this.f3480d;
        if (i7 == -1) {
            return i7;
        }
        while (true) {
            String str = (String) this.f3479c;
            if (i7 >= str.length() || !((cCharAt = str.charAt(i7)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
                break;
            }
            i7++;
        }
        this.f3480d = i7;
        return i7;
    }

    public y(A5.e c5, InterfaceC3818m containingDeclaration, InterfaceC4752e typeParameterOwner, int i7) {
        this.f3477a = 3;
        Intrinsics.checkNotNullParameter(c5, "c");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(typeParameterOwner, "typeParameterOwner");
        this.f3481e = c5;
        this.f3478b = containingDeclaration;
        this.f3480d = i7;
        ArrayList typeParameters = typeParameterOwner.getTypeParameters();
        Intrinsics.checkNotNullParameter(typeParameters, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = typeParameters.iterator();
        int i9 = 0;
        while (it.hasNext()) {
            linkedHashMap.put(it.next(), Integer.valueOf(i9));
            i9++;
        }
        this.f3479c = linkedHashMap;
        this.f3482f = ((C4568a) ((A5.e) this.f3481e).f190b).f38600a.c(new Aa.b(this, 25));
    }

    public y(String source) {
        this.f3477a = 0;
        Intrinsics.checkNotNullParameter(source, "source");
        B8.d dVar = new B8.d((byte) 0, 3);
        dVar.f577c = new Object[8];
        int[] iArr = new int[8];
        for (int i7 = 0; i7 < 8; i7++) {
            iArr[i7] = -1;
        }
        dVar.f578d = iArr;
        dVar.f576b = -1;
        this.f3481e = dVar;
        this.f3482f = new StringBuilder();
        this.f3479c = source;
    }

    public y(C4311C c4311c, int i7) {
        this.f3477a = 2;
        this.f3482f = c4311c;
        this.f3481e = new A0.t(new byte[5], 5);
        this.f3478b = new SparseArray();
        this.f3479c = new SparseIntArray();
        this.f3480d = i7;
    }
}
