package K6;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements I6.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4714a;

    @Override // I6.a
    public final void a(Object obj, Object obj2) {
        switch (this.f4714a) {
            case 0:
                throw new I6.b("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                I6.e eVar = (I6.e) obj2;
                eVar.a(L6.e.f5345g, entry.getKey());
                eVar.a(L6.e.f5346h, entry.getValue());
                return;
            default:
                throw new I6.b("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
