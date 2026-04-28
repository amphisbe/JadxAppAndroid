package n;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import m.C3885j;
import m.C3890o;
import m.MenuC3888m;

/* JADX INFO: loaded from: classes.dex */
public final class M0 extends C3997w0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f34611m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f34612n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public I0 f34613o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public C3890o f34614p;

    public M0(Context context, boolean z3) {
        super(context, z3);
        if (1 == L0.a(context.getResources().getConfiguration())) {
            this.f34611m = 21;
            this.f34612n = 22;
        } else {
            this.f34611m = 22;
            this.f34612n = 21;
        }
    }

    @Override // n.C3997w0, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        C3885j c3885j;
        int headersCount;
        int iPointToPosition;
        int i7;
        if (this.f34613o != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                headersCount = headerViewListAdapter.getHeadersCount();
                c3885j = (C3885j) headerViewListAdapter.getWrappedAdapter();
            } else {
                c3885j = (C3885j) adapter;
                headersCount = 0;
            }
            C3890o c3890oB = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i7 = iPointToPosition - headersCount) < 0 || i7 >= c3885j.getCount()) ? null : c3885j.getItem(i7);
            C3890o c3890o = this.f34614p;
            if (c3890o != c3890oB) {
                MenuC3888m menuC3888m = c3885j.f34360a;
                if (c3890o != null) {
                    this.f34613o.q(menuC3888m, c3890o);
                }
                this.f34614p = c3890oB;
                if (c3890oB != null) {
                    this.f34613o.c(menuC3888m, c3890oB);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i7, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i7 == this.f34611m) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView == null || i7 != this.f34612n) {
            return super.onKeyDown(i7, keyEvent);
        }
        setSelection(-1);
        ListAdapter adapter = getAdapter();
        (adapter instanceof HeaderViewListAdapter ? (C3885j) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (C3885j) adapter).f34360a.c(false);
        return true;
    }

    public void setHoverListener(I0 i02) {
        this.f34613o = i02;
    }

    @Override // n.C3997w0, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
