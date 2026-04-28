package com.hjq.gson.factory.element;

import Fb.c;
import c7.m;
import com.google.gson.H;
import com.google.gson.o;
import com.hjq.gson.factory.GsonFactory;
import com.hjq.gson.factory.ParseExceptionCallback;
import f7.C3471a;
import g7.C3517a;
import g7.C3519c;
import g7.EnumC3518b;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class CollectionTypeAdapter<E> extends H {
    private final H mElementTypeAdapter;
    private String mFieldName;
    private final m mObjectConstructor;
    private C3471a<?> mTypeToken;

    public CollectionTypeAdapter(o oVar, Type type, H h9, m mVar) {
        this.mElementTypeAdapter = new TypeAdapterRuntimeTypeWrapper(oVar, h9, type);
        this.mObjectConstructor = mVar;
    }

    public void setReflectiveType(C3471a<?> c3471a, String str) {
        this.mTypeToken = c3471a;
        this.mFieldName = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.gson.H
    public Collection<E> read(C3517a c3517a) throws IOException {
        EnumC3518b enumC3518bZ;
        EnumC3518b enumC3518bZ2 = c3517a.Z();
        c cVar = (Collection<E>) ((Collection) this.mObjectConstructor.construct());
        if (enumC3518bZ2 == EnumC3518b.f32370i) {
            c3517a.U();
            return cVar;
        }
        if (enumC3518bZ2 != EnumC3518b.f32362a) {
            c3517a.g0();
            ParseExceptionCallback parseExceptionCallback = GsonFactory.getParseExceptionCallback();
            if (parseExceptionCallback != null) {
                parseExceptionCallback.onParseObjectException(this.mTypeToken, this.mFieldName, enumC3518bZ2);
            }
            return cVar;
        }
        c3517a.d();
        while (c3517a.u()) {
            try {
                enumC3518bZ = c3517a.Z();
                try {
                    cVar.add(this.mElementTypeAdapter.read(c3517a));
                } catch (IllegalArgumentException e2) {
                    e = e2;
                    e.printStackTrace();
                    ParseExceptionCallback parseExceptionCallback2 = GsonFactory.getParseExceptionCallback();
                    if (parseExceptionCallback2 != null) {
                        parseExceptionCallback2.onParseListItemException(this.mTypeToken, this.mFieldName, enumC3518bZ);
                    }
                }
            } catch (IllegalArgumentException e10) {
                e = e10;
                enumC3518bZ = null;
            }
        }
        c3517a.m();
        return cVar;
    }

    @Override // com.google.gson.H
    public void write(C3519c c3519c, Collection<E> collection) throws IOException {
        if (collection == null) {
            c3519c.q();
            return;
        }
        c3519c.h();
        Iterator<E> it = collection.iterator();
        while (it.hasNext()) {
            this.mElementTypeAdapter.write(c3519c, it.next());
        }
        c3519c.m();
    }
}
