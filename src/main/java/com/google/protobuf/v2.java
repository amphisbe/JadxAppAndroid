package com.google.protobuf;

import com.google.protobuf.WireFormat;

/* JADX INFO: loaded from: classes3.dex */
public enum v2 extends WireFormat.FieldType {
    public v2(String str, int i7, WireFormat.JavaType javaType, int i9) {
        super(str, i7, javaType, i9, null);
    }

    @Override // com.google.protobuf.WireFormat.FieldType
    public boolean isPackable() {
        return false;
    }
}
