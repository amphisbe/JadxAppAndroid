package com.bytedance.sdk.shortplay.api.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.formal.shortsky.R;

/* JADX INFO: loaded from: classes2.dex */
public class PSErrorView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RetryClickListener f19080a;

    public interface RetryClickListener {
        void onClickRetry();
    }

    public PSErrorView(@NonNull Context context) {
        super(context);
        a();
    }

    public void setRetryClickListener(RetryClickListener retryClickListener) {
        this.f19080a = retryClickListener;
    }

    public PSErrorView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    private void a() {
        View.inflate(getContext(), R.layout.pssdk_view_error, this);
        ((TextView) findViewById(R.id.pssdk_error_btn)).setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.shortplay.api.view.PSErrorView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (PSErrorView.this.f19080a != null) {
                    PSErrorView.this.f19080a.onClickRetry();
                }
            }
        });
    }

    public PSErrorView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        a();
    }
}
