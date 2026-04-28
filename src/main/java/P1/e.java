package P1;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CopyOnWriteArrayList f6279a;

    public static void a(List list) {
        Iterator it = list.iterator();
        if (it.hasNext()) {
            throw com.mbridge.msdk.video.bt.component.e.e(it);
        }
    }
}
