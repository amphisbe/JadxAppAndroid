package com.kwai.network.a;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.AbstractQueue;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes3.dex */
public class ob<E> extends AbstractQueue<E> implements mb<E>, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient c<E> f22909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient c<E> f22910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient int f22911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f22912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ReentrantLock f22913e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Condition f22914f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Condition f22915g;

    public abstract class a implements Iterator<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c<E> f22916a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public E f22917b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public c<E> f22918c;

        public a() {
            ReentrantLock reentrantLock = ob.this.f22913e;
            reentrantLock.lock();
            try {
                c<E> cVarA = a();
                this.f22916a = cVarA;
                this.f22917b = cVarA == null ? null : cVarA.f22921a;
            } finally {
                reentrantLock.unlock();
            }
        }

        public abstract c<E> a();

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f22916a != null;
        }

        @Override // java.util.Iterator
        public E next() {
            c<E> cVar;
            E e2;
            c<E> cVar2 = this.f22916a;
            if (cVar2 == null) {
                throw new NoSuchElementException();
            }
            this.f22918c = cVar2;
            E e10 = this.f22917b;
            ReentrantLock reentrantLock = ob.this.f22913e;
            reentrantLock.lock();
            try {
                c<E> cVar3 = this.f22916a;
                while (true) {
                    cVar = cVar3.f22923c;
                    e2 = null;
                    if (cVar != null) {
                        if (cVar.f22921a != null) {
                            break;
                        }
                        if (cVar == cVar3) {
                            cVar = ob.this.f22909a;
                            break;
                        }
                        cVar3 = cVar;
                    } else {
                        cVar = null;
                        break;
                    }
                }
                this.f22916a = cVar;
                if (cVar != null) {
                    e2 = cVar.f22921a;
                }
                this.f22917b = e2;
                return e10;
            } finally {
                reentrantLock.unlock();
            }
        }

        @Override // java.util.Iterator
        public void remove() {
            c<E> cVar = this.f22918c;
            if (cVar == null) {
                throw new IllegalStateException();
            }
            this.f22918c = null;
            ReentrantLock reentrantLock = ob.this.f22913e;
            reentrantLock.lock();
            try {
                if (cVar.f22921a != null) {
                    ob.this.b(cVar);
                }
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    public class b extends ob<E>.a {
        public b() {
            super();
        }

        @Override // com.kwai.network.a.ob.a
        public c<E> a() {
            return ob.this.f22909a;
        }
    }

    public static final class c<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public E f22921a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c<E> f22922b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public c<E> f22923c;

        public c(E e2) {
            this.f22921a = e2;
        }
    }

    public ob() {
        this(Integer.MAX_VALUE);
    }

    public E a() {
        ReentrantLock reentrantLock = this.f22913e;
        reentrantLock.lock();
        try {
            c<E> cVar = this.f22909a;
            return cVar == null ? null : cVar.f22921a;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, java.util.Queue, java.util.concurrent.BlockingQueue
    public boolean add(E e2) {
        e2.getClass();
        c<E> cVar = new c<>(e2);
        ReentrantLock reentrantLock = this.f22913e;
        reentrantLock.lock();
        try {
            if (a((c) cVar)) {
                return true;
            }
            throw new IllegalStateException("Deque full");
        } finally {
            reentrantLock.unlock();
        }
    }

    public final E b() {
        c<E> cVar = this.f22909a;
        if (cVar == null) {
            return null;
        }
        c<E> cVar2 = cVar.f22923c;
        E e2 = cVar.f22921a;
        cVar.f22921a = null;
        cVar.f22923c = cVar;
        this.f22909a = cVar2;
        if (cVar2 == null) {
            this.f22910b = null;
        } else {
            cVar2.f22922b = null;
        }
        this.f22911c--;
        this.f22915g.signal();
        return e2;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        ReentrantLock reentrantLock = this.f22913e;
        reentrantLock.lock();
        try {
            c<E> cVar = this.f22909a;
            while (cVar != null) {
                cVar.f22921a = null;
                c<E> cVar2 = cVar.f22923c;
                cVar.f22922b = null;
                cVar.f22923c = null;
                cVar = cVar2;
            }
            this.f22910b = null;
            this.f22909a = null;
            this.f22911c = 0;
            this.f22915g.signalAll();
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.concurrent.BlockingQueue
    public boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        ReentrantLock reentrantLock = this.f22913e;
        reentrantLock.lock();
        try {
            for (c<E> cVar = this.f22909a; cVar != null; cVar = cVar.f22923c) {
                if (obj.equals(cVar.f22921a)) {
                    reentrantLock.unlock();
                    return true;
                }
            }
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection<? super E> collection) {
        return drainTo(collection, Integer.MAX_VALUE);
    }

    @Override // java.util.AbstractQueue, java.util.Queue
    public E element() {
        E eA = a();
        if (eA != null) {
            return eA;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return new b();
    }

    @Override // java.util.concurrent.BlockingQueue
    public boolean offer(E e2, long j, TimeUnit timeUnit) throws InterruptedException {
        e2.getClass();
        c<E> cVar = new c<>(e2);
        long nanos = timeUnit.toNanos(j);
        ReentrantLock reentrantLock = this.f22913e;
        reentrantLock.lockInterruptibly();
        while (!a((c) cVar)) {
            try {
                if (nanos <= 0) {
                    reentrantLock.unlock();
                    return false;
                }
                nanos = this.f22915g.awaitNanos(nanos);
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        reentrantLock.unlock();
        return true;
    }

    @Override // java.util.Queue
    public E peek() {
        return a();
    }

    @Override // java.util.Queue
    public E poll() {
        ReentrantLock reentrantLock = this.f22913e;
        reentrantLock.lock();
        try {
            return b();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public void put(E e2) {
        e2.getClass();
        c<E> cVar = new c<>(e2);
        ReentrantLock reentrantLock = this.f22913e;
        reentrantLock.lock();
        while (!a((c) cVar)) {
            try {
                this.f22915g.await();
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public int remainingCapacity() {
        ReentrantLock reentrantLock = this.f22913e;
        reentrantLock.lock();
        try {
            return this.f22912d - this.f22911c;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.concurrent.BlockingQueue
    public boolean remove(Object obj) {
        if (obj == null) {
            return false;
        }
        ReentrantLock reentrantLock = this.f22913e;
        reentrantLock.lock();
        try {
            for (c<E> cVar = this.f22909a; cVar != null; cVar = cVar.f22923c) {
                if (obj.equals(cVar.f22921a)) {
                    b(cVar);
                    reentrantLock.unlock();
                    return true;
                }
            }
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        ReentrantLock reentrantLock = this.f22913e;
        reentrantLock.lock();
        try {
            return this.f22911c;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public E take() {
        ReentrantLock reentrantLock = this.f22913e;
        reentrantLock.lock();
        while (true) {
            try {
                E eB = b();
                if (eB != null) {
                    return eB;
                }
                this.f22914f.await();
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        ReentrantLock reentrantLock = this.f22913e;
        reentrantLock.lock();
        try {
            Object[] objArr = new Object[this.f22911c];
            c<E> cVar = this.f22909a;
            int i7 = 0;
            while (cVar != null) {
                int i9 = i7 + 1;
                objArr[i7] = cVar.f22921a;
                cVar = cVar.f22923c;
                i7 = i9;
            }
            return objArr;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        ReentrantLock reentrantLock = this.f22913e;
        reentrantLock.lock();
        try {
            c<E> cVar = this.f22909a;
            if (cVar == null) {
                reentrantLock.unlock();
                return "[]";
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append('[');
            while (true) {
                Object obj = cVar.f22921a;
                if (obj == this) {
                    obj = "(this Collection)";
                }
                sb2.append(obj);
                cVar = cVar.f22923c;
                if (cVar == null) {
                    sb2.append(']');
                    return sb2.toString();
                }
                sb2.append(',');
                sb2.append(' ');
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public ob(int i7) {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f22913e = reentrantLock;
        this.f22914f = reentrantLock.newCondition();
        this.f22915g = reentrantLock.newCondition();
        if (i7 <= 0) {
            throw new IllegalArgumentException();
        }
        this.f22912d = i7;
    }

    public final boolean a(c<E> cVar) {
        int i7 = this.f22911c;
        if (i7 >= this.f22912d) {
            return false;
        }
        c<E> cVar2 = this.f22910b;
        cVar.f22922b = cVar2;
        this.f22910b = cVar;
        if (this.f22909a == null) {
            this.f22909a = cVar;
        } else {
            cVar2.f22923c = cVar;
        }
        this.f22911c = i7 + 1;
        this.f22914f.signal();
        return true;
    }

    public void b(c<E> cVar) {
        c<E> cVar2 = cVar.f22922b;
        c<E> cVar3 = cVar.f22923c;
        if (cVar2 == null) {
            b();
            return;
        }
        if (cVar3 != null) {
            cVar2.f22923c = cVar3;
            cVar3.f22922b = cVar2;
            cVar.f22921a = null;
            this.f22911c--;
            this.f22915g.signal();
            return;
        }
        c<E> cVar4 = this.f22910b;
        if (cVar4 == null) {
            return;
        }
        c<E> cVar5 = cVar4.f22922b;
        cVar4.f22921a = null;
        cVar4.f22922b = cVar4;
        this.f22910b = cVar5;
        if (cVar5 == null) {
            this.f22909a = null;
        } else {
            cVar5.f22923c = null;
        }
        this.f22911c--;
        this.f22915g.signal();
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection<? super E> collection, int i7) {
        collection.getClass();
        if (collection == this) {
            throw new IllegalArgumentException();
        }
        ReentrantLock reentrantLock = this.f22913e;
        reentrantLock.lock();
        try {
            int iMin = Math.min(i7, this.f22911c);
            for (int i9 = 0; i9 < iMin; i9++) {
                collection.add(this.f22909a.f22921a);
                b();
            }
            return iMin;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public E poll(long j, TimeUnit timeUnit) throws InterruptedException {
        long nanos = timeUnit.toNanos(j);
        ReentrantLock reentrantLock = this.f22913e;
        reentrantLock.lockInterruptibly();
        while (true) {
            try {
                E eB = b();
                if (eB != null) {
                    return eB;
                }
                if (nanos <= 0) {
                    reentrantLock.unlock();
                    return null;
                }
                nanos = this.f22914f.awaitNanos(nanos);
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        ReentrantLock reentrantLock = this.f22913e;
        reentrantLock.lock();
        try {
            if (tArr.length < this.f22911c) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.f22911c));
            }
            c<E> cVar = this.f22909a;
            int i7 = 0;
            while (cVar != null) {
                tArr[i7] = cVar.f22921a;
                cVar = cVar.f22923c;
                i7++;
            }
            if (tArr.length > i7) {
                tArr[i7] = null;
            }
            reentrantLock.unlock();
            return tArr;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public boolean a(E e2) {
        boolean z3;
        e2.getClass();
        c<E> cVar = new c<>(e2);
        ReentrantLock reentrantLock = this.f22913e;
        reentrantLock.lock();
        try {
            int i7 = this.f22911c;
            if (i7 >= this.f22912d) {
                z3 = false;
            } else {
                c<E> cVar2 = this.f22909a;
                cVar.f22923c = cVar2;
                this.f22909a = cVar;
                if (this.f22910b == null) {
                    this.f22910b = cVar;
                } else {
                    cVar2.f22922b = cVar;
                }
                z3 = true;
                this.f22911c = i7 + 1;
                this.f22914f.signal();
            }
            return z3;
        } finally {
            reentrantLock.unlock();
        }
    }
}
