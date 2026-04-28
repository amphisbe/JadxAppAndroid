package u5;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.PersistableBundle;
import android.util.Base64;
import android.util.Log;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Set;
import java.util.zip.Adler32;
import o5.i;
import v5.h;
import y5.AbstractC4675a;

/* JADX INFO: renamed from: u5.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4498c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f37822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v5.d f37823b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C4496a f37824c;

    public C4498c(Context context, v5.d dVar, C4496a c4496a) {
        this.f37822a = context;
        this.f37823b = dVar;
        this.f37824c = c4496a;
    }

    public final void a(i iVar, int i7, boolean z3) {
        Context context = this.f37822a;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(iVar.f35503a.getBytes(Charset.forName("UTF-8")));
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        l5.c cVar = iVar.f35505c;
        adler32.update(byteBufferAllocate.putInt(AbstractC4675a.a(cVar)).array());
        byte[] bArr = iVar.f35504b;
        if (bArr != null) {
            adler32.update(bArr);
        }
        int value = (int) adler32.getValue();
        if (!z3) {
            Iterator<JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                JobInfo next = it.next();
                int i9 = next.getExtras().getInt("attemptNumber");
                if (next.getId() == value) {
                    if (i9 >= i7) {
                        com.facebook.appevents.i.d("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", iVar);
                        return;
                    }
                }
            }
        }
        SQLiteDatabase sQLiteDatabaseD = ((h) this.f37823b).d();
        String strValueOf = String.valueOf(AbstractC4675a.a(cVar));
        String str = iVar.f35503a;
        Cursor cursorRawQuery = sQLiteDatabaseD.rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, strValueOf});
        try {
            Cursor cursor = cursorRawQuery;
            Long lValueOf = cursor.moveToNext() ? Long.valueOf(cursor.getLong(0)) : 0L;
            cursorRawQuery.close();
            long jLongValue = lValueOf.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            C4496a c4496a = this.f37824c;
            builder.setMinimumLatency(c4496a.a(cVar, jLongValue, i7));
            Set set = ((C4497b) c4496a.f37818b.get(cVar)).f37821c;
            if (set.contains(EnumC4499d.f37825a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(EnumC4499d.f37827c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(EnumC4499d.f37826b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i7);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, AbstractC4675a.a(cVar));
            if (bArr != null) {
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            }
            builder.setExtras(persistableBundle);
            Object[] objArr = {iVar, Integer.valueOf(value), Long.valueOf(c4496a.a(cVar, jLongValue, i7)), lValueOf, Integer.valueOf(i7)};
            String strConcat = "TRuntime.".concat("JobInfoScheduler");
            if (Log.isLoggable(strConcat, 3)) {
                Log.d(strConcat, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            cursorRawQuery.close();
            throw th;
        }
    }
}
