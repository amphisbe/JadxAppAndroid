package com.google.protobuf;

import com.google.protobuf.MessageLite;
import com.google.protobuf.WireFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.protobuf.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3091l0 {
    private K1 fields;
    private boolean hasLazyField;
    private boolean hasNestedBuilders;
    private boolean isMutable;

    public /* synthetic */ C3091l0(AbstractC3088k0 abstractC3088k0) {
        this();
    }

    private C3094m0 buildImpl(boolean z3) {
        if (this.fields.isEmpty()) {
            return C3094m0.emptySet();
        }
        this.isMutable = false;
        K1 k1CloneAllFieldsMap = this.fields;
        if (this.hasNestedBuilders) {
            k1CloneAllFieldsMap = C3094m0.cloneAllFieldsMap(k1CloneAllFieldsMap, false);
            replaceBuilders(k1CloneAllFieldsMap, z3);
        }
        C3094m0 c3094m0 = new C3094m0(k1CloneAllFieldsMap, null);
        c3094m0.hasLazyField = this.hasLazyField;
        return c3094m0;
    }

    private void ensureIsMutable() {
        if (this.isMutable) {
            return;
        }
        this.fields = C3094m0.cloneAllFieldsMap(this.fields, true);
        this.isMutable = true;
    }

    public static <T extends FieldSet$FieldDescriptorLite<T>> C3091l0 fromFieldSet(C3094m0 c3094m0) {
        C3091l0 c3091l0 = new C3091l0(C3094m0.cloneAllFieldsMap(c3094m0.fields, true));
        c3091l0.hasLazyField = c3094m0.hasLazyField;
        return c3091l0;
    }

    private void mergeFromField(Map.Entry<FieldSet$FieldDescriptorLite<Object>, Object> entry) {
        FieldSet$FieldDescriptorLite<Object> key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof LazyField) {
            value = ((LazyField) value).getValue();
        }
        if (key.isRepeated()) {
            List arrayList = (List) getFieldAllowBuilders(key);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.fields.put((Comparable<Object>) key, (Object) arrayList);
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                arrayList.add(C3094m0.cloneIfMutable(it.next()));
            }
            return;
        }
        if (key.getLiteJavaType() != WireFormat.JavaType.MESSAGE) {
            this.fields.put((Comparable<Object>) key, C3094m0.cloneIfMutable(value));
            return;
        }
        Object fieldAllowBuilders = getFieldAllowBuilders(key);
        if (fieldAllowBuilders == null) {
            this.fields.put((Comparable<Object>) key, C3094m0.cloneIfMutable(value));
        } else if (fieldAllowBuilders instanceof MessageLite.Builder) {
            key.internalMergeFrom((MessageLite.Builder) fieldAllowBuilders, (MessageLite) value);
        } else {
            this.fields.put((Comparable<Object>) key, (Object) key.internalMergeFrom(((MessageLite) fieldAllowBuilders).toBuilder(), (MessageLite) value).build());
        }
    }

    private static Object replaceBuilder(Object obj, boolean z3) {
        if (!(obj instanceof MessageLite.Builder)) {
            return obj;
        }
        MessageLite.Builder builder = (MessageLite.Builder) obj;
        return z3 ? builder.buildPartial() : builder.build();
    }

    private static <T extends FieldSet$FieldDescriptorLite<T>> void replaceBuilders(K1 k12, boolean z3) {
        for (int i7 = 0; i7 < k12.getNumArrayEntries(); i7++) {
            replaceBuilders(k12.getArrayEntryAt(i7), z3);
        }
        Iterator<Map.Entry<Comparable<Object>, Object>> it = k12.getOverflowEntries().iterator();
        while (it.hasNext()) {
            replaceBuilders(it.next(), z3);
        }
    }

    private void verifyType(FieldSet$FieldDescriptorLite<Object> fieldSet$FieldDescriptorLite, Object obj) {
        if (C3094m0.isValidType(fieldSet$FieldDescriptorLite.getLiteType(), obj)) {
            return;
        }
        if (fieldSet$FieldDescriptorLite.getLiteType().getJavaType() != WireFormat.JavaType.MESSAGE || !(obj instanceof MessageLite.Builder)) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(fieldSet$FieldDescriptorLite.getNumber()), fieldSet$FieldDescriptorLite.getLiteType().getJavaType(), obj.getClass().getName()));
        }
    }

    public void addRepeatedField(FieldSet$FieldDescriptorLite<Object> fieldSet$FieldDescriptorLite, Object obj) {
        List arrayList;
        ensureIsMutable();
        if (!fieldSet$FieldDescriptorLite.isRepeated()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        this.hasNestedBuilders = this.hasNestedBuilders || (obj instanceof MessageLite.Builder);
        verifyType(fieldSet$FieldDescriptorLite, obj);
        Object fieldAllowBuilders = getFieldAllowBuilders(fieldSet$FieldDescriptorLite);
        if (fieldAllowBuilders == null) {
            arrayList = new ArrayList();
            this.fields.put((Comparable<Object>) fieldSet$FieldDescriptorLite, (Object) arrayList);
        } else {
            arrayList = (List) fieldAllowBuilders;
        }
        arrayList.add(obj);
    }

    public C3094m0 build() {
        return buildImpl(false);
    }

    public C3094m0 buildPartial() {
        return buildImpl(true);
    }

    public void clearField(FieldSet$FieldDescriptorLite<Object> fieldSet$FieldDescriptorLite) {
        ensureIsMutable();
        this.fields.remove(fieldSet$FieldDescriptorLite);
        if (this.fields.isEmpty()) {
            this.hasLazyField = false;
        }
    }

    public Map<FieldSet$FieldDescriptorLite<Object>, Object> getAllFields() {
        if (!this.hasLazyField) {
            return this.fields.isImmutable() ? this.fields : Collections.unmodifiableMap(this.fields);
        }
        K1 k1CloneAllFieldsMap = C3094m0.cloneAllFieldsMap(this.fields, false);
        if (this.fields.isImmutable()) {
            k1CloneAllFieldsMap.makeImmutable();
        } else {
            replaceBuilders(k1CloneAllFieldsMap, true);
        }
        return k1CloneAllFieldsMap;
    }

    public Object getField(FieldSet$FieldDescriptorLite<Object> fieldSet$FieldDescriptorLite) {
        return replaceBuilders(fieldSet$FieldDescriptorLite, getFieldAllowBuilders(fieldSet$FieldDescriptorLite), true);
    }

    public Object getFieldAllowBuilders(FieldSet$FieldDescriptorLite<Object> fieldSet$FieldDescriptorLite) {
        Object obj = this.fields.get(fieldSet$FieldDescriptorLite);
        return obj instanceof LazyField ? ((LazyField) obj).getValue() : obj;
    }

    public Object getRepeatedField(FieldSet$FieldDescriptorLite<Object> fieldSet$FieldDescriptorLite, int i7) {
        if (this.hasNestedBuilders) {
            ensureIsMutable();
        }
        return replaceBuilder(getRepeatedFieldAllowBuilders(fieldSet$FieldDescriptorLite, i7), true);
    }

    public Object getRepeatedFieldAllowBuilders(FieldSet$FieldDescriptorLite<Object> fieldSet$FieldDescriptorLite, int i7) {
        if (!fieldSet$FieldDescriptorLite.isRepeated()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object fieldAllowBuilders = getFieldAllowBuilders(fieldSet$FieldDescriptorLite);
        if (fieldAllowBuilders != null) {
            return ((List) fieldAllowBuilders).get(i7);
        }
        throw new IndexOutOfBoundsException();
    }

    public int getRepeatedFieldCount(FieldSet$FieldDescriptorLite<Object> fieldSet$FieldDescriptorLite) {
        if (!fieldSet$FieldDescriptorLite.isRepeated()) {
            throw new IllegalArgumentException("getRepeatedFieldCount() can only be called on repeated fields.");
        }
        Object fieldAllowBuilders = getFieldAllowBuilders(fieldSet$FieldDescriptorLite);
        if (fieldAllowBuilders == null) {
            return 0;
        }
        return ((List) fieldAllowBuilders).size();
    }

    public boolean hasField(FieldSet$FieldDescriptorLite<Object> fieldSet$FieldDescriptorLite) {
        if (fieldSet$FieldDescriptorLite.isRepeated()) {
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }
        return this.fields.get(fieldSet$FieldDescriptorLite) != null;
    }

    public boolean isInitialized() {
        for (int i7 = 0; i7 < this.fields.getNumArrayEntries(); i7++) {
            if (!C3094m0.isInitialized(this.fields.getArrayEntryAt(i7))) {
                return false;
            }
        }
        Iterator<Map.Entry<Comparable<Object>, Object>> it = this.fields.getOverflowEntries().iterator();
        while (it.hasNext()) {
            if (!C3094m0.isInitialized(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void mergeFrom(C3094m0 c3094m0) {
        ensureIsMutable();
        for (int i7 = 0; i7 < c3094m0.fields.getNumArrayEntries(); i7++) {
            mergeFromField(c3094m0.fields.getArrayEntryAt(i7));
        }
        Iterator<Map.Entry<Comparable<Object>, Object>> it = c3094m0.fields.getOverflowEntries().iterator();
        while (it.hasNext()) {
            mergeFromField(it.next());
        }
    }

    public void setField(FieldSet$FieldDescriptorLite<Object> fieldSet$FieldDescriptorLite, Object obj) {
        ensureIsMutable();
        if (!fieldSet$FieldDescriptorLite.isRepeated()) {
            verifyType(fieldSet$FieldDescriptorLite, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList((List) obj);
            for (Object obj2 : arrayList) {
                verifyType(fieldSet$FieldDescriptorLite, obj2);
                this.hasNestedBuilders = this.hasNestedBuilders || (obj2 instanceof MessageLite.Builder);
            }
            obj = arrayList;
        }
        if (obj instanceof LazyField) {
            this.hasLazyField = true;
        }
        this.hasNestedBuilders = this.hasNestedBuilders || (obj instanceof MessageLite.Builder);
        this.fields.put((Comparable<Object>) fieldSet$FieldDescriptorLite, obj);
    }

    public void setRepeatedField(FieldSet$FieldDescriptorLite<Object> fieldSet$FieldDescriptorLite, int i7, Object obj) {
        ensureIsMutable();
        if (!fieldSet$FieldDescriptorLite.isRepeated()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        this.hasNestedBuilders = this.hasNestedBuilders || (obj instanceof MessageLite.Builder);
        Object fieldAllowBuilders = getFieldAllowBuilders(fieldSet$FieldDescriptorLite);
        if (fieldAllowBuilders == null) {
            throw new IndexOutOfBoundsException();
        }
        verifyType(fieldSet$FieldDescriptorLite, obj);
        ((List) fieldAllowBuilders).set(i7, obj);
    }

    private C3091l0() {
        this(K1.newFieldMap(16));
    }

    private C3091l0(K1 k12) {
        this.fields = k12;
        this.isMutable = true;
    }

    private static <T extends FieldSet$FieldDescriptorLite<T>> void replaceBuilders(Map.Entry<T, Object> entry, boolean z3) {
        entry.setValue(replaceBuilders(entry.getKey(), entry.getValue(), z3));
    }

    private static <T extends FieldSet$FieldDescriptorLite<T>> Object replaceBuilders(T t10, Object obj, boolean z3) {
        if (obj == null || t10.getLiteJavaType() != WireFormat.JavaType.MESSAGE) {
            return obj;
        }
        if (t10.isRepeated()) {
            if (obj instanceof List) {
                List arrayList = (List) obj;
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    Object obj2 = arrayList.get(i7);
                    Object objReplaceBuilder = replaceBuilder(obj2, z3);
                    if (objReplaceBuilder != obj2) {
                        if (arrayList == obj) {
                            arrayList = new ArrayList(arrayList);
                        }
                        arrayList.set(i7, objReplaceBuilder);
                    }
                }
                return arrayList;
            }
            throw new IllegalStateException("Repeated field should contains a List but actually contains type: " + obj.getClass());
        }
        return replaceBuilder(obj, z3);
    }
}
