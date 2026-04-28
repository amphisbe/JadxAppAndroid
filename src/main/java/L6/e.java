package L6;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.annotation.Annotation;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import r5.EnumC4344c;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements I6.e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Charset f5344f = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final I6.c f5345g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final I6.c f5346h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final K6.a f5347i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public OutputStream f5348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f5349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f5350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final K6.a f5351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f5352e = new g(this);

    static {
        a aVar = new a(1);
        HashMap map = new HashMap();
        map.put(d.class, aVar);
        f5345g = new I6.c("key", Collections.unmodifiableMap(new HashMap(map)));
        a aVar2 = new a(2);
        HashMap map2 = new HashMap();
        map2.put(d.class, aVar2);
        f5346h = new I6.c(AppMeasurementSdk.ConditionalUserProperty.VALUE, Collections.unmodifiableMap(new HashMap(map2)));
        f5347i = new K6.a(1);
    }

    public e(ByteArrayOutputStream byteArrayOutputStream, HashMap map, HashMap map2, K6.a aVar) {
        this.f5348a = byteArrayOutputStream;
        this.f5349b = map;
        this.f5350c = map2;
        this.f5351d = aVar;
    }

    public static int j(I6.c cVar) {
        d dVar = (d) ((Annotation) cVar.f4074b.get(d.class));
        if (dVar != null) {
            return ((a) dVar).f5340a;
        }
        throw new I6.b("Field has no @Protobuf config");
    }

    @Override // I6.e
    public final I6.e a(I6.c cVar, Object obj) {
        h(cVar, obj, true);
        return this;
    }

    @Override // I6.e
    public final I6.e b(I6.c cVar, double d9) throws IOException {
        f(cVar, d9, true);
        return this;
    }

    @Override // I6.e
    public final I6.e c(I6.c cVar, int i7) {
        g(cVar, i7, true);
        return this;
    }

    @Override // I6.e
    public final I6.e d(I6.c cVar, long j) throws IOException {
        if (j != 0) {
            d dVar = (d) ((Annotation) cVar.f4074b.get(d.class));
            if (dVar == null) {
                throw new I6.b("Field has no @Protobuf config");
            }
            k(((a) dVar).f5340a << 3);
            l(j);
        }
        return this;
    }

    @Override // I6.e
    public final I6.e e(I6.c cVar, boolean z3) {
        g(cVar, z3 ? 1 : 0, true);
        return this;
    }

    public final void f(I6.c cVar, double d9, boolean z3) throws IOException {
        if (z3 && d9 == 0.0d) {
            return;
        }
        k((j(cVar) << 3) | 1);
        this.f5348a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d9).array());
    }

    public final void g(I6.c cVar, int i7, boolean z3) {
        if (z3 && i7 == 0) {
            return;
        }
        d dVar = (d) ((Annotation) cVar.f4074b.get(d.class));
        if (dVar == null) {
            throw new I6.b("Field has no @Protobuf config");
        }
        k(((a) dVar).f5340a << 3);
        k(i7);
    }

    public final void h(I6.c cVar, Object obj, boolean z3) {
        if (obj == null) {
            return;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z3 && charSequence.length() == 0) {
                return;
            }
            k((j(cVar) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f5344f);
            k(bytes.length);
            this.f5348a.write(bytes);
            return;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                h(cVar, it.next(), false);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                i(f5347i, cVar, (Map.Entry) it2.next(), false);
            }
            return;
        }
        if (obj instanceof Double) {
            f(cVar, ((Double) obj).doubleValue(), z3);
            return;
        }
        if (obj instanceof Float) {
            float fFloatValue = ((Float) obj).floatValue();
            if (z3 && fFloatValue == 0.0f) {
                return;
            }
            k((j(cVar) << 3) | 5);
            this.f5348a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(fFloatValue).array());
            return;
        }
        if (obj instanceof Number) {
            long jLongValue = ((Number) obj).longValue();
            if (z3 && jLongValue == 0) {
                return;
            }
            d dVar = (d) ((Annotation) cVar.f4074b.get(d.class));
            if (dVar == null) {
                throw new I6.b("Field has no @Protobuf config");
            }
            k(((a) dVar).f5340a << 3);
            l(jLongValue);
            return;
        }
        if (obj instanceof Boolean) {
            g(cVar, ((Boolean) obj).booleanValue() ? 1 : 0, z3);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z3 && bArr.length == 0) {
                return;
            }
            k((j(cVar) << 3) | 2);
            k(bArr.length);
            this.f5348a.write(bArr);
            return;
        }
        I6.d dVar2 = (I6.d) this.f5349b.get(obj.getClass());
        if (dVar2 != null) {
            i(dVar2, cVar, obj, z3);
            return;
        }
        I6.f fVar = (I6.f) this.f5350c.get(obj.getClass());
        if (fVar != null) {
            g gVar = this.f5352e;
            gVar.f5354a = false;
            gVar.f5356c = cVar;
            gVar.f5355b = z3;
            fVar.a(obj, gVar);
            return;
        }
        if (obj instanceof EnumC4344c) {
            g(cVar, ((EnumC4344c) obj).f36962a, true);
        } else if (obj instanceof Enum) {
            g(cVar, ((Enum) obj).ordinal(), true);
        } else {
            i(this.f5351d, cVar, obj, z3);
        }
    }

    public final void i(I6.d dVar, I6.c cVar, Object obj, boolean z3) throws IOException {
        b bVar = new b();
        bVar.f5341a = 0L;
        try {
            OutputStream outputStream = this.f5348a;
            this.f5348a = bVar;
            try {
                dVar.a(obj, this);
                this.f5348a = outputStream;
                long j = bVar.f5341a;
                bVar.close();
                if (z3 && j == 0) {
                    return;
                }
                k((j(cVar) << 3) | 2);
                l(j);
                dVar.a(obj, this);
            } catch (Throwable th) {
                this.f5348a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                bVar.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final void k(int i7) throws IOException {
        while ((i7 & (-128)) != 0) {
            this.f5348a.write((i7 & 127) | 128);
            i7 >>>= 7;
        }
        this.f5348a.write(i7 & 127);
    }

    public final void l(long j) throws IOException {
        while (((-128) & j) != 0) {
            this.f5348a.write((((int) j) & 127) | 128);
            j >>>= 7;
        }
        this.f5348a.write(((int) j) & 127);
    }
}
