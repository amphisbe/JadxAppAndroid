package Za;

import ab.C0716f;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class G extends U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8931a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f8933c;

    public G(AbstractC0685y abstractC0685y, f0 f0Var) {
        if (f0Var == null) {
            e(0);
            throw null;
        }
        if (abstractC0685y == null) {
            e(1);
            throw null;
        }
        this.f8932b = f0Var;
        this.f8933c = abstractC0685y;
    }

    public static /* synthetic */ void e(int i7) {
        String str = (i7 == 4 || i7 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i7 == 4 || i7 == 5) ? 2 : 3];
        switch (i7) {
            case 1:
            case 2:
            case 3:
                objArr[0] = "type";
                break;
            case 4:
            case 5:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
                break;
            case 6:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "projection";
                break;
        }
        if (i7 == 4) {
            objArr[1] = "getProjectionKind";
        } else if (i7 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
        } else {
            objArr[1] = "getType";
        }
        if (i7 == 3) {
            objArr[2] = "replaceType";
        } else if (i7 != 4 && i7 != 5) {
            if (i7 != 6) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "refine";
            }
        }
        String str2 = String.format(str, objArr);
        if (i7 != 4 && i7 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // Za.U
    public final f0 a() {
        switch (this.f8931a) {
            case 0:
                return f0.f8986e;
            default:
                f0 f0Var = (f0) this.f8932b;
                if (f0Var != null) {
                    return f0Var;
                }
                e(4);
                throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [J9.g, java.lang.Object] */
    @Override // Za.U
    public final AbstractC0685y b() {
        switch (this.f8931a) {
            case 0:
                return (AbstractC0685y) this.f8933c.getValue();
            default:
                AbstractC0685y abstractC0685y = (AbstractC0685y) this.f8933c;
                if (abstractC0685y != null) {
                    return abstractC0685y;
                }
                e(5);
                throw null;
        }
    }

    @Override // Za.U
    public final boolean c() {
        switch (this.f8931a) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    @Override // Za.U
    public final U d(C0716f kotlinTypeRefiner) {
        switch (this.f8931a) {
            case 0:
                Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
                return this;
            default:
                if (kotlinTypeRefiner == null) {
                    e(6);
                    throw null;
                }
                kotlinTypeRefiner.getClass();
                AbstractC0685y type = (AbstractC0685y) this.f8933c;
                Intrinsics.checkNotNullParameter(type, "type");
                return new G(type, (f0) this.f8932b);
        }
    }

    public G(ka.W typeParameter) {
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        this.f8932b = typeParameter;
        this.f8933c = C8.a.k(J9.h.f4468b, new Ka.g(this, 11));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public G(AbstractC0685y abstractC0685y) {
        this(abstractC0685y, f0.f8984c);
        if (abstractC0685y != null) {
        } else {
            e(2);
            throw null;
        }
    }
}
