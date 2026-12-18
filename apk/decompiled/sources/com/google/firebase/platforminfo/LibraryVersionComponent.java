package com.google.firebase.platforminfo;

import android.content.Context;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.Dependency;
import defpackage.f4;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class LibraryVersionComponent {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface VersionExtractor<T> {
        String b(Context context);
    }

    public static Component a(String str, String str2) {
        AutoValue_LibraryVersion autoValue_LibraryVersion = new AutoValue_LibraryVersion(str, str2);
        Component.Builder builder = new Component.Builder(LibraryVersion.class, new Class[0]);
        builder.e = 1;
        builder.f = new f4(0, autoValue_LibraryVersion);
        return builder.b();
    }

    public static Component b(final String str, final VersionExtractor versionExtractor) {
        Component.Builder builder = new Component.Builder(LibraryVersion.class, new Class[0]);
        builder.e = 1;
        builder.a(Dependency.a(Context.class));
        builder.f = new ComponentFactory() { // from class: com.google.firebase.platforminfo.b
            @Override // com.google.firebase.components.ComponentFactory
            public final Object a(ComponentContainer componentContainer) {
                return new AutoValue_LibraryVersion(str, versionExtractor.b((Context) componentContainer.a(Context.class)));
            }
        };
        return builder.b();
    }
}
