package com.mbridge.msdk.thrid.okhttp;

import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.regex.Pattern;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class j {
    private static final Pattern j = Pattern.compile("(\\d{2,4})[^\\d]*");
    private static final Pattern k = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Pattern f28570l = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Pattern f28571m = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f28572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f28573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f28574c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f28575d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f28576e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f28577f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f28578g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f28579h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f28580i;

    private j(String str, String str2, long j9, String str3, String str4, boolean z3, boolean z7, boolean z10, boolean z11) {
        this.f28572a = str;
        this.f28573b = str2;
        this.f28574c = j9;
        this.f28575d = str3;
        this.f28576e = str4;
        this.f28577f = z3;
        this.f28578g = z7;
        this.f28580i = z10;
        this.f28579h = z11;
    }

    public String a() {
        return this.f28572a;
    }

    public String b() {
        return this.f28573b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return jVar.f28572a.equals(this.f28572a) && jVar.f28573b.equals(this.f28573b) && jVar.f28575d.equals(this.f28575d) && jVar.f28576e.equals(this.f28576e) && jVar.f28574c == this.f28574c && jVar.f28577f == this.f28577f && jVar.f28578g == this.f28578g && jVar.f28579h == this.f28579h && jVar.f28580i == this.f28580i;
    }

    public int hashCode() {
        int iF = AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER, 31, this.f28572a), 31, this.f28573b), 31, this.f28575d), 31, this.f28576e);
        long j9 = this.f28574c;
        return ((((((((iF + ((int) (j9 ^ (j9 >>> 32)))) * 31) + (!this.f28577f ? 1 : 0)) * 31) + (!this.f28578g ? 1 : 0)) * 31) + (!this.f28579h ? 1 : 0)) * 31) + (!this.f28580i ? 1 : 0);
    }

    public String toString() {
        return a(false);
    }

    private static boolean a(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        return str.endsWith(str2) && str.charAt((str.length() - str2.length()) - 1) == '.' && !com.mbridge.msdk.thrid.okhttp.internal.c.d(str);
    }

    private static long b(String str) {
        try {
            long j9 = Long.parseLong(str);
            if (j9 <= 0) {
                return Long.MIN_VALUE;
            }
            return j9;
        } catch (NumberFormatException e2) {
            if (str.matches("-?\\d+")) {
                return str.startsWith("-") ? Long.MIN_VALUE : Long.MAX_VALUE;
            }
            throw e2;
        }
    }

    public static j a(q qVar, String str) {
        return a(System.currentTimeMillis(), qVar, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00c1 A[PHI: r0
  0x00c1: PHI (r0v16 long) = (r0v2 long), (r0v6 long) binds: [B:42:0x00bf, B:53:0x00e2] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.mbridge.msdk.thrid.okhttp.j a(long r23, com.mbridge.msdk.thrid.okhttp.q r25, java.lang.String r26) {
        /*
            Method dump skipped, instruction units count: 310
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okhttp.j.a(long, com.mbridge.msdk.thrid.okhttp.q, java.lang.String):com.mbridge.msdk.thrid.okhttp.j");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static long a(java.lang.String r12, int r13, int r14) {
        /*
            Method dump skipped, instruction units count: 287
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okhttp.j.a(java.lang.String, int, int):long");
    }

    private static int a(String str, int i7, int i9, boolean z3) {
        while (i7 < i9) {
            char cCharAt = str.charAt(i7);
            if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || (cCharAt >= '0' && cCharAt <= '9') || ((cCharAt >= 'a' && cCharAt <= 'z') || ((cCharAt >= 'A' && cCharAt <= 'Z') || cCharAt == ':'))) == (!z3)) {
                return i7;
            }
            i7++;
        }
        return i9;
    }

    private static String a(String str) {
        if (!str.endsWith(".")) {
            if (str.startsWith(".")) {
                str = str.substring(1);
            }
            String strA = com.mbridge.msdk.thrid.okhttp.internal.c.a(str);
            if (strA != null) {
                return strA;
            }
            throw new IllegalArgumentException();
        }
        throw new IllegalArgumentException();
    }

    public static List<j> a(q qVar, p pVar) {
        List<String> listC = pVar.c("Set-Cookie");
        int size = listC.size();
        ArrayList arrayList = null;
        for (int i7 = 0; i7 < size; i7++) {
            j jVarA = a(qVar, listC.get(i7));
            if (jVarA != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(jVarA);
            }
        }
        if (arrayList != null) {
            return Collections.unmodifiableList(arrayList);
        }
        return Collections.emptyList();
    }

    public String a(boolean z3) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f28572a);
        sb2.append('=');
        sb2.append(this.f28573b);
        if (this.f28579h) {
            if (this.f28574c == Long.MIN_VALUE) {
                sb2.append("; max-age=0");
            } else {
                sb2.append("; expires=");
                sb2.append(com.mbridge.msdk.thrid.okhttp.internal.http.d.a(new Date(this.f28574c)));
            }
        }
        if (!this.f28580i) {
            sb2.append("; domain=");
            if (z3) {
                sb2.append(".");
            }
            sb2.append(this.f28575d);
        }
        sb2.append("; path=");
        sb2.append(this.f28576e);
        if (this.f28577f) {
            sb2.append("; secure");
        }
        if (this.f28578g) {
            sb2.append("; httponly");
        }
        return sb2.toString();
    }
}
