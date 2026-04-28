package com.google.gson.internal;

import a.AbstractC0687a;
import c7.f;
import com.google.gson.H;
import com.google.gson.I;
import com.google.gson.o;
import com.mbridge.msdk.video.bt.component.e;
import e7.c;
import f7.C3471a;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class Excluder implements I, Cloneable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Excluder f20516c = new Excluder();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f20517a = Collections.emptyList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f20518b = Collections.emptyList();

    public final boolean a(Class cls, boolean z3) {
        if (!z3 && !Enum.class.isAssignableFrom(cls)) {
            AbstractC0687a abstractC0687a = c.f31467a;
            if (!Modifier.isStatic(cls.getModifiers()) && (cls.isAnonymousClass() || cls.isLocalClass())) {
                return true;
            }
        }
        Iterator it = (z3 ? this.f20517a : this.f20518b).iterator();
        if (it.hasNext()) {
            throw e.e(it);
        }
        return false;
    }

    public final boolean b(Field field, boolean z3) {
        if ((field.getModifiers() & 136) != 0 || field.isSynthetic() || a(field.getType(), z3)) {
            return true;
        }
        List list = z3 ? this.f20517a : this.f20518b;
        if (list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        if (it.hasNext()) {
            throw e.e(it);
        }
        return false;
    }

    public final Object clone() {
        try {
            return (Excluder) super.clone();
        } catch (CloneNotSupportedException e2) {
            throw new AssertionError(e2);
        }
    }

    @Override // com.google.gson.I
    public final H create(o oVar, C3471a c3471a) {
        Class cls = c3471a.f31913a;
        boolean zA = a(cls, true);
        boolean zA2 = a(cls, false);
        if (zA || zA2) {
            return new f(this, zA2, zA, oVar, c3471a);
        }
        return null;
    }
}
