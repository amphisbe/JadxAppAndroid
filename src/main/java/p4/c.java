package P4;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f6334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f6335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ c[] f6336c;

    static {
        c cVar = new c("MTML_INTEGRITY_DETECT", 0);
        f6334a = cVar;
        c cVar2 = new c("MTML_APP_EVENT_PREDICTION", 1);
        f6335b = cVar2;
        f6336c = new c[]{cVar, cVar2};
    }

    public static c valueOf(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return (c) Enum.valueOf(c.class, value);
    }

    public static c[] values() {
        return (c[]) Arrays.copyOf(f6336c, 2);
    }

    public final String a() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return "integrity_detect";
        }
        if (iOrdinal == 1) {
            return "app_event_pred";
        }
        throw new A0.f();
    }

    public final String b() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return "MTML_INTEGRITY_DETECT";
        }
        if (iOrdinal == 1) {
            return "MTML_APP_EVENT_PRED";
        }
        throw new A0.f();
    }
}
