package androidx.loader.content;

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;
import n.c1;

/* JADX INFO: loaded from: classes.dex */
public final class d extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10211a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10212b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(c cVar) {
        super(new Handler());
        this.f10212b = cVar;
    }

    @Override // android.database.ContentObserver
    public final boolean deliverSelfNotifications() {
        switch (this.f10211a) {
        }
        return true;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z3) {
        Cursor cursor;
        switch (this.f10211a) {
            case 0:
                ((c) this.f10212b).onContentChanged();
                break;
            default:
                c1 c1Var = (c1) this.f10212b;
                if (c1Var.f30947b && (cursor = c1Var.f30948c) != null && !cursor.isClosed()) {
                    c1Var.f30946a = c1Var.f30948c.requery();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(c1 c1Var) {
        super(new Handler());
        this.f10212b = c1Var;
    }
}
