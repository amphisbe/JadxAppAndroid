package h6;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public final class c0 extends B0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f32702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f32703b;

    public c0(Object obj) {
        this.f32703b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f32702a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f32702a) {
            throw new NoSuchElementException();
        }
        this.f32702a = true;
        return this.f32703b;
    }
}
