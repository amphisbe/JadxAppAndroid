package com.google.protobuf;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public interface A2 {
    Writer$FieldOrder fieldOrder();

    void writeBool(int i7, boolean z3) throws IOException;

    void writeBoolList(int i7, List<Boolean> list, boolean z3) throws IOException;

    void writeBytes(int i7, ByteString byteString) throws IOException;

    void writeBytesList(int i7, List<ByteString> list) throws IOException;

    void writeDouble(int i7, double d9) throws IOException;

    void writeDoubleList(int i7, List<Double> list, boolean z3) throws IOException;

    @Deprecated
    void writeEndGroup(int i7) throws IOException;

    void writeEnum(int i7, int i9) throws IOException;

    void writeEnumList(int i7, List<Integer> list, boolean z3) throws IOException;

    void writeFixed32(int i7, int i9) throws IOException;

    void writeFixed32List(int i7, List<Integer> list, boolean z3) throws IOException;

    void writeFixed64(int i7, long j) throws IOException;

    void writeFixed64List(int i7, List<Long> list, boolean z3) throws IOException;

    void writeFloat(int i7, float f5) throws IOException;

    void writeFloatList(int i7, List<Float> list, boolean z3) throws IOException;

    @Deprecated
    void writeGroup(int i7, Object obj) throws IOException;

    @Deprecated
    void writeGroup(int i7, Object obj, InterfaceC3130y1 interfaceC3130y1) throws IOException;

    @Deprecated
    void writeGroupList(int i7, List<?> list) throws IOException;

    @Deprecated
    void writeGroupList(int i7, List<?> list, InterfaceC3130y1 interfaceC3130y1) throws IOException;

    void writeInt32(int i7, int i9) throws IOException;

    void writeInt32List(int i7, List<Integer> list, boolean z3) throws IOException;

    void writeInt64(int i7, long j) throws IOException;

    void writeInt64List(int i7, List<Long> list, boolean z3) throws IOException;

    <K, V> void writeMap(int i7, T0 t02, Map<K, V> map) throws IOException;

    void writeMessage(int i7, Object obj) throws IOException;

    void writeMessage(int i7, Object obj, InterfaceC3130y1 interfaceC3130y1) throws IOException;

    void writeMessageList(int i7, List<?> list) throws IOException;

    void writeMessageList(int i7, List<?> list, InterfaceC3130y1 interfaceC3130y1) throws IOException;

    void writeMessageSetItem(int i7, Object obj) throws IOException;

    void writeSFixed32(int i7, int i9) throws IOException;

    void writeSFixed32List(int i7, List<Integer> list, boolean z3) throws IOException;

    void writeSFixed64(int i7, long j) throws IOException;

    void writeSFixed64List(int i7, List<Long> list, boolean z3) throws IOException;

    void writeSInt32(int i7, int i9) throws IOException;

    void writeSInt32List(int i7, List<Integer> list, boolean z3) throws IOException;

    void writeSInt64(int i7, long j) throws IOException;

    void writeSInt64List(int i7, List<Long> list, boolean z3) throws IOException;

    @Deprecated
    void writeStartGroup(int i7) throws IOException;

    void writeString(int i7, String str) throws IOException;

    void writeStringList(int i7, List<String> list) throws IOException;

    void writeUInt32(int i7, int i9) throws IOException;

    void writeUInt32List(int i7, List<Integer> list, boolean z3) throws IOException;

    void writeUInt64(int i7, long j) throws IOException;

    void writeUInt64List(int i7, List<Long> list, boolean z3) throws IOException;
}
