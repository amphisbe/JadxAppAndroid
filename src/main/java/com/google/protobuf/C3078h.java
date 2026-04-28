package com.google.protobuf;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.WireFormat;
import java.io.IOException;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: renamed from: com.google.protobuf.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3078h {
    static final int DEFAULT_RECURSION_LIMIT = 100;
    private static volatile int recursionLimit = 100;

    private C3078h() {
    }

    private static void checkRecursionLimit(int i7) throws InvalidProtocolBufferException {
        if (i7 >= recursionLimit) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
    }

    public static int decodeBoolList(int i7, byte[] bArr, int i9, int i10, Internal.ProtobufList<?> protobufList, C3075g c3075g) {
        C3084j c3084j = (C3084j) protobufList;
        int iDecodeVarint64 = decodeVarint64(bArr, i9, c3075g);
        c3084j.addBoolean(c3075g.long1 != 0);
        while (iDecodeVarint64 < i10) {
            int iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint64, c3075g);
            if (i7 != c3075g.int1) {
                break;
            }
            iDecodeVarint64 = decodeVarint64(bArr, iDecodeVarint32, c3075g);
            c3084j.addBoolean(c3075g.long1 != 0);
        }
        return iDecodeVarint64;
    }

    public static int decodeBytes(byte[] bArr, int i7, C3075g c3075g) throws InvalidProtocolBufferException {
        int iDecodeVarint32 = decodeVarint32(bArr, i7, c3075g);
        int i9 = c3075g.int1;
        if (i9 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i9 > bArr.length - iDecodeVarint32) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        if (i9 == 0) {
            c3075g.object1 = ByteString.EMPTY;
            return iDecodeVarint32;
        }
        c3075g.object1 = ByteString.copyFrom(bArr, iDecodeVarint32, i9);
        return iDecodeVarint32 + i9;
    }

    public static int decodeBytesList(int i7, byte[] bArr, int i9, int i10, Internal.ProtobufList<?> protobufList, C3075g c3075g) throws InvalidProtocolBufferException {
        int iDecodeVarint32 = decodeVarint32(bArr, i9, c3075g);
        int i11 = c3075g.int1;
        if (i11 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i11 > bArr.length - iDecodeVarint32) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        if (i11 == 0) {
            protobufList.add(ByteString.EMPTY);
        } else {
            protobufList.add(ByteString.copyFrom(bArr, iDecodeVarint32, i11));
            iDecodeVarint32 += i11;
        }
        while (iDecodeVarint32 < i10) {
            int iDecodeVarint322 = decodeVarint32(bArr, iDecodeVarint32, c3075g);
            if (i7 != c3075g.int1) {
                break;
            }
            iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint322, c3075g);
            int i12 = c3075g.int1;
            if (i12 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (i12 > bArr.length - iDecodeVarint32) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (i12 == 0) {
                protobufList.add(ByteString.EMPTY);
            } else {
                protobufList.add(ByteString.copyFrom(bArr, iDecodeVarint32, i12));
                iDecodeVarint32 += i12;
            }
        }
        return iDecodeVarint32;
    }

    public static double decodeDouble(byte[] bArr, int i7) {
        return Double.longBitsToDouble(decodeFixed64(bArr, i7));
    }

    public static int decodeDoubleList(int i7, byte[] bArr, int i9, int i10, Internal.ProtobufList<?> protobufList, C3075g c3075g) {
        O o9 = (O) protobufList;
        o9.addDouble(decodeDouble(bArr, i9));
        int i11 = i9 + 8;
        while (i11 < i10) {
            int iDecodeVarint32 = decodeVarint32(bArr, i11, c3075g);
            if (i7 != c3075g.int1) {
                break;
            }
            o9.addDouble(decodeDouble(bArr, iDecodeVarint32));
            i11 = iDecodeVarint32 + 8;
        }
        return i11;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int decodeExtension(int i7, byte[] bArr, int i9, int i10, GeneratedMessageLite.ExtendableMessage<?, ?> extendableMessage, GeneratedMessageLite.GeneratedExtension<?, ?> generatedExtension, AbstractC3059a2 abstractC3059a2, C3075g c3075g) throws IOException {
        C3094m0 c3094m0 = extendableMessage.extensions;
        int i11 = i7 >>> 3;
        if (generatedExtension.descriptor.isRepeated() && generatedExtension.descriptor.isPacked()) {
            switch (AbstractC3072f.$SwitchMap$com$google$protobuf$WireFormat$FieldType[generatedExtension.getLiteType().ordinal()]) {
                case 1:
                    O o9 = new O();
                    int iDecodePackedDoubleList = decodePackedDoubleList(bArr, i9, o9, c3075g);
                    c3094m0.setField(generatedExtension.descriptor, o9);
                    return iDecodePackedDoubleList;
                case 2:
                    C3103p0 c3103p0 = new C3103p0();
                    int iDecodePackedFloatList = decodePackedFloatList(bArr, i9, c3103p0, c3075g);
                    c3094m0.setField(generatedExtension.descriptor, c3103p0);
                    return iDecodePackedFloatList;
                case 3:
                case 4:
                    N0 n02 = new N0();
                    int iDecodePackedVarint64List = decodePackedVarint64List(bArr, i9, n02, c3075g);
                    c3094m0.setField(generatedExtension.descriptor, n02);
                    return iDecodePackedVarint64List;
                case 5:
                case 6:
                    C3123w0 c3123w0 = new C3123w0();
                    int iDecodePackedVarint32List = decodePackedVarint32List(bArr, i9, c3123w0, c3075g);
                    c3094m0.setField(generatedExtension.descriptor, c3123w0);
                    return iDecodePackedVarint32List;
                case 7:
                case 8:
                    N0 n03 = new N0();
                    int iDecodePackedFixed64List = decodePackedFixed64List(bArr, i9, n03, c3075g);
                    c3094m0.setField(generatedExtension.descriptor, n03);
                    return iDecodePackedFixed64List;
                case 9:
                case 10:
                    C3123w0 c3123w02 = new C3123w0();
                    int iDecodePackedFixed32List = decodePackedFixed32List(bArr, i9, c3123w02, c3075g);
                    c3094m0.setField(generatedExtension.descriptor, c3123w02);
                    return iDecodePackedFixed32List;
                case 11:
                    C3084j c3084j = new C3084j();
                    int iDecodePackedBoolList = decodePackedBoolList(bArr, i9, c3084j, c3075g);
                    c3094m0.setField(generatedExtension.descriptor, c3084j);
                    return iDecodePackedBoolList;
                case 12:
                    C3123w0 c3123w03 = new C3123w0();
                    int iDecodePackedSInt32List = decodePackedSInt32List(bArr, i9, c3123w03, c3075g);
                    c3094m0.setField(generatedExtension.descriptor, c3123w03);
                    return iDecodePackedSInt32List;
                case 13:
                    N0 n04 = new N0();
                    int iDecodePackedSInt64List = decodePackedSInt64List(bArr, i9, n04, c3075g);
                    c3094m0.setField(generatedExtension.descriptor, n04);
                    return iDecodePackedSInt64List;
                case 14:
                    C3123w0 c3123w04 = new C3123w0();
                    int iDecodePackedVarint32List2 = decodePackedVarint32List(bArr, i9, c3123w04, c3075g);
                    A1.filterUnknownEnumList(extendableMessage, i11, c3123w04, generatedExtension.descriptor.getEnumType(), (Object) null, abstractC3059a2);
                    c3094m0.setField(generatedExtension.descriptor, c3123w04);
                    return iDecodePackedVarint32List2;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + generatedExtension.descriptor.getLiteType());
            }
        }
        Object objValueOf = null;
        if (generatedExtension.getLiteType() == WireFormat.FieldType.ENUM) {
            i9 = decodeVarint32(bArr, i9, c3075g);
            if (generatedExtension.descriptor.getEnumType().findValueByNumber(c3075g.int1) == null) {
                A1.storeUnknownEnum(extendableMessage, i11, c3075g.int1, null, abstractC3059a2);
                return i9;
            }
            objValueOf = Integer.valueOf(c3075g.int1);
        } else {
            switch (AbstractC3072f.$SwitchMap$com$google$protobuf$WireFormat$FieldType[generatedExtension.getLiteType().ordinal()]) {
                case 1:
                    objValueOf = Double.valueOf(decodeDouble(bArr, i9));
                    i9 += 8;
                    break;
                case 2:
                    objValueOf = Float.valueOf(decodeFloat(bArr, i9));
                    i9 += 4;
                    break;
                case 3:
                case 4:
                    i9 = decodeVarint64(bArr, i9, c3075g);
                    objValueOf = Long.valueOf(c3075g.long1);
                    break;
                case 5:
                case 6:
                    i9 = decodeVarint32(bArr, i9, c3075g);
                    objValueOf = Integer.valueOf(c3075g.int1);
                    break;
                case 7:
                case 8:
                    objValueOf = Long.valueOf(decodeFixed64(bArr, i9));
                    i9 += 8;
                    break;
                case 9:
                case 10:
                    objValueOf = Integer.valueOf(decodeFixed32(bArr, i9));
                    i9 += 4;
                    break;
                case 11:
                    i9 = decodeVarint64(bArr, i9, c3075g);
                    objValueOf = Boolean.valueOf(c3075g.long1 != 0);
                    break;
                case 12:
                    i9 = decodeVarint32(bArr, i9, c3075g);
                    objValueOf = Integer.valueOf(CodedInputStream.decodeZigZag32(c3075g.int1));
                    break;
                case 13:
                    i9 = decodeVarint64(bArr, i9, c3075g);
                    objValueOf = Long.valueOf(CodedInputStream.decodeZigZag64(c3075g.long1));
                    break;
                case 14:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 15:
                    i9 = decodeBytes(bArr, i9, c3075g);
                    objValueOf = c3075g.object1;
                    break;
                case 16:
                    i9 = decodeString(bArr, i9, c3075g);
                    objValueOf = c3075g.object1;
                    break;
                case 17:
                    int i12 = (i11 << 3) | 4;
                    InterfaceC3130y1 interfaceC3130y1SchemaFor = C3104p1.getInstance().schemaFor((Class) generatedExtension.getMessageDefaultInstance().getClass());
                    if (generatedExtension.isRepeated()) {
                        int iDecodeGroupField = decodeGroupField(interfaceC3130y1SchemaFor, bArr, i9, i10, i12, c3075g);
                        c3094m0.addRepeatedField(generatedExtension.descriptor, c3075g.object1);
                        return iDecodeGroupField;
                    }
                    Object field = c3094m0.getField(generatedExtension.descriptor);
                    if (field == null) {
                        field = interfaceC3130y1SchemaFor.newInstance();
                        c3094m0.setField(generatedExtension.descriptor, field);
                    }
                    return mergeGroupField(field, interfaceC3130y1SchemaFor, bArr, i9, i10, i12, c3075g);
                case 18:
                    InterfaceC3130y1 interfaceC3130y1SchemaFor2 = C3104p1.getInstance().schemaFor((Class) generatedExtension.getMessageDefaultInstance().getClass());
                    if (generatedExtension.isRepeated()) {
                        int iDecodeMessageField = decodeMessageField(interfaceC3130y1SchemaFor2, bArr, i9, i10, c3075g);
                        c3094m0.addRepeatedField(generatedExtension.descriptor, c3075g.object1);
                        return iDecodeMessageField;
                    }
                    Object field2 = c3094m0.getField(generatedExtension.descriptor);
                    if (field2 == null) {
                        field2 = interfaceC3130y1SchemaFor2.newInstance();
                        c3094m0.setField(generatedExtension.descriptor, field2);
                    }
                    return mergeMessageField(field2, interfaceC3130y1SchemaFor2, bArr, i9, i10, c3075g);
            }
        }
        if (generatedExtension.isRepeated()) {
            c3094m0.addRepeatedField(generatedExtension.descriptor, objValueOf);
        } else {
            c3094m0.setField(generatedExtension.descriptor, objValueOf);
        }
        return i9;
    }

    public static int decodeExtensionOrUnknownField(int i7, byte[] bArr, int i9, int i10, Object obj, MessageLite messageLite, AbstractC3059a2 abstractC3059a2, C3075g c3075g) throws IOException {
        GeneratedMessageLite.GeneratedExtension generatedExtensionFindLiteExtensionByNumber = c3075g.extensionRegistry.findLiteExtensionByNumber(messageLite, i7 >>> 3);
        if (generatedExtensionFindLiteExtensionByNumber == null) {
            return decodeUnknownField(i7, bArr, i9, i10, C3062b1.getMutableUnknownFields(obj), c3075g);
        }
        GeneratedMessageLite.ExtendableMessage extendableMessage = (GeneratedMessageLite.ExtendableMessage) obj;
        extendableMessage.ensureExtensionsAreMutable();
        return decodeExtension(i7, bArr, i9, i10, extendableMessage, generatedExtensionFindLiteExtensionByNumber, abstractC3059a2, c3075g);
    }

    public static int decodeFixed32(byte[] bArr, int i7) {
        return ((bArr[i7 + 3] & 255) << 24) | (bArr[i7] & 255) | ((bArr[i7 + 1] & 255) << 8) | ((bArr[i7 + 2] & 255) << 16);
    }

    public static int decodeFixed32List(int i7, byte[] bArr, int i9, int i10, Internal.ProtobufList<?> protobufList, C3075g c3075g) {
        C3123w0 c3123w0 = (C3123w0) protobufList;
        c3123w0.addInt(decodeFixed32(bArr, i9));
        int i11 = i9 + 4;
        while (i11 < i10) {
            int iDecodeVarint32 = decodeVarint32(bArr, i11, c3075g);
            if (i7 != c3075g.int1) {
                break;
            }
            c3123w0.addInt(decodeFixed32(bArr, iDecodeVarint32));
            i11 = iDecodeVarint32 + 4;
        }
        return i11;
    }

    public static long decodeFixed64(byte[] bArr, int i7) {
        return ((((long) bArr[i7 + 7]) & 255) << 56) | (((long) bArr[i7]) & 255) | ((((long) bArr[i7 + 1]) & 255) << 8) | ((((long) bArr[i7 + 2]) & 255) << 16) | ((((long) bArr[i7 + 3]) & 255) << 24) | ((((long) bArr[i7 + 4]) & 255) << 32) | ((((long) bArr[i7 + 5]) & 255) << 40) | ((((long) bArr[i7 + 6]) & 255) << 48);
    }

    public static int decodeFixed64List(int i7, byte[] bArr, int i9, int i10, Internal.ProtobufList<?> protobufList, C3075g c3075g) {
        N0 n02 = (N0) protobufList;
        n02.addLong(decodeFixed64(bArr, i9));
        int i11 = i9 + 8;
        while (i11 < i10) {
            int iDecodeVarint32 = decodeVarint32(bArr, i11, c3075g);
            if (i7 != c3075g.int1) {
                break;
            }
            n02.addLong(decodeFixed64(bArr, iDecodeVarint32));
            i11 = iDecodeVarint32 + 8;
        }
        return i11;
    }

    public static float decodeFloat(byte[] bArr, int i7) {
        return Float.intBitsToFloat(decodeFixed32(bArr, i7));
    }

    public static int decodeFloatList(int i7, byte[] bArr, int i9, int i10, Internal.ProtobufList<?> protobufList, C3075g c3075g) {
        C3103p0 c3103p0 = (C3103p0) protobufList;
        c3103p0.addFloat(decodeFloat(bArr, i9));
        int i11 = i9 + 4;
        while (i11 < i10) {
            int iDecodeVarint32 = decodeVarint32(bArr, i11, c3075g);
            if (i7 != c3075g.int1) {
                break;
            }
            c3103p0.addFloat(decodeFloat(bArr, iDecodeVarint32));
            i11 = iDecodeVarint32 + 4;
        }
        return i11;
    }

    public static int decodeGroupField(InterfaceC3130y1 interfaceC3130y1, byte[] bArr, int i7, int i9, int i10, C3075g c3075g) throws IOException {
        Object objNewInstance = interfaceC3130y1.newInstance();
        int iMergeGroupField = mergeGroupField(objNewInstance, interfaceC3130y1, bArr, i7, i9, i10, c3075g);
        interfaceC3130y1.makeImmutable(objNewInstance);
        c3075g.object1 = objNewInstance;
        return iMergeGroupField;
    }

    public static int decodeGroupList(InterfaceC3130y1 interfaceC3130y1, int i7, byte[] bArr, int i9, int i10, Internal.ProtobufList<?> protobufList, C3075g c3075g) throws IOException {
        int i11 = (i7 & (-8)) | 4;
        int iDecodeGroupField = decodeGroupField(interfaceC3130y1, bArr, i9, i10, i11, c3075g);
        protobufList.add(c3075g.object1);
        while (iDecodeGroupField < i10) {
            int iDecodeVarint32 = decodeVarint32(bArr, iDecodeGroupField, c3075g);
            if (i7 != c3075g.int1) {
                break;
            }
            iDecodeGroupField = decodeGroupField(interfaceC3130y1, bArr, iDecodeVarint32, i10, i11, c3075g);
            protobufList.add(c3075g.object1);
        }
        return iDecodeGroupField;
    }

    public static int decodeMessageField(InterfaceC3130y1 interfaceC3130y1, byte[] bArr, int i7, int i9, C3075g c3075g) throws IOException {
        Object objNewInstance = interfaceC3130y1.newInstance();
        int iMergeMessageField = mergeMessageField(objNewInstance, interfaceC3130y1, bArr, i7, i9, c3075g);
        interfaceC3130y1.makeImmutable(objNewInstance);
        c3075g.object1 = objNewInstance;
        return iMergeMessageField;
    }

    public static int decodeMessageList(InterfaceC3130y1 interfaceC3130y1, int i7, byte[] bArr, int i9, int i10, Internal.ProtobufList<?> protobufList, C3075g c3075g) throws IOException {
        int iDecodeMessageField = decodeMessageField(interfaceC3130y1, bArr, i9, i10, c3075g);
        protobufList.add(c3075g.object1);
        while (iDecodeMessageField < i10) {
            int iDecodeVarint32 = decodeVarint32(bArr, iDecodeMessageField, c3075g);
            if (i7 != c3075g.int1) {
                break;
            }
            iDecodeMessageField = decodeMessageField(interfaceC3130y1, bArr, iDecodeVarint32, i10, c3075g);
            protobufList.add(c3075g.object1);
        }
        return iDecodeMessageField;
    }

    public static int decodePackedBoolList(byte[] bArr, int i7, Internal.ProtobufList<?> protobufList, C3075g c3075g) throws IOException {
        C3084j c3084j = (C3084j) protobufList;
        int iDecodeVarint32 = decodeVarint32(bArr, i7, c3075g);
        int i9 = c3075g.int1 + iDecodeVarint32;
        while (iDecodeVarint32 < i9) {
            iDecodeVarint32 = decodeVarint64(bArr, iDecodeVarint32, c3075g);
            c3084j.addBoolean(c3075g.long1 != 0);
        }
        if (iDecodeVarint32 == i9) {
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedDoubleList(byte[] bArr, int i7, Internal.ProtobufList<?> protobufList, C3075g c3075g) throws IOException {
        O o9 = (O) protobufList;
        int iDecodeVarint32 = decodeVarint32(bArr, i7, c3075g);
        int i9 = c3075g.int1 + iDecodeVarint32;
        while (iDecodeVarint32 < i9) {
            o9.addDouble(decodeDouble(bArr, iDecodeVarint32));
            iDecodeVarint32 += 8;
        }
        if (iDecodeVarint32 == i9) {
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedFixed32List(byte[] bArr, int i7, Internal.ProtobufList<?> protobufList, C3075g c3075g) throws IOException {
        C3123w0 c3123w0 = (C3123w0) protobufList;
        int iDecodeVarint32 = decodeVarint32(bArr, i7, c3075g);
        int i9 = c3075g.int1 + iDecodeVarint32;
        while (iDecodeVarint32 < i9) {
            c3123w0.addInt(decodeFixed32(bArr, iDecodeVarint32));
            iDecodeVarint32 += 4;
        }
        if (iDecodeVarint32 == i9) {
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedFixed64List(byte[] bArr, int i7, Internal.ProtobufList<?> protobufList, C3075g c3075g) throws IOException {
        N0 n02 = (N0) protobufList;
        int iDecodeVarint32 = decodeVarint32(bArr, i7, c3075g);
        int i9 = c3075g.int1 + iDecodeVarint32;
        while (iDecodeVarint32 < i9) {
            n02.addLong(decodeFixed64(bArr, iDecodeVarint32));
            iDecodeVarint32 += 8;
        }
        if (iDecodeVarint32 == i9) {
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedFloatList(byte[] bArr, int i7, Internal.ProtobufList<?> protobufList, C3075g c3075g) throws IOException {
        C3103p0 c3103p0 = (C3103p0) protobufList;
        int iDecodeVarint32 = decodeVarint32(bArr, i7, c3075g);
        int i9 = c3075g.int1 + iDecodeVarint32;
        while (iDecodeVarint32 < i9) {
            c3103p0.addFloat(decodeFloat(bArr, iDecodeVarint32));
            iDecodeVarint32 += 4;
        }
        if (iDecodeVarint32 == i9) {
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedSInt32List(byte[] bArr, int i7, Internal.ProtobufList<?> protobufList, C3075g c3075g) throws IOException {
        C3123w0 c3123w0 = (C3123w0) protobufList;
        int iDecodeVarint32 = decodeVarint32(bArr, i7, c3075g);
        int i9 = c3075g.int1 + iDecodeVarint32;
        while (iDecodeVarint32 < i9) {
            iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint32, c3075g);
            c3123w0.addInt(CodedInputStream.decodeZigZag32(c3075g.int1));
        }
        if (iDecodeVarint32 == i9) {
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedSInt64List(byte[] bArr, int i7, Internal.ProtobufList<?> protobufList, C3075g c3075g) throws IOException {
        N0 n02 = (N0) protobufList;
        int iDecodeVarint32 = decodeVarint32(bArr, i7, c3075g);
        int i9 = c3075g.int1 + iDecodeVarint32;
        while (iDecodeVarint32 < i9) {
            iDecodeVarint32 = decodeVarint64(bArr, iDecodeVarint32, c3075g);
            n02.addLong(CodedInputStream.decodeZigZag64(c3075g.long1));
        }
        if (iDecodeVarint32 == i9) {
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedVarint32List(byte[] bArr, int i7, Internal.ProtobufList<?> protobufList, C3075g c3075g) throws IOException {
        C3123w0 c3123w0 = (C3123w0) protobufList;
        int iDecodeVarint32 = decodeVarint32(bArr, i7, c3075g);
        int i9 = c3075g.int1 + iDecodeVarint32;
        while (iDecodeVarint32 < i9) {
            iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint32, c3075g);
            c3123w0.addInt(c3075g.int1);
        }
        if (iDecodeVarint32 == i9) {
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedVarint64List(byte[] bArr, int i7, Internal.ProtobufList<?> protobufList, C3075g c3075g) throws IOException {
        N0 n02 = (N0) protobufList;
        int iDecodeVarint32 = decodeVarint32(bArr, i7, c3075g);
        int i9 = c3075g.int1 + iDecodeVarint32;
        while (iDecodeVarint32 < i9) {
            iDecodeVarint32 = decodeVarint64(bArr, iDecodeVarint32, c3075g);
            n02.addLong(c3075g.long1);
        }
        if (iDecodeVarint32 == i9) {
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodeSInt32List(int i7, byte[] bArr, int i9, int i10, Internal.ProtobufList<?> protobufList, C3075g c3075g) {
        C3123w0 c3123w0 = (C3123w0) protobufList;
        int iDecodeVarint32 = decodeVarint32(bArr, i9, c3075g);
        c3123w0.addInt(CodedInputStream.decodeZigZag32(c3075g.int1));
        while (iDecodeVarint32 < i10) {
            int iDecodeVarint322 = decodeVarint32(bArr, iDecodeVarint32, c3075g);
            if (i7 != c3075g.int1) {
                break;
            }
            iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint322, c3075g);
            c3123w0.addInt(CodedInputStream.decodeZigZag32(c3075g.int1));
        }
        return iDecodeVarint32;
    }

    public static int decodeSInt64List(int i7, byte[] bArr, int i9, int i10, Internal.ProtobufList<?> protobufList, C3075g c3075g) {
        N0 n02 = (N0) protobufList;
        int iDecodeVarint64 = decodeVarint64(bArr, i9, c3075g);
        n02.addLong(CodedInputStream.decodeZigZag64(c3075g.long1));
        while (iDecodeVarint64 < i10) {
            int iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint64, c3075g);
            if (i7 != c3075g.int1) {
                break;
            }
            iDecodeVarint64 = decodeVarint64(bArr, iDecodeVarint32, c3075g);
            n02.addLong(CodedInputStream.decodeZigZag64(c3075g.long1));
        }
        return iDecodeVarint64;
    }

    public static int decodeString(byte[] bArr, int i7, C3075g c3075g) throws InvalidProtocolBufferException {
        int iDecodeVarint32 = decodeVarint32(bArr, i7, c3075g);
        int i9 = c3075g.int1;
        if (i9 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i9 == 0) {
            c3075g.object1 = "";
            return iDecodeVarint32;
        }
        c3075g.object1 = new String(bArr, iDecodeVarint32, i9, Internal.UTF_8);
        return iDecodeVarint32 + i9;
    }

    public static int decodeStringList(int i7, byte[] bArr, int i9, int i10, Internal.ProtobufList<?> protobufList, C3075g c3075g) throws InvalidProtocolBufferException {
        int iDecodeVarint32 = decodeVarint32(bArr, i9, c3075g);
        int i11 = c3075g.int1;
        if (i11 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i11 == 0) {
            protobufList.add("");
        } else {
            protobufList.add(new String(bArr, iDecodeVarint32, i11, Internal.UTF_8));
            iDecodeVarint32 += i11;
        }
        while (iDecodeVarint32 < i10) {
            int iDecodeVarint322 = decodeVarint32(bArr, iDecodeVarint32, c3075g);
            if (i7 != c3075g.int1) {
                break;
            }
            iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint322, c3075g);
            int i12 = c3075g.int1;
            if (i12 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (i12 == 0) {
                protobufList.add("");
            } else {
                protobufList.add(new String(bArr, iDecodeVarint32, i12, Internal.UTF_8));
                iDecodeVarint32 += i12;
            }
        }
        return iDecodeVarint32;
    }

    public static int decodeStringListRequireUtf8(int i7, byte[] bArr, int i9, int i10, Internal.ProtobufList<?> protobufList, C3075g c3075g) throws InvalidProtocolBufferException {
        int iDecodeVarint32 = decodeVarint32(bArr, i9, c3075g);
        int i11 = c3075g.int1;
        if (i11 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i11 == 0) {
            protobufList.add("");
        } else {
            int i12 = iDecodeVarint32 + i11;
            if (!p2.isValidUtf8(bArr, iDecodeVarint32, i12)) {
                throw InvalidProtocolBufferException.invalidUtf8();
            }
            protobufList.add(new String(bArr, iDecodeVarint32, i11, Internal.UTF_8));
            iDecodeVarint32 = i12;
        }
        while (iDecodeVarint32 < i10) {
            int iDecodeVarint322 = decodeVarint32(bArr, iDecodeVarint32, c3075g);
            if (i7 != c3075g.int1) {
                break;
            }
            iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint322, c3075g);
            int i13 = c3075g.int1;
            if (i13 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (i13 == 0) {
                protobufList.add("");
            } else {
                int i14 = iDecodeVarint32 + i13;
                if (!p2.isValidUtf8(bArr, iDecodeVarint32, i14)) {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
                protobufList.add(new String(bArr, iDecodeVarint32, i13, Internal.UTF_8));
                iDecodeVarint32 = i14;
            }
        }
        return iDecodeVarint32;
    }

    public static int decodeStringRequireUtf8(byte[] bArr, int i7, C3075g c3075g) throws InvalidProtocolBufferException {
        int iDecodeVarint32 = decodeVarint32(bArr, i7, c3075g);
        int i9 = c3075g.int1;
        if (i9 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i9 == 0) {
            c3075g.object1 = "";
            return iDecodeVarint32;
        }
        c3075g.object1 = p2.decodeUtf8(bArr, iDecodeVarint32, i9);
        return iDecodeVarint32 + i9;
    }

    public static int decodeUnknownField(int i7, byte[] bArr, int i9, int i10, UnknownFieldSetLite unknownFieldSetLite, C3075g c3075g) throws InvalidProtocolBufferException {
        if (WireFormat.getTagFieldNumber(i7) == 0) {
            throw InvalidProtocolBufferException.invalidTag();
        }
        int tagWireType = WireFormat.getTagWireType(i7);
        if (tagWireType == 0) {
            int iDecodeVarint64 = decodeVarint64(bArr, i9, c3075g);
            unknownFieldSetLite.storeField(i7, Long.valueOf(c3075g.long1));
            return iDecodeVarint64;
        }
        if (tagWireType == 1) {
            unknownFieldSetLite.storeField(i7, Long.valueOf(decodeFixed64(bArr, i9)));
            return i9 + 8;
        }
        if (tagWireType == 2) {
            int iDecodeVarint32 = decodeVarint32(bArr, i9, c3075g);
            int i11 = c3075g.int1;
            if (i11 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (i11 > bArr.length - iDecodeVarint32) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (i11 == 0) {
                unknownFieldSetLite.storeField(i7, ByteString.EMPTY);
            } else {
                unknownFieldSetLite.storeField(i7, ByteString.copyFrom(bArr, iDecodeVarint32, i11));
            }
            return iDecodeVarint32 + i11;
        }
        if (tagWireType != 3) {
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidTag();
            }
            unknownFieldSetLite.storeField(i7, Integer.valueOf(decodeFixed32(bArr, i9)));
            return i9 + 4;
        }
        UnknownFieldSetLite unknownFieldSetLiteNewInstance = UnknownFieldSetLite.newInstance();
        int i12 = (i7 & (-8)) | 4;
        int i13 = c3075g.recursionDepth + 1;
        c3075g.recursionDepth = i13;
        checkRecursionLimit(i13);
        int i14 = 0;
        while (true) {
            if (i9 >= i10) {
                break;
            }
            int iDecodeVarint322 = decodeVarint32(bArr, i9, c3075g);
            int i15 = c3075g.int1;
            if (i15 == i12) {
                i14 = i15;
                i9 = iDecodeVarint322;
                break;
            }
            i14 = i15;
            i9 = decodeUnknownField(i15, bArr, iDecodeVarint322, i10, unknownFieldSetLiteNewInstance, c3075g);
        }
        c3075g.recursionDepth--;
        if (i9 > i10 || i14 != i12) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        unknownFieldSetLite.storeField(i7, unknownFieldSetLiteNewInstance);
        return i9;
    }

    public static int decodeVarint32(byte[] bArr, int i7, C3075g c3075g) {
        int i9 = i7 + 1;
        byte b8 = bArr[i7];
        if (b8 < 0) {
            return decodeVarint32(b8, bArr, i9, c3075g);
        }
        c3075g.int1 = b8;
        return i9;
    }

    public static int decodeVarint32List(int i7, byte[] bArr, int i9, int i10, Internal.ProtobufList<?> protobufList, C3075g c3075g) {
        C3123w0 c3123w0 = (C3123w0) protobufList;
        int iDecodeVarint32 = decodeVarint32(bArr, i9, c3075g);
        c3123w0.addInt(c3075g.int1);
        while (iDecodeVarint32 < i10) {
            int iDecodeVarint322 = decodeVarint32(bArr, iDecodeVarint32, c3075g);
            if (i7 != c3075g.int1) {
                break;
            }
            iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint322, c3075g);
            c3123w0.addInt(c3075g.int1);
        }
        return iDecodeVarint32;
    }

    public static int decodeVarint64(byte[] bArr, int i7, C3075g c3075g) {
        int i9 = i7 + 1;
        long j = bArr[i7];
        if (j < 0) {
            return decodeVarint64(j, bArr, i9, c3075g);
        }
        c3075g.long1 = j;
        return i9;
    }

    public static int decodeVarint64List(int i7, byte[] bArr, int i9, int i10, Internal.ProtobufList<?> protobufList, C3075g c3075g) {
        N0 n02 = (N0) protobufList;
        int iDecodeVarint64 = decodeVarint64(bArr, i9, c3075g);
        n02.addLong(c3075g.long1);
        while (iDecodeVarint64 < i10) {
            int iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint64, c3075g);
            if (i7 != c3075g.int1) {
                break;
            }
            iDecodeVarint64 = decodeVarint64(bArr, iDecodeVarint32, c3075g);
            n02.addLong(c3075g.long1);
        }
        return iDecodeVarint64;
    }

    public static int mergeGroupField(Object obj, InterfaceC3130y1 interfaceC3130y1, byte[] bArr, int i7, int i9, int i10, C3075g c3075g) throws IOException {
        C3062b1 c3062b1 = (C3062b1) interfaceC3130y1;
        int i11 = c3075g.recursionDepth + 1;
        c3075g.recursionDepth = i11;
        checkRecursionLimit(i11);
        int message = c3062b1.parseMessage(obj, bArr, i7, i9, i10, c3075g);
        c3075g.recursionDepth--;
        c3075g.object1 = obj;
        return message;
    }

    public static int mergeMessageField(Object obj, InterfaceC3130y1 interfaceC3130y1, byte[] bArr, int i7, int i9, C3075g c3075g) throws IOException {
        int iDecodeVarint32 = i7 + 1;
        int i10 = bArr[i7];
        if (i10 < 0) {
            iDecodeVarint32 = decodeVarint32(i10, bArr, iDecodeVarint32, c3075g);
            i10 = c3075g.int1;
        }
        int i11 = iDecodeVarint32;
        if (i10 < 0 || i10 > i9 - i11) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        int i12 = c3075g.recursionDepth + 1;
        c3075g.recursionDepth = i12;
        checkRecursionLimit(i12);
        int i13 = i10 + i11;
        interfaceC3130y1.mergeFrom(obj, bArr, i11, i13, c3075g);
        c3075g.recursionDepth--;
        c3075g.object1 = obj;
        return i13;
    }

    public static void setRecursionLimit(int i7) {
        recursionLimit = i7;
    }

    public static int skipField(int i7, byte[] bArr, int i9, int i10, C3075g c3075g) throws InvalidProtocolBufferException {
        if (WireFormat.getTagFieldNumber(i7) == 0) {
            throw InvalidProtocolBufferException.invalidTag();
        }
        int tagWireType = WireFormat.getTagWireType(i7);
        if (tagWireType == 0) {
            return decodeVarint64(bArr, i9, c3075g);
        }
        if (tagWireType == 1) {
            return i9 + 8;
        }
        if (tagWireType == 2) {
            return decodeVarint32(bArr, i9, c3075g) + c3075g.int1;
        }
        if (tagWireType != 3) {
            if (tagWireType == 5) {
                return i9 + 4;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }
        int i11 = (i7 & (-8)) | 4;
        int i12 = 0;
        while (i9 < i10) {
            i9 = decodeVarint32(bArr, i9, c3075g);
            i12 = c3075g.int1;
            if (i12 == i11) {
                break;
            }
            i9 = skipField(i12, bArr, i9, i10, c3075g);
        }
        if (i9 > i10 || i12 != i11) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        return i9;
    }

    public static int decodeVarint32(int i7, byte[] bArr, int i9, C3075g c3075g) {
        int i10 = i7 & 127;
        int i11 = i9 + 1;
        byte b8 = bArr[i9];
        if (b8 >= 0) {
            c3075g.int1 = i10 | (b8 << 7);
            return i11;
        }
        int i12 = i10 | ((b8 & ByteCompanionObject.MAX_VALUE) << 7);
        int i13 = i9 + 2;
        byte b10 = bArr[i11];
        if (b10 >= 0) {
            c3075g.int1 = i12 | (b10 << 14);
            return i13;
        }
        int i14 = i12 | ((b10 & ByteCompanionObject.MAX_VALUE) << 14);
        int i15 = i9 + 3;
        byte b11 = bArr[i13];
        if (b11 >= 0) {
            c3075g.int1 = i14 | (b11 << 21);
            return i15;
        }
        int i16 = i14 | ((b11 & ByteCompanionObject.MAX_VALUE) << 21);
        int i17 = i9 + 4;
        byte b12 = bArr[i15];
        if (b12 >= 0) {
            c3075g.int1 = i16 | (b12 << 28);
            return i17;
        }
        int i18 = i16 | ((b12 & ByteCompanionObject.MAX_VALUE) << 28);
        while (true) {
            int i19 = i17 + 1;
            if (bArr[i17] >= 0) {
                c3075g.int1 = i18;
                return i19;
            }
            i17 = i19;
        }
    }

    public static int decodeVarint64(long j, byte[] bArr, int i7, C3075g c3075g) {
        int i9 = i7 + 1;
        byte b8 = bArr[i7];
        long j9 = (j & 127) | (((long) (b8 & ByteCompanionObject.MAX_VALUE)) << 7);
        int i10 = 7;
        while (b8 < 0) {
            int i11 = i9 + 1;
            byte b10 = bArr[i9];
            i10 += 7;
            j9 |= ((long) (b10 & ByteCompanionObject.MAX_VALUE)) << i10;
            i9 = i11;
            b8 = b10;
        }
        c3075g.long1 = j9;
        return i9;
    }
}
