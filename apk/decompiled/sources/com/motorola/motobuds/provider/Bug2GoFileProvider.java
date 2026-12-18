package com.motorola.motobuds.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.buds.core.database.BudsDatabaseManager;
import com.motorola.motobuds.DeviceClientImpl;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.di.Bug2GoProviderModule;
import com.motorola.motobuds.features.BudsFeatureManager;
import dagger.hilt.android.EntryPointAccessors;
import defpackage.e3;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/provider/Bug2GoFileProvider;", "Landroid/content/ContentProvider;", "<init>", "()V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class Bug2GoFileProvider extends ContentProvider {
    public static final String k;
    public static final List l;
    public static final UriMatcher m;
    public Context f;
    public MotoBudsPreferencesManager g;
    public DeviceClientImpl h;
    public BudsDatabaseManager i;
    public BudsFeatureManager j;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/motorola/motobuds/provider/Bug2GoFileProvider$Companion;", "", "", "TAG", "Ljava/lang/String;", "AUTHORITY", "LIST_CONTENTS_NAME", "", "LIST_CONTENTS_CODE", "I", "GET_FILE_NAME", "GET_FILE_CODE", "GET_FILE_PARAM", "", "allowedPackages", "Ljava/util/List;", "Landroid/content/UriMatcher;", "uriMatcher", "Landroid/content/UriMatcher;", "", "BUDS_LOG_DELAY_TIME", "J", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: renamed from: com.motorola.motobuds.provider.Bug2GoFileProvider$query$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "com.motorola.motobuds.provider.Bug2GoFileProvider$query$1", f = "Bug2GoFileProvider.kt", l = {83, 86, 87}, m = "invokeSuspend", v = 2)
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int j;
        public final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation continuation) {
            super(2, continuation);
            this.l = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return Bug2GoFileProvider.this.new AnonymousClass1(this.l, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:33:0x0071  */
        /* JADX WARN: Code duplicated, block: B:35:0x0075  */
        /* JADX WARN: Code duplicated, block: B:38:0x007e  */
        /* JADX WARN: Code duplicated, block: B:40:0x0084  */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x007b, code lost:
        
            if (com.motorola.buds.core.database.BudsDatabaseManagerExtensionsKt.a(r10, r1, r6, r9) == r0) goto L37;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
                int r1 = r9.j
                java.lang.String r2 = "mBudsDatabaseManager"
                r3 = 3
                r4 = 2
                r5 = 1
                java.lang.String r6 = r9.l
                com.motorola.motobuds.provider.Bug2GoFileProvider r7 = com.motorola.motobuds.provider.Bug2GoFileProvider.this
                r8 = 0
                if (r1 == 0) goto L29
                if (r1 == r5) goto L25
                if (r1 == r4) goto L21
                if (r1 != r3) goto L1b
                kotlin.ResultKt.b(r10)
                goto L94
            L1b:
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.j.m(r9)
                return r8
            L21:
                kotlin.ResultKt.b(r10)
                goto L6d
            L25:
                kotlin.ResultKt.b(r10)
                goto L39
            L29:
                kotlin.ResultKt.b(r10)
                com.motorola.buds.core.database.BudsDatabaseManager r10 = r7.i
                if (r10 == 0) goto L97
                r9.j = r5
                java.lang.Object r10 = r10.a(r6, r9)
                if (r10 != r0) goto L39
                goto L7d
            L39:
                com.motorola.buds.core.database.entities.BudsEntity r10 = (com.motorola.buds.core.database.entities.BudsEntity) r10
                if (r10 == 0) goto L42
                java.lang.String r1 = r10.getModelId()
                goto L43
            L42:
                r1 = r8
            L43:
                if (r1 == 0) goto L94
                com.motorola.motobuds.features.BudsFeatureManager r1 = r7.j
                if (r1 == 0) goto L8e
                java.lang.String r10 = r10.getModelId()
                com.motorola.motobuds.features.BudsFeature r5 = com.motorola.motobuds.features.BudsFeature.FW_LOGGING
                boolean r10 = r1.f(r10, r5, r8)
                if (r10 == 0) goto L94
                com.motorola.motobuds.DeviceClientImpl r10 = r7.h
                if (r10 == 0) goto L88
                r6.getClass()
                r1 = 31
                r10.m(r1, r6)
                r9.j = r4
                r4 = 120000(0x1d4c0, double:5.9288E-319)
                java.lang.Object r10 = kotlinx.coroutines.DelayKt.b(r4, r9)
                if (r10 != r0) goto L6d
                goto L7d
            L6d:
                com.motorola.buds.core.database.BudsDatabaseManager r10 = r7.i
                if (r10 == 0) goto L84
                android.content.Context r1 = r7.f
                if (r1 == 0) goto L7e
                r9.j = r3
                java.lang.Object r9 = com.motorola.buds.core.database.BudsDatabaseManagerExtensionsKt.a(r10, r1, r6, r9)
                if (r9 != r0) goto L94
            L7d:
                return r0
            L7e:
                java.lang.String r9 = "mContext"
                kotlin.jvm.internal.Intrinsics.f(r9)
                throw r8
            L84:
                kotlin.jvm.internal.Intrinsics.f(r2)
                throw r8
            L88:
                java.lang.String r9 = "mDeviceClientImpl"
                kotlin.jvm.internal.Intrinsics.f(r9)
                throw r8
            L8e:
                java.lang.String r9 = "budsFeatureManager"
                kotlin.jvm.internal.Intrinsics.f(r9)
                throw r8
            L94:
                kotlin.Unit r9 = kotlin.Unit.a
                return r9
            L97:
                kotlin.jvm.internal.Intrinsics.f(r2)
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.motorola.motobuds.provider.Bug2GoFileProvider.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static {
        boolean z = Logger.a;
        k = Logger.Companion.a();
        l = CollectionsKt.H("com.motorola.bug2go", "com.motorola.bug2go.lite");
        UriMatcher uriMatcher = new UriMatcher(-1);
        uriMatcher.addURI("com.motorola.motobuds.provider.Bug2GoFileProvider", "LIST_FILES", 0);
        uriMatcher.addURI("com.motorola.motobuds.provider.Bug2GoFileProvider", "GET_FILE", 1);
        m = uriMatcher;
    }

    public static void b(MatrixCursor matrixCursor, File file) {
        File[] fileArrListFiles;
        if (file.isFile()) {
            matrixCursor.addRow(new String[]{file.getCanonicalPath()});
            return;
        }
        if (!file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            file2.getClass();
            b(matrixCursor, file2);
        }
    }

    public final boolean a() {
        List list = l;
        if (list != null && list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (Intrinsics.a((String) it.next(), getCallingPackage())) {
                return false;
            }
        }
        return true;
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        uri.getClass();
        throw new UnsupportedOperationException("No external deletes");
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        uri.getClass();
        return "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        uri.getClass();
        throw new UnsupportedOperationException("No external inserts");
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        Context context = getContext();
        context.getClass();
        this.f = context;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        Bug2GoProviderModule bug2GoProviderModule = (Bug2GoProviderModule) EntryPointAccessors.a(applicationContext, Bug2GoProviderModule.class);
        this.g = bug2GoProviderModule.f();
        this.h = bug2GoProviderModule.j();
        this.i = bug2GoProviderModule.g();
        this.j = bug2GoProviderModule.a();
        return true;
    }

    @Override // android.content.ContentProvider
    public final ParcelFileDescriptor openFile(Uri uri, String str) {
        String queryParameter;
        uri.getClass();
        str.getClass();
        if (a()) {
            return null;
        }
        UriMatcher uriMatcher = m;
        Log.d(k, "openFile: uri match = " + uriMatcher.match(uri));
        if (uriMatcher.match(uri) != 1 || (queryParameter = uri.getQueryParameter("path")) == null) {
            return null;
        }
        return ParcelFileDescriptor.open(new File(Uri.decode(queryParameter)), 268435456);
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) throws Throwable {
        uri.getClass();
        if (!a()) {
            UriMatcher uriMatcher = m;
            int iMatch = uriMatcher.match(uri);
            String str3 = k;
            e3.y("query: Query uri match = ", iMatch, str3);
            MotoBudsPreferencesManager motoBudsPreferencesManager = this.g;
            if (motoBudsPreferencesManager == null) {
                Intrinsics.f("motoBudsPreferencesManager");
                throw null;
            }
            String strD = motoBudsPreferencesManager.d();
            if (strD != null && !StringsKt.B(strD)) {
                DefaultScheduler defaultScheduler = Dispatchers.a;
                BuildersKt.d(DefaultIoScheduler.h, new AnonymousClass1(strD, null));
                if (uriMatcher.match(uri) == 0) {
                    Log.d(str3, "query: Getting list of files");
                    MatrixCursor matrixCursor = new MatrixCursor(new String[]{"path"});
                    Context context = this.f;
                    if (context == null) {
                        Intrinsics.f("mContext");
                        throw null;
                    }
                    Iterator it = CollectionsKt.G(context.getFilesDir() + "/log").iterator();
                    while (it.hasNext()) {
                        b(matrixCursor, new File((String) it.next()));
                    }
                    return matrixCursor;
                }
            }
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        uri.getClass();
        throw new UnsupportedOperationException("No external updates");
    }
}
