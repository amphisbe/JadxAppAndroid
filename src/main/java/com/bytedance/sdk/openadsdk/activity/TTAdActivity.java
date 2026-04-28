package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.os.Bundle;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uH;
import com.bytedance.sdk.openadsdk.utils.GEA;

/* JADX INFO: loaded from: classes.dex */
public class TTAdActivity extends TTBaseActivity {
    private ed ZAy;

    private void JXf() {
        ed edVar = this.ZAy;
        if (edVar == null) {
            super.onBackPressed();
        } else {
            edVar.HFI();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public boolean ZAy() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public void ed() {
        JXf();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ed edVar = this.ZAy;
        if (edVar != null) {
            edVar.ZAy((Activity) this);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        JXf();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.bytedance.sdk.openadsdk.ZAy.ys.ZAy zAyEd = uH.ZAy().ed();
        com.bytedance.sdk.openadsdk.ZAy.JXf.ed edVarJXf = uH.ZAy().JXf();
        hjQ hjqZAy = com.bytedance.sdk.openadsdk.component.reward.ZAy.ed.ZAy(getIntent(), bundle, (com.bytedance.sdk.openadsdk.core.QgL.pc.ed) null);
        if (hjqZAy == null) {
            finish();
            return;
        }
        ed edVar = new ed(this, hjqZAy);
        this.ZAy = edVar;
        edVar.ZAy(this, bundle, zAyEd, edVarJXf);
        com.bytedance.sdk.openadsdk.utils.ed.ZAy(hjqZAy);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ed edVar = this.ZAy;
        if (edVar != null) {
            edVar.ys(this);
        }
        uH.ZAy().ZAy((com.bytedance.sdk.openadsdk.ZAy.ys.ZAy) null);
        uH.ZAy().ZAy((com.bytedance.sdk.openadsdk.ZAy.JXf.ed) null);
        GEA.ZAy();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ed edVar = this.ZAy;
        if (edVar != null) {
            edVar.JXf(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ed edVar = this.ZAy;
        if (edVar != null) {
            edVar.ed(this);
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ed edVar = this.ZAy;
        if (edVar != null) {
            edVar.ZAy(this, bundle);
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        ed edVar = this.ZAy;
        if (edVar != null) {
            edVar.ZAy(this);
        }
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        ed edVar = this.ZAy;
        if (edVar != null) {
            edVar.pc(this);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z3) {
        super.onWindowFocusChanged(z3);
        ed edVar = this.ZAy;
        if (edVar != null) {
            edVar.ZAy(z3);
        }
    }
}
