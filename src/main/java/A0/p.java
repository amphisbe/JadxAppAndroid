package A0;

import B.RunnableC0324a;
import C1.G;
import F0.B;
import F0.C0464k;
import F0.C0472t;
import F0.C0473u;
import F0.M;
import F0.O;
import F0.P;
import L0.C0549v;
import L0.K;
import a0.C0692e;
import a1.C0694b;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import androidx.media3.common.Player$Listener;
import androidx.view.DispatchQueue;
import androidx.view.Lifecycle;
import c0.C1023e;
import com.facebook.C1135a;
import com.facebook.internal.L;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import mb.AbstractC3930a;
import w2.AbstractC4550a;
import y0.V;
import y0.X;
import y0.h0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f54a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f55b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f56c;

    public /* synthetic */ p(int i7, Object obj, Object obj2) {
        this.f54a = i7;
        this.f55b = obj;
        this.f56c = obj2;
    }

    private final void a() {
        J0.g gVar = (J0.g) this.f55b;
        RunnableC0324a runnableC0324a = (RunnableC0324a) this.f56c;
        synchronized (gVar.f4210a) {
            if (!gVar.f4219l) {
                long j = gVar.k - 1;
                gVar.k = j;
                if (j <= 0) {
                    if (j < 0) {
                        IllegalStateException illegalStateException = new IllegalStateException();
                        synchronized (gVar.f4210a) {
                            gVar.f4220m = illegalStateException;
                        }
                    } else {
                        gVar.a();
                        try {
                            runnableC0324a.run();
                        } catch (IllegalStateException e2) {
                            synchronized (gVar.f4210a) {
                                gVar.f4220m = e2;
                            }
                        } catch (Exception e10) {
                            IllegalStateException illegalStateException2 = new IllegalStateException(e10);
                            synchronized (gVar.f4210a) {
                                gVar.f4220m = illegalStateException2;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i7;
        long j;
        boolean z3;
        long j9 = -9223372036854775807L;
        boolean z7 = false;
        boolean z10 = true;
        z10 = true;
        switch (this.f54a) {
            case 0:
                s sVar = (s) this.f55b;
                synchronized (sVar.f62d) {
                    i7 = sVar.f59a;
                    break;
                }
                ((O0.d) this.f56c).a(i7);
                return;
            case 1:
                Runnable command = (Runnable) this.f55b;
                Intrinsics.checkNotNullParameter(command, "$command");
                G this$0 = (G) this.f56c;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                try {
                    command.run();
                    return;
                } finally {
                    this$0.a();
                }
            case 2:
                C6.d dVar = (C6.d) this.f55b;
                dVar.getClass();
                try {
                    o5.o.a().f35523d.a(((o5.i) dVar.f970h.f190b).b(l5.c.f34144c), 1);
                    break;
                } catch (Exception unused) {
                }
                ((CountDownLatch) this.f56c).countDown();
                return;
            case 3:
                ((D.b) this.f55b).h((Typeface) this.f56c);
                return;
            case 4:
                C0473u c0473u = (C0473u) this.f55b;
                F0.y yVar = (F0.y) this.f56c;
                int i9 = c0473u.f2861r - yVar.f2879c;
                c0473u.f2861r = i9;
                if (yVar.f2880d) {
                    c0473u.f2862s = yVar.f2881e;
                    c0473u.f2863t = true;
                }
                if (yVar.f2882f) {
                    c0473u.f2864u = yVar.f2883g;
                }
                if (i9 == 0) {
                    X x3 = yVar.f2878b.f2667a;
                    if (!c0473u.f2869z.f2667a.o() && x3.o()) {
                        c0473u.f2845A = -1;
                        c0473u.f2846B = 0L;
                    }
                    if (!x3.o()) {
                        List listAsList = Arrays.asList(((P) x3).f2699h);
                        b.g(listAsList.size() == c0473u.k.size());
                        for (int i10 = 0; i10 < listAsList.size(); i10++) {
                            ((C0472t) c0473u.k.get(i10)).f2844b = (X) listAsList.get(i10);
                        }
                    }
                    if (c0473u.f2863t) {
                        if (yVar.f2878b.f2668b.equals(c0473u.f2869z.f2668b) && yVar.f2878b.f2670d == c0473u.f2869z.f2683s) {
                            z10 = false;
                        }
                        if (z10) {
                            if (x3.o() || yVar.f2878b.f2668b.a()) {
                                j9 = yVar.f2878b.f2670d;
                            } else {
                                M m3 = yVar.f2878b;
                                C0549v c0549v = m3.f2668b;
                                long j10 = m3.f2670d;
                                Object obj = c0549v.f38968a;
                                V v10 = c0473u.j;
                                x3.g(obj, v10);
                                j9 = j10 + v10.f39005e;
                            }
                        }
                        j = j9;
                        z3 = z10;
                    } else {
                        j = -9223372036854775807L;
                        z3 = false;
                    }
                    c0473u.f2863t = false;
                    c0473u.L0(yVar.f2878b, 1, c0473u.f2864u, false, z3, c0473u.f2862s, j, -1);
                    return;
                }
                return;
            case 5:
                O o9 = (O) this.f56c;
                ((B) this.f55b).getClass();
                try {
                    synchronized (o9) {
                    }
                    try {
                        o9.f2684a.handleMessage(o9.f2687d, o9.f2688e);
                        return;
                    } finally {
                        o9.b(true);
                    }
                } catch (C0464k e2) {
                    b.j("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e2);
                    throw new RuntimeException(e2);
                }
            case 6:
                H0.l lVar = (H0.l) this.f55b;
                lVar.getClass();
                int i11 = A.f7a;
                lVar.f3628b.f2706a.f2714g.onAudioDecoderReleased((String) this.f56c);
                return;
            case 7:
                View view = (View) this.f55b;
                H4.e this$02 = (H4.e) this.f56c;
                if (Y4.a.b(H4.e.class)) {
                    return;
                }
                try {
                    Intrinsics.checkNotNullParameter(view, "$view");
                    Intrinsics.checkNotNullParameter(this$02, "this$0");
                    if (view instanceof EditText) {
                        this$02.b(view);
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    Y4.a.a(H4.e.class, th);
                    return;
                }
            case 8:
                List processedEvents = (List) this.f56c;
                Intrinsics.checkNotNullParameter(processedEvents, "$processedEvents");
                HashSet hashSet = I4.l.f3956a;
                Integer num = (Integer) this.f55b;
                if (K9.t.v0(hashSet, num)) {
                    return;
                }
                Intrinsics.checkNotNullParameter(processedEvents, "processedEvents");
                if (K9.t.v0(I4.l.f3957b, num)) {
                    if (I4.l.f3960e >= 5) {
                        I4.l.b().clear();
                        I4.l.f3960e = 0;
                        return;
                    } else {
                        I4.l.b().addAll(0, processedEvents);
                        I4.l.f3960e++;
                        return;
                    }
                }
                return;
            case 9:
                a();
                return;
            case 10:
                String eventName = (String) this.f55b;
                Bundle parameters = (Bundle) this.f56c;
                if (Y4.a.b(J4.c.class)) {
                    return;
                }
                try {
                    Intrinsics.checkNotNullParameter(eventName, "$eventName");
                    Intrinsics.checkNotNullParameter(parameters, "$parameters");
                    Context context = com.facebook.v.a();
                    Intrinsics.checkNotNullParameter(context, "context");
                    new com.facebook.appevents.k(context, (String) null).d(parameters, eventName);
                    return;
                } catch (Throwable th2) {
                    Y4.a.a(J4.c.class, th2);
                    return;
                }
            case 11:
                J4.l this$03 = (J4.l) this.f55b;
                J4.k indexingTask = (J4.k) this.f56c;
                if (Y4.a.b(J4.l.class)) {
                    return;
                }
                try {
                    Intrinsics.checkNotNullParameter(this$03, "this$0");
                    Intrinsics.checkNotNullParameter(indexingTask, "$indexingTask");
                    try {
                        Timer timer = this$03.f4393c;
                        if (timer != null) {
                            timer.cancel();
                        }
                        this$03.f4394d = null;
                        Timer timer2 = new Timer();
                        timer2.scheduleAtFixedRate(indexingTask, 0L, 1000L);
                        this$03.f4393c = timer2;
                        return;
                    } catch (Exception e10) {
                        Log.e(J4.l.f4390e, "Error scheduling indexing job", e10);
                        return;
                    }
                } catch (Throwable th3) {
                    Y4.a.a(J4.l.class, th3);
                    return;
                }
            case 12:
                String key = (String) this.f55b;
                J4.l this$04 = (J4.l) this.f56c;
                if (Y4.a.b(J4.l.class)) {
                    return;
                }
                try {
                    Intrinsics.checkNotNullParameter(key, "$tree");
                    Intrinsics.checkNotNullParameter(this$04, "this$0");
                    Intrinsics.checkNotNullParameter(key, "key");
                    Charset charset = AbstractC3930a.f34522a;
                    if (key == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                    byte[] bytes = key.getBytes(charset);
                    Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
                    String strX = L.x(SameMD5.TAG, bytes);
                    Date date = C1135a.f19453l;
                    C1135a c1135aU = android.support.v4.media.session.a.u();
                    if (strX == null || !Intrinsics.areEqual(strX, this$04.f4394d)) {
                        String str = J4.l.f4390e;
                        this$04.b(AbstractC4550a.d(key, c1135aU, com.facebook.v.b()), strX);
                        return;
                    }
                    return;
                } catch (Throwable th4) {
                    Y4.a.a(J4.l.class, th4);
                    return;
                }
            case 13:
                K k = (K) this.f55b;
                C0694b c0694b = k.f5069q;
                R0.B b8 = (R0.B) this.f56c;
                k.f5076x = c0694b == null ? b8 : new R0.r(-9223372036854775807L);
                k.f5077y = b8.getDurationUs();
                if (k.f5049E == -1 && b8.getDurationUs() == -9223372036854775807L) {
                    z7 = true;
                }
                k.f5078z = z7;
                k.f5045A = z7 ? 7 : 1;
                k.f5061g.q(k.f5077y, b8.isSeekable(), k.f5078z);
                if (k.f5073u) {
                    return;
                }
                k.k();
                return;
            case 14:
                M4.g this$05 = (M4.g) this.f55b;
                H4.a queryPurchaseHistoryRunnable = (H4.a) this.f56c;
                if (Y4.a.b(M4.g.class)) {
                    return;
                }
                try {
                    Intrinsics.checkNotNullParameter(this$05, "this$0");
                    Intrinsics.checkNotNullParameter(queryPurchaseHistoryRunnable, "$queryPurchaseHistoryRunnable");
                    this$05.d(new ArrayList(this$05.f5670r), queryPurchaseHistoryRunnable);
                    return;
                } catch (Throwable th5) {
                    Y4.a.a(M4.g.class, th5);
                    return;
                }
            case 15:
                H0.l lVar2 = (H0.l) this.f55b;
                lVar2.getClass();
                int i12 = A.f7a;
                F0.V v11 = lVar2.f3628b.f2706a;
                h0 h0Var = (h0) this.f56c;
                v11.f2731z = h0Var;
                v11.f2714g.onVideoSizeChanged(h0Var);
                Iterator it = v11.f2713f.iterator();
                while (it.hasNext()) {
                    ((Player$Listener) it.next()).onVideoSizeChanged(h0Var);
                }
                return;
            case 16:
                H0.l lVar3 = (H0.l) this.f55b;
                lVar3.getClass();
                int i13 = A.f7a;
                lVar3.f3628b.f2706a.f2714g.onVideoCodecError((Exception) this.f56c);
                return;
            case 17:
                H0.l lVar4 = (H0.l) this.f55b;
                lVar4.getClass();
                int i14 = A.f7a;
                lVar4.f3628b.f2706a.f2714g.onVideoDecoderReleased((String) this.f56c);
                return;
            case 18:
                String applicationId = (String) this.f55b;
                com.facebook.appevents.e event = (com.facebook.appevents.e) this.f56c;
                if (Y4.a.b(Q4.b.class)) {
                    return;
                }
                try {
                    Intrinsics.checkNotNullParameter(applicationId, "$applicationId");
                    Intrinsics.checkNotNullParameter(event, "$event");
                    List appEvents = Yb.l.X(event);
                    if (Y4.a.b(Q4.g.class)) {
                        return;
                    }
                    try {
                        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
                        Intrinsics.checkNotNullParameter(appEvents, "appEvents");
                        Q4.g.f6701a.b(Q4.d.CUSTOM_APP_EVENTS, applicationId, appEvents);
                        return;
                    } catch (Throwable th6) {
                        Y4.a.a(Q4.g.class, th6);
                        return;
                    }
                } catch (Throwable th7) {
                    Y4.a.a(Q4.b.class, th7);
                    return;
                }
            case 19:
                Lifecycle lifecycle = (Lifecycle) this.f55b;
                Intrinsics.checkNotNullParameter(lifecycle, "$lifecycle");
                S3.f this$06 = (S3.f) this.f56c;
                Intrinsics.checkNotNullParameter(this$06, "this$0");
                lifecycle.addObserver(new S3.e(lifecycle, lifecycle, this$06));
                return;
            case 20:
                String queriedEvent = (String) this.f55b;
                Intrinsics.checkNotNullParameter(queriedEvent, "$queriedEvent");
                String buttonText = (String) this.f56c;
                Intrinsics.checkNotNullParameter(buttonText, "$buttonText");
                HashSet hashSet2 = S4.g.f7306e;
                S4.a.j(queriedEvent, buttonText, new float[0]);
                return;
            case 21:
                T.f callback = (T.f) this.f55b;
                Intrinsics.checkNotNullParameter(callback, "$callback");
                Exception e11 = (Exception) this.f56c;
                Intrinsics.checkNotNullParameter(e11, "$e");
                String message = e11.getMessage();
                Intrinsics.checkNotNullParameter("android.credentials.ClearCredentialStateException.TYPE_UNKNOWN", "type");
                ((T.d) callback).a(new H0.o(message != null ? message.toString() : null));
                return;
            case 22:
                T.f callback2 = (T.f) this.f55b;
                Intrinsics.checkNotNullParameter(callback2, "$callback");
                Object exception = this.f56c;
                Intrinsics.checkNotNullParameter(exception, "$exception");
                ((T.d) callback2).a(exception);
                return;
            case 23:
                C0692e this$07 = (C0692e) this.f55b;
                Intrinsics.checkNotNullParameter(this$07, "this$0");
                T.m response = (T.m) this.f56c;
                Intrinsics.checkNotNullParameter(response, "$response");
                ((T.d) this$07.f()).b(response);
                return;
            case 24:
                C0692e this$08 = (C0692e) this.f55b;
                Intrinsics.checkNotNullParameter(this$08, "this$0");
                Ref.ObjectRef exception2 = (Ref.ObjectRef) this.f56c;
                Intrinsics.checkNotNullParameter(exception2, "$exception");
                ((T.d) this$08.f()).a(exception2.element);
                return;
            case 25:
                C0692e this$09 = (C0692e) this.f55b;
                Intrinsics.checkNotNullParameter(this$09, "this$0");
                U.a e12 = (U.a) this.f56c;
                Intrinsics.checkNotNullParameter(e12, "$e");
                ((T.d) this$09.f()).a(e12);
                return;
            case 26:
                DispatchQueue.dispatchAndEnqueue$lambda$2$lambda$1((DispatchQueue) this.f55b, (Runnable) this.f56c);
                return;
            case 27:
                C1023e this$010 = (C1023e) this.f55b;
                Intrinsics.checkNotNullParameter(this$010, "this$0");
                T.m response2 = (T.m) this.f56c;
                Intrinsics.checkNotNullParameter(response2, "$response");
                ((T.d) this$010.g()).b(response2);
                return;
            case 28:
                C1023e this$011 = (C1023e) this.f55b;
                Intrinsics.checkNotNullParameter(this$011, "this$0");
                Ref.ObjectRef exception3 = (Ref.ObjectRef) this.f56c;
                Intrinsics.checkNotNullParameter(exception3, "$exception");
                ((T.d) this$011.g()).a(exception3.element);
                return;
            default:
                C1023e this$012 = (C1023e) this.f55b;
                Intrinsics.checkNotNullParameter(this$012, "this$0");
                U.a e13 = (U.a) this.f56c;
                Intrinsics.checkNotNullParameter(e13, "$e");
                ((T.d) this$012.g()).a(e13);
                return;
        }
    }
}
