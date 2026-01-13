package b4;

import java.util.NoSuchElementException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class q extends p {
    public static final String e0(String str, int i5) {
        v3.n.e(str, "<this>");
        if (i5 >= 0) {
            String strSubstring = str.substring(y3.g.h(i5, str.length()));
            v3.n.d(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i5 + " is less than zero.").toString());
    }

    public static char f0(CharSequence charSequence) {
        v3.n.e(charSequence, "<this>");
        if (charSequence.length() != 0) {
            return charSequence.charAt(o.A(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }
}
