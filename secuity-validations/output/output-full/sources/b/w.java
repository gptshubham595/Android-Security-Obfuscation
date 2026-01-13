package b;

import android.content.res.Resources;
import android.util.Log;
import b1.d1;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import l1.b0;
import l1.e0;
import l1.f0;
import l1.h0;
import l1.i0;
import l1.y;
import l1.z;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final /* synthetic */ class w implements o3.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f293d;

    public /* synthetic */ w(int i4) {
        this.f293d = i4;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.util.Collection, java.util.List] */
    @Override // o3.c
    public final Object h(Object obj) {
        int i4;
        int i5;
        int i6;
        int i7;
        long j4;
        v1.s sVar;
        int i8 = 0;
        switch (this.f293d) {
            case 0:
                Resources resources = (Resources) obj;
                p3.g.e(resources, "resources");
                return Boolean.valueOf((resources.getConfiguration().uiMode & 48) == 32);
            case 1:
                synchronized (f0.p.f1209c) {
                    ?? r32 = f0.p.f1215i;
                    int size = r32.size();
                    while (i8 < size) {
                        ((o3.c) r32.get(i8)).h(obj);
                        i8++;
                    }
                }
                return d3.n.f1059a;
            case 2:
                w wVar = f0.p.f1207a;
                return d3.n.f1059a;
            case 3:
                l1.n nVar = (l1.n) obj;
                return "[" + nVar.f1994b + ", " + nVar.f1995c + ')';
            case 4:
                p3.g.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                o3.c cVar = (o3.c) l1.x.f2027h.f335f;
                Boolean bool = Boolean.FALSE;
                z zVar = (p3.g.a(obj2, bool) || obj2 == null) ? null : (z) cVar.h(obj2);
                Object obj3 = list.get(1);
                z zVar2 = (p3.g.a(obj3, bool) || obj3 == null) ? null : (z) cVar.h(obj3);
                Object obj4 = list.get(2);
                z zVar3 = (p3.g.a(obj4, bool) || obj4 == null) ? null : (z) cVar.h(obj4);
                Object obj5 = list.get(3);
                return new e0(zVar, zVar2, zVar3, (p3.g.a(obj5, bool) || obj5 == null) ? null : (z) cVar.h(obj5));
            case 5:
                p3.g.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list2 = (List) obj;
                Object obj6 = list2.get(1);
                List list3 = (p3.g.a(obj6, Boolean.FALSE) || obj6 == null) ? null : (List) ((o3.c) l1.x.f2020a.f335f).h(obj6);
                Object obj7 = list2.get(0);
                String str = obj7 != null ? (String) obj7 : null;
                p3.g.b(str);
                return new l1.e(list3, str);
            case 6:
                p3.g.c(obj, "null cannot be cast to non-null type kotlin.Int");
                return new v1.l(((Integer) obj).intValue());
            case 7:
                p3.g.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Float>");
                List list4 = (List) obj;
                return new v1.p(((Number) list4.get(0)).floatValue(), ((Number) list4.get(1)).floatValue());
            case 8:
                p3.g.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list5 = (List) obj;
                Object obj8 = list5.get(0);
                w1.l[] lVarArr = w1.k.f3643b;
                o3.c cVar2 = l1.x.f2036q.f2019e;
                Boolean bool2 = Boolean.FALSE;
                p3.g.a(obj8, bool2);
                w1.k kVar = obj8 != null ? (w1.k) cVar2.h(obj8) : null;
                p3.g.b(kVar);
                long j5 = kVar.f3645a;
                Object obj9 = list5.get(1);
                p3.g.a(obj9, bool2);
                w1.k kVar2 = obj9 != null ? (w1.k) cVar2.h(obj9) : null;
                p3.g.b(kVar2);
                return new v1.q(j5, kVar2.f3645a);
            case 9:
                p3.g.c(obj, "null cannot be cast to non-null type kotlin.Int");
                return new o1.l(((Integer) obj).intValue());
            case 10:
                p3.g.c(obj, "null cannot be cast to non-null type kotlin.Float");
                return new v1.a(((Float) obj).floatValue());
            case 11:
                p3.g.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list6 = (List) obj;
                Object obj10 = list6.get(0);
                Integer num = obj10 != null ? (Integer) obj10 : null;
                p3.g.b(num);
                int iIntValue = num.intValue();
                Object obj11 = list6.get(1);
                Integer num2 = obj11 != null ? (Integer) obj11 : null;
                p3.g.b(num2);
                return new f0(y.b(iIntValue, num2.intValue()));
            case 12:
                p3.g.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list7 = (List) obj;
                Object obj12 = list7.get(0);
                int i9 = n0.l.f2271g;
                Boolean bool3 = Boolean.FALSE;
                p3.g.a(obj12, bool3);
                n0.l lVar = obj12 != null ? p3.g.a(obj12, Boolean.FALSE) ? new n0.l(n0.l.f2270f) : new n0.l(n0.v.b(((Integer) obj12).intValue())) : null;
                p3.g.b(lVar);
                long j6 = lVar.f2272a;
                Object obj13 = list7.get(1);
                l1.w wVar2 = l1.x.f2037r;
                p3.g.a(obj13, bool3);
                m0.b bVar = obj13 != null ? (m0.b) wVar2.f2019e.h(obj13) : null;
                p3.g.b(bVar);
                long j7 = bVar.f2135a;
                Object obj14 = list7.get(2);
                Float f4 = obj14 != null ? (Float) obj14 : null;
                p3.g.b(f4);
                return new n0.x(j6, j7, f4.floatValue());
            case 13:
                if (p3.g.a(obj, Boolean.FALSE)) {
                    return new w1.k(w1.k.f3644c);
                }
                p3.g.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list8 = (List) obj;
                Object obj15 = list8.get(0);
                Float f5 = obj15 != null ? (Float) obj15 : null;
                p3.g.b(f5);
                float fFloatValue = f5.floatValue();
                Object obj16 = list8.get(1);
                w1.l lVar2 = obj16 != null ? (w1.l) obj16 : null;
                p3.g.b(lVar2);
                return new w1.k(o.d.t(lVar2.f3646a, fFloatValue));
            case 14:
                p3.g.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list9 = (List) obj;
                Object obj17 = list9.get(0);
                String str2 = obj17 != null ? (String) obj17 : null;
                p3.g.b(str2);
                Object obj18 = list9.get(1);
                return new l1.j(str2, (p3.g.a(obj18, Boolean.FALSE) || obj18 == null) ? null : (e0) ((o3.c) l1.x.f2028i.f335f).h(obj18));
            case 15:
                if (p3.g.a(obj, Boolean.FALSE)) {
                    return new m0.b(9205357640488583168L);
                }
                p3.g.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list10 = (List) obj;
                Object obj19 = list10.get(0);
                Float f6 = obj19 != null ? (Float) obj19 : null;
                p3.g.b(f6);
                float fFloatValue2 = f6.floatValue();
                Object obj20 = list10.get(1);
                p3.g.b(obj20 != null ? (Float) obj20 : null);
                return new m0.b((Float.floatToRawIntBits(fFloatValue2) << 32) | (4294967295L & Float.floatToRawIntBits(r12.floatValue())));
            case 16:
                p3.g.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list11 = (List) obj;
                ArrayList arrayList = new ArrayList(list11.size());
                int size2 = list11.size();
                while (i8 < size2) {
                    Object obj21 = list11.get(i8);
                    r1.a aVar = (p3.g.a(obj21, Boolean.FALSE) || obj21 == null) ? null : (r1.a) ((o3.c) l1.x.f2039t.f335f).h(obj21);
                    p3.g.b(aVar);
                    arrayList.add(aVar);
                    i8++;
                }
                return new r1.b(arrayList);
            case 17:
                p3.g.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list12 = (List) obj;
                ArrayList arrayList2 = new ArrayList(list12.size());
                int size3 = list12.size();
                while (i8 < size3) {
                    Object obj22 = list12.get(i8);
                    l1.c cVar3 = (p3.g.a(obj22, Boolean.FALSE) || obj22 == null) ? null : (l1.c) ((o3.c) l1.x.f2021b.f335f).h(obj22);
                    p3.g.b(cVar3);
                    arrayList2.add(cVar3);
                    i8++;
                }
                return arrayList2;
            case 18:
                p3.g.c(obj, "null cannot be cast to non-null type kotlin.String");
                String str3 = (String) obj;
                r1.c.f2652a.getClass();
                Locale localeForLanguageTag = Locale.forLanguageTag(str3);
                if (p3.g.a(localeForLanguageTag.toLanguageTag(), "und")) {
                    Log.e("Locale", "The language tag " + str3 + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
                }
                return new r1.a(localeForLanguageTag);
            case 19:
                p3.g.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list13 = (List) obj;
                Object obj23 = list13.get(0);
                v1.f fVar = obj23 != null ? (v1.f) obj23 : null;
                p3.g.b(fVar);
                float f7 = fVar.f3533a;
                Object obj24 = list13.get(1);
                v1.h hVar = obj24 != null ? (v1.h) obj24 : null;
                p3.g.b(hVar);
                int i10 = hVar.f3534a;
                Object obj25 = list13.get(2);
                p3.g.b(obj25 != null ? (v1.g) obj25 : null);
                return new v1.i(f7, i10);
            case 20:
                p3.g.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list14 = (List) obj;
                Object obj26 = list14.get(0);
                l1.g gVar = obj26 != null ? (l1.g) obj26 : null;
                p3.g.b(gVar);
                Object obj27 = list14.get(2);
                Integer num3 = obj27 != null ? (Integer) obj27 : null;
                p3.g.b(num3);
                int iIntValue2 = num3.intValue();
                Object obj28 = list14.get(3);
                Integer num4 = obj28 != null ? (Integer) obj28 : null;
                p3.g.b(num4);
                int iIntValue3 = num4.intValue();
                Object obj29 = list14.get(4);
                String str4 = obj29 != null ? (String) obj29 : null;
                p3.g.b(str4);
                switch (gVar.ordinal()) {
                    case 0:
                        Object obj30 = list14.get(1);
                        l1.q qVar = (p3.g.a(obj30, Boolean.FALSE) || obj30 == null) ? null : (l1.q) ((o3.c) l1.x.f2026g.f335f).h(obj30);
                        p3.g.b(qVar);
                        return new l1.c(qVar, iIntValue2, iIntValue3, str4);
                    case 1:
                        Object obj31 = list14.get(1);
                        z zVar4 = (p3.g.a(obj31, Boolean.FALSE) || obj31 == null) ? null : (z) ((o3.c) l1.x.f2027h.f335f).h(obj31);
                        p3.g.b(zVar4);
                        return new l1.c(zVar4, iIntValue2, iIntValue3, str4);
                    case 2:
                        Object obj32 = list14.get(1);
                        i0 i0Var = (p3.g.a(obj32, Boolean.FALSE) || obj32 == null) ? null : (i0) ((o3.c) l1.x.f2022c.f335f).h(obj32);
                        p3.g.b(i0Var);
                        return new l1.c(i0Var, iIntValue2, iIntValue3, str4);
                    case 3:
                        Object obj33 = list14.get(1);
                        h0 h0Var = (p3.g.a(obj33, Boolean.FALSE) || obj33 == null) ? null : (h0) ((o3.c) l1.x.f2023d.f335f).h(obj33);
                        p3.g.b(h0Var);
                        return new l1.c(h0Var, iIntValue2, iIntValue3, str4);
                    case 4:
                        Object obj34 = list14.get(1);
                        l1.j jVar = (p3.g.a(obj34, Boolean.FALSE) || obj34 == null) ? null : (l1.j) ((o3.c) l1.x.f2024e.f335f).h(obj34);
                        p3.g.b(jVar);
                        return new l1.c(jVar, iIntValue2, iIntValue3, str4);
                    case 5:
                        Object obj35 = list14.get(1);
                        l1.i iVar = (p3.g.a(obj35, Boolean.FALSE) || obj35 == null) ? null : (l1.i) ((o3.c) l1.x.f2025f.f335f).h(obj35);
                        p3.g.b(iVar);
                        return new l1.c(iVar, iIntValue2, iIntValue3, str4);
                    case 6:
                        Object obj36 = list14.get(1);
                        String str5 = obj36 != null ? (String) obj36 : null;
                        p3.g.b(str5);
                        return new l1.c(new b0(str5), iIntValue2, iIntValue3, str4);
                    default:
                        throw new d3.d();
                }
            case 21:
                String str6 = obj != null ? (String) obj : null;
                p3.g.b(str6);
                return new i0(str6);
            case 22:
                String str7 = obj != null ? (String) obj : null;
                p3.g.b(str7);
                return new h0(str7);
            case 23:
                p3.g.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list15 = (List) obj;
                Object obj37 = list15.get(0);
                String str8 = obj37 != null ? (String) obj37 : null;
                p3.g.b(str8);
                Object obj38 = list15.get(1);
                return new l1.i(str8, (p3.g.a(obj38, Boolean.FALSE) || obj38 == null) ? null : (e0) ((o3.c) l1.x.f2028i.f335f).h(obj38));
            case 24:
                p3.g.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list16 = (List) obj;
                Object obj39 = list16.get(0);
                v1.k kVar3 = obj39 != null ? (v1.k) obj39 : null;
                p3.g.b(kVar3);
                int i11 = kVar3.f3541a;
                Object obj40 = list16.get(1);
                v1.m mVar = obj40 != null ? (v1.m) obj40 : null;
                p3.g.b(mVar);
                int i12 = mVar.f3545a;
                Object obj41 = list16.get(2);
                w1.l[] lVarArr2 = w1.k.f3643b;
                l1.w wVar3 = l1.x.f2036q;
                Boolean bool4 = Boolean.FALSE;
                p3.g.a(obj41, bool4);
                w1.k kVar4 = obj41 != null ? (w1.k) wVar3.f2019e.h(obj41) : null;
                p3.g.b(kVar4);
                long j8 = kVar4.f3645a;
                Object obj42 = list16.get(3);
                v1.q qVar2 = v1.q.f3550c;
                v1.q qVar3 = (p3.g.a(obj42, bool4) || obj42 == null) ? null : (v1.q) ((o3.c) l1.x.f2031l.f335f).h(obj42);
                Object obj43 = list16.get(4);
                l1.s sVar2 = (p3.g.a(obj43, bool4) || obj43 == null) ? null : (l1.s) ((o3.c) y.f2041a.f335f).h(obj43);
                Object obj44 = list16.get(5);
                v1.i iVar2 = v1.i.f3535c;
                v1.i iVar3 = (p3.g.a(obj44, bool4) || obj44 == null) ? null : (v1.i) ((o3.c) l1.x.f2040u.f335f).h(obj44);
                Object obj45 = list16.get(6);
                v1.e eVar = (p3.g.a(obj45, bool4) || obj45 == null) ? null : (v1.e) ((o3.c) y.f2042b.f335f).h(obj45);
                p3.g.b(eVar);
                int i13 = eVar.f3529a;
                Object obj46 = list16.get(7);
                v1.d dVar = obj46 != null ? (v1.d) obj46 : null;
                p3.g.b(dVar);
                int i14 = dVar.f3527a;
                Object obj47 = list16.get(8);
                d1 d1Var = y.f2043c;
                if (p3.g.a(obj47, bool4) || obj47 == null) {
                    i4 = i11;
                    i5 = i12;
                    i6 = i14;
                    i7 = i13;
                    j4 = j8;
                    sVar = null;
                } else {
                    i4 = i11;
                    i5 = i12;
                    i6 = i14;
                    i7 = i13;
                    j4 = j8;
                    sVar = (v1.s) ((o3.c) d1Var.f335f).h(obj47);
                }
                return new l1.q(i4, i5, j4, qVar3, sVar2, iVar3, i7, i6, sVar);
            case 25:
                p3.g.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list17 = (List) obj;
                Object obj48 = list17.get(0);
                int i15 = n0.l.f2271g;
                Boolean bool5 = Boolean.FALSE;
                p3.g.a(obj48, bool5);
                n0.l lVar3 = obj48 != null ? obj48.equals(bool5) ? new n0.l(n0.l.f2270f) : new n0.l(n0.v.b(((Integer) obj48).intValue())) : null;
                p3.g.b(lVar3);
                long j9 = lVar3.f2272a;
                Object obj49 = list17.get(1);
                w1.l[] lVarArr3 = w1.k.f3643b;
                o3.c cVar4 = l1.x.f2036q.f2019e;
                p3.g.a(obj49, bool5);
                w1.k kVar5 = obj49 != null ? (w1.k) cVar4.h(obj49) : null;
                p3.g.b(kVar5);
                long j10 = kVar5.f3645a;
                Object obj50 = list17.get(2);
                o1.l lVar4 = o1.l.f2431e;
                o1.l lVar5 = (p3.g.a(obj50, bool5) || obj50 == null) ? null : (o1.l) ((o3.c) l1.x.f2032m.f335f).h(obj50);
                Object obj51 = list17.get(3);
                o1.j jVar2 = obj51 != null ? (o1.j) obj51 : null;
                Object obj52 = list17.get(4);
                o1.k kVar6 = obj52 != null ? (o1.k) obj52 : null;
                Object obj53 = list17.get(6);
                String str9 = obj53 != null ? (String) obj53 : null;
                Object obj54 = list17.get(7);
                p3.g.a(obj54, bool5);
                w1.k kVar7 = obj54 != null ? (w1.k) cVar4.h(obj54) : null;
                p3.g.b(kVar7);
                long j11 = kVar7.f3645a;
                Object obj55 = list17.get(8);
                v1.a aVar2 = (p3.g.a(obj55, bool5) || obj55 == null) ? null : (v1.a) ((o3.c) l1.x.f2033n.f335f).h(obj55);
                Object obj56 = list17.get(9);
                v1.p pVar = (p3.g.a(obj56, bool5) || obj56 == null) ? null : (v1.p) ((o3.c) l1.x.f2030k.f335f).h(obj56);
                Object obj57 = list17.get(10);
                r1.b bVar2 = r1.b.f2649f;
                r1.b bVar3 = (p3.g.a(obj57, bool5) || obj57 == null) ? null : (r1.b) ((o3.c) l1.x.f2038s.f335f).h(obj57);
                Object obj58 = list17.get(11);
                p3.g.a(obj58, bool5);
                n0.l lVar6 = obj58 != null ? obj58.equals(bool5) ? new n0.l(n0.l.f2270f) : new n0.l(n0.v.b(((Integer) obj58).intValue())) : null;
                p3.g.b(lVar6);
                long j12 = lVar6.f2272a;
                Object obj59 = list17.get(12);
                v1.l lVar7 = (p3.g.a(obj59, bool5) || obj59 == null) ? null : (v1.l) ((o3.c) l1.x.f2029j.f335f).h(obj59);
                Object obj60 = list17.get(13);
                n0.x xVar = n0.x.f2299d;
                return new z(j9, j10, lVar5, jVar2, kVar6, (o1.q) null, str9, j11, aVar2, pVar, bVar3, j12, lVar7, (p3.g.a(obj60, bool5) || obj60 == null) ? null : (n0.x) ((o3.c) l1.x.f2034o.f335f).h(obj60), 49184);
            case 26:
                p3.g.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list18 = (List) obj;
                Object obj61 = list18.get(0);
                Boolean bool6 = obj61 != null ? (Boolean) obj61 : null;
                p3.g.b(bool6);
                boolean zBooleanValue = bool6.booleanValue();
                Object obj62 = list18.get(1);
                p3.g.b(obj62 != null ? (l1.h) obj62 : null);
                return new l1.s(zBooleanValue);
            case 27:
                p3.g.c(obj, "null cannot be cast to non-null type kotlin.Int");
                return new v1.e(((Integer) obj).intValue());
            case 28:
                p3.g.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list19 = (List) obj;
                Object obj63 = list19.get(0);
                v1.r rVar = obj63 != null ? (v1.r) obj63 : null;
                p3.g.b(rVar);
                int i16 = rVar.f3553a;
                Object obj64 = list19.get(1);
                Boolean bool7 = obj64 != null ? (Boolean) obj64 : null;
                p3.g.b(bool7);
                return new v1.s(i16, bool7.booleanValue());
            default:
                h3.g gVar2 = (h3.g) obj;
                if (gVar2 instanceof w3.p) {
                    return (w3.p) gVar2;
                }
                return null;
        }
    }
}
