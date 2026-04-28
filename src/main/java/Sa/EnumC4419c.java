package sa;

import com.facebook.appevents.n;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: sa.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC4419c implements InterfaceC4417a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC4419c f37287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC4419c f37288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC4419c f37289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EnumC4419c f37290d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final EnumC4419c f37291e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final EnumC4419c f37292f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final EnumC4419c f37293g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final EnumC4419c f37294h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ EnumC4419c[] f37295i;

    static {
        EnumC4419c enumC4419c = new EnumC4419c("FROM_IDE", 0);
        EnumC4419c enumC4419c2 = new EnumC4419c("FROM_BACKEND", 1);
        EnumC4419c enumC4419c3 = new EnumC4419c("FROM_TEST", 2);
        EnumC4419c enumC4419c4 = new EnumC4419c("FROM_BUILTINS", 3);
        f37287a = enumC4419c4;
        EnumC4419c enumC4419c5 = new EnumC4419c("WHEN_CHECK_DECLARATION_CONFLICTS", 4);
        EnumC4419c enumC4419c6 = new EnumC4419c("WHEN_CHECK_OVERRIDES", 5);
        EnumC4419c enumC4419c7 = new EnumC4419c("FOR_SCRIPT", 6);
        EnumC4419c enumC4419c8 = new EnumC4419c("FROM_REFLECTION", 7);
        f37288b = enumC4419c8;
        EnumC4419c enumC4419c9 = new EnumC4419c("WHEN_RESOLVE_DECLARATION", 8);
        EnumC4419c enumC4419c10 = new EnumC4419c("WHEN_GET_DECLARATION_SCOPE", 9);
        EnumC4419c enumC4419c11 = new EnumC4419c("WHEN_RESOLVING_DEFAULT_TYPE_ARGUMENTS", 10);
        EnumC4419c enumC4419c12 = new EnumC4419c("FOR_ALREADY_TRACKED", 11);
        f37289c = enumC4419c12;
        EnumC4419c enumC4419c13 = new EnumC4419c("WHEN_GET_ALL_DESCRIPTORS", 12);
        f37290d = enumC4419c13;
        EnumC4419c enumC4419c14 = new EnumC4419c("WHEN_TYPING", 13);
        EnumC4419c enumC4419c15 = new EnumC4419c("WHEN_GET_SUPER_MEMBERS", 14);
        f37291e = enumC4419c15;
        EnumC4419c enumC4419c16 = new EnumC4419c("FOR_NON_TRACKED_SCOPE", 15);
        f37292f = enumC4419c16;
        EnumC4419c enumC4419c17 = new EnumC4419c("FROM_SYNTHETIC_SCOPE", 16);
        EnumC4419c enumC4419c18 = new EnumC4419c("FROM_DESERIALIZATION", 17);
        f37293g = enumC4419c18;
        EnumC4419c enumC4419c19 = new EnumC4419c("FROM_JAVA_LOADER", 18);
        f37294h = enumC4419c19;
        EnumC4419c[] enumC4419cArr = {enumC4419c, enumC4419c2, enumC4419c3, enumC4419c4, enumC4419c5, enumC4419c6, enumC4419c7, enumC4419c8, enumC4419c9, enumC4419c10, enumC4419c11, enumC4419c12, enumC4419c13, enumC4419c14, enumC4419c15, enumC4419c16, enumC4419c17, enumC4419c18, enumC4419c19, new EnumC4419c("WHEN_GET_LOCAL_VARIABLE", 19), new EnumC4419c("WHEN_FIND_BY_FQNAME", 20), new EnumC4419c("WHEN_GET_COMPANION_OBJECT", 21), new EnumC4419c("FOR_DEFAULT_IMPORTS", 22)};
        f37295i = enumC4419cArr;
        n.m(enumC4419cArr);
    }

    public static EnumC4419c valueOf(String str) {
        return (EnumC4419c) Enum.valueOf(EnumC4419c.class, str);
    }

    public static EnumC4419c[] values() {
        return (EnumC4419c[]) f37295i.clone();
    }
}
