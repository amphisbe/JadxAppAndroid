package com.google.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class I1 implements Iterator {
    private Iterator<Map.Entry<Comparable<Object>, Object>> lazyOverflowIterator;
    private boolean nextCalledBeforeRemove;
    private int pos;
    final /* synthetic */ K1 this$0;

    private I1(K1 k12) {
        this.this$0 = k12;
        this.pos = -1;
    }

    private Iterator<Map.Entry<Comparable<Object>, Object>> getOverflowIterator() {
        if (this.lazyOverflowIterator == null) {
            this.lazyOverflowIterator = this.this$0.overflowEntries.entrySet().iterator();
        }
        return this.lazyOverflowIterator;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.pos + 1 >= this.this$0.entryList.size()) {
            return !this.this$0.overflowEntries.isEmpty() && getOverflowIterator().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public void remove() {
        if (!this.nextCalledBeforeRemove) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.nextCalledBeforeRemove = false;
        this.this$0.checkMutable();
        if (this.pos >= this.this$0.entryList.size()) {
            getOverflowIterator().remove();
            return;
        }
        K1 k12 = this.this$0;
        int i7 = this.pos;
        this.pos = i7 - 1;
        k12.removeArrayEntryAt(i7);
    }

    @Override // java.util.Iterator
    public Map.Entry<Comparable<Object>, Object> next() {
        this.nextCalledBeforeRemove = true;
        int i7 = this.pos + 1;
        this.pos = i7;
        return i7 < this.this$0.entryList.size() ? (Map.Entry) this.this$0.entryList.get(this.pos) : getOverflowIterator().next();
    }

    public /* synthetic */ I1(K1 k12, B1 b12) {
        this(k12);
    }
}
