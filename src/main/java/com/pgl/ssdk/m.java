package com.pgl.ssdk;

import java.io.IOException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public class m implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FileChannel f30675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f30676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f30677c;

    public m(FileChannel fileChannel, long j, long j9) {
        if (j < 0) {
            throw new IndexOutOfBoundsException("offset: ".concat(String.valueOf(j9)));
        }
        if (j9 < 0) {
            throw new IndexOutOfBoundsException("size: ".concat(String.valueOf(j9)));
        }
        this.f30675a = fileChannel;
        this.f30676b = j;
        this.f30677c = j9;
    }

    @Override // com.pgl.ssdk.q
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public m a(long j, long j9) {
        long jA = a();
        a(j, j9, jA);
        return (j == 0 && j9 == jA) ? this : new m(this.f30675a, this.f30676b + j, j9);
    }

    private static void a(long j, long j9, long j10) {
        if (j < 0) {
            throw new IndexOutOfBoundsException("offset: ".concat(String.valueOf(j)));
        }
        if (j9 < 0) {
            throw new IndexOutOfBoundsException("size: ".concat(String.valueOf(j9)));
        }
        if (j > j10) {
            throw new IndexOutOfBoundsException(Z1.a.g(j10, ")", AbstractC3879d.r(j, "offset (", ") > source size (")));
        }
        long j11 = j + j9;
        if (j11 < j) {
            throw new IndexOutOfBoundsException(Z1.a.g(j9, ") overflow", AbstractC3879d.r(j, "offset (", ") + size (")));
        }
        if (j11 <= j10) {
            return;
        }
        StringBuilder sbR = AbstractC3879d.r(j, "offset (", ") + size (");
        sbR.append(j9);
        sbR.append(") > source size (");
        sbR.append(j10);
        sbR.append(")");
        throw new IndexOutOfBoundsException(sbR.toString());
    }

    @Override // com.pgl.ssdk.q
    public long a() {
        long j = this.f30677c;
        if (j != -1) {
            return j;
        }
        try {
            return this.f30675a.size();
        } catch (IOException unused) {
            return 0L;
        }
    }

    public void a(long j, int i7, ByteBuffer byteBuffer) throws IOException {
        int i9;
        a(j, i7, a());
        if (i7 == 0) {
            return;
        }
        if (i7 <= byteBuffer.remaining()) {
            long j9 = this.f30676b + j;
            int iLimit = byteBuffer.limit();
            try {
                byteBuffer.limit(byteBuffer.position() + i7);
                while (i7 > 0) {
                    synchronized (this.f30675a) {
                        this.f30675a.position(j9);
                        i9 = this.f30675a.read(byteBuffer);
                    }
                    j9 += (long) i9;
                    i7 -= i9;
                }
                return;
            } finally {
                byteBuffer.limit(iLimit);
            }
        }
        throw new BufferOverflowException();
    }

    @Override // com.pgl.ssdk.q
    public ByteBuffer a(long j, int i7) throws IOException {
        if (i7 >= 0) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i7);
            a(j, i7, byteBufferAllocate);
            byteBufferAllocate.flip();
            return byteBufferAllocate;
        }
        throw new IndexOutOfBoundsException("size: ".concat(String.valueOf(i7)));
    }
}
