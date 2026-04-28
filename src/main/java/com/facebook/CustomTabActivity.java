package com.facebook;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import com.facebook.internal.C2997d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import x0.C4584b;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/facebook/CustomTabActivity;", "Landroid/app/Activity;", "<init>", "()V", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CustomTabActivity extends Activity {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f19395b = Intrinsics.stringPlus("CustomTabActivity", ".action_customTabRedirect");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f19396c = Intrinsics.stringPlus("CustomTabActivity", ".action_destroy");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C2997d f19397a;

    @Override // android.app.Activity
    public final void onActivityResult(int i7, int i9, Intent intent) {
        super.onActivityResult(i7, i9, intent);
        if (i9 == 0) {
            Intent intent2 = new Intent(f19395b);
            intent2.putExtra(CustomTabMainActivity.f19401f, getIntent().getDataString());
            C4584b.a(this).c(intent2);
            C2997d c2997d = new C2997d(this, 5);
            C4584b.a(this).b(c2997d, new IntentFilter(f19396c));
            this.f19397a = c2997d;
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = new Intent(this, (Class<?>) CustomTabMainActivity.class);
        intent.setAction(f19395b);
        intent.putExtra(CustomTabMainActivity.f19401f, getIntent().getDataString());
        intent.addFlags(603979776);
        startActivityForResult(intent, 2);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        C2997d c2997d = this.f19397a;
        if (c2997d != null) {
            C4584b.a(this).d(c2997d);
        }
        super.onDestroy();
    }
}
