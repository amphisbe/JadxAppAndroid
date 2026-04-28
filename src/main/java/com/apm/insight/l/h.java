package com.apm.insight.l;

import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Writer f13160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<a> f13161b = new ArrayList();

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f13162a = new a("EMPTY_ARRAY", 0);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f13163b = new a("NONEMPTY_ARRAY", 1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f13164c = new a("EMPTY_OBJECT", 2);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f13165d = new a("DANGLING_KEY", 3);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f13166e = new a("NONEMPTY_OBJECT", 4);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f13167f = new a("NULL", 5);

        private a(String str, int i7) {
        }
    }

    private h(Writer writer) {
        this.f13160a = writer;
    }

    private h a() throws JSONException, IOException {
        return a(a.f13162a, "[");
    }

    private h b() throws JSONException, IOException {
        a aVar = a.f13162a;
        return a("]");
    }

    private h c() throws JSONException, IOException {
        return a(a.f13164c, "{");
    }

    private h d() throws JSONException, IOException {
        a aVar = a.f13162a;
        return a("}");
    }

    private a e() throws JSONException {
        return (a) Z1.a.d(1, this.f13161b);
    }

    private void f() throws JSONException, IOException {
        if (this.f13161b.isEmpty()) {
            return;
        }
        a aVarE = e();
        if (aVarE == a.f13162a) {
            a(a.f13163b);
            return;
        }
        if (aVarE == a.f13163b) {
            this.f13160a.write(44);
        } else if (aVarE == a.f13165d) {
            this.f13160a.write(":");
            a(a.f13166e);
        } else if (aVarE != a.f13167f) {
            throw new JSONException("Nesting problem");
        }
    }

    public final String toString() {
        return "";
    }

    private h a(a aVar, String str) throws JSONException, IOException {
        f();
        this.f13161b.add(aVar);
        this.f13160a.write(str);
        return this;
    }

    private void b(String str) throws IOException {
        this.f13160a.write("\"");
        int length = str.length();
        for (int i7 = 0; i7 < length; i7++) {
            char cCharAt = str.charAt(i7);
            if (cCharAt == '\f') {
                this.f13160a.write("\\f");
            } else if (cCharAt != '\r') {
                if (cCharAt != '\"' && cCharAt != '/' && cCharAt != '\\') {
                    switch (cCharAt) {
                        case '\b':
                            this.f13160a.write("\\b");
                            continue;
                        case '\t':
                            this.f13160a.write("\\t");
                            continue;
                        case '\n':
                            this.f13160a.write("\\n");
                            continue;
                        default:
                            if (cCharAt <= 31) {
                                this.f13160a.write(String.format("\\u%04x", Integer.valueOf(cCharAt)));
                            }
                            break;
                    }
                } else {
                    this.f13160a.write(92);
                }
                this.f13160a.write(cCharAt);
            } else {
                this.f13160a.write("\\r");
            }
        }
        this.f13160a.write("\"");
    }

    private h c(String str) throws JSONException, IOException {
        a aVarE = e();
        if (aVarE == a.f13166e) {
            this.f13160a.write(44);
        } else if (aVarE != a.f13164c) {
            throw new JSONException("Nesting problem");
        }
        a(a.f13165d);
        b(str);
        return this;
    }

    private h a(String str) throws JSONException, IOException {
        e();
        this.f13161b.remove(r0.size() - 1);
        this.f13160a.write(str);
        return this;
    }

    private void a(a aVar) {
        this.f13161b.set(r0.size() - 1, aVar);
    }

    private h a(Object obj) throws JSONException, IOException {
        if (obj instanceof JSONArray) {
            a((JSONArray) obj);
            return this;
        }
        if (obj instanceof JSONObject) {
            a((JSONObject) obj);
            return this;
        }
        f();
        if (obj != null && obj != JSONObject.NULL) {
            if (obj instanceof Boolean) {
                this.f13160a.write(String.valueOf(obj));
            } else if (obj instanceof Number) {
                this.f13160a.write(JSONObject.numberToString((Number) obj));
            } else {
                b(obj.toString());
            }
        } else {
            this.f13160a.write("null");
        }
        return this;
    }

    public static void a(JSONObject jSONObject, Writer writer) throws Throwable {
        new h(writer).a(jSONObject);
        writer.flush();
    }

    public static void a(JSONArray jSONArray, Writer writer) throws Throwable {
        new h(writer).a(jSONArray);
        writer.flush();
    }

    private void a(JSONObject jSONObject) throws JSONException, IOException {
        c();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            c(next).a(jSONObject.get(next));
        }
        d();
    }

    private void a(JSONArray jSONArray) throws JSONException, IOException {
        a();
        for (int i7 = 0; i7 < jSONArray.length(); i7++) {
            a(jSONArray.get(i7));
        }
        b();
    }
}
