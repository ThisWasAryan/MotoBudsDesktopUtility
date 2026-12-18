package io.ktor.http;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.k;
import defpackage.u4;
import io.ktor.util.date.DateJvmKt;
import io.ktor.util.date.GMTDate;
import io.ktor.util.date.Month;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.AbstractList;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/CookieDateParser;", "", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class CookieDateParser {
    public static void a(Object obj, String str, String str2) {
        if (obj == null) {
            throw new InvalidCookieDateException(str, "Could not find ".concat(str2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0126 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x017f A[EDGE_INSN: B:114:0x017f->B:68:0x017f BREAK  A[LOOP:2: B:51:0x0117->B:56:0x0123], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:34:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:48:0x010b  */
    /* JADX WARN: Code duplicated, block: B:50:0x010f  */
    /* JADX WARN: Code duplicated, block: B:53:0x011a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0123 A[LOOP:2: B:51:0x0117->B:56:0x0123, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:59:0x0129 A[LOOP:3: B:58:0x0127->B:59:0x0129, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:62:0x0145  */
    public static GMTDate b(String str) {
        StringLexer stringLexer;
        int i;
        int i2;
        int i3;
        StringLexer stringLexer2;
        int i4;
        str.getClass();
        StringLexer stringLexer3 = new StringLexer(str);
        CookieDateBuilder cookieDateBuilder = new CookieDateBuilder();
        stringLexer3.b(new k(28));
        while (stringLexer3.b < str.length()) {
            if (stringLexer3.b < str.length() && CookieUtilsKt.c(str.charAt(stringLexer3.b))) {
                int i5 = stringLexer3.b;
                stringLexer3.b(new k(29));
                String strSubstring = str.substring(i5, stringLexer3.b);
                if (cookieDateBuilder.c == null || cookieDateBuilder.b == null || cookieDateBuilder.a == null) {
                    StringLexer stringLexer4 = new StringLexer(strSubstring);
                    int i6 = stringLexer4.b;
                    if (stringLexer4.a(CookieUtilsKt$tryParseTime$hour$1$1.f)) {
                        stringLexer4.a(CookieUtilsKt$tryParseTime$hour$1$3.f);
                        int i7 = Integer.parseInt(strSubstring.substring(i6, stringLexer4.b));
                        if (stringLexer4.a(CookieUtilsKt$tryParseTime$1.f)) {
                            int i8 = stringLexer4.b;
                            if (stringLexer4.a(CookieUtilsKt$tryParseTime$minute$1$1.f)) {
                                stringLexer4.a(CookieUtilsKt$tryParseTime$minute$1$3.f);
                                int i9 = Integer.parseInt(strSubstring.substring(i8, stringLexer4.b));
                                if (stringLexer4.a(CookieUtilsKt$tryParseTime$3.f)) {
                                    int i10 = stringLexer4.b;
                                    if (stringLexer4.a(CookieUtilsKt$tryParseTime$second$1$1.f)) {
                                        stringLexer4.a(CookieUtilsKt$tryParseTime$second$1$3.f);
                                        int i11 = Integer.parseInt(strSubstring.substring(i10, stringLexer4.b));
                                        if (stringLexer4.a(CookieUtilsKt$tryParseTime$5.f)) {
                                            stringLexer4.b(CookieUtilsKt$tryParseTime$6.f);
                                        }
                                        cookieDateBuilder.c = Integer.valueOf(i7);
                                        cookieDateBuilder.b = Integer.valueOf(i9);
                                        cookieDateBuilder.a = Integer.valueOf(i11);
                                    } else if (cookieDateBuilder.d == null) {
                                        stringLexer2 = new StringLexer(strSubstring);
                                        i4 = stringLexer2.b;
                                        if (!stringLexer2.a(CookieUtilsKt$tryParseDayOfMonth$day$1$1.f)) {
                                            stringLexer2.a(CookieUtilsKt$tryParseDayOfMonth$day$1$3.f);
                                            int i12 = Integer.parseInt(strSubstring.substring(i4, stringLexer2.b));
                                            if (stringLexer2.a(CookieUtilsKt$tryParseDayOfMonth$1.f)) {
                                                stringLexer2.b(CookieUtilsKt$tryParseDayOfMonth$2.f);
                                            }
                                            cookieDateBuilder.d = Integer.valueOf(i12);
                                        } else if (cookieDateBuilder.e == null) {
                                            if (cookieDateBuilder.f == null) {
                                                stringLexer = new StringLexer(strSubstring);
                                                i = stringLexer.b;
                                                i2 = 0;
                                                while (true) {
                                                    if (i2 < 2) {
                                                        while (i3 < 2) {
                                                            stringLexer.a(CookieUtilsKt$tryParseYear$year$1$2$1.f);
                                                        }
                                                        int i13 = Integer.parseInt(stringLexer.a.substring(i, stringLexer.b));
                                                        if (stringLexer.a(CookieUtilsKt$tryParseYear$1.f)) {
                                                            stringLexer.b(CookieUtilsKt$tryParseYear$2.f);
                                                        }
                                                        cookieDateBuilder.f = Integer.valueOf(i13);
                                                        break;
                                                    }
                                                    if (!stringLexer.a(CookieUtilsKt$tryParseYear$year$1$1$1.f)) {
                                                        break;
                                                        break;
                                                    }
                                                    i2++;
                                                }
                                            }
                                        } else if (cookieDateBuilder.f == null) {
                                            stringLexer = new StringLexer(strSubstring);
                                            i = stringLexer.b;
                                            i2 = 0;
                                            while (true) {
                                                if (i2 < 2) {
                                                    while (i3 < 2) {
                                                        stringLexer.a(CookieUtilsKt$tryParseYear$year$1$2$1.f);
                                                    }
                                                    int i14 = Integer.parseInt(stringLexer.a.substring(i, stringLexer.b));
                                                    if (stringLexer.a(CookieUtilsKt$tryParseYear$1.f)) {
                                                        stringLexer.b(CookieUtilsKt$tryParseYear$2.f);
                                                    }
                                                    cookieDateBuilder.f = Integer.valueOf(i14);
                                                    break;
                                                }
                                                if (!stringLexer.a(CookieUtilsKt$tryParseYear$year$1$1$1.f)) {
                                                    break;
                                                    break;
                                                }
                                                i2++;
                                            }
                                        }
                                    } else if (cookieDateBuilder.e == null) {
                                        if (cookieDateBuilder.f == null) {
                                            stringLexer = new StringLexer(strSubstring);
                                            i = stringLexer.b;
                                            i2 = 0;
                                            while (true) {
                                                if (i2 < 2) {
                                                    while (i3 < 2) {
                                                        stringLexer.a(CookieUtilsKt$tryParseYear$year$1$2$1.f);
                                                    }
                                                    int i15 = Integer.parseInt(stringLexer.a.substring(i, stringLexer.b));
                                                    if (stringLexer.a(CookieUtilsKt$tryParseYear$1.f)) {
                                                        stringLexer.b(CookieUtilsKt$tryParseYear$2.f);
                                                    }
                                                    cookieDateBuilder.f = Integer.valueOf(i15);
                                                    break;
                                                }
                                                if (!stringLexer.a(CookieUtilsKt$tryParseYear$year$1$1$1.f)) {
                                                    break;
                                                    break;
                                                }
                                                i2++;
                                            }
                                        }
                                    } else if (cookieDateBuilder.f == null) {
                                        stringLexer = new StringLexer(strSubstring);
                                        i = stringLexer.b;
                                        i2 = 0;
                                        while (true) {
                                            if (i2 < 2) {
                                                while (i3 < 2) {
                                                    stringLexer.a(CookieUtilsKt$tryParseYear$year$1$2$1.f);
                                                }
                                                int i16 = Integer.parseInt(stringLexer.a.substring(i, stringLexer.b));
                                                if (stringLexer.a(CookieUtilsKt$tryParseYear$1.f)) {
                                                    stringLexer.b(CookieUtilsKt$tryParseYear$2.f);
                                                }
                                                cookieDateBuilder.f = Integer.valueOf(i16);
                                                break;
                                            }
                                            if (!stringLexer.a(CookieUtilsKt$tryParseYear$year$1$1$1.f)) {
                                                break;
                                                break;
                                            }
                                            i2++;
                                        }
                                    }
                                } else if (cookieDateBuilder.d == null) {
                                    stringLexer2 = new StringLexer(strSubstring);
                                    i4 = stringLexer2.b;
                                    if (!stringLexer2.a(CookieUtilsKt$tryParseDayOfMonth$day$1$1.f)) {
                                        stringLexer2.a(CookieUtilsKt$tryParseDayOfMonth$day$1$3.f);
                                        int i17 = Integer.parseInt(strSubstring.substring(i4, stringLexer2.b));
                                        if (stringLexer2.a(CookieUtilsKt$tryParseDayOfMonth$1.f)) {
                                            stringLexer2.b(CookieUtilsKt$tryParseDayOfMonth$2.f);
                                        }
                                        cookieDateBuilder.d = Integer.valueOf(i17);
                                    } else if (cookieDateBuilder.e == null) {
                                        if (cookieDateBuilder.f == null) {
                                            stringLexer = new StringLexer(strSubstring);
                                            i = stringLexer.b;
                                            i2 = 0;
                                            while (true) {
                                                if (i2 < 2) {
                                                    while (i3 < 2) {
                                                        stringLexer.a(CookieUtilsKt$tryParseYear$year$1$2$1.f);
                                                    }
                                                    int i18 = Integer.parseInt(stringLexer.a.substring(i, stringLexer.b));
                                                    if (stringLexer.a(CookieUtilsKt$tryParseYear$1.f)) {
                                                        stringLexer.b(CookieUtilsKt$tryParseYear$2.f);
                                                    }
                                                    cookieDateBuilder.f = Integer.valueOf(i18);
                                                    break;
                                                }
                                                if (!stringLexer.a(CookieUtilsKt$tryParseYear$year$1$1$1.f)) {
                                                    break;
                                                    break;
                                                }
                                                i2++;
                                            }
                                        }
                                    } else if (cookieDateBuilder.f == null) {
                                        stringLexer = new StringLexer(strSubstring);
                                        i = stringLexer.b;
                                        i2 = 0;
                                        while (true) {
                                            if (i2 < 2) {
                                                while (i3 < 2) {
                                                    stringLexer.a(CookieUtilsKt$tryParseYear$year$1$2$1.f);
                                                }
                                                int i19 = Integer.parseInt(stringLexer.a.substring(i, stringLexer.b));
                                                if (stringLexer.a(CookieUtilsKt$tryParseYear$1.f)) {
                                                    stringLexer.b(CookieUtilsKt$tryParseYear$2.f);
                                                }
                                                cookieDateBuilder.f = Integer.valueOf(i19);
                                                break;
                                            }
                                            if (!stringLexer.a(CookieUtilsKt$tryParseYear$year$1$1$1.f)) {
                                                break;
                                                break;
                                            }
                                            i2++;
                                        }
                                    }
                                } else if (cookieDateBuilder.e == null) {
                                    if (cookieDateBuilder.f == null) {
                                        stringLexer = new StringLexer(strSubstring);
                                        i = stringLexer.b;
                                        i2 = 0;
                                        while (true) {
                                            if (i2 < 2) {
                                                while (i3 < 2) {
                                                    stringLexer.a(CookieUtilsKt$tryParseYear$year$1$2$1.f);
                                                }
                                                int i110 = Integer.parseInt(stringLexer.a.substring(i, stringLexer.b));
                                                if (stringLexer.a(CookieUtilsKt$tryParseYear$1.f)) {
                                                    stringLexer.b(CookieUtilsKt$tryParseYear$2.f);
                                                }
                                                cookieDateBuilder.f = Integer.valueOf(i110);
                                                break;
                                            }
                                            if (!stringLexer.a(CookieUtilsKt$tryParseYear$year$1$1$1.f)) {
                                                break;
                                                break;
                                            }
                                            i2++;
                                        }
                                    }
                                } else if (cookieDateBuilder.f == null) {
                                    stringLexer = new StringLexer(strSubstring);
                                    i = stringLexer.b;
                                    i2 = 0;
                                    while (true) {
                                        if (i2 < 2) {
                                            while (i3 < 2) {
                                                stringLexer.a(CookieUtilsKt$tryParseYear$year$1$2$1.f);
                                            }
                                            int i111 = Integer.parseInt(stringLexer.a.substring(i, stringLexer.b));
                                            if (stringLexer.a(CookieUtilsKt$tryParseYear$1.f)) {
                                                stringLexer.b(CookieUtilsKt$tryParseYear$2.f);
                                            }
                                            cookieDateBuilder.f = Integer.valueOf(i111);
                                            break;
                                        }
                                        if (!stringLexer.a(CookieUtilsKt$tryParseYear$year$1$1$1.f)) {
                                            break;
                                            break;
                                        }
                                        i2++;
                                    }
                                }
                            } else if (cookieDateBuilder.d == null) {
                                stringLexer2 = new StringLexer(strSubstring);
                                i4 = stringLexer2.b;
                                if (!stringLexer2.a(CookieUtilsKt$tryParseDayOfMonth$day$1$1.f)) {
                                    stringLexer2.a(CookieUtilsKt$tryParseDayOfMonth$day$1$3.f);
                                    int i112 = Integer.parseInt(strSubstring.substring(i4, stringLexer2.b));
                                    if (stringLexer2.a(CookieUtilsKt$tryParseDayOfMonth$1.f)) {
                                        stringLexer2.b(CookieUtilsKt$tryParseDayOfMonth$2.f);
                                    }
                                    cookieDateBuilder.d = Integer.valueOf(i112);
                                } else if (cookieDateBuilder.e == null) {
                                    if (cookieDateBuilder.f == null) {
                                        stringLexer = new StringLexer(strSubstring);
                                        i = stringLexer.b;
                                        i2 = 0;
                                        while (true) {
                                            if (i2 < 2) {
                                                while (i3 < 2) {
                                                    stringLexer.a(CookieUtilsKt$tryParseYear$year$1$2$1.f);
                                                }
                                                int i113 = Integer.parseInt(stringLexer.a.substring(i, stringLexer.b));
                                                if (stringLexer.a(CookieUtilsKt$tryParseYear$1.f)) {
                                                    stringLexer.b(CookieUtilsKt$tryParseYear$2.f);
                                                }
                                                cookieDateBuilder.f = Integer.valueOf(i113);
                                                break;
                                            }
                                            if (!stringLexer.a(CookieUtilsKt$tryParseYear$year$1$1$1.f)) {
                                                break;
                                                break;
                                            }
                                            i2++;
                                        }
                                    }
                                } else if (cookieDateBuilder.f == null) {
                                    stringLexer = new StringLexer(strSubstring);
                                    i = stringLexer.b;
                                    i2 = 0;
                                    while (true) {
                                        if (i2 < 2) {
                                            while (i3 < 2) {
                                                stringLexer.a(CookieUtilsKt$tryParseYear$year$1$2$1.f);
                                            }
                                            int i114 = Integer.parseInt(stringLexer.a.substring(i, stringLexer.b));
                                            if (stringLexer.a(CookieUtilsKt$tryParseYear$1.f)) {
                                                stringLexer.b(CookieUtilsKt$tryParseYear$2.f);
                                            }
                                            cookieDateBuilder.f = Integer.valueOf(i114);
                                            break;
                                        }
                                        if (!stringLexer.a(CookieUtilsKt$tryParseYear$year$1$1$1.f)) {
                                            break;
                                            break;
                                        }
                                        i2++;
                                    }
                                }
                            } else if (cookieDateBuilder.e == null) {
                                if (cookieDateBuilder.f == null) {
                                    stringLexer = new StringLexer(strSubstring);
                                    i = stringLexer.b;
                                    i2 = 0;
                                    while (true) {
                                        if (i2 < 2) {
                                            while (i3 < 2) {
                                                stringLexer.a(CookieUtilsKt$tryParseYear$year$1$2$1.f);
                                            }
                                            int i115 = Integer.parseInt(stringLexer.a.substring(i, stringLexer.b));
                                            if (stringLexer.a(CookieUtilsKt$tryParseYear$1.f)) {
                                                stringLexer.b(CookieUtilsKt$tryParseYear$2.f);
                                            }
                                            cookieDateBuilder.f = Integer.valueOf(i115);
                                            break;
                                        }
                                        if (!stringLexer.a(CookieUtilsKt$tryParseYear$year$1$1$1.f)) {
                                            break;
                                            break;
                                        }
                                        i2++;
                                    }
                                }
                            } else if (cookieDateBuilder.f == null) {
                                stringLexer = new StringLexer(strSubstring);
                                i = stringLexer.b;
                                i2 = 0;
                                while (true) {
                                    if (i2 < 2) {
                                        while (i3 < 2) {
                                            stringLexer.a(CookieUtilsKt$tryParseYear$year$1$2$1.f);
                                        }
                                        int i116 = Integer.parseInt(stringLexer.a.substring(i, stringLexer.b));
                                        if (stringLexer.a(CookieUtilsKt$tryParseYear$1.f)) {
                                            stringLexer.b(CookieUtilsKt$tryParseYear$2.f);
                                        }
                                        cookieDateBuilder.f = Integer.valueOf(i116);
                                        break;
                                    }
                                    if (!stringLexer.a(CookieUtilsKt$tryParseYear$year$1$1$1.f)) {
                                        break;
                                        break;
                                    }
                                    i2++;
                                }
                            }
                        } else if (cookieDateBuilder.d == null) {
                            stringLexer2 = new StringLexer(strSubstring);
                            i4 = stringLexer2.b;
                            if (!stringLexer2.a(CookieUtilsKt$tryParseDayOfMonth$day$1$1.f)) {
                                stringLexer2.a(CookieUtilsKt$tryParseDayOfMonth$day$1$3.f);
                                int i117 = Integer.parseInt(strSubstring.substring(i4, stringLexer2.b));
                                if (stringLexer2.a(CookieUtilsKt$tryParseDayOfMonth$1.f)) {
                                    stringLexer2.b(CookieUtilsKt$tryParseDayOfMonth$2.f);
                                }
                                cookieDateBuilder.d = Integer.valueOf(i117);
                            } else if (cookieDateBuilder.e == null) {
                                if (cookieDateBuilder.f == null) {
                                    stringLexer = new StringLexer(strSubstring);
                                    i = stringLexer.b;
                                    i2 = 0;
                                    while (true) {
                                        if (i2 < 2) {
                                            while (i3 < 2) {
                                                stringLexer.a(CookieUtilsKt$tryParseYear$year$1$2$1.f);
                                            }
                                            int i118 = Integer.parseInt(stringLexer.a.substring(i, stringLexer.b));
                                            if (stringLexer.a(CookieUtilsKt$tryParseYear$1.f)) {
                                                stringLexer.b(CookieUtilsKt$tryParseYear$2.f);
                                            }
                                            cookieDateBuilder.f = Integer.valueOf(i118);
                                            break;
                                        }
                                        if (!stringLexer.a(CookieUtilsKt$tryParseYear$year$1$1$1.f)) {
                                            break;
                                            break;
                                        }
                                        i2++;
                                    }
                                }
                            } else if (cookieDateBuilder.f == null) {
                                stringLexer = new StringLexer(strSubstring);
                                i = stringLexer.b;
                                i2 = 0;
                                while (true) {
                                    if (i2 < 2) {
                                        while (i3 < 2) {
                                            stringLexer.a(CookieUtilsKt$tryParseYear$year$1$2$1.f);
                                        }
                                        int i119 = Integer.parseInt(stringLexer.a.substring(i, stringLexer.b));
                                        if (stringLexer.a(CookieUtilsKt$tryParseYear$1.f)) {
                                            stringLexer.b(CookieUtilsKt$tryParseYear$2.f);
                                        }
                                        cookieDateBuilder.f = Integer.valueOf(i119);
                                        break;
                                    }
                                    if (!stringLexer.a(CookieUtilsKt$tryParseYear$year$1$1$1.f)) {
                                        break;
                                        break;
                                    }
                                    i2++;
                                }
                            }
                        } else if (cookieDateBuilder.e == null) {
                            if (cookieDateBuilder.f == null) {
                                stringLexer = new StringLexer(strSubstring);
                                i = stringLexer.b;
                                i2 = 0;
                                while (true) {
                                    if (i2 < 2) {
                                        while (i3 < 2) {
                                            stringLexer.a(CookieUtilsKt$tryParseYear$year$1$2$1.f);
                                        }
                                        int i1110 = Integer.parseInt(stringLexer.a.substring(i, stringLexer.b));
                                        if (stringLexer.a(CookieUtilsKt$tryParseYear$1.f)) {
                                            stringLexer.b(CookieUtilsKt$tryParseYear$2.f);
                                        }
                                        cookieDateBuilder.f = Integer.valueOf(i1110);
                                        break;
                                    }
                                    if (!stringLexer.a(CookieUtilsKt$tryParseYear$year$1$1$1.f)) {
                                        break;
                                        break;
                                    }
                                    i2++;
                                }
                            }
                        } else if (cookieDateBuilder.f == null) {
                            stringLexer = new StringLexer(strSubstring);
                            i = stringLexer.b;
                            i2 = 0;
                            while (true) {
                                if (i2 < 2) {
                                    while (i3 < 2) {
                                        stringLexer.a(CookieUtilsKt$tryParseYear$year$1$2$1.f);
                                    }
                                    int i1111 = Integer.parseInt(stringLexer.a.substring(i, stringLexer.b));
                                    if (stringLexer.a(CookieUtilsKt$tryParseYear$1.f)) {
                                        stringLexer.b(CookieUtilsKt$tryParseYear$2.f);
                                    }
                                    cookieDateBuilder.f = Integer.valueOf(i1111);
                                    break;
                                }
                                if (!stringLexer.a(CookieUtilsKt$tryParseYear$year$1$1$1.f)) {
                                    break;
                                    break;
                                }
                                i2++;
                            }
                        }
                    } else if (cookieDateBuilder.d == null) {
                        stringLexer2 = new StringLexer(strSubstring);
                        i4 = stringLexer2.b;
                        if (!stringLexer2.a(CookieUtilsKt$tryParseDayOfMonth$day$1$1.f)) {
                            stringLexer2.a(CookieUtilsKt$tryParseDayOfMonth$day$1$3.f);
                            int i1112 = Integer.parseInt(strSubstring.substring(i4, stringLexer2.b));
                            if (stringLexer2.a(CookieUtilsKt$tryParseDayOfMonth$1.f)) {
                                stringLexer2.b(CookieUtilsKt$tryParseDayOfMonth$2.f);
                            }
                            cookieDateBuilder.d = Integer.valueOf(i1112);
                        } else if (cookieDateBuilder.e == null && strSubstring.length() >= 3) {
                            Iterator it = ((AbstractList) Month.i).iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    Month month = (Month) it.next();
                                    if (StringsKt.S(strSubstring, month.f, true)) {
                                        cookieDateBuilder.e = month;
                                    }
                                } else if (cookieDateBuilder.f == null) {
                                    stringLexer = new StringLexer(strSubstring);
                                    i = stringLexer.b;
                                    i2 = 0;
                                    while (true) {
                                        if (i2 < 2) {
                                            while (i3 < 2) {
                                                stringLexer.a(CookieUtilsKt$tryParseYear$year$1$2$1.f);
                                            }
                                            int i1113 = Integer.parseInt(stringLexer.a.substring(i, stringLexer.b));
                                            if (stringLexer.a(CookieUtilsKt$tryParseYear$1.f)) {
                                                stringLexer.b(CookieUtilsKt$tryParseYear$2.f);
                                            }
                                            cookieDateBuilder.f = Integer.valueOf(i1113);
                                            break;
                                        }
                                        if (!stringLexer.a(CookieUtilsKt$tryParseYear$year$1$1$1.f)) {
                                            break;
                                            break;
                                        }
                                        i2++;
                                    }
                                }
                            }
                        } else if (cookieDateBuilder.f == null) {
                            stringLexer = new StringLexer(strSubstring);
                            i = stringLexer.b;
                            i2 = 0;
                            while (true) {
                                if (i2 < 2) {
                                    while (i3 < 2) {
                                        stringLexer.a(CookieUtilsKt$tryParseYear$year$1$2$1.f);
                                    }
                                    int i1114 = Integer.parseInt(stringLexer.a.substring(i, stringLexer.b));
                                    if (stringLexer.a(CookieUtilsKt$tryParseYear$1.f)) {
                                        stringLexer.b(CookieUtilsKt$tryParseYear$2.f);
                                    }
                                    cookieDateBuilder.f = Integer.valueOf(i1114);
                                    break;
                                }
                                if (!stringLexer.a(CookieUtilsKt$tryParseYear$year$1$1$1.f)) {
                                    break;
                                }
                                i2++;
                            }
                        }
                    } else if (cookieDateBuilder.e == null) {
                        if (cookieDateBuilder.f == null) {
                            stringLexer = new StringLexer(strSubstring);
                            i = stringLexer.b;
                            i2 = 0;
                            while (true) {
                                if (i2 < 2) {
                                    while (i3 < 2) {
                                        stringLexer.a(CookieUtilsKt$tryParseYear$year$1$2$1.f);
                                    }
                                    int i1115 = Integer.parseInt(stringLexer.a.substring(i, stringLexer.b));
                                    if (stringLexer.a(CookieUtilsKt$tryParseYear$1.f)) {
                                        stringLexer.b(CookieUtilsKt$tryParseYear$2.f);
                                    }
                                    cookieDateBuilder.f = Integer.valueOf(i1115);
                                    break;
                                }
                                if (!stringLexer.a(CookieUtilsKt$tryParseYear$year$1$1$1.f)) {
                                    break;
                                    break;
                                }
                                i2++;
                            }
                        }
                    } else if (cookieDateBuilder.f == null) {
                        stringLexer = new StringLexer(strSubstring);
                        i = stringLexer.b;
                        i2 = 0;
                        while (true) {
                            if (i2 < 2) {
                                while (i3 < 2) {
                                    stringLexer.a(CookieUtilsKt$tryParseYear$year$1$2$1.f);
                                }
                                int i1116 = Integer.parseInt(stringLexer.a.substring(i, stringLexer.b));
                                if (stringLexer.a(CookieUtilsKt$tryParseYear$1.f)) {
                                    stringLexer.b(CookieUtilsKt$tryParseYear$2.f);
                                }
                                cookieDateBuilder.f = Integer.valueOf(i1116);
                                break;
                            }
                            if (!stringLexer.a(CookieUtilsKt$tryParseYear$year$1$1$1.f)) {
                                break;
                                break;
                            }
                            i2++;
                        }
                    }
                } else if (cookieDateBuilder.d == null) {
                    stringLexer2 = new StringLexer(strSubstring);
                    i4 = stringLexer2.b;
                    if (!stringLexer2.a(CookieUtilsKt$tryParseDayOfMonth$day$1$1.f)) {
                        stringLexer2.a(CookieUtilsKt$tryParseDayOfMonth$day$1$3.f);
                        int i1117 = Integer.parseInt(strSubstring.substring(i4, stringLexer2.b));
                        if (stringLexer2.a(CookieUtilsKt$tryParseDayOfMonth$1.f)) {
                            stringLexer2.b(CookieUtilsKt$tryParseDayOfMonth$2.f);
                        }
                        cookieDateBuilder.d = Integer.valueOf(i1117);
                    } else if (cookieDateBuilder.e == null) {
                        if (cookieDateBuilder.f == null) {
                            stringLexer = new StringLexer(strSubstring);
                            i = stringLexer.b;
                            i2 = 0;
                            while (true) {
                                if (i2 < 2) {
                                    while (i3 < 2) {
                                        stringLexer.a(CookieUtilsKt$tryParseYear$year$1$2$1.f);
                                    }
                                    int i1118 = Integer.parseInt(stringLexer.a.substring(i, stringLexer.b));
                                    if (stringLexer.a(CookieUtilsKt$tryParseYear$1.f)) {
                                        stringLexer.b(CookieUtilsKt$tryParseYear$2.f);
                                    }
                                    cookieDateBuilder.f = Integer.valueOf(i1118);
                                    break;
                                }
                                if (!stringLexer.a(CookieUtilsKt$tryParseYear$year$1$1$1.f)) {
                                    break;
                                    break;
                                }
                                i2++;
                            }
                        }
                    } else if (cookieDateBuilder.f == null) {
                        stringLexer = new StringLexer(strSubstring);
                        i = stringLexer.b;
                        i2 = 0;
                        while (true) {
                            if (i2 < 2) {
                                while (i3 < 2) {
                                    stringLexer.a(CookieUtilsKt$tryParseYear$year$1$2$1.f);
                                }
                                int i1119 = Integer.parseInt(stringLexer.a.substring(i, stringLexer.b));
                                if (stringLexer.a(CookieUtilsKt$tryParseYear$1.f)) {
                                    stringLexer.b(CookieUtilsKt$tryParseYear$2.f);
                                }
                                cookieDateBuilder.f = Integer.valueOf(i1119);
                                break;
                            }
                            if (!stringLexer.a(CookieUtilsKt$tryParseYear$year$1$1$1.f)) {
                                break;
                                break;
                            }
                            i2++;
                        }
                    }
                } else if (cookieDateBuilder.e == null) {
                    if (cookieDateBuilder.f == null) {
                        stringLexer = new StringLexer(strSubstring);
                        i = stringLexer.b;
                        i2 = 0;
                        while (true) {
                            if (i2 < 2) {
                                for (i3 = 0; i3 < 2; i3++) {
                                    stringLexer.a(CookieUtilsKt$tryParseYear$year$1$2$1.f);
                                }
                                int i11110 = Integer.parseInt(stringLexer.a.substring(i, stringLexer.b));
                                if (stringLexer.a(CookieUtilsKt$tryParseYear$1.f)) {
                                    stringLexer.b(CookieUtilsKt$tryParseYear$2.f);
                                }
                                cookieDateBuilder.f = Integer.valueOf(i11110);
                                break;
                            }
                            if (!stringLexer.a(CookieUtilsKt$tryParseYear$year$1$1$1.f)) {
                                break;
                                break;
                            }
                            i2++;
                        }
                    }
                } else if (cookieDateBuilder.f == null) {
                    stringLexer = new StringLexer(strSubstring);
                    i = stringLexer.b;
                    i2 = 0;
                    while (true) {
                        if (i2 < 2) {
                            while (i3 < 2) {
                                stringLexer.a(CookieUtilsKt$tryParseYear$year$1$2$1.f);
                            }
                            int i11111 = Integer.parseInt(stringLexer.a.substring(i, stringLexer.b));
                            if (stringLexer.a(CookieUtilsKt$tryParseYear$1.f)) {
                                stringLexer.b(CookieUtilsKt$tryParseYear$2.f);
                            }
                            cookieDateBuilder.f = Integer.valueOf(i11111);
                            break;
                        }
                        if (!stringLexer.a(CookieUtilsKt$tryParseYear$year$1$1$1.f)) {
                            break;
                            break;
                        }
                        i2++;
                    }
                }
                stringLexer3.b(new u4(0));
            }
        }
        Integer num = cookieDateBuilder.f;
        IntRange intRange = new IntRange(70, 99, 1);
        if (num == null || !intRange.g(num.intValue())) {
            IntRange intRange2 = new IntRange(0, 69, 1);
            if (num != null && intRange2.g(num.intValue())) {
                Integer num2 = cookieDateBuilder.f;
                num2.getClass();
                cookieDateBuilder.f = Integer.valueOf(num2.intValue() + 2000);
            }
        } else {
            Integer num3 = cookieDateBuilder.f;
            num3.getClass();
            cookieDateBuilder.f = Integer.valueOf(num3.intValue() + 1900);
        }
        a(cookieDateBuilder.d, str, "day-of-month");
        a(cookieDateBuilder.e, str, "month");
        a(cookieDateBuilder.f, str, "year");
        a(cookieDateBuilder.c, str, "time");
        a(cookieDateBuilder.b, str, "time");
        a(cookieDateBuilder.a, str, "time");
        IntRange intRange3 = new IntRange(1, 31, 1);
        Integer num4 = cookieDateBuilder.d;
        if (num4 == null || !intRange3.g(num4.intValue())) {
            throw new InvalidCookieDateException(str, "day-of-month not in [1,31]");
        }
        Integer num5 = cookieDateBuilder.f;
        num5.getClass();
        if (num5.intValue() < 1601) {
            throw new InvalidCookieDateException(str, "year >= 1601");
        }
        Integer num6 = cookieDateBuilder.c;
        num6.getClass();
        if (num6.intValue() > 23) {
            throw new InvalidCookieDateException(str, "hours > 23");
        }
        Integer num7 = cookieDateBuilder.b;
        num7.getClass();
        if (num7.intValue() > 59) {
            throw new InvalidCookieDateException(str, "minutes > 59");
        }
        Integer num8 = cookieDateBuilder.a;
        num8.getClass();
        if (num8.intValue() > 59) {
            throw new InvalidCookieDateException(str, "seconds > 59");
        }
        Integer num9 = cookieDateBuilder.a;
        num9.getClass();
        int iIntValue = num9.intValue();
        Integer num10 = cookieDateBuilder.b;
        num10.getClass();
        int iIntValue2 = num10.intValue();
        Integer num11 = cookieDateBuilder.c;
        num11.getClass();
        int iIntValue3 = num11.intValue();
        Integer num12 = cookieDateBuilder.d;
        num12.getClass();
        int iIntValue4 = num12.intValue();
        Month month2 = cookieDateBuilder.e;
        month2.getClass();
        Integer num13 = cookieDateBuilder.f;
        num13.getClass();
        return DateJvmKt.a(iIntValue, iIntValue2, iIntValue3, iIntValue4, month2, num13.intValue());
    }
}
