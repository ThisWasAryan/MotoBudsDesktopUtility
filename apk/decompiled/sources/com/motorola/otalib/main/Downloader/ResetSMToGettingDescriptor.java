package com.motorola.otalib.main.Downloader;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.otalib.common.Environment.AndroidDB;
import com.motorola.otalib.main.LibCussm;
import com.motorola.otalib.main.Settings.LibSettings;
import com.motorola.otalib.platform.AndroidFileSystem;
import com.motorola.otalib.platform.OtaContext;
import kotlin.Metadata;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/otalib/main/Downloader/ResetSMToGettingDescriptor;", "", "Companion", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class ResetSMToGettingDescriptor {
    public static boolean h;
    public static Job i;
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final LibSettings e;
    public final LibCussm f;
    public final AndroidDB g;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/motorola/otalib/main/Downloader/ResetSMToGettingDescriptor$Companion;", "", "", "mRetryPending", "Z", "Lkotlinx/coroutines/Job;", "retryJob", "Lkotlinx/coroutines/Job;", "", "TAG", "Ljava/lang/String;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public ResetSMToGettingDescriptor(OtaContext otaContext, String str, String str2, String str3, boolean z, LibSettings libSettings, LibCussm libCussm, AndroidFileSystem androidFileSystem, AndroidDB androidDB) {
        libSettings.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.e = libSettings;
        this.f = libCussm;
        this.g = androidDB;
    }
}
