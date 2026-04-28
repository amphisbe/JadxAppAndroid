package com.google.gson.internal.bind;

import a.AbstractC0687a;
import g7.C3517a;
import g7.C3519c;
import g7.C3520d;
import g7.EnumC3518b;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.gson.internal.bind.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3044m extends com.google.gson.H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3046o f20612a;

    public AbstractC3044m(C3046o c3046o) {
        this.f20612a = c3046o;
    }

    public abstract Object a();

    public abstract Object b(Object obj);

    public abstract void c(Object obj, C3517a c3517a, C3043l c3043l);

    @Override // com.google.gson.H
    public final Object read(C3517a c3517a) throws C3520d {
        if (c3517a.Z() == EnumC3518b.f32370i) {
            c3517a.U();
            return null;
        }
        Object objA = a();
        Map map = this.f20612a.f20615a;
        try {
            c3517a.h();
            while (c3517a.u()) {
                C3043l c3043l = (C3043l) map.get(c3517a.Q());
                if (c3043l == null) {
                    c3517a.g0();
                } else {
                    c(objA, c3517a, c3043l);
                }
            }
            c3517a.n();
            return b(objA);
        } catch (IllegalAccessException e2) {
            AbstractC0687a abstractC0687a = e7.c.f31467a;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.11.0). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e2);
        } catch (IllegalStateException e10) {
            throw new com.google.gson.y(e10);
        }
    }

    @Override // com.google.gson.H
    public final void write(C3519c c3519c, Object obj) throws IOException {
        if (obj == null) {
            c3519c.q();
            return;
        }
        c3519c.k();
        try {
            Iterator it = this.f20612a.f20616b.iterator();
            while (it.hasNext()) {
                ((C3043l) it.next()).a(c3519c, obj);
            }
            c3519c.n();
        } catch (IllegalAccessException e2) {
            AbstractC0687a abstractC0687a = e7.c.f31467a;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.11.0). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e2);
        }
    }
}
