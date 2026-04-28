package J;

import java.util.ArrayList;
import n3.C4015c;
import r.k;

/* JADX INFO: loaded from: classes.dex */
public final class d implements L.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4170b;

    public /* synthetic */ d(Object obj, int i7) {
        this.f4169a = i7;
        this.f4170b = obj;
    }

    @Override // L.a
    public final void accept(Object obj) {
        switch (this.f4169a) {
            case 0:
                e eVar = (e) obj;
                if (eVar == null) {
                    eVar = new e(-3);
                }
                ((C4015c) this.f4170b).N0(eVar);
                return;
            default:
                e eVar2 = (e) obj;
                synchronized (f.f4175c) {
                    try {
                        k kVar = f.f4176d;
                        ArrayList arrayList = (ArrayList) kVar.getOrDefault((String) this.f4170b, null);
                        if (arrayList == null) {
                            return;
                        }
                        kVar.remove((String) this.f4170b);
                        for (int i7 = 0; i7 < arrayList.size(); i7++) {
                            ((L.a) arrayList.get(i7)).accept(eVar2);
                        }
                        return;
                    } finally {
                    }
                }
        }
    }
}
