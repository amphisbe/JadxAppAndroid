package com.google.protobuf;

import com.google.protobuf.Internal;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class A0 extends AbstractSet {
    private final Set<Map.Entry<Object, Object>> realSet;
    final /* synthetic */ Internal.MapAdapter this$0;

    public A0(Internal.MapAdapter mapAdapter, Set<Map.Entry<Object, Object>> set) {
        this.this$0 = mapAdapter;
        this.realSet = set;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<Map.Entry<Object, Object>> iterator() {
        return new C3132z0(this.this$0, this.realSet.iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.realSet.size();
    }
}
