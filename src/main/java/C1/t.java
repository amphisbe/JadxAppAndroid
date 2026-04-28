package C1;

import android.app.ActivityManager;
import android.content.Context;
import androidx.arch.core.executor.ArchTaskExecutor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import r6.C4350b;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f800d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f801e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f802f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Executor f803g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Executor f804h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public H2.k f805i;
    public boolean j;
    public final u k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f806l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f807m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f808n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final A4.i f809o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final LinkedHashSet f810p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public HashSet f811q;

    public t(Context context, Class klass, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(klass, "klass");
        this.f797a = context;
        this.f798b = klass;
        this.f799c = str;
        this.f800d = new ArrayList();
        this.f801e = new ArrayList();
        this.f802f = new ArrayList();
        this.k = u.f812a;
        this.f806l = true;
        this.f808n = -1L;
        this.f809o = new A4.i(2);
        this.f810p = new LinkedHashSet();
    }

    public final void a(D1.a... migrations) {
        Intrinsics.checkNotNullParameter(migrations, "migrations");
        if (this.f811q == null) {
            this.f811q = new HashSet();
        }
        for (D1.a aVar : migrations) {
            HashSet hashSet = this.f811q;
            Intrinsics.checkNotNull(hashSet);
            hashSet.add(Integer.valueOf(aVar.f1228a));
            HashSet hashSet2 = this.f811q;
            Intrinsics.checkNotNull(hashSet2);
            hashSet2.add(Integer.valueOf(aVar.f1229b));
        }
        this.f809o.q((D1.a[]) Arrays.copyOf(migrations, migrations.length));
    }

    public final v b() {
        u uVar;
        Executor executor = this.f803g;
        if (executor == null && this.f804h == null) {
            Executor iOThreadExecutor = ArchTaskExecutor.getIOThreadExecutor();
            this.f804h = iOThreadExecutor;
            this.f803g = iOThreadExecutor;
        } else if (executor != null && this.f804h == null) {
            this.f804h = executor;
        } else if (executor == null) {
            this.f803g = this.f804h;
        }
        HashSet hashSet = this.f811q;
        LinkedHashSet linkedHashSet = this.f810p;
        if (hashSet != null) {
            Intrinsics.checkNotNull(hashSet);
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (linkedHashSet.contains(Integer.valueOf(iIntValue))) {
                    throw new IllegalArgumentException(AbstractC3879d.k(iIntValue, "Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: ").toString());
                }
            }
        }
        G1.c c4350b = this.f805i;
        if (c4350b == null) {
            c4350b = new C4350b();
        }
        G1.c cVar = c4350b;
        if (this.f808n > 0) {
            if (this.f799c != null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.");
        }
        ArrayList arrayList = this.f800d;
        boolean z3 = this.j;
        u uVar2 = this.k;
        uVar2.getClass();
        Context context = this.f797a;
        Intrinsics.checkNotNullParameter(context, "context");
        u uVar3 = u.f812a;
        u uVar4 = u.f814c;
        if (uVar2 != uVar3) {
            uVar = uVar2;
        } else {
            Object systemService = context.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            if (activityManager != null) {
                Intrinsics.checkNotNullParameter(activityManager, "activityManager");
                if (!activityManager.isLowRamDevice()) {
                    uVar = uVar4;
                }
            }
            uVar2 = u.f813b;
            uVar = uVar2;
        }
        Executor executor2 = this.f803g;
        if (executor2 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Executor executor3 = this.f804h;
        if (executor3 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        C0359e configuration = new C0359e(context, this.f799c, cVar, this.f809o, arrayList, z3, uVar, executor2, executor3, this.f806l, this.f807m, linkedHashSet, this.f801e, this.f802f);
        Class klass = this.f798b;
        Intrinsics.checkNotNullParameter(klass, "klass");
        Intrinsics.checkNotNullParameter("_Impl", "suffix");
        Package r42 = klass.getPackage();
        Intrinsics.checkNotNull(r42);
        String fullPackage = r42.getName();
        String canonicalName = klass.getCanonicalName();
        Intrinsics.checkNotNull(canonicalName);
        Intrinsics.checkNotNullExpressionValue(fullPackage, "fullPackage");
        if (fullPackage.length() != 0) {
            canonicalName = canonicalName.substring(fullPackage.length() + 1);
            Intrinsics.checkNotNullExpressionValue(canonicalName, "this as java.lang.String).substring(startIndex)");
        }
        String str = mb.u.Z(canonicalName, '.', '_') + "_Impl";
        try {
            Class<?> cls = Class.forName(fullPackage.length() == 0 ? str : fullPackage + '.' + str, true, klass.getClassLoader());
            Intrinsics.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<T of androidx.room.Room.getGeneratedImplementation>");
            v vVar = (v) cls.getDeclaredConstructor(null).newInstance(null);
            vVar.getClass();
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            vVar.f819d = vVar.e(configuration);
            Set setH = vVar.h();
            BitSet bitSet = new BitSet();
            Iterator it2 = setH.iterator();
            while (true) {
                boolean zHasNext = it2.hasNext();
                LinkedHashMap linkedHashMap = vVar.f823h;
                ArrayList arrayList2 = configuration.f766n;
                int i7 = -1;
                if (zHasNext) {
                    Class cls2 = (Class) it2.next();
                    int size = arrayList2.size() - 1;
                    if (size >= 0) {
                        while (true) {
                            int i9 = size - 1;
                            if (cls2.isAssignableFrom(arrayList2.get(size).getClass())) {
                                bitSet.set(size);
                                i7 = size;
                                break;
                            }
                            if (i9 < 0) {
                                break;
                            }
                            size = i9;
                        }
                    }
                    if (i7 < 0) {
                        throw new IllegalArgumentException(("A required auto migration spec (" + cls2.getCanonicalName() + ") is missing in the database configuration.").toString());
                    }
                    linkedHashMap.put(cls2, arrayList2.get(i7));
                } else {
                    int size2 = arrayList2.size() - 1;
                    if (size2 >= 0) {
                        while (true) {
                            int i10 = size2 - 1;
                            if (!bitSet.get(size2)) {
                                throw new IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                            }
                            if (i10 < 0) {
                                break;
                            }
                            size2 = i10;
                        }
                    }
                    Iterator it3 = vVar.f(linkedHashMap).iterator();
                    while (true) {
                        boolean zContainsKey = false;
                        if (!it3.hasNext()) {
                            break;
                        }
                        D1.a aVar = (D1.a) it3.next();
                        int i11 = aVar.f1228a;
                        A4.i iVar = configuration.f758d;
                        LinkedHashMap linkedHashMap2 = (LinkedHashMap) iVar.f153b;
                        if (linkedHashMap2.containsKey(Integer.valueOf(i11))) {
                            Map map = (Map) linkedHashMap2.get(Integer.valueOf(i11));
                            if (map == null) {
                                K9.F.x();
                                map = K9.x.f4883a;
                            }
                            zContainsKey = map.containsKey(Integer.valueOf(aVar.f1229b));
                        }
                        if (!zContainsKey) {
                            iVar.q(aVar);
                        }
                    }
                    vVar.g().setWriteAheadLoggingEnabled(configuration.f761g == uVar4);
                    vVar.f822g = configuration.f759e;
                    vVar.f817b = configuration.f762h;
                    vVar.f818c = new G(configuration.f763i);
                    vVar.f821f = configuration.f760f;
                    Map mapI = vVar.i();
                    BitSet bitSet2 = new BitSet();
                    Iterator it4 = mapI.entrySet().iterator();
                    while (true) {
                        boolean zHasNext2 = it4.hasNext();
                        ArrayList arrayList3 = configuration.f765m;
                        if (!zHasNext2) {
                            int size3 = arrayList3.size() - 1;
                            if (size3 >= 0) {
                                while (true) {
                                    int i12 = size3 - 1;
                                    if (!bitSet2.get(size3)) {
                                        throw new IllegalArgumentException("Unexpected type converter " + arrayList3.get(size3) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                                    }
                                    if (i12 < 0) {
                                        break;
                                    }
                                    size3 = i12;
                                }
                            }
                            return vVar;
                        }
                        Map.Entry entry = (Map.Entry) it4.next();
                        Class cls3 = (Class) entry.getKey();
                        for (Class cls4 : (List) entry.getValue()) {
                            int size4 = arrayList3.size() - 1;
                            if (size4 >= 0) {
                                while (true) {
                                    int i13 = size4 - 1;
                                    if (cls4.isAssignableFrom(arrayList3.get(size4).getClass())) {
                                        bitSet2.set(size4);
                                        break;
                                    }
                                    if (i13 < 0) {
                                        break;
                                    }
                                    size4 = i13;
                                }
                                size4 = -1;
                            } else {
                                size4 = -1;
                            }
                            if (!(size4 >= 0)) {
                                throw new IllegalArgumentException(("A required type converter (" + cls4 + ") for " + cls3.getCanonicalName() + " is missing in the database configuration.").toString());
                            }
                            vVar.f825l.put(cls4, arrayList3.get(size4));
                        }
                    }
                }
            }
        } catch (ClassNotFoundException unused) {
            throw new RuntimeException("Cannot find implementation for " + klass.getCanonicalName() + ". " + str + " does not exist");
        } catch (IllegalAccessException unused2) {
            throw new RuntimeException("Cannot access the constructor " + klass.getCanonicalName());
        } catch (InstantiationException unused3) {
            throw new RuntimeException("Failed to create an instance of " + klass.getCanonicalName());
        }
    }
}
