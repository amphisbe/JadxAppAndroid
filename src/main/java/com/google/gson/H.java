package com.google.gson;

import com.google.gson.internal.bind.C3037f;
import com.google.gson.internal.bind.C3039h;
import g7.C3517a;
import g7.C3519c;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class H {
    public final Object fromJson(Reader reader) throws IOException {
        return read(new C3517a(reader));
    }

    public final Object fromJsonTree(s sVar) {
        try {
            C3037f c3037f = new C3037f(C3037f.f20583t);
            c3037f.f20585p = new Object[32];
            c3037f.f20586q = 0;
            c3037f.f20587r = new String[32];
            c3037f.f20588s = new int[32];
            c3037f.p0(sVar);
            return read(c3037f);
        } catch (IOException e2) {
            throw new t(e2);
        }
    }

    public final H nullSafe() {
        return new m(this, 2);
    }

    public abstract Object read(C3517a c3517a);

    public final void toJson(Writer writer, Object obj) throws IOException {
        write(new C3519c(writer), obj);
    }

    public final s toJsonTree(Object obj) {
        try {
            C3039h c3039h = new C3039h();
            write(c3039h, obj);
            ArrayList arrayList = c3039h.f20591o;
            if (arrayList.isEmpty()) {
                return c3039h.f20593q;
            }
            throw new IllegalStateException("Expected one JSON element but was " + arrayList);
        } catch (IOException e2) {
            throw new t(e2);
        }
    }

    public abstract void write(C3519c c3519c, Object obj);

    public final Object fromJson(String str) throws IOException {
        return fromJson(new StringReader(str));
    }

    public final String toJson(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            toJson(stringWriter, obj);
            return stringWriter.toString();
        } catch (IOException e2) {
            throw new t(e2);
        }
    }
}
