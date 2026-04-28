package com.google.protobuf;

import java.util.AbstractList;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
public final class G0 extends AbstractList implements RandomAccess {
    private final LazyStringArrayList list;

    public G0(LazyStringArrayList lazyStringArrayList) {
        this.list = lazyStringArrayList;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.list.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i7, byte[] bArr) {
        this.list.add(i7, bArr);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public byte[] get(int i7) {
        return this.list.getByteArray(i7);
    }

    @Override // java.util.AbstractList, java.util.List
    public byte[] remove(int i7) {
        String strRemove = this.list.remove(i7);
        ((AbstractList) this).modCount++;
        return LazyStringArrayList.asByteArray(strRemove);
    }

    @Override // java.util.AbstractList, java.util.List
    public byte[] set(int i7, byte[] bArr) {
        Object andReturn = this.list.setAndReturn(i7, bArr);
        ((AbstractList) this).modCount++;
        return LazyStringArrayList.asByteArray(andReturn);
    }
}
