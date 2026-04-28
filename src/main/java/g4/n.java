package g4;

import androidx.fragment.app.Fragment;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.example.shortsky.model.VideoModel;
import com.ss.texturerender.TextureRenderKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends P1.j {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final p f32288r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f32289s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final VideoModel f32290t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f32291u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f32292v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final PSSDK.ShortPlayDetailPageListener f32293w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p fragment, int i7, VideoModel model, boolean z3, int i9, PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(model, "model");
        this.f32288r = fragment;
        this.f32289s = i7;
        this.f32290t = model;
        this.f32291u = z3;
        this.f32292v = i9;
        this.f32293w = shortPlayDetailPageListener;
    }

    @Override // P1.j
    public final Fragment c(int i7) {
        l.f32274T.getClass();
        VideoModel model = this.f32290t;
        Intrinsics.checkNotNullParameter(model, "model");
        l lVar = new l();
        com.bumptech.glide.d.B0(lVar, new J9.j("model", model), new J9.j(TextureRenderKeys.KEY_IS_INDEX, Integer.valueOf(i7 + 1)), new J9.j("showPlayIc", Boolean.valueOf(this.f32291u)), new J9.j("subtitleBottom", Integer.valueOf(this.f32292v)));
        lVar.f32280L = this.f32293w;
        return lVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f32289s;
    }
}
