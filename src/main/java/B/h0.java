package B;

import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class h0 implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f401a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AppCompatActivity f402b;

    public h0(AppCompatActivity appCompatActivity) {
        this.f402b = appCompatActivity;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f401a.iterator();
    }
}
