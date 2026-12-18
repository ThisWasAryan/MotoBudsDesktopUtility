package com.lenovo.quantum.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.lenovo.quantum.IQuantumCallback;
import com.lenovo.quantum.IQuantumServer;
import com.lenovo.quantum.core.apibridge.dataV1.AndroidBlobData;
import com.lenovo.quantum.core.apibridge.dataV1.AndroidDataContainer;
import com.lenovo.quantum.core.apibridge.dataV1.AndroidInputData;
import com.lenovo.quantum.core.apibridge.dataV1.AndroidOutputData;
import com.lenovo.quantum.sdk.apibridge.dataV1.BlobData;
import com.lenovo.quantum.sdk.apibridge.dataV1.DataContainer;
import com.lenovo.quantum.sdk.apibridge.dataV1.InputData;
import com.lenovo.quantum.sdk.apibridge.dataV1.OutputData;
import com.lenovo.quantum.sdk.connection.ConnectionStatus;
import com.lenovo.quantum.sdk.logging.Logger;
import defpackage.l;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceManager {
    public static boolean isBinding;
    public static boolean isConnected;
    public static IQuantumServer qtService;
    public static final ServiceManager INSTANCE = new ServiceManager();
    public static final LinkedHashMap clientCallbacks = new LinkedHashMap();
    public static final ServiceManager$callbackHandler$1 callbackHandler = new IQuantumCallback.Stub() { // from class: com.lenovo.quantum.sdk.ServiceManager$callbackHandler$1
        @Override // com.lenovo.quantum.IQuantumCallback
        public void onResult(String cookie, AndroidOutputData result) {
            QTCallback qTCallback;
            cookie.getClass();
            result.getClass();
            Logger logger = Logger.INSTANCE;
            String tag = logger.getTag();
            if (logger.getDEBUG()) {
                logger.d(tag, "jobId: " + result.getJobId() + " with " + result.getStatus());
            }
            synchronized (ServiceManager.INSTANCE) {
                qTCallback = (QTCallback) ServiceManager.clientCallbacks.get(cookie);
            }
            if (qTCallback != null) {
                long jobId = result.getJobId();
                String status = result.getStatus();
                AndroidDataContainer data = result.getData();
                DataContainer dataContainer = null;
                ArrayList arrayList = null;
                if (data != null) {
                    String text = data.getText();
                    List<AndroidBlobData> binary = data.getBinary();
                    if (binary != null) {
                        arrayList = new ArrayList(CollectionsKt.o(binary, 10));
                        for (AndroidBlobData androidBlobData : binary) {
                            arrayList.add(new BlobData(androidBlobData.getMime(), androidBlobData.getData()));
                        }
                    }
                    dataContainer = new DataContainer(text, arrayList, data.getUri());
                }
                qTCallback.onResult(new OutputData(jobId, status, dataContainer));
            }
        }
    };
    public static final ServiceManager$serviceConnection$1 serviceConnection = new ServiceManager$serviceConnection$1();

    public static AndroidDataContainer convertToAndroidData(DataContainer dataContainer) {
        ArrayList arrayList;
        String text = dataContainer.getText();
        List<BlobData> binary = dataContainer.getBinary();
        if (binary != null) {
            arrayList = new ArrayList(CollectionsKt.o(binary, 10));
            for (BlobData blobData : binary) {
                arrayList.add(new AndroidBlobData(blobData.getMime(), blobData.getData()));
            }
        } else {
            arrayList = null;
        }
        return new AndroidDataContainer(text, arrayList, dataContainer.getUri());
    }

    public static boolean grantSingleUriPermission(Context context, String str) {
        String lowerCase;
        if (StringsKt.B(str)) {
            Logger logger = Logger.INSTANCE;
            logger.w(logger.getTag(), "Empty URI provided");
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            String scheme = uri.getScheme();
            if (scheme != null) {
                Locale locale = Locale.ROOT;
                locale.getClass();
                lowerCase = scheme.toLowerCase(locale);
                lowerCase.getClass();
            } else {
                lowerCase = null;
            }
            if (Intrinsics.a(lowerCase, "content") || Intrinsics.a(lowerCase, "file")) {
                Logger logger2 = Logger.INSTANCE;
                String tag = logger2.getTag();
                if (logger2.getDEBUG()) {
                    logger2.d(tag, "Valid URI scheme detected: " + uri.getScheme());
                }
            } else {
                if (lowerCase == null) {
                    Logger logger3 = Logger.INSTANCE;
                    logger3.e(logger3.getTag(), "URI missing scheme: ".concat(str));
                    return false;
                }
                Logger logger4 = Logger.INSTANCE;
                logger4.w(logger4.getTag(), l.l("Unusual URI scheme '", uri.getScheme(), "' for: ", str));
            }
            if (!validateUriAccess(context, uri)) {
                Logger logger5 = Logger.INSTANCE;
                logger5.e(logger5.getTag(), "URI not accessible: ".concat(str));
                return false;
            }
            try {
                context.grantUriPermission("com.lenovo.qiracore", uri, 65);
                Logger logger6 = Logger.INSTANCE;
                String tag2 = logger6.getTag();
                if (!logger6.getDEBUG()) {
                    return true;
                }
                logger6.d(tag2, "Successfully granted URI permission for: ".concat(str));
                return true;
            } catch (SecurityException e) {
                Logger logger7 = Logger.INSTANCE;
                logger7.e(logger7.getTag(), l.l("SecurityException granting permission for ", str, ": ", e.getMessage()));
                return false;
            } catch (Exception e2) {
                Logger logger8 = Logger.INSTANCE;
                logger8.e(logger8.getTag(), l.l("Unexpected error granting permission for ", str, ": ", e2.getMessage()));
                return false;
            }
        } catch (Exception e3) {
            Logger.INSTANCE.e(Logger.INSTANCE.getTag(), l.l("Invalid URI format: ", str, " - ", e3.getMessage()));
            return false;
        }
    }

    public static boolean grantUriPermissions(Context context, List list) {
        Iterator it = list.iterator();
        boolean z = true;
        while (it.hasNext()) {
            String str = (String) it.next();
            try {
                if (!grantSingleUriPermission(context, str)) {
                    z = false;
                }
            } catch (Exception e) {
                Logger logger = Logger.INSTANCE;
                logger.e(logger.getTag(), l.l("Exception granting URI permission for ", str, ": ", e.getMessage()));
            }
        }
        return z;
    }

    public static boolean validateUriAccess(Context context, Uri uri) {
        String lowerCase;
        try {
            String scheme = uri.getScheme();
            if (scheme != null) {
                Locale locale = Locale.ROOT;
                locale.getClass();
                lowerCase = scheme.toLowerCase(locale);
                lowerCase.getClass();
            } else {
                lowerCase = null;
            }
            if (Intrinsics.a(lowerCase, "content")) {
                InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                if (inputStreamOpenInputStream == null) {
                    return false;
                }
                inputStreamOpenInputStream.close();
                return true;
            }
            if (!Intrinsics.a(lowerCase, "file")) {
                return true;
            }
            String path = uri.getPath();
            if (path == null) {
                return false;
            }
            File file = new File(path);
            return file.exists() && file.canRead();
        } catch (Exception e) {
            Logger logger = Logger.INSTANCE;
            logger.w(logger.getTag(), "Error validating URI access for " + uri + ": " + e.getMessage());
            return false;
        }
    }

    public final synchronized void registerClient(String str, QTCallback qTCallback, Context context) {
        str.getClass();
        qTCallback.getClass();
        context.getClass();
        LinkedHashMap linkedHashMap = clientCallbacks;
        linkedHashMap.put(str, qTCallback);
        if (isConnected) {
            qTCallback.onConnectionStatus(ConnectionStatus.CONNECTED);
            return;
        }
        if (isBinding) {
            Logger logger = Logger.INSTANCE;
            String tag = logger.getTag();
            if (logger.getDEBUG()) {
                logger.d(tag, "binding in progress, client " + str + " waiting");
            }
        } else {
            isBinding = true;
            Intent intent = new Intent();
            intent.setAction("com.lenovo.qiracore.action.START");
            intent.setComponent(new ComponentName("com.lenovo.qiracore", "com.lenovo.qiracore.ServerService"));
            Logger logger2 = Logger.INSTANCE;
            String tag2 = logger2.getTag();
            if (logger2.getDEBUG()) {
                logger2.d(tag2, "first connection, binding to service");
            }
            boolean zBindService = context.bindService(intent, serviceConnection, 4097);
            if (!zBindService) {
                isBinding = false;
                try {
                    ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo("com.lenovo.qiracore", 0);
                    applicationInfo.getClass();
                    if ((applicationInfo.flags & 4) != 0) {
                        logger2.e(logger2.getTag(), "Failed to bind to service");
                        qTCallback.onConnectionStatus(ConnectionStatus.ERROR);
                        linkedHashMap.remove(str);
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                }
                Logger logger3 = Logger.INSTANCE;
                logger3.w(logger3.getTag(), "com.lenovo.qiracore is not available or is a stub, treating as not available");
                qTCallback.onConnectionStatus(ConnectionStatus.NOT_AVAILABLE);
                clientCallbacks.remove(str);
                return;
            }
            String tag3 = logger2.getTag();
            if (logger2.getDEBUG()) {
                logger2.d(tag3, "service bind initiated with success: " + zBindService);
            }
        }
    }

    public final long sendCommand(String str, Context context, InputData inputData) {
        List<String> uri;
        str.getClass();
        context.getClass();
        inputData.getClass();
        synchronized (this) {
            if (!clientCallbacks.containsKey(str)) {
                Logger logger = Logger.INSTANCE;
                logger.e(logger.getTag(), "Command from unregistered client: ".concat(str));
                return -1L;
            }
            IQuantumServer iQuantumServer = qtService;
            if (iQuantumServer == null) {
                Logger logger2 = Logger.INSTANCE;
                logger2.e(logger2.getTag(), "Service not connected");
                return -1L;
            }
            DataContainer data = inputData.getData();
            if (data != null && (uri = data.getUri()) != null && !grantUriPermissions(context, uri)) {
                Logger logger3 = Logger.INSTANCE;
                logger3.e(logger3.getTag(), "Failed to grant URI permissions");
                return -1L;
            }
            try {
                String command = inputData.getCommand();
                String sessionId = inputData.getSessionId();
                long jobId = inputData.getJobId();
                DataContainer data2 = inputData.getData();
                return iQuantumServer.sendCommand(str, new AndroidInputData(command, sessionId, jobId, data2 != null ? convertToAndroidData(data2) : null, null, 16, null));
            } catch (Exception e) {
                Logger logger4 = Logger.INSTANCE;
                logger4.e(logger4.getTag(), "Error sending command: " + e.getMessage());
                return -1L;
            }
        }
    }

    public final void serviceCleanup(ConnectionStatus connectionStatus) {
        List listK0;
        synchronized (this) {
            listK0 = CollectionsKt.k0(clientCallbacks.values());
        }
        qtService = null;
        isConnected = false;
        isBinding = false;
        try {
            Iterator it = listK0.iterator();
            while (it.hasNext()) {
                ((QTCallback) it.next()).onConnectionStatus(connectionStatus);
            }
        } catch (Exception e) {
            Logger logger = Logger.INSTANCE;
            logger.e(logger.getTag(), "failure to cleanup client " + e);
        }
    }

    public final synchronized void unregisterClient(String str, Context context) {
        try {
            str.getClass();
            context.getClass();
            LinkedHashMap linkedHashMap = clientCallbacks;
            QTCallback qTCallback = (QTCallback) linkedHashMap.remove(str);
            if (qTCallback != null) {
                Logger logger = Logger.INSTANCE;
                String tag = logger.getTag();
                if (logger.getDEBUG()) {
                    logger.d(tag, "unregisterClient cookie " + str + ", remaining clients: " + linkedHashMap.size());
                }
                qTCallback.onConnectionStatus(ConnectionStatus.DISCONNECTED);
            } else {
                Logger logger2 = Logger.INSTANCE;
                logger2.w(logger2.getTag(), "unregisterClient: cookie " + str + " not found");
            }
            if (linkedHashMap.isEmpty() && (isConnected || isBinding)) {
                Logger logger3 = Logger.INSTANCE;
                String tag2 = logger3.getTag();
                if (logger3.getDEBUG()) {
                    logger3.d(tag2, "Last client disconnecting, unbinding service");
                }
                IQuantumServer iQuantumServer = qtService;
                if (iQuantumServer != null) {
                    try {
                        iQuantumServer.registerCallback(null);
                    } catch (Exception e) {
                        String tag3 = Logger.INSTANCE.getTag();
                        Logger.INSTANCE.e(tag3, "Error unregistering callback: " + e.getMessage());
                    }
                    try {
                        context.unbindService(serviceConnection);
                    } catch (Exception e2) {
                        Logger logger4 = Logger.INSTANCE;
                        logger4.e(logger4.getTag(), "Error unbinding service: " + e2.getMessage());
                    }
                }
                qtService = null;
                isConnected = false;
                isBinding = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
