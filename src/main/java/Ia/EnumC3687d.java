package ia;

import com.facebook.appevents.n;
import r6.C4350b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ia.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC3687d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4350b f33248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ EnumC3687d[] f33249b;

    static {
        EnumC3687d[] enumC3687dArr = {new EnumC3687d("Function", 0), new EnumC3687d("SuspendFunction", 1), new EnumC3687d("KFunction", 2), new EnumC3687d("KSuspendFunction", 3), new EnumC3687d("UNKNOWN", 4)};
        f33249b = enumC3687dArr;
        n.m(enumC3687dArr);
        f33248a = new C4350b();
    }

    public static EnumC3687d valueOf(String str) {
        return (EnumC3687d) Enum.valueOf(EnumC3687d.class, str);
    }

    public static EnumC3687d[] values() {
        return (EnumC3687d[]) f33249b.clone();
    }
}
