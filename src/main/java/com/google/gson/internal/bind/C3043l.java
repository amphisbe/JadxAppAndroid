package com.google.gson.internal.bind;

import g7.C3519c;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import w1.AbstractC4549a;

/* JADX INFO: renamed from: com.google.gson.internal.bind.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3043l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Field f20604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f20605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f20606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Method f20607e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.google.gson.H f20608f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.google.gson.H f20609g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f20610h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f20611i;

    public C3043l(String str, Field field, boolean z3, Method method, com.google.gson.H h9, com.google.gson.H h10, boolean z7, boolean z10) {
        this.f20606d = z3;
        this.f20607e = method;
        this.f20608f = h9;
        this.f20609g = h10;
        this.f20610h = z7;
        this.f20611i = z10;
        this.f20603a = str;
        this.f20604b = field;
        this.f20605c = field.getName();
    }

    public final void a(C3519c c3519c, Object obj) throws IllegalAccessException {
        Object objInvoke;
        Field field = this.f20604b;
        boolean z3 = this.f20606d;
        Method method = this.f20607e;
        if (z3) {
            if (method == null) {
                ReflectiveTypeAdapterFactory.a(obj, field);
            } else {
                ReflectiveTypeAdapterFactory.a(obj, method);
            }
        }
        if (method != null) {
            try {
                objInvoke = method.invoke(obj, null);
            } catch (InvocationTargetException e2) {
                throw new com.google.gson.t(AbstractC4549a.g("Accessor ", e7.c.d(method, false), " threw exception"), e2.getCause());
            }
        } else {
            objInvoke = field.get(obj);
        }
        if (objInvoke == obj) {
            return;
        }
        c3519c.o(this.f20603a);
        this.f20608f.write(c3519c, objInvoke);
    }
}
