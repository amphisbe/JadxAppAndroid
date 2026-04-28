package Ya;

import D2.F;
import Za.K;
import Za.P;
import ab.C0716f;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import ka.InterfaceC3814i;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public class j implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8677a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8678b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f8679c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f8680d;

    public j(K k, P p7, List list, boolean z3) {
        this.f8678b = p7;
        this.f8679c = list;
        this.f8680d = k;
    }

    public static /* synthetic */ void a(int i7) {
        String str = (i7 == 3 || i7 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i7 == 3 || i7 == 4) ? 2 : 3];
        if (i7 == 1) {
            objArr[0] = "map";
        } else if (i7 == 2) {
            objArr[0] = "compute";
        } else if (i7 == 3 || i7 == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
        } else {
            objArr[0] = "storageManager";
        }
        if (i7 == 3) {
            objArr[1] = "recursionDetected";
        } else if (i7 != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
        } else {
            objArr[1] = "raceCondition";
        }
        if (i7 != 3 && i7 != 4) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i7 != 3 && i7 != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public AssertionError b(Object obj, Object obj2) {
        AssertionError assertionError = new AssertionError("Inconsistent key detected. " + k.f8682b + " is expected, was: " + obj2 + ", most probably race condition detected on input " + obj + " under " + ((l) this.f8678b));
        l.e(assertionError);
        return assertionError;
    }

    public AssertionError c(Object obj, Object obj2) {
        AssertionError assertionError = new AssertionError("Race condition detected on input " + obj + ". Old value is " + obj2 + " under " + ((l) this.f8678b));
        l.e(assertionError);
        return assertionError;
    }

    public AssertionError d(Object obj, Throwable th) {
        AssertionError assertionError = new AssertionError("Unable to remove " + obj + " under " + ((l) this.f8678b), th);
        l.e(assertionError);
        return assertionError;
    }

    @Override // W9.l
    public Object invoke(Object obj) throws Throwable {
        Object obj2;
        AssertionError assertionErrorD;
        Object obj3;
        switch (this.f8677a) {
            case 0:
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f8679c;
                Object obj4 = concurrentHashMap.get(obj);
                k kVar = k.f8682b;
                Object obj5 = jb.m.f33528a;
                if (obj4 == null || obj4 == kVar) {
                    l lVar = (l) this.f8678b;
                    n nVar = lVar.f8687a;
                    n nVar2 = lVar.f8687a;
                    nVar.lock();
                    try {
                        obj2 = concurrentHashMap.get(obj);
                        k kVar2 = k.f8683c;
                        if (obj2 == kVar) {
                            F fD = lVar.d(obj, "");
                            if (fD == null) {
                                a(3);
                                throw null;
                            }
                            if (!fD.f1254b) {
                                obj3 = fD.f1255c;
                                nVar2.unlock();
                                return obj3;
                            }
                            obj2 = kVar2;
                        }
                        if (obj2 == kVar2) {
                            F fD2 = lVar.d(obj, "");
                            if (fD2 == null) {
                                a(3);
                                throw null;
                            }
                            if (!fD2.f1254b) {
                                obj3 = fD2.f1255c;
                                nVar2.unlock();
                                return obj3;
                            }
                        }
                    } catch (Throwable th) {
                        nVar2.unlock();
                        throw th;
                    }
                    if (obj2 == null) {
                        try {
                            concurrentHashMap.put(obj, kVar);
                            Object objInvoke = ((W9.l) this.f8680d).invoke(obj);
                            if (objInvoke != null) {
                                obj5 = objInvoke;
                            }
                            Object objPut = concurrentHashMap.put(obj, obj5);
                            if (objPut == kVar) {
                                nVar2.unlock();
                                return objInvoke;
                            }
                            assertionErrorC = c(obj, objPut);
                            throw assertionErrorC;
                        } catch (Throwable e2) {
                            if (jb.m.i(e2)) {
                                try {
                                    Object objRemove = concurrentHashMap.remove(obj);
                                    if (objRemove != kVar) {
                                        throw b(obj, objRemove);
                                    }
                                    throw e2;
                                } finally {
                                }
                            }
                            a aVar = lVar.f8688b;
                            if (e2 == assertionErrorC) {
                                try {
                                    concurrentHashMap.remove(obj);
                                    aVar.getClass();
                                    Intrinsics.checkNotNullParameter(e2, "e");
                                    throw e2;
                                } finally {
                                }
                            }
                            Object objPut2 = concurrentHashMap.put(obj, new jb.l(e2));
                            if (objPut2 != kVar) {
                                throw c(obj, objPut2);
                            }
                            aVar.getClass();
                            Intrinsics.checkNotNullParameter(e2, "e");
                            throw e2;
                        }
                        nVar2.unlock();
                        throw th;
                    }
                    jb.m.l(obj2);
                    assertionErrorC = obj2 != obj5 ? obj2 : null;
                    nVar2.unlock();
                } else {
                    jb.m.l(obj4);
                    if (obj4 != obj5) {
                        return obj4;
                    }
                }
                return assertionErrorC;
            default:
                C0716f refiner = (C0716f) obj;
                P constructor = (P) this.f8678b;
                Intrinsics.checkNotNullParameter(constructor, "$constructor");
                List arguments = (List) this.f8679c;
                Intrinsics.checkNotNullParameter(arguments, "$arguments");
                K attributes = (K) this.f8680d;
                Intrinsics.checkNotNullParameter(attributes, "$attributes");
                Intrinsics.checkNotNullParameter(refiner, "refiner");
                InterfaceC3814i descriptor = constructor.d();
                if (descriptor == null) {
                    return null;
                }
                refiner.getClass();
                Intrinsics.checkNotNullParameter(descriptor, "descriptor");
                return null;
        }
    }

    public j(l lVar, ConcurrentHashMap concurrentHashMap, W9.l lVar2) {
        if (lVar == null) {
            a(0);
            throw null;
        }
        this.f8678b = lVar;
        this.f8679c = concurrentHashMap;
        this.f8680d = lVar2;
    }
}
