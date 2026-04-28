package K6;

import I6.g;
import android.util.Base64;
import android.util.JsonWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements I6.e, g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f4725a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JsonWriter f4726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f4727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f4728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f4729e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f4730f;

    public e(Writer writer, HashMap map, HashMap map2, a aVar, boolean z3) {
        this.f4726b = new JsonWriter(writer);
        this.f4727c = map;
        this.f4728d = map2;
        this.f4729e = aVar;
        this.f4730f = z3;
    }

    @Override // I6.e
    public final I6.e a(I6.c cVar, Object obj) throws IOException {
        i(obj, cVar.f4073a);
        return this;
    }

    @Override // I6.e
    public final I6.e b(I6.c cVar, double d9) throws IOException {
        String str = cVar.f4073a;
        j();
        JsonWriter jsonWriter = this.f4726b;
        jsonWriter.name(str);
        j();
        jsonWriter.value(d9);
        return this;
    }

    @Override // I6.e
    public final I6.e c(I6.c cVar, int i7) throws IOException {
        String str = cVar.f4073a;
        j();
        JsonWriter jsonWriter = this.f4726b;
        jsonWriter.name(str);
        j();
        jsonWriter.value(i7);
        return this;
    }

    @Override // I6.e
    public final I6.e d(I6.c cVar, long j) throws IOException {
        String str = cVar.f4073a;
        j();
        JsonWriter jsonWriter = this.f4726b;
        jsonWriter.name(str);
        j();
        jsonWriter.value(j);
        return this;
    }

    @Override // I6.e
    public final I6.e e(I6.c cVar, boolean z3) throws IOException {
        String str = cVar.f4073a;
        j();
        JsonWriter jsonWriter = this.f4726b;
        jsonWriter.name(str);
        j();
        jsonWriter.value(z3);
        return this;
    }

    @Override // I6.g
    public final g f(String str) throws IOException {
        j();
        this.f4726b.value(str);
        return this;
    }

    @Override // I6.g
    public final g g(boolean z3) throws IOException {
        j();
        this.f4726b.value(z3);
        return this;
    }

    public final e h(Object obj) throws IOException {
        JsonWriter jsonWriter = this.f4726b;
        if (obj == null) {
            jsonWriter.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            jsonWriter.value((Number) obj);
            return this;
        }
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                jsonWriter.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    h(it.next());
                }
                jsonWriter.endArray();
                return this;
            }
            if (obj instanceof Map) {
                jsonWriter.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        i(entry.getValue(), (String) key);
                    } catch (ClassCastException e2) {
                        throw new I6.b(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e2);
                    }
                }
                jsonWriter.endObject();
                return this;
            }
            I6.d dVar = (I6.d) this.f4727c.get(obj.getClass());
            if (dVar != null) {
                jsonWriter.beginObject();
                dVar.a(obj, this);
                jsonWriter.endObject();
                return this;
            }
            I6.f fVar = (I6.f) this.f4728d.get(obj.getClass());
            if (fVar != null) {
                fVar.a(obj, this);
                return this;
            }
            if (!(obj instanceof Enum)) {
                jsonWriter.beginObject();
                this.f4729e.a(obj, this);
                throw null;
            }
            if (obj instanceof f) {
                int number = ((f) obj).getNumber();
                j();
                jsonWriter.value(number);
            } else {
                String strName = ((Enum) obj).name();
                j();
                jsonWriter.value(strName);
            }
            return this;
        }
        if (obj instanceof byte[]) {
            j();
            jsonWriter.value(Base64.encodeToString((byte[]) obj, 2));
            return this;
        }
        jsonWriter.beginArray();
        int i7 = 0;
        if (obj instanceof int[]) {
            int length = ((int[]) obj).length;
            while (i7 < length) {
                jsonWriter.value(r6[i7]);
                i7++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i7 < length2) {
                long j = jArr[i7];
                j();
                jsonWriter.value(j);
                i7++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i7 < length3) {
                jsonWriter.value(dArr[i7]);
                i7++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i7 < length4) {
                jsonWriter.value(zArr[i7]);
                i7++;
            }
        } else if (obj instanceof Number[]) {
            Number[] numberArr = (Number[]) obj;
            int length5 = numberArr.length;
            while (i7 < length5) {
                h(numberArr[i7]);
                i7++;
            }
        } else {
            Object[] objArr = (Object[]) obj;
            int length6 = objArr.length;
            while (i7 < length6) {
                h(objArr[i7]);
                i7++;
            }
        }
        jsonWriter.endArray();
        return this;
    }

    public final e i(Object obj, String str) throws IOException {
        boolean z3 = this.f4730f;
        JsonWriter jsonWriter = this.f4726b;
        if (z3) {
            if (obj != null) {
                j();
                jsonWriter.name(str);
                h(obj);
            }
            return this;
        }
        j();
        jsonWriter.name(str);
        if (obj == null) {
            jsonWriter.nullValue();
        } else {
            h(obj);
        }
        return this;
    }

    public final void j() {
        if (!this.f4725a) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
    }
}
