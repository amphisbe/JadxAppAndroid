package com.bytedance.sdk.openadsdk.core.par;

import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.AdSessionConfiguration;
import com.iab.omid.library.bytedance2.adsession.AdSessionContext;
import com.iab.omid.library.bytedance2.adsession.CreativeType;
import com.iab.omid.library.bytedance2.adsession.ImpressionType;
import com.iab.omid.library.bytedance2.adsession.Owner;
import com.iab.omid.library.bytedance2.adsession.Partner;
import com.iab.omid.library.bytedance2.adsession.VerificationScriptResource;
import com.iab.omid.library.bytedance2.adsession.media.MediaEvents;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class CjQ {
    public static qQ ZAy(View view, Set<cMH> set) {
        AdSession adSessionZAy = ZAy(CreativeType.VIDEO, set, Owner.NATIVE);
        return new JEb(adSessionZAy, AdEvents.createAdEvents(adSessionZAy), view, MediaEvents.createMediaEvents(adSessionZAy));
    }

    public static qQ ZAy(WebView webView) {
        Partner partnerZAy = ys.ZAy();
        if (partnerZAy != null) {
            AdSession adSessionCreateAdSession = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(CreativeType.HTML_DISPLAY, ImpressionType.BEGIN_TO_RENDER, Owner.NATIVE, Owner.NONE, false), AdSessionContext.createHtmlAdSessionContext(partnerZAy, webView, "", ""));
            return new qQ(adSessionCreateAdSession, AdEvents.createAdEvents(adSessionCreateAdSession), webView);
        }
        throw new IllegalArgumentException("Parameter 'partner' may not be null.");
    }

    private static AdSession ZAy(CreativeType creativeType, Set<cMH> set, Owner owner) {
        List<VerificationScriptResource> listZAy = ZAy(set);
        listZAy.isEmpty();
        Partner partnerZAy = ys.ZAy();
        if (partnerZAy == null) {
            return null;
        }
        return AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(creativeType, ImpressionType.BEGIN_TO_RENDER, Owner.NATIVE, owner, false), AdSessionContext.createNativeAdSessionContext(partnerZAy, ys.ed(), listZAy, "", ""));
    }

    private static List<VerificationScriptResource> ZAy(Set<cMH> set) {
        ArrayList arrayList = new ArrayList();
        for (cMH cmh : set) {
            try {
                if (!TextUtils.isEmpty(cmh.ZAy()) && !TextUtils.isEmpty(cmh.ed())) {
                    arrayList.add(VerificationScriptResource.createVerificationScriptResourceWithParameters(cmh.ZAy(), cmh.JXf(), cmh.ed()));
                } else {
                    arrayList.add(VerificationScriptResource.createVerificationScriptResourceWithoutParameters(cmh.JXf()));
                }
            } catch (Throwable unused) {
            }
        }
        return arrayList;
    }
}
