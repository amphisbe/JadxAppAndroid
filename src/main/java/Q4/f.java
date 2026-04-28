package Q4;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f6697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f6698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f6699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ f[] f6700d;

    static {
        f fVar = new f("OPERATION_SUCCESS", 0);
        f6697a = fVar;
        f fVar2 = new f("SERVICE_NOT_AVAILABLE", 1);
        f6698b = fVar2;
        f fVar3 = new f("SERVICE_ERROR", 2);
        f6699c = fVar3;
        f6700d = new f[]{fVar, fVar2, fVar3};
    }

    public static f valueOf(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return (f) Enum.valueOf(f.class, value);
    }

    public static f[] values() {
        return (f[]) Arrays.copyOf(f6700d, 3);
    }
}
