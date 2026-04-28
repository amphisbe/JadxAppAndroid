package L;

import kotlin.jvm.internal.Intrinsics;
import t.C4424b;

/* JADX INFO: loaded from: classes.dex */
public class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f5001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5002b;

    public d(int i7) {
        if (i7 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f5001a = new Object[i7];
    }

    @Override // L.c
    public boolean a(Object instance) {
        Object[] objArr;
        boolean z3;
        Intrinsics.checkNotNullParameter(instance, "instance");
        int i7 = this.f5002b;
        int i9 = 0;
        while (true) {
            objArr = this.f5001a;
            if (i9 >= i7) {
                z3 = false;
                break;
            }
            if (objArr[i9] == instance) {
                z3 = true;
                break;
            }
            i9++;
        }
        if (z3) {
            throw new IllegalStateException("Already in the pool!");
        }
        int i10 = this.f5002b;
        if (i10 >= objArr.length) {
            return false;
        }
        objArr[i10] = instance;
        this.f5002b = i10 + 1;
        return true;
    }

    public void b(C4424b c4424b) {
        int i7 = this.f5002b;
        Object[] objArr = this.f5001a;
        if (i7 < objArr.length) {
            objArr[i7] = c4424b;
            this.f5002b = i7 + 1;
        }
    }

    @Override // L.c
    public Object c() {
        int i7 = this.f5002b;
        if (i7 <= 0) {
            return null;
        }
        int i9 = i7 - 1;
        Object[] objArr = this.f5001a;
        Object obj = objArr[i9];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
        objArr[i9] = null;
        this.f5002b--;
        return obj;
    }

    public d() {
        this.f5001a = new Object[256];
    }
}
