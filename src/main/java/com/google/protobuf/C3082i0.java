package com.google.protobuf;

import com.google.protobuf.Internal;
import m.AbstractC3879d;

/* JADX INFO: renamed from: com.google.protobuf.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3082i0 implements Comparable {
    private final java.lang.reflect.Field cachedSizeField;
    private final boolean enforceUtf8;
    private final Internal.EnumVerifier enumVerifier;
    private final java.lang.reflect.Field field;
    private final int fieldNumber;
    private final Object mapDefaultEntry;
    private final Class<?> messageClass;
    private final C3095m1 oneof;
    private final Class<?> oneofStoredType;
    private final java.lang.reflect.Field presenceField;
    private final int presenceMask;
    private final boolean required;
    private final FieldType type;

    private C3082i0(java.lang.reflect.Field field, int i7, FieldType fieldType, Class<?> cls, java.lang.reflect.Field field2, int i9, boolean z3, boolean z7, C3095m1 c3095m1, Class<?> cls2, Object obj, Internal.EnumVerifier enumVerifier, java.lang.reflect.Field field3) {
        this.field = field;
        this.type = fieldType;
        this.messageClass = cls;
        this.fieldNumber = i7;
        this.presenceField = field2;
        this.presenceMask = i9;
        this.required = z3;
        this.enforceUtf8 = z7;
        this.oneof = c3095m1;
        this.oneofStoredType = cls2;
        this.mapDefaultEntry = obj;
        this.enumVerifier = enumVerifier;
        this.cachedSizeField = field3;
    }

    private static void checkFieldNumber(int i7) {
        if (i7 <= 0) {
            throw new IllegalArgumentException(AbstractC3879d.k(i7, "fieldNumber must be positive: "));
        }
    }

    public static C3082i0 forExplicitPresenceField(java.lang.reflect.Field field, int i7, FieldType fieldType, java.lang.reflect.Field field2, int i9, boolean z3, Internal.EnumVerifier enumVerifier) {
        checkFieldNumber(i7);
        Internal.checkNotNull(field, "field");
        Internal.checkNotNull(fieldType, "fieldType");
        Internal.checkNotNull(field2, "presenceField");
        if (field2 == null || isExactlyOneBitSet(i9)) {
            return new C3082i0(field, i7, fieldType, null, field2, i9, false, z3, null, null, null, enumVerifier, null);
        }
        throw new IllegalArgumentException(AbstractC3879d.k(i9, "presenceMask must have exactly one bit set: "));
    }

    public static C3082i0 forField(java.lang.reflect.Field field, int i7, FieldType fieldType, boolean z3) {
        checkFieldNumber(i7);
        Internal.checkNotNull(field, "field");
        Internal.checkNotNull(fieldType, "fieldType");
        if (fieldType == FieldType.MESSAGE_LIST || fieldType == FieldType.GROUP_LIST) {
            throw new IllegalStateException("Shouldn't be called for repeated message fields.");
        }
        return new C3082i0(field, i7, fieldType, null, null, 0, false, z3, null, null, null, null, null);
    }

    public static C3082i0 forFieldWithEnumVerifier(java.lang.reflect.Field field, int i7, FieldType fieldType, Internal.EnumVerifier enumVerifier) {
        checkFieldNumber(i7);
        Internal.checkNotNull(field, "field");
        return new C3082i0(field, i7, fieldType, null, null, 0, false, false, null, null, null, enumVerifier, null);
    }

    public static C3082i0 forLegacyRequiredField(java.lang.reflect.Field field, int i7, FieldType fieldType, java.lang.reflect.Field field2, int i9, boolean z3, Internal.EnumVerifier enumVerifier) {
        checkFieldNumber(i7);
        Internal.checkNotNull(field, "field");
        Internal.checkNotNull(fieldType, "fieldType");
        Internal.checkNotNull(field2, "presenceField");
        if (field2 == null || isExactlyOneBitSet(i9)) {
            return new C3082i0(field, i7, fieldType, null, field2, i9, true, z3, null, null, null, enumVerifier, null);
        }
        throw new IllegalArgumentException(AbstractC3879d.k(i9, "presenceMask must have exactly one bit set: "));
    }

    public static C3082i0 forMapField(java.lang.reflect.Field field, int i7, Object obj, Internal.EnumVerifier enumVerifier) {
        Internal.checkNotNull(obj, "mapDefaultEntry");
        checkFieldNumber(i7);
        Internal.checkNotNull(field, "field");
        return new C3082i0(field, i7, FieldType.MAP, null, null, 0, false, true, null, null, obj, enumVerifier, null);
    }

    public static C3082i0 forOneofMemberField(int i7, FieldType fieldType, C3095m1 c3095m1, Class<?> cls, boolean z3, Internal.EnumVerifier enumVerifier) {
        checkFieldNumber(i7);
        Internal.checkNotNull(fieldType, "fieldType");
        Internal.checkNotNull(c3095m1, "oneof");
        Internal.checkNotNull(cls, "oneofStoredType");
        if (fieldType.isScalar()) {
            return new C3082i0(null, i7, fieldType, null, null, 0, false, z3, c3095m1, cls, null, enumVerifier, null);
        }
        throw new IllegalArgumentException("Oneof is only supported for scalar fields. Field " + i7 + " is of type " + fieldType);
    }

    public static C3082i0 forPackedField(java.lang.reflect.Field field, int i7, FieldType fieldType, java.lang.reflect.Field field2) {
        checkFieldNumber(i7);
        Internal.checkNotNull(field, "field");
        Internal.checkNotNull(fieldType, "fieldType");
        if (fieldType == FieldType.MESSAGE_LIST || fieldType == FieldType.GROUP_LIST) {
            throw new IllegalStateException("Shouldn't be called for repeated message fields.");
        }
        return new C3082i0(field, i7, fieldType, null, null, 0, false, false, null, null, null, null, field2);
    }

    public static C3082i0 forPackedFieldWithEnumVerifier(java.lang.reflect.Field field, int i7, FieldType fieldType, Internal.EnumVerifier enumVerifier, java.lang.reflect.Field field2) {
        checkFieldNumber(i7);
        Internal.checkNotNull(field, "field");
        return new C3082i0(field, i7, fieldType, null, null, 0, false, false, null, null, null, enumVerifier, field2);
    }

    public static C3082i0 forRepeatedMessageField(java.lang.reflect.Field field, int i7, FieldType fieldType, Class<?> cls) {
        checkFieldNumber(i7);
        Internal.checkNotNull(field, "field");
        Internal.checkNotNull(fieldType, "fieldType");
        Internal.checkNotNull(cls, "messageClass");
        return new C3082i0(field, i7, fieldType, cls, null, 0, false, false, null, null, null, null, null);
    }

    private static boolean isExactlyOneBitSet(int i7) {
        return i7 != 0 && (i7 & (i7 + (-1))) == 0;
    }

    public static FieldInfo$Builder newBuilder() {
        return new FieldInfo$Builder(null);
    }

    public java.lang.reflect.Field getCachedSizeField() {
        return this.cachedSizeField;
    }

    public Internal.EnumVerifier getEnumVerifier() {
        return this.enumVerifier;
    }

    public java.lang.reflect.Field getField() {
        return this.field;
    }

    public int getFieldNumber() {
        return this.fieldNumber;
    }

    public Class<?> getListElementType() {
        return this.messageClass;
    }

    public Object getMapDefaultEntry() {
        return this.mapDefaultEntry;
    }

    public Class<?> getMessageFieldClass() {
        int i7 = AbstractC3079h0.$SwitchMap$com$google$protobuf$FieldType[this.type.ordinal()];
        if (i7 == 1 || i7 == 2) {
            java.lang.reflect.Field field = this.field;
            return field != null ? field.getType() : this.oneofStoredType;
        }
        if (i7 == 3 || i7 == 4) {
            return this.messageClass;
        }
        return null;
    }

    public C3095m1 getOneof() {
        return this.oneof;
    }

    public Class<?> getOneofStoredType() {
        return this.oneofStoredType;
    }

    public java.lang.reflect.Field getPresenceField() {
        return this.presenceField;
    }

    public int getPresenceMask() {
        return this.presenceMask;
    }

    public FieldType getType() {
        return this.type;
    }

    public boolean isEnforceUtf8() {
        return this.enforceUtf8;
    }

    public boolean isRequired() {
        return this.required;
    }

    @Override // java.lang.Comparable
    public int compareTo(C3082i0 c3082i0) {
        return this.fieldNumber - c3082i0.fieldNumber;
    }
}
