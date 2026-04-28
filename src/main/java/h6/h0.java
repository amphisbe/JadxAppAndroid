package h6;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Map;
import java.util.NavigableMap;
import java.util.SortedMap;

/* JADX INFO: loaded from: classes3.dex */
public final class h0 extends AbstractC3604b {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient g6.i f32720f;

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f32720f = (g6.i) objectInputStream.readObject();
        Map map = (Map) objectInputStream.readObject();
        this.f32740d = map;
        this.f32741e = 0;
        for (Collection collection : map.values()) {
            if (collection.isEmpty()) {
                throw new IllegalArgumentException();
            }
            this.f32741e = collection.size() + this.f32741e;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.f32720f);
        objectOutputStream.writeObject(this.f32740d);
    }

    @Override // h6.r
    public final Map c() {
        Map map = this.f32740d;
        return map instanceof NavigableMap ? new C3611h(this, (NavigableMap) this.f32740d) : map instanceof SortedMap ? new C3614k(this, (SortedMap) this.f32740d) : new C3609f(this, this.f32740d);
    }
}
