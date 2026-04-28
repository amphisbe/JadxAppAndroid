package com.ss.ttvideoengine.utils;

import com.mbridge.msdk.video.bt.component.e;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ABLock {
    public static int LOCK_IMPL_NORMAL = 0;
    public static int LOCK_IMPL_READ_WRITE = 2;
    public static int LOCK_IMPL_VOID = 1;
    private static final String TAG = "ABLock";
    public static int TYPE_READ = 1;
    public static int TYPE_VOID = 0;
    public static int TYPE_WRITE = 2;
    private final int mImplType;

    public static class NormalLock extends ABLock {
        private ReentrantLock mLock;

        public NormalLock(int i7) {
            super(i7);
            this.mLock = new ReentrantLock();
        }

        @Override // com.ss.ttvideoengine.utils.ABLock
        public void lock(int i7) {
            this.mLock.lock();
        }

        @Override // com.ss.ttvideoengine.utils.ABLock
        public boolean tryLock(int i7) {
            return this.mLock.tryLock();
        }

        @Override // com.ss.ttvideoengine.utils.ABLock
        public void unlock(int i7) {
            this.mLock.unlock();
        }

        @Override // com.ss.ttvideoengine.utils.ABLock
        public boolean tryLock(int i7, long j, TimeUnit timeUnit) throws InterruptedException {
            return this.mLock.tryLock(j, timeUnit);
        }
    }

    public static class VoidLock extends ABLock {
        public VoidLock(int i7) {
            super(i7);
        }

        @Override // com.ss.ttvideoengine.utils.ABLock
        public void lock(int i7) {
        }

        @Override // com.ss.ttvideoengine.utils.ABLock
        public boolean tryLock(int i7) {
            return true;
        }

        @Override // com.ss.ttvideoengine.utils.ABLock
        public void unlock(int i7) {
        }

        @Override // com.ss.ttvideoengine.utils.ABLock
        public boolean tryLock(int i7, long j, TimeUnit timeUnit) throws InterruptedException {
            return true;
        }
    }

    public ABLock(int i7) {
        this.mImplType = i7;
    }

    public static ABLock create(int i7) {
        e.z(i7, "create ABLock type: ", TAG);
        int i9 = LOCK_IMPL_NORMAL;
        return i7 == i9 ? new NormalLock(i7) : i7 == LOCK_IMPL_VOID ? new VoidLock(i7) : i7 == LOCK_IMPL_READ_WRITE ? new OptimizedLock(i7) : new NormalLock(i9);
    }

    public int getType() {
        return this.mImplType;
    }

    public void lock() {
        lock(TYPE_VOID);
    }

    public abstract void lock(int i7);

    public abstract boolean tryLock(int i7);

    public abstract boolean tryLock(int i7, long j, TimeUnit timeUnit) throws InterruptedException;

    public void unlock() {
        unlock(TYPE_VOID);
    }

    public abstract void unlock(int i7);

    public static class OptimizedLock extends ABLock {
        private final ReentrantReadWriteLock.ReadLock mReadLock;
        private final ReentrantReadWriteLock.WriteLock mWriteLock;

        public OptimizedLock(int i7) {
            super(i7);
            ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
            this.mReadLock = reentrantReadWriteLock.readLock();
            this.mWriteLock = reentrantReadWriteLock.writeLock();
        }

        @Override // com.ss.ttvideoengine.utils.ABLock
        public void lock(int i7) {
            if (i7 == ABLock.TYPE_READ) {
                this.mReadLock.lock();
            } else if (i7 == ABLock.TYPE_WRITE) {
                this.mWriteLock.lock();
            }
        }

        @Override // com.ss.ttvideoengine.utils.ABLock
        public boolean tryLock(int i7) {
            if (i7 == ABLock.TYPE_READ) {
                return this.mReadLock.tryLock();
            }
            if (i7 == ABLock.TYPE_WRITE) {
                return this.mWriteLock.tryLock();
            }
            return true;
        }

        @Override // com.ss.ttvideoengine.utils.ABLock
        public void unlock(int i7) {
            if (i7 == ABLock.TYPE_READ) {
                this.mReadLock.unlock();
            } else if (i7 == ABLock.TYPE_WRITE) {
                this.mWriteLock.unlock();
            }
        }

        @Override // com.ss.ttvideoengine.utils.ABLock
        public boolean tryLock(int i7, long j, TimeUnit timeUnit) throws InterruptedException {
            if (i7 == ABLock.TYPE_READ) {
                return this.mReadLock.tryLock(j, timeUnit);
            }
            if (i7 == ABLock.TYPE_WRITE) {
                return this.mWriteLock.tryLock(j, timeUnit);
            }
            return true;
        }
    }
}
