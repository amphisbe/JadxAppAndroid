package io.objectbox.converter;

import E9.a;
import E9.e;
import E9.g;
import E9.j;
import E9.k;
import E9.m;
import E9.n;
import R1.q;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class FlexObjectConverter implements PropertyConverter<Object, byte[]> {
    private static final AtomicReference<n> cachedBuilder = new AtomicReference<>();

    private void addMap(n nVar, String str, Map<Object, Object> map) {
        int size = nVar.f2412b.size();
        for (Map.Entry<Object, Object> entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (key == null || value == null) {
                throw new IllegalArgumentException("Map keys or values must not be null");
            }
            checkMapKeyType(key);
            String string = key.toString();
            if (value instanceof Map) {
                addMap(nVar, string, (Map) value);
            } else if (value instanceof List) {
                addVector(nVar, string, (List) value);
            } else if (value instanceof String) {
                nVar.l(string, (String) value);
            } else if (value instanceof Boolean) {
                nVar.f(string, ((Boolean) value).booleanValue());
            } else if (value instanceof Byte) {
                nVar.j(((Byte) value).intValue(), string);
            } else if (value instanceof Short) {
                nVar.j(((Short) value).intValue(), string);
            } else if (value instanceof Integer) {
                nVar.j(((Integer) value).intValue(), string);
            } else if (value instanceof Long) {
                nVar.j(((Long) value).longValue(), string);
            } else if (value instanceof Float) {
                nVar.h(string, ((Float) value).floatValue());
            } else if (value instanceof Double) {
                nVar.g(string, ((Double) value).doubleValue());
            } else {
                if (!(value instanceof byte[])) {
                    throw new IllegalArgumentException("Map values of this type are not supported: ".concat(value.getClass().getSimpleName()));
                }
                nVar.e(string, (byte[]) value);
            }
        }
        nVar.c(size, str);
    }

    private void addValue(n nVar, Object obj) {
        if (obj instanceof Map) {
            addMap(nVar, null, (Map) obj);
            return;
        }
        if (obj instanceof List) {
            addVector(nVar, null, (List) obj);
            return;
        }
        if (obj instanceof String) {
            nVar.l(null, (String) obj);
            return;
        }
        if (obj instanceof Boolean) {
            nVar.f(null, ((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof Byte) {
            nVar.i(((Byte) obj).intValue());
            return;
        }
        if (obj instanceof Short) {
            nVar.i(((Short) obj).intValue());
            return;
        }
        if (obj instanceof Integer) {
            nVar.i(((Integer) obj).intValue());
            return;
        }
        if (obj instanceof Long) {
            nVar.j(((Long) obj).longValue(), null);
            return;
        }
        if (obj instanceof Float) {
            nVar.h(null, ((Float) obj).floatValue());
        } else if (obj instanceof Double) {
            nVar.g(null, ((Double) obj).doubleValue());
        } else {
            if (!(obj instanceof byte[])) {
                throw new IllegalArgumentException("Values of this type are not supported: ".concat(obj.getClass().getSimpleName()));
            }
            nVar.e(null, (byte[]) obj);
        }
    }

    private void addVector(n nVar, String str, List<Object> list) {
        int size = nVar.f2412b.size();
        for (Object obj : list) {
            if (obj == null) {
                throw new IllegalArgumentException("List elements must not be null");
            }
            if (obj instanceof Map) {
                addMap(nVar, null, (Map) obj);
            } else if (obj instanceof List) {
                addVector(nVar, null, (List) obj);
            } else if (obj instanceof String) {
                nVar.l(null, (String) obj);
            } else if (obj instanceof Boolean) {
                nVar.f(null, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                nVar.i(((Byte) obj).intValue());
            } else if (obj instanceof Short) {
                nVar.i(((Short) obj).intValue());
            } else if (obj instanceof Integer) {
                nVar.i(((Integer) obj).intValue());
            } else if (obj instanceof Long) {
                nVar.j(((Long) obj).longValue(), null);
            } else if (obj instanceof Float) {
                nVar.h(null, ((Float) obj).floatValue());
            } else if (obj instanceof Double) {
                nVar.g(null, ((Double) obj).doubleValue());
            } else {
                if (!(obj instanceof byte[])) {
                    throw new IllegalArgumentException("List values of this type are not supported: ".concat(obj.getClass().getSimpleName()));
                }
                nVar.e(null, (byte[]) obj);
            }
        }
        int iK = nVar.k(str);
        ArrayList arrayList = nVar.f2412b;
        m mVarB = nVar.b(iK, size, arrayList.size() - size, null);
        while (arrayList.size() > size) {
            arrayList.remove(arrayList.size() - 1);
        }
        arrayList.add(mVarB);
    }

    private List<Object> buildList(j jVar) {
        int i7 = jVar.f2400d;
        ArrayList arrayList = new ArrayList(i7);
        Boolean boolValueOf = null;
        for (int i9 = 0; i9 < i7; i9++) {
            g gVarB = jVar.b(i9);
            if (gVarB.f2399e == 9) {
                arrayList.add(buildMap(gVarB.f()));
            } else if (gVarB.j()) {
                arrayList.add(buildList(gVarB.i()));
            } else {
                int i10 = gVarB.f2399e;
                if (i10 == 5) {
                    arrayList.add(gVarB.g());
                } else if (i10 == 26) {
                    arrayList.add(Boolean.valueOf(gVarB.b()));
                } else if (i10 == 1 || i10 == 6) {
                    if (boolValueOf == null) {
                        boolValueOf = Boolean.valueOf(shouldRestoreAsLong(gVarB));
                    }
                    if (boolValueOf.booleanValue()) {
                        arrayList.add(Long.valueOf(gVarB.e()));
                    } else {
                        arrayList.add(Integer.valueOf(gVarB.d()));
                    }
                } else if (i10 == 3 || i10 == 8) {
                    arrayList.add(Double.valueOf(gVarB.c()));
                } else {
                    if (i10 != 25) {
                        throw new IllegalArgumentException("List values of this type are not supported: ".concat(g.class.getSimpleName()));
                    }
                    arrayList.add(gVarB.a().b());
                }
            }
        }
        return arrayList;
    }

    private Map<Object, Object> buildMap(e eVar) {
        int i7 = eVar.f2400d;
        q qVarC = eVar.c();
        j jVar = new j(eVar.f2392b, eVar.f2393c, eVar.f2391a);
        HashMap map = new HashMap((int) ((((double) i7) / 0.75d) + 1.0d));
        for (int i9 = 0; i9 < i7; i9++) {
            Object objConvertToKey = convertToKey(qVarC.C(i9).toString());
            g gVarB = jVar.b(i9);
            if (gVarB.f2399e == 9) {
                map.put(objConvertToKey, buildMap(gVarB.f()));
            } else if (gVarB.j()) {
                map.put(objConvertToKey, buildList(gVarB.i()));
            } else {
                int i10 = gVarB.f2399e;
                if (i10 == 5) {
                    map.put(objConvertToKey, gVarB.g());
                } else if (i10 == 26) {
                    map.put(objConvertToKey, Boolean.valueOf(gVarB.b()));
                } else if (i10 == 1 || i10 == 6) {
                    if (shouldRestoreAsLong(gVarB)) {
                        map.put(objConvertToKey, Long.valueOf(gVarB.e()));
                    } else {
                        map.put(objConvertToKey, Integer.valueOf(gVarB.d()));
                    }
                } else if (i10 == 3 || i10 == 8) {
                    map.put(objConvertToKey, Double.valueOf(gVarB.c()));
                } else {
                    if (i10 != 25) {
                        throw new IllegalArgumentException("Map values of this type are not supported: ".concat(g.class.getSimpleName()));
                    }
                    map.put(objConvertToKey, gVarB.a().b());
                }
            }
        }
        return map;
    }

    public void checkMapKeyType(Object obj) {
        if (!(obj instanceof String)) {
            throw new IllegalArgumentException("Map keys must be String");
        }
    }

    public Object convertToKey(String str) {
        return str;
    }

    public boolean shouldRestoreAsLong(g gVar) {
        try {
            Field declaredField = gVar.getClass().getDeclaredField("parentWidth");
            declaredField.setAccessible(true);
            return ((Integer) declaredField.get(gVar)).intValue() == 8;
        } catch (Exception e2) {
            throw new RuntimeException("FlexMapConverter could not determine FlexBuffers integer bit width.", e2);
        }
    }

    @Override // io.objectbox.converter.PropertyConverter
    public byte[] convertToDatabaseValue(Object obj) {
        if (obj == null) {
            return null;
        }
        AtomicReference<n> atomicReference = cachedBuilder;
        n andSet = atomicReference.getAndSet(null);
        if (andSet == null) {
            andSet = new n(new a());
        }
        addValue(andSet, obj);
        ByteBuffer byteBufferD = andSet.d();
        byte[] bArr = new byte[byteBufferD.limit()];
        byteBufferD.get(bArr);
        if (byteBufferD.limit() <= 262144) {
            andSet.f2411a.f2376b = 0;
            andSet.f2412b.clear();
            andSet.f2413c.clear();
            andSet.f2414d.clear();
            atomicReference.getAndSet(andSet);
        }
        return bArr;
    }

    @Override // io.objectbox.converter.PropertyConverter
    public Object convertToEntityProperty(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        g gVarC = k.c(new a(bArr, bArr.length));
        if (gVarC.f2399e == 9) {
            return buildMap(gVarC.f());
        }
        if (gVarC.j()) {
            return buildList(gVarC.i());
        }
        int i7 = gVarC.f2399e;
        if (i7 == 5) {
            return gVarC.g();
        }
        if (i7 == 26) {
            return Boolean.valueOf(gVarC.b());
        }
        if (i7 == 1 || i7 == 6) {
            return shouldRestoreAsLong(gVarC) ? Long.valueOf(gVarC.e()) : Integer.valueOf(gVarC.d());
        }
        if (i7 == 3 || i7 == 8) {
            return Double.valueOf(gVarC.c());
        }
        if (i7 == 25) {
            return gVarC.a().b();
        }
        throw new IllegalArgumentException("FlexBuffers type is not supported: " + gVarC.f2399e);
    }
}
