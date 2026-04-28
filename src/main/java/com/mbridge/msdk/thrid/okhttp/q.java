package com.mbridge.msdk.thrid.okhttp;

import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class q {
    private static final char[] j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f28598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f28599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f28600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final String f28601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f28602e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<String> f28603f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<String> f28604g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f28605h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f28606i;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f28607a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        String f28610d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final List<String> f28612f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        List<String> f28613g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        String f28614h;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f28608b = "";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f28609c = "";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f28611e = -1;

        public a() {
            ArrayList arrayList = new ArrayList();
            this.f28612f = arrayList;
            arrayList.add("");
        }

        private boolean c(String str) {
            return str.equals(".") || str.equalsIgnoreCase("%2e");
        }

        private static int f(String str, int i7, int i9) {
            int i10 = 0;
            while (i7 < i9) {
                char cCharAt = str.charAt(i7);
                if (cCharAt != '\\' && cCharAt != '/') {
                    break;
                }
                i10++;
                i7++;
            }
            return i10;
        }

        public a a(int i7) {
            if (i7 <= 0 || i7 > 65535) {
                throw new IllegalArgumentException(AbstractC3879d.k(i7, "unexpected port: "));
            }
            this.f28611e = i7;
            return this;
        }

        public a b(String str) {
            if (str == null) {
                throw new NullPointerException("host == null");
            }
            String strA = a(str, 0, str.length());
            if (strA == null) {
                throw new IllegalArgumentException("unexpected host: ".concat(str));
            }
            this.f28610d = strA;
            return this;
        }

        public a d() {
            int size = this.f28612f.size();
            for (int i7 = 0; i7 < size; i7++) {
                this.f28612f.set(i7, q.a(this.f28612f.get(i7), "[]", true, true, false, true));
            }
            List<String> list = this.f28613g;
            if (list != null) {
                int size2 = list.size();
                for (int i9 = 0; i9 < size2; i9++) {
                    String str = this.f28613g.get(i9);
                    if (str != null) {
                        this.f28613g.set(i9, q.a(str, "\\^`{|}", true, true, true, true));
                    }
                }
            }
            String str2 = this.f28614h;
            if (str2 != null) {
                this.f28614h = q.a(str2, " \"#<>\\^`{|}", true, true, false, false);
            }
            return this;
        }

        public a e(String str) {
            if (str == null) {
                throw new NullPointerException("scheme == null");
            }
            if (str.equalsIgnoreCase("http")) {
                this.f28607a = "http";
            } else {
                if (!str.equalsIgnoreCase("https")) {
                    throw new IllegalArgumentException("unexpected scheme: ".concat(str));
                }
                this.f28607a = "https";
            }
            return this;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            String str = this.f28607a;
            if (str != null) {
                sb2.append(str);
                sb2.append("://");
            } else {
                sb2.append("//");
            }
            if (!this.f28608b.isEmpty() || !this.f28609c.isEmpty()) {
                sb2.append(this.f28608b);
                if (!this.f28609c.isEmpty()) {
                    sb2.append(':');
                    sb2.append(this.f28609c);
                }
                sb2.append('@');
            }
            String str2 = this.f28610d;
            if (str2 != null) {
                if (str2.indexOf(58) != -1) {
                    sb2.append('[');
                    sb2.append(this.f28610d);
                    sb2.append(']');
                } else {
                    sb2.append(this.f28610d);
                }
            }
            if (this.f28611e != -1 || this.f28607a != null) {
                int iB = b();
                String str3 = this.f28607a;
                if (str3 == null || iB != q.a(str3)) {
                    sb2.append(':');
                    sb2.append(iB);
                }
            }
            q.b(sb2, this.f28612f);
            if (this.f28613g != null) {
                sb2.append('?');
                q.a(sb2, this.f28613g);
            }
            if (this.f28614h != null) {
                sb2.append('#');
                sb2.append(this.f28614h);
            }
            return sb2.toString();
        }

        private void c() {
            if (!this.f28612f.remove(r0.size() - 1).isEmpty() || this.f28612f.isEmpty()) {
                this.f28612f.add("");
            } else {
                this.f28612f.set(r0.size() - 1, "");
            }
        }

        public int b() {
            int i7 = this.f28611e;
            return i7 != -1 ? i7 : q.a(this.f28607a);
        }

        private static int b(String str, int i7, int i9) {
            int i10;
            try {
                i10 = Integer.parseInt(q.a(str, i7, i9, "", false, false, false, true, null));
            } catch (NumberFormatException unused) {
            }
            if (i10 <= 0 || i10 > 65535) {
                return -1;
            }
            return i10;
        }

        private static int c(String str, int i7, int i9) {
            while (i7 < i9) {
                char cCharAt = str.charAt(i7);
                if (cCharAt == ':') {
                    return i7;
                }
                if (cCharAt == '[') {
                    do {
                        i7++;
                        if (i7 < i9) {
                        }
                    } while (str.charAt(i7) != ']');
                }
                i7++;
            }
            return i9;
        }

        private static int e(String str, int i7, int i9) {
            if (i9 - i7 < 2) {
                return -1;
            }
            char cCharAt = str.charAt(i7);
            if ((cCharAt >= 'a' && cCharAt <= 'z') || (cCharAt >= 'A' && cCharAt <= 'Z')) {
                while (true) {
                    i7++;
                    if (i7 >= i9) {
                        break;
                    }
                    char cCharAt2 = str.charAt(i7);
                    if (cCharAt2 < 'a' || cCharAt2 > 'z') {
                        if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                            if (cCharAt2 < '0' || cCharAt2 > '9') {
                                if (cCharAt2 != '+' && cCharAt2 != '-' && cCharAt2 != '.') {
                                    if (cCharAt2 == ':') {
                                        return i7;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return -1;
        }

        public a a(String str) {
            this.f28613g = str != null ? q.d(q.a(str, " \"'<>#", true, false, true, true)) : null;
            return this;
        }

        public q a() {
            if (this.f28607a != null) {
                if (this.f28610d != null) {
                    return new q(this);
                }
                throw new IllegalStateException("host == null");
            }
            throw new IllegalStateException("scheme == null");
        }

        private void d(String str, int i7, int i9) {
            if (i7 == i9) {
                return;
            }
            char cCharAt = str.charAt(i7);
            if (cCharAt != '/' && cCharAt != '\\') {
                List<String> list = this.f28612f;
                list.set(list.size() - 1, "");
            } else {
                this.f28612f.clear();
                this.f28612f.add("");
                i7++;
            }
            while (true) {
                int i10 = i7;
                while (i10 < i9) {
                    i7 = com.mbridge.msdk.thrid.okhttp.internal.c.a(str, i10, i9, "/\\");
                    boolean z3 = i7 < i9;
                    a(str, i10, i7, z3, true);
                    if (z3) {
                        i10 = i7 + 1;
                    }
                }
                return;
            }
        }

        public a a(q qVar, String str) {
            int iA;
            int i7;
            int iB = com.mbridge.msdk.thrid.okhttp.internal.c.b(str, 0, str.length());
            int iC = com.mbridge.msdk.thrid.okhttp.internal.c.c(str, iB, str.length());
            int iE = e(str, iB, iC);
            if (iE != -1) {
                if (str.regionMatches(true, iB, "https:", 0, 6)) {
                    this.f28607a = "https";
                    iB += 6;
                } else if (str.regionMatches(true, iB, "http:", 0, 5)) {
                    this.f28607a = "http";
                    iB += 5;
                } else {
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but was '" + str.substring(0, iE) + "'");
                }
            } else if (qVar != null) {
                this.f28607a = qVar.f28598a;
            } else {
                throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no colon was found");
            }
            int iF = f(str, iB, iC);
            char c5 = '?';
            char c8 = '#';
            if (iF < 2 && qVar != null && qVar.f28598a.equals(this.f28607a)) {
                this.f28608b = qVar.f();
                this.f28609c = qVar.b();
                this.f28610d = qVar.f28601d;
                this.f28611e = qVar.f28602e;
                this.f28612f.clear();
                this.f28612f.addAll(qVar.d());
                if (iB == iC || str.charAt(iB) == '#') {
                    a(qVar.e());
                }
            } else {
                boolean z3 = false;
                boolean z7 = false;
                int i9 = iB + iF;
                while (true) {
                    iA = com.mbridge.msdk.thrid.okhttp.internal.c.a(str, i9, iC, "@/\\?#");
                    byte bCharAt = iA != iC ? str.charAt(iA) : (byte) -1;
                    if (bCharAt == -1 || bCharAt == c8 || bCharAt == 47 || bCharAt == 92 || bCharAt == c5) {
                        break;
                    }
                    if (bCharAt == 64) {
                        if (!z3) {
                            int iA2 = com.mbridge.msdk.thrid.okhttp.internal.c.a(str, i9, iA, ':');
                            i7 = iA;
                            String strA = q.a(str, i9, iA2, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                            if (z7) {
                                strA = Z1.a.m(new StringBuilder(), this.f28608b, "%40", strA);
                            }
                            this.f28608b = strA;
                            if (iA2 != i7) {
                                this.f28609c = q.a(str, iA2 + 1, i7, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                z3 = true;
                            }
                            z7 = true;
                        } else {
                            i7 = iA;
                            this.f28609c += "%40" + q.a(str, i9, i7, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                        }
                        i9 = i7 + 1;
                        c5 = '?';
                        c8 = '#';
                    }
                }
                int iC2 = c(str, i9, iA);
                int i10 = iC2 + 1;
                if (i10 < iA) {
                    this.f28610d = a(str, i9, iC2);
                    int iB2 = b(str, i10, iA);
                    this.f28611e = iB2;
                    if (iB2 == -1) {
                        throw new IllegalArgumentException("Invalid URL port: \"" + str.substring(i10, iA) + '\"');
                    }
                } else {
                    this.f28610d = a(str, i9, iC2);
                    this.f28611e = q.a(this.f28607a);
                }
                if (this.f28610d == null) {
                    throw new IllegalArgumentException("Invalid URL host: \"" + str.substring(i9, iC2) + '\"');
                }
                iB = iA;
            }
            int iA3 = com.mbridge.msdk.thrid.okhttp.internal.c.a(str, iB, iC, "?#");
            d(str, iB, iA3);
            if (iA3 < iC && str.charAt(iA3) == '?') {
                int iA4 = com.mbridge.msdk.thrid.okhttp.internal.c.a(str, iA3, iC, '#');
                this.f28613g = q.d(q.a(str, iA3 + 1, iA4, " \"'<>#", true, false, true, true, null));
                iA3 = iA4;
            }
            if (iA3 < iC && str.charAt(iA3) == '#') {
                this.f28614h = q.a(str, 1 + iA3, iC, "", true, false, false, false, null);
            }
            return this;
        }

        private boolean d(String str) {
            return str.equals("..") || str.equalsIgnoreCase("%2e.") || str.equalsIgnoreCase(".%2e") || str.equalsIgnoreCase("%2e%2e");
        }

        private void a(String str, int i7, int i9, boolean z3, boolean z7) {
            String strA = q.a(str, i7, i9, " \"<>^`{}|/\\?#", z7, false, false, true, null);
            if (c(strA)) {
                return;
            }
            if (d(strA)) {
                c();
                return;
            }
            if (((String) Z1.a.d(1, this.f28612f)).isEmpty()) {
                List<String> list = this.f28612f;
                list.set(list.size() - 1, strA);
            } else {
                this.f28612f.add(strA);
            }
            if (z3) {
                this.f28612f.add("");
            }
        }

        private static String a(String str, int i7, int i9) {
            return com.mbridge.msdk.thrid.okhttp.internal.c.a(q.a(str, i7, i9, false));
        }
    }

    public q(a aVar) {
        this.f28598a = aVar.f28607a;
        this.f28599b = a(aVar.f28608b, false);
        this.f28600c = a(aVar.f28609c, false);
        this.f28601d = aVar.f28610d;
        this.f28602e = aVar.b();
        this.f28603f = a(aVar.f28612f, false);
        List<String> list = aVar.f28613g;
        this.f28604g = list != null ? a(list, true) : null;
        String str = aVar.f28614h;
        this.f28605h = str != null ? a(str, false) : null;
        this.f28606i = aVar.toString();
    }

    public static int a(String str) {
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    public String b() {
        if (this.f28600c.isEmpty()) {
            return "";
        }
        return this.f28606i.substring(this.f28606i.indexOf(58, this.f28598a.length() + 3) + 1, this.f28606i.indexOf(64));
    }

    public String c() {
        int iIndexOf = this.f28606i.indexOf(47, this.f28598a.length() + 3);
        String str = this.f28606i;
        return this.f28606i.substring(iIndexOf, com.mbridge.msdk.thrid.okhttp.internal.c.a(str, iIndexOf, str.length(), "?#"));
    }

    public List<String> d() {
        int iIndexOf = this.f28606i.indexOf(47, this.f28598a.length() + 3);
        String str = this.f28606i;
        int iA = com.mbridge.msdk.thrid.okhttp.internal.c.a(str, iIndexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (iIndexOf < iA) {
            int i7 = iIndexOf + 1;
            int iA2 = com.mbridge.msdk.thrid.okhttp.internal.c.a(this.f28606i, i7, iA, '/');
            arrayList.add(this.f28606i.substring(i7, iA2));
            iIndexOf = iA2;
        }
        return arrayList;
    }

    public String e() {
        if (this.f28604g == null) {
            return null;
        }
        int iIndexOf = this.f28606i.indexOf(63) + 1;
        String str = this.f28606i;
        return this.f28606i.substring(iIndexOf, com.mbridge.msdk.thrid.okhttp.internal.c.a(str, iIndexOf, str.length(), '#'));
    }

    public boolean equals(Object obj) {
        return (obj instanceof q) && ((q) obj).f28606i.equals(this.f28606i);
    }

    public String f() {
        if (this.f28599b.isEmpty()) {
            return "";
        }
        int length = this.f28598a.length() + 3;
        String str = this.f28606i;
        return this.f28606i.substring(length, com.mbridge.msdk.thrid.okhttp.internal.c.a(str, length, str.length(), ":@"));
    }

    public String g() {
        return this.f28601d;
    }

    public boolean h() {
        return this.f28598a.equals("https");
    }

    public int hashCode() {
        return this.f28606i.hashCode();
    }

    public a i() {
        a aVar = new a();
        aVar.f28607a = this.f28598a;
        aVar.f28608b = f();
        aVar.f28609c = b();
        aVar.f28610d = this.f28601d;
        aVar.f28611e = this.f28602e != a(this.f28598a) ? this.f28602e : -1;
        aVar.f28612f.clear();
        aVar.f28612f.addAll(d());
        aVar.a(e());
        aVar.f28614h = a();
        return aVar;
    }

    public int j() {
        return this.f28602e;
    }

    public String k() {
        if (this.f28604g == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        a(sb2, this.f28604g);
        return sb2.toString();
    }

    public String l() {
        return this.f28598a;
    }

    public URI m() {
        String string = i().d().toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e2) {
            try {
                return URI.create(string.replaceAll("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", ""));
            } catch (Exception unused) {
                throw new RuntimeException(e2);
            }
        }
    }

    public String toString() {
        return this.f28606i;
    }

    public static void a(StringBuilder sb2, List<String> list) {
        int size = list.size();
        for (int i7 = 0; i7 < size; i7 += 2) {
            String str = list.get(i7);
            String str2 = list.get(i7 + 1);
            if (i7 > 0) {
                sb2.append('&');
            }
            sb2.append(str);
            if (str2 != null) {
                sb2.append('=');
                sb2.append(str2);
            }
        }
    }

    public a c(String str) {
        try {
            return new a().a(this, str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static void b(StringBuilder sb2, List<String> list) {
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            sb2.append('/');
            sb2.append(list.get(i7));
        }
    }

    public q e(String str) {
        a aVarC = c(str);
        if (aVarC != null) {
            return aVarC.a();
        }
        return null;
    }

    public static List<String> d(String str) {
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        while (i7 <= str.length()) {
            int iIndexOf = str.indexOf(38, i7);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            int iIndexOf2 = str.indexOf(61, i7);
            if (iIndexOf2 != -1 && iIndexOf2 <= iIndexOf) {
                arrayList.add(str.substring(i7, iIndexOf2));
                arrayList.add(str.substring(iIndexOf2 + 1, iIndexOf));
            } else {
                arrayList.add(str.substring(i7, iIndexOf));
                arrayList.add(null);
            }
            i7 = iIndexOf + 1;
        }
        return arrayList;
    }

    public static q b(String str) {
        return new a().a(null, str).a();
    }

    public String a() {
        if (this.f28605h == null) {
            return null;
        }
        return this.f28606i.substring(this.f28606i.indexOf(35) + 1);
    }

    public static String a(String str, boolean z3) {
        return a(str, 0, str.length(), z3);
    }

    private List<String> a(List<String> list, boolean z3) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i7 = 0; i7 < size; i7++) {
            String str = list.get(i7);
            arrayList.add(str != null ? a(str, z3) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static String a(String str, int i7, int i9, boolean z3) {
        for (int i10 = i7; i10 < i9; i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '%' || (cCharAt == '+' && z3)) {
                com.mbridge.msdk.thrid.okio.c cVar = new com.mbridge.msdk.thrid.okio.c();
                cVar.a(str, i7, i10);
                a(cVar, str, i10, i9, z3);
                return cVar.p();
            }
        }
        return str.substring(i7, i9);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(com.mbridge.msdk.thrid.okio.c r5, java.lang.String r6, int r7, int r8, boolean r9) {
        /*
        L0:
            if (r7 >= r8) goto L42
            int r0 = r6.codePointAt(r7)
            r1 = 37
            if (r0 != r1) goto L2d
            int r1 = r7 + 2
            if (r1 >= r8) goto L2d
            int r2 = r7 + 1
            char r2 = r6.charAt(r2)
            int r2 = com.mbridge.msdk.thrid.okhttp.internal.c.a(r2)
            char r3 = r6.charAt(r1)
            int r3 = com.mbridge.msdk.thrid.okhttp.internal.c.a(r3)
            r4 = -1
            if (r2 == r4) goto L39
            if (r3 == r4) goto L39
            int r7 = r2 << 4
            int r7 = r7 + r3
            r5.writeByte(r7)
            r7 = r1
            goto L3c
        L2d:
            r1 = 43
            if (r0 != r1) goto L39
            if (r9 == 0) goto L39
            r1 = 32
            r5.writeByte(r1)
            goto L3c
        L39:
            r5.f(r0)
        L3c:
            int r0 = java.lang.Character.charCount(r0)
            int r7 = r7 + r0
            goto L0
        L42:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okhttp.q.a(com.mbridge.msdk.thrid.okio.c, java.lang.String, int, int, boolean):void");
    }

    public static boolean a(String str, int i7, int i9) {
        int i10 = i7 + 2;
        return i10 < i9 && str.charAt(i7) == '%' && com.mbridge.msdk.thrid.okhttp.internal.c.a(str.charAt(i7 + 1)) != -1 && com.mbridge.msdk.thrid.okhttp.internal.c.a(str.charAt(i10)) != -1;
    }

    public static String a(String str, int i7, int i9, String str2, boolean z3, boolean z7, boolean z10, boolean z11, Charset charset) {
        int iCharCount = i7;
        while (iCharCount < i9) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt >= 32 && iCodePointAt != 127 && (iCodePointAt < 128 || !z11)) {
                if (str2.indexOf(iCodePointAt) == -1 && ((iCodePointAt != 37 || (z3 && (!z7 || a(str, iCharCount, i9)))) && (iCodePointAt != 43 || !z10))) {
                    iCharCount += Character.charCount(iCodePointAt);
                } else {
                    com.mbridge.msdk.thrid.okio.c cVar = new com.mbridge.msdk.thrid.okio.c();
                    cVar.a(str, i7, iCharCount);
                    a(cVar, str, iCharCount, i9, str2, z3, z7, z10, z11, charset);
                    return cVar.p();
                }
            } else {
                com.mbridge.msdk.thrid.okio.c cVar2 = new com.mbridge.msdk.thrid.okio.c();
                cVar2.a(str, i7, iCharCount);
                a(cVar2, str, iCharCount, i9, str2, z3, z7, z10, z11, charset);
                return cVar2.p();
            }
        }
        return str.substring(i7, i9);
    }

    public static void a(com.mbridge.msdk.thrid.okio.c cVar, String str, int i7, int i9, String str2, boolean z3, boolean z7, boolean z10, boolean z11, Charset charset) {
        com.mbridge.msdk.thrid.okio.c cVar2 = null;
        while (i7 < i9) {
            int iCodePointAt = str.codePointAt(i7);
            if (!z3 || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt == 43 && z10) {
                    cVar.a(z3 ? "+" : "%2B");
                } else if (iCodePointAt >= 32 && iCodePointAt != 127 && ((iCodePointAt < 128 || !z11) && str2.indexOf(iCodePointAt) == -1 && (iCodePointAt != 37 || (z3 && (!z7 || a(str, i7, i9)))))) {
                    cVar.f(iCodePointAt);
                } else {
                    if (cVar2 == null) {
                        cVar2 = new com.mbridge.msdk.thrid.okio.c();
                    }
                    if (charset != null && !charset.equals(com.mbridge.msdk.thrid.okhttp.internal.c.j)) {
                        cVar2.a(str, i7, Character.charCount(iCodePointAt) + i7, charset);
                    } else {
                        cVar2.f(iCodePointAt);
                    }
                    while (!cVar2.f()) {
                        byte b8 = cVar2.readByte();
                        cVar.writeByte(37);
                        char[] cArr = j;
                        cVar.writeByte((int) cArr[((b8 & 255) >> 4) & 15]);
                        cVar.writeByte((int) cArr[b8 & 15]);
                    }
                }
            }
            i7 += Character.charCount(iCodePointAt);
        }
    }

    public static String a(String str, String str2, boolean z3, boolean z7, boolean z10, boolean z11) {
        return a(str, 0, str.length(), str2, z3, z7, z10, z11, null);
    }
}
