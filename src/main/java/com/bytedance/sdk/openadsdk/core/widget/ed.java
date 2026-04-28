package com.bytedance.sdk.openadsdk.core.widget;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.window.OnBackInvokedCallback;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.component.utils.hjQ;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class ed extends Dialog {
    private final Context CjQ;
    private boolean GEA;
    private com.bytedance.sdk.openadsdk.core.ys.ZAy HFI;
    private String JEb;
    private com.bytedance.sdk.openadsdk.core.ys.CjQ JXf;
    private String QgL;
    private int TH;
    public InterfaceC0140ed ZAy;
    private OnBackInvokedCallback bzE;
    private String cMH;
    private com.bytedance.sdk.openadsdk.core.ys.pc ed;
    private String par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.core.ys.CjQ f18608pc;
    private View qQ;
    private com.bytedance.sdk.openadsdk.core.ys.ZAy ys;

    public static class ZAy implements OnBackInvokedCallback {
        private final WeakReference<ed> ZAy;

        public ZAy(ed edVar) {
            this.ZAy = new WeakReference<>(edVar);
        }

        public void onBackInvoked() {
            ed edVar = this.ZAy.get();
            if (edVar != null) {
                VN.ZAy("CustomCommonDialog", "onBackInvoked");
                edVar.onBackPressed();
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.widget.ed$ed, reason: collision with other inner class name */
    public interface InterfaceC0140ed {
        void ZAy();

        void ed();
    }

    public ed(Context context) {
        super(context, hjQ.HFI(context, "tt_custom_dialog"));
        this.TH = -1;
        this.GEA = false;
        this.CjQ = context;
    }

    private void JXf() {
        if (this.bzE == null || !com.bytedance.sdk.openadsdk.utils.hjQ.ZAy()) {
            return;
        }
        VN.ZAy("CustomCommonDialog", "isAtLeastT unregisterOnBackInvokedCallback");
        getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.bzE);
    }

    private void ZAy() {
        this.HFI.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.ed.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                InterfaceC0140ed interfaceC0140ed = ed.this.ZAy;
                if (interfaceC0140ed != null) {
                    interfaceC0140ed.ZAy();
                }
            }
        });
        this.ys.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.ed.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                InterfaceC0140ed interfaceC0140ed = ed.this.ZAy;
                if (interfaceC0140ed != null) {
                    interfaceC0140ed.ed();
                }
            }
        });
    }

    private void ed() {
        if (TextUtils.isEmpty(this.cMH)) {
            this.JXf.setVisibility(8);
        } else {
            this.JXf.setText(this.cMH);
            this.JXf.setVisibility(0);
        }
        if (!TextUtils.isEmpty(this.JEb)) {
            this.f18608pc.setText(this.JEb);
        }
        if (TextUtils.isEmpty(this.par)) {
            this.HFI.setText(hjQ.ZAy(com.bytedance.sdk.openadsdk.core.uLe.ZAy(), "tt_postive_txt"));
        } else {
            this.HFI.setText(this.par);
        }
        if (TextUtils.isEmpty(this.QgL)) {
            this.ys.setText(hjQ.ZAy(com.bytedance.sdk.openadsdk.core.uLe.ZAy(), "tt_negtive_txt"));
        } else {
            this.ys.setText(this.QgL);
        }
        int i7 = this.TH;
        if (i7 != -1) {
            this.ed.setImageResource(i7);
            this.ed.setVisibility(0);
        } else {
            this.ed.setVisibility(8);
        }
        if (this.GEA) {
            this.qQ.setVisibility(8);
            this.ys.setVisibility(8);
        } else {
            this.ys.setVisibility(0);
            this.qQ.setVisibility(0);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        JXf();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        VN.ZAy("CustomCommonDialog", "onBackPressed");
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(ZAy(this.CjQ));
        if (com.bytedance.sdk.openadsdk.utils.hjQ.ZAy()) {
            VN.ZAy("CustomCommonDialog", "isAtLeastT registerOnBackInvokedCallback");
            this.bzE = new ZAy(this);
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.bzE);
        }
        setCanceledOnTouchOutside(false);
        ed();
        ZAy();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        ed();
    }

    private View ZAy(Context context) {
        com.bytedance.sdk.openadsdk.core.ys.qQ qQVar = new com.bytedance.sdk.openadsdk.core.ys.qQ(context);
        qQVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        ysVar.setMinimumWidth(ZAy(260.0f));
        ysVar.setPadding(0, ZAy(32.0f), 0, 0);
        ysVar.setBackground(com.bytedance.sdk.openadsdk.utils.par.ZAy(context, "tt_custom_dialog_bg"));
        ysVar.setOrientation(1);
        ysVar.setLayoutParams(layoutParams);
        this.JXf = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        layoutParams2.leftMargin = ZAy(16.0f);
        layoutParams2.rightMargin = ZAy(16.0f);
        layoutParams2.bottomMargin = ZAy(16.0f);
        this.JXf.setGravity(17);
        this.JXf.setVisibility(0);
        this.JXf.setTextColor(Color.parseColor("#333333"));
        this.JXf.setTextSize(18.0f);
        this.JXf.setLayoutParams(layoutParams2);
        this.ed = new com.bytedance.sdk.openadsdk.core.ys.pc(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 17;
        layoutParams3.leftMargin = ZAy(16.0f);
        layoutParams3.rightMargin = ZAy(16.0f);
        layoutParams3.bottomMargin = ZAy(10.0f);
        this.ed.setMaxHeight(ZAy(150.0f));
        this.ed.setMaxWidth(ZAy(150.0f));
        this.ed.setVisibility(0);
        this.ed.setLayoutParams(layoutParams3);
        this.f18608pc = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.leftMargin = ZAy(20.0f);
        layoutParams4.rightMargin = ZAy(20.0f);
        this.f18608pc.setGravity(17);
        this.f18608pc.setLineSpacing(ZAy(3.0f), 1.2f);
        this.f18608pc.setTextSize(18.0f);
        this.f18608pc.setTextColor(Color.parseColor("#000000"));
        this.f18608pc.setLayoutParams(layoutParams4);
        View view = new View(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, 1);
        layoutParams5.topMargin = ZAy(32.0f);
        view.setBackgroundColor(Color.parseColor("#E4E4E4"));
        view.setLayoutParams(layoutParams5);
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar2 = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
        ysVar2.setOrientation(0);
        ysVar2.setLayoutParams(layoutParams6);
        com.bytedance.sdk.openadsdk.core.ys.ZAy zAy = new com.bytedance.sdk.openadsdk.core.ys.ZAy(context);
        this.ys = zAy;
        zAy.setId(520093718);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(0, -2);
        layoutParams7.leftMargin = ZAy(10.0f);
        layoutParams7.weight = 1.0f;
        this.ys.setPadding(0, ZAy(16.0f), 0, ZAy(16.0f));
        this.ys.setBackground(null);
        this.ys.setGravity(17);
        this.ys.setSingleLine(true);
        this.ys.setTextColor(Color.parseColor("#999999"));
        this.ys.setTextSize(16.0f);
        this.ys.setLayoutParams(layoutParams7);
        this.qQ = new View(context);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(1, -1);
        this.qQ.setBackgroundColor(Color.parseColor("#E4E4E4"));
        this.qQ.setLayoutParams(layoutParams8);
        this.HFI = new com.bytedance.sdk.openadsdk.core.ys.ZAy(context);
        this.ys.setId(520093719);
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(0, -2);
        layoutParams9.rightMargin = ZAy(10.0f);
        layoutParams9.weight = 1.0f;
        this.HFI.setPadding(0, ZAy(16.0f), 0, ZAy(16.0f));
        this.HFI.setBackground(null);
        this.HFI.setGravity(17);
        this.HFI.setSingleLine(true);
        this.HFI.setTextColor(Color.parseColor("#38ADFF"));
        this.HFI.setTextSize(16.0f);
        this.HFI.setLayoutParams(layoutParams9);
        qQVar.addView(ysVar);
        ysVar.addView(this.JXf);
        ysVar.addView(this.ed);
        ysVar.addView(this.f18608pc);
        ysVar.addView(view);
        ysVar.addView(ysVar2);
        ysVar2.addView(this.ys);
        ysVar2.addView(this.qQ);
        ysVar2.addView(this.HFI);
        return qQVar;
    }

    public ed JXf(String str) {
        this.QgL = str;
        return this;
    }

    public ed ed(String str) {
        this.par = str;
        return this;
    }

    private int ZAy(float f5) {
        return DZJ.ed(getContext(), f5);
    }

    public ed ZAy(InterfaceC0140ed interfaceC0140ed) {
        this.ZAy = interfaceC0140ed;
        return this;
    }

    public ed ZAy(String str) {
        this.JEb = str;
        return this;
    }
}
