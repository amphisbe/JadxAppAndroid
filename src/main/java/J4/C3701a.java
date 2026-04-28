package j4;

import E4.b0;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.webkit.JavascriptInterface;
import com.example.shortsky.Config;
import com.example.shortsky.modules.firefly.FireFlyH5Activity;
import com.ss.ttm.player.C;
import com.ss.ttm.player.MediaFormat;
import com.ss.ttvideoengine.selector.strategy.GearStrategyConsts;
import com.unity3d.services.ads.gmascar.utils.ScarConstants;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import mb.u;
import org.json.JSONException;
import org.json.JSONObject;
import y2.AbstractC4667b;
import y2.g;
import y2.t;

/* JADX INFO: renamed from: j4.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3701a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FireFlyH5Activity f33411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f33412b;

    public C3701a(FireFlyH5Activity ctx, String taskGroup) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(taskGroup, "taskGroup");
        this.f33411a = ctx;
        this.f33412b = taskGroup;
    }

    @JavascriptInterface
    public final void closePage(String str) {
        FireFlyH5Activity fireFlyH5Activity = this.f33411a;
        try {
            if (str != null) {
                try {
                    if (str.length() != 0) {
                        String string = new JSONObject(str).get("page").toString();
                        int length = string.length() - 1;
                        int i7 = 0;
                        boolean z3 = false;
                        while (i7 <= length) {
                            boolean z7 = Intrinsics.compare((int) string.charAt(!z3 ? i7 : length), 32) <= 0;
                            if (z3) {
                                if (!z7) {
                                    break;
                                } else {
                                    length--;
                                }
                            } else if (z7) {
                                i7++;
                            } else {
                                z3 = true;
                            }
                        }
                        g.h("OfferwallBridge", "closePage " + string.subSequence(i7, length + 1).toString());
                    }
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
        } finally {
            fireFlyH5Activity.finish();
        }
    }

    @JavascriptInterface
    public final String initUser() {
        String language;
        String country;
        try {
            Config config = Config.INSTANCE;
            List listD0 = u.d0(config.getAppLanguage(), new String[]{"_"}, 0, 6);
            if (listD0.size() > 0) {
                language = (String) listD0.get(0);
            } else {
                Locale systemLocale = config.getSystemLocale();
                if (systemLocale == null || (language = systemLocale.getLanguage()) == null) {
                    language = "en";
                }
            }
            if (1 < listD0.size()) {
                country = ((String) listD0.get(1)).toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(country, "toUpperCase(...)");
            } else {
                Locale systemLocale2 = config.getSystemLocale();
                if (systemLocale2 == null || (country = systemLocale2.getCountry()) == null) {
                    country = "US";
                }
            }
            if (Intrinsics.areEqual(language, ScarConstants.IN_SIGNAL_KEY)) {
                language = "id";
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("channel", "T802501");
            b0 b0Var = b0.f2232a;
            jSONObject.put("userId", b0.f());
            jSONObject.put("time", System.currentTimeMillis());
            jSONObject.put("countryCode", country);
            jSONObject.put(MediaFormat.KEY_LANGUAGE, language);
            jSONObject.put("taskGroup", this.f33412b);
            jSONObject.put(GearStrategyConsts.EV_EXTRA_INFO, "");
            FireFlyH5Activity.f19284h.getClass();
            jSONObject.put("sign", B8.c.r(jSONObject));
            g.h("OfferwallBridge", "initUser response " + jSONObject);
            return jSONObject.toString();
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    @JavascriptInterface
    public final void jslog(String log) {
        Intrinsics.checkNotNullParameter(log, "log");
        g.h("OfferwallBridge", "jslog " + log);
    }

    @JavascriptInterface
    public final void openBrowser(String req) {
        Context contextD;
        Intrinsics.checkNotNullParameter(req, "req");
        try {
            JSONObject jSONObject = new JSONObject(req);
            g.h("OfferwallBridge", "openBrowser response " + req);
            String string = jSONObject.get("openUrl").toString();
            int length = string.length() - 1;
            int i7 = 0;
            boolean z3 = false;
            while (i7 <= length) {
                boolean z7 = Intrinsics.compare((int) string.charAt(!z3 ? i7 : length), 32) <= 0;
                if (z3) {
                    if (!z7) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z7) {
                    i7++;
                } else {
                    z3 = true;
                }
            }
            g.h("OfferwallBridge", "openBrowser " + string.subSequence(i7, length + 1).toString());
            String string2 = jSONObject.get("openUrl").toString();
            int length2 = string2.length() - 1;
            int i9 = 0;
            boolean z10 = false;
            while (i9 <= length2) {
                boolean z11 = Intrinsics.compare((int) string2.charAt(!z10 ? i9 : length2), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    } else {
                        length2--;
                    }
                } else if (z11) {
                    i9++;
                } else {
                    z10 = true;
                }
            }
            Uri uri = Uri.parse(string2.subSequence(i9, length2 + 1).toString());
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            Intent intent = new Intent("android.intent.action.VIEW", uri);
            if (t.f39290g.f39297f || (contextD = AbstractC4667b.i()) == null) {
                contextD = AbstractC4667b.d();
            }
            if (!(contextD instanceof Activity)) {
                intent.addFlags(C.ENCODING_PCM_MU_LAW);
            }
            contextD.startActivity(intent);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }
}
