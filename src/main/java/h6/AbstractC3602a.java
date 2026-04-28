package h6;

import java.util.NoSuchElementException;
import t.AbstractC4428f;

/* JADX INFO: renamed from: h6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3602a extends B0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32691a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f32692b;

    public abstract Object a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i7 = this.f32691a;
        if (i7 == 4) {
            throw new IllegalStateException();
        }
        int iD = AbstractC4428f.d(i7);
        if (iD == 0) {
            return true;
        }
        if (iD == 2) {
            return false;
        }
        this.f32691a = 4;
        this.f32692b = a();
        if (this.f32691a == 3) {
            return false;
        }
        this.f32691a = 1;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f32691a = 2;
        Object obj = this.f32692b;
        this.f32692b = null;
        return obj;
    }
}
