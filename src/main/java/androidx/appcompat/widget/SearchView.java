package androidx.appcompat.widget;

import M.AbstractC0561e0;
import P9.f;
import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import c4.C1067o;
import com.formal.shortsky.R;
import com.ss.ttm.player.C;
import d0.AbstractC3296a;
import d6.r;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import l.InterfaceC3834c;
import n.B0;
import n.C3976m;
import n.T0;
import n.U0;
import n.V0;
import n.W0;
import n.X0;
import n.Y0;
import n.Z0;
import n.a1;
import n.c1;
import n.o1;

/* JADX INFO: loaded from: classes.dex */
public class SearchView extends LinearLayoutCompat implements InterfaceC3834c {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final f f9323i0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final Rect f9324A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final int[] f9325B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final int[] f9326C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final ImageView f9327D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final Drawable f9328E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final int f9329F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final int f9330G;
    public final Intent H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final Intent f9331I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final CharSequence f9332J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public X0 f9333K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public View.OnFocusChangeListener f9334L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public View.OnClickListener f9335M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public boolean f9336N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public boolean f9337O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public AbstractC3296a f9338P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f9339Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public CharSequence f9340R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public boolean f9341S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f9342T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f9343U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f9344V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public String f9345W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public CharSequence f9346a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f9347b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f9348c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public SearchableInfo f9349d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public Bundle f9350e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final T0 f9351f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final T0 f9352g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final WeakHashMap f9353h0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final SearchAutoComplete f9354p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final View f9355q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final View f9356r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final View f9357s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ImageView f9358t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ImageView f9359u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ImageView f9360v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ImageView f9361w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final View f9362x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public a1 f9363y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Rect f9364z;

    public static class SearchAutoComplete extends C3976m {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f9365e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public SearchView f9366f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f9367g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final d f9368h;

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f9368h = new d(this);
            this.f9365e = getThreshold();
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i7 = configuration.screenWidthDp;
            int i9 = configuration.screenHeightDp;
            if (i7 >= 960 && i9 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i7 < 600) {
                return (i7 < 640 || i9 < 480) ? 160 : 192;
            }
            return 192;
        }

        public final void a() {
            if (Build.VERSION.SDK_INT >= 29) {
                c.b(this, 1);
                if (enoughToFilter()) {
                    showDropDown();
                    return;
                }
                return;
            }
            f fVar = SearchView.f9323i0;
            fVar.getClass();
            f.a();
            Method method = fVar.f6386c;
            if (method != null) {
                try {
                    method.invoke(this, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public final boolean enoughToFilter() {
            return this.f9365e <= 0 || super.enoughToFilter();
        }

        @Override // n.C3976m, android.widget.TextView, android.view.View
        public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f9367g) {
                d dVar = this.f9368h;
                removeCallbacks(dVar);
                post(dVar);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        public final void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onFocusChanged(boolean z3, int i7, Rect rect) {
            super.onFocusChanged(z3, i7, rect);
            SearchView searchView = this.f9366f;
            searchView.y(searchView.f9337O);
            searchView.post(searchView.f9351f0);
            if (searchView.f9354p.hasFocus()) {
                searchView.n();
            }
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final boolean onKeyPreIme(int i7, KeyEvent keyEvent) {
            if (i7 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f9366f.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i7, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onWindowFocusChanged(boolean z3) {
            super.onWindowFocusChanged(z3);
            if (z3 && this.f9366f.hasFocus() && getVisibility() == 0) {
                this.f9367g = true;
                Context context = getContext();
                f fVar = SearchView.f9323i0;
                if (context.getResources().getConfiguration().orientation == 2) {
                    a();
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public final void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        public final void replaceText(CharSequence charSequence) {
        }

        public void setImeVisibility(boolean z3) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            d dVar = this.f9368h;
            if (!z3) {
                this.f9367g = false;
                removeCallbacks(dVar);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f9367g = true;
                    return;
                }
                this.f9367g = false;
                removeCallbacks(dVar);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        public void setSearchView(SearchView searchView) {
            this.f9366f = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i7) {
            super.setThreshold(i7);
            this.f9365e = i7;
        }
    }

    static {
        f fVar = null;
        if (Build.VERSION.SDK_INT < 29) {
            f fVar2 = new f();
            fVar2.f6384a = null;
            fVar2.f6385b = null;
            fVar2.f6386c = null;
            f.a();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", null);
                fVar2.f6384a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", null);
                fVar2.f6385b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                fVar2.f6386c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
            fVar = fVar2;
        }
        f9323i0 = fVar;
    }

    public SearchView(Context context) {
        this(context, null);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_width);
    }

    private void setQuery(CharSequence charSequence) {
        SearchAutoComplete searchAutoComplete = this.f9354p;
        searchAutoComplete.setText(charSequence);
        searchAutoComplete.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    @Override // l.InterfaceC3834c
    public final void b() {
        if (this.f9347b0) {
            return;
        }
        this.f9347b0 = true;
        SearchAutoComplete searchAutoComplete = this.f9354p;
        int imeOptions = searchAutoComplete.getImeOptions();
        this.f9348c0 = imeOptions;
        searchAutoComplete.setImeOptions(imeOptions | 33554432);
        searchAutoComplete.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void clearFocus() {
        this.f9342T = true;
        super.clearFocus();
        SearchAutoComplete searchAutoComplete = this.f9354p;
        searchAutoComplete.clearFocus();
        searchAutoComplete.setImeVisibility(false);
        this.f9342T = false;
    }

    @Override // l.InterfaceC3834c
    public final void e() {
        SearchAutoComplete searchAutoComplete = this.f9354p;
        searchAutoComplete.setText("");
        searchAutoComplete.setSelection(searchAutoComplete.length());
        this.f9346a0 = "";
        clearFocus();
        y(true);
        searchAutoComplete.setImeOptions(this.f9348c0);
        this.f9347b0 = false;
    }

    public int getImeOptions() {
        return this.f9354p.getImeOptions();
    }

    public int getInputType() {
        return this.f9354p.getInputType();
    }

    public int getMaxWidth() {
        return this.f9343U;
    }

    public CharSequence getQuery() {
        return this.f9354p.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f9340R;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f9349d0;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.f9332J : getContext().getText(this.f9349d0.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.f9330G;
    }

    public int getSuggestionRowLayout() {
        return this.f9329F;
    }

    public AbstractC3296a getSuggestionsAdapter() {
        return this.f9338P;
    }

    public final Intent l(Uri uri, String str, String str2, String str3) {
        Intent intent = new Intent(str);
        intent.addFlags(C.ENCODING_PCM_MU_LAW);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f9346a0);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f9350e0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        intent.setComponent(this.f9349d0.getSearchActivity());
        return intent;
    }

    public final Intent m(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f9350e0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    public final void n() {
        int i7 = Build.VERSION.SDK_INT;
        SearchAutoComplete searchAutoComplete = this.f9354p;
        if (i7 >= 29) {
            c.a(searchAutoComplete);
            return;
        }
        f fVar = f9323i0;
        fVar.getClass();
        f.a();
        Method method = fVar.f6384a;
        if (method != null) {
            try {
                method.invoke(searchAutoComplete, null);
            } catch (Exception unused) {
            }
        }
        fVar.getClass();
        f.a();
        Method method2 = fVar.f6385b;
        if (method2 != null) {
            try {
                method2.invoke(searchAutoComplete, null);
            } catch (Exception unused2) {
            }
        }
    }

    public final void o() {
        SearchAutoComplete searchAutoComplete = this.f9354p;
        if (!TextUtils.isEmpty(searchAutoComplete.getText())) {
            searchAutoComplete.setText("");
            searchAutoComplete.requestFocus();
            searchAutoComplete.setImeVisibility(true);
        } else if (this.f9336N) {
            clearFocus();
            y(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.f9351f0);
        post(this.f9352g0);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        super.onLayout(z3, i7, i9, i10, i11);
        if (z3) {
            int[] iArr = this.f9325B;
            SearchAutoComplete searchAutoComplete = this.f9354p;
            searchAutoComplete.getLocationInWindow(iArr);
            int[] iArr2 = this.f9326C;
            getLocationInWindow(iArr2);
            int i12 = iArr[1] - iArr2[1];
            int i13 = iArr[0] - iArr2[0];
            int width = searchAutoComplete.getWidth() + i13;
            int height = searchAutoComplete.getHeight() + i12;
            Rect rect = this.f9364z;
            rect.set(i13, i12, width, height);
            int i14 = rect.left;
            int i15 = rect.right;
            int i16 = i11 - i9;
            Rect rect2 = this.f9324A;
            rect2.set(i14, 0, i15, i16);
            a1 a1Var = this.f9363y;
            if (a1Var == null) {
                a1 a1Var2 = new a1(rect2, rect, searchAutoComplete);
                this.f9363y = a1Var2;
                setTouchDelegate(a1Var2);
            } else {
                a1Var.f34665b.set(rect2);
                Rect rect3 = a1Var.f34667d;
                rect3.set(rect2);
                int i17 = -a1Var.f34668e;
                rect3.inset(i17, i17);
                a1Var.f34666c.set(rect);
            }
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public final void onMeasure(int i7, int i9) {
        int i10;
        if (this.f9337O) {
            super.onMeasure(i7, i9);
            return;
        }
        int mode = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i7);
        if (mode == Integer.MIN_VALUE) {
            int i11 = this.f9343U;
            size = i11 > 0 ? Math.min(i11, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.f9343U;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i10 = this.f9343U) > 0) {
            size = Math.min(i10, size);
        }
        int mode2 = View.MeasureSpec.getMode(i9);
        int size2 = View.MeasureSpec.getSize(i9);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Z0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Z0 z02 = (Z0) parcelable;
        super.onRestoreInstanceState(z02.getSuperState());
        y(z02.f34660a);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Z0 z02 = new Z0(super.onSaveInstanceState());
        z02.f34660a = this.f9337O;
        return z02;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z3) {
        super.onWindowFocusChanged(z3);
        post(this.f9351f0);
    }

    public final void p(int i7) {
        int position;
        String strH;
        Cursor cursor = this.f9338P.f30948c;
        if (cursor != null && cursor.moveToPosition(i7)) {
            Intent intentL = null;
            try {
                int i9 = c1.f34688y;
                String strH2 = c1.h(cursor, cursor.getColumnIndex("suggest_intent_action"));
                if (strH2 == null) {
                    strH2 = this.f9349d0.getSuggestIntentAction();
                }
                if (strH2 == null) {
                    strH2 = "android.intent.action.SEARCH";
                }
                String strH3 = c1.h(cursor, cursor.getColumnIndex("suggest_intent_data"));
                if (strH3 == null) {
                    strH3 = this.f9349d0.getSuggestIntentData();
                }
                if (strH3 != null && (strH = c1.h(cursor, cursor.getColumnIndex("suggest_intent_data_id"))) != null) {
                    strH3 = strH3 + "/" + Uri.encode(strH);
                }
                intentL = l(strH3 == null ? null : Uri.parse(strH3), strH2, c1.h(cursor, cursor.getColumnIndex("suggest_intent_extra_data")), c1.h(cursor, cursor.getColumnIndex("suggest_intent_query")));
            } catch (RuntimeException e2) {
                try {
                    position = cursor.getPosition();
                } catch (RuntimeException unused) {
                    position = -1;
                }
                Log.w("SearchView", "Search suggestions cursor at row " + position + " returned exception.", e2);
            }
            if (intentL != null) {
                try {
                    getContext().startActivity(intentL);
                } catch (RuntimeException e10) {
                    Log.e("SearchView", "Failed launch activity: " + intentL, e10);
                }
            }
        }
        SearchAutoComplete searchAutoComplete = this.f9354p;
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    public final void q(int i7) {
        Editable text = this.f9354p.getText();
        Cursor cursor = this.f9338P.f30948c;
        if (cursor == null) {
            return;
        }
        if (!cursor.moveToPosition(i7)) {
            setQuery(text);
            return;
        }
        String strC = this.f9338P.c(cursor);
        if (strC != null) {
            setQuery(strC);
        } else {
            setQuery(text);
        }
    }

    public final void r(CharSequence charSequence) {
        setQuery(charSequence);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i7, Rect rect) {
        if (this.f9342T || !isFocusable()) {
            return false;
        }
        if (this.f9337O) {
            return super.requestFocus(i7, rect);
        }
        boolean zRequestFocus = this.f9354p.requestFocus(i7, rect);
        if (zRequestFocus) {
            y(false);
        }
        return zRequestFocus;
    }

    public final void s() {
        SearchAutoComplete searchAutoComplete = this.f9354p;
        Editable text = searchAutoComplete.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        X0 x02 = this.f9333K;
        if (x02 == null || !x02.b(text.toString())) {
            if (this.f9349d0 != null) {
                getContext().startActivity(l(null, "android.intent.action.SEARCH", null, text.toString()));
            }
            searchAutoComplete.setImeVisibility(false);
            searchAutoComplete.dismissDropDown();
        }
    }

    public void setAppSearchData(Bundle bundle) {
        this.f9350e0 = bundle;
    }

    public void setIconified(boolean z3) {
        if (z3) {
            o();
            return;
        }
        y(false);
        SearchAutoComplete searchAutoComplete = this.f9354p;
        searchAutoComplete.requestFocus();
        searchAutoComplete.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f9335M;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public void setIconifiedByDefault(boolean z3) {
        if (this.f9336N == z3) {
            return;
        }
        this.f9336N = z3;
        y(z3);
        v();
    }

    public void setImeOptions(int i7) {
        this.f9354p.setImeOptions(i7);
    }

    public void setInputType(int i7) {
        this.f9354p.setInputType(i7);
    }

    public void setMaxWidth(int i7) {
        this.f9343U = i7;
        requestLayout();
    }

    public void setOnCloseListener(W0 w02) {
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f9334L = onFocusChangeListener;
    }

    public void setOnQueryTextListener(X0 x02) {
        this.f9333K = x02;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f9335M = onClickListener;
    }

    public void setOnSuggestionListener(Y0 y02) {
    }

    public void setQueryHint(CharSequence charSequence) {
        this.f9340R = charSequence;
        v();
    }

    public void setQueryRefinementEnabled(boolean z3) {
        this.f9341S = z3;
        AbstractC3296a abstractC3296a = this.f9338P;
        if (abstractC3296a instanceof c1) {
            ((c1) abstractC3296a).f34695q = z3 ? 2 : 1;
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.f9349d0 = searchableInfo;
        Intent intent = null;
        SearchAutoComplete searchAutoComplete = this.f9354p;
        if (searchableInfo != null) {
            searchAutoComplete.setThreshold(searchableInfo.getSuggestThreshold());
            searchAutoComplete.setImeOptions(this.f9349d0.getImeOptions());
            int inputType = this.f9349d0.getInputType();
            if ((inputType & 15) == 1) {
                inputType &= -65537;
                if (this.f9349d0.getSuggestAuthority() != null) {
                    inputType |= 589824;
                }
            }
            searchAutoComplete.setInputType(inputType);
            AbstractC3296a abstractC3296a = this.f9338P;
            if (abstractC3296a != null) {
                abstractC3296a.b(null);
            }
            if (this.f9349d0.getSuggestAuthority() != null) {
                c1 c1Var = new c1(getContext(), this, this.f9349d0, this.f9353h0);
                this.f9338P = c1Var;
                searchAutoComplete.setAdapter(c1Var);
                ((c1) this.f9338P).f34695q = this.f9341S ? 2 : 1;
            }
            v();
        }
        SearchableInfo searchableInfo2 = this.f9349d0;
        boolean z3 = false;
        if (searchableInfo2 != null && searchableInfo2.getVoiceSearchEnabled()) {
            if (this.f9349d0.getVoiceSearchLaunchWebSearch()) {
                intent = this.H;
            } else if (this.f9349d0.getVoiceSearchLaunchRecognizer()) {
                intent = this.f9331I;
            }
            if (intent != null) {
                z3 = getContext().getPackageManager().resolveActivity(intent, 65536) != null;
            }
        }
        this.f9344V = z3;
        if (z3) {
            searchAutoComplete.setPrivateImeOptions("nm");
        }
        y(this.f9337O);
    }

    public void setSubmitButtonEnabled(boolean z3) {
        this.f9339Q = z3;
        y(this.f9337O);
    }

    public void setSuggestionsAdapter(AbstractC3296a abstractC3296a) {
        this.f9338P = abstractC3296a;
        this.f9354p.setAdapter(abstractC3296a);
    }

    public final void t() {
        boolean zIsEmpty = TextUtils.isEmpty(this.f9354p.getText());
        int i7 = (!zIsEmpty || (this.f9336N && !this.f9347b0)) ? 0 : 8;
        ImageView imageView = this.f9360v;
        imageView.setVisibility(i7);
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            drawable.setState(!zIsEmpty ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    public final void u() {
        int[] iArr = this.f9354p.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f9356r.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f9357s.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void v() {
        CharSequence queryHint = getQueryHint();
        CharSequence charSequence = queryHint;
        if (queryHint == null) {
            charSequence = "";
        }
        boolean z3 = this.f9336N;
        SearchAutoComplete searchAutoComplete = this.f9354p;
        CharSequence charSequence2 = charSequence;
        if (z3) {
            Drawable drawable = this.f9328E;
            charSequence2 = charSequence;
            if (drawable != null) {
                int textSize = (int) (((double) searchAutoComplete.getTextSize()) * 1.25d);
                drawable.setBounds(0, 0, textSize, textSize);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
                spannableStringBuilder.setSpan(new ImageSpan(drawable), 1, 2, 33);
                spannableStringBuilder.append(charSequence);
                charSequence2 = spannableStringBuilder;
            }
        }
        searchAutoComplete.setHint(charSequence2);
    }

    public final void w() {
        this.f9357s.setVisibility(((this.f9339Q || this.f9344V) && !this.f9337O && (this.f9359u.getVisibility() == 0 || this.f9361w.getVisibility() == 0)) ? 0 : 8);
    }

    public final void x(boolean z3) {
        boolean z7 = this.f9339Q;
        this.f9359u.setVisibility((!z7 || !(z7 || this.f9344V) || this.f9337O || !hasFocus() || (!z3 && this.f9344V)) ? 8 : 0);
    }

    public final void y(boolean z3) {
        this.f9337O = z3;
        int i7 = 8;
        int i9 = z3 ? 0 : 8;
        boolean zIsEmpty = TextUtils.isEmpty(this.f9354p.getText());
        this.f9358t.setVisibility(i9);
        x(!zIsEmpty);
        this.f9355q.setVisibility(z3 ? 8 : 0);
        ImageView imageView = this.f9327D;
        imageView.setVisibility((imageView.getDrawable() == null || this.f9336N) ? 8 : 0);
        t();
        if (this.f9344V && !this.f9337O && zIsEmpty) {
            this.f9359u.setVisibility(8);
            i7 = 0;
        }
        this.f9361w.setVisibility(i7);
        w();
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.searchViewStyle);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f9364z = new Rect();
        this.f9324A = new Rect();
        this.f9325B = new int[2];
        this.f9326C = new int[2];
        this.f9351f0 = new T0(this, 0);
        this.f9352g0 = new T0(this, 1);
        this.f9353h0 = new WeakHashMap();
        a aVar = new a(this);
        b bVar = new b(this);
        V0 v02 = new V0(this);
        r rVar = new r(this, 2);
        B0 b02 = new B0(this, 1);
        C1067o c1067o = new C1067o(this, 3);
        int[] iArr = h.a.f32495u;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i7, 0);
        a2.f fVar = new a2.f(context, typedArrayObtainStyledAttributes);
        AbstractC0561e0.o(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, i7);
        LayoutInflater.from(context).inflate(typedArrayObtainStyledAttributes.getResourceId(19, R.layout.abc_search_view), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(R.id.search_src_text);
        this.f9354p = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f9355q = findViewById(R.id.search_edit_frame);
        View viewFindViewById = findViewById(R.id.search_plate);
        this.f9356r = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.submit_area);
        this.f9357s = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(R.id.search_button);
        this.f9358t = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.search_go_btn);
        this.f9359u = imageView2;
        ImageView imageView3 = (ImageView) findViewById(R.id.search_close_btn);
        this.f9360v = imageView3;
        ImageView imageView4 = (ImageView) findViewById(R.id.search_voice_btn);
        this.f9361w = imageView4;
        ImageView imageView5 = (ImageView) findViewById(R.id.search_mag_icon);
        this.f9327D = imageView5;
        viewFindViewById.setBackground(fVar.s(20));
        viewFindViewById2.setBackground(fVar.s(25));
        imageView.setImageDrawable(fVar.s(23));
        imageView2.setImageDrawable(fVar.s(15));
        imageView3.setImageDrawable(fVar.s(12));
        imageView4.setImageDrawable(fVar.s(28));
        imageView5.setImageDrawable(fVar.s(23));
        this.f9328E = fVar.s(22);
        o1.a(imageView, getResources().getString(R.string.abc_searchview_description_search));
        this.f9329F = typedArrayObtainStyledAttributes.getResourceId(26, R.layout.abc_search_dropdown_item_icons_2line);
        this.f9330G = typedArrayObtainStyledAttributes.getResourceId(13, 0);
        imageView.setOnClickListener(aVar);
        imageView3.setOnClickListener(aVar);
        imageView2.setOnClickListener(aVar);
        imageView4.setOnClickListener(aVar);
        searchAutoComplete.setOnClickListener(aVar);
        searchAutoComplete.addTextChangedListener(c1067o);
        searchAutoComplete.setOnEditorActionListener(v02);
        searchAutoComplete.setOnItemClickListener(rVar);
        searchAutoComplete.setOnItemSelectedListener(b02);
        searchAutoComplete.setOnKeyListener(bVar);
        searchAutoComplete.setOnFocusChangeListener(new U0(this));
        setIconifiedByDefault(typedArrayObtainStyledAttributes.getBoolean(18, true));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, -1);
        if (dimensionPixelSize != -1) {
            setMaxWidth(dimensionPixelSize);
        }
        this.f9332J = typedArrayObtainStyledAttributes.getText(14);
        this.f9340R = typedArrayObtainStyledAttributes.getText(21);
        int i9 = typedArrayObtainStyledAttributes.getInt(6, -1);
        if (i9 != -1) {
            setImeOptions(i9);
        }
        int i10 = typedArrayObtainStyledAttributes.getInt(5, -1);
        if (i10 != -1) {
            setInputType(i10);
        }
        setFocusable(typedArrayObtainStyledAttributes.getBoolean(1, true));
        fVar.B();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.H = intent;
        intent.addFlags(C.ENCODING_PCM_MU_LAW);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f9331I = intent2;
        intent2.addFlags(C.ENCODING_PCM_MU_LAW);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.f9362x = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new H5.a(this, 1));
        }
        y(this.f9336N);
        v();
    }
}
