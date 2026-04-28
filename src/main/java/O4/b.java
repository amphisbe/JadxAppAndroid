package O4;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import com.facebook.L;
import com.facebook.internal.A;
import com.facebook.internal.x;
import com.facebook.v;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f6123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f6124c;

    public /* synthetic */ b(long j, String str, int i7) {
        this.f6122a = i7;
        this.f6123b = j;
        this.f6124c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i7 = 1;
        switch (this.f6122a) {
            case 0:
                long j = this.f6123b;
                String activityName = this.f6124c;
                Intrinsics.checkNotNullParameter(activityName, "$activityName");
                if (d.f6130f == null) {
                    d.f6130f = new m(Long.valueOf(j), null);
                }
                m mVar = d.f6130f;
                if (mVar != null) {
                    mVar.f6148b = Long.valueOf(j);
                }
                if (d.f6129e.get() <= 0) {
                    b bVar = new b(j, activityName, i7);
                    synchronized (d.f6128d) {
                        ScheduledExecutorService scheduledExecutorService = d.f6126b;
                        A a3 = A.f19612a;
                        d.f6127c = scheduledExecutorService.schedule(bVar, A.b(v.b()) == null ? 60 : r8.f19753b, TimeUnit.SECONDS);
                    }
                }
                long j9 = d.f6133i;
                long j10 = j9 > 0 ? (j - j9) / ((long) 1000) : 0L;
                Z6.a aVar = h.f6138a;
                Context contextA = v.a();
                x xVarH = A.h(v.b(), false);
                if (xVarH != null && xVarH.f19755d && j10 > 0) {
                    com.facebook.appevents.k loggerImpl = new com.facebook.appevents.k(contextA, (String) null);
                    Intrinsics.checkNotNullParameter(loggerImpl, "loggerImpl");
                    Bundle bundle = new Bundle(1);
                    bundle.putCharSequence("fb_aa_time_spent_view_name", activityName);
                    double d9 = j10;
                    if (L.c() && !Y4.a.b(loggerImpl)) {
                        try {
                            loggerImpl.e("fb_aa_time_spent_on_view", Double.valueOf(d9), bundle, false, d.b());
                        } catch (Throwable th) {
                            Y4.a.a(loggerImpl, th);
                        }
                    }
                    break;
                }
                m mVar2 = d.f6130f;
                if (mVar2 == null) {
                    return;
                }
                mVar2.a();
                return;
            default:
                long j11 = this.f6123b;
                String activityName2 = this.f6124c;
                Intrinsics.checkNotNullParameter(activityName2, "$activityName");
                if (d.f6130f == null) {
                    d.f6130f = new m(Long.valueOf(j11), null);
                }
                if (d.f6129e.get() <= 0) {
                    n.d(activityName2, d.f6130f, d.f6132h);
                    SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(v.a()).edit();
                    editorEdit.remove("com.facebook.appevents.SessionInfo.sessionStartTime");
                    editorEdit.remove("com.facebook.appevents.SessionInfo.sessionEndTime");
                    editorEdit.remove("com.facebook.appevents.SessionInfo.interruptionCount");
                    editorEdit.remove("com.facebook.appevents.SessionInfo.sessionId");
                    editorEdit.apply();
                    SharedPreferences.Editor editorEdit2 = PreferenceManager.getDefaultSharedPreferences(v.a()).edit();
                    editorEdit2.remove("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage");
                    editorEdit2.remove("com.facebook.appevents.SourceApplicationInfo.openedByApplink");
                    editorEdit2.apply();
                    d.f6130f = null;
                }
                synchronized (d.f6128d) {
                    d.f6127c = null;
                }
                return;
        }
    }
}
