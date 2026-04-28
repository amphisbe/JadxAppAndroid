package Y1;

import android.content.Context;
import android.net.ConnectivityManager;
import androidx.work.r;
import d2.InterfaceC3299a;

/* JADX INFO: loaded from: classes.dex */
public final class f extends d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f8611i = r.e("NetworkStateTracker");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ConnectivityManager f8612g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e f8613h;

    public f(Context context, InterfaceC3299a interfaceC3299a) {
        super(context, interfaceC3299a);
        this.f8612g = (ConnectivityManager) this.f8605b.getSystemService("connectivity");
        this.f8613h = new e(this, 0);
    }

    @Override // Y1.d
    public final Object a() {
        return f();
    }

    @Override // Y1.d
    public final void d() {
        String str = f8611i;
        try {
            r.c().a(str, "Registering network callback", new Throwable[0]);
            this.f8612g.registerDefaultNetworkCallback(this.f8613h);
        } catch (IllegalArgumentException | SecurityException e2) {
            r.c().b(str, "Received exception while registering network callback", e2);
        }
    }

    @Override // Y1.d
    public final void e() {
        String str = f8611i;
        try {
            r.c().a(str, "Unregistering network callback", new Throwable[0]);
            this.f8612g.unregisterNetworkCallback(this.f8613h);
        } catch (IllegalArgumentException | SecurityException e2) {
            r.c().b(str, "Received exception while unregistering network callback", e2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final W1.a f() {
        /*
            r9 = this;
            android.net.ConnectivityManager r0 = r9.f8612g
            android.net.NetworkInfo r1 = r0.getActiveNetworkInfo()
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L12
            boolean r4 = r1.isConnected()
            if (r4 == 0) goto L12
            r4 = r3
            goto L13
        L12:
            r4 = r2
        L13:
            android.net.Network r5 = r0.getActiveNetwork()     // Catch: java.lang.SecurityException -> L27
            android.net.NetworkCapabilities r5 = r0.getNetworkCapabilities(r5)     // Catch: java.lang.SecurityException -> L27
            if (r5 == 0) goto L37
            r6 = 16
            boolean r5 = r5.hasCapability(r6)     // Catch: java.lang.SecurityException -> L27
            if (r5 == 0) goto L37
            r5 = r3
            goto L38
        L27:
            r5 = move-exception
            androidx.work.r r6 = androidx.work.r.c()
            java.lang.Throwable[] r7 = new java.lang.Throwable[r3]
            r7[r2] = r5
            java.lang.String r5 = Y1.f.f8611i
            java.lang.String r8 = "Unable to validate active network"
            r6.b(r5, r8, r7)
        L37:
            r5 = r2
        L38:
            boolean r0 = r0.isActiveNetworkMetered()
            if (r1 == 0) goto L45
            boolean r1 = r1.isRoaming()
            if (r1 != 0) goto L45
            r2 = r3
        L45:
            W1.a r1 = new W1.a
            r1.<init>()
            r1.f8077a = r4
            r1.f8078b = r5
            r1.f8079c = r0
            r1.f8080d = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Y1.f.f():W1.a");
    }
}
