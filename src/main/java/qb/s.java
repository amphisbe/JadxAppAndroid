package qb;

import com.unity3d.ads.core.data.datasource.VolumeSettingsChange;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes4.dex */
public final class s extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f36515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4288A f36516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VolumeSettingsChange f36517d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(InterfaceC4288A interfaceC4288A, VolumeSettingsChange volumeSettingsChange, N9.d dVar) {
        super(2, dVar);
        this.f36516c = interfaceC4288A;
        this.f36517d = volumeSettingsChange;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        s sVar = new s(this.f36516c, this.f36517d, dVar);
        sVar.f36515b = obj;
        return sVar;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((s) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        Object objE;
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f36514a;
        Object oVar = J9.A.f4453a;
        try {
            if (i7 == 0) {
                I4.d.u(obj);
                InterfaceC4288A interfaceC4288A = this.f36516c;
                VolumeSettingsChange volumeSettingsChange = this.f36517d;
                this.f36514a = 1;
                if (interfaceC4288A.e(this, volumeSettingsChange) == aVar) {
                    return aVar;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                I4.d.u(obj);
            }
            objE = oVar;
        } catch (Throwable th) {
            objE = I4.d.e(th);
        }
        if (objE instanceof J9.k) {
            oVar = new o(J9.l.a(objE));
        }
        return new q(oVar);
    }
}
