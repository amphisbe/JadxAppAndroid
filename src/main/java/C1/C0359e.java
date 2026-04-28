package C1;

import android.content.Context;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: C1.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0359e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final G1.c f757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final A4.i f758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f759e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f760f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final u f761g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Executor f762h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Executor f763i;
    public final boolean j;
    public final boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinkedHashSet f764l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f765m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList f766n;

    public C0359e(Context context, String str, G1.c sqliteOpenHelperFactory, A4.i migrationContainer, ArrayList arrayList, boolean z3, u journalMode, Executor queryExecutor, Executor transactionExecutor, boolean z7, boolean z10, LinkedHashSet linkedHashSet, ArrayList typeConverters, ArrayList autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sqliteOpenHelperFactory, "sqliteOpenHelperFactory");
        Intrinsics.checkNotNullParameter(migrationContainer, "migrationContainer");
        Intrinsics.checkNotNullParameter(journalMode, "journalMode");
        Intrinsics.checkNotNullParameter(queryExecutor, "queryExecutor");
        Intrinsics.checkNotNullParameter(transactionExecutor, "transactionExecutor");
        Intrinsics.checkNotNullParameter(typeConverters, "typeConverters");
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        this.f755a = context;
        this.f756b = str;
        this.f757c = sqliteOpenHelperFactory;
        this.f758d = migrationContainer;
        this.f759e = arrayList;
        this.f760f = z3;
        this.f761g = journalMode;
        this.f762h = queryExecutor;
        this.f763i = transactionExecutor;
        this.j = z7;
        this.k = z10;
        this.f764l = linkedHashSet;
        this.f765m = typeConverters;
        this.f766n = autoMigrationSpecs;
    }
}
