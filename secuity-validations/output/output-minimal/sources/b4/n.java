package b4;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class n extends m {
    public static final boolean m(String str, int i5, String str2, int i6, int i7, boolean z4) {
        v3.n.e(str, "<this>");
        v3.n.e(str2, "other");
        return !z4 ? str.regionMatches(i5, str2, i6, i7) : str.regionMatches(z4, i5, str2, i6, i7);
    }

    public static String n(CharSequence charSequence, int i5) {
        v3.n.e(charSequence, "<this>");
        if (i5 < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i5 + '.').toString());
        }
        if (i5 == 0) {
            return "";
        }
        int i6 = 1;
        if (i5 == 1) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char cCharAt = charSequence.charAt(0);
            char[] cArr = new char[i5];
            for (int i7 = 0; i7 < i5; i7++) {
                cArr[i7] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb = new StringBuilder(charSequence.length() * i5);
        if (1 <= i5) {
            while (true) {
                sb.append(charSequence);
                if (i6 == i5) {
                    break;
                }
                i6++;
            }
        }
        String string = sb.toString();
        v3.n.b(string);
        return string;
    }

    public static final String o(String str, String str2, String str3, boolean z4) {
        v3.n.e(str, "<this>");
        v3.n.e(str2, "oldValue");
        v3.n.e(str3, "newValue");
        int i5 = 0;
        int iC = o.C(str, str2, 0, z4);
        if (iC < 0) {
            return str;
        }
        int length = str2.length();
        int iE = y3.g.e(length, 1);
        int length2 = (str.length() - length) + str3.length();
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        do {
            sb.append((CharSequence) str, i5, iC);
            sb.append(str3);
            i5 = iC + length;
            if (iC >= str.length()) {
                break;
            }
            iC = o.C(str, str2, iC + iE, z4);
        } while (iC > 0);
        sb.append((CharSequence) str, i5, str.length());
        String string = sb.toString();
        v3.n.d(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ String p(String str, String str2, String str3, boolean z4, int i5, Object obj) {
        if ((i5 & 4) != 0) {
            z4 = false;
        }
        return o(str, str2, str3, z4);
    }

    public static final String q(String str, String str2, String str3, boolean z4) {
        v3.n.e(str, "<this>");
        v3.n.e(str2, "oldValue");
        v3.n.e(str3, "newValue");
        int iG = o.G(str, str2, 0, z4, 2, null);
        return iG < 0 ? str : o.T(str, iG, str2.length() + iG, str3).toString();
    }

    public static /* synthetic */ String r(String str, String str2, String str3, boolean z4, int i5, Object obj) {
        if ((i5 & 4) != 0) {
            z4 = false;
        }
        return q(str, str2, str3, z4);
    }

    public static final boolean s(String str, String str2, int i5, boolean z4) {
        v3.n.e(str, "<this>");
        v3.n.e(str2, "prefix");
        return !z4 ? str.startsWith(str2, i5) : m(str, i5, str2, 0, str2.length(), z4);
    }

    public static final boolean t(String str, String str2, boolean z4) {
        v3.n.e(str, "<this>");
        v3.n.e(str2, "prefix");
        return !z4 ? str.startsWith(str2) : m(str, 0, str2, 0, str2.length(), z4);
    }

    public static /* synthetic */ boolean u(String str, String str2, int i5, boolean z4, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            z4 = false;
        }
        return s(str, str2, i5, z4);
    }

    public static /* synthetic */ boolean v(String str, String str2, boolean z4, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            z4 = false;
        }
        return t(str, str2, z4);
    }
}
