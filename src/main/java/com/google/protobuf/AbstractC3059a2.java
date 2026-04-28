package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.protobuf.a2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3059a2 {
    static final int DEFAULT_RECURSION_LIMIT = 100;
    private static volatile int recursionLimit = 100;

    private final void mergeFrom(Object obj, InterfaceC3112s1 interfaceC3112s1, int i7) throws IOException {
        D d9;
        do {
            d9 = (D) interfaceC3112s1;
            if (d9.getFieldNumber() == Integer.MAX_VALUE) {
                return;
            }
        } while (mergeOneFieldFrom(obj, d9, i7));
    }

    public abstract void addFixed32(Object obj, int i7, int i9);

    public abstract void addFixed64(Object obj, int i7, long j);

    public abstract void addGroup(Object obj, int i7, Object obj2);

    public abstract void addLengthDelimited(Object obj, int i7, ByteString byteString);

    public abstract void addVarint(Object obj, int i7, long j);

    public abstract Object getBuilderFromMessage(Object obj);

    public abstract Object getFromMessage(Object obj);

    public abstract int getSerializedSize(Object obj);

    public abstract int getSerializedSizeAsMessageSet(Object obj);

    public abstract void makeImmutable(Object obj);

    public abstract Object merge(Object obj, Object obj2);

    public final boolean mergeOneFieldFrom(Object obj, InterfaceC3112s1 interfaceC3112s1, int i7) throws IOException {
        D d9 = (D) interfaceC3112s1;
        int tag = d9.getTag();
        int tagFieldNumber = WireFormat.getTagFieldNumber(tag);
        int tagWireType = WireFormat.getTagWireType(tag);
        if (tagWireType == 0) {
            addVarint(obj, tagFieldNumber, d9.readInt64());
            return true;
        }
        if (tagWireType == 1) {
            addFixed64(obj, tagFieldNumber, d9.readFixed64());
            return true;
        }
        if (tagWireType == 2) {
            addLengthDelimited(obj, tagFieldNumber, d9.readBytes());
            return true;
        }
        if (tagWireType != 3) {
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            addFixed32(obj, tagFieldNumber, d9.readFixed32());
            return true;
        }
        Object objNewBuilder = newBuilder();
        int iMakeTag = WireFormat.makeTag(tagFieldNumber, 4);
        int i9 = i7 + 1;
        if (i9 >= recursionLimit) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        mergeFrom(objNewBuilder, d9, i9);
        if (iMakeTag != d9.getTag()) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
        addGroup(obj, tagFieldNumber, toImmutable(objNewBuilder));
        return true;
    }

    public abstract Object newBuilder();

    public abstract void setBuilderToMessage(Object obj, Object obj2);

    public void setRecursionLimit(int i7) {
        recursionLimit = i7;
    }

    public abstract void setToMessage(Object obj, Object obj2);

    public abstract boolean shouldDiscardUnknownFields(InterfaceC3112s1 interfaceC3112s1);

    public abstract Object toImmutable(Object obj);

    public abstract void writeAsMessageSetTo(Object obj, A2 a22) throws IOException;

    public abstract void writeTo(Object obj, A2 a22) throws IOException;
}
