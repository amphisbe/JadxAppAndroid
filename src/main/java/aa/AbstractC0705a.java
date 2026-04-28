package aa;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: renamed from: aa.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0705a implements Iterable, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char f9119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char f9120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9121c = 1;

    public AbstractC0705a(char c5, char c8) {
        this.f9119a = c5;
        this.f9120b = (char) I4.d.l(c5, c8, 1);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0706b(this.f9119a, this.f9120b, this.f9121c);
    }
}
