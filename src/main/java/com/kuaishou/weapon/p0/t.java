package com.kuaishou.weapon.p0;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class t {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static t f21483E = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f21484a = "k";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f21485b = "p";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f21486c = "v";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f21487d = "l";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f21488e = "i";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f21489f = "a";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f21490g = "s";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f21491h = "n";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f21492i = "u";
    public static final String j = "c";
    public static final String k = "r";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f21493l = "b";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f21494m = "m";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f21495n = "el";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f21496o = "ail";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f21497p = "aps";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f21498q = "dp";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f21499r = "pcn";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f21500s = "pst";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f21501t = "d";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String f21502u = "at";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f21503v = "dm";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f21504w = "rm";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f21505x = "pc";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f21506y = "cbl";

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public a f21508B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public SQLiteDatabase f21509C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public Context f21510D;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f21511z = 1;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public String f21507A = "create table wp(k INTEGER PRIMARY KEY ON CONFLICT ABORT,p TEXT UNIQUE ON CONFLICT ABORT,v TEXT,n INTEGER,s INTEGER,i INTEGER,u INTEGER,el INTEGER,c INTEGER,r INTEGER,aps INTEGER,dp TEXT,pcn TEXT,b TEXT,m TEXT,ail BLOB,pst INTEGER,d INTEGER,at INTEGER,dm TEXT,rm INTEGER,l TEXT,pc INTEGER DEFAULT -1,a TEXT,cbl INTEGER)";

    public class a extends SQLiteOpenHelper {
        public a(Context context) {
            super(context, bg.f21108p, (SQLiteDatabase.CursorFactory) null, t.this.f21511z);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            try {
                sQLiteDatabase.execSQL(t.this.f21507A);
            } catch (Throwable unused) {
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i7, int i9) {
            if (i7 >= 3 || i9 < 3) {
                return;
            }
            try {
                sQLiteDatabase.beginTransaction();
                try {
                    sQLiteDatabase.execSQL("ALTER TABLE wp ADD COLUMN pc INTEGER  DEFAULT -1");
                    sQLiteDatabase.setTransactionSuccessful();
                } catch (Throwable unused) {
                }
                sQLiteDatabase.endTransaction();
            } catch (Throwable unused2) {
            }
        }
    }

    public t(Context context) {
        this.f21510D = context.getApplicationContext();
        this.f21508B = new a(context.getApplicationContext());
        try {
            if (context.getFilesDir().getParentFile().exists()) {
                this.f21509C = this.f21508B.getWritableDatabase();
            }
        } catch (Throwable unused) {
        }
    }

    public int a(int i7, int i9) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(f21492i, Integer.valueOf(i9));
            return this.f21509C.update(bg.f21109q, contentValues, "k=" + i7, null);
        } catch (Throwable unused) {
            return 0;
        }
    }

    public s b(String str) {
        Cursor cursorQuery;
        s sVar = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            cursorQuery = this.f21509C.query(bg.f21109q, null, "p=?", new String[]{str}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        s sVar2 = new s();
                        try {
                            sVar2.f21460a = cursorQuery.getInt(cursorQuery.getColumnIndex("k"));
                            sVar2.f21461b = cursorQuery.getInt(cursorQuery.getColumnIndex(f21491h));
                            sVar2.f21462c = cursorQuery.getString(cursorQuery.getColumnIndex("p"));
                            sVar2.f21464e = cursorQuery.getString(cursorQuery.getColumnIndex("a"));
                            sVar2.f21467h = cursorQuery.getString(cursorQuery.getColumnIndex(f21487d));
                            sVar2.f21463d = cursorQuery.getString(cursorQuery.getColumnIndex(f21486c));
                            sVar2.f21471n = cursorQuery.getString(cursorQuery.getColumnIndex(f21498q));
                            sVar2.f21473p = cursorQuery.getInt(cursorQuery.getColumnIndex(f21497p));
                            sVar2.f21472o = cursorQuery.getString(cursorQuery.getColumnIndex(f21499r));
                            sVar2.f21474q = cursorQuery.getInt(cursorQuery.getColumnIndex(f21502u));
                            sVar2.f21476s = cursorQuery.getLong(cursorQuery.getColumnIndex(f21500s));
                            sVar2.f21477t = cursorQuery.getInt(cursorQuery.getColumnIndex("d"));
                            sVar2.f21480w = cursorQuery.getInt(cursorQuery.getColumnIndex(f21504w));
                            sVar2.j = cursorQuery.getString(cursorQuery.getColumnIndex(f21503v));
                            sVar2.f21481x = cursorQuery.getInt(cursorQuery.getColumnIndex(f21505x));
                            boolean z3 = true;
                            if (cursorQuery.getInt(cursorQuery.getColumnIndex(f21506y)) != 1) {
                                z3 = false;
                            }
                            sVar2.f21482y = z3;
                            sVar = sVar2;
                        } catch (Throwable unused) {
                            sVar = sVar2;
                            if (cursorQuery != null && !cursorQuery.isClosed()) {
                            }
                            return sVar;
                        }
                    }
                } catch (Throwable unused2) {
                }
            }
        } catch (Throwable unused3) {
            cursorQuery = null;
        }
        if (cursorQuery != null && !cursorQuery.isClosed()) {
            cursorQuery.close();
        }
        return sVar;
    }

    public int c(int i7) {
        Cursor cursorQuery;
        int i9 = 0;
        try {
            SQLiteDatabase sQLiteDatabase = this.f21509C;
            cursorQuery = sQLiteDatabase.query(bg.f21109q, new String[]{f21491h}, "k=" + i7, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        i9 = cursorQuery.getInt(cursorQuery.getColumnIndex(f21491h));
                    }
                } catch (Throwable unused) {
                    if (cursorQuery != null && !cursorQuery.isClosed()) {
                    }
                    return i9;
                }
            }
        } catch (Throwable unused2) {
            cursorQuery = null;
        }
        if (cursorQuery != null && !cursorQuery.isClosed()) {
            cursorQuery.close();
        }
        return i9;
    }

    public void d() {
        ContentValues contentValues = new ContentValues();
        contentValues.put(f21492i, (Integer) 0);
        try {
            this.f21509C.update(bg.f21109q, contentValues, "u=1", null);
        } catch (Throwable unused) {
        }
    }

    public void c() {
        ContentValues contentValues = new ContentValues();
        contentValues.put(f21491h, (Integer) 0);
        try {
            this.f21509C.update(bg.f21109q, contentValues, "n=-1", null);
        } catch (Throwable unused) {
        }
    }

    public boolean d(int i7) {
        Cursor cursorQuery;
        boolean z3 = false;
        try {
            SQLiteDatabase sQLiteDatabase = this.f21509C;
            cursorQuery = sQLiteDatabase.query(bg.f21109q, new String[]{f21490g}, "k=" + i7, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        if (cursorQuery.getInt(cursorQuery.getColumnIndex(f21490g)) == 1) {
                            z3 = true;
                        }
                    }
                } catch (Throwable unused) {
                    if (cursorQuery != null && !cursorQuery.isClosed()) {
                    }
                    return z3;
                }
            }
        } catch (Throwable unused2) {
            cursorQuery = null;
        }
        if (cursorQuery != null && !cursorQuery.isClosed()) {
            cursorQuery.close();
        }
        return z3;
    }

    public long a(s sVar) {
        long jInsert;
        if (sVar == null) {
            return 0L;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(f21491h, Integer.valueOf(sVar.f21461b));
        contentValues.put(f21497p, Integer.valueOf(sVar.f21473p));
        contentValues.put("p", sVar.f21462c);
        contentValues.put("a", sVar.f21464e);
        contentValues.put(f21487d, sVar.f21467h);
        contentValues.put(f21486c, sVar.f21463d);
        contentValues.put(f21498q, sVar.f21471n);
        contentValues.put("a", sVar.f21464e);
        contentValues.put(f21499r, sVar.f21472o);
        contentValues.put(f21500s, Long.valueOf(sVar.f21476s));
        contentValues.put(f21504w, Integer.valueOf(sVar.f21480w));
        contentValues.put(f21502u, Integer.valueOf(sVar.f21474q));
        contentValues.put(f21505x, Integer.valueOf(sVar.f21481x));
        contentValues.put(f21506y, Integer.valueOf(sVar.f21482y ? 1 : 0));
        if (!TextUtils.isEmpty(sVar.j)) {
            contentValues.put(f21503v, sVar.j);
        }
        try {
            if (b(sVar.f21460a)) {
                jInsert = this.f21509C.update(bg.f21109q, contentValues, "k=" + sVar.f21460a, null);
            } else {
                contentValues.put("k", Integer.valueOf(sVar.f21460a));
                jInsert = this.f21509C.insert(bg.f21109q, null, contentValues);
            }
            return jInsert;
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public void b() {
        ArrayList<s> arrayList = new ArrayList();
        for (s sVar : a()) {
            if (!dl.a(sVar.f21464e)) {
                arrayList.add(sVar);
            }
        }
        try {
            r rVarA = r.a();
            for (s sVar2 : arrayList) {
                if (rVarA != null) {
                    rVarA.a(sVar2.f21464e);
                }
                this.f21509C.delete(bg.f21109q, "k=" + sVar2.f21460a, null);
                List<Integer> list = r.f21452b;
                if (list != null && !list.contains(Integer.valueOf(sVar2.f21460a))) {
                    dl.c(this.f21510D.getFilesDir().getCanonicalPath() + bg.j + sVar2.f21460a);
                }
                if (rVarA.b() != null && rVarA.b().get(sVar2.f21462c) != null) {
                    dl.c(this.f21510D.getFileStreamPath(sVar2.f21462c).getAbsolutePath());
                }
            }
        } catch (Throwable unused) {
        }
    }

    public void c(int i7, int i9) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(f21505x, Integer.valueOf(i9));
            this.f21509C.update(bg.f21109q, contentValues, "k=" + i7, null);
        } catch (Throwable unused) {
        }
    }

    public s a(int i7) {
        Cursor cursorQuery;
        s sVar = null;
        try {
            cursorQuery = this.f21509C.query(bg.f21109q, null, "k=" + i7, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        s sVar2 = new s();
                        try {
                            sVar2.f21460a = i7;
                            sVar2.f21461b = cursorQuery.getInt(cursorQuery.getColumnIndex(f21491h));
                            sVar2.f21462c = cursorQuery.getString(cursorQuery.getColumnIndex("p"));
                            sVar2.f21464e = cursorQuery.getString(cursorQuery.getColumnIndex("a"));
                            sVar2.f21467h = cursorQuery.getString(cursorQuery.getColumnIndex(f21487d));
                            sVar2.f21463d = cursorQuery.getString(cursorQuery.getColumnIndex(f21486c));
                            sVar2.f21471n = cursorQuery.getString(cursorQuery.getColumnIndex(f21498q));
                            sVar2.f21473p = cursorQuery.getInt(cursorQuery.getColumnIndex(f21497p));
                            sVar2.f21472o = cursorQuery.getString(cursorQuery.getColumnIndex(f21499r));
                            sVar2.f21474q = cursorQuery.getInt(cursorQuery.getColumnIndex(f21502u));
                            sVar2.f21476s = cursorQuery.getLong(cursorQuery.getColumnIndex(f21500s));
                            sVar2.f21477t = cursorQuery.getInt(cursorQuery.getColumnIndex("d"));
                            sVar2.f21480w = cursorQuery.getInt(cursorQuery.getColumnIndex(f21504w));
                            sVar2.j = cursorQuery.getString(cursorQuery.getColumnIndex(f21503v));
                            sVar2.f21481x = cursorQuery.getInt(cursorQuery.getColumnIndex(f21505x));
                            boolean z3 = true;
                            if (cursorQuery.getInt(cursorQuery.getColumnIndex(f21506y)) != 1) {
                                z3 = false;
                            }
                            sVar2.f21482y = z3;
                            sVar = sVar2;
                        } catch (Throwable unused) {
                            sVar = sVar2;
                            if (cursorQuery != null && !cursorQuery.isClosed()) {
                            }
                            return sVar;
                        }
                    }
                } catch (Throwable unused2) {
                }
            }
        } catch (Throwable unused3) {
            cursorQuery = null;
        }
        if (cursorQuery != null && !cursorQuery.isClosed()) {
            cursorQuery.close();
        }
        return sVar;
    }

    public void b(int i7, int i9) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(f21491h, Integer.valueOf(i9));
            this.f21509C.update(bg.f21109q, contentValues, "k=" + i7, null);
        } catch (Throwable unused) {
        }
    }

    public static synchronized t a(Context context) {
        try {
            if (f21483E == null) {
                f21483E = new t(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f21483E;
    }

    public boolean b(int i7) {
        Cursor cursorQuery;
        boolean z3 = false;
        try {
            cursorQuery = this.f21509C.query(bg.f21109q, new String[]{"p"}, "k=" + i7, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        z3 = true;
                    }
                } catch (Throwable unused) {
                    if (cursorQuery != null && !cursorQuery.isClosed()) {
                    }
                    return z3;
                }
            }
        } catch (Throwable unused2) {
            cursorQuery = null;
        }
        if (cursorQuery != null && !cursorQuery.isClosed()) {
            cursorQuery.close();
        }
        return z3;
    }

    public List<s> a() {
        Cursor cursorQuery;
        ArrayList arrayList = new ArrayList();
        try {
            cursorQuery = this.f21509C.query(bg.f21109q, null, null, null, null, null, null);
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    try {
                        s sVar = new s();
                        sVar.f21460a = cursorQuery.getInt(cursorQuery.getColumnIndex("k"));
                        sVar.f21462c = cursorQuery.getString(cursorQuery.getColumnIndex("p"));
                        sVar.f21464e = cursorQuery.getString(cursorQuery.getColumnIndex("a"));
                        sVar.f21467h = cursorQuery.getString(cursorQuery.getColumnIndex(f21487d));
                        sVar.f21463d = cursorQuery.getString(cursorQuery.getColumnIndex(f21486c));
                        sVar.f21476s = cursorQuery.getLong(cursorQuery.getColumnIndex(f21500s));
                        sVar.f21477t = cursorQuery.getInt(cursorQuery.getColumnIndex("d"));
                        sVar.f21480w = cursorQuery.getInt(cursorQuery.getColumnIndex(f21504w));
                        sVar.f21481x = cursorQuery.getInt(cursorQuery.getColumnIndex(f21505x));
                        boolean z3 = true;
                        if (cursorQuery.getInt(cursorQuery.getColumnIndex(f21506y)) != 1) {
                            z3 = false;
                        }
                        sVar.f21482y = z3;
                        arrayList.add(sVar);
                    } catch (Throwable unused) {
                        if (cursorQuery != null && !cursorQuery.isClosed()) {
                        }
                        return arrayList;
                    }
                }
            }
        } catch (Throwable unused2) {
            cursorQuery = null;
        }
        if (cursorQuery != null && !cursorQuery.isClosed()) {
            cursorQuery.close();
        }
        return arrayList;
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            this.f21509C.delete(bg.f21109q, "p=?", new String[]{str});
        } catch (Throwable unused) {
        }
    }
}
