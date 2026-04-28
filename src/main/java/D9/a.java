package D9;

import com.loongwind.ardf.mock.MockData;
import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BoxStore f1521a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ThreadLocal f1523c = new ThreadLocal();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ThreadLocal f1524d = new ThreadLocal();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f1522b = MockData.class;

    public a(BoxStore boxStore) {
        this.f1521a = boxStore;
        ((q8.d) boxStore.f33273e.get(MockData.class)).getClass();
    }

    public final void a(Cursor cursor) {
        if (this.f1523c.get() == null) {
            Transaction transaction = cursor.f33280a;
            if (!transaction.f33289e) {
                transaction.d();
                if (!transaction.nativeIsRecycled(transaction.f33285a) && transaction.f33287c) {
                    transaction.d();
                    transaction.nativeRecycle(transaction.f33285a);
                    return;
                }
            }
            throw new IllegalStateException("Illegal reader TX state");
        }
    }
}
