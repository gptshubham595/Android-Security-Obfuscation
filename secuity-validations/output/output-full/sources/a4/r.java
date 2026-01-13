package a4;

import b1.d1;
import java.util.ArrayList;
import java.util.List;
import l1.b0;
import l1.e0;
import l1.f0;
import l1.h0;
import l1.i0;
import w3.c1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final /* synthetic */ class r implements o3.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f98d;

    public /* synthetic */ r(int i4) {
        this.f98d = i4;
    }

    @Override // o3.e
    public final Object g(Object obj, Object obj2) {
        l1.g gVar;
        Object objA;
        switch (this.f98d) {
            case 0:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 1:
                h3.g gVar2 = (h3.g) obj2;
                if (!(gVar2 instanceof c1)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int iIntValue = num != null ? num.intValue() : 1;
                return iIntValue == 0 ? gVar2 : Integer.valueOf(iIntValue + 1);
            case 2:
                c1 c1Var = (c1) obj;
                h3.g gVar3 = (h3.g) obj2;
                if (c1Var != null) {
                    return c1Var;
                }
                if (gVar3 instanceof c1) {
                    return (c1) gVar3;
                }
                return null;
            case 3:
                return (b4.x) obj;
            case 4:
                l1.e eVar = (l1.e) obj2;
                return e3.n.R(eVar.f1957e, l1.x.a(eVar.f1956d, l1.x.f2020a, (e0.a) obj));
            case 5:
                return Integer.valueOf(((v1.l) obj2).f3544a);
            case 6:
                v1.p pVar = (v1.p) obj2;
                return e3.n.R(Float.valueOf(pVar.f3548a), Float.valueOf(pVar.f3549b));
            case 7:
                e0.a aVar = (e0.a) obj;
                v1.q qVar = (v1.q) obj2;
                w1.k kVar = new w1.k(qVar.f3551a);
                l1.w wVar = l1.x.f2036q;
                return e3.n.R(l1.x.a(kVar, wVar, aVar), l1.x.a(new w1.k(qVar.f3552b), wVar, aVar));
            case 8:
                return Integer.valueOf(((o1.l) obj2).f2434d);
            case 9:
                l1.j jVar = (l1.j) obj2;
                return e3.n.R(jVar.f1984a, l1.x.a(jVar.f1985b, l1.x.f2028i, (e0.a) obj));
            case 10:
                return Float.valueOf(((v1.a) obj2).f3524a);
            case 11:
                e0.a aVar2 = (e0.a) obj;
                List list = (List) obj2;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i4 = 0; i4 < size; i4++) {
                    arrayList.add(l1.x.a((l1.c) list.get(i4), l1.x.f2021b, aVar2));
                }
                return arrayList;
            case 12:
                f0 f0Var = (f0) obj2;
                return e3.n.R(Integer.valueOf((int) (f0Var.f1967a >> 32)), Integer.valueOf((int) (f0Var.f1967a & 4294967295L)));
            case 13:
                e0.a aVar3 = (e0.a) obj;
                n0.x xVar = (n0.x) obj2;
                return e3.n.R(l1.x.a(new n0.l(xVar.f2300a), l1.x.f2035p, aVar3), l1.x.a(new m0.b(xVar.f2301b), l1.x.f2037r, aVar3), Float.valueOf(xVar.f2302c));
            case 14:
                w1.k kVar2 = (w1.k) obj2;
                return kVar2 != null ? w1.k.a(kVar2.f3645a, w1.k.f3644c) : false ? Boolean.FALSE : e3.n.R(Float.valueOf(w1.k.c(kVar2.f3645a)), new w1.l(w1.k.b(kVar2.f3645a)));
            case 15:
                m0.b bVar = (m0.b) obj2;
                return bVar != null ? m0.b.a(bVar.f2135a, 9205357640488583168L) : false ? Boolean.FALSE : e3.n.R(Float.valueOf(Float.intBitsToFloat((int) (bVar.f2135a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (bVar.f2135a & 4294967295L))));
            case 16:
                e0.a aVar4 = (e0.a) obj;
                List list2 = ((r1.b) obj2).f2650d;
                ArrayList arrayList2 = new ArrayList(list2.size());
                int size2 = list2.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    arrayList2.add(l1.x.a((r1.a) list2.get(i5), l1.x.f2039t, aVar4));
                }
                return arrayList2;
            case 17:
                return ((r1.a) obj2).f2648a.toLanguageTag();
            case 18:
                v1.i iVar = (v1.i) obj2;
                return e3.n.R(new v1.f(iVar.f3536a), new v1.h(iVar.f3537b), new v1.g());
            case 19:
                e0.a aVar5 = (e0.a) obj;
                l1.c cVar = (l1.c) obj2;
                Object obj3 = cVar.f1935a;
                if (obj3 instanceof l1.q) {
                    gVar = l1.g.f1968d;
                } else if (obj3 instanceof l1.z) {
                    gVar = l1.g.f1969e;
                } else if (obj3 instanceof i0) {
                    gVar = l1.g.f1970f;
                } else if (obj3 instanceof h0) {
                    gVar = l1.g.f1971g;
                } else if (obj3 instanceof l1.j) {
                    gVar = l1.g.f1972h;
                } else if (obj3 instanceof l1.i) {
                    gVar = l1.g.f1973i;
                } else {
                    if (!(obj3 instanceof b0)) {
                        throw new UnsupportedOperationException();
                    }
                    gVar = l1.g.f1974j;
                }
                switch (gVar.ordinal()) {
                    case 0:
                        p3.g.c(obj3, "null cannot be cast to non-null type androidx.compose.ui.text.ParagraphStyle");
                        objA = l1.x.a((l1.q) obj3, l1.x.f2026g, aVar5);
                        break;
                    case 1:
                        p3.g.c(obj3, "null cannot be cast to non-null type androidx.compose.ui.text.SpanStyle");
                        objA = l1.x.a((l1.z) obj3, l1.x.f2027h, aVar5);
                        break;
                    case 2:
                        p3.g.c(obj3, "null cannot be cast to non-null type androidx.compose.ui.text.VerbatimTtsAnnotation");
                        objA = l1.x.a((i0) obj3, l1.x.f2022c, aVar5);
                        break;
                    case 3:
                        p3.g.c(obj3, "null cannot be cast to non-null type androidx.compose.ui.text.UrlAnnotation");
                        objA = l1.x.a((h0) obj3, l1.x.f2023d, aVar5);
                        break;
                    case 4:
                        p3.g.c(obj3, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
                        objA = l1.x.a((l1.j) obj3, l1.x.f2024e, aVar5);
                        break;
                    case 5:
                        p3.g.c(obj3, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Clickable");
                        objA = l1.x.a((l1.i) obj3, l1.x.f2025f, aVar5);
                        break;
                    case 6:
                        p3.g.c(obj3, "null cannot be cast to non-null type androidx.compose.ui.text.StringAnnotation");
                        objA = ((b0) obj3).f1934a;
                        break;
                    default:
                        throw new d3.d();
                }
                return e3.n.R(gVar, objA, Integer.valueOf(cVar.f1936b), Integer.valueOf(cVar.f1937c), cVar.f1938d);
            case 20:
                l1.i iVar2 = (l1.i) obj2;
                return e3.n.R(iVar2.f1981a, l1.x.a(iVar2.f1982b, l1.x.f2028i, (e0.a) obj));
            case 21:
                return ((i0) obj2).f1983a;
            case 22:
                return ((h0) obj2).f1980a;
            case 23:
                e0.a aVar6 = (e0.a) obj;
                l1.q qVar2 = (l1.q) obj2;
                v1.k kVar3 = new v1.k(qVar2.f2003a);
                v1.m mVar = new v1.m(qVar2.f2004b);
                Object objA2 = l1.x.a(new w1.k(qVar2.f2005c), l1.x.f2036q, aVar6);
                v1.q qVar3 = qVar2.f2006d;
                v1.q qVar4 = v1.q.f3550c;
                Object objA3 = l1.x.a(qVar3, l1.x.f2031l, aVar6);
                Object objA4 = l1.x.a(qVar2.f2007e, l1.y.f2041a, aVar6);
                v1.i iVar3 = qVar2.f2008f;
                v1.i iVar4 = v1.i.f3535c;
                return e3.n.R(kVar3, mVar, objA2, objA3, objA4, l1.x.a(iVar3, l1.x.f2040u, aVar6), l1.x.a(new v1.e(qVar2.f2009g), l1.y.f2042b, aVar6), new v1.d(qVar2.f2010h), l1.x.a(qVar2.f2011i, l1.y.f2043c, aVar6));
            case 24:
                e0.a aVar7 = (e0.a) obj;
                l1.z zVar = (l1.z) obj2;
                n0.l lVar = new n0.l(zVar.f2044a.b());
                l1.w wVar2 = l1.x.f2035p;
                Object objA5 = l1.x.a(lVar, wVar2, aVar7);
                w1.k kVar4 = new w1.k(zVar.f2045b);
                l1.w wVar3 = l1.x.f2036q;
                Object objA6 = l1.x.a(kVar4, wVar3, aVar7);
                o1.l lVar2 = zVar.f2046c;
                o1.l lVar3 = o1.l.f2431e;
                Object objA7 = l1.x.a(lVar2, l1.x.f2032m, aVar7);
                o1.j jVar2 = zVar.f2047d;
                o1.k kVar5 = zVar.f2048e;
                String str = zVar.f2050g;
                Object objA8 = l1.x.a(new w1.k(zVar.f2051h), wVar3, aVar7);
                Object objA9 = l1.x.a(zVar.f2052i, l1.x.f2033n, aVar7);
                Object objA10 = l1.x.a(zVar.f2053j, l1.x.f2030k, aVar7);
                r1.b bVar2 = zVar.f2054k;
                r1.b bVar3 = r1.b.f2649f;
                Object objA11 = l1.x.a(bVar2, l1.x.f2038s, aVar7);
                Object objA12 = l1.x.a(new n0.l(zVar.f2055l), wVar2, aVar7);
                Object objA13 = l1.x.a(zVar.f2056m, l1.x.f2029j, aVar7);
                n0.x xVar2 = zVar.f2057n;
                n0.x xVar3 = n0.x.f2299d;
                return e3.n.R(objA5, objA6, objA7, jVar2, kVar5, -1, str, objA8, objA9, objA10, objA11, objA12, objA13, l1.x.a(xVar2, l1.x.f2034o, aVar7));
            case 25:
                e0.a aVar8 = (e0.a) obj;
                e0 e0Var = (e0) obj2;
                l1.z zVar2 = e0Var.f1960a;
                d1 d1Var = l1.x.f2027h;
                return e3.n.R(l1.x.a(zVar2, d1Var, aVar8), l1.x.a(e0Var.f1961b, d1Var, aVar8), l1.x.a(e0Var.f1962c, d1Var, aVar8), l1.x.a(e0Var.f1963d, d1Var, aVar8));
            case 26:
                Boolean boolValueOf = Boolean.valueOf(((l1.s) obj2).f2014a);
                d1 d1Var2 = l1.x.f2020a;
                return e3.n.R(boolValueOf, new l1.h());
            case 27:
                return Integer.valueOf(((v1.e) obj2).f3529a);
            case 28:
                v1.s sVar = (v1.s) obj2;
                v1.r rVar = new v1.r(sVar.f3556a);
                d1 d1Var3 = l1.x.f2020a;
                return e3.n.R(rVar, Boolean.valueOf(sVar.f3557b));
            default:
                return ((h3.i) obj).t((h3.g) obj2);
        }
    }
}
