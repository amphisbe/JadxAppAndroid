package com.google.gson.internal.bind;

import b7.InterfaceC0981b;
import g7.C3517a;
import g7.EnumC3518b;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.security.AccessController;
import java.util.HashMap;

/* JADX INFO: renamed from: com.google.gson.internal.bind.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3049s extends com.google.gson.H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f20628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f20629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f20630d;

    public C3049s(com.google.gson.o oVar, com.google.gson.H h9, Type type) {
        this.f20627a = 0;
        this.f20628b = oVar;
        this.f20629c = h9;
        this.f20630d = type;
    }

    @Override // com.google.gson.H
    public final Object read(C3517a c3517a) {
        switch (this.f20627a) {
            case 0:
                return ((com.google.gson.H) this.f20629c).read(c3517a);
            default:
                if (c3517a.Z() == EnumC3518b.f32370i) {
                    c3517a.U();
                    return null;
                }
                String strX = c3517a.X();
                Enum r02 = (Enum) ((HashMap) this.f20628b).get(strX);
                return r02 == null ? (Enum) ((HashMap) this.f20629c).get(strX) : r02;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x005b  */
    @Override // com.google.gson.H
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void write(g7.C3519c r5, java.lang.Object r6) {
        /*
            r4 = this;
            int r0 = r4.f20627a
            switch(r0) {
                case 0: goto L19;
                default: goto L5;
            }
        L5:
            java.lang.Enum r6 = (java.lang.Enum) r6
            if (r6 != 0) goto Lb
            r6 = 0
            goto L15
        Lb:
            java.lang.Object r0 = r4.f20630d
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.lang.Object r6 = r0.get(r6)
            java.lang.String r6 = (java.lang.String) r6
        L15:
            r5.Q(r6)
            return
        L19:
            java.lang.Object r0 = r4.f20630d
            java.lang.reflect.Type r0 = (java.lang.reflect.Type) r0
            if (r6 == 0) goto L2c
            boolean r1 = r0 instanceof java.lang.Class
            if (r1 != 0) goto L27
            boolean r1 = r0 instanceof java.lang.reflect.TypeVariable
            if (r1 == 0) goto L2c
        L27:
            java.lang.Class r1 = r6.getClass()
            goto L2d
        L2c:
            r1 = r0
        L2d:
            java.lang.Object r2 = r4.f20629c
            com.google.gson.H r2 = (com.google.gson.H) r2
            if (r1 == r0) goto L5c
            f7.a r0 = new f7.a
            r0.<init>(r1)
            java.lang.Object r1 = r4.f20628b
            com.google.gson.o r1 = (com.google.gson.o) r1
            com.google.gson.H r0 = r1.d(r0)
            boolean r1 = r0 instanceof com.google.gson.internal.bind.AbstractC3044m
            if (r1 != 0) goto L45
            goto L5b
        L45:
            r1 = r2
        L46:
            boolean r3 = r1 instanceof com.google.gson.internal.bind.AbstractC3048q
            if (r3 == 0) goto L56
            r3 = r1
            com.google.gson.internal.bind.q r3 = (com.google.gson.internal.bind.AbstractC3048q) r3
            com.google.gson.H r3 = r3.a()
            if (r3 != r1) goto L54
            goto L56
        L54:
            r1 = r3
            goto L46
        L56:
            boolean r1 = r1 instanceof com.google.gson.internal.bind.AbstractC3044m
            if (r1 != 0) goto L5b
            goto L5c
        L5b:
            r2 = r0
        L5c:
            r2.write(r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.bind.C3049s.write(g7.c, java.lang.Object):void");
    }

    public C3049s(Class cls) {
        this.f20627a = 1;
        this.f20628b = new HashMap();
        this.f20629c = new HashMap();
        this.f20630d = new HashMap();
        try {
            for (Field field : (Field[]) AccessController.doPrivileged(new X(cls))) {
                Enum r42 = (Enum) field.get(null);
                String strName = r42.name();
                String string = r42.toString();
                InterfaceC0981b interfaceC0981b = (InterfaceC0981b) field.getAnnotation(InterfaceC0981b.class);
                if (interfaceC0981b != null) {
                    strName = interfaceC0981b.value();
                    for (String str : interfaceC0981b.alternate()) {
                        ((HashMap) this.f20628b).put(str, r42);
                    }
                }
                ((HashMap) this.f20628b).put(strName, r42);
                ((HashMap) this.f20629c).put(string, r42);
                ((HashMap) this.f20630d).put(r42, strName);
            }
        } catch (IllegalAccessException e2) {
            throw new AssertionError(e2);
        }
    }
}
