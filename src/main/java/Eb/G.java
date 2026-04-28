package Eb;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class G extends AbstractC0428a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ab.c f2440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ab.c f2441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final F f2443d;

    public G(Ab.c cVar, Ab.c cVar2, byte b8) {
        this.f2440a = cVar;
        this.f2441b = cVar2;
    }

    @Override // Eb.AbstractC0428a
    public final Object a() {
        switch (this.f2442c) {
            case 0:
                return new HashMap();
            default:
                return new LinkedHashMap();
        }
    }

    @Override // Eb.AbstractC0428a
    public final int b(Object obj) {
        switch (this.f2442c) {
            case 0:
                HashMap map = (HashMap) obj;
                Intrinsics.checkNotNullParameter(map, "<this>");
                return map.size() * 2;
            default:
                LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
                Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
                return linkedHashMap.size() * 2;
        }
    }

    @Override // Eb.AbstractC0428a
    public final Iterator c(Object obj) {
        switch (this.f2442c) {
            case 0:
                Map map = (Map) obj;
                Intrinsics.checkNotNullParameter(map, "<this>");
                return map.entrySet().iterator();
            default:
                Map map2 = (Map) obj;
                Intrinsics.checkNotNullParameter(map2, "<this>");
                return map2.entrySet().iterator();
        }
    }

    @Override // Eb.AbstractC0428a
    public final int d(Object obj) {
        switch (this.f2442c) {
            case 0:
                Map map = (Map) obj;
                Intrinsics.checkNotNullParameter(map, "<this>");
                return map.size();
            default:
                Map map2 = (Map) obj;
                Intrinsics.checkNotNullParameter(map2, "<this>");
                return map2.size();
        }
    }

    @Override // Eb.AbstractC0428a
    public final void f(Db.a decoder, int i7, Object obj, boolean z3) {
        int iJ;
        Map builder = (Map) obj;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Object objM = decoder.m(getDescriptor(), i7, this.f2440a, null);
        if (z3) {
            iJ = decoder.j(getDescriptor());
            if (iJ != i7 + 1) {
                throw new IllegalArgumentException(Z1.a.e(i7, iJ, "Value must follow key in a map, index for key: ", ", returned index for value: ").toString());
            }
        } else {
            iJ = i7 + 1;
        }
        boolean zContainsKey = builder.containsKey(objM);
        Ab.c cVar = this.f2441b;
        builder.put(objM, (!zContainsKey || (cVar.getDescriptor().getKind() instanceof Cb.f)) ? decoder.m(getDescriptor(), iJ, cVar, null) : decoder.m(getDescriptor(), iJ, cVar, K9.F.y(builder, objM)));
    }

    @Override // Eb.AbstractC0428a
    public final Object g(Object obj) {
        switch (this.f2442c) {
            case 0:
                Intrinsics.checkNotNullParameter(null, "<this>");
                return new HashMap((Map) null);
            default:
                Intrinsics.checkNotNullParameter(null, "<this>");
                return new LinkedHashMap((Map) null);
        }
    }

    @Override // Ab.c
    public final Cb.g getDescriptor() {
        switch (this.f2442c) {
        }
        return this.f2443d;
    }

    @Override // Eb.AbstractC0428a
    public final Object h(Object obj) {
        switch (this.f2442c) {
            case 0:
                HashMap map = (HashMap) obj;
                Intrinsics.checkNotNullParameter(map, "<this>");
                return map;
            default:
                LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
                Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
                return linkedHashMap;
        }
    }

    @Override // Ab.c
    public final void serialize(Db.d encoder, Object obj) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        int iD = d(obj);
        Cb.g descriptor = getDescriptor();
        Db.b bVarC = encoder.C(descriptor, iD);
        Iterator itC = c(obj);
        int i7 = 0;
        while (itC.hasNext()) {
            Map.Entry entry = (Map.Entry) itC.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i9 = i7 + 1;
            bVarC.m(getDescriptor(), i7, this.f2440a, key);
            i7 += 2;
            bVarC.m(getDescriptor(), i9, this.f2441b, value);
        }
        bVarC.c(descriptor);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public G(Ab.c kSerializer, Ab.c vSerializer, int i7) {
        this(kSerializer, vSerializer, (byte) 0);
        this.f2442c = i7;
        switch (i7) {
            case 1:
                Intrinsics.checkNotNullParameter(kSerializer, "kSerializer");
                Intrinsics.checkNotNullParameter(vSerializer, "vSerializer");
                this(kSerializer, vSerializer, (byte) 0);
                Cb.g keyDesc = kSerializer.getDescriptor();
                Cb.g valueDesc = vSerializer.getDescriptor();
                Intrinsics.checkNotNullParameter(keyDesc, "keyDesc");
                Intrinsics.checkNotNullParameter(valueDesc, "valueDesc");
                this.f2443d = new F("kotlin.collections.LinkedHashMap", keyDesc, valueDesc);
                break;
            default:
                Intrinsics.checkNotNullParameter(kSerializer, "kSerializer");
                Intrinsics.checkNotNullParameter(vSerializer, "vSerializer");
                Cb.g keyDesc2 = kSerializer.getDescriptor();
                Cb.g valueDesc2 = vSerializer.getDescriptor();
                Intrinsics.checkNotNullParameter(keyDesc2, "keyDesc");
                Intrinsics.checkNotNullParameter(valueDesc2, "valueDesc");
                this.f2443d = new F("kotlin.collections.HashMap", keyDesc2, valueDesc2);
                break;
        }
    }
}
