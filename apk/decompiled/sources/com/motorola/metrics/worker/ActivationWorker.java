package com.motorola.metrics.worker;

import android.content.Context;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.motorola.metrics.repository.MetricsRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/motorola/metrics/worker/ActivationWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Companion", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ActivationWorker extends CoroutineWorker {
    public final Context g;
    public MetricsRepository h;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/metrics/worker/ActivationWorker$Companion;", "", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivationWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        this.g = context;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0109 A[Catch: Exception -> 0x0046, TryCatch #0 {Exception -> 0x0046, blocks: (B:13:0x0041, B:59:0x014e, B:61:0x0152, B:63:0x0167, B:65:0x0170, B:67:0x0189, B:69:0x018f, B:71:0x0193, B:72:0x01b2, B:74:0x01b6, B:48:0x0103, B:50:0x0109, B:52:0x011e, B:54:0x0135, B:56:0x0139, B:76:0x01be, B:79:0x01c4, B:81:0x01ca, B:83:0x01d0, B:86:0x01d8, B:88:0x01de, B:90:0x01e4, B:92:0x01ea, B:94:0x01f3, B:96:0x01f9, B:98:0x0208, B:99:0x0221, B:101:0x0225, B:102:0x022d, B:20:0x0051, B:27:0x008e, B:29:0x0096, B:31:0x00a1, B:32:0x00aa, B:34:0x00ae, B:35:0x00b3, B:37:0x00b9, B:39:0x00bd, B:41:0x00c7, B:43:0x00d7, B:45:0x00e0, B:47:0x00f9, B:106:0x0237, B:108:0x0242, B:109:0x024b, B:111:0x024f, B:23:0x0078), top: B:123:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x011e A[Catch: Exception -> 0x0046, TryCatch #0 {Exception -> 0x0046, blocks: (B:13:0x0041, B:59:0x014e, B:61:0x0152, B:63:0x0167, B:65:0x0170, B:67:0x0189, B:69:0x018f, B:71:0x0193, B:72:0x01b2, B:74:0x01b6, B:48:0x0103, B:50:0x0109, B:52:0x011e, B:54:0x0135, B:56:0x0139, B:76:0x01be, B:79:0x01c4, B:81:0x01ca, B:83:0x01d0, B:86:0x01d8, B:88:0x01de, B:90:0x01e4, B:92:0x01ea, B:94:0x01f3, B:96:0x01f9, B:98:0x0208, B:99:0x0221, B:101:0x0225, B:102:0x022d, B:20:0x0051, B:27:0x008e, B:29:0x0096, B:31:0x00a1, B:32:0x00aa, B:34:0x00ae, B:35:0x00b3, B:37:0x00b9, B:39:0x00bd, B:41:0x00c7, B:43:0x00d7, B:45:0x00e0, B:47:0x00f9, B:106:0x0237, B:108:0x0242, B:109:0x024b, B:111:0x024f, B:23:0x0078), top: B:123:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0135 A[Catch: Exception -> 0x0046, TryCatch #0 {Exception -> 0x0046, blocks: (B:13:0x0041, B:59:0x014e, B:61:0x0152, B:63:0x0167, B:65:0x0170, B:67:0x0189, B:69:0x018f, B:71:0x0193, B:72:0x01b2, B:74:0x01b6, B:48:0x0103, B:50:0x0109, B:52:0x011e, B:54:0x0135, B:56:0x0139, B:76:0x01be, B:79:0x01c4, B:81:0x01ca, B:83:0x01d0, B:86:0x01d8, B:88:0x01de, B:90:0x01e4, B:92:0x01ea, B:94:0x01f3, B:96:0x01f9, B:98:0x0208, B:99:0x0221, B:101:0x0225, B:102:0x022d, B:20:0x0051, B:27:0x008e, B:29:0x0096, B:31:0x00a1, B:32:0x00aa, B:34:0x00ae, B:35:0x00b3, B:37:0x00b9, B:39:0x00bd, B:41:0x00c7, B:43:0x00d7, B:45:0x00e0, B:47:0x00f9, B:106:0x0237, B:108:0x0242, B:109:0x024b, B:111:0x024f, B:23:0x0078), top: B:123:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0139 A[Catch: Exception -> 0x0046, TryCatch #0 {Exception -> 0x0046, blocks: (B:13:0x0041, B:59:0x014e, B:61:0x0152, B:63:0x0167, B:65:0x0170, B:67:0x0189, B:69:0x018f, B:71:0x0193, B:72:0x01b2, B:74:0x01b6, B:48:0x0103, B:50:0x0109, B:52:0x011e, B:54:0x0135, B:56:0x0139, B:76:0x01be, B:79:0x01c4, B:81:0x01ca, B:83:0x01d0, B:86:0x01d8, B:88:0x01de, B:90:0x01e4, B:92:0x01ea, B:94:0x01f3, B:96:0x01f9, B:98:0x0208, B:99:0x0221, B:101:0x0225, B:102:0x022d, B:20:0x0051, B:27:0x008e, B:29:0x0096, B:31:0x00a1, B:32:0x00aa, B:34:0x00ae, B:35:0x00b3, B:37:0x00b9, B:39:0x00bd, B:41:0x00c7, B:43:0x00d7, B:45:0x00e0, B:47:0x00f9, B:106:0x0237, B:108:0x0242, B:109:0x024b, B:111:0x024f, B:23:0x0078), top: B:123:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0151  */
    /* JADX WARN: Code duplicated, block: B:63:0x0167 A[Catch: Exception -> 0x0046, TryCatch #0 {Exception -> 0x0046, blocks: (B:13:0x0041, B:59:0x014e, B:61:0x0152, B:63:0x0167, B:65:0x0170, B:67:0x0189, B:69:0x018f, B:71:0x0193, B:72:0x01b2, B:74:0x01b6, B:48:0x0103, B:50:0x0109, B:52:0x011e, B:54:0x0135, B:56:0x0139, B:76:0x01be, B:79:0x01c4, B:81:0x01ca, B:83:0x01d0, B:86:0x01d8, B:88:0x01de, B:90:0x01e4, B:92:0x01ea, B:94:0x01f3, B:96:0x01f9, B:98:0x0208, B:99:0x0221, B:101:0x0225, B:102:0x022d, B:20:0x0051, B:27:0x008e, B:29:0x0096, B:31:0x00a1, B:32:0x00aa, B:34:0x00ae, B:35:0x00b3, B:37:0x00b9, B:39:0x00bd, B:41:0x00c7, B:43:0x00d7, B:45:0x00e0, B:47:0x00f9, B:106:0x0237, B:108:0x0242, B:109:0x024b, B:111:0x024f, B:23:0x0078), top: B:123:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0170 A[Catch: Exception -> 0x0046, TryCatch #0 {Exception -> 0x0046, blocks: (B:13:0x0041, B:59:0x014e, B:61:0x0152, B:63:0x0167, B:65:0x0170, B:67:0x0189, B:69:0x018f, B:71:0x0193, B:72:0x01b2, B:74:0x01b6, B:48:0x0103, B:50:0x0109, B:52:0x011e, B:54:0x0135, B:56:0x0139, B:76:0x01be, B:79:0x01c4, B:81:0x01ca, B:83:0x01d0, B:86:0x01d8, B:88:0x01de, B:90:0x01e4, B:92:0x01ea, B:94:0x01f3, B:96:0x01f9, B:98:0x0208, B:99:0x0221, B:101:0x0225, B:102:0x022d, B:20:0x0051, B:27:0x008e, B:29:0x0096, B:31:0x00a1, B:32:0x00aa, B:34:0x00ae, B:35:0x00b3, B:37:0x00b9, B:39:0x00bd, B:41:0x00c7, B:43:0x00d7, B:45:0x00e0, B:47:0x00f9, B:106:0x0237, B:108:0x0242, B:109:0x024b, B:111:0x024f, B:23:0x0078), top: B:123:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0189 A[Catch: Exception -> 0x0046, TryCatch #0 {Exception -> 0x0046, blocks: (B:13:0x0041, B:59:0x014e, B:61:0x0152, B:63:0x0167, B:65:0x0170, B:67:0x0189, B:69:0x018f, B:71:0x0193, B:72:0x01b2, B:74:0x01b6, B:48:0x0103, B:50:0x0109, B:52:0x011e, B:54:0x0135, B:56:0x0139, B:76:0x01be, B:79:0x01c4, B:81:0x01ca, B:83:0x01d0, B:86:0x01d8, B:88:0x01de, B:90:0x01e4, B:92:0x01ea, B:94:0x01f3, B:96:0x01f9, B:98:0x0208, B:99:0x0221, B:101:0x0225, B:102:0x022d, B:20:0x0051, B:27:0x008e, B:29:0x0096, B:31:0x00a1, B:32:0x00aa, B:34:0x00ae, B:35:0x00b3, B:37:0x00b9, B:39:0x00bd, B:41:0x00c7, B:43:0x00d7, B:45:0x00e0, B:47:0x00f9, B:106:0x0237, B:108:0x0242, B:109:0x024b, B:111:0x024f, B:23:0x0078), top: B:123:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01be A[Catch: Exception -> 0x0046, TryCatch #0 {Exception -> 0x0046, blocks: (B:13:0x0041, B:59:0x014e, B:61:0x0152, B:63:0x0167, B:65:0x0170, B:67:0x0189, B:69:0x018f, B:71:0x0193, B:72:0x01b2, B:74:0x01b6, B:48:0x0103, B:50:0x0109, B:52:0x011e, B:54:0x0135, B:56:0x0139, B:76:0x01be, B:79:0x01c4, B:81:0x01ca, B:83:0x01d0, B:86:0x01d8, B:88:0x01de, B:90:0x01e4, B:92:0x01ea, B:94:0x01f3, B:96:0x01f9, B:98:0x0208, B:99:0x0221, B:101:0x0225, B:102:0x022d, B:20:0x0051, B:27:0x008e, B:29:0x0096, B:31:0x00a1, B:32:0x00aa, B:34:0x00ae, B:35:0x00b3, B:37:0x00b9, B:39:0x00bd, B:41:0x00c7, B:43:0x00d7, B:45:0x00e0, B:47:0x00f9, B:106:0x0237, B:108:0x0242, B:109:0x024b, B:111:0x024f, B:23:0x0078), top: B:123:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c4 A[Catch: Exception -> 0x0046, TryCatch #0 {Exception -> 0x0046, blocks: (B:13:0x0041, B:59:0x014e, B:61:0x0152, B:63:0x0167, B:65:0x0170, B:67:0x0189, B:69:0x018f, B:71:0x0193, B:72:0x01b2, B:74:0x01b6, B:48:0x0103, B:50:0x0109, B:52:0x011e, B:54:0x0135, B:56:0x0139, B:76:0x01be, B:79:0x01c4, B:81:0x01ca, B:83:0x01d0, B:86:0x01d8, B:88:0x01de, B:90:0x01e4, B:92:0x01ea, B:94:0x01f3, B:96:0x01f9, B:98:0x0208, B:99:0x0221, B:101:0x0225, B:102:0x022d, B:20:0x0051, B:27:0x008e, B:29:0x0096, B:31:0x00a1, B:32:0x00aa, B:34:0x00ae, B:35:0x00b3, B:37:0x00b9, B:39:0x00bd, B:41:0x00c7, B:43:0x00d7, B:45:0x00e0, B:47:0x00f9, B:106:0x0237, B:108:0x0242, B:109:0x024b, B:111:0x024f, B:23:0x0078), top: B:123:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:84:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:86:0x01d8 A[Catch: Exception -> 0x0046, TryCatch #0 {Exception -> 0x0046, blocks: (B:13:0x0041, B:59:0x014e, B:61:0x0152, B:63:0x0167, B:65:0x0170, B:67:0x0189, B:69:0x018f, B:71:0x0193, B:72:0x01b2, B:74:0x01b6, B:48:0x0103, B:50:0x0109, B:52:0x011e, B:54:0x0135, B:56:0x0139, B:76:0x01be, B:79:0x01c4, B:81:0x01ca, B:83:0x01d0, B:86:0x01d8, B:88:0x01de, B:90:0x01e4, B:92:0x01ea, B:94:0x01f3, B:96:0x01f9, B:98:0x0208, B:99:0x0221, B:101:0x0225, B:102:0x022d, B:20:0x0051, B:27:0x008e, B:29:0x0096, B:31:0x00a1, B:32:0x00aa, B:34:0x00ae, B:35:0x00b3, B:37:0x00b9, B:39:0x00bd, B:41:0x00c7, B:43:0x00d7, B:45:0x00e0, B:47:0x00f9, B:106:0x0237, B:108:0x0242, B:109:0x024b, B:111:0x024f, B:23:0x0078), top: B:123:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:94:0x01f3 A[Catch: Exception -> 0x0046, TryCatch #0 {Exception -> 0x0046, blocks: (B:13:0x0041, B:59:0x014e, B:61:0x0152, B:63:0x0167, B:65:0x0170, B:67:0x0189, B:69:0x018f, B:71:0x0193, B:72:0x01b2, B:74:0x01b6, B:48:0x0103, B:50:0x0109, B:52:0x011e, B:54:0x0135, B:56:0x0139, B:76:0x01be, B:79:0x01c4, B:81:0x01ca, B:83:0x01d0, B:86:0x01d8, B:88:0x01de, B:90:0x01e4, B:92:0x01ea, B:94:0x01f3, B:96:0x01f9, B:98:0x0208, B:99:0x0221, B:101:0x0225, B:102:0x022d, B:20:0x0051, B:27:0x008e, B:29:0x0096, B:31:0x00a1, B:32:0x00aa, B:34:0x00ae, B:35:0x00b3, B:37:0x00b9, B:39:0x00bd, B:41:0x00c7, B:43:0x00d7, B:45:0x00e0, B:47:0x00f9, B:106:0x0237, B:108:0x0242, B:109:0x024b, B:111:0x024f, B:23:0x0078), top: B:123:0x0033 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x011c -> B:75:0x01bb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x0133 -> B:75:0x01bb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x014b -> B:59:0x014e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0151 -> B:61:0x0152). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:86:0x01d8
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // androidx.work.CoroutineWorker
    public final java.lang.Object b(kotlin.coroutines.Continuation r18) {
        /*
            Method dump skipped, instruction units count: 663
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.metrics.worker.ActivationWorker.b(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
