package com.hjq.gson.factory.element;

import c7.m;
import com.google.gson.H;
import com.google.gson.y;
import com.hjq.gson.factory.GsonFactory;
import com.hjq.gson.factory.ParseExceptionCallback;
import com.hjq.gson.factory.other.ReflectiveFieldBound;
import f7.C3471a;
import g7.C3517a;
import g7.C3519c;
import g7.EnumC3518b;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ReflectiveTypeAdapter<T> extends H {
    private final Map<String, ReflectiveFieldBound> mBoundFields;
    private final m mConstructor;
    private String mFieldName;
    private C3471a<?> mTypeToken;

    public ReflectiveTypeAdapter(m mVar, Map<String, ReflectiveFieldBound> map) {
        this.mConstructor = mVar;
        this.mBoundFields = map;
    }

    @Override // com.google.gson.H
    public T read(C3517a c3517a) throws IOException {
        EnumC3518b enumC3518bZ = c3517a.Z();
        if (enumC3518bZ == EnumC3518b.f32370i) {
            c3517a.U();
            return null;
        }
        if (enumC3518bZ != EnumC3518b.f32364c) {
            c3517a.g0();
            ParseExceptionCallback parseExceptionCallback = GsonFactory.getParseExceptionCallback();
            if (parseExceptionCallback != null) {
                parseExceptionCallback.onParseObjectException(this.mTypeToken, this.mFieldName, enumC3518bZ);
            }
            return null;
        }
        T t10 = (T) this.mConstructor.construct();
        c3517a.h();
        while (c3517a.u()) {
            ReflectiveFieldBound reflectiveFieldBound = this.mBoundFields.get(c3517a.Q());
            if (reflectiveFieldBound == null || !reflectiveFieldBound.isDeserialized()) {
                c3517a.g0();
            } else {
                EnumC3518b enumC3518bZ2 = c3517a.Z();
                try {
                    reflectiveFieldBound.read(c3517a, t10);
                } catch (IllegalAccessException e2) {
                    throw new AssertionError(e2);
                } catch (IllegalArgumentException e10) {
                    e10.printStackTrace();
                    ParseExceptionCallback parseExceptionCallback2 = GsonFactory.getParseExceptionCallback();
                    if (parseExceptionCallback2 != null) {
                        parseExceptionCallback2.onParseObjectException(new C3471a<>(t10.getClass()), reflectiveFieldBound.getFieldName(), enumC3518bZ2);
                    }
                } catch (IllegalStateException e11) {
                    throw new y(e11);
                }
            }
        }
        c3517a.n();
        return t10;
    }

    public void setReflectiveType(C3471a<?> c3471a, String str) {
        this.mTypeToken = c3471a;
        this.mFieldName = str;
    }

    @Override // com.google.gson.H
    public void write(C3519c c3519c, T t10) throws IOException {
        if (t10 == null) {
            c3519c.q();
            return;
        }
        c3519c.k();
        for (ReflectiveFieldBound reflectiveFieldBound : this.mBoundFields.values()) {
            try {
                if (reflectiveFieldBound.writeField(t10)) {
                    c3519c.o(reflectiveFieldBound.getFieldName());
                    reflectiveFieldBound.write(c3519c, t10);
                }
            } catch (IllegalAccessException e2) {
                throw new AssertionError(e2);
            }
        }
        c3519c.n();
    }
}
