package u8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: u8.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC4506a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC4506a f37853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC4506a f37854b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC4506a f37855c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EnumC4506a f37856d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ EnumC4506a[] f37857e;

    static {
        EnumC4506a enumC4506a = new EnumC4506a("DragToUp", 0);
        f37853a = enumC4506a;
        EnumC4506a enumC4506a2 = new EnumC4506a("DragToBottom", 1);
        f37854b = enumC4506a2;
        EnumC4506a enumC4506a3 = new EnumC4506a("DragToLeft", 2);
        f37855c = enumC4506a3;
        EnumC4506a enumC4506a4 = new EnumC4506a("DragToRight", 3);
        f37856d = enumC4506a4;
        f37857e = new EnumC4506a[]{enumC4506a, enumC4506a2, enumC4506a3, enumC4506a4};
    }

    public static EnumC4506a valueOf(String str) {
        return (EnumC4506a) Enum.valueOf(EnumC4506a.class, str);
    }

    public static EnumC4506a[] values() {
        return (EnumC4506a[]) f37857e.clone();
    }
}
