package io.objectbox.relation;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes4.dex */
public class ToMany<TARGET> implements List<TARGET>, Serializable {
    private static final long serialVersionUID = 2367317778240689006L;

    @Override // java.util.List
    public final synchronized void add(int i7, Object obj) {
        throw null;
    }

    @Override // java.util.List
    public final synchronized boolean addAll(int i7, Collection collection) {
        throw null;
    }

    public final void b() {
        throw null;
    }

    @Override // java.util.List, java.util.Collection
    public final synchronized void clear() {
        throw null;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        b();
        throw null;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        b();
        throw null;
    }

    @Override // java.util.List
    public final Object get(int i7) {
        b();
        throw null;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        b();
        throw null;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        b();
        throw null;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        b();
        throw null;
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        b();
        throw null;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        b();
        throw null;
    }

    @Override // java.util.List
    public final synchronized Object remove(int i7) {
        throw null;
    }

    @Override // java.util.List, java.util.Collection
    public final synchronized boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        if (it.hasNext()) {
            remove(it.next());
            throw null;
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final synchronized boolean retainAll(Collection collection) {
        throw null;
    }

    @Override // java.util.List
    public final synchronized Object set(int i7, Object obj) {
        throw null;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        b();
        throw null;
    }

    @Override // java.util.List
    public final List subList(int i7, int i9) {
        b();
        throw null;
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        b();
        throw null;
    }

    @Override // java.util.List, java.util.Collection
    public final synchronized boolean add(Object obj) {
        throw null;
    }

    @Override // java.util.List, java.util.Collection
    public final synchronized boolean addAll(Collection collection) {
        throw null;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i7) {
        b();
        throw null;
    }

    @Override // java.util.List, java.util.Collection
    public final synchronized boolean remove(Object obj) {
        throw null;
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        b();
        throw null;
    }
}
