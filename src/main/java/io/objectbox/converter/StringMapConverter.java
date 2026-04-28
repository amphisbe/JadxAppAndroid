package io.objectbox.converter;

import E9.a;
import E9.e;
import E9.j;
import E9.k;
import E9.n;
import R1.q;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class StringMapConverter implements PropertyConverter<Map<String, String>, byte[]> {
    private static final AtomicReference<n> cachedBuilder = new AtomicReference<>();

    @Override // io.objectbox.converter.PropertyConverter
    public byte[] convertToDatabaseValue(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        n andSet = cachedBuilder.getAndSet(null);
        if (andSet == null) {
            andSet = new n(new a());
        }
        ArrayList arrayList = andSet.f2412b;
        int size = arrayList.size();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry.getKey() == null || entry.getValue() == null) {
                throw new IllegalArgumentException("Map keys or values must not be null");
            }
            andSet.l(entry.getKey(), entry.getValue());
        }
        andSet.c(size, null);
        ByteBuffer byteBufferD = andSet.d();
        byte[] bArr = new byte[byteBufferD.limit()];
        byteBufferD.get(bArr);
        if (byteBufferD.limit() <= 262144) {
            andSet.f2411a.f2376b = 0;
            arrayList.clear();
            andSet.f2413c.clear();
            andSet.f2414d.clear();
            cachedBuilder.getAndSet(andSet);
        }
        return bArr;
    }

    @Override // io.objectbox.converter.PropertyConverter
    public Map<String, String> convertToEntityProperty(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        e eVarF = k.c(new a(bArr, bArr.length)).f();
        int i7 = eVarF.f2400d;
        q qVarC = eVarF.c();
        j jVar = new j(eVarF.f2392b, eVarF.f2393c, eVarF.f2391a);
        HashMap map = new HashMap((int) ((((double) i7) / 0.75d) + 1.0d));
        for (int i9 = 0; i9 < i7; i9++) {
            map.put(qVarC.C(i9).toString(), jVar.b(i9).g());
        }
        return map;
    }
}
