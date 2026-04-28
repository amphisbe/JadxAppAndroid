package I4;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f3944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f3945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f3946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ h[] f3947d;

    static {
        h hVar = new h("ARRAY", 0);
        f3944a = hVar;
        h hVar2 = new h("BOOL", 1);
        f3945b = hVar2;
        h hVar3 = new h("INT", 2);
        f3946c = hVar3;
        f3947d = new h[]{hVar, hVar2, hVar3};
    }

    public static h valueOf(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return (h) Enum.valueOf(h.class, value);
    }

    public static h[] values() {
        return (h[]) Arrays.copyOf(f3947d, 3);
    }
}
