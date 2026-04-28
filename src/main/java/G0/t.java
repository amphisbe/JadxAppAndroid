package G0;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.applovin.impl.N;
import r5.EnumC4344c;
import u5.C4501f;
import w5.InterfaceC4564b;
import y6.C4704l0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements A0.k, O6.a, InterfaceC4564b, v5.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f3203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3205c;

    public /* synthetic */ t(Object obj, long j, Object obj2) {
        this.f3204b = obj;
        this.f3205c = obj2;
        this.f3203a = j;
    }

    @Override // v5.f
    public Object apply(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        int i7 = ((EnumC4344c) this.f3205c).f36962a;
        String string = Integer.toString(i7);
        String str = (String) this.f3204b;
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, string});
        try {
            boolean z3 = cursorRawQuery.getCount() > 0;
            cursorRawQuery.close();
            long j = this.f3203a;
            if (z3) {
                sQLiteDatabase.execSQL(N.k(j, "UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", " WHERE log_source = ? AND reason = ?"), new String[]{str, Integer.toString(i7)});
            } else {
                ContentValues contentValues = new ContentValues();
                contentValues.put("log_source", str);
                contentValues.put("reason", Integer.valueOf(i7));
                contentValues.put("events_dropped_count", Long.valueOf(j));
                sQLiteDatabase.insert("log_event_dropped", null, contentValues);
            }
            return null;
        } catch (Throwable th) {
            cursorRawQuery.close();
            throw th;
        }
    }

    @Override // O6.a
    public void e(O6.b bVar) {
        ((s6.a) bVar.get()).d((String) this.f3204b, this.f3203a, (C4704l0) this.f3205c);
    }

    @Override // w5.InterfaceC4564b
    public Object execute() {
        C4501f c4501f = (C4501f) this.f3204b;
        long time = c4501f.f37838g.getTime() + this.f3203a;
        v5.h hVar = (v5.h) c4501f.f37834c;
        o5.i iVar = (o5.i) this.f3205c;
        hVar.getClass();
        hVar.f(new o(time, iVar));
        return null;
    }

    @Override // A0.k
    public void invoke(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
        Object obj2 = this.f3205c;
        long j = this.f3203a;
        ((y) null).onRenderedFirstFrame();
    }

    public /* synthetic */ t(String str, long j, C4704l0 c4704l0) {
        this.f3204b = str;
        this.f3203a = j;
        this.f3205c = c4704l0;
    }
}
