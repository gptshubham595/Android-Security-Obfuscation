package j3;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class o extends n {
    public static int A(long[] jArr) {
        v3.n.e(jArr, "<this>");
        return jArr.length - 1;
    }

    public static int B(Object[] objArr) {
        v3.n.e(objArr, "<this>");
        return objArr.length - 1;
    }

    public static Object C(Object[] objArr, int i5) {
        v3.n.e(objArr, "<this>");
        if (i5 < 0 || i5 >= objArr.length) {
            return null;
        }
        return objArr[i5];
    }

    public static int D(Object[] objArr, Object obj) {
        v3.n.e(objArr, "<this>");
        int i5 = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i5 < length) {
                if (objArr[i5] == null) {
                    return i5;
                }
                i5++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i5 < length2) {
            if (v3.n.a(obj, objArr[i5])) {
                return i5;
            }
            i5++;
        }
        return -1;
    }

    public static final Appendable E(Object[] objArr, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i5, CharSequence charSequence4, u3.l lVar) throws IOException {
        v3.n.e(objArr, "<this>");
        v3.n.e(appendable, "buffer");
        v3.n.e(charSequence, "separator");
        v3.n.e(charSequence2, "prefix");
        v3.n.e(charSequence3, "postfix");
        v3.n.e(charSequence4, "truncated");
        appendable.append(charSequence2);
        int i6 = 0;
        for (Object obj : objArr) {
            i6++;
            if (i6 > 1) {
                appendable.append(charSequence);
            }
            if (i5 >= 0 && i6 > i5) {
                break;
            }
            b4.e.a(appendable, obj, lVar);
        }
        if (i5 >= 0 && i6 > i5) {
            appendable.append(charSequence4);
        }
        appendable.append(charSequence3);
        return appendable;
    }

    public static final String F(Object[] objArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i5, CharSequence charSequence4, u3.l lVar) {
        v3.n.e(objArr, "<this>");
        v3.n.e(charSequence, "separator");
        v3.n.e(charSequence2, "prefix");
        v3.n.e(charSequence3, "postfix");
        v3.n.e(charSequence4, "truncated");
        String string = ((StringBuilder) E(objArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i5, charSequence4, lVar)).toString();
        v3.n.d(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ String G(Object[] objArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i5, CharSequence charSequence4, u3.l lVar, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i6 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i6 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i6 & 8) != 0) {
            i5 = -1;
        }
        if ((i6 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i6 & 32) != 0) {
            lVar = null;
        }
        CharSequence charSequence5 = charSequence4;
        u3.l lVar2 = lVar;
        return F(objArr, charSequence, charSequence2, charSequence3, i5, charSequence5, lVar2);
    }

    public static int H(Object[] objArr, Object obj) {
        v3.n.e(objArr, "<this>");
        if (obj == null) {
            int length = objArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i5 = length - 1;
                    if (objArr[length] == null) {
                        return length;
                    }
                    if (i5 < 0) {
                        break;
                    }
                    length = i5;
                }
            }
        } else {
            int length2 = objArr.length - 1;
            if (length2 >= 0) {
                while (true) {
                    int i6 = length2 - 1;
                    if (v3.n.a(obj, objArr[length2])) {
                        return length2;
                    }
                    if (i6 < 0) {
                        break;
                    }
                    length2 = i6;
                }
            }
        }
        return -1;
    }

    public static char I(char[] cArr) {
        v3.n.e(cArr, "<this>");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static Object J(Object[] objArr) {
        v3.n.e(objArr, "<this>");
        if (objArr.length == 1) {
            return objArr[0];
        }
        return null;
    }

    public static List K(Object[] objArr) {
        v3.n.e(objArr, "<this>");
        int length = objArr.length;
        return length != 0 ? length != 1 ? L(objArr) : r.e(objArr[0]) : s.k();
    }

    public static final List L(Object[] objArr) {
        v3.n.e(objArr, "<this>");
        return new ArrayList(s.h(objArr));
    }

    public static boolean x(Object[] objArr, Object obj) {
        v3.n.e(objArr, "<this>");
        return D(objArr, obj) >= 0;
    }

    public static int y(int[] iArr) {
        v3.n.e(iArr, "<this>");
        if (iArr.length != 0) {
            return iArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static Object z(Object[] objArr) {
        v3.n.e(objArr, "<this>");
        if (objArr.length != 0) {
            return objArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }
}
