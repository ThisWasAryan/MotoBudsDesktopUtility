package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.util.Log;
import androidx.annotation.RestrictTo;
import defpackage.j;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.Arrays;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class ProfileInstaller {
    public static final DiagnosticsCallback a = new AnonymousClass1();
    public static final DiagnosticsCallback b = new AnonymousClass2();

    /* JADX INFO: renamed from: androidx.profileinstaller.ProfileInstaller$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass2 implements DiagnosticsCallback {
        @Override // androidx.profileinstaller.ProfileInstaller.DiagnosticsCallback
        public final void a() {
            Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
        }

        @Override // androidx.profileinstaller.ProfileInstaller.DiagnosticsCallback
        public final void b(int i, Object obj) {
            String str;
            switch (i) {
                case 1:
                    str = "RESULT_INSTALL_SUCCESS";
                    break;
                case 2:
                    str = "RESULT_ALREADY_INSTALLED";
                    break;
                case 3:
                    str = "RESULT_UNSUPPORTED_ART_VERSION";
                    break;
                case 4:
                    str = "RESULT_NOT_WRITABLE";
                    break;
                case 5:
                    str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                    break;
                case 6:
                    str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                    break;
                case 7:
                    str = "RESULT_IO_EXCEPTION";
                    break;
                case 8:
                    str = "RESULT_PARSE_EXCEPTION";
                    break;
                case 9:
                default:
                    str = "";
                    break;
                case 10:
                    str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                    break;
                case 11:
                    str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                    break;
            }
            if (i == 6 || i == 7 || i == 8) {
                Log.e("ProfileInstaller", str, (Throwable) obj);
            } else {
                Log.d("ProfileInstaller", str);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface DiagnosticCode {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface DiagnosticsCallback {
        void a();

        void b(int i, Object obj);
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ResultCode {
    }

    public static void a(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x017e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x0180 A[Catch: IllegalStateException -> 0x0166, IOException -> 0x0168, FileNotFoundException -> 0x016a, TRY_LEAVE, TryCatch #33 {FileNotFoundException -> 0x016a, IOException -> 0x0168, IllegalStateException -> 0x0166, blocks: (B:81:0x0143, B:86:0x0161, B:104:0x0180, B:102:0x017d, B:101:0x017a), top: B:286:0x0143 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x0196  */
    /* JADX WARN: Code duplicated, block: B:114:0x019f  */
    /* JADX WARN: Code duplicated, block: B:119:0x01b4 A[Catch: all -> 0x01c2, TRY_LEAVE, TryCatch #19 {all -> 0x01c2, blocks: (B:117:0x01a8, B:119:0x01b4, B:128:0x01c5), top: B:261:0x01a8 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x01c5 A[Catch: all -> 0x01c2, TRY_ENTER, TRY_LEAVE, TryCatch #19 {all -> 0x01c2, blocks: (B:117:0x01a8, B:119:0x01b4, B:128:0x01c5), top: B:261:0x01a8 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:143:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:144:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:153:0x020e A[Catch: all -> 0x024c, TryCatch #26 {all -> 0x024c, blocks: (B:151:0x0208, B:153:0x020e, B:154:0x0212, B:156:0x0218), top: B:267:0x0208 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x0218 A[Catch: all -> 0x024c, TRY_LEAVE, TryCatch #26 {all -> 0x024c, blocks: (B:151:0x0208, B:153:0x020e, B:154:0x0212, B:156:0x0218), top: B:267:0x0208 }] */
    /* JADX WARN: Code duplicated, block: B:222:0x029d  */
    /* JADX WARN: Code duplicated, block: B:226:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:250:0x014b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:0x0208 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:280:0x01f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:282:0x01a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:283:0x00f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:286:0x0143 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:287:0x021d A[EDGE_INSN: B:287:0x021d->B:158:0x021d BREAK  A[LOOP:0: B:154:0x0212->B:288:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:52:0x0100 A[Catch: all -> 0x0113, IllegalStateException -> 0x0116, IOException -> 0x0118, TRY_LEAVE, TryCatch #35 {IOException -> 0x0118, IllegalStateException -> 0x0116, blocks: (B:50:0x00f6, B:52:0x0100, B:63:0x011a, B:64:0x011f), top: B:283:0x00f6, outer: #34 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x011a A[Catch: all -> 0x0113, IllegalStateException -> 0x0116, IOException -> 0x0118, TRY_ENTER, TryCatch #35 {IOException -> 0x0118, IllegalStateException -> 0x0116, blocks: (B:50:0x00f6, B:52:0x0100, B:63:0x011a, B:64:0x011f), top: B:283:0x00f6, outer: #34 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0157 A[Catch: all -> 0x016c, TRY_LEAVE, TryCatch #6 {all -> 0x016c, blocks: (B:83:0x014b, B:85:0x0157, B:96:0x016f, B:97:0x0174), top: B:250:0x014b }] */
    /* JADX WARN: Code duplicated, block: B:96:0x016f A[Catch: all -> 0x016c, TRY_ENTER, TryCatch #6 {all -> 0x016c, blocks: (B:83:0x014b, B:85:0x0157, B:96:0x016f, B:97:0x0174), top: B:250:0x014b }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9, types: [boolean] */
    public static void b(Context context, Executor executor, DiagnosticsCallback diagnosticsCallback, boolean z) {
        boolean z2;
        ?? A;
        byte[] bArr;
        DexProfileData[] dexProfileDataArrG;
        DexProfileData[] dexProfileDataArr;
        byte[] bArr2;
        DeviceProfileWriter deviceProfileWriter;
        ?? r7;
        String str;
        FileInputStream fileInputStreamA;
        boolean zEquals;
        DiagnosticsCallback diagnosticsCallback2;
        DexProfileData[] dexProfileDataArr2;
        byte[] bArr3;
        ?? r8;
        boolean z3;
        ByteArrayInputStream byteArrayInputStream;
        Throwable th;
        FileOutputStream fileOutputStream;
        Throwable th2;
        FileChannel channel;
        FileLock fileLockTryLock;
        byte[] bArr4;
        int i;
        ?? r9;
        boolean z4;
        ByteArrayOutputStream byteArrayOutputStream;
        ?? r10;
        boolean z5;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            long j = dataInputStream.readLong();
                            dataInputStream.close();
                            z5 = j == packageInfo.lastUpdateTime;
                            if (z5) {
                                diagnosticsCallback.b(2, null);
                            }
                        } catch (Throwable th3) {
                            try {
                                dataInputStream.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (IOException unused) {
                        z5 = false;
                    }
                } else {
                    z5 = false;
                }
                if (z5) {
                    Log.d("ProfileInstaller", "Skipping profile installation for " + context.getPackageName());
                    ProfileVerifier.b(context, false);
                    return;
                }
            }
            Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
            File file2 = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
            DeviceProfileWriter deviceProfileWriter2 = new DeviceProfileWriter(assets, executor, diagnosticsCallback, name, file2);
            if (!file2.exists()) {
                try {
                    if (file2.createNewFile()) {
                        deviceProfileWriter2.e = true;
                        A = deviceProfileWriter2.a(assets, "dexopt/baseline.prof");
                        bArr = ProfileTranscoder.a;
                        if (A != 0) {
                            if (Arrays.equals(bArr, Encoding.b(A, 4))) {
                                throw new IllegalStateException("Invalid magic");
                            }
                            dexProfileDataArrG = ProfileTranscoder.g(A, Encoding.b(A, 4), deviceProfileWriter2.d);
                            A.close();
                            deviceProfileWriter2.f = dexProfileDataArrG;
                        }
                        dexProfileDataArr = deviceProfileWriter2.f;
                        bArr2 = ProfileVersion.a;
                        if (dexProfileDataArr != null) {
                            str = "dexopt/baseline.profm";
                            fileInputStreamA = deviceProfileWriter2.a(assets, "dexopt/baseline.profm");
                            r7 = str;
                            if (fileInputStreamA != null) {
                                zEquals = Arrays.equals(ProfileTranscoder.b, Encoding.b(fileInputStreamA, 4));
                                if (zEquals) {
                                    throw new IllegalStateException("Invalid magic");
                                }
                                deviceProfileWriter2.f = ProfileTranscoder.d(fileInputStreamA, Encoding.b(fileInputStreamA, 4), bArr2, dexProfileDataArr);
                                fileInputStreamA.close();
                                deviceProfileWriter = deviceProfileWriter2;
                                A = zEquals;
                            } else {
                                if (fileInputStreamA != null) {
                                    fileInputStreamA.close();
                                    r7 = str;
                                }
                                deviceProfileWriter = null;
                                A = r7;
                            }
                            if (deviceProfileWriter != null) {
                                deviceProfileWriter2 = deviceProfileWriter;
                            }
                        }
                        diagnosticsCallback2 = deviceProfileWriter2.b;
                        dexProfileDataArr2 = deviceProfileWriter2.f;
                        if (dexProfileDataArr2 != null) {
                            if (deviceProfileWriter2.e) {
                                j.m("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                return;
                            }
                            byteArrayOutputStream = new ByteArrayOutputStream();
                            byteArrayOutputStream.write(bArr);
                            byteArrayOutputStream.write(bArr2);
                            if (ProfileTranscoder.i(byteArrayOutputStream, bArr2, dexProfileDataArr2)) {
                                deviceProfileWriter2.g = byteArrayOutputStream.toByteArray();
                                byteArrayOutputStream.close();
                                deviceProfileWriter2.f = null;
                            } else {
                                diagnosticsCallback2.b(5, null);
                                deviceProfileWriter2.f = null;
                                byteArrayOutputStream.close();
                            }
                        }
                        bArr3 = deviceProfileWriter2.g;
                        if (bArr3 != null) {
                            if (deviceProfileWriter2.e) {
                                j.m("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                return;
                            }
                            byteArrayInputStream = new ByteArrayInputStream(bArr3);
                            fileOutputStream = new FileOutputStream(deviceProfileWriter2.c);
                            channel = fileOutputStream.getChannel();
                            fileLockTryLock = channel.tryLock();
                            if (fileLockTryLock != null) {
                                if (fileLockTryLock.isValid()) {
                                    bArr4 = new byte[512];
                                    while (true) {
                                        i = byteArrayInputStream.read(bArr4);
                                        if (i > 0) {
                                            break;
                                            break;
                                        }
                                        fileOutputStream.write(bArr4, 0, i);
                                    }
                                    r9 = 1;
                                    deviceProfileWriter2.b(1, null);
                                    fileLockTryLock.close();
                                    channel.close();
                                    fileOutputStream.close();
                                    byteArrayInputStream.close();
                                    deviceProfileWriter2.g = null;
                                    deviceProfileWriter2.f = null;
                                    z3 = true;
                                }
                            }
                            throw new IOException("Unable to acquire a lock on the underlying file channel.");
                        }
                        z3 = false;
                        r9 = 1;
                        if (z3) {
                            a(packageInfo, filesDir);
                        }
                        z4 = z3;
                        r10 = r9;
                    } else {
                        deviceProfileWriter2.b(4, null);
                        z2 = true;
                        z4 = false;
                        r10 = z2;
                    }
                } catch (IOException unused2) {
                    z2 = true;
                    deviceProfileWriter2.b(4, null);
                }
            } else if (file2.canWrite()) {
                deviceProfileWriter2.e = true;
                try {
                    A = deviceProfileWriter2.a(assets, "dexopt/baseline.prof");
                } catch (FileNotFoundException e) {
                    diagnosticsCallback.b(6, e);
                    A = 0;
                } catch (IOException e2) {
                    diagnosticsCallback.b(7, e2);
                    A = 0;
                }
                bArr = ProfileTranscoder.a;
                try {
                    if (A != 0) {
                        try {
                            if (Arrays.equals(bArr, Encoding.b(A, 4))) {
                                throw new IllegalStateException("Invalid magic");
                            }
                            dexProfileDataArrG = ProfileTranscoder.g(A, Encoding.b(A, 4), deviceProfileWriter2.d);
                            try {
                                A.close();
                            } catch (IOException e3) {
                                diagnosticsCallback.b(7, e3);
                            }
                            deviceProfileWriter2.f = dexProfileDataArrG;
                        } catch (IOException e4) {
                            diagnosticsCallback.b(7, e4);
                            try {
                                A.close();
                            } catch (IOException e5) {
                                diagnosticsCallback.b(7, e5);
                            }
                            dexProfileDataArrG = null;
                        } catch (IllegalStateException e6) {
                            diagnosticsCallback.b(8, e6);
                            A.close();
                            dexProfileDataArrG = null;
                        }
                    }
                    dexProfileDataArr = deviceProfileWriter2.f;
                    bArr2 = ProfileVersion.a;
                    if (dexProfileDataArr != null) {
                        try {
                            str = "dexopt/baseline.profm";
                            fileInputStreamA = deviceProfileWriter2.a(assets, "dexopt/baseline.profm");
                            r7 = str;
                            if (fileInputStreamA != null) {
                                try {
                                    zEquals = Arrays.equals(ProfileTranscoder.b, Encoding.b(fileInputStreamA, 4));
                                    if (zEquals) {
                                        throw new IllegalStateException("Invalid magic");
                                    }
                                    deviceProfileWriter2.f = ProfileTranscoder.d(fileInputStreamA, Encoding.b(fileInputStreamA, 4), bArr2, dexProfileDataArr);
                                    fileInputStreamA.close();
                                    deviceProfileWriter = deviceProfileWriter2;
                                    A = zEquals;
                                } catch (Throwable th5) {
                                    try {
                                        fileInputStreamA.close();
                                        throw th5;
                                    } catch (Throwable th6) {
                                        th5.addSuppressed(th6);
                                        throw th5;
                                    }
                                }
                            } else {
                                if (fileInputStreamA != null) {
                                    fileInputStreamA.close();
                                    r7 = str;
                                }
                                deviceProfileWriter = null;
                                A = r7;
                            }
                        } catch (FileNotFoundException e7) {
                            diagnosticsCallback.b(9, e7);
                            r7 = A;
                        } catch (IOException e8) {
                            diagnosticsCallback.b(7, e8);
                            r7 = A;
                        } catch (IllegalStateException e9) {
                            deviceProfileWriter2.f = null;
                            diagnosticsCallback.b(8, e9);
                            r7 = A;
                        }
                        if (deviceProfileWriter != null) {
                            deviceProfileWriter2 = deviceProfileWriter;
                        }
                    }
                    diagnosticsCallback2 = deviceProfileWriter2.b;
                    dexProfileDataArr2 = deviceProfileWriter2.f;
                    if (dexProfileDataArr2 != null) {
                        if (deviceProfileWriter2.e) {
                            j.m("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                            return;
                        }
                        try {
                            byteArrayOutputStream = new ByteArrayOutputStream();
                            try {
                                byteArrayOutputStream.write(bArr);
                                byteArrayOutputStream.write(bArr2);
                                if (ProfileTranscoder.i(byteArrayOutputStream, bArr2, dexProfileDataArr2)) {
                                    diagnosticsCallback2.b(5, null);
                                    deviceProfileWriter2.f = null;
                                    byteArrayOutputStream.close();
                                } else {
                                    deviceProfileWriter2.g = byteArrayOutputStream.toByteArray();
                                    byteArrayOutputStream.close();
                                    deviceProfileWriter2.f = null;
                                }
                            } catch (Throwable th7) {
                                try {
                                    byteArrayOutputStream.close();
                                    throw th7;
                                } catch (Throwable th8) {
                                    th7.addSuppressed(th8);
                                    throw th7;
                                }
                            }
                        } catch (IOException e10) {
                            diagnosticsCallback2.b(7, e10);
                        } catch (IllegalStateException e11) {
                            diagnosticsCallback2.b(8, e11);
                        }
                    }
                    bArr3 = deviceProfileWriter2.g;
                    if (bArr3 != null) {
                        z3 = false;
                        r9 = 1;
                    } else {
                        try {
                            if (deviceProfileWriter2.e) {
                                j.m("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                return;
                            }
                            try {
                                try {
                                    byteArrayInputStream = new ByteArrayInputStream(bArr3);
                                    try {
                                        try {
                                            fileOutputStream = new FileOutputStream(deviceProfileWriter2.c);
                                            try {
                                                try {
                                                    channel = fileOutputStream.getChannel();
                                                    try {
                                                        fileLockTryLock = channel.tryLock();
                                                        try {
                                                            try {
                                                                if (fileLockTryLock != null) {
                                                                    try {
                                                                        if (fileLockTryLock.isValid()) {
                                                                            bArr4 = new byte[512];
                                                                            while (true) {
                                                                                i = byteArrayInputStream.read(bArr4);
                                                                                if (i > 0) {
                                                                                    break;
                                                                                } else {
                                                                                    fileOutputStream.write(bArr4, 0, i);
                                                                                }
                                                                            }
                                                                            r9 = 1;
                                                                            deviceProfileWriter2.b(1, null);
                                                                            fileLockTryLock.close();
                                                                            channel.close();
                                                                            fileOutputStream.close();
                                                                            byteArrayInputStream.close();
                                                                            deviceProfileWriter2.g = null;
                                                                            deviceProfileWriter2.f = null;
                                                                            z3 = true;
                                                                        }
                                                                    } catch (Throwable th9) {
                                                                        th = th9;
                                                                        Throwable th10 = th;
                                                                        if (fileLockTryLock == null) {
                                                                            throw th10;
                                                                        }
                                                                        try {
                                                                            fileLockTryLock.close();
                                                                            throw th10;
                                                                        } catch (Throwable th11) {
                                                                            th10.addSuppressed(th11);
                                                                            throw th10;
                                                                        }
                                                                    }
                                                                }
                                                                throw new IOException("Unable to acquire a lock on the underlying file channel.");
                                                            } catch (Throwable th12) {
                                                                th = th12;
                                                                Throwable th13 = th;
                                                                if (channel == null) {
                                                                    throw th13;
                                                                }
                                                                try {
                                                                    channel.close();
                                                                    throw th13;
                                                                } catch (Throwable th14) {
                                                                    th13.addSuppressed(th14);
                                                                    throw th13;
                                                                }
                                                            }
                                                        } catch (Throwable th15) {
                                                            th = th15;
                                                        }
                                                    } catch (Throwable th16) {
                                                        th = th16;
                                                    }
                                                } catch (Throwable th17) {
                                                    th = th17;
                                                    th2 = th;
                                                    try {
                                                        fileOutputStream.close();
                                                        throw th2;
                                                    } catch (Throwable th18) {
                                                        th2.addSuppressed(th18);
                                                        throw th2;
                                                    }
                                                }
                                            } catch (Throwable th19) {
                                                th = th19;
                                                th2 = th;
                                                fileOutputStream.close();
                                                throw th2;
                                            }
                                        } catch (Throwable th20) {
                                            th = th20;
                                            th = th;
                                            try {
                                                byteArrayInputStream.close();
                                                throw th;
                                            } catch (Throwable th21) {
                                                th.addSuppressed(th21);
                                                throw th;
                                            }
                                        }
                                    } catch (Throwable th22) {
                                        th = th22;
                                        th = th;
                                        byteArrayInputStream.close();
                                        throw th;
                                    }
                                } catch (FileNotFoundException e12) {
                                    e = e12;
                                    deviceProfileWriter2.b(6, e);
                                    r8 = A;
                                    deviceProfileWriter2.g = null;
                                    deviceProfileWriter2.f = null;
                                    z3 = false;
                                    r9 = r8;
                                } catch (IOException e13) {
                                    e = e13;
                                    deviceProfileWriter2.b(7, e);
                                    r8 = A;
                                    deviceProfileWriter2.g = null;
                                    deviceProfileWriter2.f = null;
                                    z3 = false;
                                    r9 = r8;
                                }
                            } catch (FileNotFoundException e14) {
                                e = e14;
                                A = 1;
                                deviceProfileWriter2.b(6, e);
                                r8 = A;
                                deviceProfileWriter2.g = null;
                                deviceProfileWriter2.f = null;
                                z3 = false;
                                r9 = r8;
                            } catch (IOException e15) {
                                e = e15;
                                A = 1;
                                deviceProfileWriter2.b(7, e);
                                r8 = A;
                                deviceProfileWriter2.g = null;
                                deviceProfileWriter2.f = null;
                                z3 = false;
                                r9 = r8;
                            }
                        } catch (Throwable th23) {
                            deviceProfileWriter2.g = null;
                            deviceProfileWriter2.f = null;
                            throw th23;
                        }
                    }
                    if (z3) {
                        a(packageInfo, filesDir);
                    }
                    z4 = z3;
                    r10 = r9;
                } catch (Throwable th24) {
                    try {
                        A.close();
                        throw th24;
                    } catch (IOException e16) {
                        diagnosticsCallback.b(7, e16);
                        throw th24;
                    }
                }
            } else {
                deviceProfileWriter2.b(4, null);
                z2 = true;
                z4 = false;
                r10 = z2;
            }
            ProfileVerifier.b(context, (z4 && z) ? r10 : 0);
        } catch (PackageManager.NameNotFoundException e17) {
            diagnosticsCallback.b(7, e17);
            ProfileVerifier.b(context, false);
        }
    }

    /* JADX INFO: renamed from: androidx.profileinstaller.ProfileInstaller$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass1 implements DiagnosticsCallback {
        @Override // androidx.profileinstaller.ProfileInstaller.DiagnosticsCallback
        public final void a() {
        }

        @Override // androidx.profileinstaller.ProfileInstaller.DiagnosticsCallback
        public final void b(int i, Object obj) {
        }
    }
}
