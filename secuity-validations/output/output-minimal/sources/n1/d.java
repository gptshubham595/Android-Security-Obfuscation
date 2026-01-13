package n1;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class d implements CharSequence {

    /* renamed from: q, reason: collision with root package name */
    public static final b f3584q = new b(null);

    /* renamed from: r, reason: collision with root package name */
    private static final e0.f f3585r = x1.L0();

    /* renamed from: m, reason: collision with root package name */
    private final List f3586m;

    /* renamed from: n, reason: collision with root package name */
    private final String f3587n;

    /* renamed from: o, reason: collision with root package name */
    private final List f3588o;

    /* renamed from: p, reason: collision with root package name */
    private final List f3589p;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public interface a {
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b {
        public /* synthetic */ b(v3.h hVar) {
            this();
        }

        private b() {
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* renamed from: n1.d$d, reason: collision with other inner class name */
    public static final class C0071d implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return l3.a.d(Integer.valueOf(((c) obj).h()), Integer.valueOf(((c) obj2).h()));
        }
    }

    public d(List list, String str) {
        ArrayList arrayList;
        ArrayList arrayList2;
        this.f3586m = list;
        this.f3587n = str;
        if (list != null) {
            int size = list.size();
            arrayList = null;
            arrayList2 = null;
            for (int i5 = 0; i5 < size; i5++) {
                c cVar = (c) list.get(i5);
                if (cVar.g() instanceof f2) {
                    arrayList = arrayList == null ? new ArrayList() : arrayList;
                    v3.n.c(cVar, "null cannot be cast to non-null type androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.SpanStyle>");
                    arrayList.add(cVar);
                } else if (cVar.g() instanceof z) {
                    arrayList2 = arrayList2 == null ? new ArrayList() : arrayList2;
                    v3.n.c(cVar, "null cannot be cast to non-null type androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.ParagraphStyle>");
                    arrayList2.add(cVar);
                }
            }
        } else {
            arrayList = null;
            arrayList2 = null;
        }
        this.f3588o = arrayList;
        this.f3589p = arrayList2;
        List listX = arrayList2 != null ? j3.q.X(arrayList2, new C0071d()) : null;
        if (listX == null || listX.isEmpty()) {
            return;
        }
        i.c0 c0VarB = i.l.b(((c) j3.q.F(listX)).f());
        int size2 = listX.size();
        for (int i6 = 1; i6 < size2; i6++) {
            c cVar2 = (c) listX.get(i6);
            while (true) {
                if (c0VarB.f2579b == 0) {
                    break;
                }
                int iE = c0VarB.e();
                if (cVar2.h() >= iE) {
                    c0VarB.j(c0VarB.f2579b - 1);
                } else if (!(cVar2.f() <= iE)) {
                    s1.a.a("Paragraph overlap not allowed, end " + cVar2.f() + " should be less than or equal to " + iE);
                }
            }
            c0VarB.f(cVar2.f());
        }
    }

    public char a(int i5) {
        return this.f3587n.charAt(i5);
    }

    public final List b() {
        return this.f3586m;
    }

    public int c() {
        return this.f3587n.length();
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int i5) {
        return a(i5);
    }

    public final List d(int i5, int i6) {
        List listK;
        List list = this.f3586m;
        if (list != null) {
            listK = new ArrayList(list.size());
            int size = list.size();
            for (int i7 = 0; i7 < size; i7++) {
                Object obj = list.get(i7);
                c cVar = (c) obj;
                if ((cVar.g() instanceof i) && f.h(i5, i6, cVar.h(), cVar.f())) {
                    listK.add(obj);
                }
            }
        } else {
            listK = j3.q.k();
        }
        v3.n.c(listK, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.LinkAnnotation>>");
        return listK;
    }

    public final List e() {
        List list = this.f3589p;
        return list == null ? j3.q.k() : list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return v3.n.a(this.f3587n, dVar.f3587n) && v3.n.a(this.f3586m, dVar.f3586m);
    }

    public final List f() {
        return this.f3589p;
    }

    public final List g() {
        List list = this.f3588o;
        return list == null ? j3.q.k() : list;
    }

    public final List h() {
        return this.f3588o;
    }

    public int hashCode() {
        int iHashCode = this.f3587n.hashCode() * 31;
        List list = this.f3586m;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String i() {
        return this.f3587n;
    }

    public final List j(int i5, int i6) {
        List listK;
        List list = this.f3586m;
        if (list != null) {
            listK = new ArrayList(list.size());
            int size = list.size();
            for (int i7 = 0; i7 < size; i7++) {
                Object obj = list.get(i7);
                c cVar = (c) obj;
                if ((cVar.g() instanceof q2) && f.h(i5, i6, cVar.h(), cVar.f())) {
                    listK.add(obj);
                }
            }
        } else {
            listK = j3.q.k();
        }
        v3.n.c(listK, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.TtsAnnotation>>");
        return listK;
    }

    public final List k(int i5, int i6) {
        List listK;
        List list = this.f3586m;
        if (list != null) {
            listK = new ArrayList(list.size());
            int size = list.size();
            for (int i7 = 0; i7 < size; i7++) {
                Object obj = list.get(i7);
                c cVar = (c) obj;
                if ((cVar.g() instanceof r2) && f.h(i5, i6, cVar.h(), cVar.f())) {
                    listK.add(obj);
                }
            }
        } else {
            listK = j3.q.k();
        }
        v3.n.c(listK, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.UrlAnnotation>>");
        return listK;
    }

    public final boolean l(d dVar) {
        return v3.n.a(this.f3586m, dVar.f3586m);
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return c();
    }

    public final boolean m(int i5, int i6) {
        List list = this.f3586m;
        if (list != null) {
            int size = list.size();
            for (int i7 = 0; i7 < size; i7++) {
                c cVar = (c) list.get(i7);
                if ((cVar.g() instanceof i) && f.h(i5, i6, cVar.h(), cVar.f())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.lang.CharSequence
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public d subSequence(int i5, int i6) {
        if (!(i5 <= i6)) {
            s1.a.a("start (" + i5 + ") should be less or equal to end (" + i6 + ')');
        }
        if (i5 == 0 && i6 == this.f3587n.length()) {
            return this;
        }
        String strSubstring = this.f3587n.substring(i5, i6);
        v3.n.d(strSubstring, "substring(...)");
        return new d(f.f(this.f3586m, i5, i6), strSubstring);
    }

    public final d o(long j5) {
        return subSequence(m2.j(j5), m2.i(j5));
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f3587n;
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        private final Object f3590a;

        /* renamed from: b, reason: collision with root package name */
        private final int f3591b;

        /* renamed from: c, reason: collision with root package name */
        private final int f3592c;

        /* renamed from: d, reason: collision with root package name */
        private final String f3593d;

        public c(Object obj, int i5, int i6, String str) {
            this.f3590a = obj;
            this.f3591b = i5;
            this.f3592c = i6;
            this.f3593d = str;
            if (i5 <= i6) {
                return;
            }
            s1.a.a("Reversed range is not supported");
        }

        public static /* synthetic */ c e(c cVar, Object obj, int i5, int i6, String str, int i7, Object obj2) {
            if ((i7 & 1) != 0) {
                obj = cVar.f3590a;
            }
            if ((i7 & 2) != 0) {
                i5 = cVar.f3591b;
            }
            if ((i7 & 4) != 0) {
                i6 = cVar.f3592c;
            }
            if ((i7 & 8) != 0) {
                str = cVar.f3593d;
            }
            return cVar.d(obj, i5, i6, str);
        }

        public final Object a() {
            return this.f3590a;
        }

        public final int b() {
            return this.f3591b;
        }

        public final int c() {
            return this.f3592c;
        }

        public final c d(Object obj, int i5, int i6, String str) {
            return new c(obj, i5, i6, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return v3.n.a(this.f3590a, cVar.f3590a) && this.f3591b == cVar.f3591b && this.f3592c == cVar.f3592c && v3.n.a(this.f3593d, cVar.f3593d);
        }

        public final int f() {
            return this.f3592c;
        }

        public final Object g() {
            return this.f3590a;
        }

        public final int h() {
            return this.f3591b;
        }

        public int hashCode() {
            Object obj = this.f3590a;
            return ((((((obj == null ? 0 : obj.hashCode()) * 31) + Integer.hashCode(this.f3591b)) * 31) + Integer.hashCode(this.f3592c)) * 31) + this.f3593d.hashCode();
        }

        public final String i() {
            return this.f3593d;
        }

        public String toString() {
            return "Range(item=" + this.f3590a + ", start=" + this.f3591b + ", end=" + this.f3592c + ", tag=" + this.f3593d + ')';
        }

        public c(Object obj, int i5, int i6) {
            this(obj, i5, i6, "");
        }
    }

    public /* synthetic */ d(String str, List list, List list2, int i5, v3.h hVar) {
        this(str, (i5 & 2) != 0 ? j3.q.k() : list, (i5 & 4) != 0 ? j3.q.k() : list2);
    }

    public d(String str, List list, List list2) {
        this(f.e(list, list2), str);
    }

    public /* synthetic */ d(String str, List list, int i5, v3.h hVar) {
        this(str, (i5 & 2) != 0 ? j3.q.k() : list);
    }

    public d(String str, List list) {
        this(list.isEmpty() ? null : list, str);
    }
}
