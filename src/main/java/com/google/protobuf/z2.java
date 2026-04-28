package com.google.protobuf;

import java.io.IOException;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'LOOSE' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes3.dex */
public abstract class z2 {
    private static final /* synthetic */ z2[] $VALUES;
    public static final z2 LAZY;
    public static final z2 LOOSE;
    public static final z2 STRICT;

    static {
        final String str = "LOOSE";
        final int i7 = 0;
        z2 z2Var = new z2(str, i7) { // from class: com.google.protobuf.w2
            {
                r2 r2Var = null;
            }

            @Override // com.google.protobuf.z2
            public Object readString(CodedInputStream codedInputStream) throws IOException {
                return codedInputStream.readString();
            }
        };
        LOOSE = z2Var;
        final String str2 = "STRICT";
        final int i9 = 1;
        z2 z2Var2 = new z2(str2, i9) { // from class: com.google.protobuf.x2
            {
                r2 r2Var = null;
            }

            @Override // com.google.protobuf.z2
            public Object readString(CodedInputStream codedInputStream) throws IOException {
                return codedInputStream.readStringRequireUtf8();
            }
        };
        STRICT = z2Var2;
        final String str3 = "LAZY";
        final int i10 = 2;
        z2 z2Var3 = new z2(str3, i10) { // from class: com.google.protobuf.y2
            {
                r2 r2Var = null;
            }

            @Override // com.google.protobuf.z2
            public Object readString(CodedInputStream codedInputStream) throws IOException {
                return codedInputStream.readBytes();
            }
        };
        LAZY = z2Var3;
        $VALUES = new z2[]{z2Var, z2Var2, z2Var3};
    }

    private z2(String str, int i7) {
    }

    public static z2 valueOf(String str) {
        return (z2) java.lang.Enum.valueOf(z2.class, str);
    }

    public static z2[] values() {
        return (z2[]) $VALUES.clone();
    }

    public abstract Object readString(CodedInputStream codedInputStream) throws IOException;

    public /* synthetic */ z2(String str, int i7, r2 r2Var) {
        this(str, i7);
    }
}
