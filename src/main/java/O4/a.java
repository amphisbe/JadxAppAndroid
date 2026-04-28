package O4;

import F0.V;
import G0.w;
import android.content.Context;
import androidx.media3.common.Player$Listener;
import com.applovin.impl.w4;
import com.facebook.internal.A;
import com.facebook.v;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f6119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f6121d;

    public /* synthetic */ a(Context context, String str, long j) {
        this.f6118a = 0;
        this.f6119b = j;
        this.f6120c = str;
        this.f6121d = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m mVar;
        switch (this.f6118a) {
            case 0:
                long j = this.f6119b;
                String activityName = (String) this.f6120c;
                Context appContext = (Context) this.f6121d;
                Intrinsics.checkNotNullParameter(activityName, "$activityName");
                m mVar2 = d.f6130f;
                Long l9 = mVar2 == null ? null : mVar2.f6148b;
                if (d.f6130f == null) {
                    d.f6130f = new m(Long.valueOf(j), null);
                    String str = d.f6132h;
                    Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
                    n.b(appContext, activityName, str);
                } else if (l9 != null) {
                    long jLongValue = j - l9.longValue();
                    String str2 = d.f6125a;
                    A a3 = A.f19612a;
                    if (jLongValue > (A.b(v.b()) == null ? 60 : r4.f19753b) * 1000) {
                        n.d(activityName, d.f6130f, d.f6132h);
                        String str3 = d.f6132h;
                        Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
                        n.b(appContext, activityName, str3);
                        d.f6130f = new m(Long.valueOf(j), null);
                    } else if (jLongValue > 1000 && (mVar = d.f6130f) != null) {
                        mVar.f6150d++;
                    }
                }
                m mVar3 = d.f6130f;
                if (mVar3 != null) {
                    mVar3.f6148b = Long.valueOf(j);
                }
                m mVar4 = d.f6130f;
                if (mVar4 != null) {
                    mVar4.a();
                    break;
                }
                break;
            case 1:
                H0.l lVar = (H0.l) this.f6120c;
                lVar.getClass();
                int i7 = A0.A.f7a;
                V v10 = lVar.f3628b.f2706a;
                w wVar = v10.f2714g;
                Object obj = this.f6121d;
                wVar.onRenderedFirstFrame(obj, this.f6119b);
                if (v10.f2720o == obj) {
                    Iterator it = v10.f2713f.iterator();
                    while (it.hasNext()) {
                        ((Player$Listener) it.next()).onRenderedFirstFrame();
                    }
                }
                break;
            default:
                ((w4) this.f6120c).a((Thread) this.f6121d, this.f6119b);
                break;
        }
    }

    public /* synthetic */ a(Object obj, Object obj2, long j, int i7) {
        this.f6118a = i7;
        this.f6120c = obj;
        this.f6121d = obj2;
        this.f6119b = j;
    }
}
