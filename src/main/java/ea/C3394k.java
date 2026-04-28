package ea;

import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;
import qa.AbstractC4285c;

/* JADX INFO: renamed from: ea.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3394k extends android.support.v4.media.session.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Field f31560c;

    public C3394k(Field field) {
        Intrinsics.checkNotNullParameter(field, "field");
        this.f31560c = field;
    }

    @Override // android.support.v4.media.session.a
    public final String d() {
        StringBuilder sb2 = new StringBuilder();
        Field field = this.f31560c;
        String name = field.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        sb2.append(ta.x.a(name));
        sb2.append("()");
        Class<?> type = field.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        sb2.append(AbstractC4285c.b(type));
        return sb2.toString();
    }
}
