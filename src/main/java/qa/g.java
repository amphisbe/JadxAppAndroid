package qa;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import za.InterfaceC4748a;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends AbstractC4287e implements InterfaceC4748a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f36418b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Ia.f fVar, Object[] values) {
        super(fVar);
        Intrinsics.checkNotNullParameter(values, "values");
        this.f36418b = values;
    }

    public final ArrayList a() {
        Object[] objArr = this.f36418b;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object value : objArr) {
            Intrinsics.checkNotNull(value);
            Intrinsics.checkNotNullParameter(value, "value");
            arrayList.add(AbstractC4285c.e(value.getClass()) ? new s(null, (Enum) value) : value instanceof Annotation ? new f(null, (Annotation) value) : value instanceof Object[] ? new g(null, (Object[]) value) : value instanceof Class ? new o(null, (Class) value) : new u(null, value));
        }
        return arrayList;
    }
}
