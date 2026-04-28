package G0;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import y5.AbstractC4675a;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements A0.k, v5.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f3187c;

    public /* synthetic */ o(long j, o5.i iVar) {
        this.f3185a = 4;
        this.f3187c = j;
        this.f3186b = iVar;
    }

    @Override // v5.f
    public Object apply(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.f3187c));
        o5.i iVar = (o5.i) this.f3186b;
        String str = iVar.f35503a;
        l5.c cVar = iVar.f35505c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(AbstractC4675a.a(cVar))}) < 1) {
            contentValues.put("backend_name", iVar.f35503a);
            contentValues.put(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, Integer.valueOf(AbstractC4675a.a(cVar)));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    @Override // A0.k
    public void invoke(Object obj) {
        switch (this.f3185a) {
            case 0:
                if (obj != null) {
                    throw new ClassCastException();
                }
                long j = this.f3187c;
                ((y) null).i();
                return;
            case 1:
                if (obj != null) {
                    throw new ClassCastException();
                }
                long j9 = this.f3187c;
                ((y) null).o0();
                return;
            case 2:
                if (obj != null) {
                    throw new ClassCastException();
                }
                long j10 = this.f3187c;
                ((y) null).d();
                return;
            default:
                if (obj != null) {
                    throw new ClassCastException();
                }
                long j11 = this.f3187c;
                ((y) null).j();
                return;
        }
    }

    public /* synthetic */ o(x xVar, long j, int i7) {
        this.f3185a = i7;
        this.f3186b = xVar;
        this.f3187c = j;
    }
}
