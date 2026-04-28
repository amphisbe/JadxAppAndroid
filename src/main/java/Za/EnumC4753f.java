package za;

import com.facebook.appevents.n;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: za.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC4753f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ EnumC4753f[] f39948a;

    static {
        EnumC4753f[] enumC4753fArr = {new EnumC4753f("SOURCE", 0), new EnumC4753f("BINARY", 1)};
        f39948a = enumC4753fArr;
        n.m(enumC4753fArr);
    }

    public static EnumC4753f valueOf(String str) {
        return (EnumC4753f) Enum.valueOf(EnumC4753f.class, str);
    }

    public static EnumC4753f[] values() {
        return (EnumC4753f[]) f39948a.clone();
    }
}
