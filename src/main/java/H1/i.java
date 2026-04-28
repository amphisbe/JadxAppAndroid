package H1;

import C1.w;
import J9.n;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class i implements G1.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w f3725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f3726d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f3727e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3728f;

    public i(Context context, String str, w callback, boolean z3) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f3723a = context;
        this.f3724b = str;
        this.f3725c = callback;
        this.f3726d = z3;
        this.f3727e = C8.a.l(new Ab.f(this, 4));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f3727e.f4479b != J9.w.f4493a) {
            ((h) this.f3727e.getValue()).close();
        }
    }

    @Override // G1.d
    public final c getWritableDatabase() {
        return ((h) this.f3727e.getValue()).a(true);
    }

    @Override // G1.d
    public final void setWriteAheadLoggingEnabled(boolean z3) {
        if (this.f3727e.f4479b != J9.w.f4493a) {
            h sQLiteOpenHelper = (h) this.f3727e.getValue();
            Intrinsics.checkNotNullParameter(sQLiteOpenHelper, "sQLiteOpenHelper");
            sQLiteOpenHelper.setWriteAheadLoggingEnabled(z3);
        }
        this.f3728f = z3;
    }
}
