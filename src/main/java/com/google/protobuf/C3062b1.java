package com.google.protobuf;

import com.google.protobuf.Internal;
import com.google.protobuf.WireFormat;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.protobuf.b1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3062b1 implements InterfaceC3130y1 {
    private static final int CHECK_INITIALIZED_BIT = 1024;
    private static final int ENFORCE_UTF8_MASK = 536870912;
    private static final int FIELD_TYPE_MASK = 267386880;
    private static final int HAS_HAS_BIT = 4096;
    private static final int INTS_PER_FIELD = 3;
    private static final int LEGACY_ENUM_IS_CLOSED_BIT = 2048;
    private static final int LEGACY_ENUM_IS_CLOSED_MASK = Integer.MIN_VALUE;
    private static final int NO_PRESENCE_SENTINEL = 1048575;
    private static final int OFFSET_BITS = 20;
    private static final int OFFSET_MASK = 1048575;
    static final int ONEOF_TYPE_OFFSET = 51;
    private static final int REQUIRED_BIT = 256;
    private static final int REQUIRED_MASK = 268435456;
    private static final int UTF8_CHECK_BIT = 512;
    private final int[] buffer;
    private final int checkInitializedCount;
    private final MessageLite defaultInstance;
    private final Y extensionSchema;
    private final boolean hasExtensions;
    private final int[] intArray;
    private final L0 listFieldSchema;
    private final boolean lite;
    private final U0 mapFieldSchema;
    private final int maxFieldNumber;
    private final int minFieldNumber;
    private final InterfaceC3074f1 newInstanceSchema;
    private final Object[] objects;
    private final int repeatedFieldOffsetStart;
    private final ProtoSyntax syntax;
    private final AbstractC3059a2 unknownFieldSchema;
    private final boolean useCachedSizeField;
    private static final int[] EMPTY_INT_ARRAY = new int[0];
    private static final Unsafe UNSAFE = j2.getUnsafe();

    private C3062b1(int[] iArr, Object[] objArr, int i7, int i9, MessageLite messageLite, ProtoSyntax protoSyntax, boolean z3, int[] iArr2, int i10, int i11, InterfaceC3074f1 interfaceC3074f1, L0 l0, AbstractC3059a2 abstractC3059a2, Y y10, U0 u02) {
        this.buffer = iArr;
        this.objects = objArr;
        this.minFieldNumber = i7;
        this.maxFieldNumber = i9;
        this.lite = messageLite instanceof GeneratedMessageLite;
        this.syntax = protoSyntax;
        this.hasExtensions = y10 != null && y10.hasExtensions(messageLite);
        this.useCachedSizeField = z3;
        this.intArray = iArr2;
        this.checkInitializedCount = i10;
        this.repeatedFieldOffsetStart = i11;
        this.newInstanceSchema = interfaceC3074f1;
        this.listFieldSchema = l0;
        this.unknownFieldSchema = abstractC3059a2;
        this.extensionSchema = y10;
        this.defaultInstance = messageLite;
        this.mapFieldSchema = u02;
    }

    private boolean arePresentForEquals(Object obj, Object obj2, int i7) {
        return isFieldPresent(obj, i7) == isFieldPresent(obj2, i7);
    }

    private static <T> boolean booleanAt(T t10, long j) {
        return j2.getBoolean(t10, j);
    }

    private static void checkMutable(Object obj) {
        if (!isMutable(obj)) {
            throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "Mutating immutable message: "));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <K, V> int decodeMapEntry(byte[] bArr, int i7, int i9, T0 t02, Map<K, V> map, C3075g c3075g) throws IOException {
        int iDecodeVarint32;
        int iDecodeVarint322 = C3078h.decodeVarint32(bArr, i7, c3075g);
        int i10 = c3075g.int1;
        if (i10 < 0 || i10 > i9 - iDecodeVarint322) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        int i11 = iDecodeVarint322 + i10;
        Object obj = t02.defaultKey;
        Object obj2 = t02.defaultValue;
        while (iDecodeVarint322 < i11) {
            int i12 = iDecodeVarint322 + 1;
            int i13 = bArr[iDecodeVarint322];
            if (i13 < 0) {
                iDecodeVarint32 = C3078h.decodeVarint32(i13, bArr, i12, c3075g);
                i13 = c3075g.int1;
            } else {
                iDecodeVarint32 = i12;
            }
            int i14 = i13 >>> 3;
            int i15 = i13 & 7;
            if (i14 != 1) {
                if (i14 == 2 && i15 == t02.valueType.getWireType()) {
                    iDecodeVarint322 = decodeMapEntryValue(bArr, iDecodeVarint32, i9, t02.valueType, t02.defaultValue.getClass(), c3075g);
                    obj2 = c3075g.object1;
                } else {
                    iDecodeVarint322 = C3078h.skipField(i13, bArr, iDecodeVarint32, i9, c3075g);
                }
            } else if (i15 == t02.keyType.getWireType()) {
                iDecodeVarint322 = decodeMapEntryValue(bArr, iDecodeVarint32, i9, t02.keyType, null, c3075g);
                obj = c3075g.object1;
            } else {
                iDecodeVarint322 = C3078h.skipField(i13, bArr, iDecodeVarint32, i9, c3075g);
            }
        }
        if (iDecodeVarint322 != i11) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        map.put(obj, obj2);
        return i11;
    }

    private int decodeMapEntryValue(byte[] bArr, int i7, int i9, WireFormat.FieldType fieldType, Class<?> cls, C3075g c3075g) throws IOException {
        switch (AbstractC3058a1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[fieldType.ordinal()]) {
            case 1:
                int iDecodeVarint64 = C3078h.decodeVarint64(bArr, i7, c3075g);
                c3075g.object1 = Boolean.valueOf(c3075g.long1 != 0);
                return iDecodeVarint64;
            case 2:
                return C3078h.decodeBytes(bArr, i7, c3075g);
            case 3:
                c3075g.object1 = Double.valueOf(C3078h.decodeDouble(bArr, i7));
                return i7 + 8;
            case 4:
            case 5:
                c3075g.object1 = Integer.valueOf(C3078h.decodeFixed32(bArr, i7));
                return i7 + 4;
            case 6:
            case 7:
                c3075g.object1 = Long.valueOf(C3078h.decodeFixed64(bArr, i7));
                return i7 + 8;
            case 8:
                c3075g.object1 = Float.valueOf(C3078h.decodeFloat(bArr, i7));
                return i7 + 4;
            case 9:
            case 10:
            case 11:
                int iDecodeVarint32 = C3078h.decodeVarint32(bArr, i7, c3075g);
                c3075g.object1 = Integer.valueOf(c3075g.int1);
                return iDecodeVarint32;
            case 12:
            case 13:
                int iDecodeVarint642 = C3078h.decodeVarint64(bArr, i7, c3075g);
                c3075g.object1 = Long.valueOf(c3075g.long1);
                return iDecodeVarint642;
            case 14:
                return C3078h.decodeMessageField(C3104p1.getInstance().schemaFor((Class) cls), bArr, i7, i9, c3075g);
            case 15:
                int iDecodeVarint322 = C3078h.decodeVarint32(bArr, i7, c3075g);
                c3075g.object1 = Integer.valueOf(CodedInputStream.decodeZigZag32(c3075g.int1));
                return iDecodeVarint322;
            case 16:
                int iDecodeVarint643 = C3078h.decodeVarint64(bArr, i7, c3075g);
                c3075g.object1 = Long.valueOf(CodedInputStream.decodeZigZag64(c3075g.long1));
                return iDecodeVarint643;
            case 17:
                return C3078h.decodeStringRequireUtf8(bArr, i7, c3075g);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    private static <T> double doubleAt(T t10, long j) {
        return j2.getDouble(t10, j);
    }

    private <UT, UB> UB filterMapUnknownEnumValues(Object obj, int i7, UB ub, AbstractC3059a2 abstractC3059a2, Object obj2) {
        Internal.EnumVerifier enumFieldVerifier;
        int iNumberAt = numberAt(i7);
        Object object = j2.getObject(obj, offset(typeAndOffsetAt(i7)));
        return (object == null || (enumFieldVerifier = getEnumFieldVerifier(i7)) == null) ? ub : (UB) filterUnknownEnumMap(i7, iNumberAt, ((V0) this.mapFieldSchema).forMutableMapData(object), enumFieldVerifier, ub, abstractC3059a2, obj2);
    }

    private <K, V, UT, UB> UB filterUnknownEnumMap(int i7, int i9, Map<K, V> map, Internal.EnumVerifier enumVerifier, UB ub, AbstractC3059a2 abstractC3059a2, Object obj) {
        T0 t0ForMapMetadata = ((V0) this.mapFieldSchema).forMapMetadata(getMapFieldDefaultEntry(i7));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!enumVerifier.isInRange(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = (UB) abstractC3059a2.getBuilderFromMessage(obj);
                }
                r rVarNewCodedBuilder = ByteString.newCodedBuilder(MapEntryLite.computeSerializedSize(t0ForMapMetadata, next.getKey(), next.getValue()));
                try {
                    MapEntryLite.writeTo(rVarNewCodedBuilder.getCodedOutput(), t0ForMapMetadata, next.getKey(), next.getValue());
                    abstractC3059a2.addLengthDelimited(ub, i9, rVarNewCodedBuilder.build());
                    it.remove();
                } catch (IOException e2) {
                    throw new RuntimeException(e2);
                }
            }
        }
        return ub;
    }

    private static <T> float floatAt(T t10, long j) {
        return j2.getFloat(t10, j);
    }

    private Internal.EnumVerifier getEnumFieldVerifier(int i7) {
        return (Internal.EnumVerifier) this.objects[((i7 / 3) * 2) + 1];
    }

    private Object getMapFieldDefaultEntry(int i7) {
        return this.objects[(i7 / 3) * 2];
    }

    private InterfaceC3130y1 getMessageFieldSchema(int i7) {
        int i9 = (i7 / 3) * 2;
        InterfaceC3130y1 interfaceC3130y1 = (InterfaceC3130y1) this.objects[i9];
        if (interfaceC3130y1 != null) {
            return interfaceC3130y1;
        }
        InterfaceC3130y1 interfaceC3130y1SchemaFor = C3104p1.getInstance().schemaFor((Class) this.objects[i9 + 1]);
        this.objects[i9] = interfaceC3130y1SchemaFor;
        return interfaceC3130y1SchemaFor;
    }

    public static UnknownFieldSetLite getMutableUnknownFields(Object obj) {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        UnknownFieldSetLite unknownFieldSetLite = generatedMessageLite.unknownFields;
        if (unknownFieldSetLite != UnknownFieldSetLite.getDefaultInstance()) {
            return unknownFieldSetLite;
        }
        UnknownFieldSetLite unknownFieldSetLiteNewInstance = UnknownFieldSetLite.newInstance();
        generatedMessageLite.unknownFields = unknownFieldSetLiteNewInstance;
        return unknownFieldSetLiteNewInstance;
    }

    private <UT, UB> int getUnknownFieldsSerializedSize(AbstractC3059a2 abstractC3059a2, Object obj) {
        return abstractC3059a2.getSerializedSize(abstractC3059a2.getFromMessage(obj));
    }

    private static <T> int intAt(T t10, long j) {
        return j2.getInt(t10, j);
    }

    private static boolean isEnforceUtf8(int i7) {
        return (i7 & 536870912) != 0;
    }

    private boolean isFieldPresent(Object obj, int i7, int i9, int i10, int i11) {
        return i9 == 1048575 ? isFieldPresent(obj, i7) : (i10 & i11) != 0;
    }

    private static boolean isLegacyEnumIsClosed(int i7) {
        return (i7 & Integer.MIN_VALUE) != 0;
    }

    private <N> boolean isListInitialized(Object obj, int i7, int i9) {
        List list = (List) j2.getObject(obj, offset(i7));
        if (list.isEmpty()) {
            return true;
        }
        InterfaceC3130y1 messageFieldSchema = getMessageFieldSchema(i9);
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (!messageFieldSchema.isInitialized(list.get(i10))) {
                return false;
            }
        }
        return true;
    }

    private boolean isMapInitialized(Object obj, int i7, int i9) {
        Map<?, ?> mapForMapData = ((V0) this.mapFieldSchema).forMapData(j2.getObject(obj, offset(i7)));
        if (mapForMapData.isEmpty()) {
            return true;
        }
        if (((V0) this.mapFieldSchema).forMapMetadata(getMapFieldDefaultEntry(i9)).valueType.getJavaType() != WireFormat.JavaType.MESSAGE) {
            return true;
        }
        InterfaceC3130y1 interfaceC3130y1SchemaFor = null;
        for (Object obj2 : mapForMapData.values()) {
            if (interfaceC3130y1SchemaFor == null) {
                interfaceC3130y1SchemaFor = C3104p1.getInstance().schemaFor((Class) obj2.getClass());
            }
            if (!interfaceC3130y1SchemaFor.isInitialized(obj2)) {
                return false;
            }
        }
        return true;
    }

    private static boolean isMutable(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof GeneratedMessageLite) {
            return ((GeneratedMessageLite) obj).isMutable();
        }
        return true;
    }

    private boolean isOneofCaseEqual(Object obj, Object obj2, int i7) {
        long jPresenceMaskAndOffsetAt = presenceMaskAndOffsetAt(i7) & 1048575;
        return j2.getInt(obj, jPresenceMaskAndOffsetAt) == j2.getInt(obj2, jPresenceMaskAndOffsetAt);
    }

    private boolean isOneofPresent(Object obj, int i7, int i9) {
        return j2.getInt(obj, (long) (presenceMaskAndOffsetAt(i9) & 1048575)) == i7;
    }

    private static boolean isRequired(int i7) {
        return (i7 & 268435456) != 0;
    }

    private static <T> long longAt(T t10, long j) {
        return j2.getLong(t10, j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:250:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0095, code lost:
    
        r0 = r18.checkInitializedCount;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0099, code lost:
    
        if (r0 >= r18.repeatedFieldOffsetStart) goto L247;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x009b, code lost:
    
        r6 = filterMapUnknownEnumValues(r21, r18.intArray[r0], r6, r19, r21);
        r0 = r0 + 1;
        r4 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b1, code lost:
    
        r12 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b2, code lost:
    
        if (r6 == null) goto L250;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b4, code lost:
    
        r7.setBuilderToMessage(r12, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b7, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0614 A[Catch: all -> 0x0642, TRY_LEAVE, TryCatch #0 {all -> 0x0642, blocks: (B:172:0x060e, B:174:0x0614, B:184:0x063c, B:187:0x0644), top: B:210:0x060e }] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x063a  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0680 A[LOOP:4: B:202:0x067c->B:204:0x0680, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0695  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private <UT, UB, ET extends com.google.protobuf.FieldSet$FieldDescriptorLite<ET>> void mergeFromHelper(com.google.protobuf.AbstractC3059a2 r19, com.google.protobuf.Y r20, java.lang.Object r21, com.google.protobuf.InterfaceC3112s1 r22, com.google.protobuf.ExtensionRegistryLite r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1832
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C3062b1.mergeFromHelper(com.google.protobuf.a2, com.google.protobuf.Y, java.lang.Object, com.google.protobuf.s1, com.google.protobuf.ExtensionRegistryLite):void");
    }

    private final <K, V> void mergeMap(Object obj, int i7, Object obj2, ExtensionRegistryLite extensionRegistryLite, InterfaceC3112s1 interfaceC3112s1) throws IOException {
        long jOffset = offset(typeAndOffsetAt(i7));
        Object object = j2.getObject(obj, jOffset);
        if (object == null) {
            object = ((V0) this.mapFieldSchema).newMapField(obj2);
            j2.putObject(obj, jOffset, object);
        } else if (((V0) this.mapFieldSchema).isImmutable(object)) {
            Object objNewMapField = ((V0) this.mapFieldSchema).newMapField(obj2);
            ((V0) this.mapFieldSchema).mergeFrom(objNewMapField, object);
            j2.putObject(obj, jOffset, objNewMapField);
            object = objNewMapField;
        }
        ((D) interfaceC3112s1).readMap(((V0) this.mapFieldSchema).forMutableMapData(object), ((V0) this.mapFieldSchema).forMapMetadata(obj2), extensionRegistryLite);
    }

    private void mergeMessage(Object obj, Object obj2, int i7) {
        if (isFieldPresent(obj2, i7)) {
            long jOffset = offset(typeAndOffsetAt(i7));
            Unsafe unsafe = UNSAFE;
            Object object = unsafe.getObject(obj2, jOffset);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + numberAt(i7) + " is present but null: " + obj2);
            }
            InterfaceC3130y1 messageFieldSchema = getMessageFieldSchema(i7);
            if (!isFieldPresent(obj, i7)) {
                if (isMutable(object)) {
                    Object objNewInstance = messageFieldSchema.newInstance();
                    messageFieldSchema.mergeFrom(objNewInstance, object);
                    unsafe.putObject(obj, jOffset, objNewInstance);
                } else {
                    unsafe.putObject(obj, jOffset, object);
                }
                setFieldPresent(obj, i7);
                return;
            }
            Object object2 = unsafe.getObject(obj, jOffset);
            if (!isMutable(object2)) {
                Object objNewInstance2 = messageFieldSchema.newInstance();
                messageFieldSchema.mergeFrom(objNewInstance2, object2);
                unsafe.putObject(obj, jOffset, objNewInstance2);
                object2 = objNewInstance2;
            }
            messageFieldSchema.mergeFrom(object2, object);
        }
    }

    private void mergeOneofMessage(Object obj, Object obj2, int i7) {
        int iNumberAt = numberAt(i7);
        if (isOneofPresent(obj2, iNumberAt, i7)) {
            long jOffset = offset(typeAndOffsetAt(i7));
            Unsafe unsafe = UNSAFE;
            Object object = unsafe.getObject(obj2, jOffset);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + numberAt(i7) + " is present but null: " + obj2);
            }
            InterfaceC3130y1 messageFieldSchema = getMessageFieldSchema(i7);
            if (!isOneofPresent(obj, iNumberAt, i7)) {
                if (isMutable(object)) {
                    Object objNewInstance = messageFieldSchema.newInstance();
                    messageFieldSchema.mergeFrom(objNewInstance, object);
                    unsafe.putObject(obj, jOffset, objNewInstance);
                } else {
                    unsafe.putObject(obj, jOffset, object);
                }
                setOneofPresent(obj, iNumberAt, i7);
                return;
            }
            Object object2 = unsafe.getObject(obj, jOffset);
            if (!isMutable(object2)) {
                Object objNewInstance2 = messageFieldSchema.newInstance();
                messageFieldSchema.mergeFrom(objNewInstance2, object2);
                unsafe.putObject(obj, jOffset, objNewInstance2);
                object2 = objNewInstance2;
            }
            messageFieldSchema.mergeFrom(object2, object);
        }
    }

    private void mergeSingleField(Object obj, Object obj2, int i7) {
        int iTypeAndOffsetAt = typeAndOffsetAt(i7);
        long jOffset = offset(iTypeAndOffsetAt);
        int iNumberAt = numberAt(i7);
        switch (type(iTypeAndOffsetAt)) {
            case 0:
                if (isFieldPresent(obj2, i7)) {
                    j2.putDouble(obj, jOffset, j2.getDouble(obj2, jOffset));
                    setFieldPresent(obj, i7);
                }
                break;
            case 1:
                if (isFieldPresent(obj2, i7)) {
                    j2.putFloat(obj, jOffset, j2.getFloat(obj2, jOffset));
                    setFieldPresent(obj, i7);
                }
                break;
            case 2:
                if (isFieldPresent(obj2, i7)) {
                    j2.putLong(obj, jOffset, j2.getLong(obj2, jOffset));
                    setFieldPresent(obj, i7);
                }
                break;
            case 3:
                if (isFieldPresent(obj2, i7)) {
                    j2.putLong(obj, jOffset, j2.getLong(obj2, jOffset));
                    setFieldPresent(obj, i7);
                }
                break;
            case 4:
                if (isFieldPresent(obj2, i7)) {
                    j2.putInt(obj, jOffset, j2.getInt(obj2, jOffset));
                    setFieldPresent(obj, i7);
                }
                break;
            case 5:
                if (isFieldPresent(obj2, i7)) {
                    j2.putLong(obj, jOffset, j2.getLong(obj2, jOffset));
                    setFieldPresent(obj, i7);
                }
                break;
            case 6:
                if (isFieldPresent(obj2, i7)) {
                    j2.putInt(obj, jOffset, j2.getInt(obj2, jOffset));
                    setFieldPresent(obj, i7);
                }
                break;
            case 7:
                if (isFieldPresent(obj2, i7)) {
                    j2.putBoolean(obj, jOffset, j2.getBoolean(obj2, jOffset));
                    setFieldPresent(obj, i7);
                }
                break;
            case 8:
                if (isFieldPresent(obj2, i7)) {
                    j2.putObject(obj, jOffset, j2.getObject(obj2, jOffset));
                    setFieldPresent(obj, i7);
                }
                break;
            case 9:
                mergeMessage(obj, obj2, i7);
                break;
            case 10:
                if (isFieldPresent(obj2, i7)) {
                    j2.putObject(obj, jOffset, j2.getObject(obj2, jOffset));
                    setFieldPresent(obj, i7);
                }
                break;
            case 11:
                if (isFieldPresent(obj2, i7)) {
                    j2.putInt(obj, jOffset, j2.getInt(obj2, jOffset));
                    setFieldPresent(obj, i7);
                }
                break;
            case 12:
                if (isFieldPresent(obj2, i7)) {
                    j2.putInt(obj, jOffset, j2.getInt(obj2, jOffset));
                    setFieldPresent(obj, i7);
                }
                break;
            case 13:
                if (isFieldPresent(obj2, i7)) {
                    j2.putInt(obj, jOffset, j2.getInt(obj2, jOffset));
                    setFieldPresent(obj, i7);
                }
                break;
            case 14:
                if (isFieldPresent(obj2, i7)) {
                    j2.putLong(obj, jOffset, j2.getLong(obj2, jOffset));
                    setFieldPresent(obj, i7);
                }
                break;
            case 15:
                if (isFieldPresent(obj2, i7)) {
                    j2.putInt(obj, jOffset, j2.getInt(obj2, jOffset));
                    setFieldPresent(obj, i7);
                }
                break;
            case 16:
                if (isFieldPresent(obj2, i7)) {
                    j2.putLong(obj, jOffset, j2.getLong(obj2, jOffset));
                    setFieldPresent(obj, i7);
                }
                break;
            case 17:
                mergeMessage(obj, obj2, i7);
                break;
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                this.listFieldSchema.mergeListsAt(obj, obj2, jOffset);
                break;
            case 50:
                A1.mergeMap(this.mapFieldSchema, obj, obj2, jOffset);
                break;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
                if (isOneofPresent(obj2, iNumberAt, i7)) {
                    j2.putObject(obj, jOffset, j2.getObject(obj2, jOffset));
                    setOneofPresent(obj, iNumberAt, i7);
                }
                break;
            case 60:
                mergeOneofMessage(obj, obj2, i7);
                break;
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
                if (isOneofPresent(obj2, iNumberAt, i7)) {
                    j2.putObject(obj, jOffset, j2.getObject(obj2, jOffset));
                    setOneofPresent(obj, iNumberAt, i7);
                }
                break;
            case 68:
                mergeOneofMessage(obj, obj2, i7);
                break;
        }
    }

    private Object mutableMessageFieldForMerge(Object obj, int i7) {
        InterfaceC3130y1 messageFieldSchema = getMessageFieldSchema(i7);
        long jOffset = offset(typeAndOffsetAt(i7));
        if (!isFieldPresent(obj, i7)) {
            return messageFieldSchema.newInstance();
        }
        Object object = UNSAFE.getObject(obj, jOffset);
        if (isMutable(object)) {
            return object;
        }
        Object objNewInstance = messageFieldSchema.newInstance();
        if (object != null) {
            messageFieldSchema.mergeFrom(objNewInstance, object);
        }
        return objNewInstance;
    }

    private Object mutableOneofMessageFieldForMerge(Object obj, int i7, int i9) {
        InterfaceC3130y1 messageFieldSchema = getMessageFieldSchema(i9);
        if (!isOneofPresent(obj, i7, i9)) {
            return messageFieldSchema.newInstance();
        }
        Object object = UNSAFE.getObject(obj, offset(typeAndOffsetAt(i9)));
        if (isMutable(object)) {
            return object;
        }
        Object objNewInstance = messageFieldSchema.newInstance();
        if (object != null) {
            messageFieldSchema.mergeFrom(objNewInstance, object);
        }
        return objNewInstance;
    }

    public static <T> C3062b1 newSchema(Class<T> cls, X0 x02, InterfaceC3074f1 interfaceC3074f1, L0 l0, AbstractC3059a2 abstractC3059a2, Y y10, U0 u02) {
        return x02 instanceof C3109r1 ? newSchemaForRawMessageInfo((C3109r1) x02, interfaceC3074f1, l0, abstractC3059a2, y10, u02) : newSchemaForMessageInfo((P1) x02, interfaceC3074f1, l0, abstractC3059a2, y10, u02);
    }

    public static <T> C3062b1 newSchemaForMessageInfo(P1 p12, InterfaceC3074f1 interfaceC3074f1, L0 l0, AbstractC3059a2 abstractC3059a2, Y y10, U0 u02) {
        int fieldNumber;
        int fieldNumber2;
        int i7;
        C3082i0[] fields = p12.getFields();
        if (fields.length == 0) {
            fieldNumber = 0;
            fieldNumber2 = 0;
        } else {
            fieldNumber = fields[0].getFieldNumber();
            fieldNumber2 = fields[fields.length - 1].getFieldNumber();
        }
        int length = fields.length;
        int[] iArr = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        int i9 = 0;
        int i10 = 0;
        for (C3082i0 c3082i0 : fields) {
            if (c3082i0.getType() == FieldType.MAP) {
                i9++;
            } else if (c3082i0.getType().id() >= 18 && c3082i0.getType().id() <= 49) {
                i10++;
            }
        }
        int[] iArr2 = i9 > 0 ? new int[i9] : null;
        int[] iArr3 = i10 > 0 ? new int[i10] : null;
        int[] checkInitialized = p12.getCheckInitialized();
        if (checkInitialized == null) {
            checkInitialized = EMPTY_INT_ARRAY;
        }
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (i11 < fields.length) {
            C3082i0 c3082i02 = fields[i11];
            int fieldNumber3 = c3082i02.getFieldNumber();
            storeFieldData(c3082i02, iArr, i12, objArr);
            if (i13 < checkInitialized.length && checkInitialized[i13] == fieldNumber3) {
                checkInitialized[i13] = i12;
                i13++;
            }
            if (c3082i02.getType() == FieldType.MAP) {
                iArr2[i14] = i12;
                i14++;
            } else {
                if (c3082i02.getType().id() >= 18 && c3082i02.getType().id() <= 49) {
                    i7 = i12;
                    iArr3[i15] = (int) j2.objectFieldOffset(c3082i02.getField());
                    i15++;
                }
                i11++;
                i12 = i7 + 3;
            }
            i7 = i12;
            i11++;
            i12 = i7 + 3;
        }
        if (iArr2 == null) {
            iArr2 = EMPTY_INT_ARRAY;
        }
        if (iArr3 == null) {
            iArr3 = EMPTY_INT_ARRAY;
        }
        int[] iArr4 = new int[checkInitialized.length + iArr2.length + iArr3.length];
        System.arraycopy(checkInitialized, 0, iArr4, 0, checkInitialized.length);
        System.arraycopy(iArr2, 0, iArr4, checkInitialized.length, iArr2.length);
        System.arraycopy(iArr3, 0, iArr4, checkInitialized.length + iArr2.length, iArr3.length);
        return new C3062b1(iArr, objArr, fieldNumber, fieldNumber2, p12.getDefaultInstance(), p12.getSyntax(), true, iArr4, checkInitialized.length, checkInitialized.length + iArr2.length, interfaceC3074f1, l0, abstractC3059a2, y10, u02);
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0267  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static <T> com.google.protobuf.C3062b1 newSchemaForRawMessageInfo(com.google.protobuf.C3109r1 r31, com.google.protobuf.InterfaceC3074f1 r32, com.google.protobuf.L0 r33, com.google.protobuf.AbstractC3059a2 r34, com.google.protobuf.Y r35, com.google.protobuf.U0 r36) {
        /*
            Method dump skipped, instruction units count: 993
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C3062b1.newSchemaForRawMessageInfo(com.google.protobuf.r1, com.google.protobuf.f1, com.google.protobuf.L0, com.google.protobuf.a2, com.google.protobuf.Y, com.google.protobuf.U0):com.google.protobuf.b1");
    }

    private int numberAt(int i7) {
        return this.buffer[i7];
    }

    private static long offset(int i7) {
        return i7 & 1048575;
    }

    private static <T> boolean oneofBooleanAt(T t10, long j) {
        return ((Boolean) j2.getObject(t10, j)).booleanValue();
    }

    private static <T> double oneofDoubleAt(T t10, long j) {
        return ((Double) j2.getObject(t10, j)).doubleValue();
    }

    private static <T> float oneofFloatAt(T t10, long j) {
        return ((Float) j2.getObject(t10, j)).floatValue();
    }

    private static <T> int oneofIntAt(T t10, long j) {
        return ((Integer) j2.getObject(t10, j)).intValue();
    }

    private static <T> long oneofLongAt(T t10, long j) {
        return ((Long) j2.getObject(t10, j)).longValue();
    }

    private <K, V> int parseMapField(Object obj, byte[] bArr, int i7, int i9, int i10, long j, C3075g c3075g) throws IOException {
        Unsafe unsafe = UNSAFE;
        Object mapFieldDefaultEntry = getMapFieldDefaultEntry(i10);
        Object object = unsafe.getObject(obj, j);
        if (((V0) this.mapFieldSchema).isImmutable(object)) {
            Object objNewMapField = ((V0) this.mapFieldSchema).newMapField(mapFieldDefaultEntry);
            ((V0) this.mapFieldSchema).mergeFrom(objNewMapField, object);
            unsafe.putObject(obj, j, objNewMapField);
            object = objNewMapField;
        }
        return decodeMapEntry(bArr, i7, i9, ((V0) this.mapFieldSchema).forMapMetadata(mapFieldDefaultEntry), ((V0) this.mapFieldSchema).forMutableMapData(object), c3075g);
    }

    private int parseOneofField(Object obj, byte[] bArr, int i7, int i9, int i10, int i11, int i12, int i13, int i14, long j, int i15, C3075g c3075g) throws IOException {
        Unsafe unsafe = UNSAFE;
        long j9 = this.buffer[i15 + 2] & 1048575;
        switch (i14) {
            case 51:
                if (i12 != 1) {
                    return i7;
                }
                unsafe.putObject(obj, j, Double.valueOf(C3078h.decodeDouble(bArr, i7)));
                int i16 = i7 + 8;
                unsafe.putInt(obj, j9, i11);
                return i16;
            case 52:
                if (i12 != 5) {
                    return i7;
                }
                unsafe.putObject(obj, j, Float.valueOf(C3078h.decodeFloat(bArr, i7)));
                int i17 = i7 + 4;
                unsafe.putInt(obj, j9, i11);
                return i17;
            case 53:
            case 54:
                if (i12 != 0) {
                    return i7;
                }
                int iDecodeVarint64 = C3078h.decodeVarint64(bArr, i7, c3075g);
                unsafe.putObject(obj, j, Long.valueOf(c3075g.long1));
                unsafe.putInt(obj, j9, i11);
                return iDecodeVarint64;
            case 55:
            case 62:
                if (i12 != 0) {
                    return i7;
                }
                int iDecodeVarint32 = C3078h.decodeVarint32(bArr, i7, c3075g);
                unsafe.putObject(obj, j, Integer.valueOf(c3075g.int1));
                unsafe.putInt(obj, j9, i11);
                return iDecodeVarint32;
            case 56:
            case 65:
                if (i12 != 1) {
                    return i7;
                }
                unsafe.putObject(obj, j, Long.valueOf(C3078h.decodeFixed64(bArr, i7)));
                int i18 = i7 + 8;
                unsafe.putInt(obj, j9, i11);
                return i18;
            case 57:
            case 64:
                if (i12 != 5) {
                    return i7;
                }
                unsafe.putObject(obj, j, Integer.valueOf(C3078h.decodeFixed32(bArr, i7)));
                int i19 = i7 + 4;
                unsafe.putInt(obj, j9, i11);
                return i19;
            case 58:
                if (i12 != 0) {
                    return i7;
                }
                int iDecodeVarint642 = C3078h.decodeVarint64(bArr, i7, c3075g);
                unsafe.putObject(obj, j, Boolean.valueOf(c3075g.long1 != 0));
                unsafe.putInt(obj, j9, i11);
                return iDecodeVarint642;
            case 59:
                if (i12 != 2) {
                    return i7;
                }
                int iDecodeVarint322 = C3078h.decodeVarint32(bArr, i7, c3075g);
                int i20 = c3075g.int1;
                if (i20 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i13 & 536870912) != 0 && !p2.isValidUtf8(bArr, iDecodeVarint322, iDecodeVarint322 + i20)) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    unsafe.putObject(obj, j, new String(bArr, iDecodeVarint322, i20, Internal.UTF_8));
                    iDecodeVarint322 += i20;
                }
                unsafe.putInt(obj, j9, i11);
                return iDecodeVarint322;
            case 60:
                if (i12 != 2) {
                    return i7;
                }
                Object objMutableOneofMessageFieldForMerge = mutableOneofMessageFieldForMerge(obj, i11, i15);
                int iMergeMessageField = C3078h.mergeMessageField(objMutableOneofMessageFieldForMerge, getMessageFieldSchema(i15), bArr, i7, i9, c3075g);
                storeOneofMessageField(obj, i11, i15, objMutableOneofMessageFieldForMerge);
                return iMergeMessageField;
            case 61:
                if (i12 != 2) {
                    return i7;
                }
                int iDecodeBytes = C3078h.decodeBytes(bArr, i7, c3075g);
                unsafe.putObject(obj, j, c3075g.object1);
                unsafe.putInt(obj, j9, i11);
                return iDecodeBytes;
            case 63:
                if (i12 != 0) {
                    return i7;
                }
                int iDecodeVarint323 = C3078h.decodeVarint32(bArr, i7, c3075g);
                int i21 = c3075g.int1;
                Internal.EnumVerifier enumFieldVerifier = getEnumFieldVerifier(i15);
                if (enumFieldVerifier == null || enumFieldVerifier.isInRange(i21)) {
                    unsafe.putObject(obj, j, Integer.valueOf(i21));
                    unsafe.putInt(obj, j9, i11);
                } else {
                    getMutableUnknownFields(obj).storeField(i10, Long.valueOf(i21));
                }
                return iDecodeVarint323;
            case 66:
                if (i12 != 0) {
                    return i7;
                }
                int iDecodeVarint324 = C3078h.decodeVarint32(bArr, i7, c3075g);
                unsafe.putObject(obj, j, Integer.valueOf(CodedInputStream.decodeZigZag32(c3075g.int1)));
                unsafe.putInt(obj, j9, i11);
                return iDecodeVarint324;
            case 67:
                if (i12 != 0) {
                    return i7;
                }
                int iDecodeVarint643 = C3078h.decodeVarint64(bArr, i7, c3075g);
                unsafe.putObject(obj, j, Long.valueOf(CodedInputStream.decodeZigZag64(c3075g.long1)));
                unsafe.putInt(obj, j9, i11);
                return iDecodeVarint643;
            case 68:
                if (i12 != 3) {
                    return i7;
                }
                Object objMutableOneofMessageFieldForMerge2 = mutableOneofMessageFieldForMerge(obj, i11, i15);
                int iMergeGroupField = C3078h.mergeGroupField(objMutableOneofMessageFieldForMerge2, getMessageFieldSchema(i15), bArr, i7, i9, (i10 & (-8)) | 4, c3075g);
                storeOneofMessageField(obj, i11, i15, objMutableOneofMessageFieldForMerge2);
                return iMergeGroupField;
            default:
                return i7;
        }
    }

    private int parseRepeatedField(Object obj, byte[] bArr, int i7, int i9, int i10, int i11, int i12, int i13, long j, int i14, long j9, C3075g c3075g) throws IOException {
        int iDecodeVarint32List;
        Unsafe unsafe = UNSAFE;
        Internal.ProtobufList protobufListMutableCopyWithCapacity2 = (Internal.ProtobufList) unsafe.getObject(obj, j9);
        if (!protobufListMutableCopyWithCapacity2.isModifiable()) {
            int size = protobufListMutableCopyWithCapacity2.size();
            protobufListMutableCopyWithCapacity2 = protobufListMutableCopyWithCapacity2.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
            unsafe.putObject(obj, j9, protobufListMutableCopyWithCapacity2);
        }
        switch (i14) {
            case 18:
            case 35:
                return i12 == 2 ? C3078h.decodePackedDoubleList(bArr, i7, protobufListMutableCopyWithCapacity2, c3075g) : i12 == 1 ? C3078h.decodeDoubleList(i10, bArr, i7, i9, protobufListMutableCopyWithCapacity2, c3075g) : i7;
            case 19:
            case 36:
                return i12 == 2 ? C3078h.decodePackedFloatList(bArr, i7, protobufListMutableCopyWithCapacity2, c3075g) : i12 == 5 ? C3078h.decodeFloatList(i10, bArr, i7, i9, protobufListMutableCopyWithCapacity2, c3075g) : i7;
            case 20:
            case 21:
            case 37:
            case 38:
                return i12 == 2 ? C3078h.decodePackedVarint64List(bArr, i7, protobufListMutableCopyWithCapacity2, c3075g) : i12 == 0 ? C3078h.decodeVarint64List(i10, bArr, i7, i9, protobufListMutableCopyWithCapacity2, c3075g) : i7;
            case 22:
            case 29:
            case 39:
            case 43:
                return i12 == 2 ? C3078h.decodePackedVarint32List(bArr, i7, protobufListMutableCopyWithCapacity2, c3075g) : i12 == 0 ? C3078h.decodeVarint32List(i10, bArr, i7, i9, protobufListMutableCopyWithCapacity2, c3075g) : i7;
            case 23:
            case 32:
            case 40:
            case 46:
                return i12 == 2 ? C3078h.decodePackedFixed64List(bArr, i7, protobufListMutableCopyWithCapacity2, c3075g) : i12 == 1 ? C3078h.decodeFixed64List(i10, bArr, i7, i9, protobufListMutableCopyWithCapacity2, c3075g) : i7;
            case 24:
            case 31:
            case 41:
            case 45:
                return i12 == 2 ? C3078h.decodePackedFixed32List(bArr, i7, protobufListMutableCopyWithCapacity2, c3075g) : i12 == 5 ? C3078h.decodeFixed32List(i10, bArr, i7, i9, protobufListMutableCopyWithCapacity2, c3075g) : i7;
            case 25:
            case 42:
                return i12 == 2 ? C3078h.decodePackedBoolList(bArr, i7, protobufListMutableCopyWithCapacity2, c3075g) : i12 == 0 ? C3078h.decodeBoolList(i10, bArr, i7, i9, protobufListMutableCopyWithCapacity2, c3075g) : i7;
            case 26:
                return i12 == 2 ? (j & 536870912) == 0 ? C3078h.decodeStringList(i10, bArr, i7, i9, protobufListMutableCopyWithCapacity2, c3075g) : C3078h.decodeStringListRequireUtf8(i10, bArr, i7, i9, protobufListMutableCopyWithCapacity2, c3075g) : i7;
            case 27:
                return i12 == 2 ? C3078h.decodeMessageList(getMessageFieldSchema(i13), i10, bArr, i7, i9, protobufListMutableCopyWithCapacity2, c3075g) : i7;
            case 28:
                return i12 == 2 ? C3078h.decodeBytesList(i10, bArr, i7, i9, protobufListMutableCopyWithCapacity2, c3075g) : i7;
            case 30:
            case 44:
                if (i12 == 2) {
                    iDecodeVarint32List = C3078h.decodePackedVarint32List(bArr, i7, protobufListMutableCopyWithCapacity2, c3075g);
                } else {
                    if (i12 != 0) {
                        return i7;
                    }
                    iDecodeVarint32List = C3078h.decodeVarint32List(i10, bArr, i7, i9, protobufListMutableCopyWithCapacity2, c3075g);
                }
                A1.filterUnknownEnumList(obj, i11, protobufListMutableCopyWithCapacity2, getEnumFieldVerifier(i13), (Object) null, this.unknownFieldSchema);
                return iDecodeVarint32List;
            case 33:
            case 47:
                return i12 == 2 ? C3078h.decodePackedSInt32List(bArr, i7, protobufListMutableCopyWithCapacity2, c3075g) : i12 == 0 ? C3078h.decodeSInt32List(i10, bArr, i7, i9, protobufListMutableCopyWithCapacity2, c3075g) : i7;
            case 34:
            case 48:
                return i12 == 2 ? C3078h.decodePackedSInt64List(bArr, i7, protobufListMutableCopyWithCapacity2, c3075g) : i12 == 0 ? C3078h.decodeSInt64List(i10, bArr, i7, i9, protobufListMutableCopyWithCapacity2, c3075g) : i7;
            case 49:
                return i12 == 3 ? C3078h.decodeGroupList(getMessageFieldSchema(i13), i10, bArr, i7, i9, protobufListMutableCopyWithCapacity2, c3075g) : i7;
            default:
                return i7;
        }
    }

    private int positionForFieldNumber(int i7) {
        if (i7 < this.minFieldNumber || i7 > this.maxFieldNumber) {
            return -1;
        }
        return slowPositionForFieldNumber(i7, 0);
    }

    private int presenceMaskAndOffsetAt(int i7) {
        return this.buffer[i7 + 2];
    }

    private <E> void readGroupList(Object obj, long j, InterfaceC3112s1 interfaceC3112s1, InterfaceC3130y1 interfaceC3130y1, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        ((D) interfaceC3112s1).readGroupList(this.listFieldSchema.mutableListAt(obj, j), interfaceC3130y1, extensionRegistryLite);
    }

    private <E> void readMessageList(Object obj, int i7, InterfaceC3112s1 interfaceC3112s1, InterfaceC3130y1 interfaceC3130y1, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        D d9 = (D) interfaceC3112s1;
        d9.readMessageList(this.listFieldSchema.mutableListAt(obj, offset(i7)), interfaceC3130y1, extensionRegistryLite);
    }

    private void readString(Object obj, int i7, InterfaceC3112s1 interfaceC3112s1) throws IOException {
        if (isEnforceUtf8(i7)) {
            j2.putObject(obj, offset(i7), ((D) interfaceC3112s1).readStringRequireUtf8());
        } else if (this.lite) {
            j2.putObject(obj, offset(i7), ((D) interfaceC3112s1).readString());
        } else {
            j2.putObject(obj, offset(i7), ((D) interfaceC3112s1).readBytes());
        }
    }

    private void readStringList(Object obj, int i7, InterfaceC3112s1 interfaceC3112s1) throws IOException {
        if (isEnforceUtf8(i7)) {
            ((D) interfaceC3112s1).readStringListRequireUtf8(this.listFieldSchema.mutableListAt(obj, offset(i7)));
        } else {
            ((D) interfaceC3112s1).readStringList(this.listFieldSchema.mutableListAt(obj, offset(i7)));
        }
    }

    private static java.lang.reflect.Field reflectField(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            java.lang.reflect.Field[] declaredFields = cls.getDeclaredFields();
            for (java.lang.reflect.Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("Field ", str, " for ");
            Z1.a.x(cls, sbK, " not found. Known fields are ");
            sbK.append(Arrays.toString(declaredFields));
            throw new RuntimeException(sbK.toString());
        }
    }

    private void setFieldPresent(Object obj, int i7) {
        int iPresenceMaskAndOffsetAt = presenceMaskAndOffsetAt(i7);
        long j = 1048575 & iPresenceMaskAndOffsetAt;
        if (j == 1048575) {
            return;
        }
        j2.putInt(obj, j, (1 << (iPresenceMaskAndOffsetAt >>> 20)) | j2.getInt(obj, j));
    }

    private void setOneofPresent(Object obj, int i7, int i9) {
        j2.putInt(obj, presenceMaskAndOffsetAt(i9) & 1048575, i7);
    }

    private int slowPositionForFieldNumber(int i7, int i9) {
        int length = (this.buffer.length / 3) - 1;
        while (i9 <= length) {
            int i10 = (length + i9) >>> 1;
            int i11 = i10 * 3;
            int iNumberAt = numberAt(i11);
            if (i7 == iNumberAt) {
                return i11;
            }
            if (i7 < iNumberAt) {
                length = i10 - 1;
            } else {
                i9 = i10 + 1;
            }
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void storeFieldData(com.google.protobuf.C3082i0 r8, int[] r9, int r10, java.lang.Object[] r11) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C3062b1.storeFieldData(com.google.protobuf.i0, int[], int, java.lang.Object[]):void");
    }

    private void storeMessageField(Object obj, int i7, Object obj2) {
        UNSAFE.putObject(obj, offset(typeAndOffsetAt(i7)), obj2);
        setFieldPresent(obj, i7);
    }

    private void storeOneofMessageField(Object obj, int i7, int i9, Object obj2) {
        UNSAFE.putObject(obj, offset(typeAndOffsetAt(i9)), obj2);
        setOneofPresent(obj, i7, i9);
    }

    private static int type(int i7) {
        return (i7 & FIELD_TYPE_MASK) >>> 20;
    }

    private int typeAndOffsetAt(int i7) {
        return this.buffer[i7 + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void writeFieldsInAscendingOrder(java.lang.Object r22, com.google.protobuf.A2 r23) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1850
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C3062b1.writeFieldsInAscendingOrder(java.lang.Object, com.google.protobuf.A2):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void writeFieldsInDescendingOrder(java.lang.Object r11, com.google.protobuf.A2 r12) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1690
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C3062b1.writeFieldsInDescendingOrder(java.lang.Object, com.google.protobuf.A2):void");
    }

    private <K, V> void writeMapHelper(A2 a22, int i7, Object obj, int i9) throws IOException {
        if (obj != null) {
            N n10 = (N) a22;
            n10.writeMap(i7, ((V0) this.mapFieldSchema).forMapMetadata(getMapFieldDefaultEntry(i9)), ((V0) this.mapFieldSchema).forMapData(obj));
        }
    }

    private void writeString(int i7, Object obj, A2 a22) throws IOException {
        if (obj instanceof String) {
            ((N) a22).writeString(i7, (String) obj);
        } else {
            ((N) a22).writeBytes(i7, (ByteString) obj);
        }
    }

    private <UT, UB> void writeUnknownInMessageTo(AbstractC3059a2 abstractC3059a2, Object obj, A2 a22) throws IOException {
        abstractC3059a2.writeTo(abstractC3059a2.getFromMessage(obj), a22);
    }

    @Override // com.google.protobuf.InterfaceC3130y1
    public boolean equals(Object obj, Object obj2) {
        int length = this.buffer.length;
        for (int i7 = 0; i7 < length; i7 += 3) {
            if (!equals(obj, obj2, i7)) {
                return false;
            }
        }
        if (!this.unknownFieldSchema.getFromMessage(obj).equals(this.unknownFieldSchema.getFromMessage(obj2))) {
            return false;
        }
        if (this.hasExtensions) {
            return this.extensionSchema.getExtensions(obj).equals(this.extensionSchema.getExtensions(obj2));
        }
        return true;
    }

    public int getSchemaSize() {
        return this.buffer.length * 3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.protobuf.InterfaceC3130y1
    public int getSerializedSize(Object obj) {
        int i7;
        int i9;
        int i10;
        int iComputeDoubleSize;
        int iComputeBoolSize;
        int iComputeBytesSize;
        int iComputeSFixed32Size;
        boolean z3;
        int iComputeSizeFixed32List;
        int iComputeSizeFixed64ListNoTag;
        int iComputeTagSize;
        int iComputeUInt32SizeNoTag;
        Unsafe unsafe = UNSAFE;
        int i11 = 1048575;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (i14 < this.buffer.length) {
            int iTypeAndOffsetAt = typeAndOffsetAt(i14);
            int iType = type(iTypeAndOffsetAt);
            int iNumberAt = numberAt(i14);
            int i16 = this.buffer[i14 + 2];
            int i17 = i16 & i11;
            if (iType <= 17) {
                if (i17 != i12) {
                    i13 = i17 == i11 ? 0 : unsafe.getInt(obj, i17);
                    i12 = i17;
                }
                i7 = i12;
                i9 = i13;
                i10 = 1 << (i16 >>> 20);
            } else {
                i7 = i12;
                i9 = i13;
                i10 = 0;
            }
            long jOffset = offset(iTypeAndOffsetAt);
            if (iType < FieldType.DOUBLE_LIST_PACKED.id() || iType > FieldType.SINT64_LIST_PACKED.id()) {
                i17 = 0;
            }
            switch (iType) {
                case 0:
                    if (isFieldPresent(obj, i14, i7, i9, i10)) {
                        iComputeDoubleSize = CodedOutputStream.computeDoubleSize(iNumberAt, 0.0d);
                        i15 += iComputeDoubleSize;
                    }
                    break;
                case 1:
                    if (isFieldPresent(obj, i14, i7, i9, i10)) {
                        iComputeDoubleSize = CodedOutputStream.computeFloatSize(iNumberAt, 0.0f);
                        i15 += iComputeDoubleSize;
                    }
                    break;
                case 2:
                    if (isFieldPresent(obj, i14, i7, i9, i10)) {
                        iComputeDoubleSize = CodedOutputStream.computeInt64Size(iNumberAt, unsafe.getLong(obj, jOffset));
                        i15 += iComputeDoubleSize;
                    }
                    break;
                case 3:
                    if (isFieldPresent(obj, i14, i7, i9, i10)) {
                        iComputeDoubleSize = CodedOutputStream.computeUInt64Size(iNumberAt, unsafe.getLong(obj, jOffset));
                        i15 += iComputeDoubleSize;
                    }
                    break;
                case 4:
                    if (isFieldPresent(obj, i14, i7, i9, i10)) {
                        iComputeDoubleSize = CodedOutputStream.computeInt32Size(iNumberAt, unsafe.getInt(obj, jOffset));
                        i15 += iComputeDoubleSize;
                    }
                    break;
                case 5:
                    if (isFieldPresent(obj, i14, i7, i9, i10)) {
                        iComputeDoubleSize = CodedOutputStream.computeFixed64Size(iNumberAt, 0L);
                        i15 += iComputeDoubleSize;
                    }
                    break;
                case 6:
                    if (isFieldPresent(obj, i14, i7, i9, i10)) {
                        iComputeDoubleSize = CodedOutputStream.computeFixed32Size(iNumberAt, 0);
                        i15 += iComputeDoubleSize;
                    }
                    break;
                case 7:
                    if (isFieldPresent(obj, i14, i7, i9, i10)) {
                        iComputeBoolSize = CodedOutputStream.computeBoolSize(iNumberAt, true);
                        i15 += iComputeBoolSize;
                    }
                    break;
                case 8:
                    if (isFieldPresent(obj, i14, i7, i9, i10)) {
                        Object object = unsafe.getObject(obj, jOffset);
                        iComputeBytesSize = object instanceof ByteString ? CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) object) : CodedOutputStream.computeStringSize(iNumberAt, (String) object);
                        i15 = iComputeBytesSize + i15;
                    }
                    break;
                case 9:
                    if (isFieldPresent(obj, i14, i7, i9, i10)) {
                        iComputeBoolSize = A1.computeSizeMessage(iNumberAt, unsafe.getObject(obj, jOffset), getMessageFieldSchema(i14));
                        i15 += iComputeBoolSize;
                    }
                    break;
                case 10:
                    if (isFieldPresent(obj, i14, i7, i9, i10)) {
                        iComputeBoolSize = CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) unsafe.getObject(obj, jOffset));
                        i15 += iComputeBoolSize;
                    }
                    break;
                case 11:
                    if (isFieldPresent(obj, i14, i7, i9, i10)) {
                        iComputeBoolSize = CodedOutputStream.computeUInt32Size(iNumberAt, unsafe.getInt(obj, jOffset));
                        i15 += iComputeBoolSize;
                    }
                    break;
                case 12:
                    if (isFieldPresent(obj, i14, i7, i9, i10)) {
                        iComputeBoolSize = CodedOutputStream.computeEnumSize(iNumberAt, unsafe.getInt(obj, jOffset));
                        i15 += iComputeBoolSize;
                    }
                    break;
                case 13:
                    if (isFieldPresent(obj, i14, i7, i9, i10)) {
                        iComputeSFixed32Size = CodedOutputStream.computeSFixed32Size(iNumberAt, 0);
                        i15 += iComputeSFixed32Size;
                    }
                    break;
                case 14:
                    if (isFieldPresent(obj, i14, i7, i9, i10)) {
                        iComputeBoolSize = CodedOutputStream.computeSFixed64Size(iNumberAt, 0L);
                        i15 += iComputeBoolSize;
                    }
                    break;
                case 15:
                    if (isFieldPresent(obj, i14, i7, i9, i10)) {
                        iComputeBoolSize = CodedOutputStream.computeSInt32Size(iNumberAt, unsafe.getInt(obj, jOffset));
                        i15 += iComputeBoolSize;
                    }
                    break;
                case 16:
                    if (isFieldPresent(obj, i14, i7, i9, i10)) {
                        iComputeBoolSize = CodedOutputStream.computeSInt64Size(iNumberAt, unsafe.getLong(obj, jOffset));
                        i15 += iComputeBoolSize;
                    }
                    break;
                case 17:
                    if (isFieldPresent(obj, i14, i7, i9, i10)) {
                        iComputeBoolSize = CodedOutputStream.computeGroupSize(iNumberAt, (MessageLite) unsafe.getObject(obj, jOffset), getMessageFieldSchema(i14));
                        i15 += iComputeBoolSize;
                    }
                    break;
                case 18:
                    iComputeBoolSize = A1.computeSizeFixed64List(iNumberAt, (List) unsafe.getObject(obj, jOffset), false);
                    i15 += iComputeBoolSize;
                    break;
                case 19:
                    z3 = false;
                    iComputeSizeFixed32List = A1.computeSizeFixed32List(iNumberAt, (List) unsafe.getObject(obj, jOffset), false);
                    i15 += iComputeSizeFixed32List;
                    break;
                case 20:
                    z3 = false;
                    iComputeSizeFixed32List = A1.computeSizeInt64List(iNumberAt, (List) unsafe.getObject(obj, jOffset), false);
                    i15 += iComputeSizeFixed32List;
                    break;
                case 21:
                    z3 = false;
                    iComputeSizeFixed32List = A1.computeSizeUInt64List(iNumberAt, (List) unsafe.getObject(obj, jOffset), false);
                    i15 += iComputeSizeFixed32List;
                    break;
                case 22:
                    z3 = false;
                    iComputeSizeFixed32List = A1.computeSizeInt32List(iNumberAt, (List) unsafe.getObject(obj, jOffset), false);
                    i15 += iComputeSizeFixed32List;
                    break;
                case 23:
                    z3 = false;
                    iComputeSizeFixed32List = A1.computeSizeFixed64List(iNumberAt, (List) unsafe.getObject(obj, jOffset), false);
                    i15 += iComputeSizeFixed32List;
                    break;
                case 24:
                    z3 = false;
                    iComputeSizeFixed32List = A1.computeSizeFixed32List(iNumberAt, (List) unsafe.getObject(obj, jOffset), false);
                    i15 += iComputeSizeFixed32List;
                    break;
                case 25:
                    z3 = false;
                    iComputeSizeFixed32List = A1.computeSizeBoolList(iNumberAt, (List) unsafe.getObject(obj, jOffset), false);
                    i15 += iComputeSizeFixed32List;
                    break;
                case 26:
                    iComputeBoolSize = A1.computeSizeStringList(iNumberAt, (List) unsafe.getObject(obj, jOffset));
                    i15 += iComputeBoolSize;
                    break;
                case 27:
                    iComputeBoolSize = A1.computeSizeMessageList(iNumberAt, (List) unsafe.getObject(obj, jOffset), getMessageFieldSchema(i14));
                    i15 += iComputeBoolSize;
                    break;
                case 28:
                    iComputeBoolSize = A1.computeSizeByteStringList(iNumberAt, (List) unsafe.getObject(obj, jOffset));
                    i15 += iComputeBoolSize;
                    break;
                case 29:
                    iComputeBoolSize = A1.computeSizeUInt32List(iNumberAt, (List) unsafe.getObject(obj, jOffset), false);
                    i15 += iComputeBoolSize;
                    break;
                case 30:
                    z3 = false;
                    iComputeSizeFixed32List = A1.computeSizeEnumList(iNumberAt, (List) unsafe.getObject(obj, jOffset), false);
                    i15 += iComputeSizeFixed32List;
                    break;
                case 31:
                    z3 = false;
                    iComputeSizeFixed32List = A1.computeSizeFixed32List(iNumberAt, (List) unsafe.getObject(obj, jOffset), false);
                    i15 += iComputeSizeFixed32List;
                    break;
                case 32:
                    z3 = false;
                    iComputeSizeFixed32List = A1.computeSizeFixed64List(iNumberAt, (List) unsafe.getObject(obj, jOffset), false);
                    i15 += iComputeSizeFixed32List;
                    break;
                case 33:
                    z3 = false;
                    iComputeSizeFixed32List = A1.computeSizeSInt32List(iNumberAt, (List) unsafe.getObject(obj, jOffset), false);
                    i15 += iComputeSizeFixed32List;
                    break;
                case 34:
                    z3 = false;
                    iComputeSizeFixed32List = A1.computeSizeSInt64List(iNumberAt, (List) unsafe.getObject(obj, jOffset), false);
                    i15 += iComputeSizeFixed32List;
                    break;
                case 35:
                    iComputeSizeFixed64ListNoTag = A1.computeSizeFixed64ListNoTag((List) unsafe.getObject(obj, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i17, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        i15 += iComputeUInt32SizeNoTag + iComputeTagSize + iComputeSizeFixed64ListNoTag;
                    }
                    break;
                case 36:
                    iComputeSizeFixed64ListNoTag = A1.computeSizeFixed32ListNoTag((List) unsafe.getObject(obj, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i17, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        i15 += iComputeUInt32SizeNoTag + iComputeTagSize + iComputeSizeFixed64ListNoTag;
                    }
                    break;
                case 37:
                    iComputeSizeFixed64ListNoTag = A1.computeSizeInt64ListNoTag((List) unsafe.getObject(obj, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i17, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        i15 += iComputeUInt32SizeNoTag + iComputeTagSize + iComputeSizeFixed64ListNoTag;
                    }
                    break;
                case 38:
                    iComputeSizeFixed64ListNoTag = A1.computeSizeUInt64ListNoTag((List) unsafe.getObject(obj, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i17, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        i15 += iComputeUInt32SizeNoTag + iComputeTagSize + iComputeSizeFixed64ListNoTag;
                    }
                    break;
                case 39:
                    iComputeSizeFixed64ListNoTag = A1.computeSizeInt32ListNoTag((List) unsafe.getObject(obj, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i17, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        i15 += iComputeUInt32SizeNoTag + iComputeTagSize + iComputeSizeFixed64ListNoTag;
                    }
                    break;
                case 40:
                    iComputeSizeFixed64ListNoTag = A1.computeSizeFixed64ListNoTag((List) unsafe.getObject(obj, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i17, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        i15 += iComputeUInt32SizeNoTag + iComputeTagSize + iComputeSizeFixed64ListNoTag;
                    }
                    break;
                case 41:
                    iComputeSizeFixed64ListNoTag = A1.computeSizeFixed32ListNoTag((List) unsafe.getObject(obj, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i17, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        i15 += iComputeUInt32SizeNoTag + iComputeTagSize + iComputeSizeFixed64ListNoTag;
                    }
                    break;
                case 42:
                    iComputeSizeFixed64ListNoTag = A1.computeSizeBoolListNoTag((List) unsafe.getObject(obj, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i17, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        i15 += iComputeUInt32SizeNoTag + iComputeTagSize + iComputeSizeFixed64ListNoTag;
                    }
                    break;
                case 43:
                    iComputeSizeFixed64ListNoTag = A1.computeSizeUInt32ListNoTag((List) unsafe.getObject(obj, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i17, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        i15 += iComputeUInt32SizeNoTag + iComputeTagSize + iComputeSizeFixed64ListNoTag;
                    }
                    break;
                case 44:
                    iComputeSizeFixed64ListNoTag = A1.computeSizeEnumListNoTag((List) unsafe.getObject(obj, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i17, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        i15 += iComputeUInt32SizeNoTag + iComputeTagSize + iComputeSizeFixed64ListNoTag;
                    }
                    break;
                case 45:
                    iComputeSizeFixed64ListNoTag = A1.computeSizeFixed32ListNoTag((List) unsafe.getObject(obj, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i17, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        i15 += iComputeUInt32SizeNoTag + iComputeTagSize + iComputeSizeFixed64ListNoTag;
                    }
                    break;
                case 46:
                    iComputeSizeFixed64ListNoTag = A1.computeSizeFixed64ListNoTag((List) unsafe.getObject(obj, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i17, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        i15 += iComputeUInt32SizeNoTag + iComputeTagSize + iComputeSizeFixed64ListNoTag;
                    }
                    break;
                case 47:
                    iComputeSizeFixed64ListNoTag = A1.computeSizeSInt32ListNoTag((List) unsafe.getObject(obj, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i17, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        i15 += iComputeUInt32SizeNoTag + iComputeTagSize + iComputeSizeFixed64ListNoTag;
                    }
                    break;
                case 48:
                    iComputeSizeFixed64ListNoTag = A1.computeSizeSInt64ListNoTag((List) unsafe.getObject(obj, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i17, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        i15 += iComputeUInt32SizeNoTag + iComputeTagSize + iComputeSizeFixed64ListNoTag;
                    }
                    break;
                case 49:
                    iComputeBoolSize = A1.computeSizeGroupList(iNumberAt, (List) unsafe.getObject(obj, jOffset), getMessageFieldSchema(i14));
                    i15 += iComputeBoolSize;
                    break;
                case 50:
                    iComputeBoolSize = ((V0) this.mapFieldSchema).getSerializedSize(iNumberAt, unsafe.getObject(obj, jOffset), getMapFieldDefaultEntry(i14));
                    i15 += iComputeBoolSize;
                    break;
                case 51:
                    if (isOneofPresent(obj, iNumberAt, i14)) {
                        iComputeBoolSize = CodedOutputStream.computeDoubleSize(iNumberAt, 0.0d);
                        i15 += iComputeBoolSize;
                    }
                    break;
                case 52:
                    if (isOneofPresent(obj, iNumberAt, i14)) {
                        iComputeBoolSize = CodedOutputStream.computeFloatSize(iNumberAt, 0.0f);
                        i15 += iComputeBoolSize;
                    }
                    break;
                case 53:
                    if (isOneofPresent(obj, iNumberAt, i14)) {
                        iComputeBoolSize = CodedOutputStream.computeInt64Size(iNumberAt, oneofLongAt(obj, jOffset));
                        i15 += iComputeBoolSize;
                    }
                    break;
                case 54:
                    if (isOneofPresent(obj, iNumberAt, i14)) {
                        iComputeBoolSize = CodedOutputStream.computeUInt64Size(iNumberAt, oneofLongAt(obj, jOffset));
                        i15 += iComputeBoolSize;
                    }
                    break;
                case 55:
                    if (isOneofPresent(obj, iNumberAt, i14)) {
                        iComputeBoolSize = CodedOutputStream.computeInt32Size(iNumberAt, oneofIntAt(obj, jOffset));
                        i15 += iComputeBoolSize;
                    }
                    break;
                case 56:
                    if (isOneofPresent(obj, iNumberAt, i14)) {
                        iComputeBoolSize = CodedOutputStream.computeFixed64Size(iNumberAt, 0L);
                        i15 += iComputeBoolSize;
                    }
                    break;
                case 57:
                    if (isOneofPresent(obj, iNumberAt, i14)) {
                        iComputeSFixed32Size = CodedOutputStream.computeFixed32Size(iNumberAt, 0);
                        i15 += iComputeSFixed32Size;
                    }
                    break;
                case 58:
                    if (isOneofPresent(obj, iNumberAt, i14)) {
                        iComputeBoolSize = CodedOutputStream.computeBoolSize(iNumberAt, true);
                        i15 += iComputeBoolSize;
                    }
                    break;
                case 59:
                    if (isOneofPresent(obj, iNumberAt, i14)) {
                        Object object2 = unsafe.getObject(obj, jOffset);
                        iComputeBytesSize = object2 instanceof ByteString ? CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) object2) : CodedOutputStream.computeStringSize(iNumberAt, (String) object2);
                        i15 = iComputeBytesSize + i15;
                    }
                    break;
                case 60:
                    if (isOneofPresent(obj, iNumberAt, i14)) {
                        iComputeBoolSize = A1.computeSizeMessage(iNumberAt, unsafe.getObject(obj, jOffset), getMessageFieldSchema(i14));
                        i15 += iComputeBoolSize;
                    }
                    break;
                case 61:
                    if (isOneofPresent(obj, iNumberAt, i14)) {
                        iComputeBoolSize = CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) unsafe.getObject(obj, jOffset));
                        i15 += iComputeBoolSize;
                    }
                    break;
                case 62:
                    if (isOneofPresent(obj, iNumberAt, i14)) {
                        iComputeBoolSize = CodedOutputStream.computeUInt32Size(iNumberAt, oneofIntAt(obj, jOffset));
                        i15 += iComputeBoolSize;
                    }
                    break;
                case 63:
                    if (isOneofPresent(obj, iNumberAt, i14)) {
                        iComputeBoolSize = CodedOutputStream.computeEnumSize(iNumberAt, oneofIntAt(obj, jOffset));
                        i15 += iComputeBoolSize;
                    }
                    break;
                case 64:
                    if (isOneofPresent(obj, iNumberAt, i14)) {
                        iComputeSFixed32Size = CodedOutputStream.computeSFixed32Size(iNumberAt, 0);
                        i15 += iComputeSFixed32Size;
                    }
                    break;
                case 65:
                    if (isOneofPresent(obj, iNumberAt, i14)) {
                        iComputeBoolSize = CodedOutputStream.computeSFixed64Size(iNumberAt, 0L);
                        i15 += iComputeBoolSize;
                    }
                    break;
                case 66:
                    if (isOneofPresent(obj, iNumberAt, i14)) {
                        iComputeBoolSize = CodedOutputStream.computeSInt32Size(iNumberAt, oneofIntAt(obj, jOffset));
                        i15 += iComputeBoolSize;
                    }
                    break;
                case 67:
                    if (isOneofPresent(obj, iNumberAt, i14)) {
                        iComputeBoolSize = CodedOutputStream.computeSInt64Size(iNumberAt, oneofLongAt(obj, jOffset));
                        i15 += iComputeBoolSize;
                    }
                    break;
                case 68:
                    if (isOneofPresent(obj, iNumberAt, i14)) {
                        iComputeBoolSize = CodedOutputStream.computeGroupSize(iNumberAt, (MessageLite) unsafe.getObject(obj, jOffset), getMessageFieldSchema(i14));
                        i15 += iComputeBoolSize;
                    }
                    break;
            }
            i14 += 3;
            i12 = i7;
            i13 = i9;
            i11 = 1048575;
        }
        int unknownFieldsSerializedSize = i15 + getUnknownFieldsSerializedSize(this.unknownFieldSchema, obj);
        return this.hasExtensions ? unknownFieldsSerializedSize + this.extensionSchema.getExtensions(obj).getSerializedSize() : unknownFieldsSerializedSize;
    }

    @Override // com.google.protobuf.InterfaceC3130y1
    public int hashCode(Object obj) {
        int i7;
        int iHashLong;
        int i9;
        int iOneofIntAt;
        int length = this.buffer.length;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11 += 3) {
            int iTypeAndOffsetAt = typeAndOffsetAt(i11);
            int iNumberAt = numberAt(i11);
            long jOffset = offset(iTypeAndOffsetAt);
            int iHashCode = 37;
            switch (type(iTypeAndOffsetAt)) {
                case 0:
                    i7 = i10 * 53;
                    iHashLong = Internal.hashLong(Double.doubleToLongBits(j2.getDouble(obj, jOffset)));
                    i10 = iHashLong + i7;
                    break;
                case 1:
                    i7 = i10 * 53;
                    iHashLong = Float.floatToIntBits(j2.getFloat(obj, jOffset));
                    i10 = iHashLong + i7;
                    break;
                case 2:
                    i7 = i10 * 53;
                    iHashLong = Internal.hashLong(j2.getLong(obj, jOffset));
                    i10 = iHashLong + i7;
                    break;
                case 3:
                    i7 = i10 * 53;
                    iHashLong = Internal.hashLong(j2.getLong(obj, jOffset));
                    i10 = iHashLong + i7;
                    break;
                case 4:
                    i7 = i10 * 53;
                    iHashLong = j2.getInt(obj, jOffset);
                    i10 = iHashLong + i7;
                    break;
                case 5:
                    i7 = i10 * 53;
                    iHashLong = Internal.hashLong(j2.getLong(obj, jOffset));
                    i10 = iHashLong + i7;
                    break;
                case 6:
                    i7 = i10 * 53;
                    iHashLong = j2.getInt(obj, jOffset);
                    i10 = iHashLong + i7;
                    break;
                case 7:
                    i7 = i10 * 53;
                    iHashLong = Internal.hashBoolean(j2.getBoolean(obj, jOffset));
                    i10 = iHashLong + i7;
                    break;
                case 8:
                    i7 = i10 * 53;
                    iHashLong = ((String) j2.getObject(obj, jOffset)).hashCode();
                    i10 = iHashLong + i7;
                    break;
                case 9:
                    Object object = j2.getObject(obj, jOffset);
                    if (object != null) {
                        iHashCode = object.hashCode();
                    }
                    i10 = (i10 * 53) + iHashCode;
                    break;
                case 10:
                    i7 = i10 * 53;
                    iHashLong = j2.getObject(obj, jOffset).hashCode();
                    i10 = iHashLong + i7;
                    break;
                case 11:
                    i7 = i10 * 53;
                    iHashLong = j2.getInt(obj, jOffset);
                    i10 = iHashLong + i7;
                    break;
                case 12:
                    i7 = i10 * 53;
                    iHashLong = j2.getInt(obj, jOffset);
                    i10 = iHashLong + i7;
                    break;
                case 13:
                    i7 = i10 * 53;
                    iHashLong = j2.getInt(obj, jOffset);
                    i10 = iHashLong + i7;
                    break;
                case 14:
                    i7 = i10 * 53;
                    iHashLong = Internal.hashLong(j2.getLong(obj, jOffset));
                    i10 = iHashLong + i7;
                    break;
                case 15:
                    i7 = i10 * 53;
                    iHashLong = j2.getInt(obj, jOffset);
                    i10 = iHashLong + i7;
                    break;
                case 16:
                    i7 = i10 * 53;
                    iHashLong = Internal.hashLong(j2.getLong(obj, jOffset));
                    i10 = iHashLong + i7;
                    break;
                case 17:
                    Object object2 = j2.getObject(obj, jOffset);
                    if (object2 != null) {
                        iHashCode = object2.hashCode();
                    }
                    i10 = (i10 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i7 = i10 * 53;
                    iHashLong = j2.getObject(obj, jOffset).hashCode();
                    i10 = iHashLong + i7;
                    break;
                case 50:
                    i7 = i10 * 53;
                    iHashLong = j2.getObject(obj, jOffset).hashCode();
                    i10 = iHashLong + i7;
                    break;
                case 51:
                    if (isOneofPresent(obj, iNumberAt, i11)) {
                        i7 = i10 * 53;
                        iHashLong = Internal.hashLong(Double.doubleToLongBits(oneofDoubleAt(obj, jOffset)));
                        i10 = iHashLong + i7;
                    }
                    break;
                case 52:
                    if (isOneofPresent(obj, iNumberAt, i11)) {
                        i7 = i10 * 53;
                        iHashLong = Float.floatToIntBits(oneofFloatAt(obj, jOffset));
                        i10 = iHashLong + i7;
                    }
                    break;
                case 53:
                    if (isOneofPresent(obj, iNumberAt, i11)) {
                        i7 = i10 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(obj, jOffset));
                        i10 = iHashLong + i7;
                    }
                    break;
                case 54:
                    if (isOneofPresent(obj, iNumberAt, i11)) {
                        i7 = i10 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(obj, jOffset));
                        i10 = iHashLong + i7;
                    }
                    break;
                case 55:
                    if (isOneofPresent(obj, iNumberAt, i11)) {
                        i9 = i10 * 53;
                        iOneofIntAt = oneofIntAt(obj, jOffset);
                        i10 = i9 + iOneofIntAt;
                    }
                    break;
                case 56:
                    if (isOneofPresent(obj, iNumberAt, i11)) {
                        i7 = i10 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(obj, jOffset));
                        i10 = iHashLong + i7;
                    }
                    break;
                case 57:
                    if (isOneofPresent(obj, iNumberAt, i11)) {
                        i9 = i10 * 53;
                        iOneofIntAt = oneofIntAt(obj, jOffset);
                        i10 = i9 + iOneofIntAt;
                    }
                    break;
                case 58:
                    if (isOneofPresent(obj, iNumberAt, i11)) {
                        i7 = i10 * 53;
                        iHashLong = Internal.hashBoolean(oneofBooleanAt(obj, jOffset));
                        i10 = iHashLong + i7;
                    }
                    break;
                case 59:
                    if (isOneofPresent(obj, iNumberAt, i11)) {
                        i7 = i10 * 53;
                        iHashLong = ((String) j2.getObject(obj, jOffset)).hashCode();
                        i10 = iHashLong + i7;
                    }
                    break;
                case 60:
                    if (isOneofPresent(obj, iNumberAt, i11)) {
                        i7 = i10 * 53;
                        iHashLong = j2.getObject(obj, jOffset).hashCode();
                        i10 = iHashLong + i7;
                    }
                    break;
                case 61:
                    if (isOneofPresent(obj, iNumberAt, i11)) {
                        i7 = i10 * 53;
                        iHashLong = j2.getObject(obj, jOffset).hashCode();
                        i10 = iHashLong + i7;
                    }
                    break;
                case 62:
                    if (isOneofPresent(obj, iNumberAt, i11)) {
                        i9 = i10 * 53;
                        iOneofIntAt = oneofIntAt(obj, jOffset);
                        i10 = i9 + iOneofIntAt;
                    }
                    break;
                case 63:
                    if (isOneofPresent(obj, iNumberAt, i11)) {
                        i9 = i10 * 53;
                        iOneofIntAt = oneofIntAt(obj, jOffset);
                        i10 = i9 + iOneofIntAt;
                    }
                    break;
                case 64:
                    if (isOneofPresent(obj, iNumberAt, i11)) {
                        i9 = i10 * 53;
                        iOneofIntAt = oneofIntAt(obj, jOffset);
                        i10 = i9 + iOneofIntAt;
                    }
                    break;
                case 65:
                    if (isOneofPresent(obj, iNumberAt, i11)) {
                        i7 = i10 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(obj, jOffset));
                        i10 = iHashLong + i7;
                    }
                    break;
                case 66:
                    if (isOneofPresent(obj, iNumberAt, i11)) {
                        i9 = i10 * 53;
                        iOneofIntAt = oneofIntAt(obj, jOffset);
                        i10 = i9 + iOneofIntAt;
                    }
                    break;
                case 67:
                    if (isOneofPresent(obj, iNumberAt, i11)) {
                        i7 = i10 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(obj, jOffset));
                        i10 = iHashLong + i7;
                    }
                    break;
                case 68:
                    if (isOneofPresent(obj, iNumberAt, i11)) {
                        i7 = i10 * 53;
                        iHashLong = j2.getObject(obj, jOffset).hashCode();
                        i10 = iHashLong + i7;
                    }
                    break;
            }
        }
        int iHashCode2 = this.unknownFieldSchema.getFromMessage(obj).hashCode() + (i10 * 53);
        return this.hasExtensions ? (iHashCode2 * 53) + this.extensionSchema.getExtensions(obj).hashCode() : iHashCode2;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0089  */
    @Override // com.google.protobuf.InterfaceC3130y1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean isInitialized(java.lang.Object r18) {
        /*
            r17 = this;
            r6 = r17
            r7 = r18
            r8 = 1048575(0xfffff, float:1.469367E-39)
            r9 = 0
            r0 = r8
            r1 = r9
            r10 = r1
        Lb:
            int r2 = r6.checkInitializedCount
            r3 = 1
            if (r10 >= r2) goto Lb1
            int[] r2 = r6.intArray
            r11 = r2[r10]
            int r12 = r6.numberAt(r11)
            int r13 = r6.typeAndOffsetAt(r11)
            int[] r2 = r6.buffer
            int r4 = r11 + 2
            r2 = r2[r4]
            r4 = r2 & r8
            int r2 = r2 >>> 20
            int r14 = r3 << r2
            if (r4 == r0) goto L37
            if (r4 == r8) goto L33
            sun.misc.Unsafe r0 = com.google.protobuf.C3062b1.UNSAFE
            long r1 = (long) r4
            int r1 = r0.getInt(r7, r1)
        L33:
            r16 = r1
            r15 = r4
            goto L3a
        L37:
            r15 = r0
            r16 = r1
        L3a:
            boolean r0 = isRequired(r13)
            if (r0 == 0) goto L50
            r0 = r17
            r1 = r18
            r2 = r11
            r3 = r15
            r4 = r16
            r5 = r14
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 != 0) goto L50
            return r9
        L50:
            int r0 = type(r13)
            r1 = 9
            if (r0 == r1) goto L90
            r1 = 17
            if (r0 == r1) goto L90
            r1 = 27
            if (r0 == r1) goto L89
            r1 = 60
            if (r0 == r1) goto L78
            r1 = 68
            if (r0 == r1) goto L78
            r1 = 49
            if (r0 == r1) goto L89
            r1 = 50
            if (r0 == r1) goto L71
            goto Laa
        L71:
            boolean r0 = r6.isMapInitialized(r7, r13, r11)
            if (r0 != 0) goto Laa
            return r9
        L78:
            boolean r0 = r6.isOneofPresent(r7, r12, r11)
            if (r0 == 0) goto Laa
            com.google.protobuf.y1 r0 = r6.getMessageFieldSchema(r11)
            boolean r0 = isInitialized(r7, r13, r0)
            if (r0 != 0) goto Laa
            return r9
        L89:
            boolean r0 = r6.isListInitialized(r7, r13, r11)
            if (r0 != 0) goto Laa
            return r9
        L90:
            r0 = r17
            r1 = r18
            r2 = r11
            r3 = r15
            r4 = r16
            r5 = r14
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 == 0) goto Laa
            com.google.protobuf.y1 r0 = r6.getMessageFieldSchema(r11)
            boolean r0 = isInitialized(r7, r13, r0)
            if (r0 != 0) goto Laa
            return r9
        Laa:
            int r10 = r10 + 1
            r0 = r15
            r1 = r16
            goto Lb
        Lb1:
            boolean r0 = r6.hasExtensions
            if (r0 == 0) goto Lc2
            com.google.protobuf.Y r0 = r6.extensionSchema
            com.google.protobuf.m0 r0 = r0.getExtensions(r7)
            boolean r0 = r0.isInitialized()
            if (r0 != 0) goto Lc2
            return r9
        Lc2:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C3062b1.isInitialized(java.lang.Object):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006b  */
    @Override // com.google.protobuf.InterfaceC3130y1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void makeImmutable(java.lang.Object r8) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C3062b1.makeImmutable(java.lang.Object):void");
    }

    @Override // com.google.protobuf.InterfaceC3130y1
    public void mergeFrom(Object obj, Object obj2) {
        checkMutable(obj);
        obj2.getClass();
        for (int i7 = 0; i7 < this.buffer.length; i7 += 3) {
            mergeSingleField(obj, obj2, i7);
        }
        A1.mergeUnknownFields(this.unknownFieldSchema, obj, obj2);
        if (this.hasExtensions) {
            A1.mergeExtensions(this.extensionSchema, obj, obj2);
        }
    }

    @Override // com.google.protobuf.InterfaceC3130y1
    public Object newInstance() {
        return ((C3077g1) this.newInstanceSchema).newInstance(this.defaultInstance);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:27:0x009a. Please report as an issue. */
    /* JADX WARN: Type update failed for variable: r27v0 'this'  ??, new type: com.google.protobuf.b1
    jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 11521. Try increasing type updates limit count.
    	at jadx.core.dex.visitors.typeinference.TypeUpdateInfo.requestUpdate(TypeUpdateInfo.java:37)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:224)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.suggestAllSameListener(TypeUpdate.java:513)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.arithListener(TypeUpdate.java:497)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.ifListener(TypeUpdate.java:640)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyInvokeTypes(TypeUpdate.java:381)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.invokeListener(TypeUpdate.java:364)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:86)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:72)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
     */
    public int parseMessage(Object obj, byte[] bArr, int i7, int i9, int i10, C3075g c3075g) throws IOException {
        Unsafe unsafe;
        int i11;
        C3062b1 c3062b1;
        int i12;
        int i13;
        int i14;
        int i15;
        Object obj2;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        byte[] bArr2;
        int i23;
        int i24;
        byte b8;
        byte[] bArr3;
        int iDecodeVarint64;
        int i25;
        int i26;
        C3062b1 c3062b12 = this;
        Object obj3 = obj;
        byte[] bArr4 = bArr;
        int i27 = i9;
        int i28 = i10;
        C3075g c3075g2 = c3075g;
        checkMutable(obj);
        Unsafe unsafe2 = UNSAFE;
        int iDecodeUnknownField = i7;
        int i29 = 0;
        int i30 = 0;
        int i31 = 0;
        int i32 = -1;
        int i33 = 1048575;
        while (true) {
            if (iDecodeUnknownField < i27) {
                int i34 = iDecodeUnknownField + 1;
                byte b10 = bArr4[iDecodeUnknownField];
                if (b10 < 0) {
                    int iDecodeVarint32 = C3078h.decodeVarint32(b10, bArr4, i34, c3075g2);
                    i16 = c3075g2.int1;
                    i34 = iDecodeVarint32;
                } else {
                    i16 = b10;
                }
                int i35 = i16 >>> 3;
                int i36 = i16 & 7;
                int iPositionForFieldNumber = i35 > i32 ? c3062b12.positionForFieldNumber(i35, i29 / 3) : c3062b12.positionForFieldNumber(i35);
                if (iPositionForFieldNumber == -1) {
                    i17 = i35;
                    i18 = i34;
                    i13 = i16;
                    i19 = i31;
                    i20 = i33;
                    unsafe = unsafe2;
                    i11 = i28;
                    i21 = 0;
                } else {
                    int i37 = c3062b12.buffer[iPositionForFieldNumber + 1];
                    int iType = type(i37);
                    long jOffset = offset(i37);
                    int i38 = i16;
                    if (iType <= 17) {
                        int i39 = c3062b12.buffer[iPositionForFieldNumber + 2];
                        int i40 = 1 << (i39 >>> 20);
                        int i41 = 1048575;
                        int i42 = i39 & 1048575;
                        if (i42 != i33) {
                            if (i33 != 1048575) {
                                unsafe2.putInt(obj3, i33, i31);
                                i41 = 1048575;
                            }
                            i20 = i42;
                            i22 = i42 == i41 ? 0 : unsafe2.getInt(obj3, i42);
                        } else {
                            i22 = i31;
                            i20 = i33;
                        }
                        switch (iType) {
                            case 0:
                                bArr2 = bArr;
                                i17 = i35;
                                i23 = iPositionForFieldNumber;
                                i24 = i38;
                                b8 = -1;
                                if (i36 == 1) {
                                    j2.putDouble(obj3, jOffset, C3078h.decodeDouble(bArr2, i34));
                                    iDecodeUnknownField = i34 + 8;
                                    i31 = i22 | i40;
                                    i28 = i10;
                                    i29 = i23;
                                    bArr4 = bArr2;
                                    i30 = i24;
                                    i33 = i20;
                                    i32 = i17;
                                    i27 = i9;
                                } else {
                                    i11 = i10;
                                    i18 = i34;
                                    i21 = i23;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i13 = i24;
                                }
                                break;
                            case 1:
                                bArr2 = bArr;
                                i17 = i35;
                                i23 = iPositionForFieldNumber;
                                i24 = i38;
                                b8 = -1;
                                if (i36 == 5) {
                                    j2.putFloat(obj3, jOffset, C3078h.decodeFloat(bArr2, i34));
                                    iDecodeUnknownField = i34 + 4;
                                    i31 = i22 | i40;
                                    i28 = i10;
                                    i29 = i23;
                                    bArr4 = bArr2;
                                    i30 = i24;
                                    i33 = i20;
                                    i32 = i17;
                                    i27 = i9;
                                } else {
                                    i11 = i10;
                                    i18 = i34;
                                    i21 = i23;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i13 = i24;
                                }
                                break;
                            case 2:
                            case 3:
                                bArr3 = bArr;
                                i17 = i35;
                                i23 = iPositionForFieldNumber;
                                i24 = i38;
                                b8 = -1;
                                if (i36 == 0) {
                                    iDecodeVarint64 = C3078h.decodeVarint64(bArr3, i34, c3075g2);
                                    unsafe2.putLong(obj, jOffset, c3075g2.long1);
                                    i31 = i22 | i40;
                                    i28 = i10;
                                    i29 = i23;
                                    bArr4 = bArr3;
                                    iDecodeUnknownField = iDecodeVarint64;
                                    i30 = i24;
                                    i33 = i20;
                                    i32 = i17;
                                    i27 = i9;
                                } else {
                                    i11 = i10;
                                    i18 = i34;
                                    i21 = i23;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i13 = i24;
                                }
                                break;
                            case 4:
                            case 11:
                                bArr2 = bArr;
                                i17 = i35;
                                i23 = iPositionForFieldNumber;
                                i24 = i38;
                                b8 = -1;
                                if (i36 == 0) {
                                    iDecodeUnknownField = C3078h.decodeVarint32(bArr2, i34, c3075g2);
                                    unsafe2.putInt(obj3, jOffset, c3075g2.int1);
                                    i31 = i22 | i40;
                                    i28 = i10;
                                    i29 = i23;
                                    bArr4 = bArr2;
                                    i30 = i24;
                                    i33 = i20;
                                    i32 = i17;
                                    i27 = i9;
                                } else {
                                    i11 = i10;
                                    i18 = i34;
                                    i21 = i23;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i13 = i24;
                                }
                                break;
                            case 5:
                            case 14:
                                bArr2 = bArr;
                                i17 = i35;
                                i23 = iPositionForFieldNumber;
                                i24 = i38;
                                b8 = -1;
                                if (i36 == 1) {
                                    unsafe2.putLong(obj, jOffset, C3078h.decodeFixed64(bArr2, i34));
                                    iDecodeUnknownField = i34 + 8;
                                    i31 = i22 | i40;
                                    i28 = i10;
                                    i29 = i23;
                                    bArr4 = bArr2;
                                    i30 = i24;
                                    i33 = i20;
                                    i32 = i17;
                                    i27 = i9;
                                } else {
                                    i11 = i10;
                                    i18 = i34;
                                    i21 = i23;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i13 = i24;
                                }
                                break;
                            case 6:
                            case 13:
                                bArr2 = bArr;
                                i17 = i35;
                                i23 = iPositionForFieldNumber;
                                i24 = i38;
                                b8 = -1;
                                if (i36 == 5) {
                                    unsafe2.putInt(obj3, jOffset, C3078h.decodeFixed32(bArr2, i34));
                                    iDecodeUnknownField = i34 + 4;
                                    i31 = i22 | i40;
                                    i28 = i10;
                                    i29 = i23;
                                    bArr4 = bArr2;
                                    i30 = i24;
                                    i33 = i20;
                                    i32 = i17;
                                    i27 = i9;
                                } else {
                                    i11 = i10;
                                    i18 = i34;
                                    i21 = i23;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i13 = i24;
                                }
                                break;
                            case 7:
                                bArr2 = bArr;
                                i17 = i35;
                                i23 = iPositionForFieldNumber;
                                i24 = i38;
                                b8 = -1;
                                if (i36 == 0) {
                                    iDecodeUnknownField = C3078h.decodeVarint64(bArr2, i34, c3075g2);
                                    j2.putBoolean(obj3, jOffset, c3075g2.long1 != 0);
                                    i31 = i22 | i40;
                                    i28 = i10;
                                    i29 = i23;
                                    bArr4 = bArr2;
                                    i30 = i24;
                                    i33 = i20;
                                    i32 = i17;
                                    i27 = i9;
                                } else {
                                    i11 = i10;
                                    i18 = i34;
                                    i21 = i23;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i13 = i24;
                                }
                                break;
                            case 8:
                                bArr2 = bArr;
                                i17 = i35;
                                i23 = iPositionForFieldNumber;
                                i24 = i38;
                                b8 = -1;
                                if (i36 == 2) {
                                    iDecodeUnknownField = isEnforceUtf8(i37) ? C3078h.decodeStringRequireUtf8(bArr2, i34, c3075g2) : C3078h.decodeString(bArr2, i34, c3075g2);
                                    unsafe2.putObject(obj3, jOffset, c3075g2.object1);
                                    i31 = i22 | i40;
                                    i28 = i10;
                                    i29 = i23;
                                    bArr4 = bArr2;
                                    i30 = i24;
                                    i33 = i20;
                                    i32 = i17;
                                    i27 = i9;
                                } else {
                                    i11 = i10;
                                    i18 = i34;
                                    i21 = i23;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i13 = i24;
                                }
                                break;
                            case 9:
                                bArr2 = bArr;
                                i17 = i35;
                                i23 = iPositionForFieldNumber;
                                i24 = i38;
                                b8 = -1;
                                if (i36 == 2) {
                                    Object objMutableMessageFieldForMerge = c3062b12.mutableMessageFieldForMerge(obj3, i23);
                                    iDecodeUnknownField = C3078h.mergeMessageField(objMutableMessageFieldForMerge, c3062b12.getMessageFieldSchema(i23), bArr, i34, i9, c3075g);
                                    c3062b12.storeMessageField(obj3, i23, objMutableMessageFieldForMerge);
                                    i31 = i22 | i40;
                                    i28 = i10;
                                    i29 = i23;
                                    bArr4 = bArr2;
                                    i30 = i24;
                                    i33 = i20;
                                    i32 = i17;
                                    i27 = i9;
                                } else {
                                    i11 = i10;
                                    i18 = i34;
                                    i21 = i23;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i13 = i24;
                                }
                                break;
                            case 10:
                                bArr2 = bArr;
                                i17 = i35;
                                i23 = iPositionForFieldNumber;
                                i24 = i38;
                                b8 = -1;
                                if (i36 == 2) {
                                    iDecodeUnknownField = C3078h.decodeBytes(bArr2, i34, c3075g2);
                                    unsafe2.putObject(obj3, jOffset, c3075g2.object1);
                                    i31 = i22 | i40;
                                    i28 = i10;
                                    i29 = i23;
                                    bArr4 = bArr2;
                                    i30 = i24;
                                    i33 = i20;
                                    i32 = i17;
                                    i27 = i9;
                                } else {
                                    i11 = i10;
                                    i18 = i34;
                                    i21 = i23;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i13 = i24;
                                }
                                break;
                            case 12:
                                bArr2 = bArr;
                                i17 = i35;
                                i23 = iPositionForFieldNumber;
                                i24 = i38;
                                b8 = -1;
                                if (i36 == 0) {
                                    iDecodeUnknownField = C3078h.decodeVarint32(bArr2, i34, c3075g2);
                                    int i43 = c3075g2.int1;
                                    Internal.EnumVerifier enumFieldVerifier = c3062b12.getEnumFieldVerifier(i23);
                                    if (!isLegacyEnumIsClosed(i37) || enumFieldVerifier == null || enumFieldVerifier.isInRange(i43)) {
                                        unsafe2.putInt(obj3, jOffset, i43);
                                        i31 = i22 | i40;
                                        i28 = i10;
                                        i29 = i23;
                                        bArr4 = bArr2;
                                        i30 = i24;
                                        i33 = i20;
                                        i32 = i17;
                                        i27 = i9;
                                    } else {
                                        getMutableUnknownFields(obj).storeField(i24, Long.valueOf(i43));
                                        i28 = i10;
                                        i29 = i23;
                                        i31 = i22;
                                        i30 = i24;
                                        i33 = i20;
                                        i32 = i17;
                                        i27 = i9;
                                        bArr4 = bArr2;
                                    }
                                } else {
                                    i11 = i10;
                                    i18 = i34;
                                    i21 = i23;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i13 = i24;
                                }
                                break;
                            case 15:
                                bArr2 = bArr;
                                i17 = i35;
                                i23 = iPositionForFieldNumber;
                                i24 = i38;
                                b8 = -1;
                                if (i36 == 0) {
                                    iDecodeUnknownField = C3078h.decodeVarint32(bArr2, i34, c3075g2);
                                    unsafe2.putInt(obj3, jOffset, CodedInputStream.decodeZigZag32(c3075g2.int1));
                                    i31 = i22 | i40;
                                    i28 = i10;
                                    i29 = i23;
                                    bArr4 = bArr2;
                                    i30 = i24;
                                    i33 = i20;
                                    i32 = i17;
                                    i27 = i9;
                                } else {
                                    i11 = i10;
                                    i18 = i34;
                                    i21 = i23;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i13 = i24;
                                }
                                break;
                            case 16:
                                i17 = i35;
                                i23 = iPositionForFieldNumber;
                                i24 = i38;
                                b8 = -1;
                                bArr3 = bArr;
                                if (i36 == 0) {
                                    iDecodeVarint64 = C3078h.decodeVarint64(bArr3, i34, c3075g2);
                                    unsafe2.putLong(obj, jOffset, CodedInputStream.decodeZigZag64(c3075g2.long1));
                                    i31 = i22 | i40;
                                    i28 = i10;
                                    i29 = i23;
                                    bArr4 = bArr3;
                                    iDecodeUnknownField = iDecodeVarint64;
                                    i30 = i24;
                                    i33 = i20;
                                    i32 = i17;
                                    i27 = i9;
                                } else {
                                    i11 = i10;
                                    i18 = i34;
                                    i21 = i23;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i13 = i24;
                                }
                                break;
                            case 17:
                                if (i36 == 3) {
                                    Object objMutableMessageFieldForMerge2 = c3062b12.mutableMessageFieldForMerge(obj3, iPositionForFieldNumber);
                                    i17 = i35;
                                    i24 = i38;
                                    iDecodeUnknownField = C3078h.mergeGroupField(objMutableMessageFieldForMerge2, c3062b12.getMessageFieldSchema(iPositionForFieldNumber), bArr, i34, i9, (i35 << 3) | 4, c3075g);
                                    c3062b12.storeMessageField(obj3, iPositionForFieldNumber, objMutableMessageFieldForMerge2);
                                    i31 = i22 | i40;
                                    bArr4 = bArr;
                                    i28 = i10;
                                    i29 = iPositionForFieldNumber;
                                    i30 = i24;
                                    i33 = i20;
                                    i32 = i17;
                                    i27 = i9;
                                } else {
                                    i17 = i35;
                                    i24 = i38;
                                    b8 = -1;
                                    i23 = iPositionForFieldNumber;
                                    i11 = i10;
                                    i18 = i34;
                                    i21 = i23;
                                    unsafe = unsafe2;
                                    i19 = i22;
                                    i13 = i24;
                                }
                                break;
                            default:
                                i17 = i35;
                                i23 = iPositionForFieldNumber;
                                i24 = i38;
                                b8 = -1;
                                i11 = i10;
                                i18 = i34;
                                i21 = i23;
                                unsafe = unsafe2;
                                i19 = i22;
                                i13 = i24;
                                break;
                        }
                    } else {
                        i17 = i35;
                        int i44 = i33;
                        i19 = i31;
                        if (iType != 27) {
                            i20 = i44;
                            if (iType <= 49) {
                                int i45 = i34;
                                unsafe = unsafe2;
                                i21 = iPositionForFieldNumber;
                                i26 = i38;
                                iDecodeUnknownField = parseRepeatedField(obj, bArr, i34, i9, i38, i17, i36, iPositionForFieldNumber, i37, iType, jOffset, c3075g);
                                if (iDecodeUnknownField != i45) {
                                    c3062b12 = this;
                                    obj3 = obj;
                                    bArr4 = bArr;
                                    i27 = i9;
                                    i28 = i10;
                                    c3075g2 = c3075g;
                                    i30 = i26;
                                    i31 = i19;
                                    i29 = i21;
                                    i33 = i20;
                                    i32 = i17;
                                    unsafe2 = unsafe;
                                } else {
                                    i11 = i10;
                                    i18 = iDecodeUnknownField;
                                    i13 = i26;
                                }
                            } else {
                                i25 = i34;
                                unsafe = unsafe2;
                                i21 = iPositionForFieldNumber;
                                i26 = i38;
                                if (iType != 50) {
                                    iDecodeUnknownField = parseOneofField(obj, bArr, i25, i9, i26, i17, i36, i37, iType, jOffset, i21, c3075g);
                                    if (iDecodeUnknownField != i25) {
                                        c3062b12 = this;
                                        obj3 = obj;
                                        bArr4 = bArr;
                                        i27 = i9;
                                        i28 = i10;
                                        c3075g2 = c3075g;
                                        i30 = i26;
                                        i31 = i19;
                                        i29 = i21;
                                        i33 = i20;
                                        i32 = i17;
                                        unsafe2 = unsafe;
                                    } else {
                                        i11 = i10;
                                        i18 = iDecodeUnknownField;
                                        i13 = i26;
                                    }
                                } else if (i36 == 2) {
                                    iDecodeUnknownField = parseMapField(obj, bArr, i25, i9, i21, jOffset, c3075g);
                                    if (iDecodeUnknownField != i25) {
                                        c3062b12 = this;
                                        obj3 = obj;
                                        bArr4 = bArr;
                                        i27 = i9;
                                        i28 = i10;
                                        c3075g2 = c3075g;
                                        i30 = i26;
                                        i31 = i19;
                                        i29 = i21;
                                        i33 = i20;
                                        i32 = i17;
                                        unsafe2 = unsafe;
                                    } else {
                                        i11 = i10;
                                        i18 = iDecodeUnknownField;
                                        i13 = i26;
                                    }
                                }
                            }
                        } else if (i36 == 2) {
                            Internal.ProtobufList protobufListMutableCopyWithCapacity2 = (Internal.ProtobufList) unsafe2.getObject(obj3, jOffset);
                            if (!protobufListMutableCopyWithCapacity2.isModifiable()) {
                                int size = protobufListMutableCopyWithCapacity2.size();
                                protobufListMutableCopyWithCapacity2 = protobufListMutableCopyWithCapacity2.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
                                unsafe2.putObject(obj3, jOffset, protobufListMutableCopyWithCapacity2);
                            }
                            iDecodeUnknownField = C3078h.decodeMessageList(c3062b12.getMessageFieldSchema(iPositionForFieldNumber), i38, bArr, i34, i9, protobufListMutableCopyWithCapacity2, c3075g);
                            i28 = i10;
                            i29 = iPositionForFieldNumber;
                            i30 = i38;
                            i31 = i19;
                            i33 = i44;
                            i32 = i17;
                            bArr4 = bArr;
                            i27 = i9;
                        } else {
                            i20 = i44;
                            i25 = i34;
                            unsafe = unsafe2;
                            i21 = iPositionForFieldNumber;
                            i26 = i38;
                        }
                        i11 = i10;
                        i18 = i25;
                        i13 = i26;
                    }
                }
                if (i13 != i11 || i11 == 0) {
                    iDecodeUnknownField = (!this.hasExtensions || c3075g.extensionRegistry == ExtensionRegistryLite.getEmptyRegistry()) ? C3078h.decodeUnknownField(i13, bArr, i18, i9, getMutableUnknownFields(obj), c3075g) : C3078h.decodeExtensionOrUnknownField(i13, bArr, i18, i9, obj, this.defaultInstance, this.unknownFieldSchema, c3075g);
                    obj3 = obj;
                    bArr4 = bArr;
                    i27 = i9;
                    i30 = i13;
                    c3062b12 = this;
                    c3075g2 = c3075g;
                    i31 = i19;
                    i29 = i21;
                    i33 = i20;
                    i32 = i17;
                    unsafe2 = unsafe;
                    i28 = i11;
                } else {
                    i15 = 1048575;
                    c3062b1 = this;
                    i12 = i18;
                    i31 = i19;
                    i14 = i20;
                }
            } else {
                int i46 = i33;
                unsafe = unsafe2;
                i11 = i28;
                c3062b1 = c3062b12;
                i12 = iDecodeUnknownField;
                i13 = i30;
                i14 = i46;
                i15 = 1048575;
            }
        }
        if (i14 != i15) {
            obj2 = obj;
            unsafe.putInt(obj2, i14, i31);
        } else {
            obj2 = obj;
        }
        UnknownFieldSetLite unknownFieldSetLite = null;
        for (int i47 = c3062b1.checkInitializedCount; i47 < c3062b1.repeatedFieldOffsetStart; i47++) {
            unknownFieldSetLite = (UnknownFieldSetLite) filterMapUnknownEnumValues(obj, c3062b1.intArray[i47], unknownFieldSetLite, c3062b1.unknownFieldSchema, obj);
        }
        if (unknownFieldSetLite != null) {
            c3062b1.unknownFieldSchema.setBuilderToMessage(obj2, unknownFieldSetLite);
        }
        if (i11 == 0) {
            if (i12 != i9) {
                throw InvalidProtocolBufferException.parseFailure();
            }
        } else if (i12 > i9 || i13 != i11) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        return i12;
    }

    @Override // com.google.protobuf.InterfaceC3130y1
    public void writeTo(Object obj, A2 a22) throws IOException {
        N n10 = (N) a22;
        if (n10.fieldOrder() == Writer$FieldOrder.DESCENDING) {
            writeFieldsInDescendingOrder(obj, n10);
        } else {
            writeFieldsInAscendingOrder(obj, n10);
        }
    }

    private boolean isFieldPresent(Object obj, int i7) {
        int iPresenceMaskAndOffsetAt = presenceMaskAndOffsetAt(i7);
        long j = 1048575 & iPresenceMaskAndOffsetAt;
        if (j != 1048575) {
            return (j2.getInt(obj, j) & (1 << (iPresenceMaskAndOffsetAt >>> 20))) != 0;
        }
        int iTypeAndOffsetAt = typeAndOffsetAt(i7);
        long jOffset = offset(iTypeAndOffsetAt);
        switch (type(iTypeAndOffsetAt)) {
            case 0:
                return Double.doubleToRawLongBits(j2.getDouble(obj, jOffset)) != 0;
            case 1:
                return Float.floatToRawIntBits(j2.getFloat(obj, jOffset)) != 0;
            case 2:
                return j2.getLong(obj, jOffset) != 0;
            case 3:
                return j2.getLong(obj, jOffset) != 0;
            case 4:
                return j2.getInt(obj, jOffset) != 0;
            case 5:
                return j2.getLong(obj, jOffset) != 0;
            case 6:
                return j2.getInt(obj, jOffset) != 0;
            case 7:
                return j2.getBoolean(obj, jOffset);
            case 8:
                Object object = j2.getObject(obj, jOffset);
                if (object instanceof String) {
                    return !((String) object).isEmpty();
                }
                if (object instanceof ByteString) {
                    return !ByteString.EMPTY.equals(object);
                }
                throw new IllegalArgumentException();
            case 9:
                return j2.getObject(obj, jOffset) != null;
            case 10:
                return !ByteString.EMPTY.equals(j2.getObject(obj, jOffset));
            case 11:
                return j2.getInt(obj, jOffset) != 0;
            case 12:
                return j2.getInt(obj, jOffset) != 0;
            case 13:
                return j2.getInt(obj, jOffset) != 0;
            case 14:
                return j2.getLong(obj, jOffset) != 0;
            case 15:
                return j2.getInt(obj, jOffset) != 0;
            case 16:
                return j2.getLong(obj, jOffset) != 0;
            case 17:
                return j2.getObject(obj, jOffset) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private int positionForFieldNumber(int i7, int i9) {
        if (i7 < this.minFieldNumber || i7 > this.maxFieldNumber) {
            return -1;
        }
        return slowPositionForFieldNumber(i7, i9);
    }

    @Override // com.google.protobuf.InterfaceC3130y1
    public void mergeFrom(Object obj, InterfaceC3112s1 interfaceC3112s1, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
        extensionRegistryLite.getClass();
        checkMutable(obj);
        mergeFromHelper(this.unknownFieldSchema, this.extensionSchema, obj, interfaceC3112s1, extensionRegistryLite);
    }

    private boolean equals(Object obj, Object obj2, int i7) {
        int iTypeAndOffsetAt = typeAndOffsetAt(i7);
        long jOffset = offset(iTypeAndOffsetAt);
        switch (type(iTypeAndOffsetAt)) {
            case 0:
                if (arePresentForEquals(obj, obj2, i7) && Double.doubleToLongBits(j2.getDouble(obj, jOffset)) == Double.doubleToLongBits(j2.getDouble(obj2, jOffset))) {
                    break;
                }
                break;
            case 1:
                if (arePresentForEquals(obj, obj2, i7) && Float.floatToIntBits(j2.getFloat(obj, jOffset)) == Float.floatToIntBits(j2.getFloat(obj2, jOffset))) {
                    break;
                }
                break;
            case 2:
                if (arePresentForEquals(obj, obj2, i7) && j2.getLong(obj, jOffset) == j2.getLong(obj2, jOffset)) {
                    break;
                }
                break;
            case 3:
                if (arePresentForEquals(obj, obj2, i7) && j2.getLong(obj, jOffset) == j2.getLong(obj2, jOffset)) {
                    break;
                }
                break;
            case 4:
                if (arePresentForEquals(obj, obj2, i7) && j2.getInt(obj, jOffset) == j2.getInt(obj2, jOffset)) {
                    break;
                }
                break;
            case 5:
                if (arePresentForEquals(obj, obj2, i7) && j2.getLong(obj, jOffset) == j2.getLong(obj2, jOffset)) {
                    break;
                }
                break;
            case 6:
                if (arePresentForEquals(obj, obj2, i7) && j2.getInt(obj, jOffset) == j2.getInt(obj2, jOffset)) {
                    break;
                }
                break;
            case 7:
                if (arePresentForEquals(obj, obj2, i7) && j2.getBoolean(obj, jOffset) == j2.getBoolean(obj2, jOffset)) {
                    break;
                }
                break;
            case 8:
                if (arePresentForEquals(obj, obj2, i7) && A1.safeEquals(j2.getObject(obj, jOffset), j2.getObject(obj2, jOffset))) {
                    break;
                }
                break;
            case 9:
                if (arePresentForEquals(obj, obj2, i7) && A1.safeEquals(j2.getObject(obj, jOffset), j2.getObject(obj2, jOffset))) {
                    break;
                }
                break;
            case 10:
                if (arePresentForEquals(obj, obj2, i7) && A1.safeEquals(j2.getObject(obj, jOffset), j2.getObject(obj2, jOffset))) {
                    break;
                }
                break;
            case 11:
                if (arePresentForEquals(obj, obj2, i7) && j2.getInt(obj, jOffset) == j2.getInt(obj2, jOffset)) {
                    break;
                }
                break;
            case 12:
                if (arePresentForEquals(obj, obj2, i7) && j2.getInt(obj, jOffset) == j2.getInt(obj2, jOffset)) {
                    break;
                }
                break;
            case 13:
                if (arePresentForEquals(obj, obj2, i7) && j2.getInt(obj, jOffset) == j2.getInt(obj2, jOffset)) {
                    break;
                }
                break;
            case 14:
                if (arePresentForEquals(obj, obj2, i7) && j2.getLong(obj, jOffset) == j2.getLong(obj2, jOffset)) {
                    break;
                }
                break;
            case 15:
                if (arePresentForEquals(obj, obj2, i7) && j2.getInt(obj, jOffset) == j2.getInt(obj2, jOffset)) {
                    break;
                }
                break;
            case 16:
                if (arePresentForEquals(obj, obj2, i7) && j2.getLong(obj, jOffset) == j2.getLong(obj2, jOffset)) {
                    break;
                }
                break;
            case 17:
                if (arePresentForEquals(obj, obj2, i7) && A1.safeEquals(j2.getObject(obj, jOffset), j2.getObject(obj2, jOffset))) {
                    break;
                }
                break;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
                if (isOneofCaseEqual(obj, obj2, i7) && A1.safeEquals(j2.getObject(obj, jOffset), j2.getObject(obj2, jOffset))) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // com.google.protobuf.InterfaceC3130y1
    public void mergeFrom(Object obj, byte[] bArr, int i7, int i9, C3075g c3075g) throws IOException {
        parseMessage(obj, bArr, i7, i9, 0, c3075g);
    }

    private static boolean isInitialized(Object obj, int i7, InterfaceC3130y1 interfaceC3130y1) {
        return interfaceC3130y1.isInitialized(j2.getObject(obj, offset(i7)));
    }
}
