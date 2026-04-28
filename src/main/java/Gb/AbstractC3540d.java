package gb;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: renamed from: gb.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC3540d implements Iterable, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC3537a f32414a;

    public final boolean isEmpty() {
        return this.f32414a.b() == 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f32414a.iterator();
    }
}
