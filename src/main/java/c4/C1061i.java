package c4;

import b4.AbstractC0940s;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeTextView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c4.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1061i extends S3.d {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final /* synthetic */ int f12093D = 0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final boolean f12094A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final boolean f12095B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final String f12096C;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final String f12097y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final String f12098z;

    public C1061i(String version, String content, boolean z3, boolean z7, String url) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(url, "url");
        this.f12097y = version;
        this.f12098z = content;
        this.f12094A = z3;
        this.f12095B = z7;
        this.f12096C = url;
        s(new C1060h(this, 2));
    }

    public final String getContent() {
        return this.f12098z;
    }

    @Override // S3.d
    public int getLayoutId() {
        return R.layout.app_upgrade_dialog;
    }

    public final String getUrl() {
        return this.f12096C;
    }

    public final String getVersion() {
        return this.f12097y;
    }

    @Override // S3.d
    public final void t() {
        ((AbstractC0940s) getBinding()).f11537u.setText(this.f12097y);
        ((AbstractC0940s) getBinding()).f11534r.setText(this.f12098z);
        ShapeTextView updateNow = ((AbstractC0940s) getBinding()).f11536t;
        Intrinsics.checkNotNullExpressionValue(updateNow, "updateNow");
        fc.a.A(updateNow, new C1060h(this, 0));
        ShapeTextView notUpdated = ((AbstractC0940s) getBinding()).f11535s;
        Intrinsics.checkNotNullExpressionValue(notUpdated, "notUpdated");
        notUpdated.setVisibility(this.f12094A ? 8 : 0);
        ShapeTextView notUpdated2 = ((AbstractC0940s) getBinding()).f11535s;
        Intrinsics.checkNotNullExpressionValue(notUpdated2, "notUpdated");
        fc.a.A(notUpdated2, new C1060h(this, 1));
    }
}
