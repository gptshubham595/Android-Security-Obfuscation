package b4;

import j3.a0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class g extends f {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        public static final a f1383n = new a();

        a() {
            super(1);
        }

        @Override // u3.l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final String i(String str) {
            v3.n.e(str, "line");
            return str;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ String f1384n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(1);
            this.f1384n = str;
        }

        @Override // u3.l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final String i(String str) {
            v3.n.e(str, "line");
            return this.f1384n + str;
        }
    }

    private static final u3.l b(String str) {
        return str.length() == 0 ? a.f1383n : new b(str);
    }

    private static final int c(String str) {
        int length = str.length();
        int i5 = 0;
        while (true) {
            if (i5 >= length) {
                i5 = -1;
                break;
            }
            if (!b4.b.c(str.charAt(i5))) {
                break;
            }
            i5++;
        }
        return i5 == -1 ? str.length() : i5;
    }

    public static final String d(String str, String str2) {
        String str3;
        v3.n.e(str, "<this>");
        v3.n.e(str2, "newIndent");
        List listP = o.P(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listP) {
            if (!o.I((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(j3.q.s(arrayList, 10));
        int size = arrayList.size();
        int i5 = 0;
        int i6 = 0;
        while (i6 < size) {
            Object obj2 = arrayList.get(i6);
            i6++;
            arrayList2.add(Integer.valueOf(c((String) obj2)));
        }
        Integer num = (Integer) j3.q.R(arrayList2);
        int iIntValue = num != null ? num.intValue() : 0;
        int length = str.length() + (str2.length() * listP.size());
        u3.l lVarB = b(str2);
        int iM = j3.q.m(listP);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : listP) {
            int i7 = i5 + 1;
            if (i5 < 0) {
                j3.q.r();
            }
            String str4 = (String) obj3;
            if ((i5 == 0 || i5 == iM) && o.I(str4)) {
                str4 = null;
            } else {
                String strE0 = q.e0(str4, iIntValue);
                if (strE0 != null && (str3 = (String) lVarB.i(strE0)) != null) {
                    str4 = str3;
                }
            }
            if (str4 != null) {
                arrayList3.add(str4);
            }
            i5 = i7;
        }
        String string = ((StringBuilder) a0.K(arrayList3, new StringBuilder(length), (124 & 2) != 0 ? ", " : "\n", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null)).toString();
        v3.n.d(string, "toString(...)");
        return string;
    }

    public static final String e(String str, String str2, String str3) {
        String str4;
        String str5;
        v3.n.e(str, "<this>");
        v3.n.e(str2, "newIndent");
        v3.n.e(str3, "marginPrefix");
        if (o.I(str3)) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.");
        }
        List listP = o.P(str);
        int length = str.length() + (str2.length() * listP.size());
        u3.l lVarB = b(str2);
        int iM = j3.q.m(listP);
        ArrayList arrayList = new ArrayList();
        int i5 = 0;
        for (Object obj : listP) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                j3.q.r();
            }
            String str6 = (String) obj;
            String strSubstring = null;
            if ((i5 == 0 || i5 == iM) && o.I(str6)) {
                str4 = str3;
                str6 = null;
            } else {
                int length2 = str6.length();
                int i7 = 0;
                while (true) {
                    if (i7 >= length2) {
                        i7 = -1;
                        break;
                    }
                    if (!b4.b.c(str6.charAt(i7))) {
                        break;
                    }
                    i7++;
                }
                if (i7 == -1) {
                    str4 = str3;
                } else {
                    int i8 = i7;
                    str4 = str3;
                    if (n.u(str6, str4, i8, false, 4, null)) {
                        int length3 = str4.length() + i8;
                        v3.n.c(str6, "null cannot be cast to non-null type java.lang.String");
                        strSubstring = str6.substring(length3);
                        v3.n.d(strSubstring, "substring(...)");
                    }
                }
                if (strSubstring != null && (str5 = (String) lVarB.i(strSubstring)) != null) {
                    str6 = str5;
                }
            }
            if (str6 != null) {
                arrayList.add(str6);
            }
            i5 = i6;
            str3 = str4;
        }
        String string = ((StringBuilder) a0.K(arrayList, new StringBuilder(length), (124 & 2) != 0 ? ", " : "\n", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null)).toString();
        v3.n.d(string, "toString(...)");
        return string;
    }

    public static String f(String str) {
        v3.n.e(str, "<this>");
        return d(str, "");
    }

    public static final String g(String str, String str2) {
        v3.n.e(str, "<this>");
        v3.n.e(str2, "marginPrefix");
        return e(str, "", str2);
    }

    public static /* synthetic */ String h(String str, String str2, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str2 = "|";
        }
        return g(str, str2);
    }
}
