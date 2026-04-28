package h6;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: h6.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3618o extends r implements Serializable {
    private static final long serialVersionUID = 2447537837011683357L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient Map f32740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient int f32741e;

    public final void d() {
        Iterator it = this.f32740d.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        this.f32740d.clear();
        this.f32741e = 0;
    }
}
