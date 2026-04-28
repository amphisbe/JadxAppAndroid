package o4;

import J9.A;
import android.content.Intent;
import android.net.Uri;
import android.provider.MediaStore;
import android.view.View;
import com.example.shortsky.modules.help.SubmitFeedbackActivity;
import kotlin.jvm.internal.Intrinsics;
import n6.C4034b;

/* JADX INFO: renamed from: o4.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4116i implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SubmitFeedbackActivity f35451b;

    public /* synthetic */ C4116i(SubmitFeedbackActivity submitFeedbackActivity, int i7) {
        this.f35450a = i7;
        this.f35451b = submitFeedbackActivity;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        N9.d dVar = null;
        A a3 = A.f4453a;
        SubmitFeedbackActivity this$0 = this.f35451b;
        switch (this.f35450a) {
            case 0:
                View it = (View) obj;
                C4034b c4034b = SubmitFeedbackActivity.f19331f;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it, "it");
                this$0.getClass();
                Intent intent = new Intent("android.intent.action.PICK", (Uri) null);
                intent.setDataAndType(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "image/*");
                P3.b bVar = new P3.b(this$0, 1);
                Intrinsics.checkNotNullParameter(intent, "intent");
                this$0.r(intent, bVar);
                break;
            case 1:
                View it2 = (View) obj;
                C4034b c4034b2 = SubmitFeedbackActivity.f19331f;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it2, "it");
                com.facebook.appevents.g.w(this$0, new A4.b(this$0, dVar, 5));
                break;
            default:
                this$0.finish();
                break;
        }
        return a3;
    }
}
