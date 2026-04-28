package com.google.gson.internal.bind;

import g7.C3517a;
import g7.C3519c;
import g7.EnumC3518b;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class O extends com.google.gson.H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20526a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f20527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f20528c;

    public O(com.google.gson.o oVar, Type type, com.google.gson.H h9, c7.m mVar) {
        this.f20527b = new C3049s(oVar, h9, type);
        this.f20528c = mVar;
    }

    @Override // com.google.gson.H
    public final Object read(C3517a c3517a) {
        switch (this.f20526a) {
            case 0:
                Object obj = ((TypeAdapters$34) this.f20528c).f20547b.read(c3517a);
                if (obj != null) {
                    Class cls = (Class) this.f20527b;
                    if (!cls.isInstance(obj)) {
                        throw new com.google.gson.y("Expected a " + cls.getName() + " but was " + obj.getClass().getName() + "; at path " + c3517a.s());
                    }
                }
                return obj;
            default:
                if (c3517a.Z() == EnumC3518b.f32370i) {
                    c3517a.U();
                    return null;
                }
                Collection collection = (Collection) ((c7.m) this.f20528c).construct();
                c3517a.d();
                while (c3517a.u()) {
                    collection.add(((com.google.gson.H) ((C3049s) this.f20527b).f20629c).read(c3517a));
                }
                c3517a.m();
                return collection;
        }
    }

    @Override // com.google.gson.H
    public final void write(C3519c c3519c, Object obj) throws IOException {
        switch (this.f20526a) {
            case 0:
                ((TypeAdapters$34) this.f20528c).f20547b.write(c3519c, obj);
                break;
            default:
                Collection collection = (Collection) obj;
                if (collection != null) {
                    c3519c.h();
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        ((C3049s) this.f20527b).write(c3519c, it.next());
                    }
                    c3519c.m();
                } else {
                    c3519c.q();
                }
                break;
        }
    }

    public O(TypeAdapters$34 typeAdapters$34, Class cls) {
        this.f20528c = typeAdapters$34;
        this.f20527b = cls;
    }
}
