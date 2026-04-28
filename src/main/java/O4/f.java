package O4;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f6134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f6135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ f[] f6136c;

    static {
        f fVar = new f("MOBILE_INSTALL_EVENT", 0);
        f6134a = fVar;
        f fVar2 = new f("CUSTOM_APP_EVENTS", 1);
        f6135b = fVar2;
        f6136c = new f[]{fVar, fVar2};
    }

    public static f valueOf(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return (f) Enum.valueOf(f.class, value);
    }

    public static f[] values() {
        return (f[]) Arrays.copyOf(f6136c, 2);
    }
}
