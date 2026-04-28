package com.google.protobuf;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class C1 implements Iterator {
    private Iterator<Map.Entry<Comparable<Object>, Object>> lazyOverflowIterator;
    private int pos;
    final /* synthetic */ K1 this$0;

    private C1(K1 k12) {
        this.this$0 = k12;
        this.pos = k12.entryList.size();
    }

    private Iterator<Map.Entry<Comparable<Object>, Object>> getOverflowIterator() {
        if (this.lazyOverflowIterator == null) {
            this.lazyOverflowIterator = this.this$0.overflowEntriesDescending.entrySet().iterator();
        }
        return this.lazyOverflowIterator;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i7 = this.pos;
        return (i7 > 0 && i7 <= this.this$0.entryList.size()) || getOverflowIterator().hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator
    public Map.Entry<Comparable<Object>, Object> next() {
        if (getOverflowIterator().hasNext()) {
            return getOverflowIterator().next();
        }
        List list = this.this$0.entryList;
        int i7 = this.pos - 1;
        this.pos = i7;
        return (Map.Entry) list.get(i7);
    }

    public /* synthetic */ C1(K1 k12, B1 b12) {
        this(k12);
    }
}
