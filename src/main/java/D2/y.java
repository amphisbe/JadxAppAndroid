package D2;

import android.content.Context;
import com.facebook.internal.AbstractC3003j;
import com.facebook.internal.C2996c;
import java.util.HashMap;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f1396a;

    public y(int i7) {
        switch (i7) {
            case 1:
                this.f1396a = new HashMap();
                break;
            case 2:
                this.f1396a = new HashMap();
                break;
            default:
                this.f1396a = new HashMap();
                new HashMap();
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0024 A[Catch: all -> 0x0050, TryCatch #0 {, blocks: (B:3:0x0001, B:11:0x001a, B:12:0x001e, B:14:0x0024, B:16:0x0036, B:17:0x0040, B:19:0x0046, B:10:0x0017, B:7:0x0009), top: B:27:0x0001, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void a(com.facebook.appevents.r r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            boolean r0 = Y4.a.b(r4)     // Catch: java.lang.Throwable -> L50
            r1 = 0
            if (r0 == 0) goto L9
            goto L1a
        L9:
            java.util.HashMap r0 = r4.f19544a     // Catch: java.lang.Throwable -> L16
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L16
            java.lang.String r2 = "events.entries"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)     // Catch: java.lang.Throwable -> L16
            r1 = r0
            goto L1a
        L16:
            r0 = move-exception
            Y4.a.a(r4, r0)     // Catch: java.lang.Throwable -> L50
        L1a:
            java.util.Iterator r4 = r1.iterator()     // Catch: java.lang.Throwable -> L50
        L1e:
            boolean r0 = r4.hasNext()     // Catch: java.lang.Throwable -> L50
            if (r0 == 0) goto L52
            java.lang.Object r0 = r4.next()     // Catch: java.lang.Throwable -> L50
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L50
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> L50
            com.facebook.appevents.b r1 = (com.facebook.appevents.b) r1     // Catch: java.lang.Throwable -> L50
            com.facebook.appevents.s r1 = r3.d(r1)     // Catch: java.lang.Throwable -> L50
            if (r1 == 0) goto L1e
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L50
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> L50
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L50
        L40:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Throwable -> L50
            if (r2 == 0) goto L1e
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> L50
            com.facebook.appevents.e r2 = (com.facebook.appevents.e) r2     // Catch: java.lang.Throwable -> L50
            r1.a(r2)     // Catch: java.lang.Throwable -> L50
            goto L40
        L50:
            r4 = move-exception
            goto L54
        L52:
            monitor-exit(r3)
            return
        L54:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L50
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: D2.y.a(com.facebook.appevents.r):void");
    }

    public synchronized com.facebook.appevents.s b(com.facebook.appevents.b accessTokenAppIdPair) {
        Intrinsics.checkNotNullParameter(accessTokenAppIdPair, "accessTokenAppIdPair");
        return (com.facebook.appevents.s) this.f1396a.get(accessTokenAppIdPair);
    }

    public synchronized int c() {
        int i7;
        int size;
        i7 = 0;
        for (com.facebook.appevents.s sVar : this.f1396a.values()) {
            synchronized (sVar) {
                if (!Y4.a.b(sVar)) {
                    try {
                        size = sVar.f19547c.size();
                    } catch (Throwable th) {
                        Y4.a.a(sVar, th);
                        size = 0;
                    }
                }
                size = 0;
            }
            i7 += size;
        }
        return i7;
    }

    public synchronized com.facebook.appevents.s d(com.facebook.appevents.b bVar) {
        Context contextA;
        C2996c c2996cB;
        com.facebook.appevents.s sVar = (com.facebook.appevents.s) this.f1396a.get(bVar);
        if (sVar == null && (c2996cB = AbstractC3003j.b((contextA = com.facebook.v.a()))) != null) {
            sVar = new com.facebook.appevents.s(c2996cB, com.bumptech.glide.d.w(contextA));
        }
        if (sVar == null) {
            return null;
        }
        this.f1396a.put(bVar, sVar);
        return sVar;
    }

    public synchronized Set e() {
        Set setKeySet;
        setKeySet = this.f1396a.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "stateMap.keys");
        return setKeySet;
    }
}
