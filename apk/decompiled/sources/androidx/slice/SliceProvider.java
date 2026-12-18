package androidx.slice;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import androidx.collection.ArraySet;
import androidx.core.app.CoreComponentFactory;
import androidx.slice.compat.SliceProviderWrapperContainer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public abstract class SliceProvider extends ContentProvider implements CoreComponentFactory.CompatWrapped {
    public static ArraySet j;
    public final String[] f;
    public Context g = null;
    public final Object h = new Object();
    public ArrayList i;

    public SliceProvider(String... strArr) {
        this.f = strArr;
    }

    @Override // androidx.core.app.CoreComponentFactory.CompatWrapped
    public final SliceProviderWrapperContainer.SliceProviderWrapper a() {
        String[] strArr = this.f;
        SliceProviderWrapperContainer.SliceProviderWrapper sliceProviderWrapper = new SliceProviderWrapperContainer.SliceProviderWrapper(strArr);
        if (strArr == null || strArr.length == 0) {
            strArr = null;
        }
        sliceProviderWrapper.g = strArr;
        sliceProviderWrapper.f = this;
        return sliceProviderWrapper;
    }

    @Override // android.content.ContentProvider
    public final void attachInfo(Context context, ProviderInfo providerInfo) {
        String str;
        super.attachInfo(context, providerInfo);
        if (this.g == null) {
            this.g = context;
            if (providerInfo == null || (str = providerInfo.authority) == null || str.indexOf(59) == -1) {
                return;
            }
            str.split(";");
        }
    }

    public final List b() {
        synchronized (this.h) {
            try {
                if (this.i == null) {
                    this.i = new ArrayList(new SliceManagerWrapper(getContext()).a.getPinnedSlices());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.i;
    }

    @Override // android.content.ContentProvider
    public final int bulkInsert(Uri uri, ContentValues[] contentValuesArr) {
        return 0;
    }

    public abstract Slice c(Uri uri);

    @Override // android.content.ContentProvider
    public final Bundle call(String str, String str2, Bundle bundle) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final Uri canonicalize(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        return "vnd.android.slice";
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, Bundle bundle, CancellationSignal cancellationSignal) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
        return null;
    }
}
