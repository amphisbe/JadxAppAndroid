package com.google.gson;

import java.lang.reflect.Field;

/* JADX INFO: renamed from: com.google.gson.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public enum C3023a extends EnumC3030h {
    public C3023a() {
        super("IDENTITY", 0);
    }

    @Override // com.google.gson.InterfaceC3031i
    public final String a(Field field) {
        return field.getName();
    }
}
