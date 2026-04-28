package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.window.OnBackInvokedCallback;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.utils.hjQ;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public class TTBaseActivity extends Activity {
    protected boolean CjQ = false;
    private OnBackInvokedCallback ZAy;

    public static class ZAy implements OnBackInvokedCallback {
        private final WeakReference<TTBaseActivity> ZAy;

        public ZAy(TTBaseActivity tTBaseActivity) {
            this.ZAy = new WeakReference<>(tTBaseActivity);
        }

        public void onBackInvoked() {
            TTBaseActivity tTBaseActivity = this.ZAy.get();
            if (tTBaseActivity != null) {
                tTBaseActivity.ed();
            }
        }
    }

    public void JXf(boolean z3) {
        this.CjQ = z3;
    }

    public boolean ZAy() {
        return false;
    }

    public void ed() {
        onBackPressed();
    }

    @Override // android.app.Activity
    public void finish() {
        try {
            super.finish();
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (ZAy() && hjQ.ZAy()) {
            this.ZAy = new ZAy(this);
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.ZAy);
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (!hjQ.ZAy() || this.ZAy == null) {
            return;
        }
        getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.ZAy);
        this.ZAy = null;
    }

    @Override // android.app.Activity
    public void onPause() {
        if (Build.VERSION.SDK_INT < 33) {
            super.onPause();
            return;
        }
        try {
            try {
                super.onPause();
            } catch (IllegalArgumentException unused) {
                Field declaredField = Activity.class.getDeclaredField("mCalled");
                declaredField.setAccessible(true);
                declaredField.set(this, Boolean.TRUE);
            }
        } catch (Exception unused2) {
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        if (Build.VERSION.SDK_INT > 28) {
            super.onResume();
            return;
        }
        try {
            super.onResume();
        } catch (IllegalArgumentException e2) {
            VN.ZAy("TTBaseActivity", "super.onResume() run fail", e2);
            try {
                Field declaredField = Activity.class.getDeclaredField("mCalled");
                declaredField.setAccessible(true);
                declaredField.set(this, Boolean.TRUE);
            } catch (Exception e10) {
                VN.ZAy("TTBaseActivity", "onResume set mCalled fail", e10);
            }
        }
    }
}
