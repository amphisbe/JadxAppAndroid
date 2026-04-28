package com.bytedance.sdk.component.ed.ZAy;

import Z1.a;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class qQ {

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private static final char[] f18246pc = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private final List<String> CjQ;
    private final String HFI;
    private final String JEb;
    final int JXf;
    final String ZAy;
    private final String cMH;
    final String ed;
    private final List<String> qQ;
    private final String ys;

    public static final class ZAy {
        String CjQ;
        final List<String> HFI;
        String ZAy;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        String f18247pc;
        List<String> qQ;
        String ed = "";
        String JXf = "";
        int ys = -1;

        /* JADX INFO: renamed from: com.bytedance.sdk.component.ed.ZAy.qQ$ZAy$ZAy, reason: collision with other inner class name */
        public enum EnumC0086ZAy {
            SUCCESS,
            MISSING_SCHEME,
            UNSUPPORTED_SCHEME,
            INVALID_PORT,
            INVALID_HOST
        }

        public ZAy() {
            ArrayList arrayList = new ArrayList();
            this.HFI = arrayList;
            arrayList.add("");
        }

        private boolean HFI(String str) {
            return str.equals("..") || str.equalsIgnoreCase("%2e.") || str.equalsIgnoreCase(".%2e") || str.equalsIgnoreCase("%2e%2e");
        }

        private boolean ys(String str) {
            return str.equals(".") || str.equalsIgnoreCase("%2e");
        }

        public ZAy JXf(String str) {
            if (str != null) {
                return ZAy(str, true);
            }
            throw new NullPointerException("encodedPathSegments == null");
        }

        public ZAy ZAy(String str) {
            if (str == null) {
                throw new NullPointerException("scheme == null");
            }
            if (str.equalsIgnoreCase("http")) {
                this.ZAy = "http";
            } else {
                if (!str.equalsIgnoreCase("https")) {
                    throw new IllegalArgumentException("unexpected scheme: ".concat(str));
                }
                this.ZAy = "https";
            }
            return this;
        }

        public ZAy ed(String str) {
            if (str == null) {
                throw new NullPointerException("host == null");
            }
            String strYs = ys(str, 0, str.length());
            if (strYs == null) {
                throw new IllegalArgumentException("unexpected host: ".concat(str));
            }
            this.f18247pc = strYs;
            return this;
        }

        public ZAy pc(String str) {
            this.qQ = str != null ? qQ.ed(qQ.ZAy(str, " \"'<>#", true, false, true, true)) : null;
            return this;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.ZAy);
            sb2.append("://");
            if (!this.ed.isEmpty() || !this.JXf.isEmpty()) {
                sb2.append(this.ed);
                if (!this.JXf.isEmpty()) {
                    sb2.append(':');
                    sb2.append(this.JXf);
                }
                sb2.append('@');
            }
            if (this.f18247pc.indexOf(58) != -1) {
                sb2.append('[');
                sb2.append(this.f18247pc);
                sb2.append(']');
            } else {
                sb2.append(this.f18247pc);
            }
            int iZAy = ZAy();
            if (iZAy != qQ.ZAy(this.ZAy)) {
                sb2.append(':');
                sb2.append(iZAy);
            }
            qQ.ZAy(sb2, this.HFI);
            if (this.qQ != null) {
                sb2.append('?');
                qQ.ed(sb2, this.qQ);
            }
            if (this.CjQ != null) {
                sb2.append('#');
                sb2.append(this.CjQ);
            }
            return sb2.toString();
        }

        private static String ys(String str, int i7, int i9) {
            return com.bytedance.sdk.component.ed.ZAy.ed.JEb.ZAy(qQ.ZAy(str, i7, i9, false));
        }

        private void JXf() {
            if (this.HFI.remove(r0.size() - 1).isEmpty() && !this.HFI.isEmpty()) {
                this.HFI.set(r0.size() - 1, "");
            } else {
                this.HFI.add("");
            }
        }

        private static int pc(String str, int i7, int i9) {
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

        private static int HFI(String str, int i7, int i9) {
            int i10;
            try {
                i10 = Integer.parseInt(qQ.ZAy(str, i7, i9, "", false, false, false, true, null));
            } catch (NumberFormatException unused) {
            }
            if (i10 <= 0 || i10 > 65535) {
                return -1;
            }
            return i10;
        }

        public qQ ed() {
            if (this.ZAy != null) {
                if (this.f18247pc != null) {
                    return new qQ(this);
                }
                throw new IllegalStateException("host == null");
            }
            throw new IllegalStateException("scheme == null");
        }

        private static int JXf(String str, int i7, int i9) {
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

        public int ZAy() {
            int i7 = this.ys;
            return i7 != -1 ? i7 : qQ.ZAy(this.ZAy);
        }

        private ZAy ZAy(String str, boolean z3) {
            int i7 = 0;
            do {
                int iZAy = com.bytedance.sdk.component.ed.ZAy.ed.JEb.ZAy(str, i7, str.length(), "/\\");
                ZAy(str, i7, iZAy, iZAy < str.length(), z3);
                i7 = iZAy + 1;
            } while (i7 <= str.length());
            return this;
        }

        private static int ed(String str, int i7, int i9) {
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

        public ZAy ZAy(String str, String str2) {
            if (str != null) {
                if (this.qQ == null) {
                    this.qQ = new ArrayList();
                }
                this.qQ.add(qQ.ZAy(str, " \"'<>#&=", true, false, true, true));
                this.qQ.add(str2 != null ? qQ.ZAy(str2, " \"'<>#&=", true, false, true, true) : null);
                return this;
            }
            throw new NullPointerException("encodedName == null");
        }

        public EnumC0086ZAy ZAy(qQ qQVar, String str) {
            int iZAy;
            int i7;
            int iZAy2 = com.bytedance.sdk.component.ed.ZAy.ed.JEb.ZAy(str, 0, str.length());
            int iEd = com.bytedance.sdk.component.ed.ZAy.ed.JEb.ed(str, iZAy2, str.length());
            if (ed(str, iZAy2, iEd) != -1) {
                if (str.regionMatches(true, iZAy2, "https:", 0, 6)) {
                    this.ZAy = "https";
                    iZAy2 += 6;
                } else if (str.regionMatches(true, iZAy2, "http:", 0, 5)) {
                    this.ZAy = "http";
                    iZAy2 += 5;
                } else {
                    return EnumC0086ZAy.UNSUPPORTED_SCHEME;
                }
            } else if (qQVar != null) {
                this.ZAy = qQVar.ZAy;
            } else {
                return EnumC0086ZAy.MISSING_SCHEME;
            }
            int iJXf = JXf(str, iZAy2, iEd);
            char c5 = '?';
            char c8 = '#';
            if (iJXf < 2 && qQVar != null && qQVar.ZAy.equals(this.ZAy)) {
                this.ed = qQVar.ed();
                this.JXf = qQVar.JXf();
                this.f18247pc = qQVar.ed;
                this.ys = qQVar.JXf;
                this.HFI.clear();
                this.HFI.addAll(qQVar.pc());
                if (iZAy2 == iEd || str.charAt(iZAy2) == '#') {
                    pc(qQVar.ys());
                }
            } else {
                boolean z3 = false;
                boolean z7 = false;
                int i9 = iZAy2 + iJXf;
                while (true) {
                    iZAy = com.bytedance.sdk.component.ed.ZAy.ed.JEb.ZAy(str, i9, iEd, "@/\\?#");
                    byte bCharAt = iZAy != iEd ? str.charAt(iZAy) : (byte) -1;
                    if (bCharAt == -1 || bCharAt == c8 || bCharAt == 47 || bCharAt == 92 || bCharAt == c5) {
                        break;
                    }
                    if (bCharAt == 64) {
                        if (!z3) {
                            int iZAy3 = com.bytedance.sdk.component.ed.ZAy.ed.JEb.ZAy(str, i9, iZAy, ':');
                            i7 = iZAy;
                            String strZAy = qQ.ZAy(str, i9, iZAy3, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                            if (z7) {
                                strZAy = a.m(new StringBuilder(), this.ed, "%40", strZAy);
                            }
                            this.ed = strZAy;
                            if (iZAy3 != i7) {
                                this.JXf = qQ.ZAy(str, iZAy3 + 1, i7, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                z3 = true;
                            }
                            z7 = true;
                        } else {
                            i7 = iZAy;
                            this.JXf += "%40" + qQ.ZAy(str, i9, i7, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                        }
                        i9 = i7 + 1;
                        c5 = '?';
                        c8 = '#';
                    }
                }
                int iPc = pc(str, i9, iZAy);
                int i10 = iPc + 1;
                if (i10 < iZAy) {
                    this.f18247pc = ys(str, i9, iPc);
                    int iHFI = HFI(str, i10, iZAy);
                    this.ys = iHFI;
                    if (iHFI == -1) {
                        return EnumC0086ZAy.INVALID_PORT;
                    }
                } else {
                    this.f18247pc = ys(str, i9, iPc);
                    this.ys = qQ.ZAy(this.ZAy);
                }
                if (this.f18247pc == null) {
                    return EnumC0086ZAy.INVALID_HOST;
                }
                iZAy2 = iZAy;
            }
            int iZAy4 = com.bytedance.sdk.component.ed.ZAy.ed.JEb.ZAy(str, iZAy2, iEd, "?#");
            ZAy(str, iZAy2, iZAy4);
            if (iZAy4 < iEd && str.charAt(iZAy4) == '?') {
                int iZAy5 = com.bytedance.sdk.component.ed.ZAy.ed.JEb.ZAy(str, iZAy4, iEd, '#');
                this.qQ = qQ.ed(qQ.ZAy(str, iZAy4 + 1, iZAy5, " \"'<>#", true, false, true, true, null));
                iZAy4 = iZAy5;
            }
            if (iZAy4 < iEd && str.charAt(iZAy4) == '#') {
                this.CjQ = qQ.ZAy(str, 1 + iZAy4, iEd, "", true, false, false, false, null);
            }
            return EnumC0086ZAy.SUCCESS;
        }

        private void ZAy(String str, int i7, int i9) {
            if (i7 == i9) {
                return;
            }
            char cCharAt = str.charAt(i7);
            if (cCharAt != '/' && cCharAt != '\\') {
                List<String> list = this.HFI;
                list.set(list.size() - 1, "");
            } else {
                this.HFI.clear();
                this.HFI.add("");
                i7++;
            }
            while (true) {
                int i10 = i7;
                if (i10 >= i9) {
                    return;
                }
                i7 = com.bytedance.sdk.component.ed.ZAy.ed.JEb.ZAy(str, i10, i9, "/\\");
                boolean z3 = i7 < i9;
                ZAy(str, i10, i7, z3, true);
                if (z3) {
                    i7++;
                }
            }
        }

        private void ZAy(String str, int i7, int i9, boolean z3, boolean z7) {
            String strZAy = qQ.ZAy(str, i7, i9, " \"<>^`{}|/\\?#", z7, false, false, true, null);
            if (ys(strZAy)) {
                return;
            }
            if (HFI(strZAy)) {
                JXf();
                return;
            }
            if (((String) a.d(1, this.HFI)).isEmpty()) {
                List<String> list = this.HFI;
                list.set(list.size() - 1, strZAy);
            } else {
                this.HFI.add(strZAy);
            }
            if (z3) {
                this.HFI.add("");
            }
        }
    }

    public qQ(ZAy zAy) {
        this.ZAy = zAy.ZAy;
        this.ys = ZAy(zAy.ed, false);
        this.HFI = ZAy(zAy.JXf, false);
        this.ed = zAy.f18247pc;
        this.JXf = zAy.ZAy();
        this.qQ = ZAy(zAy.HFI, false);
        List<String> list = zAy.qQ;
        this.CjQ = list != null ? ZAy(list, true) : null;
        String str = zAy.CjQ;
        this.JEb = str != null ? ZAy(str, false) : null;
        this.cMH = zAy.toString();
    }

    public String JXf() {
        if (this.HFI.isEmpty()) {
            return "";
        }
        return this.cMH.substring(this.cMH.indexOf(58, this.ZAy.length() + 3) + 1, this.cMH.indexOf(64));
    }

    public URL ZAy() {
        try {
            return new URL(this.cMH);
        } catch (MalformedURLException e2) {
            throw new RuntimeException(e2);
        }
    }

    public String ed() {
        if (this.ys.isEmpty()) {
            return "";
        }
        int length = this.ZAy.length() + 3;
        String str = this.cMH;
        return this.cMH.substring(length, com.bytedance.sdk.component.ed.ZAy.ed.JEb.ZAy(str, length, str.length(), ":@"));
    }

    public boolean equals(Object obj) {
        return (obj instanceof qQ) && ((qQ) obj).cMH.equals(this.cMH);
    }

    public int hashCode() {
        return this.cMH.hashCode();
    }

    public List<String> pc() {
        int iIndexOf = this.cMH.indexOf(47, this.ZAy.length() + 3);
        String str = this.cMH;
        int iZAy = com.bytedance.sdk.component.ed.ZAy.ed.JEb.ZAy(str, iIndexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (iIndexOf < iZAy) {
            int i7 = iIndexOf + 1;
            int iZAy2 = com.bytedance.sdk.component.ed.ZAy.ed.JEb.ZAy(this.cMH, i7, iZAy, '/');
            arrayList.add(this.cMH.substring(i7, iZAy2));
            iIndexOf = iZAy2;
        }
        return arrayList;
    }

    public String toString() {
        return this.cMH;
    }

    public String ys() {
        if (this.CjQ == null) {
            return null;
        }
        int iIndexOf = this.cMH.indexOf(63) + 1;
        String str = this.cMH;
        return this.cMH.substring(iIndexOf, com.bytedance.sdk.component.ed.ZAy.ed.JEb.ZAy(str, iIndexOf, str.length(), '#'));
    }

    public static int ZAy(String str) {
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    public static qQ JXf(String str) {
        ZAy zAy = new ZAy();
        if (zAy.ZAy((qQ) null, str) == ZAy.EnumC0086ZAy.SUCCESS) {
            return zAy.ed();
        }
        return null;
    }

    public static void ZAy(StringBuilder sb2, List<String> list) {
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            sb2.append('/');
            sb2.append(list.get(i7));
        }
    }

    public static void ed(StringBuilder sb2, List<String> list) {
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

    public static String ZAy(String str, boolean z3) {
        return ZAy(str, 0, str.length(), z3);
    }

    private List<String> ZAy(List<String> list, boolean z3) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i7 = 0; i7 < size; i7++) {
            String str = list.get(i7);
            arrayList.add(str != null ? ZAy(str, z3) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static List<String> ed(String str) {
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

    public static String ZAy(String str, int i7, int i9, boolean z3) {
        for (int i10 = i7; i10 < i9; i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '%' || (cCharAt == '+' && z3)) {
                com.bytedance.sdk.component.ed.ZAy.ed.ZAy zAy = new com.bytedance.sdk.component.ed.ZAy.ed.ZAy();
                zAy.ZAy(str, i7, i10);
                ZAy(zAy, str, i10, i9, z3);
                return zAy.JXf();
            }
        }
        return str.substring(i7, i9);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void ZAy(com.bytedance.sdk.component.ed.ZAy.ed.ZAy r5, java.lang.String r6, int r7, int r8, boolean r9) {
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
            int r2 = com.bytedance.sdk.component.ed.ZAy.ed.JEb.ZAy(r2)
            char r3 = r6.charAt(r1)
            int r3 = com.bytedance.sdk.component.ed.ZAy.ed.JEb.ZAy(r3)
            r4 = -1
            if (r2 == r4) goto L39
            if (r3 == r4) goto L39
            int r7 = r2 << 4
            int r7 = r7 + r3
            r5.ed(r7)
            r7 = r1
            goto L3c
        L2d:
            r1 = 43
            if (r0 != r1) goto L39
            if (r9 == 0) goto L39
            r1 = 32
            r5.ed(r1)
            goto L3c
        L39:
            r5.ZAy(r0)
        L3c:
            int r0 = java.lang.Character.charCount(r0)
            int r7 = r7 + r0
            goto L0
        L42:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.ed.ZAy.qQ.ZAy(com.bytedance.sdk.component.ed.ZAy.ed.ZAy, java.lang.String, int, int, boolean):void");
    }

    public static boolean ZAy(String str, int i7, int i9) {
        int i10 = i7 + 2;
        return i10 < i9 && str.charAt(i7) == '%' && com.bytedance.sdk.component.ed.ZAy.ed.JEb.ZAy(str.charAt(i7 + 1)) != -1 && com.bytedance.sdk.component.ed.ZAy.ed.JEb.ZAy(str.charAt(i10)) != -1;
    }

    public static String ZAy(String str, int i7, int i9, String str2, boolean z3, boolean z7, boolean z10, boolean z11, Charset charset) {
        int iCharCount = i7;
        while (iCharCount < i9) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt >= 32 && iCodePointAt != 127 && (iCodePointAt < 128 || !z11)) {
                if (str2.indexOf(iCodePointAt) == -1 && ((iCodePointAt != 37 || (z3 && (!z7 || ZAy(str, iCharCount, i9)))) && (iCodePointAt != 43 || !z10))) {
                    iCharCount += Character.charCount(iCodePointAt);
                } else {
                    com.bytedance.sdk.component.ed.ZAy.ed.ZAy zAy = new com.bytedance.sdk.component.ed.ZAy.ed.ZAy();
                    zAy.ZAy(str, i7, iCharCount);
                    ZAy(zAy, str, iCharCount, i9, str2, z3, z7, z10, z11, charset);
                    return zAy.JXf();
                }
            } else {
                com.bytedance.sdk.component.ed.ZAy.ed.ZAy zAy2 = new com.bytedance.sdk.component.ed.ZAy.ed.ZAy();
                zAy2.ZAy(str, i7, iCharCount);
                ZAy(zAy2, str, iCharCount, i9, str2, z3, z7, z10, z11, charset);
                return zAy2.JXf();
            }
        }
        return str.substring(i7, i9);
    }

    public static void ZAy(com.bytedance.sdk.component.ed.ZAy.ed.ZAy zAy, String str, int i7, int i9, String str2, boolean z3, boolean z7, boolean z10, boolean z11, Charset charset) {
        com.bytedance.sdk.component.ed.ZAy.ed.ZAy zAy2 = null;
        while (i7 < i9) {
            int iCodePointAt = str.codePointAt(i7);
            if (!z3 || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt == 43 && z10) {
                    zAy.ZAy(z3 ? "+" : "%2B");
                } else if (iCodePointAt >= 32 && iCodePointAt != 127 && ((iCodePointAt < 128 || !z11) && str2.indexOf(iCodePointAt) == -1 && (iCodePointAt != 37 || (z3 && (!z7 || ZAy(str, i7, i9)))))) {
                    zAy.ZAy(iCodePointAt);
                } else {
                    if (zAy2 == null) {
                        zAy2 = new com.bytedance.sdk.component.ed.ZAy.ed.ZAy();
                    }
                    if (charset != null && !charset.equals(com.bytedance.sdk.component.ed.ZAy.ed.JEb.ZAy)) {
                        zAy2.ZAy(str, i7, Character.charCount(iCodePointAt) + i7, charset);
                    } else {
                        zAy2.ZAy(iCodePointAt);
                    }
                    while (!zAy2.ZAy()) {
                        byte bEd = zAy2.ed();
                        zAy.ed(37);
                        char[] cArr = f18246pc;
                        zAy.ed((int) cArr[((bEd & 255) >> 4) & 15]);
                        zAy.ed((int) cArr[bEd & 15]);
                    }
                }
            }
            i7 += Character.charCount(iCodePointAt);
        }
    }

    public static String ZAy(String str, String str2, boolean z3, boolean z7, boolean z10, boolean z11) {
        return ZAy(str, 0, str.length(), str2, z3, z7, z10, z11, null);
    }
}
