package com.ss.ttvideoengine.download;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.FeatureManager;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.database.KVDBManager;
import com.ss.ttvideoengine.download.DownloadTask;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes4.dex */
public class Downloader {
    private static final int MESSAGE_COMPLETE = 3;
    private static final int MESSAGE_FAIL = 1;
    private static final int MESSAGE_LOADTASKS = 4;
    private static final int MESSAGE_OPEN_DB_FAIL = 5;
    private static final int MESSAGE_PROGRESS = 0;
    private static final int MESSAGE_SUSPEND = 2;
    private static final long MIN_FREE_SIZE = 1073741824;
    private static final int PRIVATE_MESSAGE_LOADALLTASK = 10;
    private static final int PRIVATE_MESSAGE_SAVETASK = 11;
    private static final String TAG = "TTVideoEngine.Downloader";
    private static final String dataBaseName = "TTVideoEngine_download_database_v01";
    private static final Downloader ourInstance = new Downloader();
    private static final String tasksIndex = "TTVideoEngine_download_index_v01";
    private ArrayList<DownloadTask> allTasks;
    private ArrayList<Long> indexArray;
    private long limitFreeDiskSize;
    private long maxDownloadOperationCount;
    private long maxTaskId;
    private boolean readAllTask;
    private ArrayList<DownloadTask> runingTasks;
    private ArrayList<DownloadTask> waitingTasks;
    private IDownloaderListener listener = null;
    private ArrayList<DownloadTask> temLoadedTasks = null;
    private boolean loadData = false;
    private Handler mHandler = null;
    private Context mContext = null;
    private KVDBManager dbObject = null;
    private TaskThread taskThread = new TaskThread();

    public class SaveInfos {
        ArrayList<DownloadTask> alltasks;
        DownloadTask task;

        private SaveInfos() {
            this.task = null;
            this.alltasks = null;
        }
    }

    public static class TaskThread {
        private Handler mHandler;
        private HandlerThread mHandlerThread;

        public TaskThread() {
            try {
                HandlerThread handlerThread = new HandlerThread("vcloud.engine.download.tasks");
                this.mHandlerThread = handlerThread;
                handlerThread.start();
                this.mHandler = new Handler(this.mHandlerThread.getLooper()) { // from class: com.ss.ttvideoengine.download.Downloader.TaskThread.1
                    @Override // android.os.Handler
                    public void handleMessage(@NonNull Message message) {
                        SaveInfos saveInfos;
                        try {
                            Object obj = message.obj;
                            if (!(obj instanceof ArrayList)) {
                                TTVideoEngineLog.d(Downloader.TAG, "[downloader] obj should instance of ArrayList");
                                return;
                            }
                            ArrayList arrayList = (ArrayList) obj;
                            Downloader downloader = (Downloader) arrayList.get(0);
                            int i7 = message.what;
                            if (i7 != 10) {
                                if (i7 == 11 && arrayList.size() == 2 && (saveInfos = (SaveInfos) arrayList.get(1)) != null) {
                                    downloader.writeTask(saveInfos.task, saveInfos.alltasks);
                                    return;
                                }
                                return;
                            }
                            downloader.dbObject = new KVDBManager(downloader.mContext, Downloader.dataBaseName);
                            if (!downloader.dbObject.isCreateDBSuccess()) {
                                if (downloader.mHandler != null) {
                                    downloader.mHandler.sendMessage(Message.obtain(downloader.mHandler, 5));
                                }
                            } else {
                                TTVideoEngineLog.d(Downloader.TAG, "[downloader] open db success");
                                downloader.temLoadedTasks = downloader._loadAllTasks();
                                if (downloader.mHandler != null) {
                                    downloader.mHandler.sendMessage(Message.obtain(downloader.mHandler, 4));
                                }
                            }
                        } catch (Throwable th) {
                            TTVideoEngineLog.d(th);
                        }
                    }
                };
            } catch (Throwable th) {
                TTVideoEngineLog.d(th);
                this.mHandlerThread = null;
                this.mHandler = null;
            }
        }

        public void postMessage(ArrayList<Object> arrayList, int i7) {
            if (this.mHandler == null || this.mHandlerThread == null) {
                return;
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = i7;
            messageObtain.obj = arrayList;
            this.mHandler.sendMessage(messageObtain);
        }
    }

    private Downloader() {
        this.maxDownloadOperationCount = 0L;
        this.limitFreeDiskSize = MIN_FREE_SIZE;
        this.maxTaskId = 0L;
        this.allTasks = null;
        this.waitingTasks = null;
        this.runingTasks = null;
        this.indexArray = null;
        this.readAllTask = false;
        this.maxTaskId = -1L;
        this.allTasks = new ArrayList<>();
        this.indexArray = new ArrayList<>();
        this.waitingTasks = new ArrayList<>();
        this.runingTasks = new ArrayList<>();
        this.maxDownloadOperationCount = 1L;
        this.limitFreeDiskSize = MIN_FREE_SIZE;
        this.readAllTask = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0192 A[Catch: all -> 0x0189, TRY_LEAVE, TryCatch #3 {all -> 0x0189, blocks: (B:90:0x0185, B:93:0x018b, B:95:0x0192), top: B:113:0x0185 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.ArrayList<com.ss.ttvideoengine.download.DownloadTask> _loadAllTasks() {
        /*
            Method dump skipped, instruction units count: 441
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.download.Downloader._loadAllTasks():java.util.ArrayList");
    }

    private DownloadTask addTask(DownloadTask downloadTask) {
        DownloadTask downloadTask2;
        Throwable th;
        downloadTask.setDownloader(this);
        try {
            if (!this.readAllTask) {
                TTVideoEngineLog.e(TAG, "[downloader] should load all tasks first.");
                return null;
            }
            if (this.allTasks.contains(downloadTask)) {
                downloadTask2 = this.allTasks.get(this.allTasks.indexOf(downloadTask));
                try {
                    downloadTask2.setDownloader(this);
                    return downloadTask2;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        TTVideoEngineLog.d(th);
                    } catch (Throwable unused) {
                    }
                    return downloadTask2;
                }
            }
            long j = this.maxTaskId + 1;
            this.maxTaskId = j;
            downloadTask.taskIdentifier = j;
            if (this.indexArray.contains(Long.valueOf(j))) {
                TTVideoEngineLog.e(TAG, "[downloader] add task fail. taskIdentifier = " + this.maxTaskId);
                downloadTask = null;
            } else {
                this.indexArray.add(Long.valueOf(this.maxTaskId));
                this.allTasks.add(downloadTask);
            }
            saveTaskInfo(downloadTask);
            return downloadTask;
        } catch (Throwable th3) {
            downloadTask2 = downloadTask;
            th = th3;
        }
    }

    public static Downloader getInstance() {
        return ourInstance;
    }

    private String indexToString(ArrayList<Long> arrayList) {
        if (arrayList == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder(arrayList.size());
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            sb2.append(arrayList.get(i7));
            if (i7 < arrayList.size() - 1) {
                sb2.append(",");
            }
        }
        return sb2.toString();
    }

    private void initHandle() {
        if (this.mHandler != null) {
            return;
        }
        this.mHandler = new Handler(TTHelper.getLooper()) { // from class: com.ss.ttvideoengine.download.Downloader.1
            @Override // android.os.Handler
            public void handleMessage(@NonNull Message message) {
                long jLongValue;
                long jLongValue2;
                boolean z3;
                Downloader downloader;
                try {
                    super.handleMessage(message);
                    int i7 = message.what;
                    if (i7 == 1) {
                        Object obj = message.obj;
                        if (obj instanceof ArrayList) {
                            ArrayList arrayList = (ArrayList) obj;
                            DownloadTask downloadTaskTaskForKey = Downloader.this.taskForKey((String) arrayList.get(0));
                            if (downloadTaskTaskForKey != null) {
                                Error error = (Error) arrayList.get(1);
                                if (!downloadTaskTaskForKey._shouldRetry(error)) {
                                    downloadTaskTaskForKey.setState(5);
                                }
                                downloadTaskTaskForKey.receiveError(error);
                                ArrayList<String> arrayList2 = downloadTaskTaskForKey.mediaKeys;
                                if (arrayList2 == null || arrayList2.size() <= 0) {
                                    return;
                                }
                                for (int i9 = 0; i9 < downloadTaskTaskForKey.mediaKeys.size(); i9++) {
                                    DataLoaderHelper.getDataLoader().suspendedDownload(downloadTaskTaskForKey.mediaKeys.get(i9));
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (i7 == 2) {
                        DownloadTask downloadTaskTaskForKey2 = Downloader.this.taskForKey((String) message.obj);
                        if (downloadTaskTaskForKey2 != null) {
                            if (downloadTaskTaskForKey2.getState() != 5 && downloadTaskTaskForKey2.getState() != 3) {
                                downloadTaskTaskForKey2.setState(3);
                            }
                            TTVideoEngineLog.d(Downloader.TAG, "[downloader] task did suspended " + downloadTaskTaskForKey2.toString());
                            Downloader.this.tryNextWaitingTask(downloadTaskTaskForKey2);
                            return;
                        }
                        return;
                    }
                    if (i7 != 0) {
                        if (i7 == 5) {
                            this.loadData = false;
                            TTVideoEngineLog.e(Downloader.TAG, "[downloader] create KV db fail");
                            if (this.listener != null) {
                                this.listener.downloaderDidLoadAllTask(this, null, new Error(Error.Download, Error.CreateDBFail, 0, "create kv db fail"));
                                return;
                            }
                            return;
                        }
                        if (i7 != 4 || this.listener == null) {
                            return;
                        }
                        ArrayList arrayList3 = new ArrayList(this.temLoadedTasks);
                        if (arrayList3.size() > 0) {
                            this.maxTaskId = ((DownloadTask) arrayList3.get(arrayList3.size() - 1)).taskIdentifier;
                        }
                        Iterator it = arrayList3.iterator();
                        while (it.hasNext()) {
                            this.indexArray.add(Long.valueOf(((DownloadTask) it.next()).taskIdentifier));
                        }
                        this.allTasks.clear();
                        this.allTasks.addAll(arrayList3);
                        this.readAllTask = true;
                        this.loadData = false;
                        TTVideoEngineLog.d(Downloader.TAG, "[downloader] did load alltask. size = " + arrayList3.size());
                        this.listener.downloaderDidLoadAllTask(this, arrayList3, null);
                        return;
                    }
                    try {
                        String[] strArrSplit = ((String) message.obj).split(",");
                        if (strArrSplit.length < 4) {
                            return;
                        }
                        long j = Long.parseLong(strArrSplit[0]);
                        long j9 = Long.parseLong(strArrSplit[1]);
                        TTVideoEngineLog.i(Downloader.TAG, "[downloader] download progress, bytesReceived = " + j + " expectedToReceive = " + j9);
                        if (j9 <= 0) {
                            return;
                        }
                        String str = strArrSplit[2];
                        String str2 = strArrSplit[3];
                        DownloadTask downloadTaskTaskForKey3 = this.taskForKey(str);
                        if (downloadTaskTaskForKey3 == null) {
                            TTVideoEngineLog.e(Downloader.TAG, "[downloader] exect fail. key = " + str + ", task is null");
                            DataLoaderHelper.getDataLoader().suspendedDownload(str);
                            return;
                        }
                        if (downloadTaskTaskForKey3.getState() != 3 && downloadTaskTaskForKey3.getState() != 5) {
                            downloadTaskTaskForKey3.bytesReceivedMap.put(str, Long.valueOf(j));
                            downloadTaskTaskForKey3.bytesExpectedToReceiveMap.put(str, Long.valueOf(j9));
                            ArrayList<String> arrayList4 = downloadTaskTaskForKey3.mediaKeys;
                            if (arrayList4 == null || arrayList4.size() <= 0) {
                                jLongValue = 0;
                                jLongValue2 = 0;
                                z3 = false;
                            } else {
                                jLongValue = 0;
                                jLongValue2 = 0;
                                z3 = true;
                                for (String str3 : downloadTaskTaskForKey3.mediaKeys) {
                                    if (downloadTaskTaskForKey3.bytesReceivedMap.containsKey(str3)) {
                                        jLongValue += downloadTaskTaskForKey3.bytesReceivedMap.get(str3).longValue();
                                        jLongValue2 += downloadTaskTaskForKey3.bytesExpectedToReceiveMap.get(str3).longValue();
                                    } else {
                                        z3 = false;
                                    }
                                }
                            }
                            downloadTaskTaskForKey3.bytesReceived = jLongValue;
                            downloadTaskTaskForKey3.bytesExpectedToReceive = jLongValue2;
                            if (!downloadTaskTaskForKey3.mFirstResumeCallback && (downloader = this) != null && downloader.listener != null) {
                                this.listener.downloaderDidResume(this, downloadTaskTaskForKey3, downloadTaskTaskForKey3.bytesReceived, downloadTaskTaskForKey3.bytesExpectedToReceive);
                                downloadTaskTaskForKey3.mFirstResumeCallback = true;
                            }
                            if (z3) {
                                long j10 = downloadTaskTaskForKey3.bytesReceived;
                                if (j10 > 0 && j10 == downloadTaskTaskForKey3.bytesExpectedToReceive) {
                                    downloadTaskTaskForKey3.availableLocalFilePath = str2;
                                    downloadTaskTaskForKey3.downloadEnd();
                                    return;
                                }
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            long j11 = jCurrentTimeMillis - downloadTaskTaskForKey3.updateTs;
                            if (j11 > 1000) {
                                long freeSize = TTHelper.getFreeSize(Downloader.this.mContext);
                                TTVideoEngineLog.i(Downloader.TAG, "[downloader] get free size, size = " + freeSize);
                                if (freeSize <= Downloader.this.getLimitFreeDiskSize()) {
                                    downloadTaskTaskForKey3.receiveError(new Error(Error.Download, Error.NotEnoughDiskSpace, 0, "available size is less than " + Downloader.this.getLimitFreeDiskSize() + " Byte"));
                                    if (downloadTaskTaskForKey3.mediaKeys != null) {
                                        for (int i10 = 0; i10 < downloadTaskTaskForKey3.mediaKeys.size(); i10++) {
                                            DataLoaderHelper.getDataLoader().suspendedDownload(downloadTaskTaskForKey3.mediaKeys.get(i10));
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                            if (downloadTaskTaskForKey3.updateTs < 1 || j11 >= 1000) {
                                TTVideoEngineLog.i(Downloader.TAG, "[downloader] notify listener. key = " + str);
                                Downloader downloader2 = this;
                                if (downloader2 != null && downloader2.listener != null && downloadTaskTaskForKey3.getState() != 3) {
                                    this.listener.downloaderWriteData(this, downloadTaskTaskForKey3, downloadTaskTaskForKey3.bytesReceived - downloadTaskTaskForKey3.updateBytesReceived, j11);
                                    this.listener.downloaderProgress(this, downloadTaskTaskForKey3, downloadTaskTaskForKey3.bytesReceived, downloadTaskTaskForKey3.bytesExpectedToReceive);
                                }
                                downloadTaskTaskForKey3.updateTs = jCurrentTimeMillis;
                                downloadTaskTaskForKey3.updateBytesReceived = downloadTaskTaskForKey3.bytesReceived;
                                return;
                            }
                            return;
                        }
                        TTVideoEngineLog.i(Downloader.TAG, "[downloader] task should suspend. key = " + str + ", state = " + downloadTaskTaskForKey3.getState());
                        DataLoaderHelper.getDataLoader().suspendedDownload(str);
                        Downloader.this.tryNextWaitingTask(downloadTaskTaskForKey3);
                    } catch (Throwable th) {
                        TTVideoEngineLog.d(th);
                    }
                } catch (Throwable th2) {
                    TTVideoEngineLog.d(th2);
                }
            }
        };
    }

    private void saveTaskInfo(DownloadTask downloadTask) {
        SaveInfos saveInfos = new SaveInfos();
        saveInfos.task = downloadTask;
        saveInfos.alltasks = new ArrayList<>(this.allTasks);
        ArrayList<Object> arrayList = new ArrayList<>();
        arrayList.add(this);
        arrayList.add(saveInfos);
        this.taskThread.postMessage(arrayList, 11);
    }

    @Nullable
    private ArrayList<String> stringToStringArray(String str) {
        ArrayList<String> arrayList = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String[] strArrSplit = str.split(",");
            if (strArrSplit == null || strArrSplit.length <= 0) {
                return null;
            }
            ArrayList<String> arrayList2 = new ArrayList<>();
            try {
                for (String str2 : strArrSplit) {
                    if (!TextUtils.isEmpty(str2)) {
                        arrayList2.add(str2);
                    }
                }
                return arrayList2;
            } catch (Throwable th) {
                th = th;
                arrayList = arrayList2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        TTVideoEngineLog.d(th);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DownloadTask taskForKey(String str) {
        DownloadTask downloadTask = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (DownloadTask downloadTask2 : new ArrayList(this.allTasks)) {
            ArrayList<String> arrayList = downloadTask2.mediaKeys;
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<String> it = downloadTask2.mediaKeys.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (str.equals(it.next())) {
                        downloadTask = downloadTask2;
                        break;
                    }
                }
            }
            if (downloadTask != null) {
                break;
            }
        }
        return downloadTask;
    }

    private void writeIndexesToDisk(ArrayList<DownloadTask> arrayList) {
        ArrayList<Long> arrayList2 = new ArrayList<>();
        for (DownloadTask downloadTask : arrayList) {
            if (!arrayList2.contains(Long.valueOf(downloadTask.taskIdentifier))) {
                arrayList2.add(Long.valueOf(downloadTask.taskIdentifier));
            }
        }
        Collections.sort(arrayList2);
        String strIndexToString = indexToString(arrayList2);
        this.dbObject.save(TextureRenderKeys.KEY_IS_INDEX, strIndexToString);
        SharedPreferences.Editor editorEdit = this.mContext.getSharedPreferences(tasksIndex, 0).edit();
        editorEdit.putString(TextureRenderKeys.KEY_IS_INDEX, strIndexToString);
        editorEdit.commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void writeTask(DownloadTask downloadTask, ArrayList<DownloadTask> arrayList) {
        writeIndexesToDisk(arrayList);
        String string = downloadTask.jsonObject().toString();
        String strValueOf = String.valueOf(downloadTask.taskIdentifier);
        TTVideoEngineLog.i(TAG, "[downloader] write task. key " + strValueOf + " value: " + string);
        if (arrayList.contains(downloadTask)) {
            if (this.dbObject.save(strValueOf, string)) {
                return;
            }
            TTVideoEngineLog.e(TAG, "[downloader] save task fail, videoid = " + downloadTask.videoId + " taskIdentifier = " + downloadTask.taskIdentifier);
            downloadTask.receiveError(new Error(Error.Download, Error.SaveTaskItem, -1, string));
            return;
        }
        if (this.dbObject.remove(strValueOf)) {
            return;
        }
        TTVideoEngineLog.e(TAG, "[downloader] remove task fail, videoid = " + downloadTask.videoId + " taskIdentifier = " + downloadTask.taskIdentifier);
        downloadTask.receiveError(new Error(Error.Download, Error.SaveTaskItem, -1, string));
    }

    public void cancel(DownloadTask downloadTask) {
        this.allTasks.remove(downloadTask);
        this.indexArray.remove(Long.valueOf(downloadTask.taskIdentifier));
        this.waitingTasks.remove(downloadTask);
        downloadTask.receiveError(new Error(Error.Download, Error.UserCancel, 0, "task info: " + downloadTask.toString()));
    }

    public void completeError(DownloadTask downloadTask, Error error) {
        if (downloadTask.finished && !downloadTask.canceled) {
            TTVideoEngineLog.d(TAG, "[downloader] task did finished, info = " + downloadTask.toString());
            return;
        }
        if (error != null) {
            TTVideoEngineLog.d(TAG, "[downloader] error info " + error.toString());
        }
        downloadTask.finished = true;
        saveTaskInfo(downloadTask);
        IDownloaderListener iDownloaderListener = this.listener;
        if (iDownloaderListener != null) {
            if (error == null) {
                long j = downloadTask.bytesExpectedToReceive;
                iDownloaderListener.downloaderProgress(this, downloadTask, j, j);
            }
            this.listener.downloaderDidComplete(this, downloadTask, error);
        }
        TTVideoEngineLog.d(TAG, "[downloader] task complete, task info = " + downloadTask.toString());
        tryNextWaitingTask(downloadTask);
    }

    public void downloadDidSuspened(String str) {
        Handler handler;
        if (TextUtils.isEmpty(str) || (handler = this.mHandler) == null) {
            return;
        }
        handler.sendMessage(Message.obtain(handler, 2, str));
    }

    public void downloadFail(String str, Error error) {
        if (TextUtils.isEmpty(str) || error == null || this.mHandler == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        arrayList.add(error);
        Handler handler = this.mHandler;
        handler.sendMessage(Message.obtain(handler, 1, arrayList));
    }

    public long getLimitFreeDiskSize() {
        return this.limitFreeDiskSize;
    }

    @Nullable
    public IDownloaderListener getListener() {
        return this.listener;
    }

    public long getMaxDownloadOperationCount() {
        return this.maxDownloadOperationCount;
    }

    public void invalidateAndCancelAllTasks() {
        ArrayList<DownloadTask> arrayList = this.allTasks;
        if (arrayList == null) {
            return;
        }
        for (DownloadTask downloadTask : arrayList) {
            if (downloadTask != null) {
                downloadTask.invalidateAndCancel();
            }
        }
    }

    public void loadAllTasks(Context context) {
        if (context == null) {
            TTVideoEngineLog.e(TAG, "[downloader] context == null");
            IDownloaderListener iDownloaderListener = this.listener;
            if (iDownloaderListener != null) {
                iDownloaderListener.downloaderDidLoadAllTask(this, null, new Error(Error.Download, Error.ParameterNull, 0, "context is null"));
                return;
            }
            return;
        }
        if (!DataLoaderHelper.getDataLoader().isRunning()) {
            TTVideoEngineLog.e(TAG, "[downloader] need start dataloader first.");
            IDownloaderListener iDownloaderListener2 = this.listener;
            if (iDownloaderListener2 != null) {
                iDownloaderListener2.downloaderDidLoadAllTask(this, null, new Error(Error.Download, Error.MediaLoaderNeedStart, 0, "need start medialoader"));
                return;
            }
            return;
        }
        if (this.readAllTask) {
            if (this.listener != null) {
                this.listener.downloaderDidLoadAllTask(this, new ArrayList(this.allTasks), null);
                return;
            }
            return;
        }
        if (this.loadData) {
            return;
        }
        this.loadData = true;
        this.mContext = context;
        initHandle();
        ArrayList<Object> arrayList = new ArrayList<>();
        arrayList.add(this);
        this.taskThread.postMessage(arrayList, 10);
    }

    public void progress(String str) {
        Handler handler;
        if (TextUtils.isEmpty(str) || (handler = this.mHandler) == null) {
            return;
        }
        handler.sendMessage(Message.obtain(handler, 0, str));
    }

    public void resume(DownloadTask downloadTask) {
        IDownloaderListener iDownloaderListener;
        if (FeatureManager.hasPermission()) {
            if (!this.runingTasks.contains(downloadTask)) {
                this.runingTasks.add(downloadTask);
            }
            if (this.waitingTasks.contains(downloadTask)) {
                TTVideoEngineLog.i(TAG, "[downloader] resume task. is waiting,  task = " + downloadTask.toString());
                this.waitingTasks.remove(downloadTask);
            }
            long j = downloadTask.bytesReceived;
            if (j >= 1) {
                long j9 = downloadTask.bytesExpectedToReceive;
                if (j9 >= 1 && (iDownloaderListener = this.listener) != null) {
                    iDownloaderListener.downloaderDidResume(this, downloadTask, j, j9);
                }
            }
        }
    }

    public void resumeAllTasks() {
        ArrayList<DownloadTask> arrayList = this.allTasks;
        if (arrayList == null) {
            return;
        }
        for (DownloadTask downloadTask : arrayList) {
            if (downloadTask != null && (downloadTask.getState() == 3 || downloadTask.getState() == 0)) {
                downloadTask.resume();
            }
        }
    }

    public void setLimitFreeDiskSize(long j) {
        this.limitFreeDiskSize = j;
    }

    public void setListener(IDownloaderListener iDownloaderListener) {
        this.listener = iDownloaderListener;
    }

    public void setMaxDownloadOperationCount(long j) {
        this.maxDownloadOperationCount = j;
    }

    public boolean shouldResume(DownloadTask downloadTask) {
        if (this.runingTasks.size() >= this.maxDownloadOperationCount && (!this.runingTasks.contains(downloadTask) || (downloadTask.getState() != 3 && downloadTask.getState() != 5))) {
            downloadTask.setState(1);
            if (!this.waitingTasks.contains(downloadTask)) {
                this.waitingTasks.add(downloadTask);
            }
            TTVideoEngineLog.d(TAG, "[downloader] task is waiting, task info " + downloadTask.toString());
            return false;
        }
        long freeSize = TTHelper.getFreeSize(this.mContext);
        StringBuilder sbR = AbstractC3879d.r(freeSize, "[downloader] get free size, size = ", ", limite = ");
        sbR.append(getLimitFreeDiskSize());
        TTVideoEngineLog.i(TAG, sbR.toString());
        if (freeSize > getLimitFreeDiskSize()) {
            return true;
        }
        downloadTask.receiveError(new Error(Error.Download, Error.NotEnoughDiskSpace, 0, "available size is less than 1073741824 M"));
        return false;
    }

    public void suspendAllTasks() {
        ArrayList<DownloadTask> arrayList = this.allTasks;
        if (arrayList == null) {
            return;
        }
        for (DownloadTask downloadTask : arrayList) {
            if (downloadTask != null) {
                downloadTask.suspend();
            }
        }
    }

    public boolean suspended(DownloadTask downloadTask) {
        if (!this.waitingTasks.contains(downloadTask)) {
            return true;
        }
        this.waitingTasks.remove(downloadTask);
        TTVideoEngineLog.d(TAG, "[downloader] task is waiting. key =" + downloadTask.toString());
        downloadTask.setState(3);
        return true;
    }

    public void tryNextWaitingTask(DownloadTask downloadTask) {
        if (this.runingTasks.contains(downloadTask)) {
            this.runingTasks.remove(downloadTask);
        }
        if (this.runingTasks.size() >= this.maxDownloadOperationCount) {
            TTVideoEngineLog.d(TAG, "[downloader] running task count is " + this.runingTasks.size() + " max count is " + this.maxDownloadOperationCount);
            return;
        }
        if (this.waitingTasks.size() < 1) {
            TTVideoEngineLog.d(TAG, "[downloader] waiting task is empty");
            return;
        }
        DownloadTask downloadTask2 = this.waitingTasks.get(0);
        this.waitingTasks.remove(downloadTask2);
        downloadTask2.resume();
        TTVideoEngineLog.d(TAG, "[downloader] auto resume waiting task: " + downloadTask2.toString());
    }

    @Nullable
    public DownloadURLTask urlTask(String[] strArr, String str, @Nullable String str2, DownloadTask.EncryptVersion encryptVersion) {
        if (!FeatureManager.hasPermission()) {
            return null;
        }
        if (strArr == null || strArr.length < 1 || TextUtils.isEmpty(str)) {
            TTVideoEngineLog.e(TAG, "[downloader] urls or key is invalid.");
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        Collections.addAll(arrayList, strArr);
        DownloadURLTask downloadURLTaskTaskItem = DownloadURLTask.taskItem(str, arrayList, str2, encryptVersion);
        if (downloadURLTaskTaskItem != null && (downloadURLTaskTaskItem = (DownloadURLTask) addTask(downloadURLTaskTaskItem)) != null) {
            downloadURLTaskTaskItem.updateUrls(arrayList);
        }
        return downloadURLTaskTaskItem;
    }

    @Nullable
    public DownloadVidTask vidTask(String str, Resolution resolution, boolean z3, boolean z7, boolean z10) {
        if (FeatureManager.hasPermission()) {
            return vidTask(str, resolution, z3 ? "h265" : "h264", z7, z10);
        }
        return null;
    }

    @Nullable
    public DownloadVidTask vidTask(String str, Resolution resolution, String str2, boolean z3, boolean z7) {
        return vidTask(str, resolution, str2, z3, z7, null);
    }

    @Nullable
    public DownloadVidTask vidTask(String str, Resolution resolution, String str2) {
        return vidTask(str, resolution, null, false, false, str2);
    }

    @Nullable
    public DownloadVidTask vidTask(String str, Resolution resolution, String str2, boolean z3, boolean z7, String str3) {
        if (!FeatureManager.hasPermission()) {
            return null;
        }
        DownloadVidTask downloadVidTaskTaskItem = DownloadVidTask.taskItem(str, resolution, str2, z3, z7, str3);
        if (downloadVidTaskTaskItem != null && (downloadVidTaskTaskItem = (DownloadVidTask) addTask(downloadVidTaskTaskItem)) != null) {
            downloadVidTaskTaskItem.mContext = this.mContext;
        }
        return downloadVidTaskTaskItem;
    }

    @Nullable
    public DownloadURLTask urlTask(String[] strArr, String str, @Nullable String str2) {
        if (!FeatureManager.hasPermission()) {
            return null;
        }
        if (strArr != null && strArr.length >= 1 && !TextUtils.isEmpty(str)) {
            ArrayList<String> arrayList = new ArrayList<>();
            for (String str3 : strArr) {
                arrayList.add(str3);
            }
            DownloadURLTask downloadURLTaskTaskItem = DownloadURLTask.taskItem(str, arrayList, str2);
            if (downloadURLTaskTaskItem != null && (downloadURLTaskTaskItem = (DownloadURLTask) addTask(downloadURLTaskTaskItem)) != null) {
                downloadURLTaskTaskItem.updateUrls(arrayList);
            }
            return downloadURLTaskTaskItem;
        }
        TTVideoEngineLog.e(TAG, "[downloader] urls or key is invalid.");
        return null;
    }

    @Nullable
    public DownloadVidTask vidTask(VideoModel videoModel, Resolution resolution) {
        if (!FeatureManager.hasPermission()) {
            return null;
        }
        DownloadVidTask downloadVidTaskTaskItem = DownloadVidTask.taskItem(videoModel, resolution);
        if (downloadVidTaskTaskItem != null && (downloadVidTaskTaskItem = (DownloadVidTask) addTask(downloadVidTaskTaskItem)) != null) {
            downloadVidTaskTaskItem.mContext = this.mContext;
            downloadVidTaskTaskItem.setVideoModel(videoModel);
        }
        return downloadVidTaskTaskItem;
    }
}
