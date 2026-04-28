package I4;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f3992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o f3993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o f3994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ o[] f3995d;

    static {
        o oVar = new o("USER_DATA", 0);
        f3992a = oVar;
        o oVar2 = new o("APP_DATA", 1);
        f3993b = oVar2;
        o oVar3 = new o("CUSTOM_DATA", 2);
        f3994c = oVar3;
        f3995d = new o[]{oVar, oVar2, oVar3, new o("CUSTOM_EVENTS", 3)};
    }

    public static o valueOf(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return (o) Enum.valueOf(o.class, value);
    }

    public static o[] values() {
        return (o[]) Arrays.copyOf(f3995d, 4);
    }
}
