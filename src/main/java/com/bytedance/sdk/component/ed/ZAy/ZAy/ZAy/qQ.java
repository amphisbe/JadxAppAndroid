package com.bytedance.sdk.component.ed.ZAy.ZAy.ZAy;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;

/* JADX INFO: loaded from: classes.dex */
public class qQ extends InputStream {
    InputStream ZAy;
    HttpURLConnection ed;

    public qQ(InputStream inputStream, HttpURLConnection httpURLConnection) {
        this.ZAy = inputStream;
        this.ed = httpURLConnection;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        InputStream inputStream = this.ZAy;
        if (inputStream != null) {
            return inputStream.available();
        }
        return 0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        InputStream inputStream = this.ZAy;
        if (inputStream != null) {
            inputStream.close();
            this.ZAy = null;
        }
        HttpURLConnection httpURLConnection = this.ed;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
            this.ed = null;
        }
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i7) {
        InputStream inputStream = this.ZAy;
        if (inputStream != null) {
            inputStream.mark(i7);
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        InputStream inputStream = this.ZAy;
        if (inputStream != null) {
            return inputStream.markSupported();
        }
        return false;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        InputStream inputStream = this.ZAy;
        if (inputStream != null) {
            return inputStream.read();
        }
        return 0;
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        InputStream inputStream = this.ZAy;
        if (inputStream != null) {
            inputStream.reset();
        }
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        InputStream inputStream = this.ZAy;
        if (inputStream != null) {
            return inputStream.skip(j);
        }
        return 0L;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        InputStream inputStream = this.ZAy;
        if (inputStream != null) {
            return inputStream.read(bArr);
        }
        return 0;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i7, int i9) throws IOException {
        InputStream inputStream = this.ZAy;
        if (inputStream != null) {
            return inputStream.read(bArr, i7, i9);
        }
        return 0;
    }
}
