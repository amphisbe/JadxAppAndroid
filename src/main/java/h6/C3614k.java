package h6;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: renamed from: h6.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3614k extends C3609f implements SortedMap {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SortedSet f32723e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f32724f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3614k(h0 h0Var, SortedMap sortedMap) {
        super(h0Var, sortedMap);
        this.f32724f = h0Var;
    }

    public SortedSet b() {
        return new C3615l(this.f32724f, e());
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return e().comparator();
    }

    @Override // h6.C3609f, java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public SortedSet keySet() {
        SortedSet sortedSet = this.f32723e;
        if (sortedSet != null) {
            return sortedSet;
        }
        SortedSet sortedSetB = b();
        this.f32723e = sortedSetB;
        return sortedSetB;
    }

    public SortedMap e() {
        return (SortedMap) this.f32713c;
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return e().firstKey();
    }

    public SortedMap headMap(Object obj) {
        return new C3614k(this.f32724f, e().headMap(obj));
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return e().lastKey();
    }

    public SortedMap subMap(Object obj, Object obj2) {
        return new C3614k(this.f32724f, e().subMap(obj, obj2));
    }

    public SortedMap tailMap(Object obj) {
        return new C3614k(this.f32724f, e().tailMap(obj));
    }
}
