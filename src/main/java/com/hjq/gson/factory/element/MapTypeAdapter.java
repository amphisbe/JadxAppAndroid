package com.hjq.gson.factory.element;

import Fb.w;
import Rb.c;
import c7.m;
import com.google.gson.H;
import com.google.gson.internal.bind.M;
import com.google.gson.internal.bind.Y;
import com.google.gson.o;
import com.google.gson.r;
import com.google.gson.s;
import com.google.gson.u;
import com.google.gson.v;
import com.google.gson.x;
import com.hjq.gson.factory.GsonFactory;
import com.hjq.gson.factory.ParseExceptionCallback;
import f7.C3471a;
import g7.C3517a;
import g7.C3519c;
import g7.EnumC3518b;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class MapTypeAdapter<K, V> extends H {
    private final boolean mComplexMapKeySerialization;
    private final m mConstructor;
    private String mFieldName;
    private final H mKeyTypeAdapter;
    private C3471a<?> mTypeToken;
    private final H mValueTypeAdapter;

    public MapTypeAdapter(o oVar, Type type, H h9, Type type2, H h10, m mVar, boolean z3) {
        this.mKeyTypeAdapter = new TypeAdapterRuntimeTypeWrapper(oVar, h9, type);
        this.mValueTypeAdapter = new TypeAdapterRuntimeTypeWrapper(oVar, h10, type2);
        this.mConstructor = mVar;
        this.mComplexMapKeySerialization = z3;
    }

    private String keyToString(s sVar) {
        sVar.getClass();
        if (!(sVar instanceof x)) {
            if (sVar instanceof u) {
                return "null";
            }
            throw new AssertionError();
        }
        x xVarH = sVar.h();
        Serializable serializable = xVarH.f20691a;
        if (serializable instanceof Number) {
            return String.valueOf(xVarH.m());
        }
        if (serializable instanceof Boolean) {
            return Boolean.toString(xVarH.l());
        }
        if (serializable instanceof String) {
            return xVarH.j();
        }
        throw new AssertionError();
    }

    public void setReflectiveType(C3471a<?> c3471a, String str) {
        this.mTypeToken = c3471a;
        this.mFieldName = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.gson.H
    public Map<K, V> read(C3517a c3517a) throws IOException {
        EnumC3518b enumC3518b;
        EnumC3518b enumC3518bZ = c3517a.Z();
        w wVar = (Map<K, V>) ((Map) this.mConstructor.construct());
        if (enumC3518bZ == EnumC3518b.f32370i) {
            c3517a.U();
            return wVar;
        }
        EnumC3518b enumC3518b2 = EnumC3518b.f32362a;
        if (enumC3518bZ == enumC3518b2) {
            c3517a.d();
            while (c3517a.u()) {
                if (c3517a.Z() == enumC3518b2) {
                    c3517a.d();
                    wVar.put(this.mKeyTypeAdapter.read(c3517a), this.mValueTypeAdapter.read(c3517a));
                    c3517a.m();
                } else {
                    c3517a.g0();
                    ParseExceptionCallback parseExceptionCallback = GsonFactory.getParseExceptionCallback();
                    if (parseExceptionCallback != null) {
                        parseExceptionCallback.onParseObjectException(this.mTypeToken, this.mFieldName, enumC3518bZ);
                    }
                }
            }
            c3517a.m();
        } else if (enumC3518bZ == EnumC3518b.f32364c) {
            c3517a.h();
            while (c3517a.u()) {
                c.f7083b.getClass();
                c.P(c3517a);
                Object objZ = null;
                try {
                    Object obj = this.mKeyTypeAdapter.read(c3517a);
                    try {
                        objZ = c3517a.Z();
                        wVar.put(obj, this.mValueTypeAdapter.read(c3517a));
                    } catch (IllegalArgumentException e2) {
                        e = e2;
                        enumC3518b = objZ;
                        objZ = obj;
                        e.printStackTrace();
                        ParseExceptionCallback parseExceptionCallback2 = GsonFactory.getParseExceptionCallback();
                        if (parseExceptionCallback2 != null) {
                            parseExceptionCallback2.onParseMapItemException(this.mTypeToken, this.mFieldName, String.valueOf(objZ), enumC3518b);
                        }
                    }
                } catch (IllegalArgumentException e10) {
                    e = e10;
                    enumC3518b = 0;
                }
            }
            c3517a.n();
        } else {
            c3517a.g0();
            ParseExceptionCallback parseExceptionCallback3 = GsonFactory.getParseExceptionCallback();
            if (parseExceptionCallback3 != null) {
                parseExceptionCallback3.onParseObjectException(this.mTypeToken, this.mFieldName, enumC3518bZ);
            }
        }
        return wVar;
    }

    @Override // com.google.gson.H
    public void write(C3519c c3519c, Map<K, V> map) throws IOException {
        if (map == null) {
            c3519c.q();
            return;
        }
        if (!this.mComplexMapKeySerialization) {
            c3519c.k();
            for (Map.Entry<K, V> entry : map.entrySet()) {
                c3519c.o(String.valueOf(entry.getKey()));
                this.mValueTypeAdapter.write(c3519c, entry.getValue());
            }
            c3519c.n();
            return;
        }
        ArrayList arrayList = new ArrayList(map.size());
        ArrayList arrayList2 = new ArrayList(map.size());
        int i7 = 0;
        boolean z3 = false;
        for (Map.Entry<K, V> entry2 : map.entrySet()) {
            s jsonTree = this.mKeyTypeAdapter.toJsonTree(entry2.getKey());
            arrayList.add(jsonTree);
            arrayList2.add(entry2.getValue());
            jsonTree.getClass();
            z3 |= (jsonTree instanceof r) || (jsonTree instanceof v);
        }
        if (!z3) {
            c3519c.k();
            int size = arrayList.size();
            while (i7 < size) {
                c3519c.o(keyToString((s) arrayList.get(i7)));
                this.mValueTypeAdapter.write(c3519c, arrayList2.get(i7));
                i7++;
            }
            c3519c.n();
            return;
        }
        c3519c.h();
        int size2 = arrayList.size();
        while (i7 < size2) {
            c3519c.h();
            s sVar = (s) arrayList.get(i7);
            Y.f20574z.getClass();
            M.b(sVar, c3519c);
            this.mValueTypeAdapter.write(c3519c, arrayList2.get(i7));
            c3519c.m();
            i7++;
        }
        c3519c.m();
    }
}
