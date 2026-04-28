package E1;

import K9.F;
import K9.x;
import L9.g;
import L9.l;
import a5.AbstractC0702b;
import android.database.Cursor;
import com.kuaishou.weapon.p0.t;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import y6.u0;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractSet f2088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractSet f2089d;

    public f(String name, Map columns, AbstractSet foreignKeys, AbstractSet abstractSet) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(columns, "columns");
        Intrinsics.checkNotNullParameter(foreignKeys, "foreignKeys");
        this.f2086a = name;
        this.f2087b = columns;
        this.f2088c = foreignKeys;
        this.f2089d = abstractSet;
    }

    /* JADX WARN: Finally extract failed */
    public static final f a(H1.c database, String tableName) {
        Map mapB;
        l lVarF;
        l lVar;
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        Cursor cursorQ = database.q("PRAGMA table_info(`" + tableName + "`)");
        try {
            Cursor cursor = cursorQ;
            if (cursor.getColumnCount() <= 0) {
                F.x();
                mapB = x.f4883a;
                u0.e(cursorQ, null);
            } else {
                int columnIndex = cursor.getColumnIndex("name");
                int columnIndex2 = cursor.getColumnIndex("type");
                int columnIndex3 = cursor.getColumnIndex("notnull");
                int columnIndex4 = cursor.getColumnIndex("pk");
                int columnIndex5 = cursor.getColumnIndex("dflt_value");
                g builder = new g();
                while (cursor.moveToNext()) {
                    String name = cursor.getString(columnIndex);
                    String type = cursor.getString(columnIndex2);
                    boolean z3 = cursor.getInt(columnIndex3) != 0;
                    int i7 = cursor.getInt(columnIndex4);
                    String string = cursor.getString(columnIndex5);
                    Intrinsics.checkNotNullExpressionValue(name, "name");
                    Intrinsics.checkNotNullExpressionValue(type, "type");
                    builder.put(name, new b(i7, name, type, string, z3, 2));
                }
                Intrinsics.checkNotNullParameter(builder, "builder");
                mapB = builder.b();
                u0.e(cursorQ, null);
            }
            cursorQ = database.q("PRAGMA foreign_key_list(`" + tableName + "`)");
            try {
                Cursor cursor2 = cursorQ;
                int columnIndex6 = cursor2.getColumnIndex("id");
                int columnIndex7 = cursor2.getColumnIndex("seq");
                int columnIndex8 = cursor2.getColumnIndex("table");
                int columnIndex9 = cursor2.getColumnIndex("on_delete");
                int columnIndex10 = cursor2.getColumnIndex("on_update");
                List listC = com.bumptech.glide.e.C(cursor2);
                cursor2.moveToPosition(-1);
                l lVar2 = new l();
                while (cursor2.moveToNext()) {
                    if (cursor2.getInt(columnIndex7) == 0) {
                        int i9 = cursor2.getInt(columnIndex6);
                        ArrayList arrayList = new ArrayList();
                        int i10 = columnIndex6;
                        ArrayList arrayList2 = new ArrayList();
                        int i11 = columnIndex7;
                        ArrayList<d> arrayList3 = new ArrayList();
                        for (Object obj : listC) {
                            List list = listC;
                            Map map = mapB;
                            if (((d) obj).f2078a == i9) {
                                arrayList3.add(obj);
                            }
                            listC = list;
                            mapB = map;
                        }
                        Map map2 = mapB;
                        List list2 = listC;
                        for (d dVar : arrayList3) {
                            arrayList.add(dVar.f2080c);
                            arrayList2.add(dVar.f2081d);
                        }
                        String string2 = cursor2.getString(columnIndex8);
                        Intrinsics.checkNotNullExpressionValue(string2, "cursor.getString(tableColumnIndex)");
                        String string3 = cursor2.getString(columnIndex9);
                        Intrinsics.checkNotNullExpressionValue(string3, "cursor.getString(onDeleteColumnIndex)");
                        String string4 = cursor2.getString(columnIndex10);
                        Intrinsics.checkNotNullExpressionValue(string4, "cursor.getString(onUpdateColumnIndex)");
                        lVar2.add(new c(string2, string3, string4, arrayList, arrayList2));
                        columnIndex6 = i10;
                        columnIndex7 = i11;
                        listC = list2;
                        mapB = map2;
                        cursor2 = cursor2;
                    }
                }
                Map map3 = mapB;
                l lVarF2 = AbstractC0702b.f(lVar2);
                u0.e(cursorQ, null);
                cursorQ = database.q("PRAGMA index_list(`" + tableName + "`)");
                try {
                    Cursor cursor3 = cursorQ;
                    int columnIndex11 = cursor3.getColumnIndex("name");
                    int columnIndex12 = cursor3.getColumnIndex("origin");
                    int columnIndex13 = cursor3.getColumnIndex("unique");
                    if (columnIndex11 == -1 || columnIndex12 == -1 || columnIndex13 == -1) {
                        lVarF = null;
                        u0.e(cursorQ, null);
                    } else {
                        l lVar3 = new l();
                        while (cursor3.moveToNext()) {
                            if (Intrinsics.areEqual(t.j, cursor3.getString(columnIndex12))) {
                                String name2 = cursor3.getString(columnIndex11);
                                boolean z7 = cursor3.getInt(columnIndex13) == 1;
                                Intrinsics.checkNotNullExpressionValue(name2, "name");
                                e eVarD = com.bumptech.glide.e.D(database, name2, z7);
                                if (eVarD == null) {
                                    u0.e(cursorQ, null);
                                    lVar = null;
                                    break;
                                }
                                lVar3.add(eVarD);
                            }
                        }
                        lVarF = AbstractC0702b.f(lVar3);
                        u0.e(cursorQ, null);
                    }
                    lVar = lVarF;
                    return new f(tableName, map3, lVarF2, lVar);
                } finally {
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                }
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public final boolean equals(Object obj) {
        AbstractSet abstractSet;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (!Intrinsics.areEqual(this.f2086a, fVar.f2086a) || !Intrinsics.areEqual(this.f2087b, fVar.f2087b) || !Intrinsics.areEqual(this.f2088c, fVar.f2088c)) {
            return false;
        }
        AbstractSet abstractSet2 = this.f2089d;
        if (abstractSet2 == null || (abstractSet = fVar.f2089d) == null) {
            return true;
        }
        return Intrinsics.areEqual(abstractSet2, abstractSet);
    }

    public final int hashCode() {
        return this.f2088c.hashCode() + ((this.f2087b.hashCode() + (this.f2086a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "TableInfo{name='" + this.f2086a + "', columns=" + this.f2087b + ", foreignKeys=" + this.f2088c + ", indices=" + this.f2089d + '}';
    }
}
