package K4;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ b[] f4684a = {new b("MANUAL", 0), new b("INFERENCE", 1)};

    /* JADX INFO: Fake field, exist only in values array */
    b EF5;

    public static b valueOf(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return (b) Enum.valueOf(b.class, value);
    }

    public static b[] values() {
        return (b[]) Arrays.copyOf(f4684a, 2);
    }
}
