package com.bytedance.sdk.openadsdk.JXf;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.applovin.impl.N;
import com.bytedance.sdk.component.utils.hjQ;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.ss.ttm.player.C;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class QgL extends Dialog {
    private com.bytedance.sdk.openadsdk.core.ys.pc HFI;
    private com.bytedance.sdk.openadsdk.core.ys.ed JXf;
    private com.bytedance.sdk.openadsdk.core.ys.ys ZAy;
    private ZAy ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.core.ys.CjQ f18315pc;
    private final cMH qQ;
    private com.bytedance.sdk.openadsdk.core.ys.CjQ ys;

    public interface ZAy {
        void JXf();

        void ZAy();

        void ZAy(int i7, FilterWord filterWord, String str);

        void ed();
    }

    public QgL(Context context, cMH cmh) {
        super(context, hjQ.HFI(context, "tt_quick_option_dialog"));
        setCanceledOnTouchOutside(false);
        this.qQ = cmh;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        ed();
        super.dismiss();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.bytedance.sdk.openadsdk.core.ys.ys ysVarZAy = ZAy(uLe.ZAy());
        this.ZAy = ysVarZAy;
        setContentView(ysVarZAy);
        ZAy(this.ZAy);
        JXf();
        ZAy();
        pc();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        ZAy zAy = this.ed;
        if (zAy != null) {
            zAy.ZAy();
        }
    }

    private void JXf() {
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        Window window = getWindow();
        if (window != null) {
            if (window.getDecorView() != null) {
                window.getDecorView().setPadding(0, 0, 0, 0);
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
            window.setGravity(80);
        }
    }

    private void ZAy(View view) {
        ZAy((EditText) this.JXf);
        cMH cmh = this.qQ;
        if (cmh != null) {
            String strQQ = cmh.qQ();
            if (!TextUtils.isEmpty(strQQ)) {
                this.JXf.setText(strQQ);
                this.f18315pc.setText(String.format(Locale.getDefault(), "%d%s", Integer.valueOf(strQQ.length()), "/200"));
            }
            this.ys.setEnabled(!TextUtils.isEmpty(strQQ));
        }
        this.ys.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.JXf.QgL.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                String string = QgL.this.JXf.getText().toString();
                if (QgL.this.ed != null) {
                    QgL.this.ed.ZAy(4, cMH.ZAy, string);
                }
                QgL.this.dismiss();
            }
        });
        this.HFI.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.JXf.QgL.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (QgL.this.ed != null) {
                    QgL.this.ed.ed();
                }
                QgL.this.dismiss();
            }
        });
        this.JXf.addTextChangedListener(new TextWatcher() { // from class: com.bytedance.sdk.openadsdk.JXf.QgL.3
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i7, int i9, int i10) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i7, int i9, int i10) {
                com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ;
                int iRound = Math.round(charSequence.length());
                QgL.this.f18315pc.setText(N.i(iRound, "/200"));
                boolean z3 = true;
                if (iRound <= 0) {
                    cjQ = QgL.this.ys;
                    if (QgL.this.qQ == null || TextUtils.isEmpty(QgL.this.qQ.qQ())) {
                        z3 = false;
                    }
                } else if (QgL.this.ys.isEnabled()) {
                    return;
                } else {
                    cjQ = QgL.this.ys;
                }
                cjQ.setEnabled(z3);
            }
        });
    }

    private void pc() {
        setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.bytedance.sdk.openadsdk.JXf.QgL.5
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                if (QgL.this.ed != null) {
                    QgL.this.ed.JXf();
                }
            }
        });
    }

    public void ed() {
        InputMethodManager inputMethodManager;
        com.bytedance.sdk.openadsdk.core.ys.ed edVar = this.JXf;
        if (edVar == null || (inputMethodManager = (InputMethodManager) edVar.getContext().getSystemService("input_method")) == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(this.ZAy.getWindowToken(), 0);
    }

    public static void ZAy(EditText editText) {
        editText.setFilters(new InputFilter[]{new InputFilter() { // from class: com.bytedance.sdk.openadsdk.JXf.QgL.4
            @Override // android.text.InputFilter
            public CharSequence filter(CharSequence charSequence, int i7, int i9, Spanned spanned, int i10, int i11) {
                while (i7 < i9) {
                    int type = Character.getType(charSequence.charAt(i7));
                    if (type == 19 || type == 28) {
                        return "";
                    }
                    i7++;
                }
                return null;
            }
        }, new InputFilter.LengthFilter(200)});
    }

    public void ZAy(ZAy zAy) {
        this.ed = zAy;
    }

    public void ZAy() {
        com.bytedance.sdk.openadsdk.core.ys.ed edVar = this.JXf;
        if (edVar == null) {
            return;
        }
        edVar.requestFocus();
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(5);
        }
    }

    public void ZAy(String str, com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        cMH cmh = this.qQ;
        if (cmh != null) {
            cmh.ZAy(str, hjq);
        }
    }

    private com.bytedance.sdk.openadsdk.core.ys.ys ZAy(Context context) {
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        ysVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        ysVar.setOrientation(1);
        ysVar.setBackground(com.bytedance.sdk.openadsdk.utils.par.ZAy(context, "tt_dislike_dialog_bg"));
        com.bytedance.sdk.openadsdk.core.ys.qQ qQVar = new com.bytedance.sdk.openadsdk.core.ys.qQ(context);
        qQVar.setLayoutParams(new LinearLayout.LayoutParams(-1, DZJ.ed(context, 48.0f)));
        this.HFI = new com.bytedance.sdk.openadsdk.core.ys.pc(context);
        int iEd = DZJ.ed(context, 24.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iEd, iEd);
        layoutParams.addRule(16);
        layoutParams.addRule(11);
        int iEd2 = DZJ.ed(context, 10.0f);
        layoutParams.topMargin = iEd2;
        layoutParams.rightMargin = iEd2;
        this.HFI.setLayoutParams(layoutParams);
        this.HFI.setClickable(true);
        this.HFI.setFocusable(true);
        this.HFI.setImageDrawable(com.bytedance.sdk.openadsdk.utils.par.ZAy(context, "tt_titlebar_close_seletor"));
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(16);
        layoutParams2.topMargin = DZJ.ed(context, 12.0f);
        cjQ.setLayoutParams(layoutParams2);
        cjQ.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        cjQ.setGravity(17);
        cjQ.setSingleLine(true);
        cjQ.setText(hjQ.ZAy(context, "tt_other_reason"));
        cjQ.setTextColor(Color.parseColor("#161823"));
        cjQ.setTextSize(15.0f);
        cjQ.setTypeface(Typeface.defaultFromStyle(0));
        View view = new View(context);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, DZJ.ed(context, 0.5f)));
        view.setBackgroundColor(Color.argb(51, 22, 24, 35));
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar2 = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        ysVar2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        ysVar2.setOrientation(1);
        com.bytedance.sdk.openadsdk.core.ys.ed edVar = new com.bytedance.sdk.openadsdk.core.ys.ed(context);
        this.JXf = edVar;
        edVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(200), new InputFilter.AllCaps()});
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.leftMargin = DZJ.ed(context, 16.0f);
        layoutParams3.rightMargin = DZJ.ed(context, 16.0f);
        layoutParams3.topMargin = DZJ.ed(context, 11.5f);
        this.JXf.setLayoutParams(layoutParams3);
        this.JXf.setLines(4);
        this.JXf.setGravity(48);
        this.JXf.setTextSize(15.0f);
        this.JXf.setTextColor(Color.rgb(22, 24, 35));
        this.JXf.setHintTextColor(Color.parseColor("#57161823"));
        this.JXf.setBackground(null);
        this.JXf.setImeOptions(C.ENCODING_PCM_MU_LAW);
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar3 = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        int iEd3 = DZJ.ed(context, 16.0f);
        int iEd4 = DZJ.ed(context, 17.0f);
        ysVar3.setPadding(iEd3, iEd4, iEd3, iEd4);
        ysVar3.setLayoutParams(layoutParams4);
        ysVar3.setOrientation(0);
        this.f18315pc = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, -2);
        layoutParams5.weight = 1.0f;
        layoutParams5.gravity = 8388611;
        this.f18315pc.setLayoutParams(layoutParams5);
        this.f18315pc.setText("0/200");
        this.f18315pc.setGravity(8388611);
        this.f18315pc.setTextColor(Color.parseColor("#57161823"));
        this.f18315pc.setTextSize(15.0f);
        this.ys = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.gravity = 8388613;
        this.ys.setLayoutParams(layoutParams6);
        this.ys.setTextSize(14.0f);
        this.ys.setTextColor(-1);
        this.ys.setVisibility(0);
        this.ys.setSingleLine(true);
        int iEd5 = DZJ.ed(context, 27.0f);
        int iEd6 = DZJ.ed(context, 5.0f);
        this.ys.setPadding(iEd5, iEd6, iEd5, iEd6);
        int iEd7 = DZJ.ed(context, 6.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        float f5 = iEd7;
        gradientDrawable.setCornerRadius(f5);
        int iRgb = Color.rgb(254, 44, 85);
        gradientDrawable.setColor(iRgb);
        gradientDrawable.setAlpha(102);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(f5);
        gradientDrawable2.setColor(iRgb);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_enabled}, gradientDrawable2);
        stateListDrawable.addState(new int[0], gradientDrawable);
        this.ys.setBackground(stateListDrawable);
        this.ys.setText(hjQ.ZAy(context, "tt_done"));
        this.ys.setEnabled(false);
        ysVar.addView(qQVar);
        ysVar.addView(view);
        ysVar.addView(ysVar2);
        qQVar.addView(this.HFI);
        qQVar.addView(cjQ);
        ysVar2.addView(this.JXf);
        ysVar2.addView(ysVar3);
        ysVar3.addView(this.f18315pc);
        ysVar3.addView(this.ys);
        return ysVar;
    }
}
