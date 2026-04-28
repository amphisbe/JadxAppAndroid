package ea;

import fa.InterfaceC3487g;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import ka.InterfaceC3800O;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import na.C4051G;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class o0 extends r implements ba.z {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Object f31583m = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final G f31584g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f31585h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f31586i;
    public final Object j;
    public final Object k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final v0 f31587l;

    public o0(G g10, String str, String str2, C4051G c4051g, Object obj) {
        this.f31584g = g10;
        this.f31585h = str;
        this.f31586i = str2;
        this.j = obj;
        this.k = C8.a.k(J9.h.f4468b, new i0(this, 0));
        v0 v0VarR = com.bumptech.glide.c.r(c4051g, new i0(this, 1));
        Intrinsics.checkNotNullExpressionValue(v0VarR, "lazySoft(...)");
        this.f31587l = v0VarR;
    }

    @Override // ea.r
    public final InterfaceC3487g c() {
        return m().c();
    }

    @Override // ea.r
    public final G d() {
        return this.f31584g;
    }

    @Override // ea.r
    public final InterfaceC3487g e() {
        m().getClass();
        return null;
    }

    public final boolean equals(Object obj) {
        o0 o0VarC = B0.c(obj);
        return o0VarC != null && Intrinsics.areEqual(this.f31584g, o0VarC.f31584g) && Intrinsics.areEqual(this.f31585h, o0VarC.f31585h) && Intrinsics.areEqual(this.f31586i, o0VarC.f31586i) && Intrinsics.areEqual(this.j, o0VarC.j);
    }

    @Override // ba.InterfaceC0998c
    public final String getName() {
        return this.f31585h;
    }

    public final int hashCode() {
        return this.f31586i.hashCode() + AbstractC3879d.f(this.f31584g.hashCode() * 31, 31, this.f31585h);
    }

    @Override // ea.r
    public final boolean i() {
        return this.j != CallableReference.NO_RECEIVER;
    }

    @Override // ba.z
    public final boolean isConst() {
        return f().isConst();
    }

    @Override // ba.z
    public final boolean isLateinit() {
        return f().i0();
    }

    @Override // ba.InterfaceC0998c
    public final boolean isSuspend() {
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [J9.g, java.lang.Object] */
    public final Member j() {
        if (!f().r()) {
            return null;
        }
        Ia.b bVar = z0.f31638a;
        android.support.v4.media.session.a aVarB = z0.b(f());
        if (aVarB instanceof C3396m) {
            C3396m c3396m = (C3396m) aVarB;
            Ga.e eVar = c3396m.f31570e;
            if ((eVar.f3347b & 16) == 16) {
                Ga.c cVar = eVar.f3352g;
                int i7 = cVar.f3335b;
                if ((i7 & 1) != 1 || (i7 & 2) != 2) {
                    return null;
                }
                int i9 = cVar.f3336c;
                Fa.f fVar = c3396m.f31571f;
                return this.f31584g.c(fVar.getString(i9), fVar.getString(cVar.f3337d));
            }
        }
        return (Field) this.k.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object k(Member member, Object obj, Object obj2) throws H0.o {
        try {
            Object obj3 = f31583m;
            if ((obj == obj3 || obj2 == obj3) && f().C() == null) {
                throw new RuntimeException("'" + this + "' is not an extension property and thus getExtensionDelegate() is not going to work, use getDelegate() instead");
            }
            Object objF = i() ? AbstractC4550a.f(this.j, f()) : obj;
            if (objF == obj3) {
                objF = null;
            }
            if (!i()) {
                obj = obj2;
            }
            if (obj == obj3) {
                obj = null;
            }
            AccessibleObject accessibleObject = member instanceof AccessibleObject ? (AccessibleObject) member : null;
            if (accessibleObject != null) {
                accessibleObject.setAccessible(C8.a.h(this));
            }
            if (member == 0) {
                return null;
            }
            if (member instanceof Field) {
                return ((Field) member).get(objF);
            }
            if (!(member instanceof Method)) {
                throw new AssertionError("delegate field/method " + member + " neither field nor method");
            }
            int length = ((Method) member).getParameterTypes().length;
            if (length == 0) {
                return ((Method) member).invoke(null, null);
            }
            if (length == 1) {
                Method method = (Method) member;
                if (objF == null) {
                    Class<?> cls = ((Method) member).getParameterTypes()[0];
                    Intrinsics.checkNotNullExpressionValue(cls, "get(...)");
                    objF = B0.e(cls);
                }
                return method.invoke(null, objF);
            }
            if (length != 2) {
                throw new AssertionError("delegate method " + member + " should take 0, 1, or 2 parameters");
            }
            Method method2 = (Method) member;
            if (obj == null) {
                Class<?> cls2 = ((Method) member).getParameterTypes()[1];
                Intrinsics.checkNotNullExpressionValue(cls2, "get(...)");
                obj = B0.e(cls2);
            }
            return method2.invoke(null, objF, obj);
        } catch (IllegalAccessException cause) {
            Intrinsics.checkNotNullParameter(cause, "cause");
            throw new H0.o("Cannot obtain the delegate of a non-accessible property. Use \"isAccessible = true\" to make the property accessible", cause);
        }
    }

    @Override // ea.r
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final InterfaceC3800O f() {
        Object objInvoke = this.f31587l.invoke();
        Intrinsics.checkNotNullExpressionValue(objInvoke, "invoke(...)");
        return (InterfaceC3800O) objInvoke;
    }

    public abstract l0 m();

    public final String toString() {
        Ka.i iVar = y0.f31636a;
        return y0.c(f());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public o0(G container, String name, String signature, Object obj) {
        this(container, name, signature, null, obj);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(signature, "signature");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public o0(G container, C4051G descriptor) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        String strB = descriptor.getName().b();
        Intrinsics.checkNotNullExpressionValue(strB, "asString(...)");
        this(container, strB, z0.b(descriptor).d(), descriptor, CallableReference.NO_RECEIVER);
    }
}
