package fa;

import java.lang.reflect.Constructor;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: renamed from: fa.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3488h extends x implements InterfaceC3486f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f31967e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f31968f;

    /* JADX WARN: Illegal instructions before constructor call */
    public C3488h(Constructor constructor, Object obj, int i7) {
        this.f31967e = i7;
        switch (i7) {
            case 1:
                Intrinsics.checkNotNullParameter(constructor, "constructor");
                Class declaringClass = constructor.getDeclaringClass();
                Intrinsics.checkNotNullExpressionValue(declaringClass, "getDeclaringClass(...)");
                Type[] genericParameterTypes = constructor.getGenericParameterTypes();
                Intrinsics.checkNotNullExpressionValue(genericParameterTypes, "getGenericParameterTypes(...)");
                super(constructor, declaringClass, null, genericParameterTypes);
                this.f31968f = obj;
                break;
            default:
                Intrinsics.checkNotNullParameter(constructor, "constructor");
                Class declaringClass2 = constructor.getDeclaringClass();
                Intrinsics.checkNotNullExpressionValue(declaringClass2, "getDeclaringClass(...)");
                Type[] genericParameterTypes2 = constructor.getGenericParameterTypes();
                Intrinsics.checkNotNullExpressionValue(genericParameterTypes2, "getGenericParameterTypes(...)");
                super(constructor, declaringClass2, null, (Type[]) (genericParameterTypes2.length <= 2 ? new Type[0] : Yb.d.N(genericParameterTypes2, 1, genericParameterTypes2.length - 1)));
                this.f31968f = obj;
                break;
        }
    }

    @Override // fa.InterfaceC3487g
    public final Object call(Object[] args) {
        switch (this.f31967e) {
            case 0:
                Intrinsics.checkNotNullParameter(args, "args");
                fc.a.e(this, args);
                Constructor constructor = (Constructor) this.f31980a;
                SpreadBuilder spreadBuilder = new SpreadBuilder(3);
                spreadBuilder.add(this.f31968f);
                spreadBuilder.addSpread(args);
                spreadBuilder.add(null);
                return constructor.newInstance(spreadBuilder.toArray(new Object[spreadBuilder.size()]));
            default:
                Intrinsics.checkNotNullParameter(args, "args");
                fc.a.e(this, args);
                Constructor constructor2 = (Constructor) this.f31980a;
                SpreadBuilder spreadBuilder2 = new SpreadBuilder(2);
                spreadBuilder2.add(this.f31968f);
                spreadBuilder2.addSpread(args);
                return constructor2.newInstance(spreadBuilder2.toArray(new Object[spreadBuilder2.size()]));
        }
    }
}
