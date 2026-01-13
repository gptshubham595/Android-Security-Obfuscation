package v3;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class g extends f {
    public static final int A(CharSequence charSequence) {
        p3.g.e(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int B(CharSequence charSequence, String str, int i4, boolean z4) {
        p3.g.e(charSequence, "<this>");
        p3.g.e(str, "string");
        if (!z4 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(str, i4);
        }
        int length = charSequence.length();
        if (i4 < 0) {
            i4 = 0;
        }
        int length2 = charSequence.length();
        if (length > length2) {
            length = length2;
        }
        s3.d dVar = new s3.d(i4, length, 1);
        boolean z5 = charSequence instanceof String;
        int i5 = dVar.f2873f;
        int i6 = dVar.f2872e;
        int i7 = dVar.f2871d;
        if (!z5 || str == null) {
            if ((i5 <= 0 || i7 > i6) && (i5 >= 0 || i6 > i7)) {
                return -1;
            }
            while (!G(str, charSequence, i7, str.length(), z4)) {
                if (i7 == i6) {
                    return -1;
                }
                i7 += i5;
            }
        } else {
            if ((i5 <= 0 || i7 > i6) && (i5 >= 0 || i6 > i7)) {
                return -1;
            }
            while (!F(str, (String) charSequence, i7, str.length(), z4)) {
                if (i7 == i6) {
                    return -1;
                }
                i7 += i5;
            }
        }
        return i7;
    }

    public static int C(CharSequence charSequence, char c4, int i4, int i5) {
        if ((i5 & 2) != 0) {
            i4 = 0;
        }
        p3.g.e(charSequence, "<this>");
        if (charSequence instanceof String) {
            return ((String) charSequence).indexOf(c4, i4);
        }
        char[] cArr = {c4};
        if (charSequence instanceof String) {
            return ((String) charSequence).indexOf(cArr[0], i4);
        }
        if (i4 < 0) {
            i4 = 0;
        }
        int iA = A(charSequence);
        if (i4 > iA) {
            return -1;
        }
        while (cArr[0] != charSequence.charAt(i4)) {
            if (i4 == iA) {
                return -1;
            }
            i4++;
        }
        return i4;
    }

    public static /* synthetic */ int D(CharSequence charSequence, String str, int i4, int i5) {
        if ((i5 & 2) != 0) {
            i4 = 0;
        }
        return B(charSequence, str, i4, false);
    }

    public static final boolean E(String str) {
        p3.g.e(str, "<this>");
        for (int i4 = 0; i4 < str.length(); i4++) {
            if (!o.d.s(str.charAt(i4))) {
                return false;
            }
        }
        return true;
    }

    public static final boolean F(String str, String str2, int i4, int i5, boolean z4) {
        p3.g.e(str, "<this>");
        p3.g.e(str2, "other");
        return !z4 ? str.regionMatches(0, str2, i4, i5) : str.regionMatches(z4, 0, str2, i4, i5);
    }

    public static final boolean G(CharSequence charSequence, CharSequence charSequence2, int i4, int i5, boolean z4) {
        char upperCase;
        char upperCase2;
        p3.g.e(charSequence, "<this>");
        p3.g.e(charSequence2, "other");
        if (i4 >= 0 && charSequence.length() - i5 >= 0 && i4 <= charSequence2.length() - i5) {
            for (int i6 = 0; i6 < i5; i6++) {
                char cCharAt = charSequence.charAt(i6);
                char cCharAt2 = charSequence2.charAt(i4 + i6);
                if (cCharAt == cCharAt2 || (z4 && ((upperCase = Character.toUpperCase(cCharAt)) == (upperCase2 = Character.toUpperCase(cCharAt2)) || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2)))) {
                }
            }
            return true;
        }
        return false;
    }

    public static String H(String str, String str2) {
        p3.g.e(str2, "delimiter");
        int iD = D(str, str2, 0, 6);
        if (iD == -1) {
            return str;
        }
        String strSubstring = str.substring(str2.length() + iD, str.length());
        p3.g.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String I(String str) {
        p3.g.e(str, "<this>");
        p3.g.e(str, "missingDelimiterValue");
        int iLastIndexOf = str.lastIndexOf(46, A(str));
        if (iLastIndexOf == -1) {
            return str;
        }
        String strSubstring = str.substring(iLastIndexOf + 1, str.length());
        p3.g.d(strSubstring, "substring(...)");
        return strSubstring;
    }
}
