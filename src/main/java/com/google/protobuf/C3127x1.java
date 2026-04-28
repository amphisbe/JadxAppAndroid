package com.google.protobuf;

import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.model.VideoRef;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.protobuf.x1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3127x1 extends ByteString {
    static final int[] minLengthByDepth = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, VideoRef.VALUE_VIDEO_REF_FIRST_SUB_VID, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_VIDEO_QUERY, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    private static final long serialVersionUID = 1;
    private final ByteString left;
    private final int leftLength;
    private final ByteString right;
    private final int totalLength;
    private final int treeDepth;

    public /* synthetic */ C3127x1(ByteString byteString, ByteString byteString2, C3115t1 c3115t1) {
        this(byteString, byteString2);
    }

    public static ByteString concatenate(ByteString byteString, ByteString byteString2) {
        if (byteString2.size() == 0) {
            return byteString;
        }
        if (byteString.size() == 0) {
            return byteString2;
        }
        int size = byteString2.size() + byteString.size();
        if (size < 128) {
            return concatenateBytes(byteString, byteString2);
        }
        if (byteString instanceof C3127x1) {
            C3127x1 c3127x1 = (C3127x1) byteString;
            if (byteString2.size() + c3127x1.right.size() < 128) {
                return new C3127x1(c3127x1.left, concatenateBytes(c3127x1.right, byteString2));
            }
            if (c3127x1.left.getTreeDepth() > c3127x1.right.getTreeDepth() && c3127x1.getTreeDepth() > byteString2.getTreeDepth()) {
                return new C3127x1(c3127x1.left, new C3127x1(c3127x1.right, byteString2));
            }
        }
        return size >= minLength(Math.max(byteString.getTreeDepth(), byteString2.getTreeDepth()) + 1) ? new C3127x1(byteString, byteString2) : new C3118u1(null).balance(byteString, byteString2);
    }

    private static ByteString concatenateBytes(ByteString byteString, ByteString byteString2) {
        int size = byteString.size();
        int size2 = byteString2.size();
        byte[] bArr = new byte[size + size2];
        byteString.copyTo(bArr, 0, 0, size);
        byteString2.copyTo(bArr, 0, size, size2);
        return ByteString.wrap(bArr);
    }

    private boolean equalsFragments(ByteString byteString) {
        C3115t1 c3115t1 = null;
        C3121v1 c3121v1 = new C3121v1(this, c3115t1);
        AbstractC3110s abstractC3110s = (AbstractC3110s) c3121v1.next();
        C3121v1 c3121v12 = new C3121v1(byteString, c3115t1);
        AbstractC3110s abstractC3110s2 = (AbstractC3110s) c3121v12.next();
        int i7 = 0;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            int size = abstractC3110s.size() - i7;
            int size2 = abstractC3110s2.size() - i9;
            int iMin = Math.min(size, size2);
            if (!(i7 == 0 ? abstractC3110s.equalsRange(abstractC3110s2, i9, iMin) : abstractC3110s2.equalsRange(abstractC3110s, i7, iMin))) {
                return false;
            }
            i10 += iMin;
            int i11 = this.totalLength;
            if (i10 >= i11) {
                if (i10 == i11) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == size) {
                i7 = 0;
                abstractC3110s = (AbstractC3110s) c3121v1.next();
            } else {
                i7 += iMin;
                abstractC3110s = abstractC3110s;
            }
            if (iMin == size2) {
                abstractC3110s2 = (AbstractC3110s) c3121v12.next();
                i9 = 0;
            } else {
                i9 += iMin;
            }
        }
    }

    public static int minLength(int i7) {
        int[] iArr = minLengthByDepth;
        if (i7 >= iArr.length) {
            return Integer.MAX_VALUE;
        }
        return iArr[i7];
    }

    public static C3127x1 newInstanceForTest(ByteString byteString, ByteString byteString2) {
        return new C3127x1(byteString, byteString2);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("RopeByteStream instances are not to be serialized directly");
    }

    @Override // com.google.protobuf.ByteString
    public ByteBuffer asReadOnlyByteBuffer() {
        return ByteBuffer.wrap(toByteArray()).asReadOnlyBuffer();
    }

    @Override // com.google.protobuf.ByteString
    public List<ByteBuffer> asReadOnlyByteBufferList() {
        ArrayList arrayList = new ArrayList();
        C3121v1 c3121v1 = new C3121v1(this, null);
        while (c3121v1.hasNext()) {
            arrayList.add(c3121v1.next().asReadOnlyByteBuffer());
        }
        return arrayList;
    }

    @Override // com.google.protobuf.ByteString
    public byte byteAt(int i7) {
        ByteString.checkIndex(i7, this.totalLength);
        return internalByteAt(i7);
    }

    @Override // com.google.protobuf.ByteString
    public void copyTo(ByteBuffer byteBuffer) {
        this.left.copyTo(byteBuffer);
        this.right.copyTo(byteBuffer);
    }

    @Override // com.google.protobuf.ByteString
    public void copyToInternal(byte[] bArr, int i7, int i9, int i10) {
        int i11 = i7 + i10;
        int i12 = this.leftLength;
        if (i11 <= i12) {
            this.left.copyToInternal(bArr, i7, i9, i10);
        } else {
            if (i7 >= i12) {
                this.right.copyToInternal(bArr, i7 - i12, i9, i10);
                return;
            }
            int i13 = i12 - i7;
            this.left.copyToInternal(bArr, i7, i9, i13);
            this.right.copyToInternal(bArr, 0, i9 + i13, i10 - i13);
        }
    }

    @Override // com.google.protobuf.ByteString
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ByteString)) {
            return false;
        }
        ByteString byteString = (ByteString) obj;
        if (this.totalLength != byteString.size()) {
            return false;
        }
        if (this.totalLength == 0) {
            return true;
        }
        int iPeekCachedHashCode = peekCachedHashCode();
        int iPeekCachedHashCode2 = byteString.peekCachedHashCode();
        if (iPeekCachedHashCode == 0 || iPeekCachedHashCode2 == 0 || iPeekCachedHashCode == iPeekCachedHashCode2) {
            return equalsFragments(byteString);
        }
        return false;
    }

    @Override // com.google.protobuf.ByteString
    public int getTreeDepth() {
        return this.treeDepth;
    }

    @Override // com.google.protobuf.ByteString
    public byte internalByteAt(int i7) {
        int i9 = this.leftLength;
        return i7 < i9 ? this.left.internalByteAt(i7) : this.right.internalByteAt(i7 - i9);
    }

    @Override // com.google.protobuf.ByteString
    public boolean isBalanced() {
        return this.totalLength >= minLength(this.treeDepth);
    }

    @Override // com.google.protobuf.ByteString
    public boolean isValidUtf8() {
        int iPartialIsValidUtf8 = this.left.partialIsValidUtf8(0, 0, this.leftLength);
        ByteString byteString = this.right;
        return byteString.partialIsValidUtf8(iPartialIsValidUtf8, 0, byteString.size()) == 0;
    }

    @Override // com.google.protobuf.ByteString
    public CodedInputStream newCodedInput() {
        return CodedInputStream.newInstance((Iterable<ByteBuffer>) asReadOnlyByteBufferList(), true);
    }

    @Override // com.google.protobuf.ByteString
    public InputStream newInput() {
        return new C3124w1(this);
    }

    @Override // com.google.protobuf.ByteString
    public int partialHash(int i7, int i9, int i10) {
        int i11 = i9 + i10;
        int i12 = this.leftLength;
        if (i11 <= i12) {
            return this.left.partialHash(i7, i9, i10);
        }
        if (i9 >= i12) {
            return this.right.partialHash(i7, i9 - i12, i10);
        }
        int i13 = i12 - i9;
        return this.right.partialHash(this.left.partialHash(i7, i9, i13), 0, i10 - i13);
    }

    @Override // com.google.protobuf.ByteString
    public int partialIsValidUtf8(int i7, int i9, int i10) {
        int i11 = i9 + i10;
        int i12 = this.leftLength;
        if (i11 <= i12) {
            return this.left.partialIsValidUtf8(i7, i9, i10);
        }
        if (i9 >= i12) {
            return this.right.partialIsValidUtf8(i7, i9 - i12, i10);
        }
        int i13 = i12 - i9;
        return this.right.partialIsValidUtf8(this.left.partialIsValidUtf8(i7, i9, i13), 0, i10 - i13);
    }

    @Override // com.google.protobuf.ByteString
    public int size() {
        return this.totalLength;
    }

    @Override // com.google.protobuf.ByteString
    public ByteString substring(int i7, int i9) {
        int iCheckRange = ByteString.checkRange(i7, i9, this.totalLength);
        if (iCheckRange == 0) {
            return ByteString.EMPTY;
        }
        if (iCheckRange == this.totalLength) {
            return this;
        }
        int i10 = this.leftLength;
        return i9 <= i10 ? this.left.substring(i7, i9) : i7 >= i10 ? this.right.substring(i7 - i10, i9 - i10) : new C3127x1(this.left.substring(i7), this.right.substring(0, i9 - this.leftLength));
    }

    @Override // com.google.protobuf.ByteString
    public String toStringInternal(Charset charset) {
        return new String(toByteArray(), charset);
    }

    public Object writeReplace() {
        return ByteString.wrap(toByteArray());
    }

    @Override // com.google.protobuf.ByteString
    public void writeTo(OutputStream outputStream) throws IOException {
        this.left.writeTo(outputStream);
        this.right.writeTo(outputStream);
    }

    @Override // com.google.protobuf.ByteString
    public void writeToInternal(OutputStream outputStream, int i7, int i9) throws IOException {
        int i10 = i7 + i9;
        int i11 = this.leftLength;
        if (i10 <= i11) {
            this.left.writeToInternal(outputStream, i7, i9);
        } else {
            if (i7 >= i11) {
                this.right.writeToInternal(outputStream, i7 - i11, i9);
                return;
            }
            int i12 = i11 - i7;
            this.left.writeToInternal(outputStream, i7, i12);
            this.right.writeToInternal(outputStream, 0, i9 - i12);
        }
    }

    @Override // com.google.protobuf.ByteString
    public void writeToReverse(ByteOutput byteOutput) throws IOException {
        this.right.writeToReverse(byteOutput);
        this.left.writeToReverse(byteOutput);
    }

    private C3127x1(ByteString byteString, ByteString byteString2) {
        this.left = byteString;
        this.right = byteString2;
        int size = byteString.size();
        this.leftLength = size;
        this.totalLength = byteString2.size() + size;
        this.treeDepth = Math.max(byteString.getTreeDepth(), byteString2.getTreeDepth()) + 1;
    }

    @Override // com.google.protobuf.ByteString, java.lang.Iterable
    /* JADX INFO: renamed from: iterator */
    public Iterator<Byte> iterator2() {
        return new C3115t1(this);
    }

    @Override // com.google.protobuf.ByteString
    public void writeTo(ByteOutput byteOutput) throws IOException {
        this.left.writeTo(byteOutput);
        this.right.writeTo(byteOutput);
    }
}
