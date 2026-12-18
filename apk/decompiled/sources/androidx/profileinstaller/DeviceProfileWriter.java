package androidx.profileinstaller;

import android.content.res.AssetManager;
import androidx.annotation.RestrictTo;
import defpackage.p1;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class DeviceProfileWriter {
    public final Executor a;
    public final ProfileInstaller.DiagnosticsCallback b;
    public final File c;
    public final String d;
    public boolean e = false;
    public DexProfileData[] f;
    public byte[] g;

    public DeviceProfileWriter(AssetManager assetManager, Executor executor, ProfileInstaller.DiagnosticsCallback diagnosticsCallback, String str, File file) {
        this.a = executor;
        this.b = diagnosticsCallback;
        this.d = str;
        this.c = file;
    }

    public final FileInputStream a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message == null || !message.contains("compressed")) {
                return null;
            }
            this.b.a();
            return null;
        }
    }

    public final void b(int i, IOException iOException) {
        this.a.execute(new p1(i, 3, this, iOException));
    }
}
