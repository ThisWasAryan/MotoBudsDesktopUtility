package androidx.slice.compat;

import android.app.PendingIntent;
import android.app.slice.Slice;
import android.app.slice.SliceManager;
import android.app.slice.SliceProvider;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.slice.SliceConvert;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class SliceProviderWrapperContainer {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class SliceProviderWrapper extends SliceProvider {
        public androidx.slice.SliceProvider f;
        public String[] g;
        public SliceManager h;

        public final void a(Uri uri) {
            if (uri != null) {
                for (String str : this.g) {
                    if (getContext().checkCallingPermission(str) == 0) {
                        this.h.grantSlicePermission(str, uri);
                        getContext().getContentResolver().notifyChange(uri, null);
                        return;
                    }
                }
            }
        }

        @Override // android.app.slice.SliceProvider, android.content.ContentProvider
        public final void attachInfo(Context context, ProviderInfo providerInfo) {
            this.f.attachInfo(context, providerInfo);
            super.attachInfo(context, providerInfo);
            this.h = (SliceManager) context.getSystemService(SliceManager.class);
        }

        @Override // android.app.slice.SliceProvider, android.content.ContentProvider
        public final Bundle call(String str, String str2, Bundle bundle) {
            Intent intent;
            Uri uri;
            if (this.g != null) {
                if ("bind_slice".equals(str)) {
                    if (bundle != null) {
                        uri = (Uri) bundle.getParcelable("slice_uri");
                    }
                    if (uri != null && this.h.checkSlicePermission(uri, Binder.getCallingPid(), Binder.getCallingUid()) != 0) {
                        a(uri);
                    }
                } else if ("map_slice".equals(str) && (intent = (Intent) bundle.getParcelable("slice_intent")) != null) {
                    onMapIntentToUri(intent);
                    throw null;
                }
                uri = null;
                if (uri != null) {
                    a(uri);
                }
            }
            if (!"androidx.remotecallback.method.PROVIDER_CALLBACK".equals(str)) {
                return super.call(str, str2, bundle);
            }
            this.f.getClass();
            return null;
        }

        @Override // android.app.slice.SliceProvider
        public final Slice onBindSlice(Uri uri, Set set) {
            androidx.slice.SliceProvider.j = SliceConvert.b(set);
            try {
                return SliceConvert.a(this.f.c(uri));
            } catch (Exception e) {
                Log.wtf("SliceProviderWrapper", "Slice with URI " + uri.toString() + " is invalid.", e);
                return null;
            } finally {
                androidx.slice.SliceProvider.j = null;
            }
        }

        @Override // android.content.ContentProvider
        public final boolean onCreate() {
            return true;
        }

        @Override // android.app.slice.SliceProvider
        public final PendingIntent onCreatePermissionRequest(Uri uri) {
            if (this.g != null) {
                a(uri);
            }
            androidx.slice.SliceProvider sliceProvider = this.f;
            getCallingPackage();
            sliceProvider.getClass();
            return super.onCreatePermissionRequest(uri);
        }

        @Override // android.app.slice.SliceProvider
        public final Collection onGetSliceDescendants(Uri uri) {
            this.f.getClass();
            return Collections.EMPTY_LIST;
        }

        @Override // android.app.slice.SliceProvider
        public final Uri onMapIntentToUri(Intent intent) {
            this.f.getClass();
            throw new UnsupportedOperationException("This provider has not implemented intent to uri mapping");
        }

        @Override // android.app.slice.SliceProvider
        public final void onSlicePinned(Uri uri) {
            androidx.slice.SliceProvider sliceProvider = this.f;
            sliceProvider.getClass();
            ArrayList arrayList = (ArrayList) sliceProvider.b();
            if (arrayList.contains(uri)) {
                return;
            }
            arrayList.add(uri);
        }

        @Override // android.app.slice.SliceProvider
        public final void onSliceUnpinned(Uri uri) {
            androidx.slice.SliceProvider sliceProvider = this.f;
            sliceProvider.getClass();
            ArrayList arrayList = (ArrayList) sliceProvider.b();
            if (arrayList.contains(uri)) {
                arrayList.remove(uri);
            }
        }
    }
}
