package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class b2 extends AbstractC3059a2 {
    @Override // com.google.protobuf.AbstractC3059a2
    public void makeImmutable(Object obj) {
        getFromMessage(obj).makeImmutable();
    }

    @Override // com.google.protobuf.AbstractC3059a2
    public boolean shouldDiscardUnknownFields(InterfaceC3112s1 interfaceC3112s1) {
        return false;
    }

    @Override // com.google.protobuf.AbstractC3059a2
    public void addFixed32(UnknownFieldSetLite unknownFieldSetLite, int i7, int i9) {
        unknownFieldSetLite.storeField(WireFormat.makeTag(i7, 5), Integer.valueOf(i9));
    }

    @Override // com.google.protobuf.AbstractC3059a2
    public void addFixed64(UnknownFieldSetLite unknownFieldSetLite, int i7, long j) {
        unknownFieldSetLite.storeField(WireFormat.makeTag(i7, 1), Long.valueOf(j));
    }

    @Override // com.google.protobuf.AbstractC3059a2
    public void addGroup(UnknownFieldSetLite unknownFieldSetLite, int i7, UnknownFieldSetLite unknownFieldSetLite2) {
        unknownFieldSetLite.storeField(WireFormat.makeTag(i7, 3), unknownFieldSetLite2);
    }

    @Override // com.google.protobuf.AbstractC3059a2
    public void addLengthDelimited(UnknownFieldSetLite unknownFieldSetLite, int i7, ByteString byteString) {
        unknownFieldSetLite.storeField(WireFormat.makeTag(i7, 2), byteString);
    }

    @Override // com.google.protobuf.AbstractC3059a2
    public void addVarint(UnknownFieldSetLite unknownFieldSetLite, int i7, long j) {
        unknownFieldSetLite.storeField(WireFormat.makeTag(i7, 0), Long.valueOf(j));
    }

    @Override // com.google.protobuf.AbstractC3059a2
    public UnknownFieldSetLite getBuilderFromMessage(Object obj) {
        UnknownFieldSetLite fromMessage = getFromMessage(obj);
        if (fromMessage != UnknownFieldSetLite.getDefaultInstance()) {
            return fromMessage;
        }
        UnknownFieldSetLite unknownFieldSetLiteNewInstance = UnknownFieldSetLite.newInstance();
        setToMessage(obj, unknownFieldSetLiteNewInstance);
        return unknownFieldSetLiteNewInstance;
    }

    @Override // com.google.protobuf.AbstractC3059a2
    public UnknownFieldSetLite getFromMessage(Object obj) {
        return ((GeneratedMessageLite) obj).unknownFields;
    }

    @Override // com.google.protobuf.AbstractC3059a2
    public int getSerializedSize(UnknownFieldSetLite unknownFieldSetLite) {
        return unknownFieldSetLite.getSerializedSize();
    }

    @Override // com.google.protobuf.AbstractC3059a2
    public int getSerializedSizeAsMessageSet(UnknownFieldSetLite unknownFieldSetLite) {
        return unknownFieldSetLite.getSerializedSizeAsMessageSet();
    }

    @Override // com.google.protobuf.AbstractC3059a2
    public UnknownFieldSetLite merge(UnknownFieldSetLite unknownFieldSetLite, UnknownFieldSetLite unknownFieldSetLite2) {
        return UnknownFieldSetLite.getDefaultInstance().equals(unknownFieldSetLite2) ? unknownFieldSetLite : UnknownFieldSetLite.getDefaultInstance().equals(unknownFieldSetLite) ? UnknownFieldSetLite.mutableCopyOf(unknownFieldSetLite, unknownFieldSetLite2) : unknownFieldSetLite.mergeFrom(unknownFieldSetLite2);
    }

    @Override // com.google.protobuf.AbstractC3059a2
    public UnknownFieldSetLite newBuilder() {
        return UnknownFieldSetLite.newInstance();
    }

    @Override // com.google.protobuf.AbstractC3059a2
    public void setBuilderToMessage(Object obj, UnknownFieldSetLite unknownFieldSetLite) {
        setToMessage(obj, unknownFieldSetLite);
    }

    @Override // com.google.protobuf.AbstractC3059a2
    public void setToMessage(Object obj, UnknownFieldSetLite unknownFieldSetLite) {
        ((GeneratedMessageLite) obj).unknownFields = unknownFieldSetLite;
    }

    @Override // com.google.protobuf.AbstractC3059a2
    public UnknownFieldSetLite toImmutable(UnknownFieldSetLite unknownFieldSetLite) {
        unknownFieldSetLite.makeImmutable();
        return unknownFieldSetLite;
    }

    @Override // com.google.protobuf.AbstractC3059a2
    public void writeAsMessageSetTo(UnknownFieldSetLite unknownFieldSetLite, A2 a22) throws IOException {
        unknownFieldSetLite.writeAsMessageSetTo(a22);
    }

    @Override // com.google.protobuf.AbstractC3059a2
    public void writeTo(UnknownFieldSetLite unknownFieldSetLite, A2 a22) throws IOException {
        unknownFieldSetLite.writeTo(a22);
    }
}
