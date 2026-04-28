package I4;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f3915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f3916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f3917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ a[] f3918d;

    static {
        a aVar = new a("MOBILE_APP_INSTALL", 0);
        f3915a = aVar;
        a aVar2 = new a("CUSTOM", 1);
        f3916b = aVar2;
        a aVar3 = new a("OTHER", 2);
        f3917c = aVar3;
        f3918d = new a[]{aVar, aVar2, aVar3};
    }

    public static a valueOf(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return (a) Enum.valueOf(a.class, value);
    }

    public static a[] values() {
        return (a[]) Arrays.copyOf(f3918d, 3);
    }
}
