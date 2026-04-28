package com.facebook.ads.redexgen.core;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2163bw extends InputStream {
    public static byte[] A04;
    public MessageDigest A00;
    public final C2223cu A01;
    public final InterfaceC2162bv A02;
    public final FileInputStream A03;

    static {
        A01();
    }

    public static String A00(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] - i10) - 43);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A04 = new byte[]{-52, -61, -76, -23, -8, -15};
    }

    public C2163bw(C2223cu c2223cu, FileInputStream fileInputStream, InterfaceC2162bv interfaceC2162bv) {
        this.A03 = fileInputStream;
        this.A02 = interfaceC2162bv;
        this.A01 = c2223cu;
        try {
            this.A00 = MessageDigest.getInstance(A00(0, 3, 84));
        } catch (NoSuchAlgorithmException unused) {
            this.A00 = null;
        }
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        return this.A03.available();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        byte[] b8 = new byte[1];
        return read(b8);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i7, int i9) throws IOException {
        int i10 = this.A03.read(bArr, i7, i9);
        if (this.A00 != null) {
            try {
                if (i10 > 0) {
                    this.A00.update(bArr, i7, i10);
                } else if (i10 == -1) {
                    this.A02.A9k(C1955Wo.A05(this.A00.digest()));
                    this.A00 = null;
                }
            } catch (Exception e2) {
                this.A00 = null;
                this.A01.A08().ABR(A00(3, 3, 90), AbstractC1862Sv.A13, new C1863Sw(e2));
            }
        }
        return i10;
    }

    @Override // java.io.InputStream
    public final long skip(long j) throws IOException {
        int actuallyRead = (int) j;
        byte[] bArr = new byte[1024];
        long j9 = 0;
        while (actuallyRead > 0) {
            int bytesToRead = read(bArr, 0, Math.min(actuallyRead, 1024));
            if (bytesToRead <= 0) {
                break;
            }
            actuallyRead -= bytesToRead;
            j9 += (long) bytesToRead;
        }
        return j9;
    }
}
