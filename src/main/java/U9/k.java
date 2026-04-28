package U9;

import K9.C0527k;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes4.dex */
public final class k implements Iterator, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f7868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0527k f7870c;

    public k(C0527k c0527k) {
        this.f7870c = c0527k;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() throws IOException {
        if (this.f7868a == null && !this.f7869b) {
            String line = ((BufferedReader) this.f7870c.f4880b).readLine();
            this.f7868a = line;
            if (line == null) {
                this.f7869b = true;
            }
        }
        return this.f7868a != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        String str = this.f7868a;
        this.f7868a = null;
        Intrinsics.checkNotNull(str);
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
