package com.google.protobuf;

/* JADX INFO: loaded from: classes3.dex */
public final class r {
    private final byte[] buffer;
    private final CodedOutputStream output;

    public /* synthetic */ r(int i7, C3090l c3090l) {
        this(i7);
    }

    public ByteString build() {
        this.output.checkNoSpaceLeft();
        return new C3113t(this.buffer);
    }

    public CodedOutputStream getCodedOutput() {
        return this.output;
    }

    private r(int i7) {
        byte[] bArr = new byte[i7];
        this.buffer = bArr;
        this.output = CodedOutputStream.newInstance(bArr);
    }
}
