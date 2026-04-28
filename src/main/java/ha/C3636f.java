package ha;

import Za.B;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;

/* JADX INFO: renamed from: ha.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3636f implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f32831b;

    public /* synthetic */ C3636f(i iVar, int i7) {
        this.f32830a = i7;
        this.f32831b = iVar;
    }

    @Override // W9.a
    public final Object invoke() {
        i iVar = this.f32831b;
        switch (this.f32830a) {
            case 0:
                return Arrays.asList(iVar.k().d0(p.f32924l), iVar.k().d0(p.f32926n), iVar.k().d0(p.f32927o), iVar.k().d0(p.f32925m));
            default:
                EnumMap enumMap = new EnumMap(k.class);
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                for (k kVar : k.values()) {
                    String strB = kVar.f32851a.b();
                    if (strB == null) {
                        iVar.getClass();
                        i.a(47);
                        throw null;
                    }
                    B bF = iVar.j(strB).f();
                    if (bF == null) {
                        i.a(48);
                        throw null;
                    }
                    String strB2 = kVar.f32852b.b();
                    if (strB2 == null) {
                        i.a(47);
                        throw null;
                    }
                    B bF2 = iVar.j(strB2).f();
                    if (bF2 == null) {
                        i.a(48);
                        throw null;
                    }
                    enumMap.put(kVar, bF2);
                    map.put(bF, bF2);
                    map2.put(bF2, bF);
                }
                return new C3638h(enumMap, map, map2);
        }
    }
}
