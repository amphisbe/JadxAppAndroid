package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ByteString implements Iterable<Byte>, Serializable {
    static final int CONCATENATE_BY_COPY_SIZE = 128;
    public static final ByteString EMPTY = new C3113t(Internal.EMPTY_BYTE_ARRAY);
    static final int MAX_READ_FROM_CHUNK_SIZE = 8192;
    static final int MIN_READ_FROM_CHUNK_SIZE = 256;
    private static final int UNSIGNED_BYTE_MASK = 255;
    private static final Comparator<ByteString> UNSIGNED_LEXICOGRAPHICAL_COMPARATOR;
    private static final InterfaceC3105q byteArrayCopier;
    private static final long serialVersionUID = 1;
    private int hash = 0;

    public interface ByteIterator extends Iterator<Byte> {
        byte nextByte();
    }

    static {
        C3090l c3090l = null;
        byteArrayCopier = C3063c.isOnAndroidDevice() ? new C3116u(c3090l) : new C3099o(c3090l);
        UNSIGNED_LEXICOGRAPHICAL_COMPARATOR = new C3093m();
    }

    private static ByteString balancedConcat(Iterator<ByteString> it, int i7) {
        if (i7 < 1) {
            throw new IllegalArgumentException(AbstractC4549a.e(i7, "length (", ") must be >= 1"));
        }
        if (i7 == 1) {
            return it.next();
        }
        int i9 = i7 >>> 1;
        return balancedConcat(it, i9).concat(balancedConcat(it, i7 - i9));
    }

    public static void checkIndex(int i7, int i9) {
        if (((i9 - (i7 + 1)) | i7) < 0) {
            if (i7 >= 0) {
                throw new ArrayIndexOutOfBoundsException(Z1.a.e(i7, i9, "Index > length: ", ", "));
            }
            throw new ArrayIndexOutOfBoundsException(AbstractC3879d.k(i7, "Index < 0: "));
        }
    }

    public static int checkRange(int i7, int i9, int i10) {
        int i11 = i9 - i7;
        if ((i7 | i9 | i11 | (i10 - i9)) >= 0) {
            return i11;
        }
        if (i7 < 0) {
            throw new IndexOutOfBoundsException(AbstractC4549a.e(i7, "Beginning index: ", " < 0"));
        }
        if (i9 < i7) {
            throw new IndexOutOfBoundsException(Z1.a.e(i7, i9, "Beginning index larger than ending index: ", ", "));
        }
        throw new IndexOutOfBoundsException(Z1.a.e(i9, i10, "End index: ", " >= "));
    }

    public static ByteString copyFrom(byte[] bArr, int i7, int i9) {
        checkRange(i7, i7 + i9, bArr.length);
        return new C3113t(byteArrayCopier.copyFrom(bArr, i7, i9));
    }

    public static ByteString copyFromUtf8(String str) {
        return new C3113t(str.getBytes(Internal.UTF_8));
    }

    public static final ByteString empty() {
        return EMPTY;
    }

    private static int extractHexDigit(String str, int i7) {
        int iHexDigit = hexDigit(str.charAt(i7));
        if (iHexDigit != -1) {
            return iHexDigit;
        }
        StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("Invalid hexString ", str, " must only contain [0-9a-fA-F] but contained ");
        sbK.append(str.charAt(i7));
        sbK.append(" at index ");
        sbK.append(i7);
        throw new NumberFormatException(sbK.toString());
    }

    public static ByteString fromHex(String str) {
        if (str.length() % 2 != 0) {
            StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("Invalid hexString ", str, " of length ");
            sbK.append(str.length());
            sbK.append(" must be even.");
            throw new NumberFormatException(sbK.toString());
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i7 = 0; i7 < length; i7++) {
            int i9 = i7 * 2;
            bArr[i7] = (byte) (extractHexDigit(str, i9 + 1) | (extractHexDigit(str, i9) << 4));
        }
        return new C3113t(bArr);
    }

    private static int hexDigit(char c5) {
        if (c5 >= '0' && c5 <= '9') {
            return c5 - '0';
        }
        if (c5 >= 'A' && c5 <= 'F') {
            return c5 - '7';
        }
        if (c5 < 'a' || c5 > 'f') {
            return -1;
        }
        return c5 - 'W';
    }

    public static r newCodedBuilder(int i7) {
        return new r(i7, null);
    }

    public static Output newOutput(int i7) {
        return new Output(i7);
    }

    private static ByteString readChunk(InputStream inputStream, int i7) throws IOException {
        byte[] bArr = new byte[i7];
        int i9 = 0;
        while (i9 < i7) {
            int i10 = inputStream.read(bArr, i9, i7 - i9);
            if (i10 == -1) {
                break;
            }
            i9 += i10;
        }
        if (i9 == 0) {
            return null;
        }
        return copyFrom(bArr, 0, i9);
    }

    public static ByteString readFrom(InputStream inputStream) throws IOException {
        return readFrom(inputStream, 256, MAX_READ_FROM_CHUNK_SIZE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int toInt(byte b8) {
        return b8 & 255;
    }

    private String truncateAndEscapeForDisplay() {
        if (size() <= 50) {
            return V1.escapeBytes(this);
        }
        return V1.escapeBytes(substring(0, 47)) + "...";
    }

    public static Comparator<ByteString> unsignedLexicographicalComparator() {
        return UNSIGNED_LEXICOGRAPHICAL_COMPARATOR;
    }

    public static ByteString wrap(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasArray()) {
            return new C3086j1(byteBuffer);
        }
        return wrap(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining());
    }

    public abstract ByteBuffer asReadOnlyByteBuffer();

    public abstract List<ByteBuffer> asReadOnlyByteBufferList();

    public abstract byte byteAt(int i7);

    public final ByteString concat(ByteString byteString) {
        if (Integer.MAX_VALUE - size() >= byteString.size()) {
            return C3127x1.concatenate(this, byteString);
        }
        throw new IllegalArgumentException("ByteString would be too long: " + size() + "+" + byteString.size());
    }

    public abstract void copyTo(ByteBuffer byteBuffer);

    public void copyTo(byte[] bArr, int i7) {
        copyTo(bArr, 0, i7, size());
    }

    public abstract void copyToInternal(byte[] bArr, int i7, int i9, int i10);

    public final boolean endsWith(ByteString byteString) {
        return size() >= byteString.size() && substring(size() - byteString.size()).equals(byteString);
    }

    public abstract boolean equals(Object obj);

    public abstract int getTreeDepth();

    public final int hashCode() {
        int iPartialHash = this.hash;
        if (iPartialHash == 0) {
            int size = size();
            iPartialHash = partialHash(size, 0, size);
            if (iPartialHash == 0) {
                iPartialHash = 1;
            }
            this.hash = iPartialHash;
        }
        return iPartialHash;
    }

    public abstract byte internalByteAt(int i7);

    public abstract boolean isBalanced();

    public final boolean isEmpty() {
        return size() == 0;
    }

    public abstract boolean isValidUtf8();

    public abstract CodedInputStream newCodedInput();

    public abstract InputStream newInput();

    public abstract int partialHash(int i7, int i9, int i10);

    public abstract int partialIsValidUtf8(int i7, int i9, int i10);

    public final int peekCachedHashCode() {
        return this.hash;
    }

    public abstract int size();

    public final boolean startsWith(ByteString byteString) {
        return size() >= byteString.size() && substring(0, byteString.size()).equals(byteString);
    }

    public final ByteString substring(int i7) {
        return substring(i7, size());
    }

    public abstract ByteString substring(int i7, int i9);

    public final byte[] toByteArray() {
        int size = size();
        if (size == 0) {
            return Internal.EMPTY_BYTE_ARRAY;
        }
        byte[] bArr = new byte[size];
        copyToInternal(bArr, 0, 0, size);
        return bArr;
    }

    public final String toString(String str) throws UnsupportedEncodingException {
        try {
            return toString(Charset.forName(str));
        } catch (UnsupportedCharsetException e2) {
            UnsupportedEncodingException unsupportedEncodingException = new UnsupportedEncodingException(str);
            unsupportedEncodingException.initCause(e2);
            throw unsupportedEncodingException;
        }
    }

    public abstract String toStringInternal(Charset charset);

    public final String toStringUtf8() {
        return toString(Internal.UTF_8);
    }

    public abstract void writeTo(ByteOutput byteOutput) throws IOException;

    public abstract void writeTo(OutputStream outputStream) throws IOException;

    public final void writeTo(OutputStream outputStream, int i7, int i9) throws IOException {
        checkRange(i7, i7 + i9, size());
        if (i9 > 0) {
            writeToInternal(outputStream, i7, i9);
        }
    }

    public abstract void writeToInternal(OutputStream outputStream, int i7, int i9) throws IOException;

    public abstract void writeToReverse(ByteOutput byteOutput) throws IOException;

    public static Output newOutput() {
        return new Output(128);
    }

    public static ByteString readFrom(InputStream inputStream, int i7) throws IOException {
        return readFrom(inputStream, i7, i7);
    }

    @Deprecated
    public final void copyTo(byte[] bArr, int i7, int i9, int i10) {
        checkRange(i7, i7 + i10, size());
        checkRange(i9, i9 + i10, bArr.length);
        if (i10 > 0) {
            copyToInternal(bArr, i7, i9, i10);
        }
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: iterator, reason: merged with bridge method [inline-methods] */
    public Iterator<Byte> iterator2() {
        return new C3090l(this);
    }

    public static ByteString copyFrom(byte[] bArr) {
        return copyFrom(bArr, 0, bArr.length);
    }

    public static ByteString readFrom(InputStream inputStream, int i7, int i9) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (true) {
            ByteString chunk = readChunk(inputStream, i7);
            if (chunk == null) {
                return copyFrom(arrayList);
            }
            arrayList.add(chunk);
            i7 = Math.min(i7 * 2, i9);
        }
    }

    public static final class Output extends OutputStream {
        private static final byte[] EMPTY_BYTE_ARRAY = new byte[0];
        private byte[] buffer;
        private int bufferPos;
        private final ArrayList<ByteString> flushedBuffers;
        private int flushedBuffersTotalBytes;
        private final int initialCapacity;

        public Output(int i7) {
            if (i7 < 0) {
                throw new IllegalArgumentException("Buffer size < 0");
            }
            this.initialCapacity = i7;
            this.flushedBuffers = new ArrayList<>();
            this.buffer = new byte[i7];
        }

        private void flushFullBuffer(int i7) {
            this.flushedBuffers.add(new C3113t(this.buffer));
            int length = this.flushedBuffersTotalBytes + this.buffer.length;
            this.flushedBuffersTotalBytes = length;
            this.buffer = new byte[Math.max(this.initialCapacity, Math.max(i7, length >>> 1))];
            this.bufferPos = 0;
        }

        private void flushLastBuffer() {
            int i7 = this.bufferPos;
            byte[] bArr = this.buffer;
            if (i7 >= bArr.length) {
                this.flushedBuffers.add(new C3113t(this.buffer));
                this.buffer = EMPTY_BYTE_ARRAY;
            } else if (i7 > 0) {
                this.flushedBuffers.add(new C3113t(Arrays.copyOf(bArr, i7)));
            }
            this.flushedBuffersTotalBytes += this.bufferPos;
            this.bufferPos = 0;
        }

        public synchronized void reset() {
            this.flushedBuffers.clear();
            this.flushedBuffersTotalBytes = 0;
            this.bufferPos = 0;
        }

        public synchronized int size() {
            return this.flushedBuffersTotalBytes + this.bufferPos;
        }

        public synchronized ByteString toByteString() {
            flushLastBuffer();
            return ByteString.copyFrom(this.flushedBuffers);
        }

        public String toString() {
            return String.format("<ByteString.Output@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
        }

        @Override // java.io.OutputStream
        public synchronized void write(int i7) {
            try {
                if (this.bufferPos == this.buffer.length) {
                    flushFullBuffer(1);
                }
                byte[] bArr = this.buffer;
                int i9 = this.bufferPos;
                this.bufferPos = i9 + 1;
                bArr[i9] = (byte) i7;
            } catch (Throwable th) {
                throw th;
            }
        }

        public void writeTo(OutputStream outputStream) throws IOException {
            int i7;
            ByteString[] byteStringArr;
            byte[] bArr;
            int i9;
            synchronized (this) {
                byteStringArr = (ByteString[]) this.flushedBuffers.toArray(new ByteString[0]);
                bArr = this.buffer;
                i9 = this.bufferPos;
            }
            for (ByteString byteString : byteStringArr) {
                byteString.writeTo(outputStream);
            }
            outputStream.write(Arrays.copyOf(bArr, i9));
        }

        @Override // java.io.OutputStream
        public synchronized void write(byte[] bArr, int i7, int i9) {
            try {
                byte[] bArr2 = this.buffer;
                int length = bArr2.length;
                int i10 = this.bufferPos;
                if (i9 <= length - i10) {
                    System.arraycopy(bArr, i7, bArr2, i10, i9);
                    this.bufferPos += i9;
                } else {
                    int length2 = bArr2.length - i10;
                    System.arraycopy(bArr, i7, bArr2, i10, length2);
                    int i11 = i9 - length2;
                    flushFullBuffer(i11);
                    System.arraycopy(bArr, i7 + length2, this.buffer, 0, i11);
                    this.bufferPos = i11;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static ByteString copyFrom(ByteBuffer byteBuffer, int i7) {
        checkRange(0, i7, byteBuffer.remaining());
        byte[] bArr = new byte[i7];
        byteBuffer.get(bArr);
        return new C3113t(bArr);
    }

    public static ByteString wrap(byte[] bArr) {
        return new C3113t(bArr);
    }

    public final String toString(Charset charset) {
        return size() == 0 ? "" : toStringInternal(charset);
    }

    public static ByteString wrap(byte[] bArr, int i7, int i9) {
        return new C3102p(bArr, i7, i9);
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        return com.mbridge.msdk.video.bt.component.e.i(com.applovin.impl.N.o(size, "<ByteString@", hexString, " size=", " contents=\""), truncateAndEscapeForDisplay(), "\">");
    }

    public static ByteString copyFrom(ByteBuffer byteBuffer) {
        return copyFrom(byteBuffer, byteBuffer.remaining());
    }

    public static ByteString copyFrom(String str, String str2) throws UnsupportedEncodingException {
        return new C3113t(str.getBytes(str2));
    }

    public static ByteString copyFrom(String str, Charset charset) {
        return new C3113t(str.getBytes(charset));
    }

    public static ByteString copyFrom(Iterable<ByteString> iterable) {
        int size;
        if (!(iterable instanceof Collection)) {
            Iterator<ByteString> it = iterable.iterator();
            size = 0;
            while (it.hasNext()) {
                it.next();
                size++;
            }
        } else {
            size = ((Collection) iterable).size();
        }
        if (size == 0) {
            return EMPTY;
        }
        return balancedConcat(iterable.iterator(), size);
    }
}
