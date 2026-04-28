package fa;

import K9.AbstractC0528l;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes4.dex */
public final class u extends w implements InterfaceC3486f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object[] f31977f;

    /* JADX WARN: Illegal instructions before constructor call */
    public u(Method method, Object[] boundReceiverComponents) {
        Collection collectionX;
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(boundReceiverComponents, "boundReceiverComponents");
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        Intrinsics.checkNotNullExpressionValue(genericParameterTypes, "getGenericParameterTypes(...)");
        int length = boundReceiverComponents.length;
        Intrinsics.checkNotNullParameter(genericParameterTypes, "<this>");
        if (length < 0) {
            throw new IllegalArgumentException(AbstractC4549a.e(length, "Requested element count ", " is less than zero.").toString());
        }
        int length2 = genericParameterTypes.length - length;
        length2 = length2 < 0 ? 0 : length2;
        Intrinsics.checkNotNullParameter(genericParameterTypes, "<this>");
        if (length2 < 0) {
            throw new IllegalArgumentException(AbstractC4549a.e(length2, "Requested element count ", " is less than zero.").toString());
        }
        if (length2 == 0) {
            collectionX = K9.w.f4882a;
        } else {
            int length3 = genericParameterTypes.length;
            if (length2 >= length3) {
                collectionX = AbstractC0528l.F0(genericParameterTypes);
            } else if (length2 == 1) {
                collectionX = Yb.l.X(genericParameterTypes[length3 - 1]);
            } else {
                ArrayList arrayList = new ArrayList(length2);
                for (int i7 = length3 - length2; i7 < length3; i7++) {
                    arrayList.add(genericParameterTypes[i7]);
                }
                collectionX = arrayList;
            }
        }
        super(method, false, (Type[]) collectionX.toArray(new Type[0]));
        this.f31977f = boundReceiverComponents;
    }

    @Override // fa.InterfaceC3487g
    public final Object call(Object[] args) {
        Intrinsics.checkNotNullParameter(args, "args");
        fc.a.e(this, args);
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.addSpread(this.f31977f);
        spreadBuilder.addSpread(args);
        return e(null, spreadBuilder.toArray(new Object[spreadBuilder.size()]));
    }
}
