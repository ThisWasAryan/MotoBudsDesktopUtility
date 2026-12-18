package androidx.compose.ui.platform.coreshims;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class ContentCaptureSessionCompat {
    public final ContentCaptureSession a;
    public final View b;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class Api23Impl {
        @DoNotInline
        public static Bundle a(ViewStructure viewStructure) {
            return viewStructure.getExtras();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class Api29Impl {
        @DoNotInline
        public static AutofillId a(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long j) {
            return contentCaptureSession.newAutofillId(autofillId, j);
        }

        @DoNotInline
        public static ViewStructure b(ContentCaptureSession contentCaptureSession, View view) {
            return contentCaptureSession.newViewStructure(view);
        }

        @DoNotInline
        public static ViewStructure c(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long j) {
            return contentCaptureSession.newVirtualViewStructure(autofillId, j);
        }

        @DoNotInline
        public static void d(ContentCaptureSession contentCaptureSession, ViewStructure viewStructure) {
            contentCaptureSession.notifyViewAppeared(viewStructure);
        }

        @DoNotInline
        public static void e(ContentCaptureSession contentCaptureSession, AutofillId autofillId, CharSequence charSequence) {
            contentCaptureSession.notifyViewTextChanged(autofillId, charSequence);
        }

        @DoNotInline
        public static void f(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long[] jArr) {
            contentCaptureSession.notifyViewsDisappeared(autofillId, jArr);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class Api34Impl {
        @DoNotInline
        public static void a(ContentCaptureSession contentCaptureSession, List<ViewStructure> list) {
            contentCaptureSession.notifyViewsAppeared(list);
        }
    }

    public ContentCaptureSessionCompat(ContentCaptureSession contentCaptureSession, View view) {
        this.a = contentCaptureSession;
        this.b = view;
    }

    public final AutofillId a(long j) {
        return Api29Impl.a(this.a, ViewCompatShims.a(this.b).a, j);
    }

    public final ViewStructureCompat b(AutofillId autofillId, long j) {
        return new ViewStructureCompat(Api29Impl.c(this.a, autofillId, j));
    }

    public final void c(AutofillId autofillId, String str) {
        Api29Impl.e(this.a, autofillId, str);
    }

    public final void d(ArrayList arrayList) {
        int i = Build.VERSION.SDK_INT;
        ContentCaptureSession contentCaptureSession = this.a;
        if (i >= 34) {
            Api34Impl.a(contentCaptureSession, arrayList);
            return;
        }
        View view = this.b;
        ViewStructure viewStructureB = Api29Impl.b(contentCaptureSession, view);
        Api23Impl.a(viewStructureB).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
        Api29Impl.d(contentCaptureSession, viewStructureB);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Api29Impl.d(contentCaptureSession, (ViewStructure) arrayList.get(i2));
        }
        ViewStructure viewStructureB2 = Api29Impl.b(contentCaptureSession, view);
        Api23Impl.a(viewStructureB2).putBoolean("TREAT_AS_VIEW_TREE_APPEARED", true);
        Api29Impl.d(contentCaptureSession, viewStructureB2);
    }

    public final void e(long[] jArr) {
        int i = Build.VERSION.SDK_INT;
        View view = this.b;
        ContentCaptureSession contentCaptureSession = this.a;
        if (i >= 34) {
            Api29Impl.f(contentCaptureSession, ViewCompatShims.a(view).a, jArr);
            return;
        }
        ViewStructure viewStructureB = Api29Impl.b(contentCaptureSession, view);
        Api23Impl.a(viewStructureB).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
        Api29Impl.d(contentCaptureSession, viewStructureB);
        Api29Impl.f(contentCaptureSession, ViewCompatShims.a(view).a, jArr);
        ViewStructure viewStructureB2 = Api29Impl.b(contentCaptureSession, view);
        Api23Impl.a(viewStructureB2).putBoolean("TREAT_AS_VIEW_TREE_APPEARED", true);
        Api29Impl.d(contentCaptureSession, viewStructureB2);
    }
}
