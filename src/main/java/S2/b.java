package S2;

import J9.n;
import a2.f;
import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.exception.DbException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f7242a;

    public b(f cacheRepository) {
        Cursor cursorE;
        Intrinsics.checkNotNullParameter(cacheRepository, "cacheRepository");
        this.f7242a = new ArrayList();
        D9.a aVar = (D9.a) ((n) cacheRepository.f9078d).getValue();
        aVar.getClass();
        ArrayList arrayList = new ArrayList();
        Transaction transaction = (Transaction) aVar.f1521a.k.get();
        if (transaction == null) {
            cursorE = null;
        } else {
            if (transaction.f33289e) {
                throw new IllegalStateException("Active TX is closed");
            }
            cursorE = (Cursor) aVar.f1523c.get();
            if (cursorE == null || cursorE.f33280a.f33289e) {
                cursorE = transaction.e(aVar.f1522b);
                aVar.f1523c.set(cursorE);
            }
        }
        if (cursorE == null) {
            Cursor cursorE2 = (Cursor) aVar.f1524d.get();
            if (cursorE2 != null) {
                Transaction transaction2 = cursorE2.f33280a;
                if (!transaction2.f33289e) {
                    transaction2.d();
                    if (transaction2.nativeIsRecycled(transaction2.f33285a)) {
                        transaction2.d();
                        transaction2.f33286b.getClass();
                        transaction2.f33288d = 0;
                        transaction2.nativeRenew(transaction2.f33285a);
                        cursorE2.nativeRenew(cursorE2.f33281b);
                    }
                }
                throw new IllegalStateException("Illegal reader TX state");
            }
            BoxStore boxStore = aVar.f1521a;
            if (boxStore.f33278l) {
                throw new IllegalStateException("Store is closed");
            }
            long jNativeBeginReadTx = BoxStore.nativeBeginReadTx(boxStore.f33270b);
            if (jNativeBeginReadTx == 0) {
                throw new DbException("Could not create native read transaction");
            }
            Transaction transaction3 = new Transaction(boxStore, jNativeBeginReadTx, 0);
            synchronized (boxStore.f33277i) {
                boxStore.f33277i.add(transaction3);
            }
            cursorE2 = transaction3.e(aVar.f1522b);
            aVar.f1524d.set(cursorE2);
            cursorE = cursorE2;
        }
        long j = cursorE.f33281b;
        try {
            for (Object objNativeFirstEntity = Cursor.nativeFirstEntity(j); objNativeFirstEntity != null; objNativeFirstEntity = Cursor.nativeNextEntity(j)) {
                arrayList.add(objNativeFirstEntity);
            }
            aVar.a(cursorE);
            Intrinsics.checkNotNullExpressionValue(arrayList, "mockDataBox.all");
            this.f7242a.addAll(arrayList);
        } catch (Throwable th) {
            aVar.a(cursorE);
            throw th;
        }
    }

    public b() {
        this.f7242a = new ArrayList();
    }
}
