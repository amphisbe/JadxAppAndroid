package F4;

import E4.C0412j;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.net.Uri;
import com.example.shortsky.Config;
import com.example.shortsky.data.ClipboardData;
import com.facebook.K;
import com.facebook.L;
import com.facebook.internal.AbstractC3003j;
import com.facebook.v;
import kotlin.jvm.internal.Intrinsics;
import ob.C4155k;
import y2.AbstractC4667b;
import y2.AbstractC4670e;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2922a;

    public /* synthetic */ a(int i7) {
        this.f2922a = i7;
    }

    @Override // F4.f
    public final Object a(Activity activity, N9.d frame) {
        CharSequence charSequenceCoerceToText;
        switch (this.f2922a) {
            case 0:
                C4155k c4155k = new C4155k(1, fc.a.t(frame));
                c4155k.s();
                int rId = 0;
                try {
                    Config config = Config.INSTANCE;
                    if (!config.getAudit() || config.isAccredit()) {
                        ClipData primaryClip = ((ClipboardManager) AbstractC4667b.d().getSystemService("clipboard")).getPrimaryClip();
                        if (primaryClip == null || primaryClip.getItemCount() <= 0 || (charSequenceCoerceToText = primaryClip.getItemAt(0).coerceToText(AbstractC4667b.d())) == null) {
                            charSequenceCoerceToText = "";
                        }
                        String string = charSequenceCoerceToText.toString();
                        y2.g.a("getClipboardRid: text=" + string);
                        ClipboardData clipboardData = (ClipboardData) AbstractC4670e.a(ClipboardData.class, string);
                        ((ClipboardManager) AbstractC4667b.d().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(null, ""));
                        config.setChannelUUID(clipboardData.getUuid());
                        config.setDeliveryParam(clipboardData.getDeliveryParam());
                        rId = clipboardData.getRId();
                    }
                    break;
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                y2.g.a("getClipboardRid: Config.isAccredit = " + Config.INSTANCE.isAccredit() + " rid=" + rId);
                k kVar = new k((Uri) null, "Clipboard", rId, 8);
                c4155k.resumeWith(kVar.f2948c != 0 ? kVar : null);
                Object objR = c4155k.r();
                if (objR == O9.a.f6161a) {
                    Intrinsics.checkNotNullParameter(frame, "frame");
                }
                return objR;
            default:
                C4155k c4155k2 = new C4155k(1, fc.a.t(frame));
                c4155k2.s();
                v vVar = v.f19952a;
                L l9 = L.f19444a;
                if (!Y4.a.b(L.class)) {
                    try {
                        K k = L.f19447d;
                        k.f19442c = Boolean.TRUE;
                        k.f19443d = System.currentTimeMillis();
                        boolean z3 = L.f19445b.get();
                        L l10 = L.f19444a;
                        if (z3) {
                            l10.m(k);
                        } else {
                            l10.e();
                        }
                    } catch (Throwable th) {
                        Y4.a.a(L.class, th);
                    }
                    break;
                }
                v.f19968s = true;
                v.f19968s = true;
                if (v.f19964o.get()) {
                    y2.g.a("Fb 初始化成功");
                    C0412j c0412j = new C0412j(c4155k2);
                    AbstractC3003j.j(activity, "context");
                    Intrinsics.checkNotNullParameter("completionHandler", "name");
                    AbstractC3003j.j(activity, "context");
                    String strB = v.b();
                    Intrinsics.checkNotNullParameter("applicationId", "name");
                    v.c().execute(new C6.c(15, activity.getApplicationContext(), strB, c0412j, false));
                } else {
                    c4155k2.resumeWith(null);
                    y2.g.a("Fb 没有初始化");
                }
                Object objR2 = c4155k2.r();
                if (objR2 == O9.a.f6161a) {
                    Intrinsics.checkNotNullParameter(frame, "frame");
                }
                return objR2;
        }
    }
}
