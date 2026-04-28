package Wb;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class s {
    public static int a(int i7, int i9, int i10) throws IOException {
        if ((i9 & 8) != 0) {
            i7--;
        }
        if (i10 <= i7) {
            return i7 - i10;
        }
        throw new IOException(Z1.a.e(i10, i7, "PROTOCOL_ERROR padding ", " > remaining length "));
    }
}
