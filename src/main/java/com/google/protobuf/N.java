package com.google.protobuf;

import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class N implements A2 {
    private final CodedOutputStream output;

    private N(CodedOutputStream codedOutputStream) {
        CodedOutputStream codedOutputStream2 = (CodedOutputStream) Internal.checkNotNull(codedOutputStream, "output");
        this.output = codedOutputStream2;
        codedOutputStream2.wrapper = this;
    }

    public static N forCodedOutput(CodedOutputStream codedOutputStream) {
        N n10 = codedOutputStream.wrapper;
        return n10 != null ? n10 : new N(codedOutputStream);
    }

    private <V> void writeDeterministicBooleanMapEntry(int i7, boolean z3, V v10, T0 t02) throws IOException {
        this.output.writeTag(i7, 2);
        this.output.writeUInt32NoTag(MapEntryLite.computeSerializedSize(t02, Boolean.valueOf(z3), v10));
        MapEntryLite.writeTo(this.output, t02, Boolean.valueOf(z3), v10);
    }

    private <V> void writeDeterministicIntegerMap(int i7, T0 t02, Map<Integer, V> map) throws IOException {
        int size = map.size();
        int[] iArr = new int[size];
        Iterator<Integer> it = map.keySet().iterator();
        int i9 = 0;
        while (it.hasNext()) {
            iArr[i9] = it.next().intValue();
            i9++;
        }
        Arrays.sort(iArr);
        for (int i10 = 0; i10 < size; i10++) {
            int i11 = iArr[i10];
            V v10 = map.get(Integer.valueOf(i11));
            this.output.writeTag(i7, 2);
            this.output.writeUInt32NoTag(MapEntryLite.computeSerializedSize(t02, Integer.valueOf(i11), v10));
            MapEntryLite.writeTo(this.output, t02, Integer.valueOf(i11), v10);
        }
    }

    private <V> void writeDeterministicLongMap(int i7, T0 t02, Map<Long, V> map) throws IOException {
        int size = map.size();
        long[] jArr = new long[size];
        Iterator<Long> it = map.keySet().iterator();
        int i9 = 0;
        while (it.hasNext()) {
            jArr[i9] = it.next().longValue();
            i9++;
        }
        Arrays.sort(jArr);
        for (int i10 = 0; i10 < size; i10++) {
            long j = jArr[i10];
            V v10 = map.get(Long.valueOf(j));
            this.output.writeTag(i7, 2);
            this.output.writeUInt32NoTag(MapEntryLite.computeSerializedSize(t02, Long.valueOf(j), v10));
            MapEntryLite.writeTo(this.output, t02, Long.valueOf(j), v10);
        }
    }

    private <K, V> void writeDeterministicMap(int i7, T0 t02, Map<K, V> map) throws IOException {
        switch (M.$SwitchMap$com$google$protobuf$WireFormat$FieldType[t02.keyType.ordinal()]) {
            case 1:
                V v10 = map.get(Boolean.FALSE);
                if (v10 != null) {
                    writeDeterministicBooleanMapEntry(i7, false, v10, t02);
                }
                V v11 = map.get(Boolean.TRUE);
                if (v11 != null) {
                    writeDeterministicBooleanMapEntry(i7, true, v11, t02);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                writeDeterministicIntegerMap(i7, t02, map);
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                writeDeterministicLongMap(i7, t02, map);
                return;
            case 12:
                writeDeterministicStringMap(i7, t02, map);
                return;
            default:
                throw new IllegalArgumentException("does not support key type: " + t02.keyType);
        }
    }

    private <V> void writeDeterministicStringMap(int i7, T0 t02, Map<String, V> map) throws IOException {
        int size = map.size();
        String[] strArr = new String[size];
        Iterator<String> it = map.keySet().iterator();
        int i9 = 0;
        while (it.hasNext()) {
            strArr[i9] = it.next();
            i9++;
        }
        Arrays.sort(strArr);
        for (int i10 = 0; i10 < size; i10++) {
            String str = strArr[i10];
            V v10 = map.get(str);
            this.output.writeTag(i7, 2);
            this.output.writeUInt32NoTag(MapEntryLite.computeSerializedSize(t02, str, v10));
            MapEntryLite.writeTo(this.output, t02, str, v10);
        }
    }

    private void writeLazyString(int i7, Object obj) throws IOException {
        if (obj instanceof String) {
            this.output.writeString(i7, (String) obj);
        } else {
            this.output.writeBytes(i7, (ByteString) obj);
        }
    }

    @Override // com.google.protobuf.A2
    public Writer$FieldOrder fieldOrder() {
        return Writer$FieldOrder.ASCENDING;
    }

    public int getTotalBytesWritten() {
        return this.output.getTotalBytesWritten();
    }

    @Override // com.google.protobuf.A2
    public void writeBool(int i7, boolean z3) throws IOException {
        this.output.writeBool(i7, z3);
    }

    @Override // com.google.protobuf.A2
    public void writeBoolList(int i7, List<Boolean> list, boolean z3) throws IOException {
        int i9 = 0;
        if (!z3) {
            while (i9 < list.size()) {
                this.output.writeBool(i7, list.get(i9).booleanValue());
                i9++;
            }
            return;
        }
        this.output.writeTag(i7, 2);
        int iComputeBoolSizeNoTag = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iComputeBoolSizeNoTag += CodedOutputStream.computeBoolSizeNoTag(list.get(i10).booleanValue());
        }
        this.output.writeUInt32NoTag(iComputeBoolSizeNoTag);
        while (i9 < list.size()) {
            this.output.writeBoolNoTag(list.get(i9).booleanValue());
            i9++;
        }
    }

    @Override // com.google.protobuf.A2
    public void writeBytes(int i7, ByteString byteString) throws IOException {
        this.output.writeBytes(i7, byteString);
    }

    @Override // com.google.protobuf.A2
    public void writeBytesList(int i7, List<ByteString> list) throws IOException {
        for (int i9 = 0; i9 < list.size(); i9++) {
            this.output.writeBytes(i7, list.get(i9));
        }
    }

    @Override // com.google.protobuf.A2
    public void writeDouble(int i7, double d9) throws IOException {
        this.output.writeDouble(i7, d9);
    }

    @Override // com.google.protobuf.A2
    public void writeDoubleList(int i7, List<Double> list, boolean z3) throws IOException {
        int i9 = 0;
        if (!z3) {
            while (i9 < list.size()) {
                this.output.writeDouble(i7, list.get(i9).doubleValue());
                i9++;
            }
            return;
        }
        this.output.writeTag(i7, 2);
        int iComputeDoubleSizeNoTag = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iComputeDoubleSizeNoTag += CodedOutputStream.computeDoubleSizeNoTag(list.get(i10).doubleValue());
        }
        this.output.writeUInt32NoTag(iComputeDoubleSizeNoTag);
        while (i9 < list.size()) {
            this.output.writeDoubleNoTag(list.get(i9).doubleValue());
            i9++;
        }
    }

    @Override // com.google.protobuf.A2
    @Deprecated
    public void writeEndGroup(int i7) throws IOException {
        this.output.writeTag(i7, 4);
    }

    @Override // com.google.protobuf.A2
    public void writeEnum(int i7, int i9) throws IOException {
        this.output.writeEnum(i7, i9);
    }

    @Override // com.google.protobuf.A2
    public void writeEnumList(int i7, List<Integer> list, boolean z3) throws IOException {
        int i9 = 0;
        if (!z3) {
            while (i9 < list.size()) {
                this.output.writeEnum(i7, list.get(i9).intValue());
                i9++;
            }
            return;
        }
        this.output.writeTag(i7, 2);
        int iComputeEnumSizeNoTag = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iComputeEnumSizeNoTag += CodedOutputStream.computeEnumSizeNoTag(list.get(i10).intValue());
        }
        this.output.writeUInt32NoTag(iComputeEnumSizeNoTag);
        while (i9 < list.size()) {
            this.output.writeEnumNoTag(list.get(i9).intValue());
            i9++;
        }
    }

    @Override // com.google.protobuf.A2
    public void writeFixed32(int i7, int i9) throws IOException {
        this.output.writeFixed32(i7, i9);
    }

    @Override // com.google.protobuf.A2
    public void writeFixed32List(int i7, List<Integer> list, boolean z3) throws IOException {
        int i9 = 0;
        if (!z3) {
            while (i9 < list.size()) {
                this.output.writeFixed32(i7, list.get(i9).intValue());
                i9++;
            }
            return;
        }
        this.output.writeTag(i7, 2);
        int iComputeFixed32SizeNoTag = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iComputeFixed32SizeNoTag += CodedOutputStream.computeFixed32SizeNoTag(list.get(i10).intValue());
        }
        this.output.writeUInt32NoTag(iComputeFixed32SizeNoTag);
        while (i9 < list.size()) {
            this.output.writeFixed32NoTag(list.get(i9).intValue());
            i9++;
        }
    }

    @Override // com.google.protobuf.A2
    public void writeFixed64(int i7, long j) throws IOException {
        this.output.writeFixed64(i7, j);
    }

    @Override // com.google.protobuf.A2
    public void writeFixed64List(int i7, List<Long> list, boolean z3) throws IOException {
        int i9 = 0;
        if (!z3) {
            while (i9 < list.size()) {
                this.output.writeFixed64(i7, list.get(i9).longValue());
                i9++;
            }
            return;
        }
        this.output.writeTag(i7, 2);
        int iComputeFixed64SizeNoTag = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iComputeFixed64SizeNoTag += CodedOutputStream.computeFixed64SizeNoTag(list.get(i10).longValue());
        }
        this.output.writeUInt32NoTag(iComputeFixed64SizeNoTag);
        while (i9 < list.size()) {
            this.output.writeFixed64NoTag(list.get(i9).longValue());
            i9++;
        }
    }

    @Override // com.google.protobuf.A2
    public void writeFloat(int i7, float f5) throws IOException {
        this.output.writeFloat(i7, f5);
    }

    @Override // com.google.protobuf.A2
    public void writeFloatList(int i7, List<Float> list, boolean z3) throws IOException {
        int i9 = 0;
        if (!z3) {
            while (i9 < list.size()) {
                this.output.writeFloat(i7, list.get(i9).floatValue());
                i9++;
            }
            return;
        }
        this.output.writeTag(i7, 2);
        int iComputeFloatSizeNoTag = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iComputeFloatSizeNoTag += CodedOutputStream.computeFloatSizeNoTag(list.get(i10).floatValue());
        }
        this.output.writeUInt32NoTag(iComputeFloatSizeNoTag);
        while (i9 < list.size()) {
            this.output.writeFloatNoTag(list.get(i9).floatValue());
            i9++;
        }
    }

    @Override // com.google.protobuf.A2
    @Deprecated
    public void writeGroup(int i7, Object obj) throws IOException {
        this.output.writeGroup(i7, (MessageLite) obj);
    }

    @Override // com.google.protobuf.A2
    @Deprecated
    public void writeGroupList(int i7, List<?> list) throws IOException {
        for (int i9 = 0; i9 < list.size(); i9++) {
            writeGroup(i7, list.get(i9));
        }
    }

    @Override // com.google.protobuf.A2
    public void writeInt32(int i7, int i9) throws IOException {
        this.output.writeInt32(i7, i9);
    }

    @Override // com.google.protobuf.A2
    public void writeInt32List(int i7, List<Integer> list, boolean z3) throws IOException {
        int i9 = 0;
        if (!z3) {
            while (i9 < list.size()) {
                this.output.writeInt32(i7, list.get(i9).intValue());
                i9++;
            }
            return;
        }
        this.output.writeTag(i7, 2);
        int iComputeInt32SizeNoTag = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iComputeInt32SizeNoTag += CodedOutputStream.computeInt32SizeNoTag(list.get(i10).intValue());
        }
        this.output.writeUInt32NoTag(iComputeInt32SizeNoTag);
        while (i9 < list.size()) {
            this.output.writeInt32NoTag(list.get(i9).intValue());
            i9++;
        }
    }

    @Override // com.google.protobuf.A2
    public void writeInt64(int i7, long j) throws IOException {
        this.output.writeInt64(i7, j);
    }

    @Override // com.google.protobuf.A2
    public void writeInt64List(int i7, List<Long> list, boolean z3) throws IOException {
        int i9 = 0;
        if (!z3) {
            while (i9 < list.size()) {
                this.output.writeInt64(i7, list.get(i9).longValue());
                i9++;
            }
            return;
        }
        this.output.writeTag(i7, 2);
        int iComputeInt64SizeNoTag = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iComputeInt64SizeNoTag += CodedOutputStream.computeInt64SizeNoTag(list.get(i10).longValue());
        }
        this.output.writeUInt32NoTag(iComputeInt64SizeNoTag);
        while (i9 < list.size()) {
            this.output.writeInt64NoTag(list.get(i9).longValue());
            i9++;
        }
    }

    @Override // com.google.protobuf.A2
    public <K, V> void writeMap(int i7, T0 t02, Map<K, V> map) throws IOException {
        if (this.output.isSerializationDeterministic()) {
            writeDeterministicMap(i7, t02, map);
            return;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.output.writeTag(i7, 2);
            this.output.writeUInt32NoTag(MapEntryLite.computeSerializedSize(t02, entry.getKey(), entry.getValue()));
            MapEntryLite.writeTo(this.output, t02, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.protobuf.A2
    public void writeMessage(int i7, Object obj) throws IOException {
        this.output.writeMessage(i7, (MessageLite) obj);
    }

    @Override // com.google.protobuf.A2
    public void writeMessageList(int i7, List<?> list) throws IOException {
        for (int i9 = 0; i9 < list.size(); i9++) {
            writeMessage(i7, list.get(i9));
        }
    }

    @Override // com.google.protobuf.A2
    public final void writeMessageSetItem(int i7, Object obj) throws IOException {
        if (obj instanceof ByteString) {
            this.output.writeRawMessageSetExtension(i7, (ByteString) obj);
        } else {
            this.output.writeMessageSetExtension(i7, (MessageLite) obj);
        }
    }

    @Override // com.google.protobuf.A2
    public void writeSFixed32(int i7, int i9) throws IOException {
        this.output.writeSFixed32(i7, i9);
    }

    @Override // com.google.protobuf.A2
    public void writeSFixed32List(int i7, List<Integer> list, boolean z3) throws IOException {
        int i9 = 0;
        if (!z3) {
            while (i9 < list.size()) {
                this.output.writeSFixed32(i7, list.get(i9).intValue());
                i9++;
            }
            return;
        }
        this.output.writeTag(i7, 2);
        int iComputeSFixed32SizeNoTag = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iComputeSFixed32SizeNoTag += CodedOutputStream.computeSFixed32SizeNoTag(list.get(i10).intValue());
        }
        this.output.writeUInt32NoTag(iComputeSFixed32SizeNoTag);
        while (i9 < list.size()) {
            this.output.writeSFixed32NoTag(list.get(i9).intValue());
            i9++;
        }
    }

    @Override // com.google.protobuf.A2
    public void writeSFixed64(int i7, long j) throws IOException {
        this.output.writeSFixed64(i7, j);
    }

    @Override // com.google.protobuf.A2
    public void writeSFixed64List(int i7, List<Long> list, boolean z3) throws IOException {
        int i9 = 0;
        if (!z3) {
            while (i9 < list.size()) {
                this.output.writeSFixed64(i7, list.get(i9).longValue());
                i9++;
            }
            return;
        }
        this.output.writeTag(i7, 2);
        int iComputeSFixed64SizeNoTag = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iComputeSFixed64SizeNoTag += CodedOutputStream.computeSFixed64SizeNoTag(list.get(i10).longValue());
        }
        this.output.writeUInt32NoTag(iComputeSFixed64SizeNoTag);
        while (i9 < list.size()) {
            this.output.writeSFixed64NoTag(list.get(i9).longValue());
            i9++;
        }
    }

    @Override // com.google.protobuf.A2
    public void writeSInt32(int i7, int i9) throws IOException {
        this.output.writeSInt32(i7, i9);
    }

    @Override // com.google.protobuf.A2
    public void writeSInt32List(int i7, List<Integer> list, boolean z3) throws IOException {
        int i9 = 0;
        if (!z3) {
            while (i9 < list.size()) {
                this.output.writeSInt32(i7, list.get(i9).intValue());
                i9++;
            }
            return;
        }
        this.output.writeTag(i7, 2);
        int iComputeSInt32SizeNoTag = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iComputeSInt32SizeNoTag += CodedOutputStream.computeSInt32SizeNoTag(list.get(i10).intValue());
        }
        this.output.writeUInt32NoTag(iComputeSInt32SizeNoTag);
        while (i9 < list.size()) {
            this.output.writeSInt32NoTag(list.get(i9).intValue());
            i9++;
        }
    }

    @Override // com.google.protobuf.A2
    public void writeSInt64(int i7, long j) throws IOException {
        this.output.writeSInt64(i7, j);
    }

    @Override // com.google.protobuf.A2
    public void writeSInt64List(int i7, List<Long> list, boolean z3) throws IOException {
        int i9 = 0;
        if (!z3) {
            while (i9 < list.size()) {
                this.output.writeSInt64(i7, list.get(i9).longValue());
                i9++;
            }
            return;
        }
        this.output.writeTag(i7, 2);
        int iComputeSInt64SizeNoTag = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iComputeSInt64SizeNoTag += CodedOutputStream.computeSInt64SizeNoTag(list.get(i10).longValue());
        }
        this.output.writeUInt32NoTag(iComputeSInt64SizeNoTag);
        while (i9 < list.size()) {
            this.output.writeSInt64NoTag(list.get(i9).longValue());
            i9++;
        }
    }

    @Override // com.google.protobuf.A2
    @Deprecated
    public void writeStartGroup(int i7) throws IOException {
        this.output.writeTag(i7, 3);
    }

    @Override // com.google.protobuf.A2
    public void writeString(int i7, String str) throws IOException {
        this.output.writeString(i7, str);
    }

    @Override // com.google.protobuf.A2
    public void writeStringList(int i7, List<String> list) throws IOException {
        int i9 = 0;
        if (!(list instanceof LazyStringList)) {
            while (i9 < list.size()) {
                this.output.writeString(i7, list.get(i9));
                i9++;
            }
        } else {
            LazyStringList lazyStringList = (LazyStringList) list;
            while (i9 < list.size()) {
                writeLazyString(i7, lazyStringList.getRaw(i9));
                i9++;
            }
        }
    }

    @Override // com.google.protobuf.A2
    public void writeUInt32(int i7, int i9) throws IOException {
        this.output.writeUInt32(i7, i9);
    }

    @Override // com.google.protobuf.A2
    public void writeUInt32List(int i7, List<Integer> list, boolean z3) throws IOException {
        int i9 = 0;
        if (!z3) {
            while (i9 < list.size()) {
                this.output.writeUInt32(i7, list.get(i9).intValue());
                i9++;
            }
            return;
        }
        this.output.writeTag(i7, 2);
        int iComputeUInt32SizeNoTag = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iComputeUInt32SizeNoTag += CodedOutputStream.computeUInt32SizeNoTag(list.get(i10).intValue());
        }
        this.output.writeUInt32NoTag(iComputeUInt32SizeNoTag);
        while (i9 < list.size()) {
            this.output.writeUInt32NoTag(list.get(i9).intValue());
            i9++;
        }
    }

    @Override // com.google.protobuf.A2
    public void writeUInt64(int i7, long j) throws IOException {
        this.output.writeUInt64(i7, j);
    }

    @Override // com.google.protobuf.A2
    public void writeUInt64List(int i7, List<Long> list, boolean z3) throws IOException {
        int i9 = 0;
        if (!z3) {
            while (i9 < list.size()) {
                this.output.writeUInt64(i7, list.get(i9).longValue());
                i9++;
            }
            return;
        }
        this.output.writeTag(i7, 2);
        int iComputeUInt64SizeNoTag = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iComputeUInt64SizeNoTag += CodedOutputStream.computeUInt64SizeNoTag(list.get(i10).longValue());
        }
        this.output.writeUInt32NoTag(iComputeUInt64SizeNoTag);
        while (i9 < list.size()) {
            this.output.writeUInt64NoTag(list.get(i9).longValue());
            i9++;
        }
    }

    @Override // com.google.protobuf.A2
    public void writeGroup(int i7, Object obj, InterfaceC3130y1 interfaceC3130y1) throws IOException {
        this.output.writeGroup(i7, (MessageLite) obj, interfaceC3130y1);
    }

    @Override // com.google.protobuf.A2
    public void writeMessage(int i7, Object obj, InterfaceC3130y1 interfaceC3130y1) throws IOException {
        this.output.writeMessage(i7, (MessageLite) obj, interfaceC3130y1);
    }

    @Override // com.google.protobuf.A2
    public void writeGroupList(int i7, List<?> list, InterfaceC3130y1 interfaceC3130y1) throws IOException {
        for (int i9 = 0; i9 < list.size(); i9++) {
            writeGroup(i7, list.get(i9), interfaceC3130y1);
        }
    }

    @Override // com.google.protobuf.A2
    public void writeMessageList(int i7, List<?> list, InterfaceC3130y1 interfaceC3130y1) throws IOException {
        for (int i9 = 0; i9 < list.size(); i9++) {
            writeMessage(i7, list.get(i9), interfaceC3130y1);
        }
    }
}
