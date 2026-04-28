package o;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Intent f35253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f35254b;

    public m(Intent intent, Bundle bundle) {
        this.f35253a = intent;
        this.f35254b = bundle;
    }

    public final void a(Context context, Uri uri) {
        Intent intent = this.f35253a;
        intent.setData(uri);
        C.h.startActivity(context, intent, this.f35254b);
    }
}
