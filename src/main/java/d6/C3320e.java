package d6;

import com.google.android.material.internal.CheckableImageButton;
import y6.u0;

/* JADX INFO: renamed from: d6.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3320e extends n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f31057e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3320e(m mVar, int i7) {
        super(mVar);
        this.f31057e = i7;
    }

    @Override // d6.n
    public void r() {
        switch (this.f31057e) {
            case 0:
                m mVar = this.f31099b;
                mVar.f31090o = null;
                CheckableImageButton checkableImageButton = mVar.f31084g;
                checkableImageButton.setOnLongClickListener(null);
                u0.G(checkableImageButton, null);
                break;
        }
    }
}
