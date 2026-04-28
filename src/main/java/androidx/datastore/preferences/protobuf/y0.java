package androidx.datastore.preferences.protobuf;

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
/* JADX INFO: loaded from: classes.dex */
public class y0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u0 f9862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final v0 f9863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final w0 f9864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ y0[] f9865f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z0 f9866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9867b;

    /* JADX INFO: Fake field, exist only in values array */
    y0 EF10;

    /* JADX INFO: Fake field, exist only in values array */
    y0 EF11;

    /* JADX INFO: Fake field, exist only in values array */
    y0 EF12;

    static {
        y0 y0Var = new y0("DOUBLE", 0, z0.DOUBLE, 1);
        y0 y0Var2 = new y0("FLOAT", 1, z0.FLOAT, 5);
        z0 z0Var = z0.LONG;
        y0 y0Var3 = new y0("INT64", 2, z0Var, 0);
        y0 y0Var4 = new y0("UINT64", 3, z0Var, 0);
        z0 z0Var2 = z0.INT;
        y0 y0Var5 = new y0("INT32", 4, z0Var2, 0);
        y0 y0Var6 = new y0("FIXED64", 5, z0Var, 1);
        y0 y0Var7 = new y0("FIXED32", 6, z0Var2, 5);
        y0 y0Var8 = new y0("BOOL", 7, z0.BOOLEAN, 0);
        u0 u0Var = new u0("STRING", 8, z0.STRING, 2);
        f9862c = u0Var;
        z0 z0Var3 = z0.MESSAGE;
        v0 v0Var = new v0("GROUP", 9, z0Var3, 3);
        f9863d = v0Var;
        w0 w0Var = new w0("MESSAGE", 10, z0Var3, 2);
        f9864e = w0Var;
        f9865f = new y0[]{y0Var, y0Var2, y0Var3, y0Var4, y0Var5, y0Var6, y0Var7, y0Var8, u0Var, v0Var, w0Var, new x0("BYTES", 11, z0.BYTE_STRING, 2), new y0("UINT32", 12, z0Var2, 0), new y0("ENUM", 13, z0.ENUM, 0), new y0("SFIXED32", 14, z0Var2, 5), new y0("SFIXED64", 15, z0Var, 1), new y0("SINT32", 16, z0Var2, 0), new y0("SINT64", 17, z0Var, 0)};
    }

    public y0(String str, int i7, z0 z0Var, int i9) {
        this.f9866a = z0Var;
        this.f9867b = i9;
    }

    public static y0 valueOf(String str) {
        return (y0) Enum.valueOf(y0.class, str);
    }

    public static y0[] values() {
        return (y0[]) f9865f.clone();
    }
}
