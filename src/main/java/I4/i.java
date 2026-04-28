package I4;

import J9.A;
import K9.F;
import com.facebook.H;
import com.facebook.internal.E;
import com.facebook.internal.L;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import mb.u;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f3948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f3949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f3950c;

    static {
        b bVar = b.ANON_ID;
        o oVar = o.f3992a;
        J9.j jVar = new J9.j(bVar, new g(oVar, p.ANON_ID));
        J9.j jVar2 = new J9.j(b.APP_USER_ID, new g(oVar, p.FB_LOGIN_ID));
        J9.j jVar3 = new J9.j(b.ADVERTISER_ID, new g(oVar, p.MAD_ID));
        J9.j jVar4 = new J9.j(b.PAGE_ID, new g(oVar, p.PAGE_ID));
        J9.j jVar5 = new J9.j(b.PAGE_SCOPED_USER_ID, new g(oVar, p.PAGE_SCOPED_USER_ID));
        b bVar2 = b.ADV_TE;
        o oVar2 = o.f3993b;
        f3948a = F.C(jVar, jVar2, jVar3, jVar4, jVar5, new J9.j(bVar2, new g(oVar2, p.ADV_TE)), new J9.j(b.APP_TE, new g(oVar2, p.APP_TE)), new J9.j(b.CONSIDER_VIEWS, new g(oVar2, p.CONSIDER_VIEWS)), new J9.j(b.DEVICE_TOKEN, new g(oVar2, p.DEVICE_TOKEN)), new J9.j(b.EXT_INFO, new g(oVar2, p.EXT_INFO)), new J9.j(b.INCLUDE_DWELL_DATA, new g(oVar2, p.INCLUDE_DWELL_DATA)), new J9.j(b.INCLUDE_VIDEO_DATA, new g(oVar2, p.INCLUDE_VIDEO_DATA)), new J9.j(b.INSTALL_REFERRER, new g(oVar2, p.INSTALL_REFERRER)), new J9.j(b.INSTALLER_PACKAGE, new g(oVar2, p.INSTALLER_PACKAGE)), new J9.j(b.RECEIPT_DATA, new g(oVar2, p.RECEIPT_DATA)), new J9.j(b.URL_SCHEMES, new g(oVar2, p.URL_SCHEMES)), new J9.j(b.USER_DATA, new g(oVar, null)));
        J9.j jVar6 = new J9.j(q.EVENT_TIME, new f(null, m.EVENT_TIME));
        J9.j jVar7 = new J9.j(q.EVENT_NAME, new f(null, m.EVENT_NAME));
        q qVar = q.VALUE_TO_SUM;
        o oVar3 = o.f3994c;
        f3949b = F.C(jVar6, jVar7, new J9.j(qVar, new f(oVar3, m.VALUE_TO_SUM)), new J9.j(q.CONTENT_IDS, new f(oVar3, m.CONTENT_IDS)), new J9.j(q.CONTENTS, new f(oVar3, m.CONTENTS)), new J9.j(q.CONTENT_TYPE, new f(oVar3, m.CONTENT_TYPE)), new J9.j(q.CURRENCY, new f(oVar3, m.CURRENCY)), new J9.j(q.DESCRIPTION, new f(oVar3, m.DESCRIPTION)), new J9.j(q.LEVEL, new f(oVar3, m.LEVEL)), new J9.j(q.MAX_RATING_VALUE, new f(oVar3, m.MAX_RATING_VALUE)), new J9.j(q.NUM_ITEMS, new f(oVar3, m.NUM_ITEMS)), new J9.j(q.PAYMENT_INFO_AVAILABLE, new f(oVar3, m.PAYMENT_INFO_AVAILABLE)), new J9.j(q.REGISTRATION_METHOD, new f(oVar3, m.REGISTRATION_METHOD)), new J9.j(q.SEARCH_STRING, new f(oVar3, m.SEARCH_STRING)), new J9.j(q.SUCCESS, new f(oVar3, m.SUCCESS)), new J9.j(q.ORDER_ID, new f(oVar3, m.ORDER_ID)), new J9.j(q.AD_TYPE, new f(oVar3, m.AD_TYPE)));
        f3950c = F.C(new J9.j("fb_mobile_achievement_unlocked", n.UNLOCKED_ACHIEVEMENT), new J9.j("fb_mobile_activate_app", n.ACTIVATED_APP), new J9.j("fb_mobile_add_payment_info", n.ADDED_PAYMENT_INFO), new J9.j("fb_mobile_add_to_cart", n.ADDED_TO_CART), new J9.j("fb_mobile_add_to_wishlist", n.ADDED_TO_WISHLIST), new J9.j("fb_mobile_complete_registration", n.COMPLETED_REGISTRATION), new J9.j("fb_mobile_content_view", n.VIEWED_CONTENT), new J9.j("fb_mobile_initiated_checkout", n.INITIATED_CHECKOUT), new J9.j("fb_mobile_level_achieved", n.ACHIEVED_LEVEL), new J9.j("fb_mobile_purchase", n.PURCHASED), new J9.j("fb_mobile_rate", n.RATED), new J9.j("fb_mobile_search", n.SEARCHED), new J9.j("fb_mobile_spent_credits", n.SPENT_CREDITS), new J9.j("fb_mobile_tutorial_completion", n.COMPLETED_TUTORIAL));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object] */
    public static final Object a(Object value, String rawValue) {
        Intrinsics.checkNotNullParameter(rawValue, "field");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(rawValue, "rawValue");
        boolean zAreEqual = Intrinsics.areEqual(rawValue, "extInfo");
        h hVar = h.f3944a;
        if (!zAreEqual && !Intrinsics.areEqual(rawValue, "url_schemes") && !Intrinsics.areEqual(rawValue, "fb_content_id") && !Intrinsics.areEqual(rawValue, "fb_content") && !Intrinsics.areEqual(rawValue, "data_processing_options")) {
            boolean zAreEqual2 = Intrinsics.areEqual(rawValue, "advertiser_tracking_enabled");
            hVar = h.f3945b;
            if (!zAreEqual2 && !Intrinsics.areEqual(rawValue, "application_tracking_enabled")) {
                hVar = Intrinsics.areEqual(rawValue, "_logTime") ? h.f3946c : null;
            }
        }
        String str = value instanceof String ? (String) value : null;
        if (hVar == null || str == null) {
            return value;
        }
        int iOrdinal = hVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    return u.q0(value.toString());
                }
                throw new A0.f();
            }
            Integer numQ0 = u.q0(str.toString());
            if (numQ0 != null) {
                return Boolean.valueOf(numQ0.intValue() != 0);
            }
            return null;
        }
        try {
            ArrayList<??> arrayListH = L.h(new JSONArray(str));
            ArrayList arrayList = new ArrayList();
            for (?? H : arrayListH) {
                try {
                    try {
                        H = L.i(new JSONObject((String) H));
                    } catch (JSONException unused) {
                        H = L.h(new JSONArray((String) H));
                    }
                } catch (JSONException unused2) {
                }
                arrayList.add(H);
            }
            return arrayList;
        } catch (JSONException e2) {
            B8.c cVar = E.f19623c;
            B8.c.p(H.f19426d, "AppEventsConversionsAPITransformer", "\n transformEvents JSONException: \n%s\n%s", value, e2);
            return A.f4453a;
        }
    }
}
