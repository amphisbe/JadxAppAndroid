package F0;

import ab.InterfaceC0713c;
import android.content.Context;
import android.graphics.PointF;
import android.os.Handler;
import android.view.View;
import c7.AbstractC1079d;
import f7.C3471a;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import ka.InterfaceC3807b;
import ka.InterfaceC3814i;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import r6.C4350b;

/* JADX INFO: renamed from: F0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0455b implements InterfaceC0713c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f2750c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f2751d;

    public C0455b(InterfaceC3807b interfaceC3807b, InterfaceC3807b interfaceC3807b2, boolean z3) {
        this.f2748a = 1;
        this.f2749b = z3;
        this.f2750c = interfaceC3807b;
        this.f2751d = interfaceC3807b2;
    }

    public static String d(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: ".concat(cls.getName());
        }
        if (!Modifier.isAbstract(modifiers)) {
            return null;
        }
        return "Abstract classes can't be instantiated! Adjust the R8 configuration or register an InstanceCreator or a TypeAdapter for this type. Class name: " + cls.getName() + "\nSee " + "https://github.com/google/gson/blob/main/Troubleshooting.md#".concat("r8-abstract-class");
    }

    @Override // ab.InterfaceC0713c
    public boolean a(Za.P c12, Za.P c22) {
        InterfaceC3807b a3 = (InterfaceC3807b) this.f2750c;
        Intrinsics.checkNotNullParameter(a3, "$a");
        InterfaceC3807b b8 = (InterfaceC3807b) this.f2751d;
        Intrinsics.checkNotNullParameter(b8, "$b");
        Intrinsics.checkNotNullParameter(c12, "c1");
        Intrinsics.checkNotNullParameter(c22, "c2");
        if (Intrinsics.areEqual(c12, c22)) {
            return true;
        }
        InterfaceC3814i interfaceC3814iD = c12.d();
        InterfaceC3814i interfaceC3814iD2 = c22.d();
        if (!(interfaceC3814iD instanceof ka.W) || !(interfaceC3814iD2 instanceof ka.W)) {
            return false;
        }
        return La.c.f5409a.d((ka.W) interfaceC3814iD, (ka.W) interfaceC3814iD2, this.f2749b, new La.b(a3, b8));
    }

    public boolean b(View view) {
        C0455b c0455b = (C0455b) this.f2751d;
        return c0455b != null ? c0455b.b(view) : Q8.b.a(view, (PointF) this.f2750c, this.f2749b);
    }

    public boolean c(View view) {
        C0455b c0455b = (C0455b) this.f2751d;
        return c0455b != null ? c0455b.c(view) : Q8.b.b(view, (PointF) this.f2750c);
    }

    public boolean e(T2.c cVar) {
        boolean z3 = true;
        if (cVar == null) {
            return true;
        }
        boolean zRemove = ((Set) this.f2750c).remove(cVar);
        if (!((ArrayList) this.f2751d).remove(cVar) && !zRemove) {
            z3 = false;
        }
        if (z3) {
            cVar.clear();
        }
        return z3;
    }

    public c7.m f(C3471a c3471a) {
        c7.m bVar;
        Type type = c3471a.f31914b;
        Map map = (Map) this.f2750c;
        if (map.get(type) != null) {
            throw new ClassCastException();
        }
        Class cls = c3471a.f31913a;
        if (map.get(cls) != null) {
            throw new ClassCastException();
        }
        c7.m c4350b = null;
        c7.m aVar = EnumSet.class.isAssignableFrom(cls) ? new Z6.a(type, 4) : cls == EnumMap.class ? new R0.G(type, 10) : null;
        if (aVar != null) {
            return aVar;
        }
        AbstractC1079d.f((List) this.f2751d);
        if (Modifier.isAbstract(cls.getModifiers())) {
            bVar = null;
        } else {
            try {
                Constructor declaredConstructor = cls.getDeclaredConstructor(null);
                String strG = e7.c.g(declaredConstructor);
                bVar = strG != null ? new D6.b(strG, 4, false) : new Z6.a(declaredConstructor, 5);
            } catch (NoSuchMethodException unused) {
                bVar = null;
            }
        }
        if (bVar != null) {
            return bVar;
        }
        if (Collection.class.isAssignableFrom(cls)) {
            c4350b = SortedSet.class.isAssignableFrom(cls) ? new B8.c(18) : Set.class.isAssignableFrom(cls) ? new N6.e(18) : Queue.class.isAssignableFrom(cls) ? new Rb.c(18) : new Z5.e(18);
        } else if (Map.class.isAssignableFrom(cls)) {
            c4350b = ConcurrentNavigableMap.class.isAssignableFrom(cls) ? new C4350b() : ConcurrentMap.class.isAssignableFrom(cls) ? new B8.c(19) : SortedMap.class.isAssignableFrom(cls) ? new N6.e(19) : (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(new C3471a(((ParameterizedType) type).getActualTypeArguments()[0]).f31913a)) ? new Z5.e(19) : new Rb.c(19);
        }
        if (c4350b != null) {
            return c4350b;
        }
        String strD = d(cls);
        if (strD != null) {
            return new D6.b(strD, 3, false);
        }
        if (this.f2749b) {
            return new Z6.a(cls, 3);
        }
        String strM = "Unable to create instance of " + cls + "; usage of JDK Unsafe is disabled. Registering an InstanceCreator or a TypeAdapter for this type, adding a no-args constructor, or enabling usage of JDK Unsafe may fix this problem.";
        if (cls.getDeclaredConstructors().length == 0) {
            strM = AbstractC3879d.m(strM, " Or adjust your R8 configuration to keep the no-args constructor of the class.");
        }
        c7.e eVar = new c7.e();
        eVar.f12178a = strM;
        return eVar;
    }

    public void g() {
        if (this.f2749b) {
            ((Context) this.f2750c).unregisterReceiver((RunnableC0454a) this.f2751d);
            this.f2749b = false;
        }
    }

    public String toString() {
        switch (this.f2748a) {
            case 3:
                return super.toString() + "{numRequests=" + ((Set) this.f2750c).size() + ", isPaused=" + this.f2749b + "}";
            case 4:
                return ((Map) this.f2750c).toString();
            default:
                return super.toString();
        }
    }

    public C0455b(int i7) {
        this.f2748a = i7;
        switch (i7) {
            case 3:
                this.f2750c = Collections.newSetFromMap(new WeakHashMap());
                this.f2751d = new ArrayList();
                break;
            default:
                this.f2749b = true;
                break;
        }
    }

    public C0455b(Context context, Handler handler, T t10) {
        this.f2748a = 0;
        this.f2750c = context.getApplicationContext();
        this.f2751d = new RunnableC0454a(this, handler, t10);
    }

    public C0455b(Map map, boolean z3, List list) {
        this.f2748a = 4;
        this.f2750c = map;
        this.f2749b = z3;
        this.f2751d = list;
    }
}
