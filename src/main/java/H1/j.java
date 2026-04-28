package H1;

import android.database.sqlite.SQLiteProgram;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public class j implements G1.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SQLiteProgram f3729a;

    public j(SQLiteProgram delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f3729a = delegate;
    }

    @Override // G1.e
    public final void E(int i7, long j) {
        this.f3729a.bindLong(i7, j);
    }

    @Override // G1.e
    public final void H(int i7, byte[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f3729a.bindBlob(i7, value);
    }

    @Override // G1.e
    public final void O(int i7) {
        this.f3729a.bindNull(i7);
    }

    @Override // G1.e
    public final void b(int i7, double d9) {
        this.f3729a.bindDouble(i7, d9);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f3729a.close();
    }

    @Override // G1.e
    public final void g(int i7, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f3729a.bindString(i7, value);
    }
}
