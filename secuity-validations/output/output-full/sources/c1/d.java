package c1;

import java.text.BreakIterator;
import java.util.ArrayList;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d extends c {

    /* renamed from: e, reason: collision with root package name */
    public static d f678e;

    /* renamed from: f, reason: collision with root package name */
    public static d f679f;

    /* renamed from: g, reason: collision with root package name */
    public static d f680g;

    /* renamed from: h, reason: collision with root package name */
    public static final v1.j f681h = v1.j.f3539e;

    /* renamed from: i, reason: collision with root package name */
    public static final v1.j f682i = v1.j.f3538d;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f683c;

    /* renamed from: d, reason: collision with root package name */
    public Object f684d;

    public /* synthetic */ d(int i4) {
        this.f683c = i4;
    }

    @Override // c1.c
    public final int[] a(int i4) {
        int iA;
        switch (this.f683c) {
            case 0:
                int length = c().length();
                if (length <= 0 || i4 >= length) {
                    return null;
                }
                if (i4 < 0) {
                    i4 = 0;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.f684d;
                    if (breakIterator == null) {
                        p3.g.i("impl");
                        throw null;
                    }
                    if (breakIterator.isBoundary(i4)) {
                        BreakIterator breakIterator2 = (BreakIterator) this.f684d;
                        if (breakIterator2 == null) {
                            p3.g.i("impl");
                            throw null;
                        }
                        int iFollowing = breakIterator2.following(i4);
                        if (iFollowing == -1) {
                            return null;
                        }
                        return b(i4, iFollowing);
                    }
                    BreakIterator breakIterator3 = (BreakIterator) this.f684d;
                    if (breakIterator3 == null) {
                        p3.g.i("impl");
                        throw null;
                    }
                    i4 = breakIterator3.following(i4);
                } while (i4 != -1);
                return null;
            case 1:
                if (c().length() <= 0 || i4 >= c().length()) {
                    return null;
                }
                if (i4 < 0) {
                    i4 = 0;
                }
                while (!h(i4) && (!h(i4) || (i4 != 0 && h(i4 - 1)))) {
                    BreakIterator breakIterator4 = (BreakIterator) this.f684d;
                    if (breakIterator4 == null) {
                        p3.g.i("impl");
                        throw null;
                    }
                    i4 = breakIterator4.following(i4);
                    if (i4 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator5 = (BreakIterator) this.f684d;
                if (breakIterator5 == null) {
                    p3.g.i("impl");
                    throw null;
                }
                int iFollowing2 = breakIterator5.following(i4);
                if (iFollowing2 == -1 || !g(iFollowing2)) {
                    return null;
                }
                return b(i4, iFollowing2);
            default:
                if (c().length() <= 0 || i4 >= c().length()) {
                    return null;
                }
                v1.j jVar = f681h;
                if (i4 < 0) {
                    l1.d0 d0Var = (l1.d0) this.f684d;
                    if (d0Var == null) {
                        p3.g.i("layoutResult");
                        throw null;
                    }
                    iA = d0Var.a(0);
                } else {
                    l1.d0 d0Var2 = (l1.d0) this.f684d;
                    if (d0Var2 == null) {
                        p3.g.i("layoutResult");
                        throw null;
                    }
                    int iA2 = d0Var2.a(i4);
                    iA = e(iA2, jVar) == i4 ? iA2 : iA2 + 1;
                }
                l1.d0 d0Var3 = (l1.d0) this.f684d;
                if (d0Var3 == null) {
                    p3.g.i("layoutResult");
                    throw null;
                }
                if (iA >= d0Var3.f1951b.f1187b) {
                    return null;
                }
                return b(e(iA, jVar), e(iA, f682i) + 1);
        }
    }

    @Override // c1.c
    public final int[] d(int i4) {
        int iA;
        switch (this.f683c) {
            case 0:
                int length = c().length();
                if (length <= 0 || i4 <= 0) {
                    return null;
                }
                if (i4 > length) {
                    i4 = length;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.f684d;
                    if (breakIterator == null) {
                        p3.g.i("impl");
                        throw null;
                    }
                    if (breakIterator.isBoundary(i4)) {
                        BreakIterator breakIterator2 = (BreakIterator) this.f684d;
                        if (breakIterator2 == null) {
                            p3.g.i("impl");
                            throw null;
                        }
                        int iPreceding = breakIterator2.preceding(i4);
                        if (iPreceding == -1) {
                            return null;
                        }
                        return b(iPreceding, i4);
                    }
                    BreakIterator breakIterator3 = (BreakIterator) this.f684d;
                    if (breakIterator3 == null) {
                        p3.g.i("impl");
                        throw null;
                    }
                    i4 = breakIterator3.preceding(i4);
                } while (i4 != -1);
                return null;
            case 1:
                int length2 = c().length();
                if (length2 <= 0 || i4 <= 0) {
                    return null;
                }
                if (i4 > length2) {
                    i4 = length2;
                }
                while (i4 > 0 && !h(i4 - 1) && !g(i4)) {
                    BreakIterator breakIterator4 = (BreakIterator) this.f684d;
                    if (breakIterator4 == null) {
                        p3.g.i("impl");
                        throw null;
                    }
                    i4 = breakIterator4.preceding(i4);
                    if (i4 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator5 = (BreakIterator) this.f684d;
                if (breakIterator5 == null) {
                    p3.g.i("impl");
                    throw null;
                }
                int iPreceding2 = breakIterator5.preceding(i4);
                if (iPreceding2 == -1 || !h(iPreceding2)) {
                    return null;
                }
                if (iPreceding2 == 0 || !h(iPreceding2 - 1)) {
                    return b(iPreceding2, i4);
                }
                return null;
            default:
                if (c().length() <= 0 || i4 <= 0) {
                    return null;
                }
                int length3 = c().length();
                v1.j jVar = f682i;
                if (i4 > length3) {
                    l1.d0 d0Var = (l1.d0) this.f684d;
                    if (d0Var == null) {
                        p3.g.i("layoutResult");
                        throw null;
                    }
                    iA = d0Var.a(c().length());
                } else {
                    l1.d0 d0Var2 = (l1.d0) this.f684d;
                    if (d0Var2 == null) {
                        p3.g.i("layoutResult");
                        throw null;
                    }
                    int iA2 = d0Var2.a(i4);
                    iA = e(iA2, jVar) + 1 == i4 ? iA2 : iA2 - 1;
                }
                if (iA < 0) {
                    return null;
                }
                return b(e(iA, f681h), e(iA, jVar) + 1);
        }
    }

    public int e(int i4, v1.j jVar) {
        l1.d0 d0Var = (l1.d0) this.f684d;
        if (d0Var == null) {
            p3.g.i("layoutResult");
            throw null;
        }
        int iC = d0Var.c(i4);
        l1.d0 d0Var2 = (l1.d0) this.f684d;
        if (d0Var2 == null) {
            p3.g.i("layoutResult");
            throw null;
        }
        if (jVar != d0Var2.e(iC)) {
            l1.d0 d0Var3 = (l1.d0) this.f684d;
            if (d0Var3 != null) {
                return d0Var3.c(i4);
            }
            p3.g.i("layoutResult");
            throw null;
        }
        l1.d0 d0Var4 = (l1.d0) this.f684d;
        if (d0Var4 == null) {
            p3.g.i("layoutResult");
            throw null;
        }
        f0.k kVar = d0Var4.f1951b;
        kVar.b(i4);
        ArrayList arrayList = (ArrayList) kVar.f1190e;
        l1.a aVar = ((l1.n) arrayList.get(l1.y.d(i4, arrayList))).f1993a;
        return (aVar.f1927d.e(i4 - r6.f1996d) + r6.f1994b) - 1;
    }

    public void f(String str) {
        switch (this.f683c) {
            case 0:
                this.f671a = str;
                BreakIterator breakIterator = (BreakIterator) this.f684d;
                if (breakIterator != null) {
                    breakIterator.setText(str);
                    return;
                } else {
                    p3.g.i("impl");
                    throw null;
                }
            default:
                this.f671a = str;
                BreakIterator breakIterator2 = (BreakIterator) this.f684d;
                if (breakIterator2 != null) {
                    breakIterator2.setText(str);
                    return;
                } else {
                    p3.g.i("impl");
                    throw null;
                }
        }
    }

    public boolean g(int i4) {
        if (i4 <= 0 || !h(i4 - 1)) {
            return false;
        }
        return i4 == c().length() || !h(i4);
    }

    public boolean h(int i4) {
        if (i4 < 0 || i4 >= c().length()) {
            return false;
        }
        return Character.isLetterOrDigit(c().codePointAt(i4));
    }
}
