package io.objectbox;

import D9.f;
import io.objectbox.exception.DbException;
import java.io.Closeable;
import java.io.PrintStream;
import q8.d;

/* JADX INFO: loaded from: classes4.dex */
public abstract class Cursor<T> implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Transaction f33280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f33281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BoxStore f33282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f33283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f33284e;

    public Cursor(Transaction transaction, long j, BoxStore boxStore) {
        if (transaction == null) {
            throw new IllegalArgumentException("Transaction is null");
        }
        this.f33280a = transaction;
        this.f33283d = transaction.f33287c;
        this.f33281b = j;
        this.f33282c = boxStore;
        f[] fVarArr = d.f36397c;
        for (int i7 = 0; i7 < 9; i7++) {
            f fVar = fVarArr[i7];
            if (!fVar.f1549f) {
                int iNativePropertyId = nativePropertyId(this.f33281b, fVar.f1546c);
                int i9 = fVar.f1544a;
                if (i9 <= 0) {
                    throw new IllegalStateException("Illegal property ID " + i9 + " for " + fVar);
                }
                if (i9 != iNativePropertyId) {
                    throw new DbException(fVar + " does not match ID in DB: " + iNativePropertyId);
                }
                fVar.f1549f = true;
            }
        }
        nativeSetBoxStoreForEntities(j, boxStore);
    }

    public static native Object nativeFirstEntity(long j);

    public static native Object nativeNextEntity(long j);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (!this.f33284e) {
            this.f33284e = true;
            Transaction transaction = this.f33280a;
            if (transaction != null && !transaction.f33286b.f33278l) {
                nativeDestroy(this.f33281b);
            }
        }
    }

    public final void finalize() throws Throwable {
        if (this.f33284e) {
            return;
        }
        if (!this.f33283d) {
            PrintStream printStream = System.err;
            printStream.println("Cursor was not closed.");
            printStream.flush();
        }
        close();
        super.finalize();
    }

    public native void nativeDestroy(long j);

    public native int nativePropertyId(long j, String str);

    public native long nativeRenew(long j);

    public native void nativeSetBoxStoreForEntities(long j, Object obj);

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Cursor ");
        sb2.append(Long.toString(this.f33281b, 16));
        sb2.append(this.f33284e ? "(closed)" : "");
        return sb2.toString();
    }
}
