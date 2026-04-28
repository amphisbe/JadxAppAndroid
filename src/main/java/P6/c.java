package P6;

import android.text.TextUtils;
import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f6358b;

    public /* synthetic */ c(d dVar, int i7) {
        this.f6357a = i7;
        this.f6358b = dVar;
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.lang.Runnable
    public final void run() {
        Q6.a aVarO0;
        Q6.a aVarH;
        switch (this.f6357a) {
            case 0:
                this.f6358b.a();
                return;
            case 1:
                this.f6358b.a();
                return;
            default:
                d dVar = this.f6358b;
                dVar.getClass();
                Object obj = d.f6359m;
                synchronized (obj) {
                    try {
                        k6.g gVar = dVar.f6360a;
                        gVar.a();
                        qc.c cVarA = qc.c.a(gVar.f33934a);
                        try {
                            aVarO0 = dVar.f6362c.O0();
                            if (cVarA != null) {
                                cVarA.u();
                            }
                        } catch (Throwable th) {
                            if (cVarA != null) {
                                cVarA.u();
                            }
                            throw th;
                        }
                    } finally {
                    }
                }
                try {
                    int i7 = aVarO0.f6710b;
                    if (i7 == 5) {
                        aVarH = dVar.h(aVarO0);
                    } else {
                        if (i7 == 3) {
                            aVarH = dVar.h(aVarO0);
                        } else if (!dVar.f6363d.a(aVarO0)) {
                            return;
                        } else {
                            aVarH = dVar.b(aVarO0);
                        }
                    }
                    synchronized (obj) {
                        try {
                            k6.g gVar2 = dVar.f6360a;
                            gVar2.a();
                            qc.c cVarA2 = qc.c.a(gVar2.f33934a);
                            try {
                                dVar.f6362c.L0(aVarH);
                                if (cVarA2 != null) {
                                    cVarA2.u();
                                }
                            } catch (Throwable th2) {
                                if (cVarA2 != null) {
                                    cVarA2.u();
                                }
                                throw th2;
                            }
                        } finally {
                        }
                    }
                    synchronized (dVar) {
                        try {
                            if (dVar.k.size() != 0 && !TextUtils.equals(aVarO0.f6709a, aVarH.f6709a)) {
                                Iterator it = dVar.k.iterator();
                                if (it.hasNext()) {
                                    if (it.next() != null) {
                                        throw new ClassCastException();
                                    }
                                    throw null;
                                }
                            }
                        } finally {
                        }
                    }
                    if (aVarH.f6710b == 4) {
                        String str = aVarH.f6709a;
                        synchronized (dVar) {
                            dVar.j = str;
                        }
                    }
                    int i9 = aVarH.f6710b;
                    if (i9 == 5) {
                        dVar.i(new f());
                        return;
                    } else if (i9 == 2 || i9 == 1) {
                        dVar.i(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                        return;
                    } else {
                        dVar.j(aVarH);
                        return;
                    }
                } catch (f e2) {
                    dVar.i(e2);
                    return;
                }
        }
    }
}
