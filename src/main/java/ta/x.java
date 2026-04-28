package ta;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ia.c f37609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ia.b f37610b;

    static {
        Ia.c cVar = new Ia.c("kotlin.jvm.JvmField");
        f37609a = cVar;
        com.facebook.appevents.g.G(cVar);
        com.facebook.appevents.g.G(new Ia.c("kotlin.reflect.jvm.internal.ReflectionFactoryImpl"));
        f37610b = com.facebook.appevents.g.o("kotlin/jvm/internal/RepeatableContainer", false);
    }

    public static final String a(String propertyName) {
        Intrinsics.checkNotNullParameter(propertyName, "propertyName");
        if (c(propertyName)) {
            return propertyName;
        }
        return "get" + com.bumptech.glide.c.b(propertyName);
    }

    public static final String b(String propertyName) {
        String strB;
        Intrinsics.checkNotNullParameter(propertyName, "propertyName");
        StringBuilder sb2 = new StringBuilder("set");
        if (c(propertyName)) {
            strB = propertyName.substring(2);
            Intrinsics.checkNotNullExpressionValue(strB, "substring(...)");
        } else {
            strB = com.bumptech.glide.c.b(propertyName);
        }
        sb2.append(strB);
        return sb2.toString();
    }

    public static final boolean c(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (!mb.u.g0(name, "is", false) || name.length() == 2) {
            return false;
        }
        char cCharAt = name.charAt(2);
        return Intrinsics.compare(97, (int) cCharAt) > 0 || Intrinsics.compare((int) cCharAt, 122) > 0;
    }
}
