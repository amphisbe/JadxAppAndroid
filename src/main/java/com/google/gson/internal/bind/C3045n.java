package com.google.gson.internal.bind;

import g7.C3517a;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: com.google.gson.internal.bind.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3045n extends AbstractC3044m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c7.m f20613b;

    public C3045n(c7.m mVar, C3046o c3046o) {
        super(c3046o);
        this.f20613b = mVar;
    }

    @Override // com.google.gson.internal.bind.AbstractC3044m
    public final Object a() {
        return this.f20613b.construct();
    }

    @Override // com.google.gson.internal.bind.AbstractC3044m
    public final Object b(Object obj) {
        return obj;
    }

    @Override // com.google.gson.internal.bind.AbstractC3044m
    public final void c(Object obj, C3517a c3517a, C3043l c3043l) throws IllegalAccessException {
        Object obj2 = c3043l.f20609g.read(c3517a);
        if (obj2 == null && c3043l.f20610h) {
            return;
        }
        Field field = c3043l.f20604b;
        if (c3043l.f20606d) {
            ReflectiveTypeAdapterFactory.a(obj, field);
        } else if (c3043l.f20611i) {
            throw new com.google.gson.t(Z1.a.l("Cannot set value of 'static final' ", e7.c.d(field, false)));
        }
        field.set(obj, obj2);
    }
}
