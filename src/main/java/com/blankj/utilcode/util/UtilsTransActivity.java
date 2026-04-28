package com.blankj.utilcode.util;

import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import androidx.appcompat.app.AppCompatActivity;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class UtilsTransActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f16560a = new HashMap();

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (f16560a.get(this) == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        throw new ClassCastException();
    }

    @Override // androidx.fragment.app.N, d.AbstractActivityC3295p, android.app.Activity
    public final void onActivityResult(int i7, int i9, Intent intent) {
        super.onActivityResult(i7, i9, intent);
        if (f16560a.get(this) != null) {
            throw new ClassCastException();
        }
    }

    @Override // androidx.fragment.app.N, d.AbstractActivityC3295p, B.AbstractActivityC0336m, android.app.Activity
    public final void onCreate(Bundle bundle) {
        overridePendingTransition(0, 0);
        getIntent().getSerializableExtra("extra_delegate");
        super.onCreate(bundle);
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.N, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (f16560a.get(this) != null) {
            throw new ClassCastException();
        }
    }

    @Override // androidx.fragment.app.N, android.app.Activity
    public final void onPause() {
        overridePendingTransition(0, 0);
        super.onPause();
        if (f16560a.get(this) != null) {
            throw new ClassCastException();
        }
    }

    @Override // androidx.fragment.app.N, d.AbstractActivityC3295p, android.app.Activity
    public final void onRequestPermissionsResult(int i7, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i7, strArr, iArr);
        if (f16560a.get(this) != null) {
            throw new ClassCastException();
        }
    }

    @Override // androidx.fragment.app.N, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (f16560a.get(this) != null) {
            throw new ClassCastException();
        }
    }

    @Override // d.AbstractActivityC3295p, B.AbstractActivityC0336m, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (f16560a.get(this) != null) {
            throw new ClassCastException();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.N, android.app.Activity
    public final void onStart() {
        super.onStart();
        if (f16560a.get(this) != null) {
            throw new ClassCastException();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.N, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (f16560a.get(this) != null) {
            throw new ClassCastException();
        }
    }
}
