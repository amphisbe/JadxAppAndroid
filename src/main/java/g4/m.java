package g4;

import com.bytedance.sdk.shortplay.api.PSSDK;
import com.example.shortsky.model.VideoModel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class m {
    public static p a(VideoModel model, int i7, boolean z3, boolean z7, int i9, PSSDK.ShortPlayDetailPageListener listener) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(listener, "listener");
        p pVar = new p();
        com.bumptech.glide.d.B0(pVar, new J9.j("model", model), new J9.j("startIndex", Integer.valueOf(i7)), new J9.j("playSingleItem", Boolean.valueOf(z3)), new J9.j("showPlayIc", Boolean.valueOf(z7)), new J9.j("subtitleBottom", Integer.valueOf(i9)));
        Intrinsics.checkNotNullParameter(listener, "listener");
        pVar.f32302M = listener;
        return pVar;
    }
}
