package com.google.protobuf;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class B1 extends K1 {
    public B1(int i7) {
        super(i7, null);
    }

    @Override // com.google.protobuf.K1
    public void makeImmutable() {
        if (!isImmutable()) {
            for (int i7 = 0; i7 < getNumArrayEntries(); i7++) {
                Map.Entry<Comparable<Object>, Object> arrayEntryAt = getArrayEntryAt(i7);
                if (((FieldSet$FieldDescriptorLite) arrayEntryAt.getKey()).isRepeated()) {
                    arrayEntryAt.setValue(Collections.unmodifiableList((List) arrayEntryAt.getValue()));
                }
            }
            for (Map.Entry<Comparable<Object>, Object> entry : getOverflowEntries()) {
                if (((FieldSet$FieldDescriptorLite) entry.getKey()).isRepeated()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.makeImmutable();
    }

    @Override // com.google.protobuf.K1, java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        return super.put((Comparable<Object>) obj, obj2);
    }
}
