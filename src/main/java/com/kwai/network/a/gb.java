package com.kwai.network.a;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public class gb extends FilterInputStream {
    public gb(InputStream inputStream) {
        super(inputStream);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        long j9 = 0;
        while (j9 < j) {
            long jSkip = ((FilterInputStream) this).in.skip(j - j9);
            if (jSkip == 0) {
                if (read() < 0) {
                    break;
                }
                jSkip = 1;
            }
            j9 += jSkip;
        }
        return j9;
    }
}
