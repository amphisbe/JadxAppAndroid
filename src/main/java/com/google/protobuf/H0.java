package com.google.protobuf;

import java.util.AbstractList;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
public final class H0 extends AbstractList implements RandomAccess {
    private final LazyStringArrayList list;

    public H0(LazyStringArrayList lazyStringArrayList) {
        this.list = lazyStringArrayList;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.list.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i7, ByteString byteString) {
        this.list.add(i7, byteString);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public ByteString get(int i7) {
        return this.list.getByteString(i7);
    }

    @Override // java.util.AbstractList, java.util.List
    public ByteString remove(int i7) {
        String strRemove = this.list.remove(i7);
        ((AbstractList) this).modCount++;
        return LazyStringArrayList.asByteString(strRemove);
    }

    @Override // java.util.AbstractList, java.util.List
    public ByteString set(int i7, ByteString byteString) {
        Object andReturn = this.list.setAndReturn(i7, byteString);
        ((AbstractList) this).modCount++;
        return LazyStringArrayList.asByteString(andReturn);
    }
}
