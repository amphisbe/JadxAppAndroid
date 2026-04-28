package C0;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
import y0.InterfaceC4647i;

/* JADX INFO: loaded from: classes.dex */
public interface j extends InterfaceC4647i {
    long a(m mVar);

    void b(E e2);

    void close();

    default Map getResponseHeaders() {
        return Collections.emptyMap();
    }

    Uri getUri();
}
