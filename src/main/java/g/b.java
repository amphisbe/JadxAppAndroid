package g;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b extends AbstractC3493a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31991a;

    public b(String mimeType) {
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        this.f31991a = mimeType;
    }

    @Override // g.AbstractC3493a
    public final Intent a(Context context, Object obj) {
        String input = (String) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        Intent intentPutExtra = new Intent("android.intent.action.CREATE_DOCUMENT").setType(this.f31991a).putExtra("android.intent.extra.TITLE", input);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "Intent(Intent.ACTION_CRE…ntent.EXTRA_TITLE, input)");
        return intentPutExtra;
    }

    @Override // g.AbstractC3493a
    public final Z6.a b(Context context, Object obj) {
        String input = (String) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        return null;
    }

    @Override // g.AbstractC3493a
    public final Object c(int i7, Intent intent) {
        if (i7 != -1) {
            intent = null;
        }
        if (intent != null) {
            return intent.getData();
        }
        return null;
    }
}
