package V4;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f7928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f7929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f7930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f7931d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f7932e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f7933f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ b[] f7934g;

    static {
        b bVar = new b("Unknown", 0);
        f7928a = bVar;
        b bVar2 = new b("Analysis", 1);
        f7929b = bVar2;
        b bVar3 = new b("AnrReport", 2);
        f7930c = bVar3;
        b bVar4 = new b("CrashReport", 3);
        f7931d = bVar4;
        b bVar5 = new b("CrashShield", 4);
        f7932e = bVar5;
        b bVar6 = new b("ThreadCheck", 5);
        f7933f = bVar6;
        f7934g = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6};
    }

    public static b valueOf(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return (b) Enum.valueOf(b.class, value);
    }

    public static b[] values() {
        return (b[]) Arrays.copyOf(f7934g, 6);
    }

    @Override // java.lang.Enum
    public final String toString() {
        int iOrdinal = ordinal();
        return iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? iOrdinal != 5 ? "Unknown" : "ThreadCheck" : "CrashShield" : "CrashReport" : "AnrReport" : "Analysis";
    }
}
