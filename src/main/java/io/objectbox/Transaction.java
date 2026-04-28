package io.objectbox;

import com.loongwind.ardf.mock.MockDataCursor;
import io.objectbox.exception.DbException;
import java.io.Closeable;
import java.io.PrintStream;
import m.AbstractC3879d;
import q8.d;

/* JADX INFO: loaded from: classes4.dex */
public class Transaction implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f33285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BoxStore f33286b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f33287c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33288d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f33289e;

    public Transaction(BoxStore boxStore, long j, int i7) {
        this.f33286b = boxStore;
        this.f33285a = j;
        this.f33288d = i7;
        this.f33287c = nativeIsReadOnly(j);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (!this.f33289e) {
                this.f33289e = true;
                BoxStore boxStore = this.f33286b;
                synchronized (boxStore.f33277i) {
                    boxStore.f33277i.remove(this);
                }
                if (!nativeIsOwnerThread(this.f33285a)) {
                    boolean zNativeIsActive = nativeIsActive(this.f33285a);
                    boolean zNativeIsRecycled = nativeIsRecycled(this.f33285a);
                    if (zNativeIsActive || zNativeIsRecycled) {
                        String str = " (initial commit count: " + this.f33288d + ").";
                        if (zNativeIsActive) {
                            System.err.println("Transaction is still active" + str);
                        } else {
                            PrintStream printStream = System.out;
                            printStream.println("Hint: use closeThreadResources() to avoid finalizing recycled transactions" + str);
                            printStream.flush();
                        }
                        System.err.flush();
                    }
                }
                if (!this.f33286b.f33278l) {
                    nativeDestroy(this.f33285a);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void d() {
        if (this.f33289e) {
            throw new IllegalStateException("Transaction is closed");
        }
    }

    public final MockDataCursor e(Class cls) {
        d();
        BoxStore boxStore = this.f33286b;
        ((d) boxStore.f33273e.get(cls)).getClass();
        long jNativeCreateCursor = nativeCreateCursor(this.f33285a, "MockData", cls);
        if (jNativeCreateCursor != 0) {
            return new MockDataCursor(this, jNativeCreateCursor, boxStore);
        }
        throw new DbException("Could not create native cursor");
    }

    public final void finalize() throws Throwable {
        close();
        super.finalize();
    }

    public native long nativeCreateCursor(long j, String str, Class<?> cls);

    public native void nativeDestroy(long j);

    public native boolean nativeIsActive(long j);

    public native boolean nativeIsOwnerThread(long j);

    public native boolean nativeIsReadOnly(long j);

    public native boolean nativeIsRecycled(long j);

    public native void nativeRecycle(long j);

    public native void nativeRenew(long j);

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TX ");
        sb2.append(Long.toString(this.f33285a, 16));
        sb2.append(" (");
        sb2.append(this.f33287c ? "read-only" : "write");
        sb2.append(", initialCommitCount=");
        return AbstractC3879d.p(sb2, this.f33288d, ")");
    }
}
