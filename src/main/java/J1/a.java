package J1;

import A0.f;
import M4.l;
import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import com.formal.shortsky.R;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile a f4319d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f4320e = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f4323c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f4322b = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f4321a = new HashMap();

    public a(Context context) {
        this.f4323c = context.getApplicationContext();
    }

    public static a c(Context context) {
        if (f4319d == null) {
            synchronized (f4320e) {
                try {
                    if (f4319d == null) {
                        f4319d = new a(context);
                    }
                } finally {
                }
            }
        }
        return f4319d;
    }

    public final void a(Bundle bundle) {
        HashSet hashSet;
        String string = this.f4323c.getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    hashSet = this.f4322b;
                    if (!zHasNext) {
                        break;
                    }
                    String next = it.next();
                    if (string.equals(bundle.getString(next, null))) {
                        Class<?> cls = Class.forName(next);
                        if (b.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    b((Class) it2.next(), hashSet2);
                }
            } catch (ClassNotFoundException e2) {
                throw new f(e2);
            }
        }
    }

    public final Object b(Class cls, HashSet hashSet) {
        Object objCreate;
        if (l.t()) {
            try {
                Trace.beginSection(cls.getSimpleName());
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        HashMap map = this.f4321a;
        if (map.containsKey(cls)) {
            objCreate = map.get(cls);
        } else {
            hashSet.add(cls);
            try {
                b bVar = (b) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listDependencies = bVar.dependencies();
                if (!listDependencies.isEmpty()) {
                    for (Class cls2 : listDependencies) {
                        if (!map.containsKey(cls2)) {
                            b(cls2, hashSet);
                        }
                    }
                }
                objCreate = bVar.create(this.f4323c);
                hashSet.remove(cls);
                map.put(cls, objCreate);
            } catch (Throwable th2) {
                throw new f(th2);
            }
        }
        Trace.endSection();
        return objCreate;
    }
}
