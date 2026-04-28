package com.bytedance.sdk.openadsdk.component.JEb;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.core.JEb;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.widget.uLe;
import com.bytedance.sdk.openadsdk.utils.DZJ;

/* JADX INFO: loaded from: classes.dex */
public class CjQ {
    private static boolean ZAy;
    private static Drawable ed;
    private uLe JXf;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private TextView f18403pc;

    public static Drawable JXf() {
        return ed;
    }

    public void ZAy(JXf jXf, hjQ hjq, float f5, float f10, boolean z3) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        if (jXf != null) {
            this.JXf = jXf.getHostAppIcon();
            this.f18403pc = jXf.getHostAppName();
            View userInfo = jXf.getUserInfo();
            if (jXf instanceof pc) {
                uLe ule = this.JXf;
                if (ule != null && (layoutParams2 = ule.getLayoutParams()) != null) {
                    if (hjq.lAz() == 1) {
                        int iEd = DZJ.ed(this.JXf.getContext(), 40.0f);
                        layoutParams2.width = iEd;
                        layoutParams2.height = iEd;
                    } else {
                        int iEd2 = DZJ.ed(this.JXf.getContext(), 30.0f);
                        layoutParams2.width = iEd2;
                        layoutParams2.height = iEd2;
                    }
                    this.JXf.setLayoutParams(layoutParams2);
                }
                if (this.f18403pc != null) {
                    if (hjq.lAz() == 1) {
                        this.f18403pc.setTextSize(30.0f);
                    } else {
                        this.f18403pc.setTextSize(24.0f);
                    }
                }
                if (userInfo != null && (layoutParams = userInfo.getLayoutParams()) != null) {
                    if (hjq.lAz() == 1) {
                        layoutParams.height = DZJ.ed(userInfo.getContext(), 107.0f);
                    } else {
                        layoutParams.height = DZJ.ed(userInfo.getContext(), 60.0f);
                    }
                    userInfo.setLayoutParams(layoutParams);
                }
            }
            if (userInfo != null) {
                userInfo.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.JEb.CjQ.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                    }
                });
            }
        }
    }

    public void ed() {
        if (ZAy) {
            return;
        }
        try {
            int iJEb = JEb.ed().JEb();
            if (iJEb != 0) {
                ed = com.bytedance.sdk.openadsdk.core.uLe.ZAy().getResources().getDrawable(iJEb);
            }
            ZAy = true;
        } catch (Throwable unused) {
            ZAy = true;
        }
    }

    public void ZAy() {
        String strCjQ = JEb.ed().CjQ();
        if (TextUtils.isEmpty(strCjQ)) {
            this.f18403pc.setVisibility(8);
        } else {
            this.f18403pc.setText(strCjQ);
        }
        ed();
        try {
            Drawable drawable = ed;
            if (drawable == null) {
                this.JXf.setVisibility(8);
                return;
            }
            this.JXf.setImageDrawable(drawable);
            if (this.f18403pc.getVisibility() == 8) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.JXf.getLayoutParams();
                marginLayoutParams.setMargins(0, 0, 0, 0);
                this.JXf.setLayoutParams(marginLayoutParams);
            }
        } catch (Throwable unused) {
            this.JXf.setVisibility(8);
        }
    }
}
