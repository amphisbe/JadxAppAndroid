package com.facebook.ads.redexgen.core;

import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.df, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2269df extends InputStream {
    public int A00;
    public long A01;
    public InterfaceC2861nl A02;
    public final Uri A03;
    public final InterfaceC12604w A04;
    public final C2223cu A05;
    public final String A06;

    public C2269df(C2223cu c2223cu, Uri uri, InterfaceC12604w interfaceC12604w) throws IOException {
        this.A05 = c2223cu;
        this.A04 = interfaceC12604w;
        this.A03 = uri;
        this.A06 = C2308eJ.A09(this.A05, this.A03);
        A00(0);
    }

    private void A00(int i7) throws IOException {
        if (this.A02 != null) {
            this.A02.close();
        }
        this.A02 = this.A04.A5A();
        this.A01 = (int) this.A02.AFy(new AnonymousClass56(this.A03, i7, -1L, this.A06));
    }

    @Override // java.io.InputStream
    public final int available() {
        return ((int) this.A01) - this.A00;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.A02.close();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        byte[] b8 = new byte[1];
        return read(b8);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i7, int i9) throws IOException {
        int i10 = this.A02.read(bArr, i7, i9);
        int read = this.A00;
        this.A00 = read + i10;
        return i10;
    }

    @Override // java.io.InputStream
    public final long skip(long j) throws IOException {
        long j9 = this.A01 - ((long) this.A00);
        if (j9 <= 0) {
            return 0L;
        }
        if (j > j9) {
            j = j9;
        }
        this.A00 = (int) (((long) this.A00) + j);
        A00(this.A00);
        return j;
    }
}
