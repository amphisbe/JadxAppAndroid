package dc;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final E f31194a = new E(new byte[0], 0, 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f31195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicReference[] f31196c;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f31195b = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i7 = 0; i7 < iHighestOneBit; i7++) {
            atomicReferenceArr[i7] = new AtomicReference();
        }
        f31196c = atomicReferenceArr;
    }

    public static final void a(E segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        if (segment.f31192f != null || segment.f31193g != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (segment.f31190d) {
            return;
        }
        AtomicReference atomicReference = f31196c[(int) (Thread.currentThread().getId() & (((long) f31195b) - 1))];
        E e2 = f31194a;
        E e10 = (E) atomicReference.getAndSet(e2);
        if (e10 == e2) {
            return;
        }
        int i7 = e10 != null ? e10.f31189c : 0;
        if (i7 >= 65536) {
            atomicReference.set(e10);
            return;
        }
        segment.f31192f = e10;
        segment.f31188b = 0;
        segment.f31189c = i7 + 8192;
        atomicReference.set(segment);
    }

    public static final E b() {
        AtomicReference atomicReference = f31196c[(int) (Thread.currentThread().getId() & (((long) f31195b) - 1))];
        E e2 = f31194a;
        E e10 = (E) atomicReference.getAndSet(e2);
        if (e10 == e2) {
            return new E();
        }
        if (e10 == null) {
            atomicReference.set(null);
            return new E();
        }
        atomicReference.set(e10.f31192f);
        e10.f31192f = null;
        e10.f31189c = 0;
        return e10;
    }
}
