package H1;

import android.database.sqlite.SQLiteStatement;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class k extends j implements G1.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SQLiteStatement f3730b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(SQLiteStatement delegate) {
        super(delegate);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f3730b = delegate;
    }

    public final int d() {
        return this.f3730b.executeUpdateDelete();
    }
}
