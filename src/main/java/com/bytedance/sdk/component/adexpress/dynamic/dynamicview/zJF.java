package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import com.applovin.impl.N;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.ss.ttm.player.MediaFormat;
import java.text.DecimalFormat;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class zJF extends HFI {
    public zJF(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ) {
        super(context, dynamicRootView, cjQ);
        this.CjQ += 6;
        if (this.QgL.pOH()) {
            com.bytedance.sdk.component.adexpress.HFI.ZAy zAy = new com.bytedance.sdk.component.adexpress.HFI.ZAy(context, this.QgL.qQ(), this.QgL.ys(), 1, this.QgL.CjQ());
            this.GEA = zAy;
            zAy.setMaxLines(1);
        } else {
            TextView textView = new TextView(context);
            this.GEA = textView;
            textView.setIncludeFontPadding(false);
        }
        this.GEA.setTag(Integer.valueOf(getClickArea()));
        addView(this.GEA, getWidgetLayoutParams());
    }

    private boolean ZAy() {
        DynamicRootView dynamicRootView = this.bzE;
        return (dynamicRootView == null || dynamicRootView.getRenderRequest() == null || this.bzE.getRenderRequest().cMH() == 4) ? false : true;
    }

    private void cMH() {
        int iZAy;
        if (N.z(this.TH, "source") || N.z(this.TH, CampaignEx.JSON_KEY_TITLE) || N.z(this.TH, "text_star")) {
            int[] iArrEd = com.bytedance.sdk.component.adexpress.dynamic.ys.par.ed(this.QgL.HFI(), this.QgL.ys(), true);
            int iZAy2 = (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(getContext(), this.QgL.ed());
            int iZAy3 = (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(getContext(), this.QgL.JXf());
            int iZAy4 = (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(getContext(), this.QgL.pc());
            int iZAy5 = (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(getContext(), this.QgL.ZAy());
            int iMin = Math.min(iZAy2, iZAy5);
            if (N.z(this.TH, "source") && (iZAy = ((this.CjQ - ((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(getContext(), this.QgL.ys()))) - iZAy2) - iZAy5) > 1 && iZAy <= iMin * 2) {
                int i7 = iZAy / 2;
                this.GEA.setPadding(iZAy3, iZAy2 - i7, iZAy4, iZAy5 - (iZAy - i7));
                return;
            }
            int i9 = (((iArrEd[1] + iZAy2) + iZAy5) - this.CjQ) - 2;
            if (i9 <= 1) {
                return;
            }
            if (i9 <= iMin * 2) {
                int i10 = i9 / 2;
                this.GEA.setPadding(iZAy3, iZAy2 - i10, iZAy4, iZAy5 - (i9 - i10));
            } else if (i9 > iZAy2 + iZAy5) {
                final int i11 = (i9 - iZAy2) - iZAy5;
                this.GEA.setPadding(iZAy3, 0, iZAy4, 0);
                if (i11 <= ((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(getContext(), 1.0f)) + 1) {
                    ((TextView) this.GEA).setTextSize(this.QgL.ys() - 1.0f);
                } else if (i11 <= (((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(getContext(), 1.0f)) + 1) * 2) {
                    ((TextView) this.GEA).setTextSize(this.QgL.ys() - 2.0f);
                } else {
                    post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.zJF.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                ViewGroup.LayoutParams layoutParams = zJF.this.GEA.getLayoutParams();
                                zJF zjf = zJF.this;
                                layoutParams.height = zjf.CjQ + i11;
                                zjf.GEA.setLayoutParams(layoutParams);
                                zJF.this.GEA.setTranslationY(-i11);
                                ((ViewGroup) zJF.this.GEA.getParent()).setClipChildren(false);
                                ((ViewGroup) zJF.this.GEA.getParent().getParent()).setClipChildren(false);
                            } catch (Throwable unused) {
                            }
                        }
                    });
                }
            } else if (iZAy2 > iZAy5) {
                this.GEA.setPadding(iZAy3, iZAy2 - (i9 - iMin), iZAy4, iZAy5 - iMin);
            } else {
                this.GEA.setPadding(iZAy3, iZAy2 - iMin, iZAy4, iZAy5 - (i9 - iMin));
            }
        }
        if (N.z(this.TH, "fillButton")) {
            this.GEA.setTextAlignment(2);
            ((TextView) this.GEA).setGravity(17);
        }
    }

    private void par() {
        if (this.GEA instanceof com.bytedance.sdk.component.adexpress.HFI.ZAy) {
            String text = getText();
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArray = new JSONArray(text);
                for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                    arrayList.add(jSONArray.optString(i7));
                }
            } catch (JSONException unused) {
                arrayList.add(text);
            }
            ((com.bytedance.sdk.component.adexpress.HFI.ZAy) this.GEA).setMaxLines(1);
            ((com.bytedance.sdk.component.adexpress.HFI.ZAy) this.GEA).setTextColor(this.QgL.qQ());
            ((com.bytedance.sdk.component.adexpress.HFI.ZAy) this.GEA).setTextSize(this.QgL.ys());
            ((com.bytedance.sdk.component.adexpress.HFI.ZAy) this.GEA).setAnimationText(arrayList);
            ((com.bytedance.sdk.component.adexpress.HFI.ZAy) this.GEA).setAnimationType(this.QgL.NK());
            ((com.bytedance.sdk.component.adexpress.HFI.ZAy) this.GEA).setAnimationDuration(this.QgL.DZJ() * 1000);
            ((com.bytedance.sdk.component.adexpress.HFI.ZAy) this.GEA).ZAy();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.HFI, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.uBq
    public boolean JEb() {
        int i7;
        double d9;
        super.JEb();
        if (TextUtils.isEmpty(getText())) {
            this.GEA.setVisibility(4);
            return true;
        }
        if (this.QgL.pOH()) {
            par();
            return true;
        }
        ((TextView) this.GEA).setText(this.QgL.HFI());
        ((TextView) this.GEA).setTextDirection(5);
        this.GEA.setTextAlignment(this.QgL.CjQ());
        ((TextView) this.GEA).setTextColor(this.QgL.qQ());
        ((TextView) this.GEA).setTextSize(this.QgL.ys());
        if (this.QgL.lw()) {
            int iHjQ = this.QgL.hjQ();
            if (iHjQ > 0) {
                ((TextView) this.GEA).setLines(iHjQ);
                ((TextView) this.GEA).setEllipsize(TextUtils.TruncateAt.END);
            }
        } else {
            ((TextView) this.GEA).setMaxLines(1);
            ((TextView) this.GEA).setGravity(17);
            ((TextView) this.GEA).setEllipsize(TextUtils.TruncateAt.END);
        }
        com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ = this.TH;
        if (cjQ != null && cjQ.cMH() != null) {
            if (com.bytedance.sdk.component.adexpress.pc.ed() && ZAy() && (N.z(this.TH, "text_star") || N.z(this.TH, "score-count") || N.z(this.TH, "score-count-type-1") || N.z(this.TH, "score-count-type-2"))) {
                setVisibility(8);
                return true;
            }
            if (N.z(this.TH, "score-count") || N.z(this.TH, "score-count-type-2")) {
                try {
                    try {
                        i7 = Integer.parseInt(getText());
                    } catch (Exception unused) {
                    }
                } catch (NumberFormatException unused2) {
                    i7 = -1;
                }
                if (i7 < 0) {
                    if (com.bytedance.sdk.component.adexpress.pc.ed()) {
                        setVisibility(8);
                        return true;
                    }
                    this.GEA.setVisibility(0);
                }
                if (TextUtils.equals(this.TH.cMH().ed(), "score-count-type-2")) {
                    ((TextView) this.GEA).setText(String.format(new DecimalFormat("(###,###,###)").format(i7), Integer.valueOf(i7)));
                    ((TextView) this.GEA).setGravity(17);
                    return true;
                }
                ZAy((TextView) this.GEA, i7, getContext(), "tt_comment_num");
            } else if (N.z(this.TH, "text_star")) {
                try {
                    d9 = Double.parseDouble(getText());
                } catch (Exception unused3) {
                    d9 = -1.0d;
                }
                if (d9 < 0.0d || d9 > 5.0d) {
                    if (com.bytedance.sdk.component.adexpress.pc.ed()) {
                        setVisibility(8);
                        return true;
                    }
                    this.GEA.setVisibility(0);
                }
                ((TextView) this.GEA).setIncludeFontPadding(false);
                ((TextView) this.GEA).setText(String.format("%.1f", Double.valueOf(d9)));
            } else if (TextUtils.equals("privacy-detail", this.TH.cMH().ed())) {
                ((TextView) this.GEA).setText("Permission list | Privacy policy");
            } else if (N.z(this.TH, "development-name")) {
                ((TextView) this.GEA).setText(com.bytedance.sdk.component.utils.hjQ.ZAy(com.bytedance.sdk.component.adexpress.pc.ZAy(), "tt_text_privacy_development") + getText());
            } else if (N.z(this.TH, "app-version")) {
                ((TextView) this.GEA).setText(com.bytedance.sdk.component.utils.hjQ.ZAy(com.bytedance.sdk.component.adexpress.pc.ZAy(), "tt_text_privacy_app_version") + getText());
            } else {
                ((TextView) this.GEA).setText(getText());
            }
            this.GEA.setTextAlignment(this.QgL.CjQ());
            ((TextView) this.GEA).setGravity(this.QgL.JEb());
            if (com.bytedance.sdk.component.adexpress.pc.ed()) {
                cMH();
            }
        }
        return true;
    }

    public String getText() {
        String strHFI = this.QgL.HFI();
        if (TextUtils.isEmpty(strHFI)) {
            if (!com.bytedance.sdk.component.adexpress.pc.ed() && N.z(this.TH, "text_star")) {
                strHFI = "5";
            }
            if (!com.bytedance.sdk.component.adexpress.pc.ed() && N.z(this.TH, "score-count")) {
                strHFI = "6870";
            }
        }
        return (N.z(this.TH, CampaignEx.JSON_KEY_TITLE) || N.z(this.TH, MediaFormat.KEY_SUBTITLE)) ? strHFI.replace("\n", "") : strHFI;
    }

    public void ZAy(TextView textView, int i7, Context context, String str) {
        textView.setText("(" + String.format(com.bytedance.sdk.component.utils.hjQ.ZAy(context, str), Integer.valueOf(i7)) + ")");
        if (i7 == -1) {
            textView.setVisibility(8);
        }
    }
}
