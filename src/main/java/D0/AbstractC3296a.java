package d0;

import android.content.Context;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import androidx.loader.content.d;
import m.AbstractC3879d;
import n.c1;

/* JADX INFO: renamed from: d0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3296a extends BaseAdapter implements Filterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f30946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f30947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Cursor f30948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Context f30949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f30950e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f30951f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Lb.a f30952g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C3297b f30953h;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.f30948c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                d dVar = this.f30951f;
                if (dVar != null) {
                    cursor2.unregisterContentObserver(dVar);
                }
                Lb.a aVar = this.f30952g;
                if (aVar != null) {
                    cursor2.unregisterDataSetObserver(aVar);
                }
            }
            this.f30948c = cursor;
            if (cursor != null) {
                d dVar2 = this.f30951f;
                if (dVar2 != null) {
                    cursor.registerContentObserver(dVar2);
                }
                Lb.a aVar2 = this.f30952g;
                if (aVar2 != null) {
                    cursor.registerDataSetObserver(aVar2);
                }
                this.f30950e = cursor.getColumnIndexOrThrow("_id");
                this.f30946a = true;
                notifyDataSetChanged();
            } else {
                this.f30950e = -1;
                this.f30946a = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    public abstract String c(Cursor cursor);

    public abstract View d(ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public final int getCount() {
        Cursor cursor;
        if (!this.f30946a || (cursor = this.f30948c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i7, View view, ViewGroup viewGroup) {
        if (!this.f30946a) {
            return null;
        }
        this.f30948c.moveToPosition(i7);
        if (view == null) {
            c1 c1Var = (c1) this;
            view = c1Var.k.inflate(c1Var.j, viewGroup, false);
        }
        a(view, this.f30948c);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        if (this.f30953h == null) {
            C3297b c3297b = new C3297b();
            c3297b.f30954a = this;
            this.f30953h = c3297b;
        }
        return this.f30953h;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i7) {
        Cursor cursor;
        if (!this.f30946a || (cursor = this.f30948c) == null) {
            return null;
        }
        cursor.moveToPosition(i7);
        return this.f30948c;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i7) {
        Cursor cursor;
        if (this.f30946a && (cursor = this.f30948c) != null && cursor.moveToPosition(i7)) {
            return this.f30948c.getLong(this.f30950e);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i7, View view, ViewGroup viewGroup) {
        if (!this.f30946a) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (!this.f30948c.moveToPosition(i7)) {
            throw new IllegalStateException(AbstractC3879d.k(i7, "couldn't move cursor to position "));
        }
        if (view == null) {
            view = d(viewGroup);
        }
        a(view, this.f30948c);
        return view;
    }
}
