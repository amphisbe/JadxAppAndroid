package com.bytedance.bdtracker;

import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class w4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static i4<String> f18047a = new a();

    public static class a extends i4<String> {
        @Override // com.bytedance.bdtracker.i4
        public String a(Object[] objArr) {
            return UUID.randomUUID().toString();
        }
    }

    public static String a() {
        return f18047a.b(new Object[0]);
    }
}
