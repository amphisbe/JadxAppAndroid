package Fb;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class v implements Ab.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f3128a = new v();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Cb.h f3129b = T8.a.f("kotlinx.serialization.json.JsonNull", Cb.l.f1094d, new Cb.g[0], Cb.k.f1092e);

    @Override // Ab.c
    public final Object deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Yb.l.G(decoder);
        if (!decoder.B()) {
            return u.f3127a;
        }
        Intrinsics.checkNotNullParameter("Expected 'null' literal", PglCryptUtils.KEY_MESSAGE);
        Intrinsics.checkNotNullParameter("Expected 'null' literal", PglCryptUtils.KEY_MESSAGE);
        throw new Gb.h("Expected 'null' literal");
    }

    @Override // Ab.c
    public final Cb.g getDescriptor() {
        return f3129b;
    }

    @Override // Ab.c
    public final void serialize(Db.d encoder, Object obj) {
        u value = (u) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        Yb.l.H(encoder);
        encoder.s();
    }
}
