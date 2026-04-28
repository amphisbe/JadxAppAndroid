package com.google.protobuf;

import com.google.protobuf.WireFormat;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: renamed from: com.google.protobuf.c1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3065c1 implements InterfaceC3130y1 {
    private final MessageLite defaultInstance;
    private final Y extensionSchema;
    private final boolean hasExtensions;
    private final AbstractC3059a2 unknownFieldSchema;

    private C3065c1(AbstractC3059a2 abstractC3059a2, Y y10, MessageLite messageLite) {
        this.unknownFieldSchema = abstractC3059a2;
        this.hasExtensions = y10.hasExtensions(messageLite);
        this.extensionSchema = y10;
        this.defaultInstance = messageLite;
    }

    private <UT, UB> int getUnknownFieldsSerializedSize(AbstractC3059a2 abstractC3059a2, Object obj) {
        return abstractC3059a2.getSerializedSizeAsMessageSet(abstractC3059a2.getFromMessage(obj));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <UT, UB, ET extends FieldSet$FieldDescriptorLite<ET>> void mergeFromHelper(AbstractC3059a2 abstractC3059a2, Y y10, Object obj, InterfaceC3112s1 interfaceC3112s1, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        D d9;
        Object builderFromMessage = abstractC3059a2.getBuilderFromMessage(obj);
        C3094m0 mutableExtensions = y10.getMutableExtensions(obj);
        do {
            try {
                d9 = (D) interfaceC3112s1;
                if (d9.getFieldNumber() == Integer.MAX_VALUE) {
                    return;
                }
            } finally {
                abstractC3059a2.setBuilderToMessage(obj, builderFromMessage);
            }
        } while (parseMessageSetItemOrUnknownField(d9, extensionRegistryLite, y10, mutableExtensions, abstractC3059a2, builderFromMessage));
    }

    public static <T> C3065c1 newSchema(AbstractC3059a2 abstractC3059a2, Y y10, MessageLite messageLite) {
        return new C3065c1(abstractC3059a2, y10, messageLite);
    }

    private <UT, UB, ET extends FieldSet$FieldDescriptorLite<ET>> boolean parseMessageSetItemOrUnknownField(InterfaceC3112s1 interfaceC3112s1, ExtensionRegistryLite extensionRegistryLite, Y y10, C3094m0 c3094m0, AbstractC3059a2 abstractC3059a2, UB ub) throws IOException {
        D d9 = (D) interfaceC3112s1;
        int tag = d9.getTag();
        int uInt32 = 0;
        if (tag != WireFormat.MESSAGE_SET_ITEM_TAG) {
            if (WireFormat.getTagWireType(tag) != 2) {
                return d9.skipField();
            }
            Object objFindExtensionByNumber = y10.findExtensionByNumber(extensionRegistryLite, this.defaultInstance, WireFormat.getTagFieldNumber(tag));
            if (objFindExtensionByNumber == null) {
                return abstractC3059a2.mergeOneFieldFrom(ub, d9, 0);
            }
            y10.parseLengthPrefixedMessageSetItem(d9, objFindExtensionByNumber, extensionRegistryLite, c3094m0);
            return true;
        }
        Object objFindExtensionByNumber2 = null;
        ByteString bytes = null;
        while (d9.getFieldNumber() != Integer.MAX_VALUE) {
            int tag2 = d9.getTag();
            if (tag2 == WireFormat.MESSAGE_SET_TYPE_ID_TAG) {
                uInt32 = d9.readUInt32();
                objFindExtensionByNumber2 = y10.findExtensionByNumber(extensionRegistryLite, this.defaultInstance, uInt32);
            } else if (tag2 == WireFormat.MESSAGE_SET_MESSAGE_TAG) {
                if (objFindExtensionByNumber2 != null) {
                    y10.parseLengthPrefixedMessageSetItem(d9, objFindExtensionByNumber2, extensionRegistryLite, c3094m0);
                } else {
                    bytes = d9.readBytes();
                }
            } else if (!d9.skipField()) {
                break;
            }
        }
        if (d9.getTag() != WireFormat.MESSAGE_SET_ITEM_END_TAG) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
        if (bytes != null) {
            if (objFindExtensionByNumber2 != null) {
                y10.parseMessageSetItem(bytes, objFindExtensionByNumber2, extensionRegistryLite, c3094m0);
            } else {
                abstractC3059a2.addLengthDelimited(ub, uInt32, bytes);
            }
        }
        return true;
    }

    private <UT, UB> void writeUnknownFieldsHelper(AbstractC3059a2 abstractC3059a2, Object obj, A2 a22) throws IOException {
        abstractC3059a2.writeAsMessageSetTo(abstractC3059a2.getFromMessage(obj), a22);
    }

    @Override // com.google.protobuf.InterfaceC3130y1
    public boolean equals(Object obj, Object obj2) {
        if (!this.unknownFieldSchema.getFromMessage(obj).equals(this.unknownFieldSchema.getFromMessage(obj2))) {
            return false;
        }
        if (this.hasExtensions) {
            return this.extensionSchema.getExtensions(obj).equals(this.extensionSchema.getExtensions(obj2));
        }
        return true;
    }

    @Override // com.google.protobuf.InterfaceC3130y1
    public int getSerializedSize(Object obj) {
        int unknownFieldsSerializedSize = getUnknownFieldsSerializedSize(this.unknownFieldSchema, obj);
        return this.hasExtensions ? unknownFieldsSerializedSize + this.extensionSchema.getExtensions(obj).getMessageSetSerializedSize() : unknownFieldsSerializedSize;
    }

    @Override // com.google.protobuf.InterfaceC3130y1
    public int hashCode(Object obj) {
        int iHashCode = this.unknownFieldSchema.getFromMessage(obj).hashCode();
        return this.hasExtensions ? (iHashCode * 53) + this.extensionSchema.getExtensions(obj).hashCode() : iHashCode;
    }

    @Override // com.google.protobuf.InterfaceC3130y1
    public final boolean isInitialized(Object obj) {
        return this.extensionSchema.getExtensions(obj).isInitialized();
    }

    @Override // com.google.protobuf.InterfaceC3130y1
    public void makeImmutable(Object obj) {
        this.unknownFieldSchema.makeImmutable(obj);
        this.extensionSchema.makeImmutable(obj);
    }

    @Override // com.google.protobuf.InterfaceC3130y1
    public void mergeFrom(Object obj, Object obj2) {
        A1.mergeUnknownFields(this.unknownFieldSchema, obj, obj2);
        if (this.hasExtensions) {
            A1.mergeExtensions(this.extensionSchema, obj, obj2);
        }
    }

    @Override // com.google.protobuf.InterfaceC3130y1
    public Object newInstance() {
        MessageLite messageLite = this.defaultInstance;
        return messageLite instanceof GeneratedMessageLite ? ((GeneratedMessageLite) messageLite).newMutableInstance() : messageLite.newBuilderForType().buildPartial();
    }

    @Override // com.google.protobuf.InterfaceC3130y1
    public void writeTo(Object obj, A2 a22) throws IOException {
        for (Map.Entry<FieldSet$FieldDescriptorLite<Object>, Object> entry : this.extensionSchema.getExtensions(obj)) {
            FieldSet$FieldDescriptorLite<Object> key = entry.getKey();
            if (key.getLiteJavaType() != WireFormat.JavaType.MESSAGE || key.isRepeated() || key.isPacked()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof E0) {
                ((N) a22).writeMessageSetItem(key.getNumber(), ((E0) entry).getField().toByteString());
            } else {
                ((N) a22).writeMessageSetItem(key.getNumber(), entry.getValue());
            }
        }
        writeUnknownFieldsHelper(this.unknownFieldSchema, obj, a22);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00cb A[EDGE_INSN: B:58:0x00cb->B:34:0x00cb BREAK  A[LOOP:1: B:18:0x006d->B:61:0x006d], SYNTHETIC] */
    @Override // com.google.protobuf.InterfaceC3130y1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mergeFrom(java.lang.Object r11, byte[] r12, int r13, int r14, com.google.protobuf.C3075g r15) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C3065c1.mergeFrom(java.lang.Object, byte[], int, int, com.google.protobuf.g):void");
    }

    @Override // com.google.protobuf.InterfaceC3130y1
    public void mergeFrom(Object obj, InterfaceC3112s1 interfaceC3112s1, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        mergeFromHelper(this.unknownFieldSchema, this.extensionSchema, obj, interfaceC3112s1, extensionRegistryLite);
    }
}
