package com.mbridge.msdk.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.applovin.impl.N;
import com.mbridge.msdk.foundation.tools.e1;
import com.mbridge.msdk.foundation.tools.h0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes3.dex */
public class MBFeedBackDialog extends Dialog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Button f30539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Button f30540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LinearLayout f30541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.mbridge.msdk.widget.dialog.b f30542d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Button f30543e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f30544f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f30545g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f30546h;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (MBFeedBackDialog.this.f30542d != null) {
                MBFeedBackDialog.this.f30542d.b();
            }
            MBFeedBackDialog.this.dismiss();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (MBFeedBackDialog.this.f30542d != null) {
                MBFeedBackDialog.this.f30542d.a();
            }
            MBFeedBackDialog.this.dismiss();
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MBFeedBackDialog.this.dismiss();
            if (MBFeedBackDialog.this.f30542d != null) {
                MBFeedBackDialog.this.f30542d.c();
            }
        }
    }

    public class d implements DialogInterface.OnCancelListener {
        public d() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            if (MBFeedBackDialog.this.f30542d != null) {
                MBFeedBackDialog.this.f30542d.a();
            }
        }
    }

    public MBFeedBackDialog(Context context, com.mbridge.msdk.widget.dialog.b bVar) {
        super(context);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        requestWindowFeature(1);
        View viewInflate = LayoutInflater.from(context).inflate(h0.a(context, "mbridge_cm_feedbackview", TtmlNode.TAG_LAYOUT), (ViewGroup) null);
        setDialogWidthAndHeight(0.5f, 0.8f);
        this.f30542d = bVar;
        if (viewInflate != null) {
            setContentView(viewInflate);
            try {
                this.f30544f = (TextView) viewInflate.findViewById(h0.a(context, "mbridge_video_common_alertview_titleview", "id"));
            } catch (Exception e2) {
                p0.a("MBAlertDialog", e2.getMessage());
            }
            try {
                this.f30541c = (LinearLayout) viewInflate.findViewById(h0.a(context, "mbridge_video_common_alertview_contentview", "id"));
                this.f30540b = (Button) viewInflate.findViewById(h0.a(context, "mbridge_video_common_alertview_confirm_button", "id"));
                this.f30539a = (Button) viewInflate.findViewById(h0.a(context, "mbridge_video_common_alertview_cancel_button", "id"));
                this.f30543e = (Button) viewInflate.findViewById(h0.a(context, "mbridge_video_common_alertview_private_action_button", "id"));
            } catch (Exception e10) {
                p0.a("MBAlertDialog", e10.getMessage());
            }
        }
        setCanceledOnTouchOutside(false);
        setCancelable(false);
        a();
    }

    public static boolean isScreenOrientationPortrait(Context context) {
        return context.getResources().getConfiguration().orientation == 1;
    }

    public void clear() {
        if (this.f30542d != null) {
            this.f30542d = null;
        }
    }

    public com.mbridge.msdk.widget.dialog.b getListener() {
        return this.f30542d;
    }

    public void hideNavigationBar(Window window) {
        if (window != null) {
            window.setFlags(1024, 1024);
            window.addFlags(67108864);
            window.getDecorView().setSystemUiVisibility(4098);
            e1.a(window);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setLayout(-1, -1);
            window.setGravity(17);
        }
    }

    public void setCancelButtonClickable(boolean z3) {
        Button button = this.f30539a;
        if (button != null) {
            button.setClickable(z3);
            if (z3) {
                this.f30539a.setBackgroundResource(getContext().getResources().getIdentifier("mbridge_cm_feedback_choice_btn_bg_pressed", "drawable", com.mbridge.msdk.foundation.controller.c.m().h()));
                this.f30539a.setAlpha(1.0f);
            } else {
                this.f30539a.setBackgroundResource(getContext().getResources().getIdentifier("mbridge_cm_feedback_choice_btn_bg_pressed", "drawable", com.mbridge.msdk.foundation.controller.c.m().h()));
                this.f30539a.setAlpha(0.4f);
            }
        }
    }

    public void setCancelText(String str) {
        Button button = this.f30539a;
        if (button != null) {
            button.setText(str);
        }
    }

    public void setConfirmText(String str) {
    }

    public void setContent(ViewGroup viewGroup) {
        LinearLayout linearLayout = this.f30541c;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            ViewGroup viewGroup2 = (ViewGroup) viewGroup.getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(viewGroup);
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
            layoutParams.leftMargin = N.a(16.0f);
            layoutParams.rightMargin = N.a(16.0f);
            layoutParams.topMargin = N.a(3.0f);
            layoutParams.bottomMargin = N.a(3.0f);
            this.f30541c.addView(viewGroup, layoutParams);
        }
    }

    public void setDialogWidthAndHeight(float f5, float f10) {
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        if (!isScreenOrientationPortrait(getContext())) {
            this.f30546h = displayMetrics.heightPixels;
            this.f30545g = displayMetrics.widthPixels;
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.width = (int) (this.f30545g * f5);
            attributes.height = -1;
            attributes.gravity = 17;
            getWindow().setAttributes(attributes);
            return;
        }
        this.f30546h = displayMetrics.widthPixels;
        this.f30545g = displayMetrics.heightPixels;
        WindowManager.LayoutParams attributes2 = getWindow().getAttributes();
        attributes2.width = -1;
        attributes2.height = (int) (this.f30545g * f10);
        attributes2.gravity = 80;
        getWindow().setAttributes(attributes2);
    }

    public void setListener(com.mbridge.msdk.widget.dialog.b bVar) {
        this.f30542d = bVar;
    }

    public void setPrivacyText(String str) {
        Button button = this.f30543e;
        if (button != null) {
            button.setText(str);
        }
    }

    public void setTitle(String str) {
        TextView textView = this.f30544f;
        if (textView != null) {
            textView.setText(str);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        try {
            getWindow().setFlags(8, 8);
            super.show();
            hideNavigationBar(getWindow());
            getWindow().clearFlags(8);
        } catch (Exception e2) {
            p0.b("MBAlertDialog", e2.getMessage());
            super.show();
        }
    }

    private void a() {
        Button button = this.f30539a;
        if (button != null) {
            button.setOnClickListener(new a());
        }
        Button button2 = this.f30540b;
        if (button2 != null) {
            button2.setOnClickListener(new b());
        }
        Button button3 = this.f30543e;
        if (button3 != null) {
            button3.setOnClickListener(new c());
        }
        setOnCancelListener(new d());
    }
}
