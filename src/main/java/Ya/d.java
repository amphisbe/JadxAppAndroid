package Ya;

import D2.F;
import Za.C0668g;
import Za.C0669h;
import com.google.android.gms.measurement.api.AppMeasurementSdk;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends h implements m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile qc.c f8669d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0669h f8670e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(l lVar, Ka.g gVar, C0669h c0669h) {
        super(lVar, gVar);
        this.f8670e = c0669h;
        if (lVar == null) {
            d(0);
            throw null;
        }
        this.f8669d = null;
    }

    public static /* synthetic */ void a(int i7) {
        String str = i7 != 2 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[i7 != 2 ? 2 : 3];
        if (i7 != 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
        } else {
            objArr[0] = AppMeasurementSdk.ConditionalUserProperty.VALUE;
        }
        if (i7 != 2) {
            objArr[1] = "recursionDetected";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
        }
        if (i7 == 2) {
            objArr[2] = "doPostCompute";
        }
        String str2 = String.format(str, objArr);
        if (i7 == 2) {
            throw new IllegalArgumentException(str2);
        }
    }

    public static /* synthetic */ void d(int i7) {
        String str = i7 != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i7 != 2 ? 3 : 2];
        if (i7 == 1) {
            objArr[0] = "computable";
        } else if (i7 != 2) {
            objArr[0] = "storageManager";
        } else {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
        }
        if (i7 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
        } else {
            objArr[1] = "invoke";
        }
        if (i7 != 2) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i7 == 2) {
            throw new IllegalStateException(str2);
        }
    }

    @Override // Ya.h
    public final void b(Object obj) {
        this.f8669d = new qc.c(obj);
        try {
            if (obj != null) {
                this.f8670e.invoke(obj);
            } else {
                a(2);
                throw null;
            }
        } finally {
            this.f8669d = null;
        }
    }

    @Override // Ya.h
    public final F c(boolean z3) {
        return new F(4, C0668g.f8990b.invoke(Boolean.valueOf(z3)), false);
    }

    @Override // Ya.h, W9.a
    public final Object invoke() throws Throwable {
        Object objInvoke;
        qc.c cVar = this.f8669d;
        if (cVar == null || ((Thread) cVar.f36529b) != Thread.currentThread()) {
            objInvoke = super.invoke();
        } else {
            if (((Thread) cVar.f36529b) != Thread.currentThread()) {
                throw new IllegalStateException("No value in this thread (hasValue should be checked before)");
            }
            objInvoke = cVar.f36530c;
        }
        if (objInvoke != null) {
            return objInvoke;
        }
        d(2);
        throw null;
    }
}
