package X6;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.util.Log;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;

/* JADX INFO: loaded from: classes3.dex */
public final class U extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f8384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f8385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f8386c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U(Looper looper) {
        super(looper);
        Intrinsics.checkNotNullParameter(looper, "looper");
        this.f8386c = new ArrayList();
    }

    public final void a(Messenger messenger) {
        F f5 = null;
        if (this.f8384a) {
            Object objB = U8.b.s().b(N.class);
            Intrinsics.checkNotNullExpressionValue(objB, "Firebase.app[SessionGenerator::class.java]");
            F f10 = ((N) objB).f8370e;
            if (f10 != null) {
                f5 = f10;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("currentSession");
            }
            c(messenger, f5.f8337a);
            return;
        }
        Object objB2 = U8.b.s().b(InterfaceC0657u.class);
        Intrinsics.checkNotNullExpressionValue(objB2, "Firebase.app[SessionDatastore::class.java]");
        C0651n c0651n = (C0651n) ((E) ((InterfaceC0657u) objB2)).f8335c.get();
        String str = c0651n != null ? c0651n.f8454a : null;
        Log.d("SessionLifecycleService", "App has not yet foregrounded. Using previously stored session.");
        if (str != null) {
            c(messenger, str);
        }
    }

    public final void b() {
        Object objB = U8.b.s().b(N.class);
        Intrinsics.checkNotNullExpressionValue(objB, "Firebase.app[SessionGenerator::class.java]");
        N n10 = (N) objB;
        int i7 = n10.f8369d + 1;
        n10.f8369d = i7;
        String strA = i7 == 0 ? n10.f8368c : n10.a();
        int i9 = n10.f8369d;
        n10.f8366a.getClass();
        n10.f8370e = new F(strA, n10.f8368c, i9, 1000 * System.currentTimeMillis());
        Log.d("SessionLifecycleService", "Generated new session.");
        Log.d("SessionLifecycleService", "Broadcasting new session");
        Object objB2 = U8.b.s().b(I.class);
        Intrinsics.checkNotNullExpressionValue(objB2, "Firebase.app[SessionFirelogPublisher::class.java]");
        I i10 = (I) objB2;
        Object objB3 = U8.b.s().b(N.class);
        Intrinsics.checkNotNullExpressionValue(objB3, "Firebase.app[SessionGenerator::class.java]");
        F sessionDetails = ((N) objB3).f8370e;
        if (sessionDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentSession");
            sessionDetails = null;
        }
        L l9 = (L) i10;
        l9.getClass();
        Intrinsics.checkNotNullParameter(sessionDetails, "sessionDetails");
        AbstractC4133C.w(AbstractC4133C.b(l9.f8364e), null, null, new J(l9, sessionDetails, null), 3);
        for (Messenger it : new ArrayList(this.f8386c)) {
            Intrinsics.checkNotNullExpressionValue(it, "it");
            a(it);
        }
        Object objB4 = U8.b.s().b(InterfaceC0657u.class);
        Intrinsics.checkNotNullExpressionValue(objB4, "Firebase.app[SessionDatastore::class.java]");
        InterfaceC0657u interfaceC0657u = (InterfaceC0657u) objB4;
        Object objB5 = U8.b.s().b(N.class);
        Intrinsics.checkNotNullExpressionValue(objB5, "Firebase.app[SessionGenerator::class.java]");
        F f5 = ((N) objB5).f8370e;
        if (f5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentSession");
            f5 = null;
        }
        String sessionId = f5.f8337a;
        E e2 = (E) interfaceC0657u;
        e2.getClass();
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        AbstractC4133C.w(AbstractC4133C.b(e2.f8334b), null, null, new D(e2, sessionId, null), 3);
    }

    public final void c(Messenger messenger, String str) {
        try {
            Bundle bundle = new Bundle();
            bundle.putString("SessionUpdateExtra", str);
            Message messageObtain = Message.obtain(null, 3, 0, 0);
            messageObtain.setData(bundle);
            messenger.send(messageObtain);
        } catch (DeadObjectException unused) {
            Log.d("SessionLifecycleService", "Removing dead client from list: " + messenger);
            this.f8386c.remove(messenger);
        } catch (Exception e2) {
            Log.w("SessionLifecycleService", "Unable to push new session to " + messenger + '.', e2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0160  */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void handleMessage(android.os.Message r11) {
        /*
            Method dump skipped, instruction units count: 385
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: X6.U.handleMessage(android.os.Message):void");
    }
}
