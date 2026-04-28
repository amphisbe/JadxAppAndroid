package Z6;

import J9.A;
import W9.p;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends P9.j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ref.ObjectRef f8868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Ref.ObjectRef f8869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f8871d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f8872e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar, N9.d dVar) {
        super(2, dVar);
        this.f8872e = eVar;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        c cVar = new c(this.f8872e, dVar);
        cVar.f8871d = obj;
        return cVar;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((c) create((JSONObject) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01b3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01b4 A[RETURN] */
    /* JADX WARN: Type inference failed for: r15v13, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r1v5, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r2v4, types: [T, java.lang.Double] */
    @Override // P9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 456
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Z6.c.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
