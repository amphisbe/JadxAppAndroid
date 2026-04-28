package p5;

import Za.J;
import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J f36034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f36035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f36036c;

    public f(Context context, d dVar) {
        J j = new J(context);
        this.f36036c = new HashMap();
        this.f36034a = j;
        this.f36035b = dVar;
    }

    public final synchronized g a(String str) {
        if (this.f36036c.containsKey(str)) {
            return (g) this.f36036c.get(str);
        }
        CctBackendFactory cctBackendFactoryM = this.f36034a.m(str);
        if (cctBackendFactoryM == null) {
            return null;
        }
        d dVar = this.f36035b;
        g gVarCreate = cctBackendFactoryM.create(new C4211b(dVar.f36029a, dVar.f36030b, dVar.f36031c, str));
        this.f36036c.put(str, gVarCreate);
        return gVarCreate;
    }
}
