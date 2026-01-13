package b4;

import i3.t;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class o extends n {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends v3.o implements u3.p {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ List f1385n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ boolean f1386o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(List list, boolean z4) {
            super(2);
            this.f1385n = list;
            this.f1386o = z4;
        }

        public final i3.n c(CharSequence charSequence, int i5) {
            v3.n.e(charSequence, "$this$$receiver");
            i3.n nVarZ = o.z(charSequence, this.f1385n, i5, this.f1386o, false);
            if (nVarZ != null) {
                return t.a(nVarZ.c(), Integer.valueOf(((String) nVarZ.d()).length()));
            }
            return null;
        }

        @Override // u3.p
        public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
            return c((CharSequence) obj, ((Number) obj2).intValue());
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ CharSequence f1387n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(CharSequence charSequence) {
            super(1);
            this.f1387n = charSequence;
        }

        @Override // u3.l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final String i(y3.f fVar) {
            v3.n.e(fVar, "it");
            return o.X(this.f1387n, fVar);
        }
    }

    public static final int A(CharSequence charSequence) {
        v3.n.e(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int B(CharSequence charSequence, char c5, int i5, boolean z4) {
        v3.n.e(charSequence, "<this>");
        return (z4 || !(charSequence instanceof String)) ? H(charSequence, new char[]{c5}, i5, z4) : ((String) charSequence).indexOf(c5, i5);
    }

    public static final int C(CharSequence charSequence, String str, int i5, boolean z4) {
        v3.n.e(charSequence, "<this>");
        v3.n.e(str, "string");
        return (z4 || !(charSequence instanceof String)) ? E(charSequence, str, i5, charSequence.length(), z4, false, 16, null) : ((String) charSequence).indexOf(str, i5);
    }

    private static final int D(CharSequence charSequence, CharSequence charSequence2, int i5, int i6, boolean z4, boolean z5) {
        y3.d fVar = !z5 ? new y3.f(y3.g.e(i5, 0), y3.g.h(i6, charSequence.length())) : y3.g.m(y3.g.h(i5, A(charSequence)), y3.g.e(i6, 0));
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int iD = fVar.d();
            int iH = fVar.h();
            int i7 = fVar.i();
            if ((i7 <= 0 || iD > iH) && (i7 >= 0 || iH > iD)) {
                return -1;
            }
            int i8 = iD;
            while (true) {
                boolean z6 = z4;
                if (n.m((String) charSequence2, 0, (String) charSequence, i8, charSequence2.length(), z6)) {
                    return i8;
                }
                if (i8 == iH) {
                    return -1;
                }
                i8 += i7;
                z4 = z6;
            }
        } else {
            boolean z7 = z4;
            int iD2 = fVar.d();
            int iH2 = fVar.h();
            int i9 = fVar.i();
            if ((i9 <= 0 || iD2 > iH2) && (i9 >= 0 || iH2 > iD2)) {
                return -1;
            }
            int i10 = iD2;
            while (true) {
                boolean z8 = z7;
                CharSequence charSequence3 = charSequence;
                CharSequence charSequence4 = charSequence2;
                z7 = z8;
                if (S(charSequence4, 0, charSequence3, i10, charSequence2.length(), z8)) {
                    return i10;
                }
                if (i10 == iH2) {
                    return -1;
                }
                i10 += i9;
                charSequence2 = charSequence4;
                charSequence = charSequence3;
            }
        }
    }

    static /* synthetic */ int E(CharSequence charSequence, CharSequence charSequence2, int i5, int i6, boolean z4, boolean z5, int i7, Object obj) {
        if ((i7 & 16) != 0) {
            z5 = false;
        }
        return D(charSequence, charSequence2, i5, i6, z4, z5);
    }

    public static /* synthetic */ int F(CharSequence charSequence, char c5, int i5, boolean z4, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            i5 = 0;
        }
        if ((i6 & 4) != 0) {
            z4 = false;
        }
        return B(charSequence, c5, i5, z4);
    }

    public static /* synthetic */ int G(CharSequence charSequence, String str, int i5, boolean z4, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            i5 = 0;
        }
        if ((i6 & 4) != 0) {
            z4 = false;
        }
        return C(charSequence, str, i5, z4);
    }

    public static final int H(CharSequence charSequence, char[] cArr, int i5, boolean z4) {
        v3.n.e(charSequence, "<this>");
        v3.n.e(cArr, "chars");
        if (!z4 && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(j3.k.I(cArr), i5);
        }
        int iE = y3.g.e(i5, 0);
        int iA = A(charSequence);
        if (iE > iA) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(iE);
            for (char c5 : cArr) {
                if (c.d(c5, cCharAt, z4)) {
                    return iE;
                }
            }
            if (iE == iA) {
                return -1;
            }
            iE++;
        }
    }

    public static final boolean I(CharSequence charSequence) {
        v3.n.e(charSequence, "<this>");
        for (int i5 = 0; i5 < charSequence.length(); i5++) {
            if (!b4.b.c(charSequence.charAt(i5))) {
                return false;
            }
        }
        return true;
    }

    public static final int J(CharSequence charSequence, char c5, int i5, boolean z4) {
        v3.n.e(charSequence, "<this>");
        return (z4 || !(charSequence instanceof String)) ? N(charSequence, new char[]{c5}, i5, z4) : ((String) charSequence).lastIndexOf(c5, i5);
    }

    public static final int K(CharSequence charSequence, String str, int i5, boolean z4) {
        v3.n.e(charSequence, "<this>");
        v3.n.e(str, "string");
        return (z4 || !(charSequence instanceof String)) ? D(charSequence, str, i5, 0, z4, true) : ((String) charSequence).lastIndexOf(str, i5);
    }

    public static /* synthetic */ int L(CharSequence charSequence, char c5, int i5, boolean z4, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            i5 = A(charSequence);
        }
        if ((i6 & 4) != 0) {
            z4 = false;
        }
        return J(charSequence, c5, i5, z4);
    }

    public static /* synthetic */ int M(CharSequence charSequence, String str, int i5, boolean z4, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            i5 = A(charSequence);
        }
        if ((i6 & 4) != 0) {
            z4 = false;
        }
        return K(charSequence, str, i5, z4);
    }

    public static final int N(CharSequence charSequence, char[] cArr, int i5, boolean z4) {
        v3.n.e(charSequence, "<this>");
        v3.n.e(cArr, "chars");
        if (!z4 && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(j3.k.I(cArr), i5);
        }
        for (int iH = y3.g.h(i5, A(charSequence)); -1 < iH; iH--) {
            char cCharAt = charSequence.charAt(iH);
            for (char c5 : cArr) {
                if (c.d(c5, cCharAt, z4)) {
                    return iH;
                }
            }
        }
        return -1;
    }

    public static final a4.d O(CharSequence charSequence) {
        v3.n.e(charSequence, "<this>");
        return W(charSequence, new String[]{"\r\n", "\n", "\r"}, false, 0, 6, null);
    }

    public static final List P(CharSequence charSequence) {
        v3.n.e(charSequence, "<this>");
        return a4.g.g(O(charSequence));
    }

    private static final a4.d Q(CharSequence charSequence, String[] strArr, int i5, boolean z4, int i6) {
        U(i6);
        return new d(charSequence, i5, i6, new a(j3.k.c(strArr), z4));
    }

    static /* synthetic */ a4.d R(CharSequence charSequence, String[] strArr, int i5, boolean z4, int i6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            i5 = 0;
        }
        if ((i7 & 4) != 0) {
            z4 = false;
        }
        if ((i7 & 8) != 0) {
            i6 = 0;
        }
        return Q(charSequence, strArr, i5, z4, i6);
    }

    public static final boolean S(CharSequence charSequence, int i5, CharSequence charSequence2, int i6, int i7, boolean z4) {
        v3.n.e(charSequence, "<this>");
        v3.n.e(charSequence2, "other");
        if (i6 < 0 || i5 < 0 || i5 > charSequence.length() - i7 || i6 > charSequence2.length() - i7) {
            return false;
        }
        for (int i8 = 0; i8 < i7; i8++) {
            if (!c.d(charSequence.charAt(i5 + i8), charSequence2.charAt(i6 + i8), z4)) {
                return false;
            }
        }
        return true;
    }

    public static final CharSequence T(CharSequence charSequence, int i5, int i6, CharSequence charSequence2) {
        v3.n.e(charSequence, "<this>");
        v3.n.e(charSequence2, "replacement");
        if (i6 >= i5) {
            StringBuilder sb = new StringBuilder();
            sb.append(charSequence, 0, i5);
            v3.n.d(sb, "append(...)");
            sb.append(charSequence2);
            sb.append(charSequence, i6, charSequence.length());
            v3.n.d(sb, "append(...)");
            return sb;
        }
        throw new IndexOutOfBoundsException("End index (" + i6 + ") is less than start index (" + i5 + ").");
    }

    public static final void U(int i5) {
        if (i5 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i5).toString());
    }

    public static final a4.d V(CharSequence charSequence, String[] strArr, boolean z4, int i5) {
        v3.n.e(charSequence, "<this>");
        v3.n.e(strArr, "delimiters");
        return a4.g.f(R(charSequence, strArr, 0, z4, i5, 2, null), new b(charSequence));
    }

    public static /* synthetic */ a4.d W(CharSequence charSequence, String[] strArr, boolean z4, int i5, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z4 = false;
        }
        if ((i6 & 4) != 0) {
            i5 = 0;
        }
        return V(charSequence, strArr, z4, i5);
    }

    public static final String X(CharSequence charSequence, y3.f fVar) {
        v3.n.e(charSequence, "<this>");
        v3.n.e(fVar, "range");
        return charSequence.subSequence(fVar.m().intValue(), fVar.l().intValue() + 1).toString();
    }

    public static final String Y(String str, char c5, String str2) {
        v3.n.e(str, "<this>");
        v3.n.e(str2, "missingDelimiterValue");
        int iF = F(str, c5, 0, false, 6, null);
        if (iF == -1) {
            return str2;
        }
        String strSubstring = str.substring(iF + 1, str.length());
        v3.n.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final String Z(String str, String str2, String str3) {
        v3.n.e(str, "<this>");
        v3.n.e(str2, "delimiter");
        v3.n.e(str3, "missingDelimiterValue");
        int iG = G(str, str2, 0, false, 6, null);
        if (iG == -1) {
            return str3;
        }
        String strSubstring = str.substring(iG + str2.length(), str.length());
        v3.n.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static /* synthetic */ String a0(String str, char c5, String str2, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            str2 = str;
        }
        return Y(str, c5, str2);
    }

    public static /* synthetic */ String b0(String str, String str2, String str3, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            str3 = str;
        }
        return Z(str, str2, str3);
    }

    public static final String c0(String str, char c5, String str2) {
        v3.n.e(str, "<this>");
        v3.n.e(str2, "missingDelimiterValue");
        int iL = L(str, c5, 0, false, 6, null);
        if (iL == -1) {
            return str2;
        }
        String strSubstring = str.substring(iL + 1, str.length());
        v3.n.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static /* synthetic */ String d0(String str, char c5, String str2, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            str2 = str;
        }
        return c0(str, c5, str2);
    }

    public static final boolean x(CharSequence charSequence, char c5, boolean z4) {
        v3.n.e(charSequence, "<this>");
        return F(charSequence, c5, 0, z4, 2, null) >= 0;
    }

    public static /* synthetic */ boolean y(CharSequence charSequence, char c5, boolean z4, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            z4 = false;
        }
        return x(charSequence, c5, z4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i3.n z(CharSequence charSequence, Collection collection, int i5, boolean z4, boolean z5) {
        CharSequence charSequence2;
        Object next;
        boolean z6;
        Object next2;
        if (!z4 && collection.size() == 1) {
            String str = (String) j3.q.V(collection);
            int iG = !z5 ? G(charSequence, str, i5, false, 4, null) : M(charSequence, str, i5, false, 4, null);
            if (iG < 0) {
                return null;
            }
            return t.a(Integer.valueOf(iG), str);
        }
        CharSequence charSequence3 = charSequence;
        y3.d fVar = !z5 ? new y3.f(y3.g.e(i5, 0), charSequence3.length()) : y3.g.m(y3.g.h(i5, A(charSequence3)), 0);
        if (charSequence3 instanceof String) {
            int iD = fVar.d();
            int iH = fVar.h();
            int i6 = fVar.i();
            if ((i6 > 0 && iD <= iH) || (i6 < 0 && iH <= iD)) {
                int i7 = iD;
                while (true) {
                    Iterator it = collection.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z6 = z4;
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                        String str2 = (String) next2;
                        z6 = z4;
                        if (n.m(str2, 0, (String) charSequence3, i7, str2.length(), z6)) {
                            break;
                        }
                        z4 = z6;
                    }
                    String str3 = (String) next2;
                    if (str3 == null) {
                        if (i7 == iH) {
                            break;
                        }
                        i7 += i6;
                        z4 = z6;
                    } else {
                        return t.a(Integer.valueOf(i7), str3);
                    }
                }
            }
        } else {
            boolean z7 = z4;
            int iD2 = fVar.d();
            int iH2 = fVar.h();
            int i8 = fVar.i();
            if ((i8 > 0 && iD2 <= iH2) || (i8 < 0 && iH2 <= iD2)) {
                int i9 = iD2;
                while (true) {
                    Iterator it2 = collection.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            charSequence2 = charSequence3;
                            next = null;
                            break;
                        }
                        next = it2.next();
                        String str4 = (String) next;
                        boolean z8 = z7;
                        charSequence2 = charSequence3;
                        z7 = z8;
                        if (S(str4, 0, charSequence2, i9, str4.length(), z8)) {
                            break;
                        }
                        charSequence3 = charSequence2;
                    }
                    String str5 = (String) next;
                    if (str5 == null) {
                        if (i9 == iH2) {
                            break;
                        }
                        i9 += i8;
                        charSequence3 = charSequence2;
                    } else {
                        return t.a(Integer.valueOf(i9), str5);
                    }
                }
            }
        }
        return null;
    }
}
