package X6;

import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes3.dex */
public final class S extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Y1.h f8381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f8382c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(Y1.h hVar, ArrayList arrayList, N9.d dVar) {
        super(2, dVar);
        this.f8381b = hVar;
        this.f8382c = arrayList;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new S(this.f8381b, this.f8382c, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((S) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f8380a;
        if (i7 == 0) {
            I4.d.u(obj);
            Y6.c cVar = Y6.c.f8651a;
            this.f8380a = 1;
            obj = cVar.b(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        Map map = (Map) obj;
        if (map.isEmpty()) {
            Log.d("SessionLifecycleClient", "Sessions SDK did not have any dependent SDKs register as dependencies. Events will not be sent.");
        } else {
            Collection collectionValues = map.values();
            if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
                Log.d("SessionLifecycleClient", "Data Collection is disabled for all subscribers. Skipping this Event");
            } else {
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    if (((v6.i) it.next()).f38229a.a()) {
                        ArrayList arrayList = this.f8382c;
                        Y1.h hVar = this.f8381b;
                        for (Message message : K9.t.Y0(new Q(), K9.t.A0(K9.p.h0(Y1.h.a(hVar, arrayList, 2), Y1.h.a(hVar, arrayList, 1))))) {
                            if (((Messenger) hVar.f8619c) != null) {
                                try {
                                    Log.d("SessionLifecycleClient", "Sending lifecycle " + message.what + " to service");
                                    Messenger messenger = (Messenger) hVar.f8619c;
                                    if (messenger != null) {
                                        messenger.send(message);
                                    }
                                } catch (RemoteException e2) {
                                    Log.w("SessionLifecycleClient", "Unable to deliver message: " + message.what, e2);
                                    hVar.E(message);
                                }
                            } else {
                                hVar.E(message);
                            }
                        }
                    }
                }
                Log.d("SessionLifecycleClient", "Data Collection is disabled for all subscribers. Skipping this Event");
            }
        }
        return J9.A.f4453a;
    }
}
