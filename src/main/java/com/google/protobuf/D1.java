package com.google.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class D1 extends J1 {
    final /* synthetic */ K1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private D1(K1 k12) {
        super(k12, null);
        this.this$0 = k12;
    }

    @Override // com.google.protobuf.J1, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<Map.Entry<Comparable<Object>, Object>> iterator() {
        return new C1(this.this$0, null);
    }

    public /* synthetic */ D1(K1 k12, B1 b12) {
        this(k12);
    }
}
