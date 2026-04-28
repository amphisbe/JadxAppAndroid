package v6;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import d4.C3303a;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Stack;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import m.AbstractC3879d;
import x6.C4596e;
import y6.C4682a0;
import y6.D0;
import y6.O;
import y6.P;
import y6.Q;
import y6.S;
import y6.U;
import y6.V;
import y6.W;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f38231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Throwable f38232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Thread f38233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ D6.e f38234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f38235e;

    public j(l lVar, long j, Throwable th, Thread thread, D6.e eVar) {
        this.f38235e = lVar;
        this.f38231a = j;
        this.f38232b = th;
        this.f38233c = thread;
        this.f38234d = eVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws Throwable {
        qc.c cVar;
        Thread thread;
        long j = this.f38231a;
        long j9 = j / 1000;
        l lVar = this.f38235e;
        NavigableSet navigableSetC = ((B6.c) lVar.f38249m.f593b).c();
        String str = !navigableSetC.isEmpty() ? (String) navigableSetC.first() : null;
        if (str == null) {
            Log.e("FirebaseCrashlytics", "Tried to write a fatal exception while no session was open.", null);
            return Tasks.forResult(null);
        }
        lVar.f38241c.h();
        Ba.d dVar = lVar.f38249m;
        dVar.getClass();
        String strConcat = "Persisting fatal event for session ".concat(str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", strConcat, null);
        }
        q qVar = (q) dVar.f592a;
        Context context = qVar.f38277a;
        int i7 = context.getResources().getConfiguration().orientation;
        Stack stack = new Stack();
        for (Throwable cause = this.f38232b; cause != null; cause = cause.getCause()) {
            stack.push(cause);
        }
        Y1.h hVar = null;
        while (true) {
            boolean zIsEmpty = stack.isEmpty();
            cVar = qVar.f38280d;
            if (zIsEmpty) {
                break;
            }
            Throwable th = (Throwable) stack.pop();
            hVar = new Y1.h(6, th.getLocalizedMessage(), th.getClass().getName(), cVar.l(th.getStackTrace()), hVar);
        }
        O o9 = new O();
        o9.f39510b = "crash";
        o9.f39509a = j9;
        o9.f39515g = (byte) (o9.f39515g | 1);
        D0 d0E = s6.b.f37254b.e(context);
        int i9 = ((C4682a0) d0E).f39572c;
        Boolean boolValueOf = i9 > 0 ? Boolean.valueOf(i9 != 100) : null;
        ArrayList arrayListD = s6.b.d(context);
        byte b8 = (byte) 1;
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) hVar.f8620d;
        Thread thread2 = this.f38233c;
        String name = thread2.getName();
        if (name == null) {
            throw new NullPointerException("Null name");
        }
        byte b10 = (byte) 1;
        List listD = q.d(stackTraceElementArr, 4);
        if (listD == null) {
            throw new NullPointerException("Null frames");
        }
        String str2 = str;
        if (b10 != 1) {
            StringBuilder sb2 = new StringBuilder();
            if (b10 == 0) {
                sb2.append(" importance");
            }
            throw new IllegalStateException(AbstractC3879d.o("Missing required properties:", sb2));
        }
        arrayList.add(new W(name, 4, listD));
        for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
            Thread key = entry.getKey();
            if (key.equals(thread2)) {
                thread = thread2;
            } else {
                StackTraceElement[] stackTraceElementArrL = cVar.l(entry.getValue());
                String name2 = key.getName();
                if (name2 == null) {
                    throw new NullPointerException("Null name");
                }
                List listD2 = q.d(stackTraceElementArrL, 0);
                if (listD2 == null) {
                    throw new NullPointerException("Null frames");
                }
                if (b10 != 1) {
                    StringBuilder sb3 = new StringBuilder();
                    if (b10 == 0) {
                        sb3.append(" importance");
                    }
                    throw new IllegalStateException(AbstractC3879d.o("Missing required properties:", sb3));
                }
                thread = thread2;
                arrayList.add(new W(name2, 0, listD2));
            }
            thread2 = thread;
        }
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        U uC = q.c(hVar, 0);
        V vE = q.e();
        List listA = qVar.a();
        if (listA == null) {
            throw new NullPointerException("Null binaries");
        }
        S s3 = new S(listUnmodifiableList, uC, null, vE, listA);
        if (b8 != 1) {
            StringBuilder sb4 = new StringBuilder();
            if (b8 == 0) {
                sb4.append(" uiOrientation");
            }
            throw new IllegalStateException(AbstractC3879d.o("Missing required properties:", sb4));
        }
        o9.f39511c = new Q(s3, null, null, boolValueOf, d0E, arrayListD, i7);
        o9.f39512d = qVar.b(i7);
        P pA = o9.a();
        C4596e c4596e = (C4596e) dVar.f595d;
        B6.e eVar = (B6.e) dVar.f596e;
        ((B6.c) dVar.f593b).d(Ba.d.m(Ba.d.l(pA, c4596e, eVar), eVar), str2, true);
        try {
            B6.e eVar2 = lVar.f38245g;
            String str3 = ".ae" + j;
            eVar2.getClass();
            if (!new File((File) eVar2.f548c, str3).createNewFile()) {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not create app exception marker file.", e2);
        }
        D6.e eVar3 = this.f38234d;
        lVar.b(false, eVar3, false);
        lVar.c(new e().f38219a, Boolean.FALSE);
        return !lVar.f38240b.a() ? Tasks.forResult(null) : ((TaskCompletionSource) ((AtomicReference) eVar3.f1496i).get()).getTask().onSuccessTask(lVar.f38243e.f38555a, new C3303a(this, str2));
    }
}
