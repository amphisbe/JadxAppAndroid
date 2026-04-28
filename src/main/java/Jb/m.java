package jb;

import K9.t;
import K9.w;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f33528a = new k();

    public static /* synthetic */ void a(int i7) {
        Object[] objArr = new Object[3];
        switch (i7) {
            case 1:
            case 5:
            case 8:
            case 11:
            case 15:
            case 18:
            case 21:
            case 23:
                objArr[0] = "neighbors";
                break;
            case 2:
            case 12:
            case 16:
            case 19:
            case 24:
                objArr[0] = "visited";
                break;
            case 3:
            case 6:
            case 13:
            case 25:
                objArr[0] = "handler";
                break;
            case 4:
            case 7:
            case 17:
            case 20:
            default:
                objArr[0] = "nodes";
                break;
            case 9:
                objArr[0] = "predicate";
                break;
            case 10:
            case 14:
                objArr[0] = "node";
                break;
            case 22:
                objArr[0] = "current";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/DFS";
        switch (i7) {
            case 7:
            case 8:
            case 9:
                objArr[2] = "ifAny";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
                objArr[2] = "dfsFromNode";
                break;
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
                objArr[2] = "topologicalOrder";
                break;
            case 22:
            case 23:
            case 24:
            case 25:
                objArr[2] = "doDfs";
                break;
            default:
                objArr[2] = "dfs";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static final void b(AbstractCollection abstractCollection, Object obj) {
        Intrinsics.checkNotNullParameter(abstractCollection, "<this>");
        if (obj != null) {
            abstractCollection.add(obj);
        }
    }

    public static final List e(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        int size = arrayList.size();
        if (size == 0) {
            return w.f4882a;
        }
        if (size == 1) {
            return Yb.l.X(t.C0(arrayList));
        }
        arrayList.trimToSize();
        return arrayList;
    }

    public static Object f(Collection collection, b bVar, m mVar) {
        if (collection == null) {
            a(4);
            throw null;
        }
        Z6.a aVar = new Z6.a(19);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            g(it.next(), bVar, aVar, mVar);
        }
        return mVar.k();
    }

    public static void g(Object obj, b bVar, Z6.a aVar, m mVar) {
        if (obj == null) {
            a(22);
            throw null;
        }
        if (((HashSet) aVar.f8862b).add(obj) && mVar.d(obj)) {
            Iterator it = bVar.k(obj).iterator();
            while (it.hasNext()) {
                g(it.next(), bVar, aVar, mVar);
            }
            mVar.c(obj);
        }
    }

    public static Boolean h(Collection collection, b bVar, W9.l lVar) {
        if (collection == null) {
            a(7);
            throw null;
        }
        if (lVar != null) {
            return (Boolean) f(collection, bVar, new C3732a(lVar, new boolean[1]));
        }
        a(9);
        throw null;
    }

    public static final boolean i(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        Class<?> superclass = th.getClass();
        while (!Intrinsics.areEqual(superclass.getCanonicalName(), "com.intellij.openapi.progress.ProcessCanceledException")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                return false;
            }
        }
        return true;
    }

    public static final Ha.f j(Va.k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<this>");
        kVar.getClass();
        return Ha.f.f3858g;
    }

    public static void l(Object obj) throws Throwable {
        if (obj instanceof l) {
            Throwable e2 = ((l) obj).f33527a;
            Intrinsics.checkNotNullParameter(e2, "e");
            throw e2;
        }
    }

    public void c(Object obj) {
    }

    public abstract boolean d(Object obj);

    public abstract Object k();
}
