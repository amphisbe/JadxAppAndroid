package org.chromium.net;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends UploadDataProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile FileChannel f35678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f35679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f35680c = new Object();

    public d(c cVar) {
        this.f35679b = cVar;
    }

    @Override // org.chromium.net.UploadDataProvider, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        FileChannel fileChannel = this.f35678a;
        if (fileChannel != null) {
            fileChannel.close();
        }
    }

    public final FileChannel d() {
        if (this.f35678a == null) {
            synchronized (this.f35680c) {
                try {
                    if (this.f35678a == null) {
                        this.f35678a = this.f35679b.getChannel();
                    }
                } finally {
                }
            }
        }
        return this.f35678a;
    }

    @Override // org.chromium.net.UploadDataProvider
    public final long getLength() {
        return d().size();
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void read(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) throws IOException {
        if (!byteBuffer.hasRemaining()) {
            throw new IllegalStateException("Cronet passed a buffer with no bytes remaining");
        }
        FileChannel fileChannelD = d();
        int i7 = 0;
        while (i7 == 0) {
            int i9 = fileChannelD.read(byteBuffer);
            if (i9 == -1) {
                break;
            } else {
                i7 += i9;
            }
        }
        uploadDataSink.onReadSucceeded(false);
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void rewind(UploadDataSink uploadDataSink) throws IOException {
        d().position(0L);
        uploadDataSink.onRewindSucceeded();
    }
}
