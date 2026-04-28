package androidx.loader.content;

import I.o;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Arrays;
import y6.u0;

/* JADX INFO: loaded from: classes.dex */
public final class c extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f10206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f10207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String[] f10208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Cursor f10209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public I.e f10210e;

    public c(Context context, Uri uri, String[] strArr) {
        super(context);
        this.f10206a = new d(this);
        this.f10207b = uri;
        this.f10208c = strArr;
    }

    @Override // androidx.loader.content.g
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void deliverResult(Cursor cursor) {
        if (isReset()) {
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        Cursor cursor2 = this.f10209d;
        this.f10209d = cursor;
        if (isStarted()) {
            super.deliverResult(cursor);
        }
        if (cursor2 == null || cursor2 == cursor || cursor2.isClosed()) {
            return;
        }
        cursor2.close();
    }

    @Override // androidx.loader.content.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Cursor loadInBackground() {
        synchronized (this) {
            if (isLoadInBackgroundCanceled()) {
                throw new o();
            }
            this.f10210e = new I.e();
        }
        try {
            Cursor cursorB = u0.B(getContext().getContentResolver(), this.f10207b, this.f10208c, this.f10210e);
            if (cursorB != null) {
                try {
                    cursorB.getCount();
                    cursorB.registerContentObserver(this.f10206a);
                } catch (RuntimeException e2) {
                    cursorB.close();
                    throw e2;
                }
            }
            synchronized (this) {
                this.f10210e = null;
            }
            return cursorB;
        } catch (Throwable th) {
            synchronized (this) {
                this.f10210e = null;
                throw th;
            }
        }
    }

    @Override // androidx.loader.content.b
    public final void cancelLoadInBackground() {
        super.cancelLoadInBackground();
        synchronized (this) {
            try {
                I.e eVar = this.f10210e;
                if (eVar != null) {
                    eVar.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.loader.content.b, androidx.loader.content.g
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("mUri=");
        printWriter.println(this.f10207b);
        printWriter.print(str);
        printWriter.print("mProjection=");
        printWriter.println(Arrays.toString(this.f10208c));
        printWriter.print(str);
        printWriter.print("mSelection=");
        printWriter.println((String) null);
        printWriter.print(str);
        printWriter.print("mSelectionArgs=");
        printWriter.println(Arrays.toString((Object[]) null));
        printWriter.print(str);
        printWriter.print("mSortOrder=");
        printWriter.println((String) null);
        printWriter.print(str);
        printWriter.print("mCursor=");
        printWriter.println(this.f10209d);
        printWriter.print(str);
        printWriter.print("mContentChanged=");
        printWriter.println(this.mContentChanged);
    }

    @Override // androidx.loader.content.b
    public final void onCanceled(Object obj) {
        Cursor cursor = (Cursor) obj;
        if (cursor == null || cursor.isClosed()) {
            return;
        }
        cursor.close();
    }

    @Override // androidx.loader.content.g
    public final void onReset() {
        super.onReset();
        cancelLoad();
        Cursor cursor = this.f10209d;
        if (cursor != null && !cursor.isClosed()) {
            this.f10209d.close();
        }
        this.f10209d = null;
    }

    @Override // androidx.loader.content.g
    public final void onStartLoading() {
        Cursor cursor = this.f10209d;
        if (cursor != null) {
            deliverResult(cursor);
        }
        if (takeContentChanged() || this.f10209d == null) {
            forceLoad();
        }
    }

    @Override // androidx.loader.content.g
    public final void onStopLoading() {
        cancelLoad();
    }
}
