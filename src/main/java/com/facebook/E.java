package com.facebook;

import android.os.Handler;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class E extends AbstractList {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicInteger f19409e = new AtomicInteger();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Handler f19410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f19412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f19413d;

    public E(Collection requests) {
        Intrinsics.checkNotNullParameter(requests, "requests");
        this.f19411b = String.valueOf(Integer.valueOf(f19409e.incrementAndGet()));
        this.f19413d = new ArrayList();
        this.f19412c = new ArrayList(requests);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i7, Object obj) {
        C element = (C) obj;
        Intrinsics.checkNotNullParameter(element, "element");
        this.f19412c.add(i7, element);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f19412c.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof C) {
            return super.contains((C) obj);
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i7) {
        return (C) this.f19412c.get(i7);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj == null ? true : obj instanceof C) {
            return super.indexOf((C) obj);
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj == null ? true : obj instanceof C) {
            return super.lastIndexOf((C) obj);
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj == null ? true : obj instanceof C) {
            return super.remove((C) obj);
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i7, Object obj) {
        C element = (C) obj;
        Intrinsics.checkNotNullParameter(element, "element");
        return (C) this.f19412c.set(i7, element);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f19412c.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i7) {
        return (C) this.f19412c.remove(i7);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        C element = (C) obj;
        Intrinsics.checkNotNullParameter(element, "element");
        return this.f19412c.add(element);
    }

    public E(C... requests) {
        Intrinsics.checkNotNullParameter(requests, "requests");
        this.f19411b = String.valueOf(Integer.valueOf(f19409e.incrementAndGet()));
        this.f19413d = new ArrayList();
        this.f19412c = new ArrayList(Yb.d.I(requests));
    }
}
