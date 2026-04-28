package com.google.protobuf;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class d2 implements Iterator {
    Iterator<String> iter;
    final /* synthetic */ UnmodifiableLazyStringList this$0;

    public d2(UnmodifiableLazyStringList unmodifiableLazyStringList) {
        this.this$0 = unmodifiableLazyStringList;
        this.iter = unmodifiableLazyStringList.list.iterator();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.iter.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator
    public String next() {
        return this.iter.next();
    }
}
