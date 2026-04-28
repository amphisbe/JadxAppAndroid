package f4;

import androidx.fragment.app.AbstractC0766i0;
import androidx.fragment.app.Fragment;
import com.bytedance.sdk.shortplay.api.ShortPlayFragment;
import com.example.shortsky.modules.drama.DramaPlayActivity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: f4.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3458i extends com.facebook.appevents.n {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f31872f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f31873g;

    public /* synthetic */ C3458i(Object obj, int i7) {
        this.f31872f = i7;
        this.f31873g = obj;
    }

    @Override // com.facebook.appevents.n
    public final void s(AbstractC0766i0 fm, Fragment f5, androidx.fragment.app.N context) {
        switch (this.f31872f) {
            case 0:
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f5, "f");
                Intrinsics.checkNotNullParameter(context, "context");
                ShortPlayFragment shortPlayFragment = ((DramaPlayActivity) this.f31873g).j;
                break;
            default:
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f5, "f");
                Intrinsics.checkNotNullParameter(context, "context");
                ShortPlayFragment shortPlayFragment2 = ((C3440F) this.f31873g).f31807K;
                break;
        }
    }

    @Override // com.facebook.appevents.n
    public final void t(AbstractC0766i0 fm, Fragment f5) {
        switch (this.f31872f) {
            case 0:
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f5, "f");
                ShortPlayFragment shortPlayFragment = ((DramaPlayActivity) this.f31873g).j;
                break;
            default:
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f5, "f");
                ShortPlayFragment shortPlayFragment2 = ((C3440F) this.f31873g).f31807K;
                break;
        }
    }
}
