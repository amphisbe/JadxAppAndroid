package tb;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.internal.Intrinsics;
import ob.T;
import ob.U;

/* JADX INFO: renamed from: tb.B, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C4461B {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f37642b = AtomicIntegerFieldUpdater.newUpdater(C4461B.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public T[] f37643a;

    public final void a(T t10) {
        t10.c((U) this);
        T[] tArr = this.f37643a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f37642b;
        if (tArr == null) {
            tArr = new T[4];
            this.f37643a = tArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= tArr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(tArr, atomicIntegerFieldUpdater.get(this) * 2);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            tArr = (T[]) objArrCopyOf;
            this.f37643a = tArr;
        }
        int i7 = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i7 + 1);
        tArr[i7] = t10;
        t10.f35595b = i7;
        c(i7);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final ob.T b(int r9) {
        /*
            r8 = this;
            ob.T[] r0 = r8.f37643a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = tb.C4461B.f37642b
            int r2 = r1.get(r8)
            r3 = -1
            int r2 = r2 + r3
            r1.set(r8, r2)
            int r2 = r1.get(r8)
            if (r9 >= r2) goto L7a
            int r2 = r1.get(r8)
            r8.d(r9, r2)
            int r2 = r9 + (-1)
            int r2 = r2 / 2
            if (r9 <= 0) goto L3a
            r4 = r0[r9]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            r5 = r0[r2]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            int r4 = r4.compareTo(r5)
            if (r4 >= 0) goto L3a
            r8.d(r9, r2)
            r8.c(r2)
            goto L7a
        L3a:
            int r2 = r9 * 2
            int r4 = r2 + 1
            int r5 = r1.get(r8)
            if (r4 < r5) goto L45
            goto L7a
        L45:
            ob.T[] r5 = r8.f37643a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            int r2 = r2 + 2
            int r6 = r1.get(r8)
            if (r2 >= r6) goto L63
            r6 = r5[r2]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            r7 = r5[r4]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            int r6 = r6.compareTo(r7)
            if (r6 >= 0) goto L63
            goto L64
        L63:
            r2 = r4
        L64:
            r4 = r5[r9]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            r5 = r5[r2]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            int r4 = r4.compareTo(r5)
            if (r4 > 0) goto L75
            goto L7a
        L75:
            r8.d(r9, r2)
            r9 = r2
            goto L3a
        L7a:
            int r9 = r1.get(r8)
            r9 = r0[r9]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
            r2 = 0
            r9.c(r2)
            r9.f35595b = r3
            int r1 = r1.get(r8)
            r0[r1] = r2
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: tb.C4461B.b(int):ob.T");
    }

    public final void c(int i7) {
        while (i7 > 0) {
            T[] tArr = this.f37643a;
            Intrinsics.checkNotNull(tArr);
            int i9 = (i7 - 1) / 2;
            T t10 = tArr[i9];
            Intrinsics.checkNotNull(t10);
            T t11 = tArr[i7];
            Intrinsics.checkNotNull(t11);
            if (t10.compareTo(t11) <= 0) {
                return;
            }
            d(i7, i9);
            i7 = i9;
        }
    }

    public final void d(int i7, int i9) {
        T[] tArr = this.f37643a;
        Intrinsics.checkNotNull(tArr);
        T t10 = tArr[i9];
        Intrinsics.checkNotNull(t10);
        T t11 = tArr[i7];
        Intrinsics.checkNotNull(t11);
        tArr[i7] = t10;
        tArr[i9] = t11;
        t10.f35595b = i7;
        t11.f35595b = i9;
    }
}
