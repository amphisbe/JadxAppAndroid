package com.facebook.appevents;

import M.InterfaceC0592z;
import M.L0;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import b1.InterfaceC0833h;
import com.facebook.internal.A;
import com.facebook.internal.InterfaceC3010q;
import com.facebook.internal.L;
import com.facebook.internal.x;
import com.facebook.v;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.kwai.network.a.c8;
import com.kwai.network.a.qp;
import com.kwai.network.a.y7;
import com.kwai.network.library.crash.model.message.ExceptionMessage;
import com.unity3d.services.ads.token.INativeTokenGeneratorListener;
import com.unity3d.services.ads.token.InMemoryTokenStorage;
import com.unity3d.services.core.webview.bridge.IInvocationCallbackInvoker;
import com.unity3d.services.core.webview.bridge.Invocation;
import com.unity3d.services.core.webview.bridge.SharedInstances;
import com.vungle.ads.internal.ui.AdActivity;
import com.vungle.ads.internal.util.FileUtility;
import d6.z;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.ScheduledExecutorService;
import p6.InterfaceC4215d;
import w1.AbstractC4549a;
import y0.C4639a;
import y0.C4640b;
import y0.C4646h;
import y0.InterfaceC4643e;
import y0.InterfaceC4644f;
import y5.AbstractC4675a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l implements InterfaceC3010q, c8, INativeTokenGeneratorListener, IInvocationCallbackInvoker, InterfaceC0592z, FileUtility.ObjectInputStreamProvider, z, InterfaceC0833h, g6.e, l5.f, O6.a, InterfaceC4215d, OnFailureListener, v5.f, InterfaceC4643e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19528a;

    public /* synthetic */ l(int i7) {
        this.f19528a = i7;
    }

    private final void d(O6.b bVar) {
    }

    @Override // com.kwai.network.a.c8
    public void a(int i7, ExceptionMessage exceptionMessage) {
        switch (this.f19528a) {
            case 5:
                qp.a(i7, exceptionMessage);
                break;
            default:
                y7.a(i7, exceptionMessage);
                break;
        }
    }

    @Override // g6.e, v5.f
    public Object apply(Object obj) {
        switch (this.f19528a) {
            case 13:
                return (g1.o) obj;
            default:
                Cursor cursorRawQuery = ((SQLiteDatabase) obj).rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
                try {
                    Cursor cursor = cursorRawQuery;
                    ArrayList arrayList = new ArrayList();
                    while (cursor.moveToNext()) {
                        a2.f fVarA = o5.i.a();
                        fVarA.D(cursor.getString(1));
                        fVarA.f9078d = AbstractC4675a.b(cursor.getInt(2));
                        String string = cursor.getString(3);
                        fVarA.f9077c = string == null ? null : Base64.decode(string, 0);
                        arrayList.add(fVarA.i());
                        break;
                    }
                    return arrayList;
                } finally {
                    cursorRawQuery.close();
                }
        }
    }

    @Override // l5.f
    public void b(Exception exc) {
    }

    @Override // y0.InterfaceC4643e
    public InterfaceC4644f c(Bundle bundle) {
        C4639a[] c4639aArr;
        switch (this.f19528a) {
            case 27:
                ArrayList parcelableArrayList = bundle.getParcelableArrayList(Integer.toString(1, 36));
                if (parcelableArrayList == null) {
                    c4639aArr = new C4639a[0];
                } else {
                    C4639a[] c4639aArr2 = new C4639a[parcelableArrayList.size()];
                    for (int i7 = 0; i7 < parcelableArrayList.size(); i7++) {
                        c4639aArr2[i7] = (C4639a) C4639a.f39034h.c((Bundle) parcelableArrayList.get(i7));
                    }
                    c4639aArr = c4639aArr2;
                }
                return new C4640b(c4639aArr, bundle.getLong(Integer.toString(2, 36), 0L), bundle.getLong(Integer.toString(3, 36), -9223372036854775807L), bundle.getInt(Integer.toString(4, 36)));
            case 28:
                long j = bundle.getLong(Integer.toString(0, 36));
                int i9 = bundle.getInt(Integer.toString(1, 36), -1);
                ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(Integer.toString(2, 36));
                int[] intArray = bundle.getIntArray(Integer.toString(3, 36));
                long[] longArray = bundle.getLongArray(Integer.toString(4, 36));
                return new C4639a(j, i9, intArray == null ? new int[0] : intArray, parcelableArrayList2 == null ? new Uri[0] : (Uri[]) parcelableArrayList2.toArray(new Uri[0]), longArray == null ? new long[0] : longArray, bundle.getLong(Integer.toString(5, 36)), bundle.getBoolean(Integer.toString(6, 36)));
            default:
                return new C4646h(bundle.getInt(Integer.toString(0, 36), -1), bundle.getInt(Integer.toString(1, 36), -1), bundle.getInt(Integer.toString(2, 36), -1), bundle.getByteArray(Integer.toString(3, 36)));
        }
    }

    @Override // O6.a
    public void e(O6.b bVar) {
        switch (this.f19528a) {
            case 19:
                return;
            default:
                AbstractC4549a.o(bVar.get());
                throw null;
        }
    }

    @Override // b1.InterfaceC0833h
    public boolean evaluate(int i7, int i9, int i10, int i11, int i12) {
        return (i9 == 67 && i10 == 79 && i11 == 77 && (i12 == 77 || i7 == 2)) || (i9 == 77 && i10 == 76 && i11 == 76 && (i12 == 84 || i7 == 2));
    }

    @Override // com.facebook.internal.InterfaceC3010q
    public void f(boolean z3) {
        HashSet hashSetG;
        switch (this.f19528a) {
            case 0:
                if (z3) {
                    M4.j jVar = M4.j.f5681a;
                    if (!Y4.a.b(M4.j.class)) {
                        try {
                            M4.j.f5682b.set(true);
                            M4.j.a();
                        } catch (Throwable th) {
                            Y4.a.a(M4.j.class, th);
                            return;
                        }
                        break;
                    }
                }
                break;
            case 1:
                if (z3) {
                    N4.e eVar = N4.e.f5934a;
                    if (!Y4.a.b(N4.e.class)) {
                        try {
                            N4.e.f5935b = true;
                            N4.e.f5934a.a();
                        } catch (Throwable th2) {
                            Y4.a.a(N4.e.class, th2);
                            return;
                        }
                        break;
                    }
                }
                break;
            case 2:
                if (z3 && !Y4.a.b(N4.c.class)) {
                    try {
                        N4.c cVar = N4.c.f5929a;
                        if (!Y4.a.b(cVar)) {
                            try {
                                A a3 = A.f19612a;
                                x xVarH = A.h(v.b(), false);
                                if (xVarH != null) {
                                    N4.c.f5931c = xVarH.f19763n;
                                    break;
                                }
                            } catch (Throwable th3) {
                                Y4.a.a(cVar, th3);
                            }
                        }
                        if (N4.c.f5931c != null) {
                            N4.c.f5930b = true;
                        }
                    } catch (Throwable th4) {
                        Y4.a.a(N4.c.class, th4);
                        return;
                    }
                    break;
                }
                break;
            case 3:
                if (z3) {
                    N4.a aVar = N4.a.f5923a;
                    if (!Y4.a.b(N4.a.class)) {
                        try {
                            N4.a aVar2 = N4.a.f5923a;
                            if (!Y4.a.b(aVar2)) {
                                try {
                                    A a7 = A.f19612a;
                                    x xVarH2 = A.h(v.b(), false);
                                    if (xVarH2 != null && (hashSetG = L.g(xVarH2.f19764o)) != null) {
                                        N4.a.f5925c = hashSetG;
                                        break;
                                    }
                                } catch (Throwable th5) {
                                    Y4.a.a(aVar2, th5);
                                }
                            }
                            HashSet hashSet = N4.a.f5925c;
                            if (hashSet != null && !hashSet.isEmpty()) {
                                N4.a.f5924b = true;
                            }
                        } catch (Throwable th6) {
                            Y4.a.a(N4.a.class, th6);
                            return;
                        }
                        break;
                    }
                }
                break;
            default:
                if (z3) {
                    N4.f fVar = N4.f.f5938a;
                    if (!Y4.a.b(N4.f.class)) {
                        try {
                            N4.f.f5938a.a();
                            if (!N4.f.f5940c.isEmpty()) {
                                N4.f.f5939b = true;
                            }
                        } catch (Throwable th7) {
                            Y4.a.a(N4.f.class, th7);
                        }
                        break;
                    }
                }
                break;
        }
    }

    @Override // com.unity3d.services.core.webview.bridge.IInvocationCallbackInvoker
    public void invokeCallback(Invocation invocation) {
        SharedInstances.webViewAppInvocationCallbackInvoker$lambda$0(invocation);
    }

    @Override // M.InterfaceC0592z
    public L0 onApplyWindowInsets(View view, L0 l0) {
        return AdActivity.m244onCreate$lambda7(view, l0);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        Log.e("FirebaseCrashlytics", "Error fetching settings.", exc);
    }

    @Override // com.unity3d.services.ads.token.INativeTokenGeneratorListener
    public void onReady(String str) {
        InMemoryTokenStorage._get_nativeGeneratedToken_$lambda$2(str);
    }

    @Override // com.vungle.ads.internal.util.FileUtility.ObjectInputStreamProvider
    public ObjectInputStream provideObjectInputStream(InputStream inputStream) {
        return FileUtility.m250objectInputStreamProvider$lambda0(inputStream);
    }

    @Override // p6.InterfaceC4215d
    public Object a(Ba.d dVar) {
        switch (this.f19528a) {
            case 20:
                return (ScheduledExecutorService) ExecutorsRegistrar.f20498a.get();
            case 21:
                return (ScheduledExecutorService) ExecutorsRegistrar.f20500c.get();
            case 22:
                return (ScheduledExecutorService) ExecutorsRegistrar.f20499b.get();
            default:
                p6.m mVar = ExecutorsRegistrar.f20498a;
                return q6.k.f36383a;
        }
    }
}
