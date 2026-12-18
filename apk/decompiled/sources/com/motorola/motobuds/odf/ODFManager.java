package com.motorola.motobuds.odf;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.motobuds.common.Logger;
import defpackage.e3;
import java.util.List;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/odf/ODFManager;", "", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Singleton
@SourceDebugExtension
public final class ODFManager {
    public final Context a;
    public String b;
    public String c;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/motorola/motobuds/odf/ODFManager$Companion;", "", "", "MOTO_HELP_PACKAGE", "Ljava/lang/String;", "FEEDBACK_ACTION", "PACKAGE_KEY", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public ODFManager(Context context) {
        this.a = context;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0085  */
    public final Intent a() {
        String packageName;
        Intent intent = new Intent("com.motorola.help.ACTION_FEEDBACK");
        intent.setPackage("com.motorola.help");
        Context context = this.a;
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 65536);
        listQueryIntentActivities.getClass();
        if (listQueryIntentActivities.isEmpty()) {
            return null;
        }
        Intent intent2 = new Intent();
        intent2.setAction("com.motorola.help.ACTION_FEEDBACK");
        intent2.setPackage("com.motorola.help");
        intent2.addFlags(268435456);
        String str = this.b;
        if (str == null || this.c == null || str.length() == 0) {
            packageName = context.getPackageName();
        } else {
            String str2 = this.c;
            if (str2 == null) {
                Intrinsics.f("mColourId");
                throw null;
            }
            if (str2.length() == 0) {
                packageName = context.getPackageName();
            } else {
                String packageName2 = context.getPackageName();
                String str3 = this.b;
                if (str3 == null) {
                    Intrinsics.f("mModelId");
                    throw null;
                }
                String str4 = this.c;
                if (str4 == null) {
                    Intrinsics.f("mColourId");
                    throw null;
                }
                packageName = packageName2 + ":" + str3 + "/" + str4;
            }
        }
        boolean z = Logger.a;
        e3.z("extra : ", packageName, Logger.Companion.a());
        intent2.putExtra("app_package_name", packageName);
        return intent2;
    }
}
