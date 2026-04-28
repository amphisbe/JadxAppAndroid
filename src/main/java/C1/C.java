package C1;

import androidx.view.LiveData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public final class C extends LiveData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final qc.c f731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Callable f732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final B f733d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f734e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f735f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f736g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final A f737h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final A f738i;

    /* JADX WARN: Type inference failed for: r2v5, types: [C1.A] */
    /* JADX WARN: Type inference failed for: r2v6, types: [C1.A] */
    public C(v database, qc.c container, Callable computeFunction, String[] tableNames) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(computeFunction, "computeFunction");
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        this.f730a = database;
        this.f731b = container;
        this.f732c = computeFunction;
        this.f733d = new B(tableNames, this);
        this.f734e = new AtomicBoolean(true);
        final int i7 = 0;
        this.f735f = new AtomicBoolean(false);
        this.f736g = new AtomicBoolean(false);
        this.f737h = new Runnable(this) { // from class: C1.A

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C f728b;

            {
                this.f728b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                AtomicBoolean atomicBoolean;
                boolean z3;
                n nVar;
                boolean z7;
                switch (i7) {
                    case 0:
                        C this$0 = this.f728b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        if (this$0.f736g.compareAndSet(false, true)) {
                            q qVar = this$0.f730a.f820e;
                            qVar.getClass();
                            B observer = this$0.f733d;
                            Intrinsics.checkNotNullParameter(observer, "observer");
                            o observer2 = new o(qVar, observer);
                            qVar.getClass();
                            Intrinsics.checkNotNullParameter(observer2, "observer");
                            String[] strArrC = qVar.c(observer2.f773a);
                            ArrayList arrayList = new ArrayList(strArrC.length);
                            for (String str : strArrC) {
                                LinkedHashMap linkedHashMap = qVar.f786d;
                                Locale locale = Locale.US;
                                Integer num = (Integer) linkedHashMap.get(AbstractC4549a.j(locale, "US", str, locale, "this as java.lang.String).toLowerCase(locale)"));
                                if (num == null) {
                                    throw new IllegalArgumentException("There is no table with name ".concat(str));
                                }
                                arrayList.add(num);
                            }
                            int[] iArrB1 = K9.t.b1(arrayList);
                            n nVar2 = new n(observer2, iArrB1, strArrC);
                            synchronized (qVar.k) {
                                nVar = (n) qVar.k.putIfAbsent(observer2, nVar2);
                            }
                            if (nVar == null) {
                                l lVar = qVar.f791i;
                                int[] tableIds = Arrays.copyOf(iArrB1, iArrB1.length);
                                lVar.getClass();
                                Intrinsics.checkNotNullParameter(tableIds, "tableIds");
                                synchronized (lVar) {
                                    z7 = false;
                                    for (int i9 : tableIds) {
                                        long[] jArr = lVar.f769a;
                                        long j = jArr[i9];
                                        jArr[i9] = 1 + j;
                                        if (j == 0) {
                                            z7 = true;
                                            lVar.f772d = true;
                                        }
                                    }
                                }
                                if (z7) {
                                    v vVar = qVar.f783a;
                                    if (vVar.l()) {
                                        qVar.e(vVar.g().getWritableDatabase());
                                    }
                                }
                            }
                        }
                        do {
                            AtomicBoolean atomicBoolean2 = this$0.f735f;
                            boolean zCompareAndSet = atomicBoolean2.compareAndSet(false, true);
                            atomicBoolean = this$0.f734e;
                            if (zCompareAndSet) {
                                Object objCall = null;
                                z3 = false;
                                while (atomicBoolean.compareAndSet(true, false)) {
                                    try {
                                        try {
                                            objCall = this$0.f732c.call();
                                            z3 = true;
                                        } catch (Exception e2) {
                                            throw new RuntimeException("Exception while computing database live data.", e2);
                                        }
                                    } finally {
                                        atomicBoolean2.set(false);
                                    }
                                }
                                if (z3) {
                                    this$0.postValue(objCall);
                                }
                            } else {
                                z3 = false;
                            }
                            if (!z3) {
                                return;
                            }
                        } while (atomicBoolean.get());
                        return;
                    default:
                        C this$02 = this.f728b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        boolean zHasActiveObservers = this$02.hasActiveObservers();
                        if (this$02.f734e.compareAndSet(false, true) && zHasActiveObservers) {
                            Executor executor = this$02.f730a.f817b;
                            if (executor == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("internalQueryExecutor");
                                executor = null;
                            }
                            executor.execute(this$02.f737h);
                            return;
                        }
                        return;
                }
            }
        };
        final int i9 = 1;
        this.f738i = new Runnable(this) { // from class: C1.A

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C f728b;

            {
                this.f728b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                AtomicBoolean atomicBoolean;
                boolean z3;
                n nVar;
                boolean z7;
                switch (i9) {
                    case 0:
                        C this$0 = this.f728b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        if (this$0.f736g.compareAndSet(false, true)) {
                            q qVar = this$0.f730a.f820e;
                            qVar.getClass();
                            B observer = this$0.f733d;
                            Intrinsics.checkNotNullParameter(observer, "observer");
                            o observer2 = new o(qVar, observer);
                            qVar.getClass();
                            Intrinsics.checkNotNullParameter(observer2, "observer");
                            String[] strArrC = qVar.c(observer2.f773a);
                            ArrayList arrayList = new ArrayList(strArrC.length);
                            for (String str : strArrC) {
                                LinkedHashMap linkedHashMap = qVar.f786d;
                                Locale locale = Locale.US;
                                Integer num = (Integer) linkedHashMap.get(AbstractC4549a.j(locale, "US", str, locale, "this as java.lang.String).toLowerCase(locale)"));
                                if (num == null) {
                                    throw new IllegalArgumentException("There is no table with name ".concat(str));
                                }
                                arrayList.add(num);
                            }
                            int[] iArrB1 = K9.t.b1(arrayList);
                            n nVar2 = new n(observer2, iArrB1, strArrC);
                            synchronized (qVar.k) {
                                nVar = (n) qVar.k.putIfAbsent(observer2, nVar2);
                            }
                            if (nVar == null) {
                                l lVar = qVar.f791i;
                                int[] tableIds = Arrays.copyOf(iArrB1, iArrB1.length);
                                lVar.getClass();
                                Intrinsics.checkNotNullParameter(tableIds, "tableIds");
                                synchronized (lVar) {
                                    z7 = false;
                                    for (int i92 : tableIds) {
                                        long[] jArr = lVar.f769a;
                                        long j = jArr[i92];
                                        jArr[i92] = 1 + j;
                                        if (j == 0) {
                                            z7 = true;
                                            lVar.f772d = true;
                                        }
                                    }
                                }
                                if (z7) {
                                    v vVar = qVar.f783a;
                                    if (vVar.l()) {
                                        qVar.e(vVar.g().getWritableDatabase());
                                    }
                                }
                            }
                        }
                        do {
                            AtomicBoolean atomicBoolean2 = this$0.f735f;
                            boolean zCompareAndSet = atomicBoolean2.compareAndSet(false, true);
                            atomicBoolean = this$0.f734e;
                            if (zCompareAndSet) {
                                Object objCall = null;
                                z3 = false;
                                while (atomicBoolean.compareAndSet(true, false)) {
                                    try {
                                        try {
                                            objCall = this$0.f732c.call();
                                            z3 = true;
                                        } catch (Exception e2) {
                                            throw new RuntimeException("Exception while computing database live data.", e2);
                                        }
                                    } finally {
                                        atomicBoolean2.set(false);
                                    }
                                }
                                if (z3) {
                                    this$0.postValue(objCall);
                                }
                            } else {
                                z3 = false;
                            }
                            if (!z3) {
                                return;
                            }
                        } while (atomicBoolean.get());
                        return;
                    default:
                        C this$02 = this.f728b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        boolean zHasActiveObservers = this$02.hasActiveObservers();
                        if (this$02.f734e.compareAndSet(false, true) && zHasActiveObservers) {
                            Executor executor = this$02.f730a.f817b;
                            if (executor == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("internalQueryExecutor");
                                executor = null;
                            }
                            executor.execute(this$02.f737h);
                            return;
                        }
                        return;
                }
            }
        };
    }

    @Override // androidx.view.LiveData
    public final void onActive() {
        super.onActive();
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type androidx.lifecycle.LiveData<kotlin.Any>");
        qc.c cVar = this.f731b;
        cVar.getClass();
        Intrinsics.checkNotNullParameter(this, "liveData");
        ((Set) cVar.f36530c).add(this);
        Executor executor = this.f730a.f817b;
        if (executor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("internalQueryExecutor");
            executor = null;
        }
        executor.execute(this.f737h);
    }

    @Override // androidx.view.LiveData
    public final void onInactive() {
        super.onInactive();
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type androidx.lifecycle.LiveData<kotlin.Any>");
        qc.c cVar = this.f731b;
        cVar.getClass();
        Intrinsics.checkNotNullParameter(this, "liveData");
        ((Set) cVar.f36530c).remove(this);
    }
}
