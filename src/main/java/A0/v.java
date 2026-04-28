package A0;

import android.os.Message;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Message f71a;

    public final void a() {
        this.f71a = null;
        ArrayList arrayList = w.f72b;
        synchronized (arrayList) {
            if (arrayList.size() < 50) {
                arrayList.add(this);
            }
        }
    }

    public final void b() {
        Message message = this.f71a;
        message.getClass();
        message.sendToTarget();
        a();
    }
}
