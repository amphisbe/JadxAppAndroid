package h6;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: renamed from: h6.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3615l extends C3610g implements SortedSet {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f32725d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3615l(h0 h0Var, SortedMap sortedMap) {
        super(h0Var, sortedMap);
        this.f32725d = h0Var;
    }

    public SortedMap b() {
        return (SortedMap) this.f32716b;
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return b().comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        return b().firstKey();
    }

    public SortedSet headSet(Object obj) {
        return new C3615l(this.f32725d, b().headMap(obj));
    }

    @Override // java.util.SortedSet
    public final Object last() {
        return b().lastKey();
    }

    public SortedSet subSet(Object obj, Object obj2) {
        return new C3615l(this.f32725d, b().subMap(obj, obj2));
    }

    public SortedSet tailSet(Object obj) {
        return new C3615l(this.f32725d, b().tailMap(obj));
    }
}
