package Gb;

import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class s extends o {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f3450g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3451h;

    @Override // Gb.o
    public final Fb.j K() {
        return new Fb.w((LinkedHashMap) this.f3439f);
    }

    @Override // Gb.o
    public final void N(Fb.j element, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(element, "element");
        if (!this.f3451h) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.f3439f;
            String str = this.f3450g;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException(ITTVideoEngineEventSource.KEY_TAG);
                str = null;
            }
            linkedHashMap.put(str, element);
            this.f3451h = true;
            return;
        }
        if (element instanceof Fb.z) {
            this.f3450g = ((Fb.z) element).b();
            this.f3451h = false;
        } else {
            if (element instanceof Fb.w) {
                throw l.b(Fb.y.f3135b);
            }
            if (!(element instanceof Fb.c)) {
                throw new A0.f();
            }
            throw l.b(Fb.e.f3089b);
        }
    }
}
