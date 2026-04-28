package com.mbridge.msdk.thrid.okhttp.internal.http2;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final com.mbridge.msdk.thrid.okio.f f28397a = com.mbridge.msdk.thrid.okio.f.c("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f28398b = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String[] f28399c = new String[64];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final String[] f28400d = new String[256];

    static {
        int i7 = 0;
        int i9 = 0;
        while (true) {
            String[] strArr = f28400d;
            if (i9 >= strArr.length) {
                break;
            }
            strArr[i9] = com.mbridge.msdk.thrid.okhttp.internal.c.a("%8s", Integer.toBinaryString(i9)).replace(' ', '0');
            i9++;
        }
        String[] strArr2 = f28399c;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        strArr2[9] = com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), strArr2[1], "|PADDED");
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i10 = 0; i10 < 3; i10++) {
            int i11 = iArr2[i10];
            int i12 = iArr[0];
            String[] strArr3 = f28399c;
            int i13 = i12 | i11;
            strArr3[i13] = strArr3[i12] + '|' + strArr3[i11];
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strArr3[i12]);
            sb2.append('|');
            strArr3[i13 | 8] = com.mbridge.msdk.video.bt.component.e.i(sb2, strArr3[i11], "|PADDED");
        }
        while (true) {
            String[] strArr4 = f28399c;
            if (i7 >= strArr4.length) {
                return;
            }
            if (strArr4[i7] == null) {
                strArr4[i7] = f28400d[i7];
            }
            i7++;
        }
    }

    private e() {
    }

    public static IllegalArgumentException a(String str, Object... objArr) {
        throw new IllegalArgumentException(com.mbridge.msdk.thrid.okhttp.internal.c.a(str, objArr));
    }

    public static IOException b(String str, Object... objArr) throws IOException {
        throw new IOException(com.mbridge.msdk.thrid.okhttp.internal.c.a(str, objArr));
    }

    public static String a(boolean z3, int i7, int i9, byte b8, byte b10) {
        String[] strArr = f28398b;
        return com.mbridge.msdk.thrid.okhttp.internal.c.a("%s 0x%08x %5d %-13s %s", z3 ? "<<" : ">>", Integer.valueOf(i7), Integer.valueOf(i9), b8 < strArr.length ? strArr[b8] : com.mbridge.msdk.thrid.okhttp.internal.c.a("0x%02x", Byte.valueOf(b8)), a(b8, b10));
    }

    public static String a(byte b8, byte b10) {
        if (b10 == 0) {
            return "";
        }
        if (b8 != 2 && b8 != 3) {
            if (b8 == 4 || b8 == 6) {
                return b10 == 1 ? "ACK" : f28400d[b10];
            }
            if (b8 != 7 && b8 != 8) {
                String[] strArr = f28399c;
                String str = b10 < strArr.length ? strArr[b10] : f28400d[b10];
                if (b8 != 5 || (b10 & 4) == 0) {
                    return (b8 != 0 || (b10 & 32) == 0) ? str : str.replace("PRIORITY", "COMPRESSED");
                }
                return str.replace("HEADERS", "PUSH_PROMISE");
            }
        }
        return f28400d[b10];
    }
}
