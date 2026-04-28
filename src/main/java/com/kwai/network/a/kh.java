package com.kwai.network.a;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class kh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char[] f22525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f22526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f22527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f22528d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f22529e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f22530f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final jh f22531g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f22532h;

    public kh(String src, int i7, int i9, jh tokenFactory) {
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(tokenFactory, "tokenFactory");
        this.f22532h = src;
        this.f22529e = -1;
        if (src == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        char[] charArray = src.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "(this as java.lang.String).toCharArray()");
        this.f22525a = charArray;
        this.f22526b = i7;
        this.f22527c = i9;
        this.f22528d = i7;
        this.f22531g = tokenFactory;
    }

    public final Object a(StringBuilder sb2, int i7) {
        hh hhVar;
        String strValueOf = String.valueOf(sb2);
        if (i7 == -1 && (hhVar = this.f22531g.f22446b.get((strValueOf = String.valueOf(sb2)))) != null) {
            return hhVar;
        }
        try {
            return this.f22531g.a(strValueOf);
        } catch (IllegalArgumentException e2) {
            throw new IllegalArgumentException(e2.getMessage() + ": " + this);
        }
    }

    public final void b() {
        int i7 = this.f22529e;
        if (i7 == -1) {
            throw new IllegalStateException();
        }
        this.f22528d = i7;
        this.f22529e = -1;
        this.f22530f = null;
    }

    public String toString() {
        char c5;
        int i7 = this.f22528d;
        int i9 = this.f22526b;
        if (i7 > i9) {
            i7--;
        }
        int iMax = Math.max(i7 - 30, i9);
        int i10 = i7;
        while (i10 > iMax && (c5 = this.f22525a[i10 - 1]) != ';' && c5 != '{' && c5 != '}') {
            i10--;
        }
        int iMin = Math.min(i7 + 30, this.f22527c);
        while (i7 < iMin) {
            char c8 = this.f22525a[i7];
            if (c8 == ';' || c8 == '{' || c8 == '}') {
                i7++;
                break;
            }
            i7++;
        }
        StringBuilder sb2 = new StringBuilder();
        String str = this.f22532h;
        int i11 = this.f22528d;
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = str.substring(i10, i11);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        sb2.append(strSubstring);
        sb2.append("^");
        String str2 = this.f22532h;
        int i12 = this.f22528d;
        if (str2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring2 = str2.substring(i12, i7);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        sb2.append(strSubstring2);
        String string = sb2.toString();
        int length = string.length() - 1;
        int i13 = 0;
        boolean z3 = false;
        while (i13 <= length) {
            boolean z7 = Intrinsics.compare((int) string.charAt(!z3 ? i13 : length), 32) <= 0;
            if (z3) {
                if (!z7) {
                    break;
                }
                length--;
            } else if (z7) {
                i13++;
            } else {
                z3 = true;
            }
        }
        return string.subSequence(i13, length + 1).toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0086, code lost:
    
        r1 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0088, code lost:
    
        if (r1 >= r8) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x008a, code lost:
    
        r1 = r10[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008d, code lost:
    
        r1 = (char) 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0091, code lost:
    
        if (r1 != '=') goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0095, code lost:
    
        if (r11 == '!') goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0097, code lost:
    
        switch(r11) {
            case 60: goto L57;
            case 61: goto L55;
            case 62: goto L53;
            default: goto L71;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x009b, code lost:
    
        r16.f22528d = r7 + 2;
        r1 = com.kwai.network.a.hh.f22293o;
        r16.f22530f = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00a3, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00a4, code lost:
    
        r16.f22528d = r7 + 2;
        r1 = com.kwai.network.a.hh.f22294p;
        r16.f22530f = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00ac, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ad, code lost:
    
        r16.f22528d = r7 + 2;
        r1 = com.kwai.network.a.hh.f22291m;
        r16.f22530f = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00b5, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00b6, code lost:
    
        r16.f22528d = r7 + 2;
        r1 = com.kwai.network.a.hh.f22295q;
        r16.f22530f = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00be, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00c1, code lost:
    
        if (r11 != '&') goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00c3, code lost:
    
        if (r1 != '&') goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00c5, code lost:
    
        r16.f22528d = r7 + 2;
        r1 = com.kwai.network.a.hh.f22296r;
        r16.f22530f = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00cd, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00d0, code lost:
    
        if (r11 != '|') goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00d2, code lost:
    
        if (r1 != '|') goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00d4, code lost:
    
        r16.f22528d = r7 + 2;
        r1 = com.kwai.network.a.hh.f22297s;
        r16.f22530f = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00dc, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00e7, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.compare((int) r11, (int) ((char) r16.f22531g.f22445a.length)) >= 0) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00e9, code lost:
    
        r1 = r16.f22531g.f22445a[r11];
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00ef, code lost:
    
        if (r1 == null) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00f1, code lost:
    
        r16.f22528d++;
        r16.f22530f = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00f9, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x010d, code lost:
    
        throw new java.lang.IllegalArgumentException("syntax error: " + r16);
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x016e A[PHI: r1
  0x016e: PHI (r1v47 char) = (r1v25 char), (r1v27 char), (r1v44 char), (r1v45 char), (r1v46 char) binds: [B:107:0x016c, B:112:0x017a, B:125:0x0197, B:122:0x0190, B:119:0x0189] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x025e A[PHI: r5
  0x025e: PHI (r5v2 int) = (r5v1 int), (r5v4 int) binds: [B:173:0x025c, B:169:0x0252] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a() {
        /*
            Method dump skipped, instruction units count: 704
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.kh.a():java.lang.Object");
    }
}
