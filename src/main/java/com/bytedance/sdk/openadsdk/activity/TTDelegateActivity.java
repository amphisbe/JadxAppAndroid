package com.bytedance.sdk.openadsdk.activity;

import Z1.a;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import com.bytedance.sdk.component.utils.GEA;
import com.bytedance.sdk.openadsdk.core.JXf.qQ;
import com.bytedance.sdk.openadsdk.core.Ztl;
import com.bytedance.sdk.openadsdk.core.bzE;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uH;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.ss.ttm.player.C;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class TTDelegateActivity extends TTBaseActivity {

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private static final Map<String, qQ.ZAy> f18350pc = a.s();
    private Ztl JXf;
    hjQ ZAy = null;
    private Intent ed;

    private void pc() {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = 0.0f;
        window.setAttributes(attributes);
    }

    private void ys() {
        String strAe;
        String strZAy;
        String stringExtra;
        int intExtra = this.ed.getIntExtra("type", 0);
        if (intExtra != 1) {
            if (intExtra != 6) {
                finish();
                return;
            }
            if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
                strAe = this.ed.getStringExtra("ext_info");
                strZAy = this.ed.getStringExtra("filter_words");
                stringExtra = this.ed.getStringExtra("creative_info");
            } else {
                if (this.ZAy == null) {
                    this.ZAy = uH.ZAy().ZAy(uH.ZAy(this.ed));
                }
                hjQ hjq = this.ZAy;
                if (hjq == null) {
                    finish();
                    return;
                } else {
                    strAe = hjq.ae();
                    strZAy = com.bytedance.sdk.openadsdk.tool.ZAy.ZAy(this.ZAy.bZe());
                    stringExtra = "";
                }
            }
            ZAy(strAe, strZAy, this.ed.getStringExtra("closed_listener_key"), stringExtra, this.ZAy);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!bzE.ys()) {
            finish();
            return;
        }
        pc();
        this.ed = getIntent();
        if (uLe.ZAy() == null) {
            uLe.ed(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Ztl ztl = this.JXf;
        if (ztl != null) {
            ztl.ed();
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (uLe.ZAy() == null) {
            uLe.ed(this);
        }
        setIntent(intent);
        this.ed = intent;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Ztl ztl = this.JXf;
        if ((ztl == null || ((com.bytedance.sdk.openadsdk.JXf.JXf) ztl).ZAy == null || !((com.bytedance.sdk.openadsdk.JXf.JXf) ztl).ZAy.isShowing()) && this.ed != null) {
            ys();
        }
    }

    public static void ZAy(hjQ hjq, String str, qQ.ZAy zAy) {
        if (hjq == null) {
            return;
        }
        Intent intent = new Intent(uLe.ZAy(), (Class<?>) TTDelegateActivity.class);
        intent.addFlags(C.ENCODING_PCM_MU_LAW);
        intent.putExtra("type", 6);
        intent.putExtra("closed_listener_key", str);
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            intent.putExtra("ext_info", hjq.ae());
            intent.putExtra("filter_words", com.bytedance.sdk.openadsdk.tool.ZAy.ZAy(hjq.bZe()));
            intent.putExtra("creative_info", hjq.Hfu().toString());
        } else {
            intent.putExtra("meta_index", uH.ZAy().ZAy(hjq));
        }
        if (zAy != null) {
            if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
                com.bytedance.sdk.openadsdk.core.JEb.ed().ZAy(str, zAy);
            } else {
                f18350pc.put(str, zAy);
            }
        }
        com.bytedance.sdk.component.utils.ed.ZAy(uLe.ZAy(), intent, null);
    }

    public static void ZAy(hjQ hjq, String str) {
        ZAy(hjq, str, null);
    }

    private void ZAy(String str, String str2, final String str3, String str4, hjQ hjq) {
        if (str2 != null && str != null && this.JXf == null) {
            com.bytedance.sdk.openadsdk.JXf.JXf jXf = new com.bytedance.sdk.openadsdk.JXf.JXf(this, str, com.bytedance.sdk.openadsdk.tool.ZAy.ZAy(str2), str4, hjq);
            this.JXf = jXf;
            jXf.ZAy(str3);
            this.JXf.ZAy(new Ztl.ZAy() { // from class: com.bytedance.sdk.openadsdk.activity.TTDelegateActivity.1
                @Override // com.bytedance.sdk.openadsdk.core.Ztl.ZAy
                public void ZAy(int i7, String str5) {
                    qQ.ZAy zAyYs;
                    if (TTDelegateActivity.f18350pc != null && TTDelegateActivity.f18350pc.size() > 0 && !TextUtils.isEmpty(str3) && !com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
                        qQ.ZAy zAy = (qQ.ZAy) TTDelegateActivity.f18350pc.get(str3);
                        if (zAy != null) {
                            zAy.ZAy();
                        }
                    } else if (!TextUtils.isEmpty(str3) && (zAyYs = com.bytedance.sdk.openadsdk.core.JEb.ed().ys(str3)) != null) {
                        zAyYs.ZAy();
                        com.bytedance.sdk.openadsdk.core.JEb.ed().HFI(str3);
                    }
                    TTDelegateActivity.this.ZAy(str3);
                    TTDelegateActivity.this.finish();
                }

                @Override // com.bytedance.sdk.openadsdk.core.Ztl.ZAy
                public void ZAy() {
                    if (!((com.bytedance.sdk.openadsdk.JXf.JXf) TTDelegateActivity.this.JXf).JXf()) {
                        TTDelegateActivity.this.ZAy(str3);
                        TTDelegateActivity.this.finish();
                    }
                    ((com.bytedance.sdk.openadsdk.JXf.JXf) TTDelegateActivity.this.JXf).ZAy(false);
                }
            });
        }
        Ztl ztl = this.JXf;
        if (ztl != null) {
            ztl.ZAy();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(String str) {
        Map<String, qQ.ZAy> map = f18350pc;
        if (map == null || TextUtils.isEmpty(str)) {
            return;
        }
        map.remove(str);
        if (GEA.pc()) {
            map.size();
        }
    }
}
