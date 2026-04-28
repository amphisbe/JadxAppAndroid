package rb;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Intrinsics;
import ob.C4155k;
import qb.EnumC4291a;
import sb.AbstractC4421b;
import sb.AbstractC4422c;

/* JADX INFO: loaded from: classes4.dex */
public final class c0 extends AbstractC4421b implements P, InterfaceC4368e, sb.p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f37069e = AtomicReferenceFieldUpdater.newUpdater(c0.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f37070d;

    public c0(Object obj) {
        this._state$volatile = obj;
    }

    @Override // sb.AbstractC4421b
    public final sb.d b() {
        return new d0();
    }

    @Override // sb.AbstractC4421b
    public final sb.d[] c() {
        return new d0[2];
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x0096, code lost:
    
        if (r6 != r4) goto L37;
     */
    /* JADX WARN: Path cross not found for [B:45:0x00ac, B:47:0x00b2], limit reached: 77 */
    /* JADX WARN: Path cross not found for [B:47:0x00b2, B:45:0x00ac], limit reached: 77 */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009e A[Catch: all -> 0x003d, TryCatch #1 {all -> 0x003d, blocks: (B:14:0x0039, B:37:0x0096, B:39:0x009e, B:42:0x00a5, B:43:0x00a9, B:45:0x00ac, B:55:0x00cd, B:58:0x00dd, B:59:0x00f7, B:65:0x0109, B:67:0x0111, B:62:0x0100, B:64:0x0106, B:47:0x00b2, B:51:0x00b9, B:21:0x0052, B:24:0x005d, B:36:0x0087), top: B:76:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ac A[Catch: all -> 0x003d, TryCatch #1 {all -> 0x003d, blocks: (B:14:0x0039, B:37:0x0096, B:39:0x009e, B:42:0x00a5, B:43:0x00a9, B:45:0x00ac, B:55:0x00cd, B:58:0x00dd, B:59:0x00f7, B:65:0x0109, B:67:0x0111, B:62:0x0100, B:64:0x0106, B:47:0x00b2, B:51:0x00b9, B:21:0x0052, B:24:0x005d, B:36:0x0087), top: B:76:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00cb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00dd A[Catch: all -> 0x003d, TryCatch #1 {all -> 0x003d, blocks: (B:14:0x0039, B:37:0x0096, B:39:0x009e, B:42:0x00a5, B:43:0x00a9, B:45:0x00ac, B:55:0x00cd, B:58:0x00dd, B:59:0x00f7, B:65:0x0109, B:67:0x0111, B:62:0x0100, B:64:0x0106, B:47:0x00b2, B:51:0x00b9, B:21:0x0052, B:24:0x005d, B:36:0x0087), top: B:76:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x011b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x00dc -> B:37:0x0096). Please report as a decompilation issue!!! */
    @Override // rb.InterfaceC4368e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object collect(rb.InterfaceC4369f r17, N9.d r18) {
        /*
            Method dump skipped, instruction units count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rb.c0.collect(rb.f, N9.d):java.lang.Object");
    }

    @Override // rb.O
    public final boolean e(Object obj) {
        g(obj);
        return true;
    }

    @Override // rb.O, rb.InterfaceC4369f
    public final Object emit(Object obj, N9.d dVar) {
        g(obj);
        return J9.A.f4453a;
    }

    public final boolean f(Object obj, Object obj2) {
        G1.a aVar = AbstractC4422c.f37301b;
        if (obj == null) {
            obj = aVar;
        }
        if (obj2 == null) {
            obj2 = aVar;
        }
        return h(obj, obj2);
    }

    public final void g(Object obj) {
        if (obj == null) {
            obj = AbstractC4422c.f37301b;
        }
        h(null, obj);
    }

    @Override // rb.a0
    public final Object getValue() {
        G1.a aVar = AbstractC4422c.f37301b;
        Object obj = f37069e.get(this);
        if (obj == aVar) {
            return null;
        }
        return obj;
    }

    public final boolean h(Object obj, Object obj2) {
        int i7;
        sb.d[] dVarArr;
        G1.a aVar;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f37069e;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !Intrinsics.areEqual(obj3, obj)) {
                return false;
            }
            if (Intrinsics.areEqual(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i9 = this.f37070d;
            if ((i9 & 1) != 0) {
                this.f37070d = i9 + 2;
                return true;
            }
            int i10 = i9 + 1;
            this.f37070d = i10;
            sb.d[] dVarArr2 = this.f37297a;
            while (true) {
                d0[] d0VarArr = (d0[]) dVarArr2;
                if (d0VarArr != null) {
                    for (d0 d0Var : d0VarArr) {
                        if (d0Var != null) {
                            AtomicReference atomicReference = d0Var.f37076a;
                            while (true) {
                                Object obj4 = atomicReference.get();
                                if (obj4 != null && obj4 != (aVar = W.f37047c)) {
                                    G1.a aVar2 = W.f37046b;
                                    if (obj4 != aVar2) {
                                        while (!atomicReference.compareAndSet(obj4, aVar2)) {
                                            if (atomicReference.get() != obj4) {
                                                break;
                                            }
                                        }
                                        ((C4155k) obj4).resumeWith(J9.A.f4453a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj4, aVar)) {
                                        if (atomicReference.get() != obj4) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i7 = this.f37070d;
                    if (i7 == i10) {
                        this.f37070d = i10 + 1;
                        return true;
                    }
                    dVarArr = this.f37297a;
                }
                dVarArr2 = dVarArr;
                i10 = i7;
            }
        }
    }

    @Override // sb.p
    public final InterfaceC4368e j(N9.i iVar, int i7, EnumC4291a enumC4291a) {
        return (((i7 < 0 || i7 >= 2) && i7 != -2) || enumC4291a != EnumC4291a.f36457b) ? W.k(this, iVar, i7, enumC4291a) : this;
    }
}
