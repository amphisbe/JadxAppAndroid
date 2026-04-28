package h6;

import java.util.Map;

/* JADX INFO: renamed from: h6.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3604b extends AbstractC3618o {
    private static final long serialVersionUID = 6588350623831699109L;

    @Override // h6.r
    public final Map a() {
        Map map = this.f32755c;
        if (map != null) {
            return map;
        }
        Map mapC = c();
        this.f32755c = mapC;
        return mapC;
    }
}
