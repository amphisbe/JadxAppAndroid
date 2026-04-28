package androidx.datastore.preferences.protobuf;

import t.AbstractC4428f;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0739p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC0739p f9840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC0739p f9841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EnumC0739p[] f9842d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ EnumC0739p[] f9843e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9844a;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC0739p EF0;

    static {
        A a3 = A.DOUBLE;
        EnumC0739p enumC0739p = new EnumC0739p("DOUBLE", 0, 0, 1, a3);
        A a7 = A.FLOAT;
        EnumC0739p enumC0739p2 = new EnumC0739p("FLOAT", 1, 1, 1, a7);
        A a8 = A.LONG;
        EnumC0739p enumC0739p3 = new EnumC0739p("INT64", 2, 2, 1, a8);
        EnumC0739p enumC0739p4 = new EnumC0739p("UINT64", 3, 3, 1, a8);
        A a10 = A.INT;
        EnumC0739p enumC0739p5 = new EnumC0739p("INT32", 4, 4, 1, a10);
        EnumC0739p enumC0739p6 = new EnumC0739p("FIXED64", 5, 5, 1, a8);
        EnumC0739p enumC0739p7 = new EnumC0739p("FIXED32", 6, 6, 1, a10);
        A a11 = A.BOOLEAN;
        EnumC0739p enumC0739p8 = new EnumC0739p("BOOL", 7, 7, 1, a11);
        A a12 = A.STRING;
        EnumC0739p enumC0739p9 = new EnumC0739p("STRING", 8, 8, 1, a12);
        A a13 = A.MESSAGE;
        EnumC0739p enumC0739p10 = new EnumC0739p("MESSAGE", 9, 9, 1, a13);
        A a14 = A.BYTE_STRING;
        EnumC0739p enumC0739p11 = new EnumC0739p("BYTES", 10, 10, 1, a14);
        EnumC0739p enumC0739p12 = new EnumC0739p("UINT32", 11, 11, 1, a10);
        A a15 = A.ENUM;
        EnumC0739p enumC0739p13 = new EnumC0739p("ENUM", 12, 12, 1, a15);
        EnumC0739p enumC0739p14 = new EnumC0739p("SFIXED32", 13, 13, 1, a10);
        EnumC0739p enumC0739p15 = new EnumC0739p("SFIXED64", 14, 14, 1, a8);
        EnumC0739p enumC0739p16 = new EnumC0739p("SINT32", 15, 15, 1, a10);
        EnumC0739p enumC0739p17 = new EnumC0739p("SINT64", 16, 16, 1, a8);
        EnumC0739p enumC0739p18 = new EnumC0739p("GROUP", 17, 17, 1, a13);
        EnumC0739p enumC0739p19 = new EnumC0739p("DOUBLE_LIST", 18, 18, 2, a3);
        EnumC0739p enumC0739p20 = new EnumC0739p("FLOAT_LIST", 19, 19, 2, a7);
        EnumC0739p enumC0739p21 = new EnumC0739p("INT64_LIST", 20, 20, 2, a8);
        EnumC0739p enumC0739p22 = new EnumC0739p("UINT64_LIST", 21, 21, 2, a8);
        EnumC0739p enumC0739p23 = new EnumC0739p("INT32_LIST", 22, 22, 2, a10);
        EnumC0739p enumC0739p24 = new EnumC0739p("FIXED64_LIST", 23, 23, 2, a8);
        EnumC0739p enumC0739p25 = new EnumC0739p("FIXED32_LIST", 24, 24, 2, a10);
        EnumC0739p enumC0739p26 = new EnumC0739p("BOOL_LIST", 25, 25, 2, a11);
        EnumC0739p enumC0739p27 = new EnumC0739p("STRING_LIST", 26, 26, 2, a12);
        EnumC0739p enumC0739p28 = new EnumC0739p("MESSAGE_LIST", 27, 27, 2, a13);
        EnumC0739p enumC0739p29 = new EnumC0739p("BYTES_LIST", 28, 28, 2, a14);
        EnumC0739p enumC0739p30 = new EnumC0739p("UINT32_LIST", 29, 29, 2, a10);
        EnumC0739p enumC0739p31 = new EnumC0739p("ENUM_LIST", 30, 30, 2, a15);
        EnumC0739p enumC0739p32 = new EnumC0739p("SFIXED32_LIST", 31, 31, 2, a10);
        EnumC0739p enumC0739p33 = new EnumC0739p("SFIXED64_LIST", 32, 32, 2, a8);
        EnumC0739p enumC0739p34 = new EnumC0739p("SINT32_LIST", 33, 33, 2, a10);
        EnumC0739p enumC0739p35 = new EnumC0739p("SINT64_LIST", 34, 34, 2, a8);
        EnumC0739p enumC0739p36 = new EnumC0739p("DOUBLE_LIST_PACKED", 35, 35, 3, a3);
        f9840b = enumC0739p36;
        EnumC0739p enumC0739p37 = new EnumC0739p("FLOAT_LIST_PACKED", 36, 36, 3, a7);
        EnumC0739p enumC0739p38 = new EnumC0739p("INT64_LIST_PACKED", 37, 37, 3, a8);
        EnumC0739p enumC0739p39 = new EnumC0739p("UINT64_LIST_PACKED", 38, 38, 3, a8);
        EnumC0739p enumC0739p40 = new EnumC0739p("INT32_LIST_PACKED", 39, 39, 3, a10);
        EnumC0739p enumC0739p41 = new EnumC0739p("FIXED64_LIST_PACKED", 40, 40, 3, a8);
        EnumC0739p enumC0739p42 = new EnumC0739p("FIXED32_LIST_PACKED", 41, 41, 3, a10);
        EnumC0739p enumC0739p43 = new EnumC0739p("BOOL_LIST_PACKED", 42, 42, 3, a11);
        EnumC0739p enumC0739p44 = new EnumC0739p("UINT32_LIST_PACKED", 43, 43, 3, a10);
        EnumC0739p enumC0739p45 = new EnumC0739p("ENUM_LIST_PACKED", 44, 44, 3, a15);
        EnumC0739p enumC0739p46 = new EnumC0739p("SFIXED32_LIST_PACKED", 45, 45, 3, a10);
        EnumC0739p enumC0739p47 = new EnumC0739p("SFIXED64_LIST_PACKED", 46, 46, 3, a8);
        EnumC0739p enumC0739p48 = new EnumC0739p("SINT32_LIST_PACKED", 47, 47, 3, a10);
        EnumC0739p enumC0739p49 = new EnumC0739p("SINT64_LIST_PACKED", 48, 48, 3, a8);
        f9841c = enumC0739p49;
        f9843e = new EnumC0739p[]{enumC0739p, enumC0739p2, enumC0739p3, enumC0739p4, enumC0739p5, enumC0739p6, enumC0739p7, enumC0739p8, enumC0739p9, enumC0739p10, enumC0739p11, enumC0739p12, enumC0739p13, enumC0739p14, enumC0739p15, enumC0739p16, enumC0739p17, enumC0739p18, enumC0739p19, enumC0739p20, enumC0739p21, enumC0739p22, enumC0739p23, enumC0739p24, enumC0739p25, enumC0739p26, enumC0739p27, enumC0739p28, enumC0739p29, enumC0739p30, enumC0739p31, enumC0739p32, enumC0739p33, enumC0739p34, enumC0739p35, enumC0739p36, enumC0739p37, enumC0739p38, enumC0739p39, enumC0739p40, enumC0739p41, enumC0739p42, enumC0739p43, enumC0739p44, enumC0739p45, enumC0739p46, enumC0739p47, enumC0739p48, enumC0739p49, new EnumC0739p("GROUP_LIST", 49, 49, 2, a13), new EnumC0739p("MAP", 50, 50, 4, A.VOID)};
        EnumC0739p[] enumC0739pArrValues = values();
        f9842d = new EnumC0739p[enumC0739pArrValues.length];
        for (EnumC0739p enumC0739p50 : enumC0739pArrValues) {
            f9842d[enumC0739p50.f9844a] = enumC0739p50;
        }
    }

    public EnumC0739p(String str, int i7, int i9, int i10, A a3) {
        this.f9844a = i9;
        int iD = AbstractC4428f.d(i10);
        if (iD == 1 || iD == 3) {
            a3.getClass();
        }
        if (i10 == 1) {
            a3.ordinal();
        }
    }

    public static EnumC0739p valueOf(String str) {
        return (EnumC0739p) Enum.valueOf(EnumC0739p.class, str);
    }

    public static EnumC0739p[] values() {
        return (EnumC0739p[]) f9843e.clone();
    }

    public final int a() {
        return this.f9844a;
    }
}
