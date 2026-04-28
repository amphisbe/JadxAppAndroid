package S4;

import android.view.View;
import com.facebook.internal.L;
import com.mbridge.msdk.MBridgeConstans;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import mb.u;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements View.OnClickListener {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final HashSet f7306e = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View.OnClickListener f7307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference f7308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakReference f7309c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f7310d;

    public g(View view, View view2, String str) {
        this.f7307a = K4.g.e(view);
        this.f7308b = new WeakReference(view2);
        this.f7309c = new WeakReference(view);
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String lowerCase = str.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
        this.f7310d = u.a0(lowerCase, "activity", "");
    }

    public final void a() {
        if (Y4.a.b(this)) {
            return;
        }
        try {
            View view = (View) this.f7308b.get();
            View view2 = (View) this.f7309c.get();
            if (view == null || view2 == null) {
                return;
            }
            try {
                String strD = c.d(view2);
                String strB = b.b(view2, strD);
                if (strB == null || a.a(strB, strD)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, c.b(view, view2));
                jSONObject.put("screenname", this.f7310d);
                if (Y4.a.b(this)) {
                    return;
                }
                try {
                    L.M(new f(jSONObject, strD, this, strB));
                } catch (Throwable th) {
                    Y4.a.a(this, th);
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th2) {
            Y4.a.a(this, th2);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (Y4.a.b(this)) {
            return;
        }
        try {
            if (Y4.a.b(this)) {
                return;
            }
            try {
                Intrinsics.checkNotNullParameter(view, "view");
                View.OnClickListener onClickListener = this.f7307a;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                }
                a();
            } catch (Throwable th) {
                Y4.a.a(this, th);
            }
        } catch (Throwable th2) {
            Y4.a.a(this, th2);
        }
    }
}
