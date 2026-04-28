package com.google.protobuf;

import com.google.protobuf.WireFormat;

/* JADX INFO: loaded from: classes3.dex */
public final class T0 {
    public final Object defaultKey;
    public final Object defaultValue;
    public final WireFormat.FieldType keyType;
    public final WireFormat.FieldType valueType;

    public T0(WireFormat.FieldType fieldType, Object obj, WireFormat.FieldType fieldType2, Object obj2) {
        this.keyType = fieldType;
        this.defaultKey = obj;
        this.valueType = fieldType2;
        this.defaultValue = obj2;
    }
}
