package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.Button;
import com.bytedance.sdk.component.utils.hjQ;
import com.bytedance.sdk.openadsdk.utils.DZJ;

/* JADX INFO: loaded from: classes.dex */
public class qQ extends Button {
    public qQ(Context context) {
        super(context);
        ZAy();
    }

    private void ZAy() {
        setId(com.bytedance.sdk.openadsdk.utils.NJ.igG);
        Context context = getContext();
        setLayoutParams(new ViewGroup.LayoutParams(-1, DZJ.ed(context, 48.0f)));
        setBackground(com.bytedance.sdk.openadsdk.utils.par.ZAy(context, "tt_browser_download_selector"));
        setText(hjQ.ZAy(context, "tt_video_download_apk"));
        setTextColor(-1);
        setTextSize(2, 16.0f);
    }
}
