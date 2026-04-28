package com.google.protobuf;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLite;
import com.google.protobuf.WireFormat;

/* JADX INFO: renamed from: com.google.protobuf.t0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3114t0 implements FieldSet$FieldDescriptorLite {
    final Internal.EnumLiteMap<?> enumTypeMap;
    final boolean isPacked;
    final boolean isRepeated;
    final int number;
    final WireFormat.FieldType type;

    public C3114t0(Internal.EnumLiteMap<?> enumLiteMap, int i7, WireFormat.FieldType fieldType, boolean z3, boolean z7) {
        this.enumTypeMap = enumLiteMap;
        this.number = i7;
        this.type = fieldType;
        this.isRepeated = z3;
        this.isPacked = z7;
    }

    @Override // com.google.protobuf.FieldSet$FieldDescriptorLite
    public Internal.EnumLiteMap<?> getEnumType() {
        return this.enumTypeMap;
    }

    @Override // com.google.protobuf.FieldSet$FieldDescriptorLite
    public WireFormat.JavaType getLiteJavaType() {
        return this.type.getJavaType();
    }

    @Override // com.google.protobuf.FieldSet$FieldDescriptorLite
    public WireFormat.FieldType getLiteType() {
        return this.type;
    }

    @Override // com.google.protobuf.FieldSet$FieldDescriptorLite
    public int getNumber() {
        return this.number;
    }

    @Override // com.google.protobuf.FieldSet$FieldDescriptorLite
    public MessageLite.Builder internalMergeFrom(MessageLite.Builder builder, MessageLite messageLite) {
        return ((GeneratedMessageLite.Builder) builder).mergeFrom((GeneratedMessageLite) messageLite);
    }

    @Override // com.google.protobuf.FieldSet$FieldDescriptorLite
    public boolean isPacked() {
        return this.isPacked;
    }

    @Override // com.google.protobuf.FieldSet$FieldDescriptorLite
    public boolean isRepeated() {
        return this.isRepeated;
    }

    @Override // java.lang.Comparable
    public int compareTo(C3114t0 c3114t0) {
        return this.number - c3114t0.number;
    }
}
