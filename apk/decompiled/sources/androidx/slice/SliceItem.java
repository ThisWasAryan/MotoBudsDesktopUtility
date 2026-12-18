package androidx.slice;

import android.graphics.Color;
import android.text.format.DateUtils;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.IconCompat;
import androidx.core.util.Pair;
import androidx.versionedparcelable.CustomVersionedParcelable;
import defpackage.e3;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Calendar;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
public final class SliceItem extends CustomVersionedParcelable {
    public String[] a;
    public String b;
    public String c;
    public Object d;
    public SliceItemHolder e;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RestrictTo
    public interface ActionHandler {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface SliceType {
    }

    public SliceItem(Object obj, String str, String str2, String[] strArr) {
        this.a = strArr;
        this.b = str;
        this.c = str2;
        this.d = obj;
    }

    public final Slice a() {
        boolean zEquals = "action".equals(this.b);
        Object obj = this.d;
        return zEquals ? (Slice) ((Pair) obj).b : (Slice) obj;
    }

    public final boolean b(String str) {
        for (String str2 : this.a) {
            if (Objects.equals(str2, str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:10:0x0050  */
    /* JADX WARN: Code duplicated, block: B:39:0x009c  */
    public final String c(String str) {
        String string;
        String strConcat;
        StringBuilder sbO = e3.o(str);
        sbO.append(this.b);
        if (this.c != null) {
            sbO.append('<');
            sbO.append(this.c);
            sbO.append('>');
        }
        sbO.append(' ');
        String[] strArr = this.a;
        if (strArr.length > 0) {
            Slice.a(sbO, strArr);
            sbO.append(' ');
        }
        String strConcat2 = str.concat("  ");
        String str2 = this.b;
        str2.getClass();
        switch (str2) {
            case "action":
                Object obj = ((Pair) this.d).a;
                sbO.append('[');
                sbO.append(obj);
                sbO.append("] ");
                sbO.append("{\n");
                sbO.append(a().c(strConcat2));
                sbO.append('\n');
                sbO.append(str);
                sbO.append('}');
                break;
            case "int":
                if ("color".equals(this.c)) {
                    int iIntValue = ((Integer) this.d).intValue();
                    sbO.append(String.format("a=0x%02x r=0x%02x g=0x%02x b=0x%02x", Integer.valueOf(Color.alpha(iIntValue)), Integer.valueOf(Color.red(iIntValue)), Integer.valueOf(Color.green(iIntValue)), Integer.valueOf(Color.blue(iIntValue))));
                    break;
                } else {
                    boolean zEquals = "layout_direction".equals(this.c);
                    Object obj2 = this.d;
                    if (!zEquals) {
                        sbO.append(((Integer) obj2).intValue());
                    } else {
                        int iIntValue2 = ((Integer) obj2).intValue();
                        if (iIntValue2 == 0) {
                            string = "LTR";
                        } else if (iIntValue2 == 1) {
                            string = "RTL";
                        } else if (iIntValue2 != 2) {
                            string = iIntValue2 != 3 ? Integer.toString(iIntValue2) : "LOCALE";
                        } else {
                            string = "INHERIT";
                        }
                        sbO.append(string);
                    }
                    break;
                }
                break;
            case "long":
                boolean zEquals2 = "millis".equals(this.c);
                Object obj3 = this.d;
                if (zEquals2) {
                    if (((Long) obj3).longValue() != -1) {
                        sbO.append(DateUtils.getRelativeTimeSpanString(((Long) this.d).longValue(), Calendar.getInstance().getTimeInMillis(), 1000L, 262144));
                    } else {
                        sbO.append("INFINITY");
                    }
                    break;
                } else {
                    sbO.append(((Long) obj3).longValue());
                    sbO.append('L');
                    break;
                }
                break;
            case "text":
                sbO.append('\"');
                sbO.append((CharSequence) this.d);
                sbO.append('\"');
                break;
            case "image":
                sbO.append((IconCompat) this.d);
                break;
            case "slice":
                sbO.append("{\n");
                sbO.append(a().c(strConcat2));
                sbO.append('\n');
                sbO.append(str);
                sbO.append('}');
                break;
            default:
                String str3 = this.b;
                str3.getClass();
                switch (str3) {
                    case "action":
                        strConcat = "Action";
                        break;
                    case "int":
                        strConcat = "Int";
                        break;
                    case "long":
                        strConcat = "Long";
                        break;
                    case "text":
                        strConcat = "Text";
                        break;
                    case "image":
                        strConcat = "Image";
                        break;
                    case "input":
                        strConcat = "RemoteInput";
                        break;
                    case "slice":
                        strConcat = "Slice";
                        break;
                    default:
                        strConcat = "Unrecognized format: ".concat(str3);
                        break;
                }
                sbO.append(strConcat);
                break;
        }
        sbO.append("\n");
        return sbO.toString();
    }

    public final String toString() {
        return c("");
    }
}
