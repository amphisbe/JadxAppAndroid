package vb;

import com.facebook.appevents.n;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: vb.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC4542b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC4542b f38363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC4542b f38364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC4542b f38365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EnumC4542b f38366d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final EnumC4542b f38367e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ EnumC4542b[] f38368f;

    static {
        EnumC4542b enumC4542b = new EnumC4542b("CPU_ACQUIRED", 0);
        f38363a = enumC4542b;
        EnumC4542b enumC4542b2 = new EnumC4542b("BLOCKING", 1);
        f38364b = enumC4542b2;
        EnumC4542b enumC4542b3 = new EnumC4542b("PARKING", 2);
        f38365c = enumC4542b3;
        EnumC4542b enumC4542b4 = new EnumC4542b("DORMANT", 3);
        f38366d = enumC4542b4;
        EnumC4542b enumC4542b5 = new EnumC4542b("TERMINATED", 4);
        f38367e = enumC4542b5;
        EnumC4542b[] enumC4542bArr = {enumC4542b, enumC4542b2, enumC4542b3, enumC4542b4, enumC4542b5};
        f38368f = enumC4542bArr;
        n.m(enumC4542bArr);
    }

    public static EnumC4542b valueOf(String str) {
        return (EnumC4542b) Enum.valueOf(EnumC4542b.class, str);
    }

    public static EnumC4542b[] values() {
        return (EnumC4542b[]) f38368f.clone();
    }
}
