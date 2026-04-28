package com.google.protobuf;

import com.google.protobuf.Internal;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
public final class A1 {
    private static final int DEFAULT_LOOK_UP_START_NUMBER = 40;
    private static final Class<?> GENERATED_MESSAGE_CLASS = getGeneratedMessageClass();
    private static final AbstractC3059a2 UNKNOWN_FIELD_SET_FULL_SCHEMA = getUnknownFieldSetSchema();
    private static final AbstractC3059a2 UNKNOWN_FIELD_SET_LITE_SCHEMA = new b2();

    private A1() {
    }

    public static int computeSizeBoolList(int i7, List<?> list, boolean z3) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (!z3) {
            return CodedOutputStream.computeBoolSize(i7, true) * size;
        }
        return CodedOutputStream.computeLengthDelimitedFieldSize(size) + CodedOutputStream.computeTagSize(i7);
    }

    public static int computeSizeBoolListNoTag(List<?> list) {
        return list.size();
    }

    public static int computeSizeByteStringList(int i7, List<ByteString> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iComputeTagSize = CodedOutputStream.computeTagSize(i7) * size;
        for (int i9 = 0; i9 < list.size(); i9++) {
            iComputeTagSize += CodedOutputStream.computeBytesSizeNoTag(list.get(i9));
        }
        return iComputeTagSize;
    }

    public static int computeSizeEnumList(int i7, List<Integer> list, boolean z3) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iComputeSizeEnumListNoTag = computeSizeEnumListNoTag(list);
        if (!z3) {
            return (CodedOutputStream.computeTagSize(i7) * size) + iComputeSizeEnumListNoTag;
        }
        return CodedOutputStream.computeLengthDelimitedFieldSize(iComputeSizeEnumListNoTag) + CodedOutputStream.computeTagSize(i7);
    }

    public static int computeSizeEnumListNoTag(List<Integer> list) {
        int iComputeEnumSizeNoTag;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C3123w0) {
            C3123w0 c3123w0 = (C3123w0) list;
            iComputeEnumSizeNoTag = 0;
            while (i7 < size) {
                iComputeEnumSizeNoTag += CodedOutputStream.computeEnumSizeNoTag(c3123w0.getInt(i7));
                i7++;
            }
        } else {
            iComputeEnumSizeNoTag = 0;
            while (i7 < size) {
                iComputeEnumSizeNoTag += CodedOutputStream.computeEnumSizeNoTag(list.get(i7).intValue());
                i7++;
            }
        }
        return iComputeEnumSizeNoTag;
    }

    public static int computeSizeFixed32List(int i7, List<?> list, boolean z3) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (!z3) {
            return CodedOutputStream.computeFixed32Size(i7, 0) * size;
        }
        return CodedOutputStream.computeLengthDelimitedFieldSize(size * 4) + CodedOutputStream.computeTagSize(i7);
    }

    public static int computeSizeFixed32ListNoTag(List<?> list) {
        return list.size() * 4;
    }

    public static int computeSizeFixed64List(int i7, List<?> list, boolean z3) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (!z3) {
            return CodedOutputStream.computeFixed64Size(i7, 0L) * size;
        }
        return CodedOutputStream.computeLengthDelimitedFieldSize(size * 8) + CodedOutputStream.computeTagSize(i7);
    }

    public static int computeSizeFixed64ListNoTag(List<?> list) {
        return list.size() * 8;
    }

    public static int computeSizeGroupList(int i7, List<MessageLite> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iComputeGroupSize = 0;
        for (int i9 = 0; i9 < size; i9++) {
            iComputeGroupSize += CodedOutputStream.computeGroupSize(i7, list.get(i9));
        }
        return iComputeGroupSize;
    }

    public static int computeSizeInt32List(int i7, List<Integer> list, boolean z3) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iComputeSizeInt32ListNoTag = computeSizeInt32ListNoTag(list);
        if (!z3) {
            return (CodedOutputStream.computeTagSize(i7) * size) + iComputeSizeInt32ListNoTag;
        }
        return CodedOutputStream.computeLengthDelimitedFieldSize(iComputeSizeInt32ListNoTag) + CodedOutputStream.computeTagSize(i7);
    }

    public static int computeSizeInt32ListNoTag(List<Integer> list) {
        int iComputeInt32SizeNoTag;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C3123w0) {
            C3123w0 c3123w0 = (C3123w0) list;
            iComputeInt32SizeNoTag = 0;
            while (i7 < size) {
                iComputeInt32SizeNoTag += CodedOutputStream.computeInt32SizeNoTag(c3123w0.getInt(i7));
                i7++;
            }
        } else {
            iComputeInt32SizeNoTag = 0;
            while (i7 < size) {
                iComputeInt32SizeNoTag += CodedOutputStream.computeInt32SizeNoTag(list.get(i7).intValue());
                i7++;
            }
        }
        return iComputeInt32SizeNoTag;
    }

    public static int computeSizeInt64List(int i7, List<Long> list, boolean z3) {
        if (list.size() == 0) {
            return 0;
        }
        int iComputeSizeInt64ListNoTag = computeSizeInt64ListNoTag(list);
        if (z3) {
            return CodedOutputStream.computeLengthDelimitedFieldSize(iComputeSizeInt64ListNoTag) + CodedOutputStream.computeTagSize(i7);
        }
        return (CodedOutputStream.computeTagSize(i7) * list.size()) + iComputeSizeInt64ListNoTag;
    }

    public static int computeSizeInt64ListNoTag(List<Long> list) {
        int iComputeInt64SizeNoTag;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof N0) {
            N0 n02 = (N0) list;
            iComputeInt64SizeNoTag = 0;
            while (i7 < size) {
                iComputeInt64SizeNoTag += CodedOutputStream.computeInt64SizeNoTag(n02.getLong(i7));
                i7++;
            }
        } else {
            iComputeInt64SizeNoTag = 0;
            while (i7 < size) {
                iComputeInt64SizeNoTag += CodedOutputStream.computeInt64SizeNoTag(list.get(i7).longValue());
                i7++;
            }
        }
        return iComputeInt64SizeNoTag;
    }

    public static int computeSizeMessage(int i7, Object obj, InterfaceC3130y1 interfaceC3130y1) {
        return obj instanceof LazyFieldLite ? CodedOutputStream.computeLazyFieldSize(i7, (LazyFieldLite) obj) : CodedOutputStream.computeMessageSize(i7, (MessageLite) obj, interfaceC3130y1);
    }

    public static int computeSizeMessageList(int i7, List<?> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iComputeTagSize = CodedOutputStream.computeTagSize(i7) * size;
        for (int i9 = 0; i9 < size; i9++) {
            Object obj = list.get(i9);
            iComputeTagSize = (obj instanceof LazyFieldLite ? CodedOutputStream.computeLazyFieldSizeNoTag((LazyFieldLite) obj) : CodedOutputStream.computeMessageSizeNoTag((MessageLite) obj)) + iComputeTagSize;
        }
        return iComputeTagSize;
    }

    public static int computeSizeSInt32List(int i7, List<Integer> list, boolean z3) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iComputeSizeSInt32ListNoTag = computeSizeSInt32ListNoTag(list);
        if (!z3) {
            return (CodedOutputStream.computeTagSize(i7) * size) + iComputeSizeSInt32ListNoTag;
        }
        return CodedOutputStream.computeLengthDelimitedFieldSize(iComputeSizeSInt32ListNoTag) + CodedOutputStream.computeTagSize(i7);
    }

    public static int computeSizeSInt32ListNoTag(List<Integer> list) {
        int iComputeSInt32SizeNoTag;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C3123w0) {
            C3123w0 c3123w0 = (C3123w0) list;
            iComputeSInt32SizeNoTag = 0;
            while (i7 < size) {
                iComputeSInt32SizeNoTag += CodedOutputStream.computeSInt32SizeNoTag(c3123w0.getInt(i7));
                i7++;
            }
        } else {
            iComputeSInt32SizeNoTag = 0;
            while (i7 < size) {
                iComputeSInt32SizeNoTag += CodedOutputStream.computeSInt32SizeNoTag(list.get(i7).intValue());
                i7++;
            }
        }
        return iComputeSInt32SizeNoTag;
    }

    public static int computeSizeSInt64List(int i7, List<Long> list, boolean z3) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iComputeSizeSInt64ListNoTag = computeSizeSInt64ListNoTag(list);
        if (!z3) {
            return (CodedOutputStream.computeTagSize(i7) * size) + iComputeSizeSInt64ListNoTag;
        }
        return CodedOutputStream.computeLengthDelimitedFieldSize(iComputeSizeSInt64ListNoTag) + CodedOutputStream.computeTagSize(i7);
    }

    public static int computeSizeSInt64ListNoTag(List<Long> list) {
        int iComputeSInt64SizeNoTag;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof N0) {
            N0 n02 = (N0) list;
            iComputeSInt64SizeNoTag = 0;
            while (i7 < size) {
                iComputeSInt64SizeNoTag += CodedOutputStream.computeSInt64SizeNoTag(n02.getLong(i7));
                i7++;
            }
        } else {
            iComputeSInt64SizeNoTag = 0;
            while (i7 < size) {
                iComputeSInt64SizeNoTag += CodedOutputStream.computeSInt64SizeNoTag(list.get(i7).longValue());
                i7++;
            }
        }
        return iComputeSInt64SizeNoTag;
    }

    public static int computeSizeStringList(int i7, List<?> list) {
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        int iComputeTagSize = CodedOutputStream.computeTagSize(i7) * size;
        if (list instanceof LazyStringList) {
            LazyStringList lazyStringList = (LazyStringList) list;
            while (i9 < size) {
                Object raw = lazyStringList.getRaw(i9);
                iComputeTagSize = (raw instanceof ByteString ? CodedOutputStream.computeBytesSizeNoTag((ByteString) raw) : CodedOutputStream.computeStringSizeNoTag((String) raw)) + iComputeTagSize;
                i9++;
            }
        } else {
            while (i9 < size) {
                Object obj = list.get(i9);
                iComputeTagSize = (obj instanceof ByteString ? CodedOutputStream.computeBytesSizeNoTag((ByteString) obj) : CodedOutputStream.computeStringSizeNoTag((String) obj)) + iComputeTagSize;
                i9++;
            }
        }
        return iComputeTagSize;
    }

    public static int computeSizeUInt32List(int i7, List<Integer> list, boolean z3) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iComputeSizeUInt32ListNoTag = computeSizeUInt32ListNoTag(list);
        if (!z3) {
            return (CodedOutputStream.computeTagSize(i7) * size) + iComputeSizeUInt32ListNoTag;
        }
        return CodedOutputStream.computeLengthDelimitedFieldSize(iComputeSizeUInt32ListNoTag) + CodedOutputStream.computeTagSize(i7);
    }

    public static int computeSizeUInt32ListNoTag(List<Integer> list) {
        int iComputeUInt32SizeNoTag;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C3123w0) {
            C3123w0 c3123w0 = (C3123w0) list;
            iComputeUInt32SizeNoTag = 0;
            while (i7 < size) {
                iComputeUInt32SizeNoTag += CodedOutputStream.computeUInt32SizeNoTag(c3123w0.getInt(i7));
                i7++;
            }
        } else {
            iComputeUInt32SizeNoTag = 0;
            while (i7 < size) {
                iComputeUInt32SizeNoTag += CodedOutputStream.computeUInt32SizeNoTag(list.get(i7).intValue());
                i7++;
            }
        }
        return iComputeUInt32SizeNoTag;
    }

    public static int computeSizeUInt64List(int i7, List<Long> list, boolean z3) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iComputeSizeUInt64ListNoTag = computeSizeUInt64ListNoTag(list);
        if (!z3) {
            return (CodedOutputStream.computeTagSize(i7) * size) + iComputeSizeUInt64ListNoTag;
        }
        return CodedOutputStream.computeLengthDelimitedFieldSize(iComputeSizeUInt64ListNoTag) + CodedOutputStream.computeTagSize(i7);
    }

    public static int computeSizeUInt64ListNoTag(List<Long> list) {
        int iComputeUInt64SizeNoTag;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof N0) {
            N0 n02 = (N0) list;
            iComputeUInt64SizeNoTag = 0;
            while (i7 < size) {
                iComputeUInt64SizeNoTag += CodedOutputStream.computeUInt64SizeNoTag(n02.getLong(i7));
                i7++;
            }
        } else {
            iComputeUInt64SizeNoTag = 0;
            while (i7 < size) {
                iComputeUInt64SizeNoTag += CodedOutputStream.computeUInt64SizeNoTag(list.get(i7).longValue());
                i7++;
            }
        }
        return iComputeUInt64SizeNoTag;
    }

    public static <UT, UB> UB filterUnknownEnumList(Object obj, int i7, List<Integer> list, Internal.EnumLiteMap<?> enumLiteMap, UB ub, AbstractC3059a2 abstractC3059a2) {
        if (enumLiteMap == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i9 = 0;
            for (int i10 = 0; i10 < size; i10++) {
                Integer num = list.get(i10);
                int iIntValue = num.intValue();
                if (enumLiteMap.findValueByNumber(iIntValue) != null) {
                    if (i10 != i9) {
                        list.set(i9, num);
                    }
                    i9++;
                } else {
                    ub = (UB) storeUnknownEnum(obj, i7, iIntValue, ub, abstractC3059a2);
                }
            }
            if (i9 != size) {
                list.subList(i9, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (enumLiteMap.findValueByNumber(iIntValue2) == null) {
                    ub = (UB) storeUnknownEnum(obj, i7, iIntValue2, ub, abstractC3059a2);
                    it.remove();
                }
            }
        }
        return ub;
    }

    private static Class<?> getGeneratedMessageClass() {
        try {
            return Class.forName("com.google.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Object getMapDefaultEntry(Class<?> cls, String str) {
        try {
            java.lang.reflect.Field[] declaredFields = Class.forName(cls.getName() + "$" + toCamelCase(str, true) + "DefaultEntryHolder").getDeclaredFields();
            if (declaredFields.length == 1) {
                return j2.getStaticObject(declaredFields[0]);
            }
            throw new IllegalStateException("Unable to look up map field default entry holder class for " + str + " in " + cls.getName());
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    private static AbstractC3059a2 getUnknownFieldSetSchema() {
        try {
            Class<?> unknownFieldSetSchemaClass = getUnknownFieldSetSchemaClass();
            if (unknownFieldSetSchemaClass == null) {
                return null;
            }
            return (AbstractC3059a2) unknownFieldSetSchemaClass.getConstructor(null).newInstance(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> getUnknownFieldSetSchemaClass() {
        try {
            return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static <T, FT extends FieldSet$FieldDescriptorLite<FT>> void mergeExtensions(Y y10, T t10, T t11) {
        C3094m0 extensions = y10.getExtensions(t11);
        if (extensions.isEmpty()) {
            return;
        }
        y10.getMutableExtensions(t10).mergeFrom(extensions);
    }

    public static <T> void mergeMap(U0 u02, T t10, T t11, long j) {
        j2.putObject(t10, j, ((V0) u02).mergeFrom(j2.getObject(t10, j), j2.getObject(t11, j)));
    }

    public static <T, UT, UB> void mergeUnknownFields(AbstractC3059a2 abstractC3059a2, T t10, T t11) {
        abstractC3059a2.setToMessage(t10, abstractC3059a2.merge(abstractC3059a2.getFromMessage(t10), abstractC3059a2.getFromMessage(t11)));
    }

    public static void requireGeneratedMessage(Class<?> cls) {
        Class<?> cls2;
        if (!GeneratedMessageLite.class.isAssignableFrom(cls) && (cls2 = GENERATED_MESSAGE_CLASS) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
        }
    }

    public static boolean safeEquals(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static boolean shouldUseTableSwitch(int i7, int i9, int i10) {
        if (i9 < 40) {
            return true;
        }
        long j = ((long) i9) - ((long) i7);
        long j9 = i10;
        return j + 10 <= ((j9 + 3) * 3) + ((2 * j9) + 3);
    }

    public static <UT, UB> UB storeUnknownEnum(Object obj, int i7, int i9, UB ub, AbstractC3059a2 abstractC3059a2) {
        if (ub == null) {
            ub = (UB) abstractC3059a2.getBuilderFromMessage(obj);
        }
        abstractC3059a2.addVarint(ub, i7, i9);
        return ub;
    }

    public static String toCamelCase(String str, boolean z3) {
        StringBuilder sb2 = new StringBuilder();
        for (int i7 = 0; i7 < str.length(); i7++) {
            char cCharAt = str.charAt(i7);
            if ('a' > cCharAt || cCharAt > 'z') {
                if ('A' > cCharAt || cCharAt > 'Z') {
                    if ('0' <= cCharAt && cCharAt <= '9') {
                        sb2.append(cCharAt);
                    }
                    z3 = true;
                } else if (i7 != 0 || z3) {
                    sb2.append(cCharAt);
                } else {
                    sb2.append((char) (cCharAt + ' '));
                }
            } else if (z3) {
                sb2.append((char) (cCharAt - ' '));
            } else {
                sb2.append(cCharAt);
            }
            z3 = false;
        }
        return sb2.toString();
    }

    public static AbstractC3059a2 unknownFieldSetFullSchema() {
        return UNKNOWN_FIELD_SET_FULL_SCHEMA;
    }

    public static AbstractC3059a2 unknownFieldSetLiteSchema() {
        return UNKNOWN_FIELD_SET_LITE_SCHEMA;
    }

    public static void writeBool(int i7, boolean z3, A2 a22) throws IOException {
        if (z3) {
            ((N) a22).writeBool(i7, true);
        }
    }

    public static void writeBoolList(int i7, List<Boolean> list, A2 a22, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ((N) a22).writeBoolList(i7, list, z3);
    }

    public static void writeBytes(int i7, ByteString byteString, A2 a22) throws IOException {
        if (byteString == null || byteString.isEmpty()) {
            return;
        }
        ((N) a22).writeBytes(i7, byteString);
    }

    public static void writeBytesList(int i7, List<ByteString> list, A2 a22) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ((N) a22).writeBytesList(i7, list);
    }

    public static void writeDouble(int i7, double d9, A2 a22) throws IOException {
        if (Double.doubleToRawLongBits(d9) != 0) {
            ((N) a22).writeDouble(i7, d9);
        }
    }

    public static void writeDoubleList(int i7, List<Double> list, A2 a22, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ((N) a22).writeDoubleList(i7, list, z3);
    }

    public static void writeEnum(int i7, int i9, A2 a22) throws IOException {
        if (i9 != 0) {
            ((N) a22).writeEnum(i7, i9);
        }
    }

    public static void writeEnumList(int i7, List<Integer> list, A2 a22, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ((N) a22).writeEnumList(i7, list, z3);
    }

    public static void writeFixed32(int i7, int i9, A2 a22) throws IOException {
        if (i9 != 0) {
            ((N) a22).writeFixed32(i7, i9);
        }
    }

    public static void writeFixed32List(int i7, List<Integer> list, A2 a22, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ((N) a22).writeFixed32List(i7, list, z3);
    }

    public static void writeFixed64(int i7, long j, A2 a22) throws IOException {
        if (j != 0) {
            ((N) a22).writeFixed64(i7, j);
        }
    }

    public static void writeFixed64List(int i7, List<Long> list, A2 a22, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ((N) a22).writeFixed64List(i7, list, z3);
    }

    public static void writeFloat(int i7, float f5, A2 a22) throws IOException {
        if (Float.floatToRawIntBits(f5) != 0) {
            ((N) a22).writeFloat(i7, f5);
        }
    }

    public static void writeFloatList(int i7, List<Float> list, A2 a22, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ((N) a22).writeFloatList(i7, list, z3);
    }

    public static void writeGroupList(int i7, List<?> list, A2 a22) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ((N) a22).writeGroupList(i7, list);
    }

    public static void writeInt32(int i7, int i9, A2 a22) throws IOException {
        if (i9 != 0) {
            ((N) a22).writeInt32(i7, i9);
        }
    }

    public static void writeInt32List(int i7, List<Integer> list, A2 a22, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ((N) a22).writeInt32List(i7, list, z3);
    }

    public static void writeInt64(int i7, long j, A2 a22) throws IOException {
        if (j != 0) {
            ((N) a22).writeInt64(i7, j);
        }
    }

    public static void writeInt64List(int i7, List<Long> list, A2 a22, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ((N) a22).writeInt64List(i7, list, z3);
    }

    public static void writeLazyFieldList(int i7, List<?> list, A2 a22) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<?> it = list.iterator();
        while (it.hasNext()) {
            ((LazyFieldLite) it.next()).writeTo(a22, i7);
        }
    }

    public static void writeMessage(int i7, Object obj, A2 a22) throws IOException {
        if (obj != null) {
            ((N) a22).writeMessage(i7, obj);
        }
    }

    public static void writeMessageList(int i7, List<?> list, A2 a22) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ((N) a22).writeMessageList(i7, list);
    }

    public static void writeSFixed32(int i7, int i9, A2 a22) throws IOException {
        if (i9 != 0) {
            ((N) a22).writeSFixed32(i7, i9);
        }
    }

    public static void writeSFixed32List(int i7, List<Integer> list, A2 a22, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ((N) a22).writeSFixed32List(i7, list, z3);
    }

    public static void writeSFixed64(int i7, long j, A2 a22) throws IOException {
        if (j != 0) {
            ((N) a22).writeSFixed64(i7, j);
        }
    }

    public static void writeSFixed64List(int i7, List<Long> list, A2 a22, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ((N) a22).writeSFixed64List(i7, list, z3);
    }

    public static void writeSInt32(int i7, int i9, A2 a22) throws IOException {
        if (i9 != 0) {
            ((N) a22).writeSInt32(i7, i9);
        }
    }

    public static void writeSInt32List(int i7, List<Integer> list, A2 a22, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ((N) a22).writeSInt32List(i7, list, z3);
    }

    public static void writeSInt64(int i7, long j, A2 a22) throws IOException {
        if (j != 0) {
            ((N) a22).writeSInt64(i7, j);
        }
    }

    public static void writeSInt64List(int i7, List<Long> list, A2 a22, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ((N) a22).writeSInt64List(i7, list, z3);
    }

    public static void writeString(int i7, Object obj, A2 a22) throws IOException {
        if (obj instanceof String) {
            writeStringInternal(i7, (String) obj, a22);
        } else {
            writeBytes(i7, (ByteString) obj, a22);
        }
    }

    private static void writeStringInternal(int i7, String str, A2 a22) throws IOException {
        if (str == null || str.isEmpty()) {
            return;
        }
        ((N) a22).writeString(i7, str);
    }

    public static void writeStringList(int i7, List<String> list, A2 a22) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ((N) a22).writeStringList(i7, list);
    }

    public static void writeUInt32(int i7, int i9, A2 a22) throws IOException {
        if (i9 != 0) {
            ((N) a22).writeUInt32(i7, i9);
        }
    }

    public static void writeUInt32List(int i7, List<Integer> list, A2 a22, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ((N) a22).writeUInt32List(i7, list, z3);
    }

    public static void writeUInt64(int i7, long j, A2 a22) throws IOException {
        if (j != 0) {
            ((N) a22).writeUInt64(i7, j);
        }
    }

    public static void writeUInt64List(int i7, List<Long> list, A2 a22, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ((N) a22).writeUInt64List(i7, list, z3);
    }

    public static boolean shouldUseTableSwitch(C3082i0[] c3082i0Arr) {
        if (c3082i0Arr.length == 0) {
            return false;
        }
        return shouldUseTableSwitch(c3082i0Arr[0].getFieldNumber(), c3082i0Arr[c3082i0Arr.length - 1].getFieldNumber(), c3082i0Arr.length);
    }

    public static int computeSizeGroupList(int i7, List<MessageLite> list, InterfaceC3130y1 interfaceC3130y1) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iComputeGroupSize = 0;
        for (int i9 = 0; i9 < size; i9++) {
            iComputeGroupSize += CodedOutputStream.computeGroupSize(i7, list.get(i9), interfaceC3130y1);
        }
        return iComputeGroupSize;
    }

    public static void writeGroupList(int i7, List<?> list, A2 a22, InterfaceC3130y1 interfaceC3130y1) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ((N) a22).writeGroupList(i7, list, interfaceC3130y1);
    }

    public static void writeMessageList(int i7, List<?> list, A2 a22, InterfaceC3130y1 interfaceC3130y1) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ((N) a22).writeMessageList(i7, list, interfaceC3130y1);
    }

    public static int computeSizeMessageList(int i7, List<?> list, InterfaceC3130y1 interfaceC3130y1) {
        int iComputeMessageSizeNoTag;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iComputeTagSize = CodedOutputStream.computeTagSize(i7) * size;
        for (int i9 = 0; i9 < size; i9++) {
            Object obj = list.get(i9);
            if (obj instanceof LazyFieldLite) {
                iComputeMessageSizeNoTag = CodedOutputStream.computeLazyFieldSizeNoTag((LazyFieldLite) obj);
            } else {
                iComputeMessageSizeNoTag = CodedOutputStream.computeMessageSizeNoTag((MessageLite) obj, interfaceC3130y1);
            }
            iComputeTagSize = iComputeMessageSizeNoTag + iComputeTagSize;
        }
        return iComputeTagSize;
    }

    public static <UT, UB> UB filterUnknownEnumList(Object obj, int i7, List<Integer> list, Internal.EnumVerifier enumVerifier, UB ub, AbstractC3059a2 abstractC3059a2) {
        if (enumVerifier == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i9 = 0;
            for (int i10 = 0; i10 < size; i10++) {
                Integer num = list.get(i10);
                int iIntValue = num.intValue();
                if (enumVerifier.isInRange(iIntValue)) {
                    if (i10 != i9) {
                        list.set(i9, num);
                    }
                    i9++;
                } else {
                    ub = (UB) storeUnknownEnum(obj, i7, iIntValue, ub, abstractC3059a2);
                }
            }
            if (i9 != size) {
                list.subList(i9, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (!enumVerifier.isInRange(iIntValue2)) {
                    ub = (UB) storeUnknownEnum(obj, i7, iIntValue2, ub, abstractC3059a2);
                    it.remove();
                }
            }
        }
        return ub;
    }
}
