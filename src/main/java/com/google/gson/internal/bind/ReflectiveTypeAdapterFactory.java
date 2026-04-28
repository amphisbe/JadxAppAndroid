package com.google.gson.internal.bind;

import F0.C0455b;
import a.AbstractC0687a;
import c7.AbstractC1079d;
import com.google.gson.EnumC3030h;
import com.google.gson.internal.Excluder;
import f7.C3471a;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.util.List;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class ReflectiveTypeAdapterFactory implements com.google.gson.I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0455b f20530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final EnumC3030h f20531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Excluder f20532c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final JsonAdapterAnnotationTypeAdapterFactory f20533d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f20534e;

    public ReflectiveTypeAdapterFactory(C0455b c0455b, EnumC3030h enumC3030h, Excluder excluder, JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory, List list) {
        this.f20530a = c0455b;
        this.f20531b = enumC3030h;
        this.f20532c = excluder;
        this.f20533d = jsonAdapterAnnotationTypeAdapterFactory;
        this.f20534e = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Object obj, AccessibleObject accessibleObject) {
        if (Modifier.isStatic(((Member) accessibleObject).getModifiers())) {
            obj = null;
        }
        if (!c7.p.f12213a.a(obj, accessibleObject)) {
            throw new com.google.gson.t(AbstractC3879d.m(e7.c.d(accessibleObject, true), " is not accessible and ReflectionAccessFilter does not permit making it accessible. Register a TypeAdapter for the declaring type, adjust the access filter or increase the visibility of the element and its declaring type."));
        }
    }

    public static void b(Class cls, String str, Field field, Field field2) {
        throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + str + "'; conflict is caused by fields " + e7.c.c(field) + " and " + e7.c.c(field2) + "\nSee " + "https://github.com/google/gson/blob/main/Troubleshooting.md#".concat("duplicate-fields"));
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01b0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.gson.internal.bind.C3046o c(com.google.gson.o r32, f7.C3471a r33, java.lang.Class r34, boolean r35) {
        /*
            Method dump skipped, instruction units count: 477
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.c(com.google.gson.o, f7.a, java.lang.Class, boolean):com.google.gson.internal.bind.o");
    }

    @Override // com.google.gson.I
    public final com.google.gson.H create(com.google.gson.o oVar, C3471a c3471a) {
        Class cls = c3471a.f31913a;
        if (!Object.class.isAssignableFrom(cls)) {
            return null;
        }
        AbstractC0687a abstractC0687a = e7.c.f31467a;
        if (!Modifier.isStatic(cls.getModifiers()) && (cls.isAnonymousClass() || cls.isLocalClass())) {
            return new com.google.gson.k(2);
        }
        AbstractC1079d.f(this.f20534e);
        return e7.c.f31467a.r(cls) ? new C3047p(cls, c(oVar, c3471a, cls, true)) : new C3045n(this.f20530a.f(c3471a), c(oVar, c3471a, cls, false));
    }
}
