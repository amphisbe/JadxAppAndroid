package com.bytedance.sdk.openadsdk.common;

import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.component.utils.hjQ;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.pOH;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class uLe extends Dialog {
    private static final String[] ed = {"SDK version", "App", "App version", "OS", "Device", "Creative info"};
    private ImageView HFI;
    private String JXf;
    private final Handler ZAy;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private TextView f18393pc;
    private Button ys;

    public uLe(Context context) {
        super(context, hjQ.HFI(context, "tt_privacy_dialog_theme_ad_report"));
        this.ZAy = new Handler(Looper.getMainLooper());
        this.JXf = "";
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(ZAy(getContext()), new ViewGroup.LayoutParams(DZJ.JXf(getContext()), (int) (((double) DZJ.ys(getContext())) * 0.9d)));
        ed();
        if (getWindow() != null) {
            getWindow().setGravity(80);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        try {
            super.show();
            this.ZAy.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.uLe.3
                @Override // java.lang.Runnable
                public void run() {
                    uLe.this.f18393pc.setText(uLe.this.JXf);
                }
            }, 1000L);
        } catch (Exception e2) {
            ApmHelper.reportCustomError("showPrivacyAdReportDialogError", "showPrivacyAdReportDialogError", e2);
        }
    }

    private void ed() {
        final String strHFI = pOH.HFI();
        final String strCjQ = pOH.CjQ();
        final String str = "Android " + Build.VERSION.RELEASE;
        final String str2 = Build.BRAND + " " + Build.MODEL;
        this.ys.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.uLe.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ClipboardManager clipboardManager = (ClipboardManager) uLe.this.getContext().getSystemService("clipboard");
                if (clipboardManager != null) {
                    StringBuilder sb2 = new StringBuilder();
                    String[] strArr = {BuildConfig.VERSION_NAME, strHFI, strCjQ, str, str2, uLe.this.JXf};
                    for (int i7 = 0; i7 < uLe.ed.length; i7++) {
                        sb2.append(uLe.ed[i7]);
                        sb2.append(": ");
                        sb2.append(strArr[i7]);
                        sb2.append("\n");
                    }
                    try {
                        clipboardManager.setPrimaryClip(ClipData.newPlainText("pangle sdk build info", sb2));
                    } catch (Throwable unused) {
                    }
                }
            }
        });
        this.HFI.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.uLe.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                uLe.this.f18393pc.setText("loading ...");
                uLe.this.cancel();
            }
        });
    }

    public void ZAy(String str, com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        JSONObject jSONObjectUfH;
        try {
            if (!TextUtils.isEmpty(str)) {
                jSONObjectUfH = new JSONObject(str);
            } else {
                jSONObjectUfH = hjq.ufH();
            }
            this.JXf = com.bytedance.sdk.component.utils.ZAy.ZAy(jSONObjectUfH).toString();
        } catch (JSONException e2) {
            VN.JXf("TTPrivacyAdReportDialog", e2.getMessage());
        }
    }

    private View ZAy(Context context) {
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        ysVar.setBackground(com.bytedance.sdk.openadsdk.utils.par.ZAy(context, "tt_ad_report_info_bg"));
        ysVar.setOrientation(1);
        ysVar.setLayoutParams(layoutParams);
        com.bytedance.sdk.openadsdk.core.ys.qQ qQVar = new com.bytedance.sdk.openadsdk.core.ys.qQ(context);
        qQVar.setLayoutParams(new ViewGroup.LayoutParams(-1, ZAy(44.0f)));
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(ZAy(191.0f), ZAy(24.0f));
        layoutParams2.addRule(13);
        cjQ.setGravity(17);
        cjQ.setText("Ad Report");
        cjQ.setTextColor(Color.parseColor("#161823"));
        cjQ.setTextSize(1, 17.0f);
        cjQ.setLayoutParams(layoutParams2);
        this.HFI = new com.bytedance.sdk.openadsdk.core.ys.pc(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(ZAy(40.0f), ZAy(44.0f));
        layoutParams3.addRule(11);
        layoutParams3.addRule(15);
        layoutParams3.rightMargin = ZAy(8.0f);
        this.HFI.setPadding(ZAy(12.0f), ZAy(14.0f), ZAy(12.0f), ZAy(14.0f));
        this.HFI.setImageResource(hjQ.pc(context, "tt_ad_xmark"));
        this.HFI.setLayoutParams(layoutParams3);
        View view = new View(context);
        ViewGroup.LayoutParams layoutParams4 = new ViewGroup.LayoutParams(-1, ZAy(0.5f));
        view.setBackgroundColor(Color.parseColor("#1F161823"));
        view.setLayoutParams(layoutParams4);
        ScrollView scrollView = new ScrollView(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams5.leftMargin = ZAy(16.0f);
        layoutParams5.rightMargin = ZAy(16.0f);
        layoutParams5.weight = 1.0f;
        layoutParams5.setMarginStart(ZAy(16.0f));
        layoutParams5.setMarginEnd(ZAy(16.0f));
        scrollView.setLayoutParams(layoutParams5);
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar2 = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        ViewGroup.LayoutParams layoutParams6 = new ViewGroup.LayoutParams(-1, -1);
        ysVar2.setOrientation(1);
        ysVar2.setLayoutParams(layoutParams6);
        String strHFI = pOH.HFI();
        String strCjQ = pOH.CjQ();
        String str = "Android " + Build.VERSION.RELEASE;
        String str2 = Build.BRAND + " " + Build.MODEL;
        com.bytedance.sdk.openadsdk.core.ys.ys ysVarZAy = ZAy(context, "SDK version", BuildConfig.VERSION_NAME);
        com.bytedance.sdk.openadsdk.core.ys.ys ysVarZAy2 = ZAy(context, "App", strHFI);
        com.bytedance.sdk.openadsdk.core.ys.ys ysVarZAy3 = ZAy(context, "App version", strCjQ);
        com.bytedance.sdk.openadsdk.core.ys.ys ysVarZAy4 = ZAy(context, "OS", str);
        com.bytedance.sdk.openadsdk.core.ys.ys ysVarZAy5 = ZAy(context, "Device", str2);
        com.bytedance.sdk.openadsdk.core.ys.ys ysVarZAy6 = ZAy(context, "Creative info", "loading ...");
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar3 = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, ZAy(76.0f));
        ysVar3.setBackgroundColor(-1);
        ysVar3.setLayoutParams(layoutParams7);
        this.ys = new Button(context);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-1, -1);
        int iZAy = ZAy(16.0f);
        layoutParams8.setMargins(iZAy, iZAy, iZAy, iZAy);
        this.ys.setBackground(com.bytedance.sdk.openadsdk.utils.par.ZAy(context, "tt_ad_report_info_button_bg"));
        this.ys.setText("copy all");
        this.ys.setTextColor(Color.parseColor("#333333"));
        this.ys.setTextSize(14.0f);
        this.ys.setLayoutParams(layoutParams8);
        ysVar.addView(qQVar);
        qQVar.addView(cjQ);
        qQVar.addView(this.HFI);
        ysVar.addView(view);
        ysVar.addView(scrollView);
        scrollView.addView(ysVar2);
        ysVar2.addView(ysVarZAy);
        ysVar2.addView(ysVarZAy2);
        ysVar2.addView(ysVarZAy3);
        ysVar2.addView(ysVarZAy4);
        ysVar2.addView(ysVarZAy5);
        ysVar2.addView(ysVarZAy6);
        ysVar.addView(ysVar3);
        ysVar3.addView(this.ys);
        return ysVar;
    }

    private com.bytedance.sdk.openadsdk.core.ys.ys ZAy(Context context, String str, String str2) {
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, str.equals("Creative info") ? -2 : ZAy(74.0f));
        ysVar.setOrientation(1);
        ysVar.setPadding(0, ZAy(16.0f), 0, ZAy(16.0f));
        ysVar.setLayoutParams(layoutParams);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.bottomMargin = ZAy(7.0f);
        cjQ.setIncludeFontPadding(false);
        cjQ.setText(str);
        cjQ.setTextColor(Color.parseColor("#333333"));
        cjQ.setTextSize(16.0f);
        cjQ.setTypeface(Typeface.defaultFromStyle(1));
        cjQ.setLayoutParams(layoutParams2);
        ysVar.addView(cjQ);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ2 = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        if (str.equals("Creative info")) {
            this.f18393pc = cjQ2;
        }
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        cjQ2.setIncludeFontPadding(false);
        cjQ2.setTextColor(Color.parseColor("#666666"));
        cjQ2.setText(str2);
        cjQ2.setTextSize(14.0f);
        cjQ2.setLayoutParams(layoutParams3);
        ysVar.addView(cjQ2);
        return ysVar;
    }

    private int ZAy(float f5) {
        return DZJ.ed(getContext(), f5);
    }
}
