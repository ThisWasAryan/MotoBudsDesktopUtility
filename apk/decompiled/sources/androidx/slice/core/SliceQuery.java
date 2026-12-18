package androidx.slice.core;

import android.text.TextUtils;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.slice.Slice;
import androidx.slice.SliceItem;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
public class SliceQuery {

    /* JADX INFO: renamed from: androidx.slice.core.SliceQuery$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass1 implements Filter<SliceItem> {
    }

    /* JADX INFO: renamed from: androidx.slice.core.SliceQuery$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass2 implements Filter<SliceItem> {
        public final /* synthetic */ String[] a;

        public AnonymousClass2(String[] strArr) {
            this.a = strArr;
        }
    }

    /* JADX INFO: renamed from: androidx.slice.core.SliceQuery$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass3 implements Filter<SliceItem> {
    }

    /* JADX INFO: renamed from: androidx.slice.core.SliceQuery$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass4 implements Filter<SliceItem> {
        public final /* synthetic */ String a;
        public final /* synthetic */ String[] b;
        public final /* synthetic */ String[] c;

        public AnonymousClass4(String str, String[] strArr, String[] strArr2) {
            this.a = str;
            this.b = strArr;
            this.c = strArr2;
        }
    }

    /* JADX INFO: renamed from: androidx.slice.core.SliceQuery$5, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass5 implements Filter<SliceItem> {
    }

    /* JADX INFO: renamed from: androidx.slice.core.SliceQuery$6, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass6 implements Filter<SliceItem> {
    }

    /* JADX INFO: renamed from: androidx.slice.core.SliceQuery$7, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass7 implements Filter<SliceItem> {
    }

    /* JADX INFO: renamed from: androidx.slice.core.SliceQuery$8, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass8 implements Filter<SliceItem> {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface Filter<T> {
    }

    public static SliceItem a(Slice slice, String str, String[] strArr, String[] strArr2) {
        ArrayDeque arrayDeque = new ArrayDeque();
        Collections.addAll(arrayDeque, slice.b);
        AnonymousClass4 anonymousClass4 = new AnonymousClass4(str, strArr, strArr2);
        while (!arrayDeque.isEmpty()) {
            SliceItem sliceItem = (SliceItem) arrayDeque.poll();
            String str2 = anonymousClass4.a;
            if (str2 == null || str2.equals(sliceItem.b)) {
                String[] strArr3 = anonymousClass4.b;
                int length = strArr3.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        String[] strArr4 = anonymousClass4.c;
                        if (strArr4 != null) {
                            for (String str3 : strArr4) {
                                if (sliceItem.b(str3)) {
                                    break;
                                }
                            }
                        }
                        return sliceItem;
                    }
                    String str4 = strArr3[i];
                    if (!TextUtils.isEmpty(str4) && !sliceItem.b(str4)) {
                        break;
                    }
                    i++;
                }
            }
            if ("slice".equals(sliceItem.b) || "action".equals(sliceItem.b)) {
                Collections.addAll(arrayDeque, sliceItem.a().b);
            }
        }
        return null;
    }

    public static ArrayList b(Slice slice, String[] strArr) {
        ArrayList arrayList = new ArrayList();
        ArrayDeque arrayDeque = new ArrayDeque();
        Collections.addAll(arrayDeque, slice.b);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(strArr);
        while (!arrayDeque.isEmpty()) {
            SliceItem sliceItem = (SliceItem) arrayDeque.poll();
            if ("slice".equals(sliceItem.b)) {
                String[] strArr2 = anonymousClass2.a;
                int length = strArr2.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        arrayList.add(sliceItem);
                        break;
                    }
                    String str = strArr2[i];
                    if (!TextUtils.isEmpty(str) && !sliceItem.b(str)) {
                        break;
                    }
                    i++;
                }
            }
            if ("slice".equals(sliceItem.b) || "action".equals(sliceItem.b)) {
                Collections.addAll(arrayDeque, sliceItem.a().b);
            }
        }
        return arrayList;
    }
}
