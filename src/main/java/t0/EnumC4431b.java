package t0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: t0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC4431b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC4431b f37403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC4431b f37404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC4431b f37405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EnumC4431b f37406d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final EnumC4431b f37407e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final EnumC4431b f37408f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final EnumC4431b f37409g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ EnumC4431b[] f37410h;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC4431b EF0;

    static {
        EnumC4431b enumC4431b = new EnumC4431b("PENALTY_LOG", 0);
        EnumC4431b enumC4431b2 = new EnumC4431b("PENALTY_DEATH", 1);
        EnumC4431b enumC4431b3 = new EnumC4431b("DETECT_FRAGMENT_REUSE", 2);
        f37403a = enumC4431b3;
        EnumC4431b enumC4431b4 = new EnumC4431b("DETECT_FRAGMENT_TAG_USAGE", 3);
        f37404b = enumC4431b4;
        EnumC4431b enumC4431b5 = new EnumC4431b("DETECT_WRONG_NESTED_HIERARCHY", 4);
        f37405c = enumC4431b5;
        EnumC4431b enumC4431b6 = new EnumC4431b("DETECT_RETAIN_INSTANCE_USAGE", 5);
        f37406d = enumC4431b6;
        EnumC4431b enumC4431b7 = new EnumC4431b("DETECT_SET_USER_VISIBLE_HINT", 6);
        f37407e = enumC4431b7;
        EnumC4431b enumC4431b8 = new EnumC4431b("DETECT_TARGET_FRAGMENT_USAGE", 7);
        f37408f = enumC4431b8;
        EnumC4431b enumC4431b9 = new EnumC4431b("DETECT_WRONG_FRAGMENT_CONTAINER", 8);
        f37409g = enumC4431b9;
        f37410h = new EnumC4431b[]{enumC4431b, enumC4431b2, enumC4431b3, enumC4431b4, enumC4431b5, enumC4431b6, enumC4431b7, enumC4431b8, enumC4431b9};
    }

    public static EnumC4431b valueOf(String str) {
        return (EnumC4431b) Enum.valueOf(EnumC4431b.class, str);
    }

    public static EnumC4431b[] values() {
        return (EnumC4431b[]) f37410h.clone();
    }
}
