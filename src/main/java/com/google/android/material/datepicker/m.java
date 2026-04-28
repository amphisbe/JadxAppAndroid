package com.google.android.material.datepicker;

import M.AbstractC0561e0;
import M.M0;
import M.O0;
import M.S;
import R0.C0618a;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0786y;
import com.formal.shortsky.R;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import k6.AbstractC3777b;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes3.dex */
public final class m<S> extends DialogInterfaceOnCancelListenerC0786y {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final LinkedHashSet f20231E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final LinkedHashSet f20232F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public int f20233G;
    public t H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public b f20234I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public l f20235J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public int f20236K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public CharSequence f20237L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f20238M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public int f20239N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public int f20240O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public CharSequence f20241P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f20242Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public CharSequence f20243R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public int f20244S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public CharSequence f20245T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f20246U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public CharSequence f20247V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public TextView f20248W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public CheckableImageButton f20249X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public Z5.g f20250Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f20251Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public CharSequence f20252a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public CharSequence f20253b0;

    public m() {
        new LinkedHashSet();
        new LinkedHashSet();
        this.f20231E = new LinkedHashSet();
        this.f20232F = new LinkedHashSet();
    }

    public static int m(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_content_padding);
        Calendar calendarC = x.c();
        calendarC.set(5, 1);
        Calendar calendarB = x.b(calendarC);
        calendarB.get(2);
        calendarB.get(1);
        int maximum = calendarB.getMaximum(7);
        calendarB.getActualMaximum(5);
        calendarB.getTimeInMillis();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.mtrl_calendar_day_width) * maximum;
        return ((maximum - 1) * resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_horizontal_padding)) + dimensionPixelSize + (dimensionPixelOffset * 2);
    }

    public static boolean n(Context context, int i7) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(AbstractC3777b.z(context, R.attr.materialCalendarStyle, l.class.getCanonicalName()).data, new int[]{i7});
        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z3;
    }

    public final void l() {
        if (getArguments().getParcelable("DATE_SELECTOR_KEY") != null) {
            throw new ClassCastException();
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0786y, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.f20231E.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0786y, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f20233G = bundle.getInt("OVERRIDE_THEME_RES_ID");
        if (bundle.getParcelable("DATE_SELECTOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.f20234I = (b) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        if (bundle.getParcelable("DAY_VIEW_DECORATOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.f20236K = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f20237L = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f20239N = bundle.getInt("INPUT_MODE_KEY");
        this.f20240O = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f20241P = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.f20242Q = bundle.getInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f20243R = bundle.getCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        this.f20244S = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f20245T = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        this.f20246U = bundle.getInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f20247V = bundle.getCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        CharSequence text = this.f20237L;
        if (text == null) {
            text = requireContext().getResources().getText(this.f20236K);
        }
        this.f20252a0 = text;
        if (text != null) {
            CharSequence[] charSequenceArrSplit = TextUtils.split(String.valueOf(text), "\n");
            if (charSequenceArrSplit.length > 1) {
                text = charSequenceArrSplit[0];
            }
        } else {
            text = null;
        }
        this.f20253b0 = text;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0786y
    public final Dialog onCreateDialog(Bundle bundle) {
        Context contextRequireContext = requireContext();
        requireContext();
        int i7 = this.f20233G;
        if (i7 == 0) {
            l();
            throw null;
        }
        Dialog dialog = new Dialog(contextRequireContext, i7);
        Context context = dialog.getContext();
        this.f20238M = n(context, android.R.attr.windowFullscreen);
        this.f20250Y = new Z5.g(context, null, R.attr.materialCalendarStyle, R.style.Widget_MaterialComponents_MaterialCalendar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, C5.a.f941r, R.attr.materialCalendarStyle, R.style.Widget_MaterialComponents_MaterialCalendar);
        int color = typedArrayObtainStyledAttributes.getColor(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f20250Y.i(context);
        this.f20250Y.k(ColorStateList.valueOf(color));
        Z5.g gVar = this.f20250Y;
        View decorView = dialog.getWindow().getDecorView();
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        gVar.j(S.i(decorView));
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(this.f20238M ? R.layout.mtrl_picker_fullscreen : R.layout.mtrl_picker_dialog, viewGroup);
        Context context = viewInflate.getContext();
        if (this.f20238M) {
            viewInflate.findViewById(R.id.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(m(context), -2));
        } else {
            viewInflate.findViewById(R.id.mtrl_calendar_main_pane).setLayoutParams(new LinearLayout.LayoutParams(m(context), -1));
        }
        TextView textView = (TextView) viewInflate.findViewById(R.id.mtrl_picker_header_selection_text);
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        textView.setAccessibilityLiveRegion(1);
        this.f20249X = (CheckableImageButton) viewInflate.findViewById(R.id.mtrl_picker_header_toggle);
        this.f20248W = (TextView) viewInflate.findViewById(R.id.mtrl_picker_title_text);
        this.f20249X.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.f20249X;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, AbstractC4550a.o(context, R.drawable.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], AbstractC4550a.o(context, R.drawable.material_ic_edit_black_24dp));
        checkableImageButton.setImageDrawable(stateListDrawable);
        this.f20249X.setChecked(this.f20239N != 0);
        AbstractC0561e0.p(this.f20249X, null);
        CheckableImageButton checkableImageButton2 = this.f20249X;
        this.f20249X.setContentDescription(this.f20239N == 1 ? checkableImageButton2.getContext().getString(R.string.mtrl_picker_toggle_to_calendar_input_mode) : checkableImageButton2.getContext().getString(R.string.mtrl_picker_toggle_to_text_input_mode));
        this.f20249X.setOnClickListener(new B4.e(this, 5));
        l();
        throw null;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0786y, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.f20232F.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) getView();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0786y, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f20233G);
        bundle.putParcelable("DATE_SELECTOR_KEY", null);
        b bVar = this.f20234I;
        a aVar = new a();
        int i7 = a.f20195b;
        int i9 = a.f20195b;
        long j = bVar.f20197a.f20261f;
        long j9 = bVar.f20198b.f20261f;
        aVar.f20196a = Long.valueOf(bVar.f20200d.f20261f);
        l lVar = this.f20235J;
        o oVar = lVar == null ? null : lVar.H;
        if (oVar != null) {
            aVar.f20196a = Long.valueOf(oVar.f20261f);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("DEEP_COPY_VALIDATOR_KEY", bVar.f20199c);
        o oVarB = o.b(j);
        o oVarB2 = o.b(j9);
        d dVar = (d) bundle2.getParcelable("DEEP_COPY_VALIDATOR_KEY");
        Long l9 = aVar.f20196a;
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", new b(oVarB, oVarB2, dVar, l9 == null ? null : o.b(l9.longValue()), bVar.f20201e));
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f20236K);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f20237L);
        bundle.putInt("INPUT_MODE_KEY", this.f20239N);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.f20240O);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.f20241P);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f20242Q);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f20243R);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.f20244S);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.f20245T);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f20246U);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f20247V);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0786y, androidx.fragment.app.Fragment
    public final void onStart() {
        U8.b m02;
        U8.b m03;
        super.onStart();
        Window window = requireDialog().getWindow();
        if (this.f20238M) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.f20250Y);
            if (!this.f20251Z) {
                View viewFindViewById = requireView().findViewById(R.id.fullscreen_header);
                ColorStateList colorStateListM = AbstractC4550a.m(viewFindViewById.getBackground());
                Integer numValueOf = colorStateListM != null ? Integer.valueOf(colorStateListM.getDefaultColor()) : null;
                int i7 = Build.VERSION.SDK_INT;
                boolean z3 = false;
                boolean z7 = numValueOf == null || numValueOf.intValue() == 0;
                int iQ = com.facebook.appevents.g.q(window.getContext(), android.R.attr.colorBackground, -16777216);
                if (z7) {
                    numValueOf = Integer.valueOf(iQ);
                }
                T8.a.t(window, false);
                window.getContext();
                int i9 = i7 < 27 ? E.a.i(com.facebook.appevents.g.q(window.getContext(), android.R.attr.navigationBarColor, -16777216), 128) : 0;
                window.setStatusBarColor(0);
                window.setNavigationBarColor(i9);
                boolean z10 = com.facebook.appevents.g.r(0) || com.facebook.appevents.g.r(numValueOf.intValue());
                A4.i iVar = new A4.i(window.getDecorView());
                if (i7 >= 30) {
                    O0 o02 = new O0(window.getInsetsController(), iVar);
                    o02.f5496e = window;
                    m02 = o02;
                } else {
                    m02 = new M0(window, iVar);
                }
                m02.H(z10);
                boolean zR = com.facebook.appevents.g.r(iQ);
                if (com.facebook.appevents.g.r(i9) || (i9 == 0 && zR)) {
                    z3 = true;
                }
                A4.i iVar2 = new A4.i(window.getDecorView());
                if (Build.VERSION.SDK_INT >= 30) {
                    O0 o03 = new O0(window.getInsetsController(), iVar2);
                    o03.f5496e = window;
                    m03 = o03;
                } else {
                    m03 = new M0(window, iVar2);
                }
                m03.G(z3);
                C0618a c0618a = new C0618a(viewFindViewById, viewFindViewById.getLayoutParams().height, viewFindViewById.getPaddingTop());
                WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                S.u(viewFindViewById, c0618a);
                this.f20251Z = true;
            }
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.f20250Y, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new O5.a(requireDialog(), rect));
        }
        requireContext();
        int i10 = this.f20233G;
        if (i10 == 0) {
            l();
            throw null;
        }
        l();
        b bVar = this.f20234I;
        l lVar = new l();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i10);
        bundle.putParcelable("GRID_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", bVar);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putParcelable("CURRENT_MONTH_KEY", bVar.f20200d);
        lVar.setArguments(bundle);
        this.f20235J = lVar;
        t tVar = lVar;
        if (this.f20239N == 1) {
            l();
            b bVar2 = this.f20234I;
            n nVar = new n();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("THEME_RES_ID_KEY", i10);
            bundle2.putParcelable("DATE_SELECTOR_KEY", null);
            bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", bVar2);
            nVar.setArguments(bundle2);
            tVar = nVar;
        }
        this.H = tVar;
        this.f20248W.setText((this.f20239N == 1 && getResources().getConfiguration().orientation == 2) ? this.f20253b0 : this.f20252a0);
        l();
        getContext();
        throw null;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0786y, androidx.fragment.app.Fragment
    public final void onStop() {
        this.H.f20273E.clear();
        super.onStop();
    }
}
