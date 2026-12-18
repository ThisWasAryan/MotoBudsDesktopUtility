package com.motorola.buds.core.utils;

import android.content.Context;
import androidx.compose.foundation.layout.WindowInsetsSides;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import okio.Okio;
import okio.Source;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/buds/core/utils/AndroidResourceReader;", "Lcom/motorola/buds/core/utils/ResourceReader;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AndroidResourceReader implements ResourceReader {
    public final Context a;

    public AndroidResourceReader(Context context) {
        this.a = context;
    }

    @Override // com.motorola.buds.core.utils.ResourceReader
    public final String a(String str) {
        try {
            InputStream inputStreamOpen = this.a.getAssets().open(str);
            inputStreamOpen.getClass();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, Charsets.a), 8192);
            try {
                String strA = TextStreamsKt.a(bufferedReader);
                bufferedReader.close();
                return strA;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.a(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Exception unused) {
            return null;
        }
    }

    public final Source b(String str) {
        try {
            InputStream inputStreamOpen = this.a.getAssets().open(str);
            inputStreamOpen.getClass();
            return Okio.f(inputStreamOpen);
        } catch (Exception unused) {
            return null;
        }
    }
}
