package C1;

import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class o extends m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakReference f779c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(q tracker, B delegate) {
        super(delegate.f773a);
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f778b = tracker;
        this.f779c = new WeakReference(delegate);
    }

    @Override // C1.m
    public final void a(Set tables) {
        n nVar;
        boolean z3;
        Intrinsics.checkNotNullParameter(tables, "tables");
        m mVar = (m) this.f779c.get();
        if (mVar != null) {
            mVar.a(tables);
            return;
        }
        q qVar = this.f778b;
        qVar.getClass();
        Intrinsics.checkNotNullParameter(this, "observer");
        synchronized (qVar.k) {
            nVar = (n) qVar.k.remove(this);
        }
        if (nVar != null) {
            l lVar = qVar.f791i;
            int[] iArr = nVar.f775b;
            int[] tableIds = Arrays.copyOf(iArr, iArr.length);
            lVar.getClass();
            Intrinsics.checkNotNullParameter(tableIds, "tableIds");
            synchronized (lVar) {
                z3 = false;
                for (int i7 : tableIds) {
                    long[] jArr = lVar.f769a;
                    long j = jArr[i7];
                    jArr[i7] = j - 1;
                    if (j == 1) {
                        z3 = true;
                        lVar.f772d = true;
                    }
                }
            }
            if (z3) {
                v vVar = qVar.f783a;
                if (vVar.l()) {
                    qVar.e(vVar.g().getWritableDatabase());
                }
            }
        }
    }
}
