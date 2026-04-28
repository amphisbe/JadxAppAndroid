package h6;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final class G extends AbstractC3619p implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f32663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f32664b;

    public G(Object obj, Object obj2) {
        this.f32663a = obj;
        this.f32664b = obj2;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f32663a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f32664b;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
