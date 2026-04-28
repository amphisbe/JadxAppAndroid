package n;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.formal.shortsky.R;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: n.w0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3997w0 extends ListView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f34827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f34829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f34832f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C3993u0 f34833g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f34834h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f34835i;
    public boolean j;
    public S.g k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C1.p f34836l;

    public C3997w0(Context context, boolean z3) {
        super(context, null, R.attr.dropDownListViewStyle);
        this.f34827a = new Rect();
        this.f34828b = 0;
        this.f34829c = 0;
        this.f34830d = 0;
        this.f34831e = 0;
        this.f34835i = z3;
        setCacheColorHint(0);
    }

    public final int a(int i7, int i9) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i10 = 0;
        View view = null;
        for (int i11 = 0; i11 < count; i11++) {
            int itemViewType = adapter.getItemViewType(i11);
            if (itemViewType != i10) {
                view = null;
                i10 = itemViewType;
            }
            view = adapter.getView(i11, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i12 = layoutParams.height;
            view.measure(i7, i12 > 0 ? View.MeasureSpec.makeMeasureSpec(i12, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i11 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i9) {
                return i9;
            }
        }
        return measuredHeight;
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b(android.view.MotionEvent r17, int r18) {
        /*
            Method dump skipped, instruction units count: 392
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n.C3997w0.b(android.view.MotionEvent, int):boolean");
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.f34827a;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.f34836l != null) {
            return;
        }
        super.drawableStateChanged();
        C3993u0 c3993u0 = this.f34833g;
        if (c3993u0 != null) {
            c3993u0.f34823b = true;
        }
        Drawable selector = getSelector();
        if (selector != null && this.j && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
        return this.f34835i || super.hasFocus();
    }

    @Override // android.view.View
    public final boolean hasWindowFocus() {
        return this.f34835i || super.hasWindowFocus();
    }

    @Override // android.view.View
    public final boolean isFocused() {
        return this.f34835i || super.isFocused();
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        return (this.f34835i && this.f34834h) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f34836l = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int i7 = Build.VERSION.SDK_INT;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f34836l == null) {
            C1.p pVar = new C1.p(this, 25);
            this.f34836l = pVar;
            post(pVar);
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked == 9 || actionMasked == 7) {
            int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
                View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
                if (childAt.isEnabled()) {
                    requestFocus();
                    if (i7 < 30 || !AbstractC3989s0.f34817d) {
                        setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                    } else {
                        try {
                            AbstractC3989s0.f34814a.invoke(this, Integer.valueOf(iPointToPosition), childAt, Boolean.FALSE, -1, -1);
                            AbstractC3989s0.f34815b.invoke(this, Integer.valueOf(iPointToPosition));
                            AbstractC3989s0.f34816c.invoke(this, Integer.valueOf(iPointToPosition));
                        } catch (IllegalAccessException e2) {
                            e2.printStackTrace();
                        } catch (InvocationTargetException e10) {
                            e10.printStackTrace();
                        }
                    }
                }
                Drawable selector = getSelector();
                if (selector != null && this.j && isPressed()) {
                    selector.setState(getDrawableState());
                }
            }
        } else {
            setSelection(-1);
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f34832f = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        C1.p pVar = this.f34836l;
        if (pVar != null) {
            C3997w0 c3997w0 = (C3997w0) pVar.f781b;
            c3997w0.f34836l = null;
            c3997w0.removeCallbacks(pVar);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z3) {
        this.f34834h = z3;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        C3993u0 c3993u0;
        if (drawable != null) {
            c3993u0 = new C3993u0(drawable);
            c3993u0.f34823b = true;
        } else {
            c3993u0 = null;
        }
        this.f34833g = c3993u0;
        super.setSelector(c3993u0);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f34828b = rect.left;
        this.f34829c = rect.top;
        this.f34830d = rect.right;
        this.f34831e = rect.bottom;
    }
}
