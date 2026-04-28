package S3;

import android.content.Context;
import com.formal.shortsky.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // S3.d
    public int getLayoutId() {
        return R.layout.common_loading_dialog;
    }

    @Override // S3.d
    public final void t() {
        s(new A4.e(24));
    }
}
