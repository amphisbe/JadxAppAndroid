package N6;

import I.q;
import android.content.Context;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements f, g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f5952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f5953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O6.b f5954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f5955d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f5956e;

    public d(Context context, String str, Set set, O6.b bVar, Executor executor) {
        this.f5952a = new b(0, context, str);
        this.f5955d = set;
        this.f5956e = executor;
        this.f5954c = bVar;
        this.f5953b = context;
    }

    public final Task a() {
        if (!q.a(this.f5953b)) {
            return Tasks.forResult("");
        }
        return Tasks.call(this.f5956e, new c(this, 0));
    }

    public final void b() {
        if (this.f5955d.size() <= 0) {
            Tasks.forResult(null);
        } else if (!q.a(this.f5953b)) {
            Tasks.forResult(null);
        } else {
            Tasks.call(this.f5956e, new c(this, 1));
        }
    }
}
