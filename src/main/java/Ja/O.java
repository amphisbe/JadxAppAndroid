package Ja;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF12' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public class O {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final O f4519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final O f4520d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final L f4521e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final M f4522f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final O f4523g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ O[] f4524h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P f4525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4526b;

    /* JADX INFO: Fake field, exist only in values array */
    O EF10;

    /* JADX INFO: Fake field, exist only in values array */
    O EF11;

    /* JADX INFO: Fake field, exist only in values array */
    O EF12;

    static {
        O o9 = new O("DOUBLE", 0, P.DOUBLE, 1);
        O o10 = new O("FLOAT", 1, P.FLOAT, 5);
        P p7 = P.LONG;
        O o11 = new O("INT64", 2, p7, 0);
        O o12 = new O("UINT64", 3, p7, 0);
        P p10 = P.INT;
        O o13 = new O("INT32", 4, p10, 0);
        f4519c = o13;
        O o14 = new O("FIXED64", 5, p7, 1);
        O o15 = new O("FIXED32", 6, p10, 5);
        O o16 = new O("BOOL", 7, P.BOOLEAN, 0);
        f4520d = o16;
        K k = new K("STRING", 8, P.STRING, 2);
        P p11 = P.MESSAGE;
        L l9 = new L("GROUP", 9, p11, 3);
        f4521e = l9;
        M m3 = new M("MESSAGE", 10, p11, 2);
        f4522f = m3;
        N n10 = new N("BYTES", 11, P.BYTE_STRING, 2);
        O o17 = new O("UINT32", 12, p10, 0);
        O o18 = new O("ENUM", 13, P.ENUM, 0);
        f4523g = o18;
        f4524h = new O[]{o9, o10, o11, o12, o13, o14, o15, o16, k, l9, m3, n10, o17, o18, new O("SFIXED32", 14, p10, 5), new O("SFIXED64", 15, p7, 1), new O("SINT32", 16, p10, 0), new O("SINT64", 17, p7, 0)};
    }

    public O(String str, int i7, P p7, int i9) {
        this.f4525a = p7;
        this.f4526b = i9;
    }

    public static O valueOf(String str) {
        return (O) Enum.valueOf(O.class, str);
    }

    public static O[] values() {
        return (O[]) f4524h.clone();
    }

    public boolean a() {
        return !(this instanceof K);
    }
}
