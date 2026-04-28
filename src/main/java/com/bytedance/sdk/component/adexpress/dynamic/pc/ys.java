package com.bytedance.sdk.component.adexpress.dynamic.pc;

import Z1.a;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttm.player.MediaFormat;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ys {
    public static final Map<String, Integer> ZAy;
    private String HFI;
    private String JXf;
    private String ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private HFI f18219pc;
    private HFI ys;

    static {
        HashMap map = new HashMap();
        ZAy = map;
        map.put("root", 8);
        map.put("footer", 6);
        map.put("empty", 6);
        map.put(CampaignEx.JSON_KEY_TITLE, 0);
        map.put(MediaFormat.KEY_SUBTITLE, 0);
        map.put("source", 0);
        map.put("score-count", 0);
        map.put("text_star", 0);
        map.put(MimeTypes.BASE_TYPE_TEXT, 0);
        map.put("tag-group", 17);
        map.put("app-version", 0);
        map.put("development-name", 0);
        map.put("privacy-detail", 23);
        map.put("image", 1);
        map.put("image-wide", 1);
        map.put("image-square", 1);
        map.put("image-long", 1);
        map.put("image-splash", 1);
        map.put("image-cover", 1);
        map.put("app-icon", 1);
        map.put("icon-download", 1);
        map.put("logoad", 4);
        a.v(5, 9, "logounion", "logo-union", map);
        map.put("dislike", 3);
        map.put("close", 3);
        map.put("close-fill", 3);
        a.v(22, 12, "webview-close", "feedback-dislike", map);
        map.put("button", 2);
        map.put("downloadWithIcon", 2);
        map.put("downloadButton", 2);
        map.put("fillButton", 2);
        map.put("laceButton", 2);
        map.put("cardButton", 2);
        map.put("colourMixtureButton", 2);
        map.put("arrowButton", 1);
        map.put("download-progress-button", 2);
        map.put("vessel", 6);
        map.put("image-group", 6);
        map.put("custom-component-vessel", 6);
        map.put("carousel", 24);
        a.v(26, 25, "carousel-vessel", "leisure-interact", map);
        map.put("video-hd", 7);
        map.put("video", 7);
        map.put("video-vd", 7);
        map.put("video-sq", 7);
        map.put("muted", 10);
        a.v(11, 19, "star", "skip-countdowns", map);
        map.put("skip-with-countdowns-skip-btn", 21);
        map.put("skip-with-countdowns-video-countdown", 13);
        a.v(20, 14, "skip-with-countdowns-skip-countdown", "skip-with-time", map);
        map.put("skip-with-time-countdown", 13);
        map.put("skip-with-time-skip-btn", 15);
        map.put("skip", 27);
        map.put("timedown", 13);
        map.put(RewardPlus.ICON, 16);
        map.put("scoreCountWithIcon", 6);
        map.put("split-line", 18);
        map.put("creative-playable-bait", 0);
        map.put("score-count-type-2", 0);
        map.put("lottie", 28);
    }

    public int HFI() {
        return this.f18219pc.TGa();
    }

    public String JXf() {
        return this.JXf;
    }

    public int ZAy() {
        if (TextUtils.isEmpty(this.ed)) {
            return 0;
        }
        if (this.ed.equals("logo")) {
            String str = this.ed + this.JXf;
            this.ed = str;
            if (str.contains("logoad")) {
                return 4;
            }
            if (this.ed.contains("logounion")) {
                return 5;
            }
        }
        Map<String, Integer> map = ZAy;
        if (map.get(this.ed) != null) {
            return map.get(this.ed).intValue();
        }
        return -1;
    }

    public String ed() {
        return this.ed;
    }

    public String pc() {
        return this.HFI;
    }

    public HFI qQ() {
        return this.ys;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("DynamicLayoutBrick{type='");
        sb2.append(this.ed);
        sb2.append("', data='");
        sb2.append(this.JXf);
        sb2.append("', value=");
        sb2.append(this.f18219pc);
        sb2.append(", themeValue=");
        sb2.append(this.ys);
        sb2.append(", dataExtraInfo='");
        return e.i(sb2, this.HFI, "'}");
    }

    public HFI ys() {
        return this.f18219pc;
    }

    public void JXf(String str) {
        this.HFI = str;
    }

    public void ed(String str) {
        this.JXf = str;
    }

    public void ed(HFI hfi) {
        this.ys = hfi;
    }

    public void ZAy(String str) {
        this.ed = str;
    }

    public void ZAy(HFI hfi) {
        this.f18219pc = hfi;
    }
}
