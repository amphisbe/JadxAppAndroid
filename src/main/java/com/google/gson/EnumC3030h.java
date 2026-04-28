package com.google.gson;

import java.lang.reflect.Field;
import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.google.gson.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class EnumC3030h implements InterfaceC3031i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3023a f20514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ EnumC3030h[] f20515b;

    static {
        C3023a c3023a = new C3023a();
        f20514a = c3023a;
        f20515b = new EnumC3030h[]{c3023a, new EnumC3030h() { // from class: com.google.gson.b
            @Override // com.google.gson.InterfaceC3031i
            public final String a(Field field) {
                return EnumC3030h.c(field.getName());
            }
        }, new EnumC3030h() { // from class: com.google.gson.c
            @Override // com.google.gson.InterfaceC3031i
            public final String a(Field field) {
                return EnumC3030h.c(EnumC3030h.b(field.getName(), ' '));
            }
        }, new EnumC3030h() { // from class: com.google.gson.d
            @Override // com.google.gson.InterfaceC3031i
            public final String a(Field field) {
                return EnumC3030h.b(field.getName(), '_').toUpperCase(Locale.ENGLISH);
            }
        }, new EnumC3030h() { // from class: com.google.gson.e
            @Override // com.google.gson.InterfaceC3031i
            public final String a(Field field) {
                return EnumC3030h.b(field.getName(), '_').toLowerCase(Locale.ENGLISH);
            }
        }, new EnumC3030h() { // from class: com.google.gson.f
            @Override // com.google.gson.InterfaceC3031i
            public final String a(Field field) {
                return EnumC3030h.b(field.getName(), '-').toLowerCase(Locale.ENGLISH);
            }
        }, new EnumC3030h() { // from class: com.google.gson.g
            @Override // com.google.gson.InterfaceC3031i
            public final String a(Field field) {
                return EnumC3030h.b(field.getName(), '.').toLowerCase(Locale.ENGLISH);
            }
        }};
    }

    public static String b(String str, char c5) {
        StringBuilder sb2 = new StringBuilder();
        int length = str.length();
        for (int i7 = 0; i7 < length; i7++) {
            char cCharAt = str.charAt(i7);
            if (Character.isUpperCase(cCharAt) && sb2.length() != 0) {
                sb2.append(c5);
            }
            sb2.append(cCharAt);
        }
        return sb2.toString();
    }

    public static String c(String str) {
        int length = str.length();
        for (int i7 = 0; i7 < length; i7++) {
            char cCharAt = str.charAt(i7);
            if (Character.isLetter(cCharAt)) {
                if (Character.isUpperCase(cCharAt)) {
                    return str;
                }
                char upperCase = Character.toUpperCase(cCharAt);
                if (i7 == 0) {
                    return upperCase + str.substring(1);
                }
                return str.substring(0, i7) + upperCase + str.substring(i7 + 1);
            }
        }
        return str;
    }

    public static EnumC3030h valueOf(String str) {
        return (EnumC3030h) Enum.valueOf(EnumC3030h.class, str);
    }

    public static EnumC3030h[] values() {
        return (EnumC3030h[]) f20515b.clone();
    }
}
